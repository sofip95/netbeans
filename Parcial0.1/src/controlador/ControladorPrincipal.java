/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Locker;

/**
 *
 * @author JUAN
 */
public class ControladorPrincipal {

    private Locker[][] lockers;

    public ControladorPrincipal() {
        initLockers();
    }

    private void initLockers() {
        lockers[0] = new Locker[5];
        lockers[1] = new Locker[4];
        lockers[2] = new Locker[5];
        for (int i = 0; i < lockers.length; i++) {
            for (int j = 0; j < lockers[i].length; j++) {
                lockers[i][j] = new Locker();
            }
        }

    }

    public Locker entregarLocker(int id) {
        for (int i = 0; i < lockers.length; i++) {
            for (int j = 0; j < lockers[i].length; j++) {
                if (lockers[i][j].getNumeroLocker() == id) {
                    return lockers[i][j];
                }
            }
        }
        return null;
    }

    public boolean personaRegistradaEnOtroCasillero(int id) {
        for (int i = 0; i < lockers.length; i++) {
            for (int j = 0; j < lockers[i].length; j++) {
                if (lockers[i][j].getPersona().getId() == id) {
                    return true;
                }
            }
        }
        return false;
    }

}
