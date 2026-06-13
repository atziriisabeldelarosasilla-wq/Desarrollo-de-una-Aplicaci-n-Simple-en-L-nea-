/**
 * Clase que representa un Producto en el inventario.
 * Aplica conceptos de encapsulamiento y visibilidad privada.
 */
class Producto {
    // 1. ATRIBUTOS PRIVADOS (Visibilidad privada según la Unidad 2)
    private String nombre;
    private double precio;

    /**
     * CONSTRUCTOR: Inicializa el producto con su nombre y precio básicos.
     */
    public Producto(String nombre, double precio) {
        this.nombre = nombre; // 'this' hace referencia al objeto actual
        this.precio = precio;
    }

    /**
     * MÉTODO DE ACCIÓN: Aplica un descuento sobre el precio actual.
     */
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double descuento = this.precio * (porcentaje / 100);
            this.precio -= descuento;
            System.out.println("Descuento del " + porcentaje + "% aplicado a " + this.nombre);
        } else {
            System.out.println("Error: Porcentaje no válido.");
        }
    }

    /**
     * MÉTODO DE ACCIÓN: Imprime en consola la información del objeto.
     */
    public void mostrarInformacion() {
        System.out.println("--- Información del Producto ---");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio Actual: $" + this.precio);
        System.out.println("--------------------------------");
    }

    // MÉTODOS GETTERS Y SETTERS (Acceso seguro a atributos privados)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        }
    }
} // <--- Aquí termina la clase Producto


/**
 * CLASE PRINCIPAL: Cumple con el requisito obligatorio de llamarse 'Main'
 * y ser la única clase pública del archivo.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Iniciando Gestión de Productos ===");

        // 2. INSTANCIACIÓN: Creación de instancias independientes en memoria
        Producto producto1 = new Producto("Laptop Gamer", 25000.0);
        Producto producto2 = new Producto("Mouse Óptico", 450.0);

        // 3. PRUEBA DE MÉTODOS
        System.out.println("\nEstado Inicial:");
        producto1.mostrarInformacion();
        producto2.mostrarInformacion();

        // Enviando mensaje para aplicar descuento al producto 1
        System.out.println("\nModificando Estado:");
        producto1.aplicarDescuento(15);

        // Verificando los cambios en consola
        System.out.println("\nEstado Actualizado:");
        producto1.mostrarInformacion();
        producto2.mostrarInformacion(); // El producto 2 permanece intacto
    }
}