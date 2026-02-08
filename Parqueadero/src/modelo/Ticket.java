package modelo;
public class Ticket {
    
    private int id;
    private int horaEntrada;
    private int minEntrada;
    private int valorHora;
    private Vehiculo vehiculo;

    public Ticket(int id, int horaEntrada, int minEntrada, int valorHora, Vehiculo vehiculo) {
        this.id = id;
        this.horaEntrada = horaEntrada;
        this.minEntrada = minEntrada;
        this.valorHora = valorHora;
        this.vehiculo = vehiculo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(int horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public int getMinEntrada() {
        return minEntrada;
    }

    public void setMinEntrada(int minEntrada) {
        this.minEntrada = minEntrada;
    }

    public int getValorHora() {
        return valorHora;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    
    
    
}
