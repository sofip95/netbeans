/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package util;

/**
 *
 * @author JUAN
 */
public interface IList<T> {
    
    public int size();
    
    public void add(T participante);
    
    public T get(int index);
    
    public void remove(int index);
    
    public boolean isEmpty();
    
    public void clear();
    
    public void agregarPosicion(int index, T participante);
    
    
    
}
