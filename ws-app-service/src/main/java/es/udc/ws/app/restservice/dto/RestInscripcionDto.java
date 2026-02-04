package es.udc.ws.app.restservice.dto;

public class RestInscripcionDto {

    private Long inscripcionId;
    private Long cursoId;
    private String email;
    private String fechaInscripcion;
    private String fechaCancelacion;
    private String tarjeta4digitos;

    public RestInscripcionDto(){
    }

    public RestInscripcionDto(Long inscripcionId, String tarjeta4digitos, String fechaCancelacion, String fechaInscripcion, String email, Long cursoId) {
        this.inscripcionId = inscripcionId;
        this.tarjeta4digitos = tarjeta4digitos;
        this.fechaCancelacion = fechaCancelacion;
        this.fechaInscripcion = fechaInscripcion;
        this.email = email;
        this.cursoId = cursoId;
    }

    public Long getInscripcionId() {
        return inscripcionId;
    }

    public void setInscripcionId(Long inscripcionId) {
        this.inscripcionId = inscripcionId;
    }

    public String getTarjeta4digitos() {
        return tarjeta4digitos;
    }

    public void setTarjeta4digitos(String tarjeta4digitos) {
        this.tarjeta4digitos = tarjeta4digitos;
    }

    public String getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(String fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public String getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(String fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }
}
