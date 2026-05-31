import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cafeteria miCafeteria = new Cafeteria("Smart Coffee");
        int opcion = 0;

        do {
            System.out.println("\n===== SMART COFFEE ========="); // Menú interactivo obligatorio[cite: 1]
            System.out.println("1. Registrar cliente");
            System.out.println("2. Mostrar clientes");
            System.out.println("3. Registrar pedido");
            System.out.println("4. Actualizar pedido");
            System.out.println("5. Eliminar pedido");
            System.out.println("6. Mostrar promedio de consumo");
            System.out.println("7. Mostrar mejor cliente");
            System.out.println("8. Buscar cliente por correo");
            System.out.println("9. Mostrar pedidos registrados");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Correo: ");
                        String correo = scanner.nextLine();
                        System.out.print("Edad: ");
                        int edad = Integer.parseInt(scanner.nextLine());
                        System.out.print("Código de Cliente: ");
                        String codigo = scanner.nextLine();
                        System.out.print("Tipo de Membresía (Gold, Silver, Premium): ");
                        String membresia = scanner.nextLine();

                        try {
                            Cliente nuevoCliente = new Cliente(nombre, correo, edad, codigo, membresia);
                            miCafeteria.registrarCliente(nuevoCliente);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error de validación: " + e.getMessage());
                        }
                        break;
                    case 2:
                        miCafeteria.mostrarClientes();
                        break;
                    case 3:
                        System.out.print("Ingrese correo del cliente: ");
                        String correoP = scanner.nextLine();
                        System.out.print("Ingrese consumo: ");
                        double consumo = Double.parseDouble(scanner.nextLine());
                        miCafeteria.registrarPedido(correoP, consumo);
                        break;
                    case 4:
                        System.out.print("Ingrese correo del cliente a actualizar: ");
                        String correoA = scanner.nextLine();
                        System.out.print("Ingrese nuevo consumo: ");
                        double consumoNuevo = Double.parseDouble(scanner.nextLine());
                        miCafeteria.actualizarPedido(correoA, consumoNuevo);
                        break;
                    case 5:
                        System.out.print("Ingrese correo del cliente a eliminar su pedido: ");
                        String correoE = scanner.nextLine();
                        miCafeteria.eliminarPedido(correoE);
                        break;
                    case 6:
                        miCafeteria.promedioConsumo();
                        break;
                    case 7:
                        miCafeteria.mejorCliente();
                        break;
                    case 8:
                        System.out.print("Ingrese el correo a buscar: ");
                        String correoB = scanner.nextLine();
                        Cliente encontrado = miCafeteria.buscarClientePorCorreo(correoB);
                        if(encontrado != null) {
                            System.out.println("Cliente encontrado: " + encontrado.toString());
                        } else {
                            System.out.println("Cliente no encontrado.");
                        }
                        break;
                    case 9:
                        miCafeteria.mostrarPedidosRegistrados();
                        break;
                    case 10:
                        System.out.println("Saliendo del sistema Smart Coffee...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un valor numérico válido.");
            }
        } while (opcion != 10);

        scanner.close();
    }
}
