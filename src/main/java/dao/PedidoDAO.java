package dao;

import model.Pedido;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PedidoDAO {

    // CREATE
    public void guardarPedido(Pedido pedido) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.save(pedido);

            transaction.commit();

            System.out.println("Pedido guardado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }

    // READ
    public void listarPedidos() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Pedido> lista = session.createQuery("from Pedido", Pedido.class).list();

        for (Pedido p : lista) {

            System.out.println("ID: " + p.getIdPedido());
            System.out.println("Fecha: " + p.getFecha());
            System.out.println("Total: " + p.getTotal());
            System.out.println("Usuario ID: " + p.getUsuario().getIdUsuario());
            System.out.println("-------------------------");

        }

        session.close();
    }

    // UPDATE
    public void actualizarPedido(Pedido pedido) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.update(pedido);

            transaction.commit();

            System.out.println("Pedido actualizado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }

    // DELETE
    public void eliminarPedido(int idPedido) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Pedido pedido = session.get(Pedido.class, idPedido);

            if (pedido != null) {

                session.delete(pedido);

                System.out.println("Pedido eliminado correctamente");

            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }
}