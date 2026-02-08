/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;


/**
 *
 * @author nataliasabogalrada
 */
public class ListaEnlazada<S> implements IList<S> {

    private Nodo<S> primero; //"puntero para saber donde esta"
    private int size;

    public ListaEnlazada() {
        this.primero = null;
        this.size = 0;
    }

    public int size() {
        return this.size;
    }

    //almacenar info:
    public void add(S elemento) {
        Nodo<S> nuevoNodo = new Nodo<S>(elemento);
        if (primero == null) {
            primero = nuevoNodo;
        } else {
            Nodo<S> actualAux = primero;
            while (actualAux.siguiente != null) {
                actualAux = actualAux.siguiente;
            }
            actualAux.siguiente = nuevoNodo;
        }
        size++;
    }

    //obtener el valor de un nodo:
    public S get(int index) {
        //aseguramos que no se intente acceder a un indice que no exista de la lista:
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (index == 0) {
            return primero.elemento;
            //nunca sacamos el nodo lo que sacamos es el dato
        } else {
            Nodo<S> aux = primero;
            int contador = 0;
            while (contador < index) {
                aux = aux.siguiente;
                contador++;
            }
            return aux.elemento;
        }
    }

    public void remove(int index) {

        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (index == 0) {
            primero = primero.siguiente;
        } else {
            Nodo<S> aux = primero;
            int contador = 0;
            while (contador < index - 1) {
                aux = aux.siguiente;
                contador++;
            }
            aux.siguiente = aux.siguiente.siguiente;
        }
        size--;
    }

    public boolean isEmpty() {
        return primero == null;
    }

    public void clear() {
        primero = null;
        size = 0;
    }

    public void agregarPosicion(int index, S elemento) {
        if (index < 0 || index > size) {  // Cambié >= por > para permitir agregar al final
            throw new ArrayIndexOutOfBoundsException();
        }
        Nodo<S> nodoNuevo = new Nodo<S>(elemento);

        if (index == 0) {
            nodoNuevo.siguiente = primero;
            primero = nodoNuevo;
        } else {
            Nodo<S> aux = primero;
            for (int i = 0; i < index - 1; i++) {
                aux = aux.siguiente;
            }
            nodoNuevo.siguiente = aux.siguiente;
            aux.siguiente = nodoNuevo;
        }
        size++;
    }

}
