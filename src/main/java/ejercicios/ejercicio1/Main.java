package ejercicios.ejercicio1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Triangulo> triangulos = new ArrayList<>();
        try (Scanner sc = new Scanner(new File("ficheros/triangulos.csv"))) {
          //  sc.nextLine(); //quitar la cabecera la puedo quitar si controlo NumberFormatException
            int a = -1, b = -1, c = -1;
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] tokens = linea.split(",");

                try {
                    a = Integer.parseInt(tokens[0]);
                    b = Integer.parseInt(tokens[1]);
                    c = Integer.parseInt(tokens[2]);
                    Triangulo triangulo = Triangulo.crearTriangulo(a, b, c);
                    triangulos.add(triangulo);
                } catch (TrianguloException  e) {
                    System.err.printf("%d, %d, %d, %s%n", a, b, c, e);
                } catch (NumberFormatException e) {
                    System.err.printf("%s%n", e);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println(e);
        }
        System.out.printf("Nº de triángulos formados %d%n", triangulos.size());
    }

}
