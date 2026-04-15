package teoria.introduccion.excepcionesPropias.ejemplo2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main2 {
    public static void main(String[] args) {
        Set<Rectangulo> rectangulos = new HashSet<>();
        //usando un scanner, solicitamos datos
        Scanner sc = new Scanner(System.in);
        //hasta que NO tengamos tres rectángulos en el Set, solicitamos datos
        //no puede haber rectángulos iguales (el Set se traga solo uno)
        //puede lanzarse la excepción para base y/o altura negativa
        while (rectangulos.size() < 3) {
            System.out.println("Introduce la base");
            double base = sc.nextDouble();
            System.out.println("Introduce la altura");
            double altura = sc.nextDouble();
            try {
                Rectangulo rectangulo = new Rectangulo(base, altura);
                rectangulos.add(rectangulo);
            } catch (RectanguloException e) {
                System.out.println(e);
            }
        }

        rectangulos.forEach(System.out::println);



    }
}
