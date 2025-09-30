package service;

import dao.PedidoDAO;
import dao.PedidoDAOImpl;
import model.Pedido;

import java.util.List;

public class PedidoServiceImpl implements PedidoService {

    private PedidoDAO pedidoDAO = new PedidoDAOImpl();

    @Override
    public void registrarPedido(Pedido pedido) {
        pedidoDAO.registrar(pedido);
    }

    @Override
    public List<Pedido> listarPedidos() {
        return pedidoDAO.listar();
    }
}
