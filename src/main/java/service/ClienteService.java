package service;

import model.Cliente;
import java.util.List;

public interface ClienteService {
    void registrarCliente(Cliente cliente);
    void actualizarCliente(Cliente cliente);
    Cliente obtenerCliente(int id);
    List<Cliente> listarClientes();
}
