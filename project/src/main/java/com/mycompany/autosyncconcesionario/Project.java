/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.autosyncconcesionario;

import DTO.PruebaManejo;
import exceptions.InvalidPruebaDataException;
import exceptions.InvalidUsuarioDataException;
import exceptions.InvalidVehiculoDataException;
import exceptions.InvalidVentaDataException;
import java.sql.SQLException;
import java.util.ArrayList;
import DTO.Usuario;
import DTO.Vehiculo;
import DTO.Venta;
import java.util.Scanner;
import javax.tools.StandardLocation;
import main.java.com.miempresa.miapp.vistas.VistaAdminGeneral;
import main.java.com.miempresa.miapp.vistas.VistaCliente;
import main.java.com.miempresa.miapp.vistas.VistaEmpleado;
import main.java.com.miempresa.miapp.vistas.VistaLogin;
import services.PruebaManejoService;
import services.UsuarioService;
import services.VehiculoService;
import services.VentaService;

/**
 *
 * @author sofia
 */
public class Project {

    public static void main(String[] args) throws InvalidVehiculoDataException, InvalidPruebaDataException, InvalidVentaDataException {

        VehiculoService vehiculoService = new VehiculoService();
        PruebaManejoService pruebaService = new PruebaManejoService();
        VentaService ventaService = new VentaService();
        UsuarioService userService = new UsuarioService();
        try {
            // Crear un nuevo usuario
//            
//            vehiculoService.createVehiculo("111", "toyota", "prado", "2009", "blanco", 23);
//            
//            pruebaService.createPrueba("2025-07-10", "asd", 1,4 );
//            
//            vehiculoService.updateVehiculo("222abc", "q", "q", "2020", "a", 15);

//            userService.createUser("11", "juano", 19, "!", "@", "q", "Empleado");
//            Usuario user = userService.getUsuarioById(1);
//            System.out.println(user.getNombre());
//            userService.deleteUser(user.getId_usuario());
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingrese su id");
            int id = scanner.nextInt();
            System.out.println("Ingrese su contraseña");
            String contrasenia = scanner.nextLine();
            boolean success = userService.login(id, contrasenia);
            if(success){
            Usuario usuario = userService.getUsuarioById(id);
                if(usuario.getRol().equals("Admin")){
                VistaAdminGeneral vc = new VistaAdminGeneral();
                vc.setVisible(true);
                scanner.close();
                }else if(usuario.getRol().equals("Cliente")){
                VistaCliente vc = new VistaCliente();
                vc.setVisible(true);
                scanner.close();
                }
                else {
                VistaEmpleado vc = new VistaEmpleado();
                vc.setVisible(true);
                scanner.close();
                }
            }

//            ventaService.createVenta(1, "asd", "2024-10-02", 14);

//            Scanner scanner = new Scanner(System.in);
//            System.out.println("Ingrese su id para ver sus pruebas agendadas");
//            int id = scanner.nextInt();
//            for (int i = 0; i < pruebaService.listarPruebasEmpleado(id).size(); i++) {
//                PruebaManejo aux = pruebaService.listarPruebasEmpleado(id).get(i);
//                System.out.println(aux.getId_prueba());
//                System.out.println(aux.getFecha_prueba());
//                System.out.println(aux.getId_cliente());
//                System.out.println(aux.getId_empleado());
//                System.out.println(aux.getId_vehiculo());
//            }
//    pruebaService.deletePrueba(1);
//            for (int i = 0; i < ventaService.listarVentas(1).size(); i++) {
//                Venta aux = ventaService.listarVentas(1).get(i);
//                System.out.println(aux.getId_venta());
//                System.out.println(aux.getCliente());
//                System.out.println(aux.getVehiculo());
//                System.out.println(aux.getFecha_venta());
//                System.out.println(aux.getPrecio_venta());
//            }
            
            
//            
//            for (int i = 0; i < userService.listarClientes().size(); i++) {
//                Usuario aux = (userService.listarClientes().get(i));
//                    System.out.println(aux.getId_usuario());
//                    System.out.println(aux.getNombre());
//                    System.out.println(aux.getEdad());
//                    System.out.println(aux.getRol());
//            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
