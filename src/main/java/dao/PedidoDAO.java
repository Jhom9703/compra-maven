package dao;

import model.Pedido;
import java.util.List;

public interface PedidoDAO {
    void registrar(Pedido pedido);
    List<Pedido> listar();
}
