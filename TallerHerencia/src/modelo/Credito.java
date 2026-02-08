package modelo;
public class Credito {
    
    protected String id;
    protected int numContrato;
    protected float montoTotal;
    protected int cantCuotas;
    protected Cliente cliente;

    public Credito(String id, int numContrato, float montoTotal, int cantCuotas, Cliente cliente) {
        this.id = id;
        this.numContrato = numContrato;
        this.montoTotal = montoTotal;
        this.cantCuotas = cantCuotas;
        this.cliente = cliente;
    }

   
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(int numContrato) {
        this.numContrato = numContrato;
    }

    public float getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(float montoTotal) {
        this.montoTotal = montoTotal;
    }

    public int getCantCuotas() {
        return cantCuotas;
    }

    public void setCantCuotas(int cantCuotas) {
        this.cantCuotas = cantCuotas;
    }
    
     public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    
}
