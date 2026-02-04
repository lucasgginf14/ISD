package es.udc.ws.app.cursos.model.inscripcion;

import es.udc.ws.util.exceptions.InstanceNotFoundException;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractSqlInscripcionDao implements SqlInscripcionDao{

    protected AbstractSqlInscripcionDao(){
    }

    @Override
    public Inscripcion find(Connection connection, Long inscripcionId) throws InstanceNotFoundException {

        String queryString = "SELECT inscripcionId, curso_id, tarjeta_banco, email, fecha_inscripcion, fecha_cancelar " +
                "FROM Inscripcion WHERE inscripcionId = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(queryString)){

            int i = 1;
            preparedStatement.setLong(i++, inscripcionId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if(!resultSet.next()){
                throw new InstanceNotFoundException(inscripcionId, Inscripcion.class.getName());
            }

            i = 1;
            Long inscripcionIdFound = resultSet.getLong(i++);
            Long cursoId = resultSet.getLong(i++);
            String tarjeta_banco = resultSet.getString(i++);
            String email = resultSet.getString(i++);
            Timestamp fecha_inscripcion_timestamp = resultSet.getTimestamp(i++);
            Timestamp fecha_cancelacion_timestamp = resultSet.getTimestamp(i++);

            LocalDateTime fecha_inscripcion = fecha_inscripcion_timestamp.toLocalDateTime();
            LocalDateTime fecha_cancelacion =
                    fecha_cancelacion_timestamp != null ? fecha_cancelacion_timestamp.toLocalDateTime() : null;

            return new Inscripcion(inscripcionIdFound, cursoId, tarjeta_banco, email, fecha_inscripcion, fecha_cancelacion);

        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void remove(Connection connection, Long inscriptionId) throws InstanceNotFoundException{

        String query = "DELETE FROM Inscripcion WHERE inscripcionId = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)){

            int i = 1;
            preparedStatement.setLong(i++, inscriptionId);

            int filasBorradas = preparedStatement.executeUpdate();

            if(filasBorradas == 0){
                throw new InstanceNotFoundException(inscriptionId, Inscripcion.class.getName());
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Inscripcion> get_all(Connection connection, String email){

        String queryString = "SELECT inscripcionId, curso_id, tarjeta_banco, email, fecha_inscripcion, fecha_cancelar " +
                "FROM Inscripcion WHERE email = ? ORDER BY fecha_inscripcion DESC, inscripcionId DESC";

        try (PreparedStatement preparedStatement = connection.prepareStatement(queryString)){

            int i = 1;
            preparedStatement.setString(i++, email);

            try(ResultSet resultSet = preparedStatement.executeQuery()){

                List<Inscripcion> inscripcions = new ArrayList<>();

                while (resultSet.next()){
                    i = 1;
                    Long inscripcionId = resultSet.getLong(i++);
                    Long curso_id = resultSet.getLong(i++);
                    String tarjeta = resultSet.getString(i++);
                    String email_in_bd = resultSet.getString(i++);

                    Timestamp inscrip = resultSet.getTimestamp(i++);
                    Timestamp inscripc_cancl = resultSet.getTimestamp(i++);

                    LocalDateTime fecha_inscripcion = inscrip.toLocalDateTime();
                    LocalDateTime fecha_cancelacion =
                            inscripc_cancl != null ? inscripc_cancl.toLocalDateTime() : null;

                    Inscripcion inscripcion = new Inscripcion(inscripcionId, curso_id, tarjeta, email_in_bd, fecha_inscripcion, fecha_cancelacion);
                    inscripcions.add(inscripcion);
                }
                return inscripcions;
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void update(Connection connection, Inscripcion inscripcion) throws InstanceNotFoundException{

        String queryStr = "UPDATE Inscripcion SET curso_id = ?, tarjeta_banco = ?, email = ?, fecha_inscripcion = ?, fecha_cancelar = ? WHERE inscripcionId = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement((queryStr))){

            int i = 1;
            preparedStatement.setLong(i++, inscripcion.getCursoId());
            preparedStatement.setString(i++, inscripcion.getTarjetaBancaria());
            preparedStatement.setString(i++, inscripcion.getEmail());
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(inscripcion.getFechaInscripcion()));
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(inscripcion.getFechaCancelacion()));
            preparedStatement.setLong(i++, inscripcion.getInscripcionId());

            int filasActualizadas = preparedStatement.executeUpdate();

            if (filasActualizadas == 0){
                throw new InstanceNotFoundException(inscripcion.getCursoId(), Inscripcion.class.getName());
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

}
