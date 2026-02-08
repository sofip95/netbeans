/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listasenlazadas;

import util.IList;
import util.Lista;
import util.Queue;

/**
 *
 * @author sofia
 */
public class ListasEnlazadas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      
        Queue list = new Queue();
        Queue cola1 = new Queue();
        
        list.enqueue(1);
        list.enqueue(2);
        list.enqueue(3);
        list.dequeue();
        list.dequeue();
        
        
        while(!list.isEmpty()){
            System.out.println(list.peek());
         cola1.enqueue(list.dequeue());
            
        }
         
         
    }
    
}
