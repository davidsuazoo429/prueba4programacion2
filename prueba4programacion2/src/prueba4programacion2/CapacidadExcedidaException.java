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
public class CapacidadExcedidaException extends Exception{

    public  CapacidadExcedidaException(int capacidad){
        super("Capacidad maxima alcanzada"+capacidad+" pedido");
    }
}

