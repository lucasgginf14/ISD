package es.udc.ws.app.client.service.dto;

import java.time.LocalDateTime;

public class ClientInscripcionDto {

    private Long inscripcionId;
    private Long cursoId;
    private String tarjeta4digitos;
    private String email;
    private LocalDateTime fechaInscripcion;
    private LocalDateTime fechaCancelacion;

    public ClientInscripcionDto(){
    }

    public ClientInscripcionDto(LocalDateTime fechaCancelacion, LocalDateTime fechaInscripcion, String email, String tarjeta4digitos, Long cursoId, Long inscripcionId) {
        this.fechaCancelacion = fechaCancelacion;
        this.fechaInscripcion = fechaInscripcion;
        this.email = email;
        this.tarjeta4digitos = tarjeta4digitos;
        this.cursoId = cursoId;
        this.inscripcionId = inscripcionId;
    }

    public Long getInscripcionId() {
        return inscripcionId;
    }

    public void setInscripcionId(Long inscripcionId) {
        this.inscripcionId = inscripcionId;
    }

    public LocalDateTime getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDateTime fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTarjeta4digitos() {
        return tarjeta4digitos;
    }

    public void setTarjeta4digitos(String tarjeta4digitos) {
        this.tarjeta4digitos = tarjeta4digitos;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    @Override
    public String toString() {
        return "ClientInscripcionDto [" +
                "inscripcionId=" + inscripcionId +
                ", cursoId=" + cursoId +
                ", tarjeta4digitos=" + tarjeta4digitos +
                ", email=" + email +
                ", fechaInscripcion=" + fechaInscripcion +
                ", fechaCancelacion=" + fechaCancelacion +
                ']';
    }
}
