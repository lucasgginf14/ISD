package es.udc.ws.app.client.service.exceptions;

public class ClientCursoLlenoException extends Exception {

    private final Long cursoId;

    public ClientCursoLlenoException(Long cursoId) {
        super("El curso con ID " + cursoId + " está completo.");
        this.cursoId = cursoId;
    }

    public Long getCursoId() {
        return cursoId;
    }
}
