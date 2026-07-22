import java.util.ArrayList;
import java.util.List;

// ============================================================================
// 1. INTERFAZ: Descontable
// Define un comportamiento común para productos que admiten promociones.
// ============================================================================
interface Descontable {
    // Método abstracto que obliga a implementar la lógica de descuento
    void aplicarDescuento(double porcentaje);
}


// ============================================================================
// 2. CLASE ABSTRACTA: Producto
// Sirve como plantilla base. Define atributos comunes y exige implementar 
// el método abstracto calcularPrecioFinal().
// ============================================================================
abstract class Producto {
    // Atributos protegidos (protected) para que las subclases puedan acceder a ellos
    protected String nombre;
    protected double precioBase;
    protected int stock;

    // Constructor común para inicializar los atributos principales
    public Producto(String nombre, double precioBase, int stock) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Métodos Getters y Setters para encapsulamiento
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getStock() { return stock; }

    // MÉTODOS ABSTRACTOS: Cada subclase implementa su propia lógica de cálculo
    public abstract double calcularPrecioFinal();

    // Método común para imprimir información del producto
    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre + " | Stock: " + stock + " unidades | Precio Base: $" + precioBase);
    }
}


// ============================================================================
// 3. SUBCLASE: Electronico (Hereda de Producto)
// ============================================================================
class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String nombre, double precioBase, int stock, int garantiaMeses) {
        super(nombre, precioBase, stock); // Llamada al constructor de la clase abstracta
        this.garantiaMeses = garantiaMeses;
    }

    // Sobrescritura (Polimorfismo): Añade un costo fijo del 5% por póliza de garantía
    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.05;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println(" -> Tipo: Electrónico | Garantía: " + garantiaMeses + " meses | Precio Final c/seguro: $" + calcularPrecioFinal());
    }
}


// ============================================================================
// 4. SUBCLASE: Alimento (Hereda de Producto e implementa Descontable)
// ============================================================================
class Alimento extends Producto implements Descontable {
    private int diasParaCaducar;

    public Alimento(String nombre, double precioBase, int stock, int diasParaCaducar) {
        super(nombre, precioBase, stock);
        this.diasParaCaducar = diasParaCaducar;
    }

    // Implementación del método de la interfaz Descontable
    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precioBase -= (this.precioBase * (porcentaje / 100));
    }

    // Sobrescritura (Polimorfismo): Si le quedan 3 días o menos, aplica 20% de descuento
    @Override
    public double calcularPrecioFinal() {
        if (diasParaCaducar <= 3) {
            return precioBase * 0.80;
        }
        return precioBase;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println(" -> Tipo: Alimento | Días p/caducar: " + diasParaCaducar + " | Precio Final: $" + calcularPrecioFinal());
    }
}


// ============================================================================
// 5. SUBCLASE: Ropa (Hereda de Producto e implementa Descontable)
// ============================================================================
class Ropa extends Producto implements Descontable {
    private String talla;

    public Ropa(String nombre, double precioBase, int stock, String talla) {
        super(nombre, precioBase, stock);
        this.talla = talla;
    }

    // Implementación del método de la interfaz Descontable
    @Override
    public void aplicarDescuento(double porcentaje) {
        this.precioBase -= (this.precioBase * (porcentaje / 100));
    }

    // Sobrescritura (Polimorfismo)
    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println(" -> Tipo: Ropa | Talla: " + talla + " | Precio Final: $" + calcularPrecioFinal());
    }
}


// ============================================================================
// 6. CLASE PRINCIPAL: Main (Demostración de Polimorfismo)
// ============================================================================
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  SISTEMA DE GESTIÓN DE INVENTARIOS (POLIMORFISMO) ");
        System.out.println("==================================================\n");

        // POLIMORFISMO EN ACCIÓN:
        // Una lista genérica de la clase abstracta 'Producto' almacena
        // instancias de subclases derivadas completamente distintas.
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("Laptop Gamer", 15000.0, 5, 12));
        inventario.add(new Alimento("Leche Entera 1L", 25.0, 30, 2)); // Próxima a caducar
        inventario.add(new Ropa("Chamarra de Mezclilla", 800.0, 15, "L"));

        // Demostración de uso de la Interfaz Descontable
        System.out.println("--- 1. Aplicando Promoción Especial de Temporada en Ropa ---");
        for (Producto p : inventario) {
            if (p instanceof Descontable) {
                if (p instanceof Ropa) {
                    ((Descontable) p).aplicarDescuento(15); // Aplicamos 15% de descuento
                    System.out.println("¡Descuento de temporada aplicado con éxito a: " + p.getNombre() + "!");
                }
            }
        }

        System.out.println("\n--- 2. Impresión General del Inventario (Polimorfismo) ---");
        double valorTotalInventario = 0.0;

        // Recorremos la lista de forma uniforme usando el tipo base 'Producto'
        for (Producto p : inventario) {
            // El programa decide en tiempo de ejecución qué método 'mostrarDetalles()' 
            // y 'calcularPrecioFinal()' invocar según el tipo de objeto real.
            p.mostrarDetalles();
            double subtotal = p.calcularPrecioFinal() * p.getStock();
            valorTotalInventario += subtotal;
            System.out.println("   Subtotal acumulado en stock: $" + subtotal);
            System.out.println("--------------------------------------------------");
        }

        System.out.println("\nValor Total Estimado del Inventario: $" + valorTotalInventario);
        System.out.println("==================================================");
    }
}