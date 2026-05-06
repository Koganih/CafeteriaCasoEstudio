package Clientes;
import Modelos.Pedido;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public Pedido realizarPedido() {
        System.out.println(nombre + " está realizando un pedido...");
        return new Pedido();
    }

    public void recibirNotificacion() {
        System.out.println(nombre + ": ¡Mi pedido está listo!");
    }
}