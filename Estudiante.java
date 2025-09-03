package gestion.universidad;

/**
 * Representa a un Estudiante, que es un tipo de Persona.
 */
public class Estudiante extends Persona {

    public Estudiante(String dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(dni, nombre, apellido, fechaNacimiento);
    }

    @Override
    public String getRol() {
        return "Estudiante";
    }
}