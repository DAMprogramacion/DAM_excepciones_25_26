package teoria.introduccion.excepcionesPropias.ejemplo1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //crear una lista de objetos Persona (de nuestro package)
        List<Persona> personas = new ArrayList<>();
        //abrir el Scanner para leer el fichero personas.csv
        //tratar la excepción de FileNotFound con try - resources block
        String pathname = "ficheros/personas.csv";
        try (Scanner scanner = new Scanner(new File(pathname))) { //se cierra solo el escaner
            //hasNextLine
            //nextLine
            //split
            while (scanner.hasNextLine()){
                String linea =  scanner.nextLine();
                String[] tokens = linea.split(",");
                String nombre = tokens[0];
                String sEdad  = tokens[1];
                try {
                    int iEdad     = Integer.parseInt(sEdad);
                    Persona persona = new Persona(nombre, iEdad);
                    personas.add(persona);
                } catch (NumberFormatException e) {
                    System.err.printf("Formato de %s no correcto%n", sEdad);;
                } catch (PersonaException e) {
                    System.err.println(e);
                }

            }
        } catch (FileNotFoundException e) {
            System.err.printf("Fichero no encontrado: %s%n", pathname);
        }
        personas.forEach(System.out::println);
    }
}
