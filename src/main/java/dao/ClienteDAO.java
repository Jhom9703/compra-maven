package dao;

import model.Cliente;
import java.util.List;

public interface ClienteDAO {
    void registrar(Cliente cliente);
    void actualizar(Cliente cliente);
    Cliente buscarPorId(int id);
    List<Cliente> listar();
}
