import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private List<Empleado> empleados;
    private double ventasTotales;

    public Empresa() {
        empleados = new ArrayList<>();
        ventasTotales = 0.0;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void registrarEmpleado(String cedula, String password) {
        empleados.add(new Empleado(cedula, password));
    }

    public Empleado buscarEmpleado(String cedula) {
        for (Empleado e : empleados) {
            if (e.getCedula().equals(cedula)) return e;
        }
        return null;
    }

    public void eliminarEmpleado(String cedula) {
        empleados.removeIf(e -> e.getCedula().equals(cedula));
    }

    public void ingresarVenta(double cantidad) {
        ventasTotales += cantidad;
    }

    public double getVentasTotales() {
        return ventasTotales;
    }

    public boolean pagarEmpleado(String cedula, double cantidad) {
        Empleado emp = buscarEmpleado(cedula);
        if (emp != null && ventasTotales >= cantidad) {
            emp.consignar(cantidad);
            ventasTotales -= cantidad;
            return true;
        }
        return false;
    }
}
