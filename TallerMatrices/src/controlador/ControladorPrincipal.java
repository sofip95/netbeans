/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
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

    public Persona buscarEnAuditorios(Persona persona) {
        for (int i = 0; i < auditorios.length; i++) {
            for (int j = 0; j < auditorios[i].length; j++) {
                for (int k = 0; k < auditorios[i][j].getParticipantes().size(); k++){
                    if (auditorios[i][j].getParticipantes().get(i).getId() == persona.getId()) {
                        return persona;
                    }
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
