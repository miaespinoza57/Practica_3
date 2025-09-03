
/**
 * dentro se encontraran los atributos que puede tener una pelicula.
 * 
 * @author (MIA MONTSERRAT ESPINOZA ROSALES) 
 * @version (1)
 */
public class Pelicula
{
    private String titulo;
    private String director;
    private int añoEstreno;
    private String genero;
    private int duracion;
    
    public Pelicula(String titulo, String director, int año, 
    String genero, int duracion){
        this.titulo=titulo;
        this.director=director;
        añoEstreno=año;
        this.genero=genero;
        this.duracion=duracion;
    }
    
    public  String getInformacion(){
        return "Título: " + titulo + "\n Director: " + director + "\n Año de estreno: " + añoEstreno + "\n Género: " + genero + "\n Duración: " + duracion + " minutos";
    }
    public boolean esClasica(){
        int añoActual = 2025;
        return (añoActual - añoEstreno) > 25;
    }
     public String toString() {
        return "Pelicula=" +"\ntitulo=" + titulo +"\n Director=" + director+ "\n Año Estreno=" + añoEstreno+ "\n Genero=" + genero+ "\n Duracion=" + duracion + "min.";
    }
    public String getTitulo(){
        return titulo;
    }
    }
