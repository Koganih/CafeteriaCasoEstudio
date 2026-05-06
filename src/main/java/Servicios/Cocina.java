package Servicios;

import Modelos.Pedido;
import Modelos.Producto;

public class Cocina {

    public void procesarPedido(Pedido pedido) {
        System.out.println("Cocina está preparando el pedido...");

        for (Producto p : pedido.getProductos()) {
            System.out.println("Preparando: " + p.getNombre());
        }

        pedido.setCompletado(true);
        System.out.println("Pedido completado.");
    }
}