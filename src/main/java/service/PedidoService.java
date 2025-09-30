package service;

import model.Pedido;
import java.util.List;

public interface PedidoService {
    void registrarPedido(Pedido pedido);
    List<Pedido> listarPedidos();
}
