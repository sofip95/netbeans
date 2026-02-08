package controladores;

import excepciones.ExceptionCodigoRepetido;
import excepciones.ExceptionNoEncontrado;
import excepciones.ExceptionPersonaNoEncontrada;
import excepciones.ExceptionUsuarioExistente;
import java.util.ArrayList;
import modelo.Estudiante;
import modelo.Persona;
import singleton.Singleton;

public class ControladorGestionEstudiante {

    private ArrayList<Persona> listaPersonas;

    public ControladorGestionEstudiante() {
        listaPersonas = Singleton.getInstancia().getPersonas();
    }

    public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public Persona buscarPersona(String nombreUsuario) {
        for (Persona persona : listaPersonas) {
            if (persona.getNombreUsuario().equals(nombreUsuario)) {
                return persona;
            }
        }
        return null;
    }

    public Estudiante buscarCodigo(String codigo) {
        for (Persona persona : listaPersonas) {
            if (persona instanceof Estudiante aux) {
                if (aux.getCodigo().equals(codigo)) {
                    return aux;
                }
            }
        }
        return null;
    }

    public void agregarEstudiante(Persona persona) throws ExceptionUsuarioExistente, ExceptionCodigoRepetido, ExceptionNoEncontrado {
        Persona aux = buscarPersona(persona.getNombreUsuario());
        if (aux == null) {
            if (persona instanceof Estudiante aux1) {
                Estudiante validar = buscarCodigo(aux1.getCodigo());
                if (validar == null) {
                    listaPersonas.add(persona);
                    singleton.Singleton.getInstancia().escribirPersonas();
                } else {
                    throw new ExceptionCodigoRepetido();
                }
            }
        } else {
            throw new ExceptionUsuarioExistente();
        }
    }

    public void editarEstudiante(Persona persona) throws ExceptionUsuarioExistente, ExceptionPersonaNoEncontrada, ExceptionCodigoRepetido {
        if (persona instanceof Estudiante) {
            Estudiante aux1 = (Estudiante) persona;
            Estudiante aux = (Estudiante) buscarPersona(persona.getNombreUsuario());
            Estudiante validar = buscarCodigo(aux1.getCodigo());
            if (aux != null) {
                if (validar == null) {
                    if (aux.getNombreUsuario().equals(aux1.getNombreUsuario())) {
                        aux.setNombre(aux1.getNombre());
                        aux.setCorreo(aux1.getCorreo());
                        aux.setFechaNacimiento(aux1.getFechaNacimiento());
                        aux.setPassword(aux1.getPassword());
                        aux.setTelefono(aux1.getTelefono());
                        aux.setNombreUsuario(aux1.getNombreUsuario());
                        aux.setCodigo(aux1.getCodigo());
                        aux.setSemestre(aux1.getSemestre());
                        singleton.Singleton.getInstancia().escribirPersonas();
                    } else {
                        throw new ExceptionUsuarioExistente();
                    }
                } else {
                    throw new ExceptionCodigoRepetido();
                }
            } else {
                throw new ExceptionPersonaNoEncontrada();
            }
        }
    }

    public void eliminarEstudiante(String nombreUsuario) throws ExceptionPersonaNoEncontrada {

        Persona aux = buscarPersona(nombreUsuario);

        if (aux != null && aux instanceof Estudiante) {
            for (int i = 0; i < listaPersonas.size(); i++) {
                Persona persona = listaPersonas.get(i);
                if (persona instanceof Estudiante && persona.getNombreUsuario().equals(aux.getNombreUsuario())) {
                    listaPersonas.remove(aux);
                    singleton.Singleton.getInstancia().escribirPersonas();
                }
            }
        } else {
            throw new ExceptionPersonaNoEncontrada();
        }
    }
}
