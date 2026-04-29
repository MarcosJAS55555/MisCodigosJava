import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Persona[] personas = new Persona[3];

        // Capturar datos
        for (int i = 0; i < personas.length; i++) {
            System.out.println("Ingrese los datos de la persona " + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad (número): ");
            int edad = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Sexo (hombre/mujer): ");
            String sexo = sc.nextLine();

            System.out.print("Ubicación (estado, país): ");
            String ubicacion = sc.nextLine();

            System.out.print("Hobbie: ");
            String hobbie = sc.nextLine();

            System.out.print("Ocupación: ");
            String ocupacion = sc.nextLine();

            personas[i] = new Persona(nombre, edad, sexo, ubicacion, hobbie, ocupacion);

            System.out.println("------------------------");
        }

        // Mostrar personas
        System.out.println("\nPersonas registradas:");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // MATCHES
        System.out.println("\nResultados de MATCH:");

        for (int i = 0; i < personas.length; i++) {
            for (int j = i + 1; j < personas.length; j++) {

                if (personas[i].esCompatible(personas[j])) {
                    System.out.println("MATCH entre "
                            + personas[i].getNombre() + " y "
                            + personas[j].getNombre());
                } else {
                    System.out.println("NO MATCH entre "
                            + personas[i].getNombre() + " y "
                            + personas[j].getNombre());
                }
            }
        }

        sc.close();
    }
}

class Persona {
    // Atributos
    private String nombre;
    private int edad;
    private String sexo;
    private String ubicacion;
    private String hobbie;
    private String ocupacion;

    // Constructor
    public Persona(String nombre, int edad, String sexo, String ubicacion, String hobbie, String ocupacion) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.ubicacion = ubicacion;
        this.hobbie = hobbie;
        this.ocupacion = ocupacion;
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    // Setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método MATCH
    public boolean esCompatible(Persona otra) {
        //¿Están en la misma ubicación?
        boolean mismaUbicacion = this.ubicacion.equalsIgnoreCase(otra.ubicacion);

        //¿Cumplen alguno de los 3 casos adicionales?
        boolean mismoHobbie = this.hobbie.equalsIgnoreCase(otra.hobbie);
        boolean mismaEdad = this.edad == otra.edad;
        boolean mismaOcupacion = this.ocupacion.equalsIgnoreCase(otra.ocupacion);

        // El resultado es: Misma ubicación Y (Hobbie O Edad O Ocupación)
        return mismaUbicacion && (mismoHobbie || mismaEdad || mismaOcupacion);
    }
    // toString
    @Override
    public String toString() {
        return "Nombre: " + nombre +
                ", Edad: " + edad +
                ", Sexo: " + sexo +
                ", Ubicación: " + ubicacion +
                ", Hobbie: " + hobbie +
                ", Ocupación: " + ocupacion;
    }
}