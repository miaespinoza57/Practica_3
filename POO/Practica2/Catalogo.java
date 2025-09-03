
/**
 * lista de objetos de la pelicula.
 * 
 * @author (your name) 
 * @version (1)
 */
import java.util.ArrayList;
public class Catalogo
{
    private ArrayList<Pelicula> peliculas;
    
    // Constructor que inicializa la lista de películas como una lista vacía
    public Catalogo() {
        this.peliculas = new ArrayList<>();
    }
    
    // Añade una película al catálogo
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
        
    }
    
    // Regresa una cadena con la información de todas las películas
    public String getPeliculas() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío";
        }
        
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < peliculas.size(); i++) {
            resultado.append("Película ").append(i + 1).append(":\n");
            resultado.append(peliculas.get(i).getInformacion());
            resultado.append("\n\n");
        }
        return resultado.toString();
    }
    
    // Busca una película por título y muestra su información
    public String buscarPeliculaPorTitulo(String titulo) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getTitulo().equalsIgnoreCase(titulo)) {
                return pelicula.getInformacion();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }
    
    // Regresa la representación del objeto en una cadena
    public String toString() {
        return "CatalogoPeliculas{" +
               "cantidadPeliculas=" + peliculas.size() +
               '}';
    }
    
    // Método adicional útil para obtener la lista completa (opcional)
    public ArrayList<Pelicula> getListaPeliculas() {
        return peliculas;
    }
}
