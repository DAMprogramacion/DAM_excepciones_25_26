package teoria.introduccion.excepcionesPropias.ejemplo2;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        //usamos un Scanner
        Scanner sc = new Scanner(System.in);
        //leemos dos doubles para crear y rectángulo
        System.out.println("Introduce la altura");
        double altura = sc.nextDouble();
        System.out.println("Introduce la base");
        double base = sc.nextDouble();
        try {
            Rectangulo rectangulo = new Rectangulo(base, altura);
            System.out.println(rectangulo);
        } catch (RectanguloException e) {
            System.err.println(e);
        }

    }
}
