package es.udc.ws.app.test.model.appservice;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.cursos.model.curso.SqlCursoDao;
import es.udc.ws.app.cursos.model.curso.SqlCursoDaoFactory;
import es.udc.ws.app.cursos.model.cursoservicio.CursoServicio;
import es.udc.ws.app.cursos.model.cursoservicio.CursoServicioFactory;
import es.udc.ws.app.cursos.model.cursoservicio.exceptions.*;
import es.udc.ws.app.cursos.model.inscripcion.*;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import es.udc.ws.util.sql.DataSourceLocator;
import es.udc.ws.util.sql.SimpleDataSource;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.sql.DataSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static es.udc.ws.app.cursos.model.util.ModelConstants.APP_DATA_SOURCE;
import static org.junit.jupiter.api.Assertions.*;

public class AppServiceTest {

    private final Long CURSO_ID_INVALIDO = -1L;
    private final Long INSCRIPCION_ID_INVALIDO = -1L;
    private final String EMAIL = "m.lamasa@udc.es";
    private final String TARJETA_DE_CREDITO_VALIDA = "1234567890123456";
    private final String TARJETA_DE_CREDITO_INVALIDA = "";

    private static CursoServicio cursoServicio = null;
    private static SqlCursoDao cursoDao = null;
    private static SqlInscripcionDao inscripcionDao = null;

    @BeforeAll
    public static void init(){

        DataSource dataSource = new SimpleDataSource();

        DataSourceLocator.addDataSource(APP_DATA_SOURCE, dataSource);

        cursoServicio = CursoServicioFactory.getServicio();

        cursoDao = SqlCursoDaoFactory.getDao();

        inscripcionDao = SqlInscripcionDaoFactory.getDao();
    }

    private Curso getCursoValido(String nombre){
        LocalDateTime creation = LocalDateTime.now().plusDays(30);
        LocalDateTime alta = LocalDateTime.now();
        return new Curso(nombre, "coruña", creation, 10, 1000, 50L, alta, 10);
    }

    private Curso getCursoValido(){
        LocalDateTime creation = LocalDateTime.now().plusDays(30);
        LocalDateTime alta = LocalDateTime.now();
        return new Curso("Fotografia", "lugo", creation, 5, 5000, 50L, alta, 5);
    }

    private Curso crearCurso(Curso curso){

        Curso newCurso = null;
        try {
            newCurso = cursoServicio.addCurso(curso);
        } catch (InputValidationException e){
            throw new RuntimeException(e);
        }

        return newCurso;

    }

