/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author mendo
 */
public class Main {
    
    public static void main(String[] args) {
        
        Playlist p = new Playlist("Rock");
        
        // Agregamos canciones usando la sobrecarga (ejercicio 6)
        p.agregarCancion("Numb", "Linkin Park", 200);
        p.agregarCancion("Bohemian Rhapsody", "Queen", 355);
        p.agregarCancion("Enter Sandman", "Metallica", 330);
        p.agregarCancion("Lover Is a Day", "Cuco", 736);
        
        // Mostrar playlist (ejercicio 2)
        System.out.println("----------------------------------------");
        p.mostrarPlaylist();
        
        // Duración total (ejercicio 4)
        System.out.println("\nDuración total: " + p.duracionTotal() + " segundos");
        
        // Búsqueda (ejercicio 3)
        System.out.println("¿Existe 'Numb'? " + p.buscarCancion("Numb"));
        System.out.println("¿Existe 'Thriller'? " + p.buscarCancion("Thriller"));
        
        // Canción más larga (ejercicio 5)
        Cancion masLarga = p.cancionMasLarga();
        if (masLarga != null) {
            System.out.println("Canción más larga: " + masLarga);
        } else {
            System.out.println("No hay canciones en la playlist");
        }
        
        System.out.println("----------------------------------------");
    }
}