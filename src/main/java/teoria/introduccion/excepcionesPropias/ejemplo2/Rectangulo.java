package teoria.introduccion.excepcionesPropias.ejemplo2;

import java.util.Objects;

public class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) throws RectanguloException{
        if (base > 0 && altura > 0) {
            this.base = base;
            this.altura = altura;
        } else
            throw new RectanguloException("Altura y/o base deben ser positivas");
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getPerimetro() {
        return base * 2 + altura * 2;
    }
    public double getArea() {
        return base * altura;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Rectangulo that = (Rectangulo) o;
        return Double.compare(base, that.base) == 0 && Double.compare(altura, that.altura) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(base, altura);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rectángulo").append('\n');
        stringBuilder.append("altura =").append(String.format("%.2f", altura)).append('\n');
        stringBuilder.append("base = ").append(String.format("%.2f", base)).append('\n');
        stringBuilder.append("perímetro = ").append(String.format("%.2f", getPerimetro())).append('\n');
        stringBuilder.append("area = ").append(String.format("%.2f", getArea())).append('\n');
        return stringBuilder.toString();
    }
}
