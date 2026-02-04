package es.udc.ws.app.cursos.model.curso;

import es.udc.ws.util.exceptions.InstanceNotFoundException;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public abstract class AbstractSqlCursoDao implements SqlCursoDao{

    protected AbstractSqlCursoDao(){
    }

    @Override
    public void remove(Connection connection, Long curso_id) throws InstanceNotFoundException {

        String peticionStr = "DELETE FROM Curso WHERE" + " curso_id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(peticionStr)){

            int i = 1;
            preparedStatement.setLong(i++, curso_id);

            int filasEliminadas = preparedStatement.executeUpdate();

            if (filasEliminadas == 0){
                throw new InstanceNotFoundException(curso_id, Curso.class.getName());
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

    @Override
    public Curso find(Connection connection, Long curso_id) throws InstanceNotFoundException{

        String peticionStr = "SELECT nombre_curso, localidad, fecha_alta, fecha_comienzo, max_plazas, plazas_disponibles, precio FROM Curso WHERE curso_id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(peticionStr)){

            int i = 1;
            preparedStatement.setLong(i++, curso_id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (!resultSet.next()){
                throw new InstanceNotFoundException(curso_id, Curso.class.getName());
            }

            i = 1;
            String nombre_curso = resultSet.getString(i++);
            String localidad = resultSet.getString(i++);
            Timestamp creationDate = resultSet.getTimestamp(i++);
            Timestamp beginDate = resultSet.getTimestamp(i++);
            int max_plazas = resultSet.getInt(i++);
            int disp_plazas = resultSet.getInt(i++);
            int precio = resultSet.getInt(i++);

            LocalDateTime fechaComienzo = beginDate.toLocalDateTime();
            LocalDateTime fechaAlta = creationDate.toLocalDateTime();

            return new Curso(nombre_curso, localidad, fechaComienzo, max_plazas, precio, curso_id, fechaAlta, disp_plazas);

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Curso> findByFechayLocalidad(Connection connection, String localidad, LocalDateTime fecha) {

        String peticionStr = "SELECT curso_id, nombre_curso, localidad, fecha_alta, fecha_comienzo, max_plazas, plazas_disponibles, precio " +
                "FROM Curso WHERE localidad = ? AND fecha_comienzo >= ? ORDER BY fecha_comienzo";

        try (PreparedStatement preparedStatement = connection.prepareStatement(peticionStr)) {

            int i = 1;
            preparedStatement.setString(i++, localidad);
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(fecha));

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                List<Curso> cursos = new ArrayList<>();

                while (resultSet.next()) {
                    i = 1;
                    Long curso_id = resultSet.getLong(i++);
                    String nombre_curso = resultSet.getString(i++);
                    String localidad_encontrada = resultSet.getString(i++);
                    Timestamp creationDate = resultSet.getTimestamp(i++);
                    Timestamp beginDate = resultSet.getTimestamp(i++);
                    int max_plazas = resultSet.getInt(i++);
                    int disp_plazas = resultSet.getInt(i++);
                    int precio = resultSet.getInt(i++);

                    LocalDateTime fechaComienzo = beginDate.toLocalDateTime();
                    LocalDateTime fechaAlta = creationDate.toLocalDateTime();
                    Curso curso = new Curso(nombre_curso, localidad_encontrada, fechaComienzo, max_plazas, precio, curso_id, fechaAlta, disp_plazas);
                    cursos.add(curso);
                }
                return cursos;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Connection connection, Curso curso) throws InstanceNotFoundException{

        String querystring = "UPDATE Curso SET nombre_curso = ?, localidad = ?, fecha_alta = ?, fecha_comienzo = ?, max_plazas = ?, plazas_disponibles = ?, precio = ? WHERE curso_id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(querystring)){

            int i = 1;
            preparedStatement.setString(i++, curso.getNombre_curso());
            preparedStatement.setString(i++, curso.getLocalidad());
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(curso.getFecha_alta()));
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(curso.getFecha_comienzo()));
            preparedStatement.setInt(i++, curso.getMax_plazas());
            preparedStatement.setInt(i++, curso.getPlazas_disponibles());
            preparedStatement.setDouble(i++, curso.getPrecio());
            preparedStatement.setLong(i++, curso.getCurso_id());

            int filasActualizadas = preparedStatement.executeUpdate();

            if (filasActualizadas == 0){
                throw new InstanceNotFoundException(curso.getCurso_id(), Curso.class.getName());
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

}
