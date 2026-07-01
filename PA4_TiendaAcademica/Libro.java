public class Libro extends Producto implements Descuento {

    private String autor;
    private String editorial;

    // Constructor
    public Libro(String codigo, String nombre, double precio, int stock,
                 String autor, String editorial) {

        super(codigo, nombre, precio, stock);

        this.autor = autor;
        this.editorial = editorial;
    }

    // Implementación de la interfaz
    @Override
    public double aplicarDescuento() {
        return precio * 0.90; // 10% de descuento
    }

    // Sobrescritura del método abstracto
    @Override
    public void mostrarInformacion() {

        System.out.println("===== LIBRO =====");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Autor: " + autor);
        System.out.println("Editorial: " + editorial);
        System.out.println("Precio: S/ " + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Precio con descuento: S/ " + aplicarDescuento());
    }

}