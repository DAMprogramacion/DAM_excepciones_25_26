package teoria.introduccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejemplo2_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        List<Integer> numeros = new ArrayList<>();
        do {
            System.out.println("Introduce número entero:");
            int numero = scanner.nextInt();
            numeros.add(numero);
            contador++;
        } while (contador < 5);
        double media =  numeros.stream().
                            mapToInt(Integer::intValue).
                            average().
                            orElse(0);
        System.out.printf("La media de valores introducidos es %.2f%n", media);
    }
    //posibilidad de excepción: Exception in thread "main" java.util.InputMismatchException
}
