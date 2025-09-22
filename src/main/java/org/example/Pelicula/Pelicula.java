package org.example.Pelicula;

public class Pelicula {

    private String titulo;
    private String genero;
    private int duracion; // en minutos
    private String clasificacion; // Ej: "PG-13", "R", "G"
    private String director;
    private String sinopsis;


    public Pelicula() {
    }


    public Pelicula(String titulo, String genero, int duracion, String clasificacion, String director, String sinopsis) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
        this.director = director;
        this.sinopsis = sinopsis;
    }


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    // Método toString
    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion + " min" +
                ", clasificacion='" + clasificacion + '\'' +
                ", director='" + director + '\'' +
                '}';
    }
}