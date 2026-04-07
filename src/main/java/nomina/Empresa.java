package nomina;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Empresa {

    private String nombreEmpresa;
    private ArrayList<Empleado> empleados;

    public Empresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        JOptionPane.showMessageDialog(null, "Empleado listo en " + nombreEmpresa);
    }

    public void mostrarTodosLosEmpleados() {
        if (empleados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay nadie registrado");
            return;
        }
    }
}