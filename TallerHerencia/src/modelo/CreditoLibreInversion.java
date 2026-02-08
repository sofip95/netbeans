package modelo;
public class CreditoLibreInversion extends Credito {
    
    private int valorDataCredito;

    public CreditoLibreInversion(int valorDataCredito, String id, int numContrato, float montoTotal, int cantCuotas, Cliente cliente) {
        super(id, numContrato, montoTotal, cantCuotas,cliente);
        this.valorDataCredito = valorDataCredito;
    }
    
    private float getValorCuota(float montoTotal, int cantCuotas){
        float porcentaje;
        if(valorDataCredito>=250 && valorDataCredito<=320){
            porcentaje = (float)1.6;
        }else{
            porcentaje = (float)1.9;
        }
        float total =  (montoTotal/(cantCuotas+(montoTotal*porcentaje)));
        return total;
    }

    public int getValorDataCredito() {
        return valorDataCredito;
    }

    public void setValorDataCredito(int valorDataCredito) {
        this.valorDataCredito = valorDataCredito;
    }
    
}
