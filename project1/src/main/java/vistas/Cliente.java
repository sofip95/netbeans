/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import modelo.Usuario;

/**
 *
 * @author sofia
 */
public class Cliente extends Usuario{
    private int id_cliente;
    private String nombre;
    private int edad;
    private String telefono;
    private String correo;
    private String intereses;

    public Cliente(int id_cliente, String nombre, int edad, String telefono, String correo, String intereses, int id_usuario, String contrasenia) {
        super(id_usuario, contrasenia);
        this.id_cliente = id_cliente;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.correo = correo;
        this.intereses = intereses;
    }

    @Override
    public String getContrasenia() {
        return super.getContrasenia(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    public String getCorreo() {
        return correo;
    }

    public int getEdad() {
        return edad;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    @Override
    public int getId_usuario() {
        return super.getId_usuario(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    public String getIntereses() {
        return intereses;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setIntereses(String intereses) {
        this.intereses = intereses;
    }
    
    
    
}
