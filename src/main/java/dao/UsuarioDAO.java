package dao;

import model.Usuario;
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UsuarioDAO {

    // CREATE
    public void guardarUsuario(Usuario usuario) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.save(usuario);

        transaction.commit();
        session.close();

        System.out.println("Usuario guardado correctamente");
    }

    // READ
    public void listarUsuarios() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Usuario> usuarios = session.createQuery("FROM Usuario", Usuario.class).list();

        for (Usuario u : usuarios) {
            System.out.println("ID: " + u.getIdUsuario());
            System.out.println("Nombre: " + u.getNombre());
            System.out.println("Correo: " + u.getCorreo());
            System.out.println("Telefono: " + u.getTelefono());
            System.out.println("Direccion: " + u.getDireccion());
            System.out.println("---------------------------");
        }

        session.close();
    }

    // UPDATE
    public void actualizarUsuario(Usuario usuario) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        session.update(usuario);

        transaction.commit();
        session.close();

        System.out.println("Usuario actualizado correctamente");
    }

    // DELETE
    public void eliminarUsuario(int idUsuario) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();

        Usuario usuario = session.get(Usuario.class, idUsuario);

        if (usuario != null) {
            session.delete(usuario);
            System.out.println("Usuario eliminado correctamente");
        } else {
            System.out.println("Usuario no encontrado");
        }

        transaction.commit();
        session.close();
    }

    public Usuario buscarPorId(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Usuario usuario = session.get(Usuario.class, id);
        session.close();
        return usuario;
    }
}