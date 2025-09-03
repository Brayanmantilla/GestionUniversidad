package gestion.universidad;

public abstract class Persona {
    protected String dni;
    protected String nombre;
    protected String apellido;
    protected FechaNacimiento fechaNacimiento;

    public Persona(String dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Getters
    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public FechaNacimiento getFechaNacimiento() { return fechaNacimiento; }

    public abstract String getRol();

    @Override
    public String toString() {
        return "DNI: " + dni +
               ", Nombre: " + nombre + " " + apellido +
               ", Rol: " + getRol() +
               ", Fecha de Nacimiento: " + fechaNacimiento;
    }
}