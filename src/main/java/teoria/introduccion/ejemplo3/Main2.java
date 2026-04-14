package teoria.introduccion.ejemplo3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        Scanner scanner = null;
        String pathname = null;
       // String sEdad    = null; ya no hace falta a este nivel
        try {
            pathname =  "ficheros/personas.csv";
            scanner = new Scanner(new File(pathname));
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
            System.err.println("No existe el fichero " + pathname);
        } /*catch (NumberFormatException e) {
            System.err.printf("El valor %s no corresponde a un formato número%n", sEdad);
        }*/ //no funciona, porque al leer un formato no número sigue hacia el finally y no lee más datos

        finally {

            if (scanner != null) {
                System.out.println("Cerrando el escaner");
                scanner.close();
            }//no olvidar cerrar el Scanner
        }

        personas.forEach(System.out::println);

    }
}
