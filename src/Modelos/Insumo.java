package Modelos;

public class Insumo {
    private int idInsumos;
    private String NombreProducto;
    private double precioVentaPro;
    private int CantidadStock;
    private String Categoria;
    private int idProveedor;

    public Insumo() {}

    public Insumo(int idInsumos, String NombreProducto, double precioVentaPro, int CantidadStock, String Categoria, int idProveedor) {
        this.idInsumos = idInsumos;
        this.NombreProducto = NombreProducto;
        this.precioVentaPro = precioVentaPro;
        this.CantidadStock = CantidadStock;
        this.Categoria = Categoria;
        this.idProveedor = idProveedor;
    }

    public Insumo(String NombreProducto, double precioVentaPro, int CantidadStock, String Categoria, int idProveedor) {
        this.NombreProducto = NombreProducto;
        this.precioVentaPro = precioVentaPro;
        this.CantidadStock = CantidadStock;
        this.Categoria = Categoria;
        this.idProveedor = idProveedor;
    }

    // Getters y Setters
    public int getIdInsumos() { return idInsumos; }
    public void setIdInsumos(int idInsumos) { this.idInsumos = idInsumos; }
    public String getNombreProducto() { return NombreProducto; }
    public void setNombreProducto(String NombreProducto) { this.NombreProducto = NombreProducto; }
    public double getPrecioVentaPro() { return precioVentaPro; }
    public void setPrecioVentaPro(double precioVentaPro) { this.precioVentaPro = precioVentaPro; }
    public int getCantidadStock() { return CantidadStock; }
    public void setCantidadStock(int CantidadStock) { this.CantidadStock = CantidadStock; }
    public String getCategoria() { return Categoria; }
    public void setCategoria(String Categoria) { this.Categoria = Categoria; }
    public int getIdProveedor() { return idProveedor; }
    public void setIdProveedor(int idProveedor) { this.idProveedor = idProveedor; }
}