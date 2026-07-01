import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Tienda tienda = new Tienda();

        int opcion;

        do {

            System.out.println("\n===== TIENDA ACADÉMICA =====");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Registrar Útil Escolar");
            System.out.println("3. Mostrar Productos");
            System.out.println("4. Buscar Producto");
            System.out.println("5. Ordenar Productos por Precio");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Código: ");
                    String codigoL = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreL = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioL = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stockL = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    Libro libro = new Libro(codigoL, nombreL, precioL, stockL, autor, editorial);

                    if (tienda.registrarProducto(libro)) {
                        System.out.println("Libro registrado correctamente.");
                    } else {
                        System.out.println("El código ya existe.");
                    }

                    break;

                case 2:

                    System.out.print("Código: ");
                    String codigoU = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombreU = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioU = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stockU = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Material: ");
                    String material = sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    UtilEscolar util = new UtilEscolar(codigoU, nombreU, precioU, stockU, material, tipo);

                    if (tienda.registrarProducto(util)) {
                        System.out.println("Útil escolar registrado correctamente.");
                    } else {
                        System.out.println("El código ya existe.");
                    }

                    break;

                case 3:

                    tienda.mostrarProductos();

                    break;

                case 4:

                    System.out.print("Ingrese el código: ");
                    String codigoBuscar = sc.nextLine();

                    Producto producto = tienda.buscarProducto(codigoBuscar);

                    if (producto != null) {
                        producto.mostrarInformacion();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 5:

                    tienda.ordenarPorPrecio();
                    System.out.println("Lista ordenada por precio.");
                    tienda.mostrarProductos();

                    break;

                case 6:

                    System.out.println("Gracias por usar el sistema.");

                    break;

                default:

                    System.out.println("Opción inválida.");

            }

        } while (opcion != 6);

        sc.close();

    }

}