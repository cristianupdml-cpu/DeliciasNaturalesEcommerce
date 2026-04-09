package dao;

import model.DetallePedido;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class DetallePedidoDAO {

    // Guardar
    public void guardar(DetallePedido detalle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(detalle);

        tx.commit();
        session.close();
    }

    // Listar
    public List<DetallePedido> listar() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<DetallePedido> lista = session.createQuery("from DetallePedido", DetallePedido.class).list();
        session.close();
        return lista;
    }

    // Buscar por ID
    public DetallePedido buscarPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        DetallePedido detalle = session.get(DetallePedido.class, id);
        session.close();
        return detalle;
    }

    // Actualizar
    public void actualizar(DetallePedido detalle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(detalle);

        tx.commit();
        session.close();
    }

    // Eliminar
    public void eliminar(DetallePedido detalle) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.delete(detalle);

        tx.commit();
        session.close();
    }
}