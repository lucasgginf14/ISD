package es.udc.ws.app.cursos.model.curso;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;

import es.udc.ws.util.exceptions.InstanceNotFoundException;

public interface SqlCursoDao {

    public Curso create(Connection connection, Curso curso);

    public Curso find(Connection connection, Long curso_id) throws InstanceNotFoundException;

    public List<Curso> findByFechayLocalidad(Connection connection, String localidad, LocalDateTime fecha); //necesarias excepciones? IVE INFE

    public void remove(Connection connection, Long curso_id) throws InstanceNotFoundException;

    public void update(Connection connection, Curso curso) throws InstanceNotFoundException;
}
