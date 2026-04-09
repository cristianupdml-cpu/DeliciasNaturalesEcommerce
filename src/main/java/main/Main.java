package main;

import service.PedidoService;
import dao.UsuarioDAO;
import dao.ProductoDAO;
import model.Usuario;
import model.Producto;
import model.Pedido;
import api.ApiService;

public class Main {


    public static void main(String[] args) {

        PedidoService service = new PedidoService();
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        ProductoDAO productoDAO = new ProductoDAO();

        Usuario usuario = usuarioDAO.buscarPorId(3);
        Producto producto1 = productoDAO.buscarPorId(11);
        Producto producto2 = productoDAO.buscarPorId(20);

        productoDAO.listarProductos();

        Pedido pedido = service.crearPedido(usuario);

        service.agregarProducto(producto1, 2);
        service.agregarProducto(producto2, 1);

        double total = service.calcularTotal();
        System.out.println("Total: " + total);

        service.confirmarPedido(pedido);


        ApiService api = new ApiService();
        api.obtenerDatos();
    }
}