package es.udc.ws.app.client.service.dto;

import java.time.LocalDateTime;

public class ClientCursoDto {

    private Long cursoId;
    private String nombre;
    private String localidad;
    private double precio;
    private LocalDateTime fechaInicio;
    private int plazasTotales;
    private int plazasReservadas;

    public ClientCursoDto() {
    }

    public ClientCursoDto(String nombre, String localidad, double precio, LocalDateTime fechaInicio, int plazasTotales){

        this.nombre = nombre;
        this.localidad = localidad;
        this.precio = precio;
        this.fechaInicio = fechaInicio;
        this.plazasTotales = plazasTotales;

    }

    public ClientCursoDto(Long cursoId, String nombre, String localidad, double precio, LocalDateTime fechaInicio, int plazasTotales, int plazasReservadas) {
        this(nombre, localidad, precio, fechaInicio, plazasTotales);
        this.cursoId = cursoId;
        this.plazasReservadas = plazasReservadas;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public int getPlazasReservadas() {
        return plazasReservadas;
    }

    public void setPlazasReservadas(int plazasReservadas) {
        this.plazasReservadas = plazasReservadas;
    }

    public int getPlazasTotales() {
        return plazasTotales;
    }

    public void setPlazasTotales(int plazasTotales) {
        this.plazasTotales = plazasTotales;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "ClientCursoDto [" +
                "cursoId=" + cursoId +
                ", nombre=" + nombre +
                ", localidad=" + localidad +
                ", precio=" + precio +
                ", fechaInicio=" + fechaInicio +
                ", plazasTotales=" + plazasTotales +
                ", plazasReservadas=" + plazasReservadas +
                ']';
    }
}
