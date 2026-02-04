package es.udc.ws.app.client.service.exceptions;

import java.time.LocalDateTime;

public class ClientCursoYaComenzadoException extends Exception {

    private final Long cursoId;
    private final LocalDateTime fechaInicio;

    public ClientCursoYaComenzadoException(Long cursoId, LocalDateTime fechaInicio) {
        super("El curso con ID " + cursoId + " ya ha comenzado el " + fechaInicio + ".");
        this.cursoId = cursoId;
        this.fechaInicio = fechaInicio;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }
}
