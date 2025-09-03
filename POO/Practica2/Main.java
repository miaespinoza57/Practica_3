
/**
 * Crear al menos 3 objetos Película y añadirlos a un objeto Catalogo

 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        Pelicula p1 = new Pelicula("Titanic", "James Cameron", 1997, "Drama/Romance", 195);
        Pelicula p2 = new Pelicula("El Padrino", "Francis Ford Coppola", 1972, "Crimen/Drama", 175);
        Pelicula p3 = new Pelicula("Matrix", "Lana y Lilly Wachowski", 1999, "Ciencia Ficción", 136);

        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);
        catalogo.agregarPelicula(p3);
        System.out.println("Catálogo de películas:");
            System.out.println(catalogo.getPeliculas());
            System.out.println();
            System.out.println("Por busqueda: ");
            catalogo.buscarPeliculaPorTitulo("Titanic");
    }
    
}
