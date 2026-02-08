package excepciones;
public class ExcepcionPasswordNoTemporal extends RuntimeException {
    public ExcepcionPasswordNoTemporal(String mensaje) {
        super(mensaje);
    }
}
