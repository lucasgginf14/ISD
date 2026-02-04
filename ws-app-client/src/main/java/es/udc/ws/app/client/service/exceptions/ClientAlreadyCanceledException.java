package es.udc.ws.app.client.service.exceptions;

public class ClientAlreadyCanceledException extends Exception {

    private final Long inscriptionId;
    private final Long cursoId;
    private final String email;

    public ClientAlreadyCanceledException(Long inscriptionId, String email, Long cursoId) {
        super("La inscripcion con ID " + inscriptionId + " al curso " + cursoId +
                " por el usuario " + email + " ya ha sido cancelada con anterioridad");
        this.inscriptionId = inscriptionId;
        this.cursoId = cursoId;
        this.email = email;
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
}
