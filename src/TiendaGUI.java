import Crud.*;
import Modelos.*;
import Lista.ListaCircularTurnos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

public class TiendaGUI extends JFrame {

    private CrudI crudI = new CrudI();
    private CrudE crudE = new CrudE();
    private CrudP crudP = new CrudP();
    private CrudV crudV = new CrudV();

    private JTable tablaInsumos, tablaEmpleados, tablaProveedores, tablaVentas;
    private DefaultTableModel modeloInsumos, modeloEmpleados, modeloProveedores, modeloVentas;

    private JLabel lblTurnoActual;
    private ListaCircularTurnos turnos;

    public TiendaGUI() {
        setTitle("Sistema Tienda de Ropa");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane pestañas = new JTabbedPane();
        pestañas.add("Insumos", crearPanelInsumos());
        pestañas.add("Empleados", crearPanelEmpleados());
        pestañas.add("Proveedores", crearPanelProveedores());
        pestañas.add("Ventas", crearPanelVentas());
        pestañas.add("Turnos", crearPanelTurnos());

        add(pestañas);
        setVisible(true);
    }

    private JPanel crearPanelInsumos() {
        JPanel panel = new JPanel(new BorderLayout());
        modeloInsumos = new DefaultTableModel(new String[]{"ID","Nombre","Precio","Cantidad","Categoría","ID Proveedor"},0);
        tablaInsumos = new JTable(modeloInsumos);
        panel.add(new JScrollPane(tablaInsumos), BorderLayout.CENTER);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        btnAgregar.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog("Nombre:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
            String categoria = JOptionPane.showInputDialog("Categoría:");
            int idProv = Integer.parseInt(JOptionPane.showInputDialog("ID Proveedor:"));
            crudI.agregarInsumo(new Insumo(nombre, precio, cantidad, categoria, idProv));
            listarInsumos();
        });

