package modelo;
public class Vehiculo {
    
    private String placa;
    private int cilindraje;
    private String color;

    public Vehiculo(String placa, int cilindraje, String color) {
        this.placa = placa;
        this.cilindraje = cilindraje;
        this.color = color;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    
}
