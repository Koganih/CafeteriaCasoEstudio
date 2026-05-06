package Servicios;
import Modelos.Pedido;
import Clientes.Cliente;

public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public void registrarPedido(Pedido pedido) {
        System.out.println(nombre + " registró el pedido.");
        System.out.println("Total a pagar: $" + pedido.calcularTotal());
    }

    public void enviarACocina(Pedido pedido, Cocina cocina) {
        System.out.println(nombre + " envía el pedido a cocina...");
        cocina.procesarPedido(pedido);
    }

    public void notificarCliente(Cliente cliente) {
        System.out.println(nombre + " notifica al cliente...");
        cliente.recibirNotificacion();
    }
}