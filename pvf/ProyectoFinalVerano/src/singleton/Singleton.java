/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import modelado.Categoria;
import modelado.DetalleCompra;
import modelado.Factura;
import modelado.Inventario;
import modelado.Persona;
import modelado.Producto;

/**
 *
 * @author Victus
 */
public class Singleton {
    
    private static final Singleton INSTANCIA = new Singleton();
    private ArrayList<Persona> personas;
    private ArrayList<Factura> facturas;
    private ArrayList<Producto> productos;
    private ArrayList<Categoria> categorias;
    private ArrayList<Inventario> inventarios;
    
    
    private Singleton(){
        personas = leerPersonas();
        facturas = leerFacturas();
        productos = leerProductos();
        categorias = leerCategorias();
        inventarios = leerInventarios();
    }
    
    public static Singleton getINSTANCIA(){
        return INSTANCIA;
    }

     public void escribirPersona(){
        try{
            FileOutputStream archivo
                    = new FileOutputStream("personas.dat");
            ObjectOutputStream escritor 
                    = new ObjectOutputStream(archivo);
            escritor.writeObject(personas);
        } catch (IOException ex){       
        }
    }
    
    public ArrayList<Persona> leerPersonas() {
        try{
            FileInputStream archivo
                    = new FileInputStream("personas.dat");
            ObjectInputStream lector
                    = new ObjectInputStream(archivo);
            return (ArrayList<Persona>) lector.readObject();
        } catch (IOException | ClassNotFoundException ex){
            return new ArrayList<>();                 
        }
    }
    
    public void escribirFactura(){
        try{
            FileOutputStream archivo
                    = new FileOutputStream("facturas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            escritor.writeObject(facturas);
        } catch (IOException ex){
        }
    }

    public ArrayList<Factura> leerFacturas(){
        try{
            FileInputStream archivo
                    = new FileInputStream("facturas.dat");
            ObjectInputStream lector 
                    = new ObjectInputStream(archivo);
            return (ArrayList<Factura>) lector.readObject();      
        } catch (IOException | ClassNotFoundException ex){
            return new ArrayList<>();
        }
    }
    
    public void escribirProductos(){
        try{
            FileOutputStream archivo
                    = new FileOutputStream("productos.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            escritor.writeObject(productos);
        } catch (IOException ex){
        }
    }

    public ArrayList<Producto> leerProductos(){
        try{
            FileInputStream archivo
                    = new FileInputStream("productos.dat");
            ObjectInputStream lector 
                    = new ObjectInputStream(archivo);
            return (ArrayList<Producto>) lector.readObject();      
        } catch (IOException | ClassNotFoundException ex){
            return new ArrayList<>();
        }
    }
        public void escribirCategorias(){
        try{
            FileOutputStream archivo
                    = new FileOutputStream("categorias.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            escritor.writeObject(categorias);
        } catch (IOException ex){
        }
    }

    public ArrayList<Categoria> leerCategorias(){
        try{
            FileInputStream archivo
                    = new FileInputStream("categorias.dat");
            ObjectInputStream lector 
                    = new ObjectInputStream(archivo);
            return (ArrayList<Categoria>) lector.readObject();      
        } catch (IOException | ClassNotFoundException ex){
            return new ArrayList<>();
        }
    }
        
         public void escribirInventarios(){
        try{
            FileOutputStream archivo
                    = new FileOutputStream("inventarios.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            escritor.writeObject(inventarios);
        } catch (IOException ex){
        }
    }

    public ArrayList<Inventario> leerInventarios(){
        try{
            FileInputStream archivo
                    = new FileInputStream("inventarios.dat");
            ObjectInputStream lector 
                    = new ObjectInputStream(archivo);
            return (ArrayList<Inventario>) lector.readObject();      
        } catch (IOException | ClassNotFoundException ex){
            return new ArrayList<>();
        }
    }
    
     public ArrayList<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(ArrayList<Persona> personas) {
        this.personas = personas;
    }

    public ArrayList<Factura> getFacturas() {
        return facturas;
    }

    public void setFacturas(ArrayList<Factura> facturas) {
        this.facturas = facturas;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }

    public ArrayList<Inventario> getInventarios() {
        return inventarios;
    }

    public void setInventarios(ArrayList<Inventario> inventarios) {
        this.inventarios = inventarios;
    }
    
    
}
