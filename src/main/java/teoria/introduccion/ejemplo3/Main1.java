package teoria.introduccion.ejemplo3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) throws FileNotFoundException {
        List<Persona> personas = new ArrayList<>();
        Scanner scanner = new Scanner(new File("ficheros/personas.csv"));
        while (scanner.hasNextLine()) {
            String linea = scanner.nextLine();
            String[] tokens = linea.split(",");
            String nombre = tokens[0];
            String sEdad  = tokens[1];
            if (sEdad.matches("[1-9][0-9]?")) {
                int iEdad = Integer.parseInt(sEdad);
                Persona persona = new Persona(nombre, iEdad);
                personas.add(persona);
            }
        }
        scanner.close();  //no olvidar cerrar el Scanner
        personas.forEach(System.out::println);

    }
}
