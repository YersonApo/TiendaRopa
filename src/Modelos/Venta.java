package Modelos;

import java.time.LocalDateTime;

public class Venta {
    private int idVentas;
    private int IdProducto;
    private int IdEmpleado;
    private int CantidadVendida;
    private LocalDateTime Fecha;

    public Venta() {}

    public Venta(int idVentas, int IdProducto, int IdEmpleado, int CantidadVendida, LocalDateTime Fecha) {
        this.idVentas = idVentas;
        this.IdProducto = IdProducto;
        this.IdEmpleado = IdEmpleado;
        this.CantidadVendida = CantidadVendida;
        this.Fecha = Fecha;
    }

    public Venta(int IdProducto, int IdEmpleado, int CantidadVendida, LocalDateTime Fecha) {
        this.IdProducto = IdProducto;
        this.IdEmpleado = IdEmpleado;
        this.CantidadVendida = CantidadVendida;
        this.Fecha = Fecha;
    }

    public int getIdVentas() { return idVentas; }
    public void setIdVentas(int idVentas) { this.idVentas = idVentas; }
    public int getIdProducto() { return IdProducto; }
    public void setIdProducto(int IdProducto) { this.IdProducto = IdProducto; }
    public int getIdEmpleado() { return IdEmpleado; }
    public void setIdEmpleado(int IdEmpleado) { this.IdEmpleado = IdEmpleado; }
    public int getCantidadVendida() { return CantidadVendida; }
    public void setCantidadVendida(int CantidadVendida) { this.CantidadVendida = CantidadVendida; }
    public LocalDateTime getFecha() { return Fecha; }
    public void setFecha(LocalDateTime Fecha) { this.Fecha = Fecha; }
}