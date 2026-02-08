package singleton;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import modelo.Curso;
import modelo.Horario;
import modelo.Materia;
import modelo.Nota;
import modelo.Notificacion;
import modelo.Persona;

public class Singleton {
    
    private static final Singleton INSTANCIA = new Singleton();

    private ArrayList<Curso> cursos;
    private ArrayList<Persona> personas;
    private ArrayList<Horario> horarios;
    private ArrayList<Materia> materias;
    private ArrayList<Nota> notas;
    private ArrayList<Notificacion> notificaciones;
    
    private Singleton() {

        personas = leerPersonas();
        cursos = leerCursos();
        horarios = leerHorarios();
        materias = leerMaterias();
        notas = leerNotas();
        notificaciones = leerNotificaciones();
    }
    
    public static Singleton getInstancia(){
        return INSTANCIA;
    }
    
 public void escribirPersonas(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("personas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(personas);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
  public void escribirCursos(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("cursos.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(cursos);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
    public void escribirHorarios(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("horarios.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(horarios);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
      public void escribirMaterias(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("materias.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(materias);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
        public void escribirNotas(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("notas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(notas);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
          public void escribirNotificaciones(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("notificaciones.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(notificaciones);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
    


public ArrayList<Curso> leerCursos(){
    try{
        FileInputStream archivo = new FileInputStream("cursos.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Curso>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}


public ArrayList<Persona> leerPersonas(){
    try{
        FileInputStream archivo = new FileInputStream("personas.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Persona>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}

public ArrayList<Horario> leerHorarios(){
    try{
        FileInputStream archivo = new FileInputStream("horarios.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Horario>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}




public ArrayList<Materia> leerMaterias(){
    try{
        FileInputStream archivo = new FileInputStream("materias.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Materia>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}

public ArrayList<Nota> leerNotas(){
    try{
        FileInputStream archivo = new FileInputStream("notas.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Nota>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}

public ArrayList<Notificacion> leerNotificaciones(){
    try{
        FileInputStream archivo = new FileInputStream("notificaciones.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ArrayList<Notificacion>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ArrayList<>();
    }
}



    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(ArrayList<Curso> cursos) {
        this.cursos = cursos;
    }

    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(ArrayList<Persona> personas) {
        this.personas = personas;
    }

    public ArrayList<Horario> getHorarios() {
        return horarios;
    }

    public void setHorarios(ArrayList<Horario> horarios) {
        this.horarios = horarios;
    }

    public ArrayList<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materia> materias) {
        this.materias = materias;
    }

    public ArrayList<Nota> getNotas() {
        return notas;
    }

    public void setNotas(ArrayList<Nota> notas) {
        this.notas = notas;
    }

    public ArrayList<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(ArrayList<Notificacion> notificaciones) {
        this.notificaciones = notificaciones;
    }

}
