package singleton;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import modelo.Caseta;
import modelo.Empresa;
import modelo.Usuario;
import modelo.Viaje;
import util.ListaEnlazada;
import util.Queue;

public class Singleton {
    
    private static final Singleton INSTANCIA = new Singleton();

    private ListaEnlazada<Usuario> usuarios;
    private ListaEnlazada<Empresa> empresas;
    private Caseta[][] casetas;
    private ListaEnlazada<Viaje> viajes;
    
    
    private Singleton() {

        usuarios = leerUsuarios();
        empresas = leerEmpresas();
        casetas = leerCasetas();
        viajes = leerViajes();
    }
    
    public static Singleton getInstancia(){
        return INSTANCIA;
    }

    public ListaEnlazada<Viaje> getViajes() {
        return viajes;
    }

    public void setViajes(ListaEnlazada<Viaje> viajes) {
        this.viajes = viajes;
    }
    
    
    
 public void escribirUsuarios(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("usuarios.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(usuarios);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
 
    public void escribirEmpresas(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("empresas.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(empresas);
        
        }catch(IOException ex){
        
            //ex.printStackTrace();
       
        }
    }
    
public void escribirCasetas(){
    try{
        
        FileOutputStream archivo 
                = new FileOutputStream("casetas.dat");
        ObjectOutputStream escritor 
                = new ObjectOutputStream(archivo);
           escritor.writeObject(casetas); 
           
    }catch(IOException ex){
            //ex.printStackTrace();
    }
}
public void escribirViajes(){
    try{
        
        FileOutputStream archivo 
                = new FileOutputStream("viajes.dat");
        ObjectOutputStream escritor 
                = new ObjectOutputStream(archivo);
           escritor.writeObject(viajes); 
           
    }catch(IOException ex){
            //ex.printStackTrace();
    }
} 


public ListaEnlazada<Usuario> leerUsuarios(){
    try{
        
        FileInputStream archivo 
                = new FileInputStream("usuarios.dat");
        ObjectInputStream lector 
                = new ObjectInputStream(archivo);
        
            return (ListaEnlazada<Usuario>) lector.readObject();
        
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
            return new ListaEnlazada<>();
    }
}



public ListaEnlazada<Empresa> leerEmpresas(){
    try{
        FileInputStream archivo = new FileInputStream("empresas.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ListaEnlazada<Empresa>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ListaEnlazada<>();
    }
}




public ListaEnlazada<Viaje> leerViajes(){
    try{
        FileInputStream archivo = new FileInputStream("viajes.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ListaEnlazada<Viaje>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ListaEnlazada<>();
    }
}



public Queue<Usuario> leerEspera(){
    try{
        FileInputStream archivo = new FileInputStream("espera.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (Queue<Usuario>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new Queue<>();
    }
}



public Caseta[][] leerCasetas(){
    try{
        FileInputStream archivo = new FileInputStream("casetas.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (Caseta[][]) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        
        return initCasetas();
    }
}

    
    public void setCasetas(Caseta[][] casetas) {
        this.casetas = casetas;
    }


    public ListaEnlazada<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ListaEnlazada<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

  


    public ListaEnlazada<Empresa> getEmpresas() {
        return empresas;
    }

    public void setEmpresas(ListaEnlazada<Empresa> empresas) {
        this.empresas = empresas;
    }




  


public Caseta[][] initCasetas() {
    Caseta[][] aux = new Caseta[4][]; 

    aux[0] = new Caseta[5]; 
    aux[1] = new Caseta[2]; 
    aux[2] = new Caseta[2]; 
    aux[3] = new Caseta[2]; 

    // Inicializa cada caseta
    for (int i = 0; i < aux.length; i++) {
        for (int j = 0; j < aux[i].length; j++) {
            aux[i][j] = new Caseta(); // Inicializa cada objeto Caseta
        }
    }
    
    return aux;
}
 public Caseta entregarCaseta(int fila, int columna) {
             return casetas[fila][columna];
    }

    public Caseta[][] getCasetas() {
        return casetas;
    }
}
