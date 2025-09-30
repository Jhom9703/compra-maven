package dao;

import model.Pedido;
import jakarta.persistence.*;

import java.util.List;

public class PedidoDAOImpl implements PedidoDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("compraPU");

    @Override
    public void registrar(Pedido pedido) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(pedido);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Pedido> listar() {
        EntityManager em = emf.createEntityManager();
        List<Pedido> pedidos = em.createQuery("SELECT p FROM Pedido p", Pedido.class).getResultList();
        em.close();
        return pedidos;
    }
}
