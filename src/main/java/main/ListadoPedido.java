package main;

import dao.PedidoDAO;
import dao.PedidoDAOImpl;
import model.Pedido;

import java.util.List;

public class ListadoPedido {
    public static void main(String[] args) {
        PedidoDAO pedidoDAO = new PedidoDAOImpl();
        List<Pedido> pedidos = pedidoDAO.listar();

        System.out.println("=== LISTADO DE PEDIDOS ===");
        for (Pedido p : pedidos) {
            System.out.println("Pedido ID: " + p.getIdpedido() +
                               " | Items: " + p.getTotal_items() +
                               " | Precio: " + p.getPrecio() +
                               " | Cliente: " + p.getCliente().getNombres() +
                               " " + p.getCliente().getApellidos());
        }
    }
}
