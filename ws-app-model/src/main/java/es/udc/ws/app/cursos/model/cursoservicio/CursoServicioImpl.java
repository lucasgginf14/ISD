package es.udc.ws.app.cursos.model.cursoservicio;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.cursos.model.curso.SqlCursoDao;
import es.udc.ws.app.cursos.model.curso.SqlCursoDaoFactory;
import es.udc.ws.app.cursos.model.cursoservicio.exceptions.*;     
import es.udc.ws.app.cursos.model.inscripcion.Inscripcion;        
import es.udc.ws.app.cursos.model.inscripcion.SqlInscripcionDao;      
import es.udc.ws.app.cursos.model.inscripcion.SqlInscripcionDaoFactory;       
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.sql.DataSourceLocator;
import es.udc.ws.util.validation.PropertyValidator;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;     
import java.util.List;
import java.util.Objects;

import static es.udc.ws.app.cursos.model.util.ModelConstants.*;

public class CursoServicioImpl implements CursoServicio{

    private final DataSource dataSource;
    private SqlCursoDao cursoDao = null;
    private SqlInscripcionDao inscripcionDao = null;

    public CursoServicioImpl(){
        dataSource = DataSourceLocator.getDataSource(APP_DATA_SOURCE);
        cursoDao = SqlCursoDaoFactory.getDao();
        inscripcionDao = SqlInscripcionDaoFactory.getDao();
    }

    private void validateDateComienzoCurso(String propertyName, LocalDateTime fecha_comienzo, LocalDateTime fecha_alta) throws InputValidationException{

        if(fecha_comienzo == null)
            throw new InputValidationException("Valor de  " + propertyName + " inválido, es nulo " + fecha_comienzo);

        LocalDate alta = fecha_alta.toLocalDate();
        LocalDate comienzo = fecha_comienzo.toLocalDate();

        if (comienzo.isBefore(alta) || comienzo.isBefore(alta.plusDays(15))){
            throw new InputValidationException("Valor de " + propertyName + " inválido, no es al menos 15 dias posterior a la fecha de alta " + fecha_comienzo);
        }

    }

    private void validateDate(String propertyName, LocalDateTime fecha) throws InputValidationException{

        if(fecha == null)
            throw new InputValidationException("Valor de  " + propertyName + " inválido, es nulo " + fecha);

    }

    private void validarCurso(Curso curso) throws InputValidationException{

        PropertyValidator.validateMandatoryString("nombre_curso", curso.getNombre_curso());
        PropertyValidator.validateMandatoryString("localidad", curso.getLocalidad());
        validateDateComienzoCurso("fecha_comienzo", curso.getFecha_comienzo(), curso.getFecha_alta());
        PropertyValidator.validateLong("max_plazas", curso.getMax_plazas(), MIN_PALZAS, MAX_PALZAS);
        PropertyValidator.validateDouble("precio", curso.getPrecio(), 0, MAX_PRICE);

    }

    @Override
    public Curso addCurso(Curso curso) throws InputValidationException{

        curso.setFecha_alta(LocalDateTime.now());
        curso.setPlazas_disponibles(curso.getMax_plazas());

        validarCurso(curso);

        try (Connection connection = dataSource.getConnection()) {

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                Curso cursoCreado = cursoDao.create(connection, curso);

                connection.commit();

                return cursoCreado;

            }catch (SQLException e){
                connection.rollback();
                throw new RuntimeException(e);
            }catch (RuntimeException | Error e){
                connection.rollback();
                throw e;
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    @Override
    public Curso findCurso(Long curso_id) throws InstanceNotFoundException {

        try (Connection connection = dataSource.getConnection()){
            return cursoDao.find(connection, curso_id);
        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Curso> findCursoLista(String localidad, LocalDateTime fecha) throws InputValidationException{

        PropertyValidator.validateMandatoryString("localidad", localidad);
        validateDate("fecha", fecha);

        try (Connection connection = dataSource.getConnection()) {

            return cursoDao.findByFechayLocalidad(connection, localidad, fecha);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Inscripcion inscribirse(String email, String tarjeta, Long cursoId) throws InstanceNotFoundException, InputValidationException, CursoYaComenzadoException, CursoLlenoException{

        LocalDateTime fechaInscripcion = LocalDateTime.now().withNano(0);
        PropertyValidator.validateCreditCard(tarjeta);
        PropertyValidator.validateMandatoryString("email", email);

        try (Connection connection = dataSource.getConnection()){

            try {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                Curso curso = cursoDao.find(connection, cursoId);

                if (curso.getPlazas_disponibles() == 0){
                    throw new CursoLlenoException(curso.getCurso_id());
                }

                if (curso.getFecha_comienzo().toLocalDate().isBefore(LocalDateTime.now().toLocalDate())){
                    throw new CursoYaComenzadoException(curso.getCurso_id(), curso.getFecha_comienzo());
                }

                Inscripcion inscripcion = inscripcionDao.create(connection, new Inscripcion(curso.getCurso_id(), tarjeta, email, fechaInscripcion));

                curso.setPlazas_disponibles(curso.getPlazas_disponibles()-1);
                cursoDao.update(connection, curso);

                connection.commit();

                return inscripcion;

            } catch (InstanceNotFoundException e) {
                connection.commit();
                throw e;
            } catch (SQLException e) {
                connection.rollback();
                throw new RuntimeException(e);
            } catch (RuntimeException | Error e) {
                connection.rollback();
                throw e;
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void cancelarInscripcion(Long inscripcion_id, String email) throws InputValidationException, InstanceNotFoundException, MenosDe7DiasException, CancelacionRefusedException, AlreadyCanceledException{

        LocalDateTime fecha = LocalDateTime.now().withNano(0);
        PropertyValidator.validateMandatoryString("email", email);

        try (Connection connection = dataSource.getConnection()){

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                Inscripcion inscripcion = inscripcionDao.find(connection, inscripcion_id);

                if (!Objects.equals(inscripcion.getEmail(), email)){
                    throw new CancelacionRefusedException(inscripcion.getInscripcionId(), inscripcion.getEmail(), inscripcion.getCursoId());
                }

                if (inscripcion.getFechaCancelacion() != null){
                    throw new AlreadyCanceledException(inscripcion.getInscripcionId(), inscripcion.getEmail(), inscripcion.getCursoId());
                }

                Curso curso = cursoDao.find(connection, inscripcion.getCursoId());

                if (LocalDateTime.now().until(curso.getFecha_comienzo(), ChronoUnit.DAYS) < 7){
                    throw new MenosDe7DiasException(inscripcion.getInscripcionId(), inscripcion.getEmail(), inscripcion.getCursoId(), curso.getFecha_comienzo(), LocalDateTime.now());
                }

                inscripcion.setFechaCancelacion(fecha);

                inscripcionDao.update(connection, inscripcion);

                curso.setPlazas_disponibles(curso.getPlazas_disponibles()+1);
                cursoDao.update(connection, curso);

                connection.commit();

            }catch (InstanceNotFoundException e){
                connection.commit();
                throw e;
            } catch (MenosDe7DiasException e){
                connection.commit();
                throw e;
            } catch (CancelacionRefusedException e){
                connection.commit();
                throw e;
            } catch (AlreadyCanceledException e){
                connection.commit();
                throw e;
            }catch (SQLException e){
                connection.rollback();
                throw new RuntimeException(e);
            } catch (RuntimeException | Error e){
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Inscripcion> getInscripciones(String email) throws InputValidationException{

        PropertyValidator.validateMandatoryString("email", email);

        try (Connection connection = dataSource.getConnection()){

            return inscripcionDao.get_all(connection, email);

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }


}
