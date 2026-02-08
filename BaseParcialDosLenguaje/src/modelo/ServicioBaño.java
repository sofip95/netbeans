package modelo;
public class ServicioBaño {
  private String fecha;
    private String tipo;
    private Mascota mascota;
    private int valor;

    public ServicioBaño( String fecha, String tipo, Mascota mascota, int valor) {
        
        this.fecha = fecha;
        this.tipo = tipo;
        this.mascota = mascota;
        this.valor = valor;
    }
    public String getCodigoMascota(){
        return mascota.getCodigo();
    }

    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

   
    
}
