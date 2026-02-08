package modelo;
public class Moto extends Vehiculo{
    private int tiempos;

    public Moto(int tiempos, String placa, int cilindraje, String color) {
        super(placa, cilindraje, color);
        this.tiempos = tiempos;
    }

    public int getTiempos() {
        return tiempos;
    }

    public void setTiempos(int tiempos) {
        this.tiempos = tiempos;
    }
    
}
