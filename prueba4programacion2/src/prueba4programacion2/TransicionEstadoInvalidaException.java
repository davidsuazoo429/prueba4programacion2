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
public class TransicionEstadoInvalidaException extends Exception {
    public TransicionEstadoInvalidaException(EstadoPedido actual, EstadoPedido nuevo){
         super("No se puede pasar de "+actual+" a "+nuevo+
                 "(estado actual final: "+actual.isEsFinal()+")");
                 
     }
}
