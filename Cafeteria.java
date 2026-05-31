import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class Cafeteria implements CrudPedido {
    private String nombreCafeteria;
    private Map<String, Double> mapaPedidos = new HashMap<>(); // Clave: codigoCliente, Valor: consumo
    private HashSet<Cliente> clientes = new HashSet<>(); // Evita clientes duplicados

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
    }

    // Método adicional para registrar clientes en el HashSet
    public void registrarCliente(Cliente cliente) {
        if (clientes.add(cliente)) {
            System.out.println("Cliente registrado exitosamente.");
        } else {
            System.out.println("Error: El cliente con este código ya existe."); // No permitir clientes duplicados
        }
    }

    public void mostrarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        Iterator<Cliente> iter = clientes.iterator(); // Uso de Iterator
        while (iter.hasNext()) {
            System.out.println(iter.next().toString());
        }
    }

    public Cliente buscarClientePorCorreo(String correo) {
        Iterator<Cliente> iter = clientes.iterator();
        while (iter.hasNext()) {
            Cliente c = iter.next();
            if (c.getCorreo().equalsIgnoreCase(correo)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void registrarPedido(String correo, double consumo) {
        if (consumo <= 0) {
            System.out.println("Error: El consumo debe ser mayor a 0."); // No permitir consumos negativos o cero
            return;
        }
        Cliente cliente = buscarClientePorCorreo(correo);
        if (cliente == null) {
            System.out.println("Error: Cliente inexistente."); // No permitir pedidos de clientes inexistentes
            return;
        }
        mapaPedidos.put(cliente.getCodigoCliente(), consumo);
        System.out.println("Pedido registrado con éxito.");
    }

    @Override
    public void actualizarPedido(String correo, double nuevoConsumo) {
        if (nuevoConsumo <= 0) {
            System.out.println("Error: El nuevo consumo debe ser mayor a 0.");
            return;
        }
        Cliente cliente = buscarClientePorCorreo(correo);
        if (cliente != null && mapaPedidos.containsKey(cliente.getCodigoCliente())) {
            mapaPedidos.put(cliente.getCodigoCliente(), nuevoConsumo);
            System.out.println("Pedido actualizado con éxito.");
        } else {
            System.out.println("Error: No se puede actualizar. El pedido no existe."); // No permitir actualizar pedidos inexistentes
        }
    }

    @Override
    public void eliminarPedido(String correo) {
        Cliente cliente = buscarClientePorCorreo(correo);
        if (cliente != null && mapaPedidos.containsKey(cliente.getCodigoCliente())) {
            mapaPedidos.remove(cliente.getCodigoCliente());
            System.out.println("Pedido eliminado con éxito.");
        } else {
            System.out.println("Error: No se puede eliminar. El pedido no existe."); // No permitir eliminar pedidos inexistentes
        }
    }

    @Override
    public void promedioConsumo() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles."); // Validar si no existen pedidos
            return;
        }
        double total = 0;
        for (double consumo : mapaPedidos.values()) {
            total += consumo;
        }
        System.out.println("Promedio de consumo: $" + (total / mapaPedidos.size()));
    }

    @Override
    public void mejorCliente() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles."); // Validar si no existen pedidos
            return;
        }
        String codigoMejorCliente = "";
        double mayorConsumo = -1;

        for (Map.Entry<String, Double> entry : mapaPedidos.entrySet()) {
            if (entry.getValue() > mayorConsumo) {
                mayorConsumo = entry.getValue();
                codigoMejorCliente = entry.getKey();
            }
        }

        // Buscar al cliente por el código para mostrar sus datos
        for (Cliente c : clientes) {
            if (c.getCodigoCliente().equals(codigoMejorCliente)) {
                System.out.println("El mejor cliente es: " + c.getNombre() + " con un consumo de $" + mayorConsumo);
                return;
            }
        }
    }

    public void mostrarPedidosRegistrados() {
        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }
        for (Map.Entry<String, Double> entry : mapaPedidos.entrySet()) {
            System.out.println("Código Cliente: " + entry.getKey() + " | Consumo: $" + entry.getValue());
        }
    }
}
