/*14. Ejercicio práctico: Implementa un método que reciba una lista de objetos
Persona y elimine todas las personas menores de 18 años usando Iterator
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() { return edad; }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}

public class MenorDeEdad {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            List<Persona> listaPersonas = new ArrayList<>();

            System.out.println("Introduce los 'Nombre, Edad',(Escribe 'salir' para terminar);  ");

            while (true) {
                String entrada = sc.nextLine();

                if (entrada.equalsIgnoreCase("salir")) break;

                try {
                    String[] partes = entrada.split(",");

                    String nombre = partes[0].trim();
                    int edad = Integer.parseInt(partes[1].trim());

                    listaPersonas.add(new Persona(nombre, edad));
                } catch (Exception e) {
                    System.out.println("Error");
                }
            }

            System.out.println("Lista completa: " + listaPersonas);

            eliminarMenores(listaPersonas);

            System.out.println("Lista sin menores: " + listaPersonas);
        }
    }

    public static void eliminarMenores(List<Persona> personas) {
        Iterator<Persona> it = personas.iterator();
        while (it.hasNext()) {
            if (it.next().getEdad() < 18) {
                it.remove();
            }
        }
    }
}
