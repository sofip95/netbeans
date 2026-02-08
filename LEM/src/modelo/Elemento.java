/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author JUAN
 */
public class Elemento<T> {

    private T nombre;

    public Elemento(T nombre) {
        this.nombre = nombre;
    }

    public T getNombre() {
        return nombre;
    }

    public void setNombre(T nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return  nombre.toString();
    }

}
