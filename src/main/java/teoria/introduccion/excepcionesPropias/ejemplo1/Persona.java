package teoria.introduccion.excepcionesPropias.ejemplo1;

public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) throws PersonaException{
        if (edad > 0 && edad < 150) {
            this.nombre = nombre;
            this.edad = edad;
        } else
            throw new PersonaException("edad no válida");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    @Override
    public String toString() {
        return String.format("Nombre: %s, edad: %d", nombre, edad);
    }
}
