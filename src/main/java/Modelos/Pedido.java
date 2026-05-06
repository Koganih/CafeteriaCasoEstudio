package Modelos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Producto> productos;
    private boolean completado;

    public Pedido() {
        this.productos = new ArrayList<>();
        this.completado = false;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }
}