package ejercicios.ejercicio1;

public class Triangulo {
    private int a;
    private int b;
    private int c;

    private Triangulo(int a, int b, int c) throws TrianguloException{
        if (sePuedeFormarTriangulo(a, b, c)) {
            this.a = a;
            this.b = b;
            this.c = c;
        } else
            throw new TrianguloException("con esos lados no se puede formar un triángulo");
    }

    public int getA() {
        return a;
    }

    public void setA(int a) throws TrianguloException{
        if (sePuedeFormarTriangulo(a, this.b, this.c))
            this.a = a;
        else
            throw new TrianguloException("con esos lados no se puede formar un triángulo");
    }

    public int getB() {
        return b;
    }

    public void setB(int b) throws TrianguloException{
        if (sePuedeFormarTriangulo(this.a, b, this.c))
            this.b = b;
        else
            throw new TrianguloException("con esos lados no se puede formar un triángulo");
    }

    public int getC() {
        return c;
    }

    public void setC(int c) throws TrianguloException{
        if (sePuedeFormarTriangulo(this.a, this.b, c))
            this.c = c;
        else
            throw new TrianguloException("con esos lados no se puede formar un triángulo");
    }
    private static boolean sePuedeFormarTriangulo(int a, int b, int c) {
        return (a + b > c  && a + c > b && b + c > a);
    }
    public static Triangulo crearTriangulo(int a, int b, int c) throws TrianguloException{
        return new Triangulo(a, b, c);
    }

    public static void main(String[] args) {
        try {
            Triangulo t1 = Triangulo.crearTriangulo(1 , 2, 1);
            System.out.println("Formado triángulo");
        } catch (TrianguloException e) {
            System.out.println(e);
        }
        try {
            Triangulo t1 = Triangulo.crearTriangulo(10 , 10, 10);
            System.out.println("Formado triángulo");
        } catch (TrianguloException e) {
            System.out.println(e);
        }
    }


}
