package es.udc.ws.app.cursos.model.inscripcion;

import es.udc.ws.util.exceptions.InstanceNotFoundException;

import java.sql.Connection;
import java.util.List;

public interface SqlInscripcionDao {

    public Inscripcion create(Connection connection, Inscripcion inscripcion);

    public Inscripcion find(Connection connection, Long inscripcionId) throws InstanceNotFoundException;

    public void remove(Connection connection, Long inscripcionId) throws InstanceNotFoundException;

    public List<Inscripcion> get_all(Connection connection, String email);

    public void update(Connection connection, Inscripcion inscripcion) throws InstanceNotFoundException; //necesario para cancelarInscripcion
}
