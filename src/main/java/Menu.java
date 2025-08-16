import java.util.Scanner;

public class Menu {
    private final Scanner scanner = new Scanner(System.in);
    private final Conversor conversor = new Conversor();

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println(""" 
                    \nBienvenido al Conversor de Monedas
                    1. Dólar → Peso Argentino
                    2. Dólar → Euro
                    3. Libra Esterlina → Dólar
                    4. Real Brasileño → Dólar
                    5. Peso Chileno → Dólar
                    6. Yen Japonés → Dólar
                    7. Salir
                    Elige una opción: 
                    """);
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1 -> convertir("USD", "ARS");
                case 2 -> convertir("USD", "EUR");
                case 3 -> convertir("GBP", "USD");
                case 4 -> convertir("BRL", "USD");
                case 5 -> convertir("CLP", "USD");
                case 6 -> convertir("JPY", "USD");
                case 7 -> System.out.println("¡Gracias por usar el conversor!");
                default -> System.out.println("Opción inválida, intenta de nuevo.");
            }
        } while (opcion != 7);
    }

    private void convertir(String monedaOrigen, String monedaDestino) {
        try {
            System.out.print("Ingresa la cantidad a convertir: ");
            double cantidad = Double.parseDouble(scanner.nextLine());
            double resultado = conversor.convertir(monedaOrigen, monedaDestino, cantidad);
            System.out.printf("El valor de %.2f %s corresponde a %.2f %s\n",
                    cantidad, monedaOrigen, resultado, monedaDestino);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Por favor, ingresa un número.");
        } catch (Exception e) {
            System.out.println("Error al realizar la conversión: " + e.getMessage());
        }
    }
}