        btnActualizar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a actualizar:"));
            String nombre = JOptionPane.showInputDialog("Nombre:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
            String categoria = JOptionPane.showInputDialog("Categoría:");
            int idProv = Integer.parseInt(JOptionPane.showInputDialog("ID Proveedor:"));
            crudI.actualizarInsumo(new Insumo(id, nombre, precio, cantidad, categoria, idProv));
            listarInsumos();
        });

        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a eliminar:"));
            crudI.eliminarInsumo(id);
            listarInsumos();
        });

        btnListar.addActionListener(e -> listarInsumos());

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);
        panel.add(botones, BorderLayout.SOUTH);

        listarInsumos();
        return panel;
    }

    private JPanel crearPanelEmpleados() {
        JPanel panel = new JPanel(new BorderLayout());
        modeloEmpleados = new DefaultTableModel(new String[]{"ID","Cédula","Nombre","Edad","Correo"},0);
        tablaEmpleados = new JTable(modeloEmpleados);
        panel.add(new JScrollPane(tablaEmpleados), BorderLayout.CENTER);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        btnAgregar.addActionListener(e -> {
            int ced = Integer.parseInt(JOptionPane.showInputDialog("Cédula:"));
            String nombre = JOptionPane.showInputDialog("Nombre:");
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));
            String correo = JOptionPane.showInputDialog("Correo:");
            crudE.agregarEmpleado(new Empleado(ced, nombre, edad, correo));
            listarEmpleados();
            actualizarTurnos();
        });

        btnActualizar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a actualizar:"));
            int ced = Integer.parseInt(JOptionPane.showInputDialog("Cédula:"));
            String nombre = JOptionPane.showInputDialog("Nombre:");
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));
            String correo = JOptionPane.showInputDialog("Correo:");
            crudE.actualizarEmpleado(new Empleado(id, ced, nombre, edad, correo));
            listarEmpleados();
            actualizarTurnos();
        });

        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a eliminar:"));
            crudE.eliminarEmpleado(id);
            listarEmpleados();
            actualizarTurnos();
        });

        btnListar.addActionListener(e -> listarEmpleados());

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);
        panel.add(botones, BorderLayout.SOUTH);

        listarEmpleados();
        return panel;
    }

    private JPanel crearPanelProveedores() {
        JPanel panel = new JPanel(new BorderLayout());
        modeloProveedores = new DefaultTableModel(new String[]{"ID","Proveedor","Producto","Precio"},0);
        tablaProveedores = new JTable(modeloProveedores);
        panel.add(new JScrollPane(tablaProveedores), BorderLayout.CENTER);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        btnAgregar.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog("Proveedor:");
            String producto = JOptionPane.showInputDialog("Producto:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
            crudP.agregarProveedor(new Proveedor(nombre, producto, precio));
            listarProveedores();
        });

        btnActualizar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a actualizar:"));
            String nombre = JOptionPane.showInputDialog("Proveedor:");
            String producto = JOptionPane.showInputDialog("Producto:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
            crudP.actualizarProveedor(new Proveedor(id, nombre, producto, precio));
            listarProveedores();
        });

        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a eliminar:"));
            crudP.eliminarProveedor(id);
            listarProveedores();
        });

        btnListar.addActionListener(e -> listarProveedores());

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);
        panel.add(botones, BorderLayout.SOUTH);

        listarProveedores();
        return panel;
    }

    private JPanel crearPanelVentas() {
        JPanel panel = new JPanel(new BorderLayout());
        modeloVentas = new DefaultTableModel(new String[]{"ID","Producto","Empleado","Cantidad","Fecha"},0);
        tablaVentas = new JTable(modeloVentas);
        panel.add(new JScrollPane(tablaVentas), BorderLayout.CENTER);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        btnAgregar.addActionListener(e -> {
            int idProd = Integer.parseInt(JOptionPane.showInputDialog("ID Producto:"));
            int idEmp = Integer.parseInt(JOptionPane.showInputDialog("ID Empleado:"));
            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
            crudV.agregarVenta(new Venta(idProd, idEmp, cantidad, LocalDateTime.now()));
            listarVentas();
        });

        btnActualizar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID venta:"));
            int idProd = Integer.parseInt(JOptionPane.showInputDialog("ID Producto:"));
            int idEmp = Integer.parseInt(JOptionPane.showInputDialog("ID Empleado:"));
            int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
            crudV.actualizarVenta(new Venta(id, idProd, idEmp, cantidad, LocalDateTime.now()));
            listarVentas();
        });

        btnEliminar.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID venta:"));
            crudV.eliminarVenta(id);
            listarVentas();
        });

        btnListar.addActionListener(e -> listarVentas());

        botones.add(btnAgregar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);
        panel.add(botones, BorderLayout.SOUTH);

        listarVentas();
        return panel;
    }

    private JPanel crearPanelTurnos() {
        JPanel panel = new JPanel(new BorderLayout());
        lblTurnoActual = new JLabel("Empleado actual: ");
        lblTurnoActual.setFont(new Font("Arial", Font.BOLD, 18));
        lblTurnoActual.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblTurnoActual, BorderLayout.CENTER);

        JButton btnSiguiente = new JButton("Siguiente Turno");
        btnSiguiente.addActionListener(e -> {
            if (turnos != null) {
                Empleado emp = turnos.siguienteTurno();
                lblTurnoActual.setText("Empleado actual: " + emp.getNombreEmpleado());
            }
        });
        panel.add(btnSiguiente, BorderLayout.SOUTH);

        actualizarTurnos();
        return panel;
    }

    private void actualizarTurnos() {
        turnos = new ListaCircularTurnos(crudE.listarEmpleados());
        Empleado emp = turnos.obtenerTurnoActual();
        lblTurnoActual.setText(emp != null ? "Empleado actual: " + emp.getNombreEmpleado() : "No hay empleados");
    }

    private void listarInsumos() {
        modeloInsumos.setRowCount(0);
        for(Insumo i : crudI.listarInsumos())
            modeloInsumos.addRow(new Object[]{i.getIdInsumos(), i.getNombreProducto(), i.getPrecioVentaPro(), i.getCantidadStock(), i.getCategoria(), i.getIdProveedor()});
    }

    private void listarEmpleados() {
        modeloEmpleados.setRowCount(0);
        for(Empleado e : crudE.listarEmpleados())
            modeloEmpleados.addRow(new Object[]{e.getIdEmpleados(), e.getCedula(), e.getNombreEmpleado(), e.getEdad(), e.getCorreo()});
    }

    private void listarProveedores() {
        modeloProveedores.setRowCount(0);
        for(Proveedor p : crudP.listarProveedores())
            modeloProveedores.addRow(new Object[]{p.getIdProveedores(), p.getNombreProveedor(), p.getNombreProducto(), p.getPrecioCompraPro()});
    }

    private void listarVentas() {
        modeloVentas.setRowCount(0);
        String sql = "SELECT v.idVentas, i.NombreProducto, e.NombreEmpleado, v.CantidadVendida, v.Fecha " +
                "FROM Ventas v " +
                "INNER JOIN Insumos i ON v.IdProducto = i.idInsumos " +
                "INNER JOIN Empleados e ON v.IdEmpleado = e.idEmpleados";
        try (Connection conn = Conexion.Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                modeloVentas.addRow(new Object[]{
                        rs.getInt("idVentas"),
                        rs.getString("NombreProducto"),
                        rs.getString("NombreEmpleado"),
                        rs.getInt("CantidadVendida"),
                        rs.getTimestamp("Fecha").toLocalDateTime()
                });
            }

        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) {
        new TiendaGUI();
    }
}