/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minimercado.controladores;

import java.util.ArrayList;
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
public class Controlador {
    private ArrayList<Persona> listaPersonas;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Factura> listaFacturas;

    public Controlador() {
        this.listaPersonas = new ArrayList<>();
        this.listaProductos = new ArrayList<>();
        this.listaFacturas = new ArrayList<>();
    }
    
    public Persona buscarPersona(String id){
        for(Persona persona : listaPersonas){
            if(persona.getId().equals(id)){
                return persona;
            }
        }return null;
    }
    public boolean agregarPersona(Persona persona){
        Persona aux = buscarPersona(persona.getId());
        if(aux==null){
            listaPersonas.add(persona);
            return true;
        }
        return false;
    }
    public Producto buscarProducto ( String idProducto){
        for(Producto producto : listaProductos){
            if(producto.getIdProducto().equals(idProducto)){
                return producto;
            }
        }
        return null;
    }
    public boolean agregarProducto(Producto producto){
        Producto aux = buscarProducto(producto.getIdProducto());
        Proveedor proveedor = buscarProveedor(producto.getProveedor().getIdP());
        if(aux==null&&proveedor!=null){
            listaProductos.add(producto);
            return true;
        }
        return false;
    }
    public Factura buscarFactura(String idVenta){
        for(Factura factura : listaFacturas){
            if(factura.getIdVenta().equals(idVenta)){
                return factura;
            }
        }
        return null;
    }
    public boolean agregarFactura(Factura factura){
        Factura aux = buscarFactura(factura.getIdVenta());
        Cliente cliente = buscarCliente(factura.getCliente().getId());
        Empleado empleado = buscarEmpleado(factura.getEmpleado().getId());
        Producto producto= buscarProducto(factura.getProducto().getIdProducto());
        if(factura==null){
            if(cliente!=null&&empleado!=null&&producto!=null){
            listaFacturas.add(factura);
            return true;
        }}
        return false;
    }
    
    public Cliente buscarCliente(String idC){
        for(Persona persona : listaPersonas){
            if(persona instanceof Cliente){
               Cliente cliente = (Cliente)persona;
               if(cliente.getIdC().equals(idC)){
                   return cliente;
               }
            }
        }return null;
    }
    public Empleado buscarEmpleado(String idE){
        for(Persona persona : listaPersonas){
            if(persona instanceof Empleado){
               Empleado empleado = (Empleado)persona;
               if(empleado.getIdE().equals(idE)){
                   return empleado;
               }
            }
        }return null;
    }
    public Proveedor buscarProveedor(String idP){
        for(Persona persona : listaPersonas){
            if(persona instanceof Proveedor){
              Proveedor proveedor = (Proveedor)persona;
               if(proveedor.getIdP().equals(idP)){
                   return proveedor;
               }
            }
        }return null;
    }

    public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }
    
    
}
