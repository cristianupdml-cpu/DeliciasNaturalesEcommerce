package main;

import dao.PedidoDAO;
import model.Pedido;
import model.Usuario;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        PedidoDAO pedidoDAO = new PedidoDAO();

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1); // usuario existente en la BD

        Pedido pedido = new Pedido();
        pedido.setFecha(new Date());
        pedido.setTotal(50000);
        pedido.setUsuario(usuario);

        pedidoDAO.guardarPedido(pedido);

    }
}