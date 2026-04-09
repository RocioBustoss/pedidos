package com.rocio.pedidos.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rocio.pedidos.model.Pedido;
import com.rocio.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("api/v1/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;
    @GetMapping
    public List<Pedido> getPedidos(){
        return pedidoService.verPedidos();
    }

    @PostMapping
    public Pedido postPedido(@Valid @RequestBody Pedido p){
        return pedidoService.crearPedido(p);
    }

    @PutMapping("actualizar/{id}")
    public String updatePedido(@PathVariable int id, @RequestBody Pedido pedidoActualizado){
        return pedidoService.actualizarPedido(id, pedidoActualizado);
    }
    
    @DeleteMapping("eliminar/{id}")
    public String deletePedido(@PathVariable int id){
        return pedidoService.eliminarPedido(id);
    }

    @GetMapping("buscar/{id}")
    public Pedido searchPedido (@PathVariable int id) {
        return pedidoService.buscarPedido(id);
    }
    
    @GetMapping("buscarDireccion/{id}")
    public String searchDireccion (@PathVariable int id) {
        return pedidoService.buscarDireccion(id);
    }
}
    
    

