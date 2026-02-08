package singleton;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import modelo.Bus;
import modelo.Caseta;
import modelo.Devolucion;
import modelo.Empresa;
import modelo.Notificacion;
import modelo.Reserva;
import modelo.Tiquete;
import modelo.Usuario;
import modelo.Viaje;
import util.ListaEnlazada;
import util.Queue;

public class Singleton {
    
    private static final Singleton INSTANCIA = new Singleton();

    private ListaEnlazada<Usuario> usuarios;
    private ListaEnlazada<Bus> buses;
    private ListaEnlazada<Tiquete> tiquetes;
    private ListaEnlazada<Empresa> empresas;
    private ListaEnlazada<Devolucion> devoluciones;
    private ListaEnlazada<Notificacion> notificaciones;
    private Queue<Reserva> reservas;
    private Caseta[][] casetas;
    private ListaEnlazada<Viaje> viajes;
    
    
    private Singleton() {

        usuarios = leerUsuarios();
        tiquetes = leerTiquetes();
        empresas = leerEmpresas();
        notificaciones = leerNotificaciones();
        devoluciones = leerDevoluciones();
        reservas = leerReservas();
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
 
  public void escribirTiquetes(){
         try{
            
            FileOutputStream archivo
                    = new FileOutputStream("tiquetes.dat");
            ObjectOutputStream escritor
                    = new ObjectOutputStream(archivo);
            
            escritor.writeObject(tiquetes);
        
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
public void escribirDevoluciones(){
    try{
        
        FileOutputStream archivo 
                = new FileOutputStream("devoluciones.dat");
        ObjectOutputStream escritor 
                = new ObjectOutputStream(archivo);
           escritor.writeObject(devoluciones); 
           
    }catch(IOException ex){
            //ex.printStackTrace();
    }
}
public void escribirReservas(){
    try{
        
        FileOutputStream archivo 
                = new FileOutputStream("reservas.dat");
        ObjectOutputStream escritor 
                = new ObjectOutputStream(archivo);
           escritor.writeObject(reservas); 
           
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



public ListaEnlazada<Tiquete> leerTiquetes(){
    try{
        FileInputStream archivo 
                = new FileInputStream("tiquetes.dat");
        ObjectInputStream lector 
                = new ObjectInputStream(archivo);
        return (ListaEnlazada<Tiquete>) lector.readObject();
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


public ListaEnlazada<Notificacion> leerNotificaciones(){
    try{
        FileInputStream archivo = new FileInputStream("notificaciones.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ListaEnlazada<Notificacion>) lector.readObject();
    }catch(IOException | ClassNotFoundException ex){
        //ex.printStackTrace();
        return new ListaEnlazada<>();
    }
}

public ListaEnlazada<Devolucion> leerDevoluciones(){
    try{
        FileInputStream archivo = new FileInputStream("devoluciones.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (ListaEnlazada<Devolucion>) lector.readObject();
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

public Queue<Reserva> leerReservas(){
    try{
        FileInputStream archivo = new FileInputStream("reservas.dat");
        ObjectInputStream lector = new ObjectInputStream(archivo);
        return (Queue<Reserva>) lector.readObject();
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
        
        return  initCasetas();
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

    public ListaEnlazada<Bus> getBuses() {
        return buses;
    }

    public void setBuses(ListaEnlazada<Bus> buses) {
        this.buses = buses;
    }

    public ListaEnlazada<Tiquete> getTiquetes() {
        return tiquetes;
    }

    public void setTiquetes(ListaEnlazada<Tiquete> tiquetes) {
        this.tiquetes = tiquetes;
    }

    public ListaEnlazada<Empresa> getEmpresas() {
        return empresas;
    }

    public void setEmpresas(ListaEnlazada<Empresa> empresas) {
        this.empresas = empresas;
    }

    public ListaEnlazada<Devolucion> getDevoluciones() {
        return devoluciones;
    }

    public void setDevoluciones(ListaEnlazada<Devolucion> devoluciones) {
        this.devoluciones = devoluciones;
    }

    public ListaEnlazada<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(ListaEnlazada<Notificacion> notificaciones) {
        this.notificaciones = notificaciones;
    }

    public Queue<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(Queue<Reserva> reservas) {
        this.reservas = reservas;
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
