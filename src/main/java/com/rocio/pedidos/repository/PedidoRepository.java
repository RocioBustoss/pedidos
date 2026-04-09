package com.rocio.pedidos.repository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.rocio.pedidos.model.Pedido;

@Repository
public class PedidoRepository {
    private List <Pedido> listaPedidos =new ArrayList<>();
    public List<Pedido> leerPedidos(){
        return listaPedidos;
    }

    public Pedido agregarPedido(Pedido p) {
        listaPedidos.add(p);
        return p;
    }

    public String modificarPedido(int id, Pedido pedidoActualizado) {
        for (Pedido pedido : listaPedidos) {
            //ejemplo de string: if(producto.getNombre().equalsIgnoreCase(nombre))
            if(pedido.getId() == id){
                pedido.setNombreCliente(pedidoActualizado.getNombreCliente());
                pedido.setDireccionCliente(pedidoActualizado.getDireccionCliente());
                pedido.setEstadoPedido(pedidoActualizado.getEstadoPedido());
                pedido.setMontoTotal(pedidoActualizado.getMontoTotal());
                pedido.setFechaPedido(pedidoActualizado.getFechaPedido());
                pedido.setCategoriaPedido(pedidoActualizado.getCategoriaPedido());
                return id+" actualizado";
            }   
        }
        return id+" no encontrado";
    }

    public String quitarPedido(int id) {
        for (Pedido pedido : listaPedidos) {
            if(pedido.getId() == id){
                listaPedidos.remove(pedido);
                return id+" Eliminado";
            }
        }
        return id+" No encontrado";
    }

    public Pedido encontrarPedido(int id) {
        for (Pedido pedido : listaPedidos) {
            if(pedido.getId() == id){
                return pedido;
            }
        }
        return null;
    }

    public String encontrarDireccion(int id) {
        for (Pedido pedido : listaPedidos) {
            if(pedido.getId() == id){
                return "La dirección del cliente es "+pedido.getDireccionCliente();
            }
        }
        return "Pedido no encontrado";
    }    
}
