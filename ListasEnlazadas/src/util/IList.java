/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package util;

/**
 *
 * @author sofia
 */
public interface IList<T> {
    
    public T get(int index);
    
    public void add(T dato);
    
    public void addEspecifico(int index, T dato);
    
    public void remove(int index);
    
    public boolean isEmpty();
    
    public int getSize();
    
    
}
