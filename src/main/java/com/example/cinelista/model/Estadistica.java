package com.example.cinelista.model;

public class Estadistica {

    private Long id;
    private String titulo;
    private String genero;
    private Long taquilla;
    private int nota;

    public Estadistica() {
    }

    public Estadistica(Long id, String titulo, String genero, Long taquilla, int nota) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.taquilla = taquilla;
        this.nota = nota;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() { return genero; }

    public void setGenero(String genero) { this.genero = genero; }

    public Long getTaquilla() { return taquilla; }

    public void setTaquilla(Long taquilla) { this.taquilla = taquilla; }

    public int getNota() { return nota; }

    public void setNota(int nota) { this.nota = nota; }
}
