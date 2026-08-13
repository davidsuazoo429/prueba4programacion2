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
public class PedidoNoEncontradoException extends Exception {
    public PedidoNoEncontradoException (int id){
        super("No existe un pedido con id: " +id);
    }
}

