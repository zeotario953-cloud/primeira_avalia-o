import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("informe a temperatura em grau celsius:");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius*9/5)+32;
        double kelvin = celsius+273+15;
        System.out.println("Conversão de Temperaturas ");
        System.out.printf("Temperatura original: %.2f °C%n", celsius);
        System.out.printf("Convertida para Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Convertida para Kelvin: %.2f K%n", kelvin);

    }
}
