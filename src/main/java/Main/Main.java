package Main;
import Clientes.Cliente;
import Modelos.Pedido;
import Modelos.Producto;
import Servicios.Cajero;
import Servicios.Cocina;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan");
        Cajero cajero = new Cajero("Ana");
        Cocina cocina = new Cocina();

        Pedido pedido = cliente.realizarPedido();

        pedido.agregarProducto(new Producto("Capuccino", 3.50));
        pedido.agregarProducto(new Producto("Pan", 1.75));
        pedido.agregarProducto(new Producto("Sub. Sandwich", 5.50));

        cajero.registrarPedido(pedido);
        cajero.enviarACocina(pedido, cocina);

        if (pedido.isCompletado()) {
            cajero.notificarCliente(cliente);
        }
    }
}
