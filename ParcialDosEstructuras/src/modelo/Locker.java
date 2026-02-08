/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import util.IList;
import util.ListaEnlazada;

/**
 *
 * @author sofia
 */
public class Locker<T> implements Serializable {
    
    private Persona persona;
    private String password;
    private IList<T> elementos;

    public Locker() {
        this.password = null;
        this.persona = null;
        this.elementos = new ListaEnlazada<>();
    }
    public Persona getPersona() {
        return persona;
    }

    public String getPassword() {
        return password;
    }

    public IList getElementos() {
        return elementos;
    }




    public void guardarElemento(T elemento) throws RuntimeException{
        elementos.add(elemento);
        return;
    }

    public void eliminarElemento(T elemento) throws RuntimeException {
        for (int i = 0; i < elementos.size(); i++) {
            if (elementos.get(i).equals(elemento)) {
                elementos.remove(i);
                return;
            }
        }
        throw new RuntimeException("No se encuentra el elemento que desea eliminar");
    }

    public void asignar(Persona persona, String password) {
        this.persona = persona;
        this.password = password;
    }

     public String validarEstado() {
        if (this.persona== null && this.elementos.isEmpty()) {
            return "blanco"; // Disponible
        } else if (this.persona != null && this.elementos.isEmpty()) {
            return "azul";// Con persona
        } else {
            return "verde";// Con todo
        }
    }
     
    public void desocupar(){
        this.elementos.clear();
        this.persona = null;
        this.password = null;
    }
    
}
