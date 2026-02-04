package es.udc.ws.app.cursos.model.curso;

import java.time.LocalDateTime;
public class Curso {

    private Long curso_id;
    private String nombre_curso;
    private String localidad;
    private LocalDateTime fecha_alta;
    private LocalDateTime fecha_comienzo;
    private int max_plazas;
    private int plazas_disponibles;
    private double precio;

    public Curso(String nombre_curso, String localidad, LocalDateTime fecha_comienzo, int max_plazas, double precio) {
        this.nombre_curso = nombre_curso;
        this.localidad = localidad;
        this.fecha_comienzo = fecha_comienzo.withNano(0);
        this.max_plazas = max_plazas;
        this.plazas_disponibles = max_plazas;
        this.precio = precio;
    }

    public Curso(String nombre_curso, String localidad, LocalDateTime fecha_comienzo, int max_plazas, double precio, Long curso_id) {
        this(nombre_curso, localidad, fecha_comienzo, max_plazas, precio);
        this.curso_id = curso_id;
    }

    public Curso(String nombre_curso, String localidad, LocalDateTime fecha_comienzo, int max_plazas, double precio,Long curso_id, LocalDateTime fecha_alta) {
        this(nombre_curso, localidad, fecha_comienzo, max_plazas, precio, curso_id);
        this.fecha_alta = (fecha_alta != null) ? fecha_alta.withNano(0) : null;
    }

    public Curso(String nombre_curso, String localidad, LocalDateTime fecha_comienzo, int max_plazas, double precio,Long curso_id, LocalDateTime fecha_alta, int plazas_disponibles){
        this(nombre_curso, localidad, fecha_comienzo, max_plazas, precio, curso_id, fecha_alta);
        this.plazas_disponibles = plazas_disponibles;
    }

    public void setFecha_comienzo(LocalDateTime fecha_comienzo) {
        this.fecha_comienzo = (fecha_comienzo != null) ? fecha_comienzo.withNano(0) : null;
    }

    public Long getCurso_id() {
        return curso_id;
    }

    public String getNombre_curso() {
        return nombre_curso;
    }

    public String getLocalidad() {
        return localidad;
    }

    public LocalDateTime getFecha_comienzo() {
        return fecha_comienzo;
    }

    public LocalDateTime getFecha_alta() {
        return fecha_alta;
    }

    public int getMax_plazas() {
        return max_plazas;
    }

    public int getPlazas_disponibles() {
        return plazas_disponibles;
    }

    public double getPrecio() {
        return precio;
    }

    public void setCurso_id(Long curso_id) {
        this.curso_id = curso_id;
    }

    public void setNombre_curso(String nombre_curso) {
        this.nombre_curso = nombre_curso;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public void setFecha_alta(LocalDateTime fecha_alta) {
        this.fecha_alta = (fecha_alta != null) ? fecha_alta.withNano(0) : null;
    }

    public void setMax_plazas(int max_plazas) {
        this.max_plazas = max_plazas;
    }

    public void setPlazas_disponibles(int plazas_disponibles) {
        this.plazas_disponibles = plazas_disponibles;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Curso other = (Curso) obj;
        if (fecha_alta == null) {
            if (other.fecha_alta != null)
                return false;
        } else if (!fecha_alta.equals(other.fecha_alta))
            return false;
        if (fecha_comienzo == null){
            if (other.fecha_comienzo != null)
                return false;
        } else if (!fecha_comienzo.equals(other.fecha_comienzo))
            return false;
        if (localidad == null) {
            if (other.localidad != null)
                return false;
        } else if (!localidad.equals(other.localidad))
            return false;
        if (precio != other.precio)
            return false;
        if (max_plazas != other.max_plazas)
            return false;
        if (plazas_disponibles != other.plazas_disponibles)
            return false;
        if (curso_id == null) {
            if (other.curso_id != null)
                return false;
        } else if (!curso_id.equals(other.curso_id))
            return false;
        if (nombre_curso == null) {
            if (other.nombre_curso != null)
                return false;
        } else if (!nombre_curso.equals(other.nombre_curso))
            return false;
        return true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        long result = 1;
        result = prime * result + ((fecha_alta == null) ? 0 : fecha_alta.hashCode());
        result = prime * result + ((fecha_comienzo == null) ? 0 : fecha_comienzo.hashCode());
        result = prime * result + ((localidad == null) ? 0 : localidad.hashCode());
        result = prime * result + ((nombre_curso == null) ? 0 : nombre_curso.hashCode());
        result = prime * result + Double.doubleToLongBits(precio);
        result = prime * result + plazas_disponibles;
        result = prime * result + max_plazas;
        result = prime * result + ((curso_id == null) ? 0 : curso_id.hashCode());
        return (int)result;
    }
}
