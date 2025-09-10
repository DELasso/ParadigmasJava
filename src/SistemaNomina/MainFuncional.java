import java.util.Scanner;

public class MainFuncional {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== SISTEMA FUNCIONAL ===");
            System.out.println("1. Admin");
            System.out.println("2. Empleado");
            System.out.println("3. Salir");
            int opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> menuAdmin(empresa, sc);
                case 2 -> menuEmpleado(empresa, sc);
                case 3 -> salir = true;
            }
        }
    }

    private static void menuAdmin(Empresa empresa, Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n=== ADMIN FUNCIONAL ===");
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
                case 2 -> empresa.getEmpleados().stream()
                        .map(e -> e.getCedula() + " - Saldo: " + e.getSaldo())
                        .forEach(System.out::println);
                case 3 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    empresa.getEmpleados().stream()
                            .filter(e -> e.getCedula().equals(ced))
                            .findFirst()
                            .ifPresentOrElse(
                                    e -> {
                                        System.out.print("Nueva contraseña: ");
                                        e.setPassword(sc.nextLine());
                                    },
                                    () -> System.out.println("Empleado no encontrado.")
                            );
                }
                case 4 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    empresa.getEmpleados().removeIf(e -> e.getCedula().equals(ced));
                }
                case 5 -> {
                    System.out.print("Cantidad venta: "); double v = sc.nextDouble();
                    empresa.ingresarVenta(v);
                }
                case 6 -> System.out.println("Ventas totales: " + empresa.getVentasTotales());
                case 7 -> {
                    System.out.print("Cédula: "); String ced = sc.nextLine();
                    System.out.print("Cantidad: "); double cant = sc.nextDouble();
                    empresa.getEmpleados().stream()
                            .filter(e -> e.getCedula().equals(ced))
                            .findFirst()
                            .ifPresentOrElse(
                                    e -> {
                                        if (empresa.getVentasTotales() >= cant) {
                                            e.consignar(cant);
                                            empresa.ingresarVenta(-cant);
                                            System.out.println("Pago exitoso.");
                                        } else {
                                            System.out.println("Fondos insuficientes en la empresa.");
                                        }
                                    },
                                    () -> System.out.println("Empleado no encontrado.")
                            );
                }
                case 8 -> volver = true;
            }
        }
    }

    private static void menuEmpleado(Empresa empresa, Scanner sc) {
        System.out.print("Cédula: "); String ced = sc.nextLine();
        System.out.print("Contraseña: "); String pass = sc.nextLine();

        empresa.getEmpleados().stream()
                .filter(e -> e.getCedula().equals(ced) && e.getPassword().equals(pass))
                .findFirst()
                .ifPresentOrElse(e -> {
                    boolean volver = false;
                    while (!volver) {
                        System.out.println("\n=== EMPLEADO FUNCIONAL ===");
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
                }, () -> System.out.println("Credenciales incorrectas."));
    }
}
