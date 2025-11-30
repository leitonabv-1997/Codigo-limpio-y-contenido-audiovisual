
package com.mycompany.poo;

public class Pelicula extends ContenidoAudiovisual {
    private String Estudio;
    private String Protagonista;
    private String Plataforma;
    private int Visualizaciones;
    private String ParteTemporada; 

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String Estudio, String Protagonista, String Plataforma, int Visualizaciones, String ParteTemporada) {
        super(titulo, duracionEnMinutos, genero);
        this.Plataforma = Plataforma;
        this.Visualizaciones = Visualizaciones;
        this.Estudio = Estudio;
        this.Protagonista = Protagonista;
        this.ParteTemporada = ParteTemporada;
    }
    
    public String getParteTemporada() {
        return ParteTemporada;
    }

    public void setParteTemporada(String ParteTemporada) {
        this.ParteTemporada = ParteTemporada;
    }
    
    public String getPlataforma() {
        return Plataforma;
    }

    public void setPlataforma(String Plataforma) {
        this.Plataforma = Plataforma;
    }
    
    public int getVisualizaciones() {
        return Visualizaciones;
    }

    public void setVisualizaciones(int Visualizaciones) {
        this.Visualizaciones = Visualizaciones;
    }
    
    public String getProtagonista() {
        return Protagonista;
    }

    public void setProtagonista(String Protagonista) {
        this.Protagonista = Protagonista;
    }
    
    public String getEstudio() {
        return Estudio;
    }

    public void setEstudio(String Estudio) {
        this.Estudio = Estudio;
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Parte de la Temporada: " + getParteTemporada());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio: " + getEstudio());
        System.out.println("Protagonista: " + getProtagonista());
        System.out.println("Plataforma: " + getPlataforma());
        System.out.println("Visualizaciones: " + getVisualizaciones());
        System.out.println();
    }
}