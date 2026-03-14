/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author mendo
 */
public class Playlist {
    
    private String nombre;
    private Cancion[] canciones;
    private int totalCanciones;
    
    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new Cancion[20];
        this.totalCanciones = 0;
    }
    
    // Ejercicio 1: agregar canción (versión con objeto Cancion)
    public void agregarCancion(Cancion c) {
        if (totalCanciones >= 20) {
            System.out.println("Playlist llena");
            return;
        }
        canciones[totalCanciones] = c;
        totalCanciones++;
    }
    
    // Ejercicio 6: sobrecarga para agregar directamente con parámetros
    public void agregarCancion(String titulo, String artista, int duracion) {
        Cancion nueva = new Cancion(titulo, artista, duracion);
        agregarCancion(nueva);  // reutilizamos el método anterior
    }
    
    // Ejercicio 2: mostrar playlist
    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (int i = 0; i < totalCanciones; i++) {
            System.out.println((i + 1) + " - " + canciones[i]);
        }
        if (totalCanciones == 0) {
            System.out.println("  (vacía)");
        }
    }
    
    // Ejercicio 3: buscar canción por título
    public boolean buscarCancion(String titulo) {
        for (int i = 0; i < totalCanciones; i++) {
            if (canciones[i].getTitulo().equals(titulo)) {
                return true;
            }
        }
        return false;
    }
    
    // Ejercicio 4: duración total
    public int duracionTotal() {
        int total = 0;
        for (int i = 0; i < totalCanciones; i++) {
            total += canciones[i].getDuracion();
        }
        return total;
    }
    
    // Ejercicio 5: canción más larga
    public Cancion cancionMasLarga() {
        if (totalCanciones == 0) {
            return null;
        }
        
        Cancion masLarga = canciones[0];
        for (int i = 1; i < totalCanciones; i++) {
            if (canciones[i].getDuracion() > masLarga.getDuracion()) {
                masLarga = canciones[i];
            }
        }
        return masLarga;
    }
}