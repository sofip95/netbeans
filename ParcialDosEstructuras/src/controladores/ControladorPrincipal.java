/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import modelo.Locker;
import modelo.Persona;

/**
 *
 * @author sofia
 */
public class ControladorPrincipal {
    private Locker[][] lockers;

    public ControladorPrincipal() {
        this.lockers = new Locker[3][];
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


    public Persona personaRegistradaEnOtroCasillero(int id) {
        for (int i = 0; i < lockers.length; i++) {
            for (int j = 0; j < lockers[i].length; j++) {
                if (lockers[i][j].getPersona()!=null&& lockers[i][j].getPersona().getId() == id) {
                    return lockers[i][j].getPersona();
                }
            }
        }
        return null;
    }

    public Locker entregarLocker(int fila, int columna) {
        return lockers[fila][columna];
    }

    public Locker[][] getLocker() {
        return lockers;
    }
}
