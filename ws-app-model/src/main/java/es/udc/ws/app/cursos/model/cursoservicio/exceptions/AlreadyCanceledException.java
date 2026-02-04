package es.udc.ws.app.cursos.model.cursoservicio.exceptions;

public class AlreadyCanceledException extends Exception {

    private final Long inscriptionId;
    private final Long cursoId;
    private final String email;

    public AlreadyCanceledException(Long inscriptionId, String email, Long cursoId) {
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
