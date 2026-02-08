/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author briantafur
 */
public class Casilla implements Serializable {

    private ArrayList<Libro> libros;

    public Casilla() {
        libros = new ArrayList<>();
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }
    
    public boolean validarOcupada(){
        return !libros.isEmpty();
    }
    
    public Libro buscarLibro(String isbn) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)) {
                return libros.get(i);
            }
        }
        return null;
    }
    
    public void guardarLibro(Libro libro) throws RuntimeException {
        Libro aux = buscarLibro(libro.getIsbn());
        if (aux == null) {
            libros.add(libro);
            return;
        }
        throw new RuntimeException("ISBN en uso en esta casilla");
    }



    public void editarLibro(Libro libro) throws RuntimeException {
        Libro aux = buscarLibro(libro.getIsbn());
        if (aux != null) {
            aux.setNombre(libro.getNombre());
            return;
        }
        throw new RuntimeException("No se encuentra el libro que desea editar");
    }

    public void eliminarLibro(String isbn) throws RuntimeException {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)) {
                libros.remove(i);
                return;
            }
        }
        throw new RuntimeException("No se encuentra el libro que desea eliminar");
    }

}
