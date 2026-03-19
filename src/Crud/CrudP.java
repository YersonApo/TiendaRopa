package Crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Conexion.Conexion;
import Modelos.Proveedor;

public class CrudP {

    public void agregarProveedor(Proveedor p) {
        String sql = "INSERT INTO Proveedores (nombreProveedor, nombreProducto, precioCompraPro) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProveedor());
            ps.setString(2, p.getNombreProducto());
            ps.setDouble(3, p.getPrecioCompraPro());
            ps.executeUpdate();
            System.out.println("Proveedor agregado correctamente.");

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Proveedor> listarProveedores() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM Proveedores";
        try (Connection conn = Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Proveedor p = new Proveedor(
                        rs.getInt("idProveedores"),
                        rs.getString("nombreProveedor"),
                        rs.getString("nombreProducto"),
                        rs.getDouble("precioCompraPro")
                );
                lista.add(p);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public void actualizarProveedor(Proveedor p) {
        String sql = "UPDATE Proveedores SET nombreProveedor=?, nombreProducto=?, precioCompraPro=? WHERE idProveedores=?";
            try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProveedor());
            ps.setString(2, p.getNombreProducto());
            ps.setDouble(3, p.getPrecioCompraPro());
            ps.setInt(4, p.getIdProveedores());
            ps.executeUpdate();
            System.out.println("Proveedor actualizado correctamente.");

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void eliminarProveedor(int id) {
        String sql = "DELETE FROM Proveedores WHERE idProveedores=?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Proveedor eliminado correctamente.");

        } catch (SQLException e) { e.printStackTrace(); }
    }
}