    private void removeCurso(Long curso_id){

        DataSource dataSource = DataSourceLocator.getDataSource(APP_DATA_SOURCE);

        try (Connection connection = dataSource.getConnection()){

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                cursoDao.remove(connection, curso_id);

                connection.commit();

            } catch (InstanceNotFoundException e){
                connection.commit();
                throw e;
            } catch (SQLException e){
                connection.rollback();
                throw new RuntimeException(e);
            } catch (RuntimeException | Error e){
                connection.rollback();
                throw e;
            }

        } catch (SQLException | InstanceNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    private void removeInscripcion(Long inscripcion_id){

        DataSource dataSource = DataSourceLocator.getDataSource(APP_DATA_SOURCE);

        try (Connection connection = dataSource.getConnection()){

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                inscripcionDao.remove(connection, inscripcion_id);

                connection.commit();

            } catch (InstanceNotFoundException e){
                connection.commit();
                throw e;
            } catch (SQLException e){
                connection.rollback();
                throw new RuntimeException(e);
            } catch (RuntimeException | Error e){
                connection.rollback();
                throw e;
            }

        } catch (SQLException | InstanceNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    private Inscripcion find(Long inscripcion_id){

        DataSource dataSource = DataSourceLocator.getDataSource(APP_DATA_SOURCE);

        try (Connection connection = dataSource.getConnection()){

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                Inscripcion inscripcion = inscripcionDao.find(connection, inscripcion_id);

                connection.commit();

                return inscripcion;

            } catch (SQLException | InstanceNotFoundException e) {
                throw new RuntimeException(e);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Curso upate(Curso curso){

        DataSource dataSource = DataSourceLocator.getDataSource(APP_DATA_SOURCE);

        try (Connection connection = dataSource.getConnection()) {

            try {

                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                cursoDao.update(connection, curso);

                connection.commit();

                return curso;

            } catch (InstanceNotFoundException e) {
                connection.commit();
                throw new RuntimeException(e);
            } catch (SQLException e) {
                connection.rollback();
                throw new RuntimeException(e);
            } catch (RuntimeException | Error e) {
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Test
    public void testAddCursoYFindbyId() throws InputValidationException{

        Curso curso = getCursoValido();
        Curso cursoNuevo = null;

        try {

            LocalDateTime fechaAntesCreacion = LocalDateTime.now().withNano(0);

            cursoNuevo = cursoServicio.addCurso(curso);

            LocalDateTime fechaDespuesCreacion = LocalDateTime.now().withNano(0);

            Curso cursoEncontrado = cursoServicio.findCurso(cursoNuevo.getCurso_id());

            assertEquals(cursoNuevo, cursoEncontrado);
            assertEquals(cursoEncontrado.getNombre_curso(), curso.getNombre_curso());
            assertEquals(cursoEncontrado.getLocalidad(), curso.getLocalidad());
            assertEquals(cursoEncontrado.getMax_plazas(), curso.getMax_plazas());
            assertEquals(cursoEncontrado.getPlazas_disponibles(), curso.getPlazas_disponibles());
            assertEquals(cursoEncontrado.getPrecio(), curso.getPrecio());
            assertTrue(((!cursoEncontrado.getFecha_alta().isBefore(fechaAntesCreacion)) &&
                    (!curso.getFecha_alta().isAfter(fechaDespuesCreacion))));
            assertEquals(cursoEncontrado.getFecha_comienzo(), curso.getFecha_comienzo());

        } catch (InstanceNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if (cursoNuevo != null){
                removeCurso(cursoNuevo.getCurso_id());
            }
        }

    }

    @Test
    public void testAddCursoInvalid(){

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setNombre_curso(null);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setNombre_curso("");
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setLocalidad(null);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setLocalidad("");
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setPrecio(-1);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setPrecio(1000000000);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setMax_plazas(-1);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            LocalDateTime creacion_incorrecta = LocalDateTime.parse("2000-10-17T10:30:55");
            curso.setFecha_comienzo(creacion_incorrecta);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

        assertThrows(InputValidationException.class, () -> {
            Curso curso = getCursoValido();
            curso.setFecha_comienzo(null);
            Curso cursoAdded = cursoServicio.addCurso(curso);
            removeCurso(cursoAdded.getCurso_id());
        });

    }

    @Test
    public void testFindIdInexistente(){
        assertThrows(InstanceNotFoundException.class, () -> cursoServicio.findCurso(CURSO_ID_INVALIDO));
    }

    @Test
    public void testFindCursoLista() {

        List<Curso> cursos = new LinkedList<Curso>();

        Curso curso1 = getCursoValido("ISD");
        Curso curso2 = getCursoValido("IPM");
        Curso curso3 = getCursoValido("LSI");

        curso1.setFecha_comienzo(LocalDateTime.parse("2039-10-17T10:30:55"));
        curso2.setFecha_comienzo(LocalDateTime.parse("2038-10-17T10:30:55"));
        curso3.setFecha_comienzo(LocalDateTime.parse("2025-10-17T10:30:55"));

        curso1 = crearCurso(curso1);
        curso2 = crearCurso(curso2);
        curso3 = crearCurso(curso3);

        cursos.add(curso3);
        cursos.add(curso2);
        cursos.add(curso1);

        try {

            List<Curso> foundCursos = cursoServicio.findCursoLista("coruña", LocalDateTime.parse("2010-10-17T10:30:55"));
            assertEquals(cursos, foundCursos);

            foundCursos = cursoServicio.findCursoLista("valencia", LocalDateTime.parse("2010-10-17T10:30:55"));
            assertEquals(0, foundCursos.size());

            foundCursos = cursoServicio.findCursoLista("coruña", LocalDateTime.parse("2039-10-17T10:30:55"));
            assertEquals(1, foundCursos.size());
            assertEquals(cursos.get(2), foundCursos.getFirst());

            foundCursos = cursoServicio.findCursoLista("coruña", LocalDateTime.parse("2030-10-17T10:30:55"));
            assertEquals(2, foundCursos.size());
            assertEquals(cursos.get(1), foundCursos.getFirst());
            assertEquals(cursos.get(2), foundCursos.get(1));

        } catch (InputValidationException e) {
            throw new RuntimeException(e);
        } finally {
            for (Curso curso : cursos) {
                removeCurso(curso.getCurso_id());
            }
        }

    }

    @Test
    void testFindCursoListaException(){
        assertThrows(InputValidationException.class, () -> {
            cursoServicio.findCursoLista("", LocalDateTime.parse("2010-10-17T10:30:55"));
        });
    }

    @Test
    public void testInscribirse(){

        Curso curso = crearCurso(getCursoValido("Cocina"));
        Inscripcion inscripcionCreada = null;

        try{

            int plazasDips = curso.getPlazas_disponibles();

            LocalDateTime antesInscripcion = LocalDateTime.now().withNano(0);

            Inscripcion inscripcion_add = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());

            LocalDateTime despuesInscripcion = LocalDateTime.now().withNano(0);

            inscripcionCreada = find(inscripcion_add.getInscripcionId());

            Curso curso1 = cursoServicio.findCurso(inscripcionCreada.getCursoId());

            int plazasDispPostInscrip = curso1.getPlazas_disponibles();

            assertEquals(plazasDispPostInscrip, plazasDips-1);
            assertEquals(inscripcionCreada.getInscripcionId(), inscripcion_add.getInscripcionId());
            assertEquals(TARJETA_DE_CREDITO_VALIDA, inscripcionCreada.getTarjetaBancaria());
            assertEquals(EMAIL, inscripcionCreada.getEmail());
            assertEquals(curso.getCurso_id(), inscripcionCreada.getCursoId());

            assertTrue(((!inscripcionCreada.getFechaInscripcion().isBefore(antesInscripcion)) &&
                    (!inscripcionCreada.getFechaInscripcion().isAfter(despuesInscripcion))));

            assertNull(inscripcionCreada.getFechaCancelacion());

        } catch (CursoYaComenzadoException | CursoLlenoException | InputValidationException |
                 InstanceNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if (inscripcionCreada != null){
                removeInscripcion(inscripcionCreada.getInscripcionId());
            }
            removeCurso(curso.getCurso_id());
        }

    }

    @Test
    public void testInscribirseConTarjetaInvalida(){

        Curso curso = crearCurso(getCursoValido("Carnet B"));

        try{
            assertThrows(InputValidationException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_INVALIDA, curso.getCurso_id());
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }
    }

    @Test
    public void testInscribirseConEmailInvalido(){

        Curso curso = crearCurso(getCursoValido("Carnet B2"));

        try{
            assertThrows(InputValidationException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse("", TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }
    }

    @Test
    public void testInscribirseACursoInexistente(){

        assertThrows(InstanceNotFoundException.class, () -> {
            Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, CURSO_ID_INVALIDO);
            removeInscripcion(inscripcion.getInscripcionId());
        });
    }

    @Test
    public void testInscribirseACursoYaComenzado(){

        Curso curso = crearCurso(getCursoValido("Paracaidismo"));
        curso.setFecha_comienzo(LocalDateTime.parse("2010-10-17T10:30:55"));
        Curso updated = upate(curso);

        try{
            assertThrows(CursoYaComenzadoException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, updated.getCurso_id());
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(updated.getCurso_id());
        }
    }

    @Test
    public void testInscribirseACursoLleno(){

        Curso curso = crearCurso(getCursoValido("Paracaidismo"));
        curso.setPlazas_disponibles(0);
        Curso updated = upate(curso);

        try{
            assertThrows(CursoLlenoException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, updated.getCurso_id());
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(updated.getCurso_id());
        }

    }


   
    @Test
    public void testCancelarInscripcion(){

        Curso curso = crearCurso(getCursoValido("2º Bach"));
        Inscripcion inscripcion = null;

        try{

            int plazasDispPreInscrip = curso.getPlazas_disponibles();

            LocalDateTime fechaAntesInscripcion = LocalDateTime.now().withNano(0);

            Inscripcion inscrip_add = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());

            LocalDateTime fechaDespuesInscripcion = LocalDateTime.now().withNano(0);

            Curso cursoActualizado = cursoServicio.findCurso(curso.getCurso_id());

            int plazasDispPostInscrip = cursoActualizado.getPlazas_disponibles();

            cursoServicio.cancelarInscripcion(inscrip_add.getInscripcionId(), EMAIL);

            Curso postCancel = cursoServicio.findCurso(cursoActualizado.getCurso_id());

            int plazasDispPostCancel = postCancel.getPlazas_disponibles();

            inscripcion = find(inscrip_add.getInscripcionId());

            assertEquals(plazasDispPreInscrip-1, plazasDispPostInscrip);
            assertEquals(plazasDispPreInscrip, plazasDispPostCancel);
            assertEquals(plazasDispPostInscrip+1, plazasDispPostCancel);

            assertTrue(((!inscripcion.getFechaCancelacion().isBefore(fechaAntesInscripcion)) &&
                    (!inscripcion.getFechaCancelacion().isAfter(fechaDespuesInscripcion))));

            assertNotNull(inscripcion.getFechaCancelacion());

        } catch (CursoYaComenzadoException | CursoLlenoException | InputValidationException | MenosDe7DiasException |
                 InstanceNotFoundException | CancelacionRefusedException | AlreadyCanceledException e) {
            throw new RuntimeException(e);
        }finally {
            if (inscripcion != null){
                removeInscripcion(inscripcion.getInscripcionId());
            }
            removeCurso(curso.getCurso_id());
        }
    }

    @Test
    public void testCancelarInscripcionInputException(){

        Curso curso = crearCurso(getCursoValido("ProII"));

        try{
            assertThrows(InputValidationException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId(), "");
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }

    }

    @Test
    public void testCancelarInscripcionNotFound(){

        Curso curso = crearCurso(getCursoValido("Álgebra"));

        try{
            assertThrows(InstanceNotFoundException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId()+1, EMAIL);
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }

    }

    @Test
    public void testCancelarInscripcionMenos7D(){

        Curso curso = crearCurso(getCursoValido("MD"));
        curso.setFecha_comienzo(LocalDateTime.now().plusDays(5));
        Curso updated = upate(curso);

        try{
            assertThrows(MenosDe7DiasException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, updated.getCurso_id());
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId(), EMAIL);
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(updated.getCurso_id());
        }

    }

    @Test
    public void testCancelarInscripcionCancelacionRefused(){

        Curso curso = crearCurso(getCursoValido("DS"));

        try{
            assertThrows(CancelacionRefusedException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId(), "malicious@donttrust.me");
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }

    }

    @Test
    public void testCancelarInscripcionYaCancelado(){

        Curso curso = crearCurso(getCursoValido("PS"));

        try{
            assertThrows(AlreadyCanceledException.class, () -> {
                Inscripcion inscripcion = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId(), EMAIL);
                cursoServicio.cancelarInscripcion(inscripcion.getInscripcionId(), EMAIL);
                removeInscripcion(inscripcion.getInscripcionId());
            });
        }finally {
            removeCurso(curso.getCurso_id());
        }

    }

    @Test
    public void testGetInscripciones(){

        List<Curso> cursos = new LinkedList<Curso>();

        Curso curso1 = crearCurso(getCursoValido("Matematicas"));
        Curso curso2 = crearCurso(getCursoValido("Lengua inglesa"));
        Curso curso3 = crearCurso(getCursoValido("Galego"));

        cursos.add(curso1);
        cursos.add(curso2);

        try {

            List<Long> inscripcionesIDS = new ArrayList<>();

            for (Curso curso : cursos){
                Inscripcion inscripcionID = cursoServicio.inscribirse(EMAIL, TARJETA_DE_CREDITO_VALIDA, curso.getCurso_id());
                inscripcionesIDS.add(inscripcionID.getInscripcionId());
            }

            List<Inscripcion> FoundInscripciones = new ArrayList<Inscripcion>();

            for (int i = inscripcionesIDS.size()-1; i >= 0; i--){
                Long id = inscripcionesIDS.get(i);
                Inscripcion inscripcion = find(id);
                FoundInscripciones.add(inscripcion);
            }

            List<Inscripcion> inscripciones = cursoServicio.getInscripciones(EMAIL);

            assertEquals(FoundInscripciones, inscripciones);

            Inscripcion InscrpID3 = cursoServicio.inscribirse("juanpedro@udc.es", TARJETA_DE_CREDITO_VALIDA, curso3.getCurso_id());

            List<Inscripcion> inscripcionesJuan = cursoServicio.getInscripciones("juanpedro@udc.es");

            assertEquals(InscrpID3.getInscripcionId(), inscripcionesJuan.getFirst().getInscripcionId());

            assertNotEquals(inscripciones.size(), inscripcionesJuan.size());

            for (Long id : inscripcionesIDS){
                removeInscripcion(id);
            }

            for (Inscripcion idJuan : inscripcionesJuan){
                removeInscripcion(idJuan.getInscripcionId());
            }

        } catch (InstanceNotFoundException | InputValidationException | CursoYaComenzadoException | CursoLlenoException e) {
            throw new RuntimeException(e);
        } finally {
            for (Curso curso : cursos) {
                removeCurso(curso.getCurso_id());
            }
            removeCurso(curso3.getCurso_id());
        }
    }

    @Test
    public void testGetInscripcionesException(){
        assertThrows(InputValidationException.class, () -> cursoServicio.getInscripciones(""));
    }
}
