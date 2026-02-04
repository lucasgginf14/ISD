package es.udc.ws.app.cursos.model.curso;

import java.sql.*;

public class Jdbc3CcSqlCursoDao extends AbstractSqlCursoDao{

    @Override
    public Curso create(Connection connection, Curso curso){

        String peticionStr = "INSERT INTO Curso"
                + " (nombre_curso, localidad, fecha_alta, fecha_comienzo, max_plazas, plazas_disponibles, precio)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(peticionStr, Statement.RETURN_GENERATED_KEYS)){

            int i = 1;
            preparedStatement.setString(i++, curso.getNombre_curso());
            preparedStatement.setString(i++, curso.getLocalidad());
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(curso.getFecha_alta()));
            preparedStatement.setTimestamp(i++, Timestamp.valueOf(curso.getFecha_comienzo()));
            preparedStatement.setInt(i++, curso.getMax_plazas());
            preparedStatement.setInt(i++, curso.getPlazas_disponibles());
            preparedStatement.setDouble(i++, curso.getPrecio());

            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();

            if (!resultSet.next()){
                throw new SQLException("JDBC driver did not return generated key.");
            }

            Long curso_id = resultSet.getLong(1);

            return new Curso(curso.getNombre_curso(), curso.getLocalidad(), curso.getFecha_comienzo(), curso.getMax_plazas(), curso.getPrecio(), curso_id, curso.getFecha_alta(), curso.getPlazas_disponibles());

        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }

}
