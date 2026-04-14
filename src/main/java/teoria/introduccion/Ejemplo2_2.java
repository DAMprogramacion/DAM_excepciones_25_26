package teoria.introduccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejemplo2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        List<Integer> numeros = new ArrayList<>();
        do {
            System.out.println("Introduce número entero:");
            String sNumero = scanner.nextLine();
            if (sNumero.matches("[0-9]+")) {  //regex solo formato número entero
                int iNumero = Integer.parseInt(sNumero);
                numeros.add(iNumero);
                contador++;
            } else
                System.out.printf("Valor %s con formato incorrecto%n", sNumero);

        } while (contador < 5);
        double media =  numeros.stream().
                mapToInt(Integer::intValue).
                average().
                orElse(0);
        System.out.printf("La media de valores introducidos es %.2f%n", media);
    }
}
