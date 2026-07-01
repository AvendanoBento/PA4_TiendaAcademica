public class UtilEscolar extends Producto implements Descuento {

    private String material;
    private String tipo;

    // Constructor
    public UtilEscolar(String codigo, String nombre, double precio, int stock,
                       String material, String tipo) {

        super(codigo, nombre, precio, stock);

        this.material = material;
        this.tipo = tipo;
    }

    // Implementación de la interfaz
    @Override
    public double aplicarDescuento() {
        return precio * 0.95; // 5% de descuento
    }

    // Sobrescritura del método abstracto
    @Override
    public void mostrarInformacion() {

        System.out.println("===== ÚTIL ESCOLAR =====");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Material: " + material);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio: S/ " + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Precio con descuento: S/ " + aplicarDescuento());
    }

}