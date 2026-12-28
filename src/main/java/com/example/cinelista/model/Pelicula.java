package com.example.cinelista.model;

import com.example.cinelista.exceptions.estadoException;
import com.example.cinelista.exceptions.valoracionException;

public class Pelicula {

    private Long id;
    private String titulo;
    private String genero;
    private String plataforma;
    private String estado;
    private Integer valoracion;

    public Pelicula() {
    }

    public Pelicula(
            Long id,
            String titulo,
            String genero,
            String plataforma,
            String estado,
            Integer valoracion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        setEstado(estado);
        setValoracion(valoracion);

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

    public String getPlataforma() { return plataforma; }

    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) throws estadoException {
        if ("visto".equals(estado) || "pendiente".equals(estado)){
            this.estado = estado;
        } else {
            throw new estadoException("El estado tiene que ser igual a 'visto' o 'pendiente'");
        }
    }

    public Integer getValoracion() { return valoracion; }

    public void setValoracion(Integer valoracion) throws valoracionException {
        if (valoracion != null && valoracion >= 1 && valoracion <= 10){
            this.valoracion = valoracion;
        } else {
            throw new valoracionException("Valoracion tiene que estar entre 1 y 10");
        }

    }
}
