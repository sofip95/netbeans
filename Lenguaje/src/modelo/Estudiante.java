package modelo;

public class Estudiante {
    
    private int ide;
    private String nombre;
    private Curso curso;
    private double notaFinal;

    public Estudiante() {
        //No reciba nada y deja todo por defecto
    }

    public Estudiante(int ide, String nombre, Curso curso) {
        this.ide = ide;
        this.nombre = nombre;
        this.curso = curso;
        this.notaFinal= calcularNotaFinal();
    }
    
    public double getNotaFinal(){
      return notaFinal;  
    }
    
    public void setNotaFinal(double notaFinal){
        this.notaFinal=notaFinal;
    }
    
    public double calcularNotaFinal(){
        double nota = curso.calcularNota();
        return nota;
    }
    
}
