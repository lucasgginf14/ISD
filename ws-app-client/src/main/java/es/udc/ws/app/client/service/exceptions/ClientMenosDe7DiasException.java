package es.udc.ws.app.client.service.exceptions;

import java.time.LocalDateTime;

public class ClientMenosDe7DiasException extends Exception {

    private final Long inscriptionId;
    private final Long cursoId;
    private final String email;
    private final LocalDateTime fecha_inicio;
    private final LocalDateTime fecha_actual;

    public ClientMenosDe7DiasException(Long inscriptionId, String email, Long cursoId, LocalDateTime fecha_inicio, LocalDateTime fecha_actual) {
        super("La inscripcion con ID " + inscriptionId + " al curso " + cursoId +
                " por el usuario " + email + " no se ha podido cancelar pues este comienza en menos de 7 dias "
                + fecha_inicio + " y hoy es " + fecha_actual);
        this.inscriptionId = inscriptionId;
        this.cursoId = cursoId;
        this.email = email;
        this.fecha_inicio = fecha_inicio;
        this.fecha_actual  =fecha_actual;
    }

    public Long getInscriptionId() {
        return inscriptionId;
    }

    public String getEmail() {
        return email;
    }

    public Long getCursoId(){
        return cursoId;
    }

    public LocalDateTime getFecha_inicio() {
        return fecha_inicio;
    }

    public LocalDateTime getFecha_actual() {
        return fecha_actual;
    }
}
