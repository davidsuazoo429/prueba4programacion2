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
public class GestorPedidos {
    private final Pedido[] pedidos;
    private int cantidad;
    
    public GestorPedidos(int size) {
        pedidos = new Pedido[size];
        cantidad = 0;
    }
    
    public void agregarPedido(Pedido dato) throws CapacidadExcedidaException {
        if (cantidad == pedidos.length) {
            throw new CapacidadExcedidaException(pedidos.length);
        }
        pedidos[cantidad] = dato;
        cantidad++;
    }
    
    public Pedido buscarPorId(int id) throws PedidoNoEncontradoException {
        for (int i = 0; i < cantidad; i++) {
            if (pedidos[i].getId() == id) {
                return pedidos[i];
            }
        }
        throw new PedidoNoEncontradoException(id);
    }
    
    public void cambiarEstado(int id, EstadoPedido nuevoEstado) throws PedidoNoEncontradoException, TransicionEstadoInvalidaException {
        Pedido pedido = buscarPorId(id);
        if (!pedido.getEstado().puedeTransicionarA(nuevoEstado)) {
            throw new TransicionEstadoInvalidaException(pedido.getEstado(), nuevoEstado);
        }
        pedido.setEstado(nuevoEstado);
    }
    
    public Pedido[] listarPorEstado(EstadoPedido estado) {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (pedidos[i].getEstado() == estado) {
                contador++;
            }
        }
        
        Pedido[] resultado = new Pedido[contador];
        int index = 0;
        for (int i = 0; i < cantidad; i++) {
            if (pedidos[i].getEstado() == estado) {
                resultado[index++] = pedidos[i];
            }
        }
        return resultado;
    }
}
