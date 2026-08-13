/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prueba4programacion2;

/**
 *
 * @author David Suazo Palao
 */
public class PedidoInternacional extends Pedido {
    private static final double tarifa_b=350;
    private final double costuadu;
    private final String lugarDest;
    
    public PedidoInternacional(int id, String cliente, double monto, double costuadu, String lugarDest){
        super(id,cliente,monto);
        this.costuadu=costuadu;
        this.lugarDest=lugarDest;
    }
    
    @Override
    public double calcularCostoEnvio(){
        return tarifa_b+costuadu;
    }
    
    @Override
    public String getTipo(){
        return "internacional";
    }
    
    @Override
    public String toString(){
        return super.toString() + ", Destino del pedido es: "+lugarDest;
    }
}
