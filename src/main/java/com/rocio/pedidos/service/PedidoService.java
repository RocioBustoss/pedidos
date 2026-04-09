package com.rocio.pedidos.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rocio.pedidos.model.Pedido;
import com.rocio.pedidos.repository.PedidoRepository;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;
    public List<Pedido> verPedidos(){
        return pedidoRepository.leerPedidos();
    }
    public Pedido crearPedido(Pedido p) {
        return pedidoRepository.agregarPedido(p);
    }
    public String actualizarPedido(int id, Pedido pedidoActualizado) {
        return pedidoRepository.modificarPedido(id, pedidoActualizado);
    }
    public String eliminarPedido(int id) {
        return pedidoRepository.quitarPedido(id);
    }
    public Pedido buscarPedido(int id) {
        return pedidoRepository.encontrarPedido(id);
    }
    public String buscarDireccion(int id) {
        return pedidoRepository.encontrarDireccion(id);
    }
}
