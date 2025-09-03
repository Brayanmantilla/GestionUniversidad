package gestion.universidad;

import java.util.HashSet;
import java.util.Set;

/**
 * Representa a un Profesor, que es un tipo de Persona.
 */
public class Profesor extends Persona {
    private Set<String> asignaturas;

    public Profesor(String dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(dni, nombre, apellido, fechaNacimiento);
        this.asignaturas = new HashSet<>();
    }

    @Override
    public String getRol() {
        return "Profesor";
    }

    // Método para agregar una asignatura única
    public void agregarAsignatura(String asignatura) {
        if (asignaturas.add(asignatura)) {
            System.out.println("Asignatura '" + asignatura + "' asignada con éxito al profesor " + nombre + " " + apellido + ".");
        } else {
            System.out.println(">> El profesor ya tiene asignada la asignatura '" + asignatura + "'.");
        }
    }

    public Set<String> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Asignaturas: " + asignaturas;
    }
}