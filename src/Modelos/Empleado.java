package Modelos;

public class Empleado {
    private int idEmpleados;
    private int Cedula;
    private String NombreEmpleado;
    private int Edad;
    private String Correo;

    public Empleado() {}

    public Empleado(int idEmpleados, int Cedula, String NombreEmpleado, int Edad, String Correo) {
        this.idEmpleados = idEmpleados;
        this.Cedula = Cedula;
        this.NombreEmpleado = NombreEmpleado;
        this.Edad = Edad;
        this.Correo = Correo;
    }

    public Empleado(int Cedula, String NombreEmpleado, int Edad, String Correo) {
        this.Cedula = Cedula;
        this.NombreEmpleado = NombreEmpleado;
        this.Edad = Edad;
        this.Correo = Correo;
    }

    public int getIdEmpleados() { return idEmpleados; }
    public void setIdEmpleados(int idEmpleados) { this.idEmpleados = idEmpleados; }
    public int getCedula() { return Cedula; }
    public void setCedula(int Cedula) { this.Cedula = Cedula; }
    public String getNombreEmpleado() { return NombreEmpleado; }
    public void setNombreEmpleado(String NombreEmpleado) { this.NombreEmpleado = NombreEmpleado; }
    public int getEdad() { return Edad; }
    public void setEdad(int Edad) { this.Edad = Edad; }
    public String getCorreo() { return Correo; }
    public void setCorreo(String Correo) { this.Correo = Correo; }
}