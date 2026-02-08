package modelo;

import java.util.Map;

public class Nota {
    
    private String nombre;
    private double porcentaje;
    private Map<Estudiante, Double> calificaciones;

    public Nota(String nombre, double porcentaje, Map<Estudiante, Double> calificaciones) {
        this.nombre = nombre;
        this.porcentaje = porcentaje;
        this.calificaciones = calificaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Map<Estudiante, Double> getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(Map<Estudiante, Double> calificaciones) {
        this.calificaciones = calificaciones;
    }
    
}
