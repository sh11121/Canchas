/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author cript
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class CanchaDAO {

    public boolean guardarCancha(Cancha cancha) {
        String sql = "INSERT INTO canchas (nombre, deporte, capacidad) VALUES (?, ?, ?)";

        try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cancha.getNombre());
            pstmt.setString(2, cancha.getDeporte());
            pstmt.setInt(3, cancha.getCapacidad());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0; // Retorna true si se guardó

        } catch (SQLException e) {
            System.out.println("Error en la BD: " + e.getMessage());
            return false;
        }
    }
    public List<Cancha> obtenerTodas(){
        List<Cancha> listar = new ArrayList<>();
        String sql = "SELECT nombre,deporte,capacidad FROM canchas";
        try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                listar.add(new Cancha(
                        rs.getString("nombre"),
                        rs.getString("deporte"),
                        rs.getInt("capacidad")
                )
                );
            }
        } catch (SQLException e) {
            System.out.print("Error en la BD:" + e.getMessage());
        }
        return listar;
    }
    public boolean atualzarCapacidad(String nombre, int nuevaCapacidad) {
        String sql = "UPDATE canchas SET capacidad = ? WHERE nombre =?";
        try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1,nuevaCapacidad);
            pstmt.setString(2, nombre);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error en la BD:" + e.getMessage());
            return false;
        }

    }
    public boolean eimianrCancha(String nombre){
    String sql = "DELETE FROM canchas WHERE nombre=?";
     try (Connection conn = ConexionDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            return pstmt.executeUpdate() > 0;
     }catch (SQLException e) {
            System.out.println("Error en la BD:" + e.getMessage());
            return false;
       }
    }
}
