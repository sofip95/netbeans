/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import util.IList;
import util.ListaEnlazada;

/**
 *
 * @author JUAN
 */
public class Locker {

    private int numeroLocker;
    private Persona persona;
    private String password;
    private IList<Elemento> elementos;

    public Locker() {
        elementos = new ListaEnlazada<>();
    }

    public int getNumeroLocker() {
        return numeroLocker;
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

    public boolean tienePersonaAsignada() {
        return persona != null;
    }

    public boolean verificarPassword(String password) {
        return this.password.equals(password);
    }

    public boolean validarLockerOcupado() {
        return !elementos.isEmpty();
    }

    public void guardarElemento(Elemento elemento) {
        elementos.add(elemento);
        return;
    }

    public void eliminarElemento(String nombre) throws RuntimeException {
        for (int i = 0; i < elementos.size(); i++) {
            if (elementos.get(i).getNombre().equals(nombre)) {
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

}
