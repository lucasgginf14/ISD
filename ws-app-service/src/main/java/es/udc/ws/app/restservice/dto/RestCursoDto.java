package es.udc.ws.app.restservice.dto;

public class RestCursoDto {

    private Long cursoId;
    private String nombreCurso;
    private String localidad;
    private String fechaComienzo;
    private int PlazasTotales;
    private int PlazasDisponibles;
    private double precio;

    public RestCursoDto(){
    }

    public RestCursoDto(Long cursoId, double precio, int plazasDisponibles, int plazasTotales, String fechaComienzo, String localidad, String nombreCurso) {
        this.cursoId = cursoId;
        this.precio = precio;
        PlazasDisponibles = plazasDisponibles;
        PlazasTotales = plazasTotales;
        this.fechaComienzo = fechaComienzo;
        this.localidad = localidad;
        this.nombreCurso = nombreCurso;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getPlazasDisponibles() {
        return PlazasDisponibles;
    }

    public void setPlazasDisponibles(int plazasDisponibles) {
        PlazasDisponibles = plazasDisponibles;
    }

    public int getPlazasTotales() {
        return PlazasTotales;
    }

    public void setPlazasTotales(int plazasTotales) {
        PlazasTotales = plazasTotales;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getFechaComienzo() {
        return fechaComienzo;
    }

    public void setFechaComienzo(String fechaComienzo) {
        this.fechaComienzo = fechaComienzo;
    }

    @Override
    public String toString() {
        return "CursoDtoRest [" +
                "cursoId=" + cursoId +
                ", nombreCurso=" + nombreCurso +
                ", localidad=" + localidad +
                ", fechaComienzo=" + fechaComienzo +
                ", PlazasTotales=" + PlazasTotales +
                ", PlazasDisponibles=" + PlazasDisponibles +
                ", precio=" + precio +
                ']';
    }
}
