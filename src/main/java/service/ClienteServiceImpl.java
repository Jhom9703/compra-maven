package service;

import dao.ClienteDAO;
import dao.ClienteDAOImpl;
import model.Cliente;

import java.util.List;

public class ClienteServiceImpl implements ClienteService {

    private ClienteDAO clienteDAO = new ClienteDAOImpl();

    @Override
    public void registrarCliente(Cliente cliente) {
        clienteDAO.registrar(cliente);
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        clienteDAO.actualizar(cliente);
    }

    @Override
    public Cliente obtenerCliente(int id) {
        return clienteDAO.buscarPorId(id);
    }

    @Override
    public List<Cliente> listarClientes() {
        return clienteDAO.listar();
    }
}
