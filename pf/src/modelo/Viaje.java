/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Excepciones.ExceptionRepetido;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Random;
import util.ListaEnlazada;
import util.Queue;

/**
 *
 * @author sofia
 */
public class Viaje implements Serializable {

    private String id;
    private String origen;
    private String destino;
    private LocalDateTime creacion;
    private LocalDateTime salida;
    private LocalDateTime llegada;
    private Bus bus;
    private double valorUnitario;
    private ListaEnlazada<Tiquete> lista;
    private ListaEnlazada<Reserva> reservas;
    private Queue<Cliente> cola;
    private int puestosDisponibles;

    public Viaje(String id, String destino, LocalDateTime salida, LocalDateTime llegada, Bus bus, double valorUnitario) {
        this.id = id;
        this.origen = "Armenia";
        this.destino = destino;
        this.creacion = LocalDateTime.now();
        this.salida = salida;
        this.llegada = llegada;
        this.bus = bus;
        this.valorUnitario = valorUnitario;
        this.lista = new ListaEnlazada<>();
        this.cola = new Queue<>();
        this.reservas = new ListaEnlazada<>();
        this.puestosDisponibles = bus.getCapacidadPasajeros();
    }
       public void inhabilitar() {
        this.bus.setDisponible(true);
    }

    public void habilitar() {
        this.bus.setDisponible(false);
    }

    public Queue<Cliente> getCola() {
        return cola;
    }

    public ListaEnlazada<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(ListaEnlazada<Reserva> reservas) {
        this.reservas = reservas;
    }
    

    public void setCola(Queue<Cliente> cola) {
        this.cola = cola;
    }
    
    public Cliente peek(){
    return cola.peek();
    }
    public void enqueue(Cliente usuario){
    cola.enqueue(usuario);
    }
    
    public Cliente dequeue(){
    return cola.dequeue();
    }

    public Reserva buscarReserva(String id){
        for (int i = 0; i < this.reservas.size(); i++) {
            if(this.reservas.get(i).getId().equals(id)){
            return this.reservas.get(i);
            }
        }return null;
    }
    
    public void addReserva(Reserva reserva){
    reservas.add(reserva);
    this.puestosDisponibles-=1;
    singleton.Singleton.getInstancia().escribirViajes();
    }
    
    public Tiquete buscarTiquete(int id) {
        for (int i = 0; i < this.lista.size(); i++) {
            if (this.lista.get(i).getId() == id) {
                return this.lista.get(i);
            }
        }
        return null;
    }

    public int buscarTiqueteI(int id) {
        for (int i = 0; i < this.lista.size(); i++) {
            if (this.lista.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
    public int buscarReservaI(String id){
        for (int i = 0; i < this.reservas.size(); i++) {
            if(this.reservas.get(i).getId().equals(id)){
            return i;
            }
        }return -1;
    }
    
    
    public void eliminarREfectuar(String id){
        Reserva r = this.buscarReserva(id);
        r.getCliente().getNotificaciones().clear();
        int i = buscarReservaI(id);
    this.reservas.remove(i);
    this.setPuestosDisponibles(puestosDisponibles+1);
    singleton.Singleton.getInstancia().escribirViajes();
    }
    
    public void eliminarR(String id){
          Reserva r = this.buscarReserva(id);
        r.getCliente().getNotificaciones().clear();
    int i = buscarReservaI(id);
    this.reservas.remove(i);
    
    if(!this.cola.isEmpty()){
        Cliente aux = this.cola.dequeue();
        Random random = new Random();
        String idT =String.valueOf( random.nextInt(1000) + 1);
        Reserva reserva = new Reserva(idT, aux, this, LocalDate.now());
        this.reservas.add(reserva);
        aux.getNotificaciones().clear();
        if(this.puestosDisponibles>0){
         this.puestosDisponibles-=1;
        }
        aux.getNotificaciones().clear();
        aux.agregarNotificacion(reserva);
        singleton.Singleton.getInstancia().escribirUsuarios();
        singleton.Singleton.getInstancia().escribirViajes();
        }else{
        this.setPuestosDisponibles(puestosDisponibles+1);
    singleton.Singleton.getInstancia().escribirViajes();
    }
    }

    public void addTiquete(Tiquete tiquete) throws ExceptionRepetido {
            this.lista.add(tiquete);
            this.puestosDisponibles-=1;
            singleton.Singleton.getInstancia().escribirViajes();

    }

    public void cancelarTiquet(int id) {
        int i = buscarTiqueteI(id);
        this.lista.remove(i);
        if(!this.cola.isEmpty()){
        Cliente aux = this.cola.dequeue();
        Random random = new Random();
        String idT =String.valueOf( random.nextInt(1000) + 1);
        Reserva reserva = new Reserva(idT, aux, this, LocalDate.now());
        this.reservas.add(reserva);
        this.puestosDisponibles-=1;
        aux.getNotificaciones().clear();
        aux.agregarNotificacion(reserva);
        singleton.Singleton.getInstancia().escribirUsuarios();
        singleton.Singleton.getInstancia().escribirViajes();
        }
        singleton.Singleton.getInstancia().escribirViajes();

    }

    public ListaEnlazada<Tiquete> getLista() {
        return lista;
    }

    public void setLista(ListaEnlazada<Tiquete> lista) {
        this.lista = lista;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPuestosDisponibles() {
        return puestosDisponibles;
    }

    public void setPuestosDisponibles(int puestosDisponibles) {
        this.puestosDisponibles = puestosDisponibles;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public void setSalida(LocalDateTime salida) {
        this.salida = salida;
    }

    public LocalDateTime getLlegada() {
        return llegada;
    }

    public void setLlegada(LocalDateTime llegada) {
        this.llegada = llegada;
    }

    public LocalDateTime getCreacion() {
        return creacion;
    }

    public void setCreacion(LocalDateTime creacion) {
        this.creacion = creacion;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

}
