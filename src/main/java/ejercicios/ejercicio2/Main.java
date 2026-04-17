package ejercicios.ejercicio2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Numero> numeros = new ArrayList<>();
        try (Scanner in = new Scanner(new File("ficheros/hexadecimal.txt"))) {
            while (in.hasNextLine()) {
                String linea = in.nextLine().trim();
                try {
                    Numero numero = new Numero(linea, SistemaNumerico.HEXADECIMAL);
                    numeros.add(numero);
                } catch (FormatoNumeroException e) {
                    System.err.printf("%s genera %s%n", linea, e);;
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println(e);
        }
        long suma = Numero.calcularSumarListaNumeros(numeros);
        System.out.printf("\nLa suma decimal de los valores es %d%n", suma);
    }
}
