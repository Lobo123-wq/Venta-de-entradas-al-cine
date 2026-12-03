package Bibliotecas;

/**
 * Biblioteca propia que contiene los métodos para procesar
 * la venta de entradas al cine.
 */
public class Metodos {

    // Imprime el encabezado del ticket entre dos líneas de signos igual.
    public static void mostrarTitulo() {
        System.out.println("================================");
        System.out.println("       CINE ESPE - TICKET");
        System.out.println("================================");
    }

    // Multiplica la cantidad de entradas por el precio de cada una.
    public static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    // Devuelve true cuando el cliente compra cinco entradas o más.
    public static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    // Calcula el 10 % del subtotal si tiene descuento; caso contrario devuelve cero.
    // Para verificar la condición, llama al método tieneDescuento().
    public static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0.0;
    }

    // Entrega un punto por cada cinco dólares completos del total pagado.
    // El cast a int descarta la parte decimal.
    public static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    // Imprime el detalle de la compra con dos decimales, excepto los puntos.
    public static void mostrarTicket(String nombre, double subtotal,
                                     double descuento, double total, int puntos) {
        System.out.println();
        System.out.println("----------- TICKET -----------");
        System.out.println("Cliente: " + nombre);
        System.out.printf("Subtotal:          $%.2f%n", subtotal);
        System.out.printf("Descuento:         $%.2f%n", descuento);
        System.out.printf("Total a pagar:     $%.2f%n", total);
        System.out.println("Puntos acumulados: " + puntos);
        System.out.println("------------------------------");
        System.out.println("¡Gracias por su compra!");
    }
}
