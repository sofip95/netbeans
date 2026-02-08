/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Auditorio;

/**
 *
 * @author JUAN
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
                auditorios[i][j] = new Auditorio();
            }
        }
    }

    public Auditorio entregarAuditorio(int fila, int columna) {
        return auditorios[fila][columna];
    }

    public boolean participanteRegistradoEnOtroAuditorio(int cedula) {
        for (int i = 0; i < auditorios.length; i++) {
            for (int j = 0; j < auditorios[i].length; j++) {
                if (auditorios[i][j].buscarParticipante(cedula) != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
