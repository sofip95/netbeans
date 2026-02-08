package excepciones;
public class ExcepcionContraseñaNoIngresada extends Exception {

    public ExcepcionContraseñaNoIngresada() {
        super("No se ingresó la nueva contraseña.");
    }

    public ExcepcionContraseñaNoIngresada(String message) {
        super(message);
    }
}

