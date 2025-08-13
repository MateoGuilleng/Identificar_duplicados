import java.util.*;

class Persona {
    private String nombre;
    private int identificacion;
    private int edad;

    public Persona(String nombre, int identificacion, int edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Persona)) return false;
        Persona otra = (Persona) obj;
        return this.identificacion == otra.identificacion &&
               this.edad == otra.edad &&
               Objects.equals(this.nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, identificacion, edad);
    }

    @Override
    public String toString() {
        return "Persona(nombre=\"" + nombre + "\", id=" + identificacion + ", edad=" + edad + ")";
    }
}

class Estacion {
    private Set<Persona> personas;

    public Estacion() {
        personas = new LinkedHashSet<>();
    }

    public void agregarPersona(Persona persona) {
        personas.add(persona);
    }

    public Set<Persona> obtenerPersonas() {
        return new LinkedHashSet<>(personas);
    }
}


class Centralizador {
    private List<Estacion> estaciones;
    private Set<Persona> personasProcesadas;

    public Centralizador() {
        estaciones = new ArrayList<>();
        personasProcesadas = new LinkedHashSet<>();
    }

    public void agregarEstacion(Estacion estacion) {
        estaciones.add(estacion);
    }

    public void mostrarDatos() {
        personasProcesadas.clear();

        for (int i = 0; i < estaciones.size(); i++) {
            Estacion estacion = estaciones.get(i);
            System.out.println("Personas en estación " + (i + 1) + ":");
            for (Persona persona : estacion.obtenerPersonas()) {
                System.out.println("  " + persona);
                personasProcesadas.add(persona);
            }
            System.out.println();
        }

        System.out.println("Personas procesadas (sin duplicados):");
        for (Persona persona : personasProcesadas) {
            System.out.println("  " + persona);
        }
    }
}


public class Main {
    public static void main(String[] args) {

        Estacion estacion1 = new Estacion();
        estacion1.agregarPersona(new Persona("Juan", 1252, 18));
        estacion1.agregarPersona(new Persona("Raul", 2252, 18));
        estacion1.agregarPersona(new Persona("Janeth", 1587, 18));
        estacion1.agregarPersona(new Persona("Janeth", 1587, 18)); // Duplicado

        Estacion estacion2 = new Estacion();
        estacion2.agregarPersona(new Persona("Juan", 1252, 18));
        estacion2.agregarPersona(new Persona("Mery", 3225, 21));
        estacion2.agregarPersona(new Persona("Jenny", 2557, 18));
        estacion2.agregarPersona(new Persona("Janeth", 1587, 18));

        Estacion estacion3 = new Estacion();
        estacion3.agregarPersona(new Persona("Julio", 2222, 18));
        estacion3.agregarPersona(new Persona("Alex", 2558, 18));
        estacion3.agregarPersona(new Persona("Janeth", 1587, 18));

        // Centralizar y mostrar datos
        Centralizador centralizador = new Centralizador();
        centralizador.agregarEstacion(estacion1);
        centralizador.agregarEstacion(estacion2);
        centralizador.agregarEstacion(estacion3);

        centralizador.mostrarDatos();
    }
}