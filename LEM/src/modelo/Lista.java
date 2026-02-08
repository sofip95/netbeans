/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sofia
 */
public class Lista {

    private Nodo primero;
    private int size;

    public Lista() {
        primero = null;
        size = 0;
    }

    public void add(Persona participante) {
        Nodo nuevo = new Nodo(participante);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo aux = primero;

            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }

            aux.siguiente = nuevo;
        }
        size++;
    }

    // Método para agregar en una posición específica
    public void addEspecifico(int index, Persona participante) {
        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException();
        }

        if (index == 0) {
            Nodo nuevo = new Nodo(participante);
            nuevo.siguiente = primero;
            primero = nuevo;
        } else {
            Nodo aux = primero;
            int contador = 0;
            while (contador < index - 1) {
                aux = aux.siguiente;
                contador++;
            }
            Nodo nuevo = new Nodo(participante);
            nuevo.siguiente = aux.siguiente;
            aux.siguiente = nuevo;
        }
        size++;
    }

    public Persona obtener(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException();
        }

        if (index == 0) {
            return primero.participante;
        } else {
            Nodo aux = primero;
            int contador = 0;
            while (contador < index) {
                aux = aux.siguiente;
                contador++;
            }
            return aux.participante;
        }
    }

    // Método para remover un nodo en una posición específica
    public void remove(int index, int id) {
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException();
        }

        if (index == 0) {
            this.primero = null;
        } else {
            Nodo aux = primero;
            int contador = 0;
            while (contador < index - 1 && aux.participante.getId() == id) {
                aux = aux.siguiente;
                contador++;
            }
            aux.siguiente = aux.siguiente.siguiente;

        }
        size--;
    }

    // Método para validar si la lista está vacía
    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public void clear() {
        primero = null;
        size = 0;
    }

}
