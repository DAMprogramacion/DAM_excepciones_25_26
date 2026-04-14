package teoria.introduccion;

import java.util.Scanner;

public class Ejemplo1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("DIVISÓN DE ENTEROS");
        System.out.println("Introduce el numerador entero:");
        int numerador = scanner.nextInt();
        System.out.println("Introduce el denominador entero:");
        int denominador = scanner.nextInt();
        if (denominador != 0) {
            int divisionEntera = numerador / denominador;
            System.out.printf("%d / %d = %d%n", numerador, denominador, divisionEntera);
        } else
            System.out.println("No se puede hacer la división por cero");
        System.out.println("DIVISÓN DE REALES");
        System.out.println("Introduce el numerador real");
        double dNumerador = scanner.nextDouble();
        System.out.println("Introduce el denominador real");
        double dDenominador = scanner.nextDouble();
        double divisionReal = dNumerador / dDenominador;
        if (Double.isInfinite(divisionReal) || Double.isNaN(divisionReal))
            System.out.println("División por cero");
        else
            System.out.printf("%.2f / %.2f = %.2f", dNumerador, dDenominador, divisionReal);

    }
}
