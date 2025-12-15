import java.util.HashSet;
import java.util.Scanner;
public class Projecto {
    public static void main(String [] args) {

        //buscar_pelicula_por_el_titulo, Añardirlas

        HashSet<String> Movies = new HashSet<>();

        Movies.add("Inception");
        Movies.add("The Matrix");
        Movies.add("Interstellar");


        Scanner sc = new Scanner(System.in);

        int opcion = -1;
        if (opcion == 1) {
            // Buscar película
            System.out.print("Enter the name of the movie to search: ");
            String Movie = sc.nextLine().trim();
            if (Movies.contains(Movie)) {
                System.out.println("The movie '" + Movie + "' is in the collection.");
            } else {
                System.out.println("The movie '" + Movie + "' is not in the collection.");
            }
        } else if (opcion == 2) {
            // Agregar película
            System.out.print("Enter the name of the movie to add: ");
            String Movie = sc.nextLine().trim();
            if (Movies.add(Movie)) {
                System.out.println("The movie  '" + Movie + "' has been added to the menu.");
            } else {
                System.out.println("The movie  '" + Movie + "' already exists in the menu.");
            }
        }
    }
}