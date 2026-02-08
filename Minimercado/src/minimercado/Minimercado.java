/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minimercado;

import minimercado.controladores.Controlador;
import modelo.Cliente;
import modelo.Empleado;
import modelo.Factura;
import modelo.Persona;
import modelo.Producto;
import modelo.Proveedor;

/**
 *
 * @author sofia
 */
public class Minimercado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
//        Persona cliente1 = new Cliente("1", "1", "Sofia", "222");
//        Persona empleado1 = new Empleado("1", "2", "Juan", "29");
//        Persona proveedor1 = new Proveedor("1", "3", "Jake", "30");
//        controlador.agregarPersona(proveedor1);
//        controlador.agregarPersona(cliente1);
//        controlador.agregarPersona(empleado1);
//        
//        Producto producto1 = new Producto("1", "Jabon", 2, (Proveedor) proveedor1);
//        controlador.agregarProducto(producto1);
//    
//        Factura factura1 = new Factura("1", (Empleado) empleado1, producto1, 2, (Cliente) cliente1, "s");
//        controlador.agregarFactura(factura1);
//        
        for (int i = 0; i <= controlador.getListaPersonas().size(); i++) {
            System.out.println(controlador.getListaPersonas().get(i));
        }
        for (int i = 0; i < controlador.getListaProductos().size(); i++) {
            System.out.println(controlador.getListaProductos().get(i));
        }
        for (int i = 0; i < controlador.getListaFacturas().size(); i++) {
            System.out.println(controlador.getListaFacturas().get(i));
        }
    
    }
    
}
