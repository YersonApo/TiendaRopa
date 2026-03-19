package Crud;

import Modelos.Insumo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CrudI {

    public void agregarInsumo(Insumo i) {
        String sql = "INSERT INTO Insumos (NombreProducto, precioVentaPro, CantidadStock, Categoria, idProveedor) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, i.getNombreProducto());
            ps.setDouble(2, i.getPrecioVentaPro());
            ps.setInt(3, i.getCantidadStock());
            ps.setString(4, i.getCategoria());
            ps.setInt(5, i.getIdProveedor());
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Insumo> listarInsumos() {
        List<Insumo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Insumos";
        try (Connection conn = Conexion.Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Insumo i = new Insumo(
                        rs.getInt("idInsumos"),
                        rs.getString("NombreProducto"),
                        rs.getDouble("precioVentaPro"),
                        rs.getInt("CantidadStock"),
                        rs.getString("Categoria"),
                        rs.getInt("idProveedor")
                );
                lista.add(i);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    public void actualizarInsumo(Insumo i) {
        String sql = "UPDATE Insumos SET NombreProducto=?, precioVentaPro=?, CantidadStock=?, Categoria=?, idProveedor=? WHERE idInsumos=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, i.getNombreProducto());
            ps.setDouble(2, i.getPrecioVentaPro());
            ps.setInt(3, i.getCantidadStock());
            ps.setString(4, i.getCategoria());
            ps.setInt(5, i.getIdProveedor());
            ps.setInt(6, i.getIdInsumos());
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void eliminarInsumo(int id) {
        String sql = "DELETE FROM Insumos WHERE idInsumos=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}