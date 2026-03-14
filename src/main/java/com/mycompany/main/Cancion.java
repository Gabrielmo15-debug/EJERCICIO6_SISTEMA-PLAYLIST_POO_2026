/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author mendo
 */
public class Cancion {
    
    private String titulo;
    private String artista;
    private int duracion;  // en segundos
    
    public Cancion(String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }
    
    // Getters necesarios
    public String getTitulo() {
        return titulo;
    }
    
    public String getArtista() {
        return artista;
    }
    
    public int getDuracion() {
        return duracion;
    }
    
    // Para que se vea bien al imprimir
    @Override
    public String toString() {
        return artista + " - " + titulo + " (" + duracion + "s)";
    }
}