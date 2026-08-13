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
import java.util.Scanner;

public class Prueba4programacion2 {


    public static void main(String[] args) {
        // TODO code application logic here
        Scanner ns=new Scanner(System.in);
        int op=0;
        System.out.println("Ingrese la capacidad del los pedidos: ");
        int capacidad=ns.nextInt();
        
        GestorPedidos g=new GestorPedidos(capacidad);
        
        do{
            System.out.println("Sistema de pedidos");
            System.out.println("1. Agregar un pedido nacional");
            System.out.println("2.Agregar un pedido internacional");
            System.out.println("3.buscar pedido por id");
            System.out.println("4.Cambiar estado del pedido");
            System.out.println("5.Listar todos los pedidos segun el estado");
            System.out.println("6. Salir");
            System.out.println("Porfavor seleccione una opcion!!!!");
            
            op=ns.nextInt();
        try{
            switch(op){
                case 1: 
                    System.out.println("Ingrese id del pedido");
                    int idnacional=ns.nextInt();
                    System.out.println("Nombre del cliente: ");
                    String nombrecliente=ns.next();
                    System.out.println("cuanto cuesta el pedido");
                    double montonacional=ns.nextDouble();
                    System.out.println("Distancia del pedido en kilometros");
                    double distancia=ns.nextDouble();
                    
                    PedidoNacional p=new PedidoNacional(idnacional,nombrecliente,montonacional,distancia);
                    g.agregarPedido(p);
                    System.out.println("Se ha agregado su pedido nacional correctamente");
                    break;
                
                case 2:
                    System.out.println("Ingrese id del pedido");
                    int idinter=ns.nextInt();
                    System.out.println("Nombre del cliente: ");
                    String nombreclienteinter=ns.next();
                    System.out.println("cuanto cuesta el pedido");
                    double montointer=ns.nextDouble();
                    System.out.println("Costo de la auduana del pais");
                    double adu=ns.nextDouble();
                    System.out.println("Pais al que desea mandar el pedido: ");
                    String pais =ns.next();     
                    
                    PedidoInternacional p2=new PedidoInternacional (idinter,nombreclienteinter,montointer,adu,pais);
                    g.agregarPedido(p2);
                    System.out.println("Pedido enviado correctamente");
                    break;
                case 3:
                    System.out.println("ingrese id a buscar:");
                    int idbusq=ns.nextInt();
                    Pedido encontrado=g.buscarPorId(idbusq);
                    System.out.println("su pedido ha sido encontrado");
                    System.out.println(encontrado);
                    break;
                case 4: 
                    System.out.println("ingrese el id del pedido que quiere cambiar: ");
                    int idcamb=ns.nextInt();
                    
                    System.out.println("estados a los que puede cambiar");
                        EstadoPedido[] estados = EstadoPedido.values();
                        
                        for (int i = 0; i < estados.length; i++) {
                            System.out.println((i + 1) + " " + estados[i] + " - " + estados[i].getDescripcion());
                        }
                        System.out.print("seleccione numero del nuevo estado: ");
                        int idEstado = ns.nextInt() - 1;
                        
                        if (idEstado >= 0 && idEstado < estados.length) {
                            g.cambiarEstado(idcamb, estados[idEstado]);
                            System.out.println("se ha cambiado el estado de su pedido");
                        } else {
                            System.out.println("hay un error en su seleccion de estado");
                        }
                        break;    
                case 5:
                    System.out.println("que estado quiere buscar?: ");
                    EstadoPedido[] estadoFilto=EstadoPedido.values();
                    for (int i = 0; i < estadoFilto.length; i++) {
                        System.out.println((i+1)+ ": "+estadoFilto[i]);
                    }
                    System.out.println("selccione numero de estado");
                    int idfilto=ns.nextInt();
                    
                    if(idfilto >=0 && idfilto <estadoFilto.length){
                        Pedido[] filtrado=g.listarPorEstado(estadoFilto[idfilto]);
                        System.out.println("pedidos en estado:  ");
                        if (filtrado.length==0){
                            System.out.println("no hay pedidos de este estado aun");
                            
                        }else{
                            for (Pedido f: filtrado) {
                                System.out.println(f);            
                            }
                        }
                    }
                    break;
                case 6:
                    System.out.println("gracias por usar el sistema");
                    break;
                default:
                    System.out.println("opcion no valida, intente de nuevo");
                    break;
            }
        }catch (Exception e){
            System.out.println("error por: "+e.getMessage());
            ns.next();
        }
        }while (op !=6);
        
        
    }
    
}
