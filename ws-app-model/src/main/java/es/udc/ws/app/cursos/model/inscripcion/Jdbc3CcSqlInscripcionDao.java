package es.udc.ws.app.cursos.model.inscripcion;

import java.sql.*;

public class Jdbc3CcSqlInscripcionDao extends AbstractSqlInscripcionDao{

    @Override
    public Inscripcion create(Connection connection, Inscripcion inscripcion){

        String query = "INSERT INTO Inscripcion " +
                "(curso_id, tarjeta_banco, email, fecha_inscripcion, fecha_cancelar)" +
                " VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            int i = 1;
            preparedStatement.setLong(i++, inscripcion.getCursoId());
            preparedStatement.setString(i++, inscripcion.getTarjetaBancaria());
            preparedStatement.setString(i++, inscripcion.getEmail());
            Timestamp fechaInscripcion = Timestamp.valueOf(inscripcion.getFechaInscripcion());
            Timestamp fechaCancel = inscripcion.getFechaCancelacion() != null ? Timestamp.valueOf(inscripcion.getFechaCancelacion()) : null;
            preparedStatement.setTimestamp(i++, fechaInscripcion);
            preparedStatement.setTimestamp(i++, fechaCancel);

            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();

            if(!resultSet.next()){
                throw new SQLException("JDBC driver did not return generated key.");
            }

            Long inscripId = resultSet.getLong(1);

            return new Inscripcion(inscripId, inscripcion.getCursoId(), inscripcion.getTarjetaBancaria(), inscripcion.getEmail(), inscripcion.getFechaInscripcion(), inscripcion.getFechaCancelacion());

        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
