import java.util.Locale;
import java.util.Scanner;
import Bibliotecas.Metodos;

/**
 * Clase principal del ejercicio Venta de entradas al cine.
 * Solicita los datos y llama a los métodos de la biblioteca Metodos.
 */
public class App {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // Llama al método de la biblioteca para mostrar el encabezado.
        Metodos.mostrarTitulo();

        // Solicita el nombre del cliente y comprueba que no esté vacío.
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = sc.nextLine().trim();

        while (nombre.isEmpty()) {
            System.out.print("El nombre no puede estar vacío. Ingrese nuevamente: ");
            nombre = sc.nextLine().trim();
        }

        // Solicita una cantidad entera de entradas mayor que cero.
        int entradas;
        while (true) {
            System.out.print("Ingrese la cantidad de entradas: ");
            if (sc.hasNextInt()) {
                entradas = sc.nextInt();
                if (entradas > 0) {
                    break;
                }
            } else {
                sc.next(); // Descarta el dato que no es un número entero.
            }
            System.out.println("Error: ingrese una cantidad entera mayor que cero.");
        }

        // Solicita un precio numérico mayor que cero.
        double precio;
        while (true) {
            System.out.print("Ingrese el precio de cada entrada: ");
            if (sc.hasNextDouble()) {
                precio = sc.nextDouble();
                if (precio > 0) {
                    break;
                }
            } else {
                sc.next(); // Descarta el dato que no es numérico.
            }
            System.out.println("Error: ingrese un precio mayor que cero.");
        }

        // Llama a la biblioteca para calcular el subtotal.
        double subtotal = Metodos.calcularSubtotal(entradas, precio);

        // Llama a la biblioteca para calcular el descuento.
        double descuento = Metodos.calcularDescuento(subtotal, entradas);

        // Resta el descuento al subtotal para obtener el total a pagar.
        double total = subtotal - descuento;

        // Llama a la biblioteca para calcular los puntos del cliente.
        int puntos = Metodos.calcularPuntos(total);

        // Llama al método de la biblioteca que imprime todos los datos del ticket.
        Metodos.mostrarTicket(nombre, subtotal, descuento, total, puntos);

        sc.close();
    }
}
