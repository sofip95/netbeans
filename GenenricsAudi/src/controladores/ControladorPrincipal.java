/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Auditorio;
import modelo.Persona;

/**
 *
 * @author sofia
 */
public class ControladorPrincipal {

    private Auditorio[][] auditorios;

    public ControladorPrincipal() {
        auditorios = new Auditorio[3][4];
        initAuditorios();
    }

    private void initAuditorios() {
        for (int i = 0; i < auditorios.length; i++) {
            for (int j = 0; j < auditorios[i].length; j++) {
                auditorios[i][j] = new Auditorio(this);
            }
        }
    }

    public Persona buscarEnAuditorios(int id) {
        for (int i = 0; i < auditorios.length; i++) {
            for (int j = 0; j < auditorios[i].length; j++) {
                Persona aux = auditorios[i][j].buscarPersona(id);
                    if (aux!=null){
                        return auditorios[i][j].buscarPersona(id);
                    }
                
            }
        }
        return null;
    }

    public Auditorio entregarAuditorio(int fila, int columna) {
        return auditorios[fila][columna];
    }

    public Auditorio[][] getAuditorios() {
        return auditorios;
    }

}
