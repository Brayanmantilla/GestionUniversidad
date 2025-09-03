package gestion.universidad;

/**
 * Representa a un Administrativo, que es un tipo de Persona.
 */
public class Administrativo extends Persona {

    public Administrativo(String dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(dni, nombre, apellido, fechaNacimiento);
    }

    @Override
    public String getRol() {
        return "Administrativo";
    }
}