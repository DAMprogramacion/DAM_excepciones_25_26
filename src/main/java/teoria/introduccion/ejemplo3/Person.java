package teoria.introduccion.ejemplo3;

public record Person(String name, int age) {
    @Override
    public String toString() {
        return String.format("Nombre: %s, edad: %d", name, age);
    }
}
