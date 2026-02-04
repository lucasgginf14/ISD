package es.udc.ws.app.cursos.model.cursoservicio.exceptions;

public class CursoLlenoException extends Exception {

    private final Long cursoId;

    public CursoLlenoException(Long cursoId) {
        super("El curso con ID " + cursoId + " está completo.");
        this.cursoId = cursoId;
    }

    public Long getCursoId() {
        return cursoId;
    }
}
