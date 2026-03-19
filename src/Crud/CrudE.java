package Crud;

import Modelos.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CrudE {

    public void agregarEmpleado(Empleado e) {
        String sql = "INSERT INTO Empleados (Cedula, NombreEmpleado, Edad, Correo) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getCedula());
            ps.setString(2, e.getNombreEmpleado());
            ps.setInt(3, e.getEdad());
            ps.setString(4, e.getCorreo());
            ps.executeUpdate();

        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public List<Empleado> listarEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleados";
        try (Connection conn = Conexion.Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getInt("idEmpleados"),
                        rs.getInt("Cedula"),
                        rs.getString("NombreEmpleado"),
                        rs.getInt("Edad"),
                        rs.getString("Correo")
                );
                lista.add(e);
            }

        } catch (SQLException ex) { ex.printStackTrace(); }
        return lista;
    }

    public void actualizarEmpleado(Empleado e) {
        String sql = "UPDATE Empleados SET Cedula=?, NombreEmpleado=?, Edad=?, Correo=? WHERE idEmpleados=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getCedula());
            ps.setString(2, e.getNombreEmpleado());
            ps.setInt(3, e.getEdad());
            ps.setString(4, e.getCorreo());
            ps.setInt(5, e.getIdEmpleados());
            ps.executeUpdate();

        } catch (SQLException ex) { ex.printStackTrace(); }
    }

    public void eliminarEmpleado(int id) {
        String sql = "DELETE FROM Empleados WHERE idEmpleados=?";
        try (Connection conn = Conexion.Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) { ex.printStackTrace(); }
    }
}