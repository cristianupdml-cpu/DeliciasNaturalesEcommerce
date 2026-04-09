package service;

import dao.PedidoDAO;
import dao.DetallePedidoDAO;
import dao.ProductoDAO;
import model.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PedidoService {

    private PedidoDAO pedidoDAO = new PedidoDAO();
    private DetallePedidoDAO detalleDAO = new DetallePedidoDAO();
    private ProductoDAO productoDAO = new ProductoDAO();

    private List<DetallePedido> carrito = new ArrayList<>();

    // 1. Crear pedido
    public Pedido crearPedido(Usuario usuario) {
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setFecha(new Date());
        pedido.setTotal(0);

        return pedido;
    }

    // 2. Agregar producto al carrito
    public void agregarProducto(Producto producto, int cantidad) {

        if (producto.getStock() < cantidad) {
            System.out.println("Stock insuficiente");
            return;
        }

        DetallePedido detalle = new DetallePedido();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecio(producto.getPrecio());

        carrito.add(detalle);
    }

    // 3. Calcular total
    public double calcularTotal() {
        double total = 0;

        for (DetallePedido d : carrito) {
            total += d.getPrecio() * d.getCantidad();
        }

        return total;
    }

    // 4. Confirmar pedido (guardar en BD)
    public void confirmarPedido(Pedido pedido) {

        double total = calcularTotal();
        pedido.setTotal(total);

        // Guardar pedido
        pedidoDAO.guardarPedido(pedido);

        // Guardar detalles
        for (DetallePedido d : carrito) {
            d.setPedido(pedido);
            detalleDAO.guardar(d);

            // Actualizar stock
            Producto p = d.getProducto();
            p.setStock(p.getStock() - d.getCantidad());
            productoDAO.actualizarProducto(p);
        }

        carrito.clear();

        System.out.println("Pedido guardado correctamente");
    }
}