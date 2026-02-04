package es.udc.ws.app.cursos.model.cursoservicio;

import es.udc.ws.app.cursos.model.curso.Curso;
import es.udc.ws.app.cursos.model.cursoservicio.exceptions.*;
import es.udc.ws.app.cursos.model.inscripcion.Inscripcion;
import es.udc.ws.util.exceptions.InputValidationException;
import es.udc.ws.util.exceptions.InstanceNotFoundException;
import java.time.LocalDateTime;
import java.util.List;

public interface CursoServicio {

    public Curso addCurso(Curso curso) throws InputValidationException;

    public Curso findCurso(Long curso_id) throws InstanceNotFoundException;

    public List<Curso> findCursoLista(String localidad, LocalDateTime fecha) throws InputValidationException;

    public Inscripcion inscribirse(String email, String tarjeta, Long cursoId) throws InstanceNotFoundException, InputValidationException, CursoYaComenzadoException, CursoLlenoException;

    public void cancelarInscripcion(Long inscripcion_id, String email) throws InputValidationException, InstanceNotFoundException, MenosDe7DiasException, CancelacionRefusedException, AlreadyCanceledException;

    public List<Inscripcion> getInscripciones(String email) throws InputValidationException;

}
