package Modelos;

public class Proveedor {
    private int idProveedores;
    private String nombreProveedor;
    private String nombreProducto;
    private double precioCompraPro;

    public Proveedor() {}

    public Proveedor(int idProveedores, String nombreProveedor, String nombreProducto, double precioCompraPro) {
        this.idProveedores = idProveedores;
        this.nombreProveedor = nombreProveedor;
        this.nombreProducto = nombreProducto;
        this.precioCompraPro = precioCompraPro;
    }

    public Proveedor(String nombreProveedor, String nombreProducto, double precioCompraPro) {
        this.nombreProveedor = nombreProveedor;
        this.nombreProducto = nombreProducto;
        this.precioCompraPro = precioCompraPro;
    }

    public int getIdProveedores() { return idProveedores; }
    public void setIdProveedores(int idProveedores) { this.idProveedores = idProveedores; }
    public String getNombreProveedor() { return nombreProveedor; }
    public void setNombreProveedor(String nombreProveedor) { this.nombreProveedor = nombreProveedor; }
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public double getPrecioCompraPro() { return precioCompraPro; }
    public void setPrecioCompraPro(double precioCompraPro) { this.precioCompraPro = precioCompraPro; }
}