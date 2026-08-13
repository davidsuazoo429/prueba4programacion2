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
public class PedidoNacional extends Pedido {
    private static final double tarifa_b=150;
    private static final double costoporcadakm=5.645;
    private final double distanciakm;
    
    public PedidoNacional(int id,String cliente, double monto, double distanciakm){
        super(id,cliente,monto);
        this.distanciakm=distanciakm;
    }
    @Override
    public double calcularCostoEnvio(){
        return tarifa_b + (distanciakm*costoporcadakm);
    }
    
    @Override
    public String getTipo(){
        return "nacional";
    }
}
