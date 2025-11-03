import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Conversor de Temperatura (°C para °F e K) ---");
        System.out.println("Digite a temperatura em graus Celsius (°C):");


        double celsius = scanner.nextDouble();


        scanner.close();


        double fahrenheit = (celsius * 1.8) + 32;


        double kelvin = celsius + 273.15;


        System.out.println("\n--- Resultados da Conversão ---");
        System.out.printf("Temperatura em Celsius: %.2f°C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f°F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        System.out.println("------------------------------------");
    }
}