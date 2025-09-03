package gestion.universidad;

import java.util.HashMap;
import java.util.Map;

public class Universidad {
    private String nombre;
    private Map<String, Persona> participantes; // 🔹 clave = DNI
    private Map<Integer, Actividad> actividades;
    private int contadorActividades = 0;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.participantes = new HashMap<>();
        this.actividades = new HashMap<>();
    }

    public String getNombre() {
        return nombre;
    }

    public Map<String, Persona> getParticipantes() {
        return participantes;
    }

    public void agregarParticipante(Persona persona) {
        if (participantes.containsKey(persona.getDni())) {
            System.out.println(">> Error: Ya existe un participante con el DNI " + persona.getDni());
        } else {
            participantes.put(persona.getDni(), persona);
            System.out.println("Se ha agregado a " + persona.getNombre() + " " + persona.getApellido() +
                    " como " + persona.getRol() + " con DNI " + persona.getDni());
        }
    }

    public void registrarActividad(Actividad actividad) {
        actividades.put(++contadorActividades, actividad);
        System.out.println("Se ha registrado la actividad '" + actividad.getDescripcion() +
                "' con ID " + contadorActividades);
    }

    public void mostrarInformacion() {
        System.out.println("\n--- Información de la Universidad: " + nombre + " ---");

        System.out.println("\n=== MIEMBROS DE LA UNIVERSIDAD ===");
        for (Persona persona : participantes.values()) {
            System.out.println("- " + persona);
        }

        System.out.println("\n=== ACTIVIDADES REGISTRADAS ===");
        for (Map.Entry<Integer, Actividad> entry : actividades.entrySet()) {
            System.out.println("ID " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("\n-------------------------------------------------");
    }
}