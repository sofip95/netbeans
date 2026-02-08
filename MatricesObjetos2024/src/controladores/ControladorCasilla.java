/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import java.util.ArrayList;
import modelo.Casilla;
import modelo.Libro;

/**
 *
 * @author briantafur
 */
public class ControladorCasilla {
    
    private Casilla casilla;
    
    public ControladorCasilla(Casilla casilla) {
        this.casilla = casilla;
    }
    
    public ArrayList<Libro> getLibros() {
        return casilla.getLibros();
    }
    
    
    public void guardarLibro(Libro libro) throws RuntimeException {
        casilla.guardarLibro(libro);
    }
    
    public Libro buscarLibro(String isbn) {
        return casilla.buscarLibro(isbn);
    }
    
    public void editarLibro(Libro libro) throws RuntimeException {
        casilla.editarLibro(libro);
    }
    
    public void eliminarLibro(String isbn) throws RuntimeException {
        casilla.eliminarLibro(isbn);
    }
    
}
