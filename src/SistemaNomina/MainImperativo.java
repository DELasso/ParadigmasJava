/*
import java.util.Scanner;

public class MainImperativo {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== SISTEMA ===");
            System.out.println("1. Admin");
            System.out.println("2. Empleado");
            System.out.println("3. Salir");
            int opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> menuAdmin(empresa, sc);
                case 2 -> menuEmpleado(empresa, sc);
                case 3 -> salir = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void menuAdmin(Empresa empresa, Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n=== ADMIN ===");
            System.out.println("1. Registrar empleado");
            System.out.println("2. Listar empleados");
            System.out.println("3. Actualizar empleado");
            System.out.println("4. Eliminar empleado");
            System.out.println("5. Ingresar venta");
            System.out.println("6. Calcular ventas totales");
            System.out.println("7. Pagar empleado");
            System.out.println("8. Volver");

            int op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    System.out.print("Contraseña: "); String pass = sc.nextLine();
                    empresa.registrarEmpleado(ced, pass);
                }
                case 2 -> empresa.getEmpleados()
                        .forEach(e -> System.out.println(e.getCedula() + " - Saldo: " + e.getSaldo()));
                case 3 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    Empleado e = empresa.buscarEmpleado(ced);
                    if (e != null) {
                        System.out.print("Nueva contraseña: "); String pass = sc.nextLine();
                        e.setPassword(pass);
                    } else System.out.println("Empleado no encontrado.");
                }
                case 4 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    empresa.eliminarEmpleado(ced);
                }
                case 5 -> {
                    System.out.print("Cantidad venta: "); double v = sc.nextDouble();
                    empresa.ingresarVenta(v);
                }
                case 6 -> System.out.println("Ventas totales: " + empresa.getVentasTotales());
                case 7 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    System.out.print("Cantidad: "); double cant = sc.nextDouble();
                    if (empresa.pagarEmpleado(ced, cant)) System.out.println("Pago exitoso.");
                    else System.out.println("Error en pago.");
                }
                case 8 -> volver = true;
            }
        }
    }

    private static void menuEmpleado(Empresa empresa, Scanner sc) {
        System.out.print("Cédula: "); String ced = sc.nextLine();
        System.out.print("Contraseña: "); String pass = sc.nextLine();
        Empleado e = empresa.buscarEmpleado(ced);

        if (e == null || !e.getPassword().equals(pass)) {
            System.out.println("Credenciales incorrectas.");
            return;
        }

        boolean volver = false;
        while (!volver) {
            System.out.println("\n=== EMPLEADO ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar saldo");
            System.out.println("3. Volver");

            int op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> System.out.println("Saldo: " + e.getSaldo());
                case 2 -> {
                    System.out.print("Cantidad: "); double cant = sc.nextDouble();
                    if (e.retirar(cant)) System.out.println("Retiro exitoso.");
                    else System.out.println("Fondos insuficientes.");
                }
                case 3 -> volver = true;
            }
        }
    }
}
*/