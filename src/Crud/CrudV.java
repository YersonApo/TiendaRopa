package Crud;

import Modelos.Venta;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CrudV {

    private boolean validarExistencia(int idProducto, int idEmpleado) {
        String sqlProducto = "SELECT idInsumos FROM Insumos WHERE idInsumos=?";
        String sqlEmpleado = "SELECT idEmpleados FROM Empleados WHERE idEmpleados=?";
        try (Connection conn = Conexion.Conexion.getConexion()) {

            try (PreparedStatement ps = conn.prepareStatement(sqlProducto)) {
                ps.setInt(1, idProducto);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlEmpleado)) {
                ps.setInt(1, idEmpleado);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    public void agregarVenta(Venta v) {
        if (!validarExistencia(v.getIdProducto(), v.getIdEmpleado())) {
            System.out.println("Error: El producto o el empleado no existen en la base de datos.");
            return;
        }

        String sql = "INSERT INTO Ventas (IdProducto, IdEmpleado, CantidadVendida, Fecha) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, v.getIdProducto());
            ps.setInt(2, v.getIdEmpleado());
            ps.setInt(3, v.getCantidadVendida());
            ps.setTimestamp(4, Timestamp.valueOf(v.getFecha()));
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Venta> listarVentas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM Ventas";
        try (Connection conn = Conexion.Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Venta v = new Venta(
                        rs.getInt("idVentas"),
                        rs.getInt("IdProducto"),
                        rs.getInt("IdEmpleado"),
                        rs.getInt("CantidadVendida"),
                        rs.getTimestamp("Fecha").toLocalDateTime()
                );
                lista.add(v);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public List<String> listarVentasConNombres() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT v.idVentas, i.NombreProducto, e.NombreEmpleado, v.CantidadVendida, v.Fecha " +
                "FROM Ventas v " +
                "INNER JOIN Insumos i ON v.IdProducto = i.idInsumos " +
                "INNER JOIN Empleados e ON v.IdEmpleado = e.idEmpleados";
        try (Connection conn = Conexion.Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String fila = rs.getInt("idVentas") + " | " +
                        rs.getString("NombreProducto") + " | " +
                        rs.getString("NombreEmpleado") + " | " +
                        rs.getInt("CantidadVendida") + " | " +
                        rs.getTimestamp("Fecha").toLocalDateTime();
                lista.add(fila);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public void actualizarVenta(Venta v) {
        if (!validarExistencia(v.getIdProducto(), v.getIdEmpleado())) {
            System.out.println("Error: El producto o el empleado no existen en la base de datos.");
            return;
        }

        String sql = "UPDATE Ventas SET IdProducto=?, IdEmpleado=?, CantidadVendida=?, Fecha=? WHERE idVentas=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, v.getIdProducto());
            ps.setInt(2, v.getIdEmpleado());
            ps.setInt(3, v.getCantidadVendida());
            ps.setTimestamp(4, Timestamp.valueOf(v.getFecha()));
            ps.setInt(5, v.getIdVentas());
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void eliminarVenta(int id) {
        String sql = "DELETE FROM Ventas WHERE idVentas=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}