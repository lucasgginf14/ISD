package es.udc.ws.app.cursos.model.inscripcion;

import java.time.LocalDateTime;

public class Inscripcion {

    private Long inscripcionId;
    private Long cursoId;
    private String tarjetaBancaria;
    private String email;
    private LocalDateTime fechaInscripcion;
    private LocalDateTime fechaCancelacion;

    public Inscripcion(Long cursoId, String tarjetaBancaria, String email) {
        this.email = email;
        this.tarjetaBancaria = tarjetaBancaria;
        this.cursoId = cursoId;
    }

    public Inscripcion(Long cursoId, String tarjetaBancaria, String email, LocalDateTime fechaInscripcion) {
        this(cursoId, tarjetaBancaria, email);
        this.fechaInscripcion = fechaInscripcion;
    }

    public Inscripcion(Long cursoId, String tarjetaBancaria, String email, LocalDateTime fechaInscripcion, LocalDateTime fechaCancelacion) {
        this(cursoId, tarjetaBancaria, email, fechaInscripcion);
        this.fechaCancelacion = fechaCancelacion;
    }

    public Inscripcion(Long inscripcionId, Long cursoId, String tarjetaBancaria, String email, LocalDateTime fechaInscripcion, LocalDateTime fechaCancelacion) {
        this(cursoId, tarjetaBancaria, email, fechaInscripcion, fechaCancelacion);
        this.inscripcionId = inscripcionId;
    }

    public LocalDateTime getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDateTime fechaCancelacion) {
        this.fechaCancelacion = (fechaCancelacion != null) ? fechaCancelacion.withNano(0) : null;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDateTime fechaInscripcion) {
        this.fechaInscripcion = (fechaInscripcion != null) ? fechaInscripcion.withNano(0) : null;
    }

    public String getTarjetaBancaria() {
        return tarjetaBancaria;
    }

    public void setTarjetaBancaria(String tarjetaBancaria) {
        this.tarjetaBancaria = tarjetaBancaria;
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

    public Long getInscripcionId() {
        return inscripcionId;
    }

    public void setInscripcionId(Long inscripcionId) {
        this.inscripcionId = inscripcionId;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((tarjetaBancaria == null) ? 0 : tarjetaBancaria.hashCode());
        result = prime * result + ((fechaCancelacion == null) ? 0 : fechaCancelacion.hashCode());
        result = prime * result + ((fechaInscripcion == null) ? 0 : fechaInscripcion.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((cursoId == null) ? 0 : cursoId.hashCode());
        result = prime * result + ((inscripcionId == null) ? 0 : inscripcionId.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Inscripcion other = (Inscripcion) obj;
        if (tarjetaBancaria == null) {
            if (other.tarjetaBancaria != null)
                return false;
        } else if (!tarjetaBancaria.equals(other.tarjetaBancaria))
            return false;
        if (fechaCancelacion == null) {
            if (other.fechaCancelacion != null)
                return false;
        } else if (!fechaCancelacion.equals(other.fechaCancelacion))
            return false;
        if (cursoId == null) {
            if (other.cursoId != null)
                return false;
        } else if (!cursoId.equals(other.cursoId))
            return false;
        if (email == null) {
            if (other.email != null)
                return false;
        } else if (!email.equals(other.email))
            return false;
        if (fechaInscripcion == null) {
            if (other.fechaInscripcion != null)
                return false;
        } else if (!fechaInscripcion.equals(other.fechaInscripcion))
            return false;
        if (inscripcionId == null) {
            if (other.inscripcionId != null)
                return false;
        } else if (!inscripcionId.equals(other.inscripcionId))
            return false;
        return true;
    }

}
