package teoria.introduccion.ejemplo3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        String pathname = "ficheros/personas.csv";
        try (Scanner scanner = new Scanner(new File(pathname))) { //no hace falta bloque finally
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine();
                String[] tokens = linea.split(",");
                String nombre = tokens[0];
                String sEdad = tokens[1];
                try {
                    int iEdad = Integer.parseInt(sEdad);
                    if (iEdad > 0 && iEdad < 150) { //no queremos edades negativas o superiores a 150
                        Persona persona = new Persona(nombre, iEdad);
                        personas.add(persona);
                    }
                } catch (NumberFormatException e) {
                    System.err.printf("El valor %s no corresponde a un formato número%n", sEdad);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.printf("El fichero %s no existe%n", pathname);
        }
        personas.forEach(System.out::println);
    }
}
