/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositories;

import com.mycompany.project1.DatabaseConfig;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.PruebaManejo;

/**
 *
 * @author sofia
 */
public class PruebaManejoRepository {
     public PruebaManejo findById(int id) throws SQLException {
        String query = "SELECT * FROM Prueba_manejo WHERE id_prueba = " + id;
        try (Connection connection = DatabaseConfig.getConnection(); Statement statement = connection.createStatement(); ResultSet resultSet = statement.executeQuery(query)) {
            if (resultSet.next()) {
                return new PruebaManejo(
                        resultSet.getInt("id_prueba"),
                        resultSet.getString("fecha_prueba"),
                        resultSet.getString("id_vehiculo"),
                        resultSet.getInt("id_cliente"),
                        resultSet.getInt("id_empleado")
                );
            } else {
                return null;
            }
        }
    }

    public void save(PruebaManejo prueba) throws SQLException {
        String query = "INSERT INTO Prueba_manejo(id_prueba,fecha_prueba,id_vehiculo,id_cliente,id_empleado) VALUES ('" + prueba.getId_prueba() + "', '" + prueba.getFecha_prueba()+ "', '" + prueba.getId_vehiculo()+ "', '" + prueba.getId_cliente()+ "', '" + prueba.getId_empleado() + "')";
        try (Connection connection = DatabaseConfig.getConnection(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(query);
        }
    }
}
