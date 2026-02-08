package preparcial.modelo;
public class Producto {
            
    private String id;
    private String nombre;
    private double costo;
    private String fechaVencimiento;
    private Proveedor proveedor;

    public Producto(String id, String nombre, double costo, String fechaVencimiento, Proveedor proveedor) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.fechaVencimiento = fechaVencimiento;
        this.proveedor = proveedor;
    }

    
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
    
    
   
}
