package Lista;

import Modelos.Empleado;
import java.util.List;

public class ListaCircularTurnos {

    private List<Empleado> empleados;
    private int indice;

    public ListaCircularTurnos(List<Empleado> empleados) {
        this.empleados = empleados;
        this.indice = 0;
    }

    public Empleado obtenerTurnoActual() {
        if (empleados == null || empleados.isEmpty()) return null;
        return empleados.get(indice);
    }

    public Empleado siguienteTurno() {
        if (empleados == null || empleados.isEmpty()) return null;
        indice = (indice + 1) % empleados.size();
        return empleados.get(indice);
    }

    public void actualizarEmpleados(List<Empleado> nuevaLista) {
        this.empleados = nuevaLista;
        if (indice >= empleados.size()) indice = 0;
    }
}