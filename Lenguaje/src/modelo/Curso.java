package modelo;
public class Curso {
    
    private int id;
    private String nombre;
    private double notaUno;
    private double notaDos;
    private double notaTres;
    
    public Curso(){
     //No recibe nada y deja todo por defecto   
    }
    public Curso(int id,String nombre, double notaUno,double notaDos,double notaTres){
        this.id=id;
        this.nombre=nombre;
        this.notaUno=notaUno;
        this.notaDos=notaDos;
        this.notaTres=notaTres;
    }
    
    public double calcularNota(){
        return ((notaUno+notaDos+notaTres)/3);
    }
}
