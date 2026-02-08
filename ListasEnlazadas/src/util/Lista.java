/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

public class Lista<T> implements IList<T>{
    
    
    private Nodo<T> primero;
    private int size;

    public Lista() {
        this.primero = null;
        this.size = 0;
    }
    
    public void add(T dato){
        Nodo<T> nuevo = new Nodo<>(dato);
        if(primero == null){
            primero = nuevo;
        }else{
            Nodo<T> aux = primero;
            
            while(aux.siguiente!=null){
                aux = aux.siguiente;
            }
            
             aux.siguiente = nuevo;
        }
        size++;
    }
    
    // Método para agregar en una posición específica
    public void addEspecifico(int index, T dato){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException();
        }
        
        if(index == 0){
            Nodo<T> nuevo = new Nodo<>(dato);
            nuevo.siguiente = primero;
            primero = nuevo;
        }else{
            Nodo<T> aux = primero;
            int contador = 0;
            while(contador < index - 1){
                aux = aux.siguiente;
                contador++;
            }
            Nodo<T> nuevo = new Nodo<>(dato);
            nuevo.siguiente = aux.siguiente;
            aux.siguiente = nuevo;
        }
        size++;
    }
    
    public T get(int index){
        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException();
        }
        
        if(index == 0){
            return primero.dato;
        }else{
            Nodo<T> aux = primero;
            int contador = 0;
            while(contador < index){
                aux = aux.siguiente;
                contador++;
            }
            return aux.dato;
        }
    }
    
    
    
    // Método para remover un nodo en una posición específica
    public void remove(int index){
        if(index < 0 || index >= size){
            throw new ArrayIndexOutOfBoundsException();
        }
        
        if(index == 0){
           this.primero = null;
        this.size = 0;
        
           
        }else{
            Nodo<T> aux = primero;
            int contador = 0;
            while(contador < index - 1){
                aux = aux.siguiente;
                contador++;
            }
            aux.siguiente = aux.siguiente.siguiente;
            size--;
        }
        
    }
    // Método para validar si la lista está vacía
    public boolean isEmpty(){
        return this.size == 0 ;
    }
    
    public int getSize(){
        return this.size;
    }

    @Override
    public String toString() {
        return String.valueOf(size); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }


    

 
   
    
}
