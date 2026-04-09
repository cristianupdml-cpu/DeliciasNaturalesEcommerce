package dao;

import model.Producto;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;


public class ProductoDAO {

    public Producto buscarPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Producto producto = session.get(Producto.class, id);
        session.close();
        return producto;
    }

    public void guardarProducto(Producto producto) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.save(producto);

            transaction.commit();

            System.out.println("Producto guardado correctamente");

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        }
    }
    public void listarProductos() {


        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Producto> productos = session.createQuery("FROM Producto", Producto.class).list();

        for (Producto p : productos) {

            System.out.println("ID: " + p.getIdProducto());
            System.out.println("Nombre: " + p.getNombre());

            if (p.getCategoria() != null) {
                System.out.println("Categoria: " + p.getCategoria().getNombre());
            }

            System.out.println("Precio: " + p.getPrecio());
            System.out.println("Stock: " + p.getStock());
            System.out.println("---------------------------");
        }


        session.close();
    }
    public void actualizarProducto(Producto producto) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.update(producto);

        transaction.commit();
        session.close();

        System.out.println("Producto actualizado correctamente");
    }
    public void eliminarProducto(int idProducto) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Producto producto = session.get(Producto.class, idProducto);

        if (producto != null) {
            session.delete(producto);
            System.out.println("Producto eliminado correctamente");
        } else {
            System.out.println("Producto no encontrado");
        }

        transaction.commit();
        session.close();
    }

    public void actualizar(Producto p) {
    }
}