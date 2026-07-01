import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class Tienda {

    private ArrayList<Producto> productos;
    private HashSet<String> codigos;

    // Constructor
    public Tienda() {
        productos = new ArrayList<>();
        codigos = new HashSet<>();
    }

    // Registrar producto
    public boolean registrarProducto(Producto producto) {

        if (codigos.contains(producto.getCodigo())) {
            return false;
        }

        productos.add(producto);
        codigos.add(producto.getCodigo());

        return true;
    }

    // Mostrar productos
    public void mostrarProductos() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (Producto producto : productos) {
            producto.mostrarInformacion();
            System.out.println("-------------------------");
        }
    }

    // Buscar por código
    public Producto buscarProducto(String codigo) {

        for (Producto producto : productos) {

            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }

        }

        return null;
    }

    // Ordenar por precio
    public void ordenarPorPrecio() {

        Collections.sort(productos, Comparator.comparingDouble(Producto::getPrecio));

        System.out.println("Productos ordenados correctamente.");
    }

}