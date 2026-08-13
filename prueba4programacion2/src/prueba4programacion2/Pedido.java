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
public abstract class Pedido {

    protected final int id;
    protected final String cliente;
    protected final double monto;
    protected EstadoPedido estado;
    
    Pedido(int id,String cliente,double monto){
        this.id=id;
        this.cliente=cliente;
        this.monto=monto;
        this.estado=EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getMonto() {
        return monto;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
    
    public abstract double calcularCostoEnvio();
    public abstract String getTipo();

    @Override
    public String toString() {
        return "Pedido#"+ id + "["+getTipo()+","+cliente+" , $"+ monto + ", envio: $" +calcularCostoEnvio()+ ","+estado+" - "+estado.getDescripcion()+"]";
    }
    
    
}
