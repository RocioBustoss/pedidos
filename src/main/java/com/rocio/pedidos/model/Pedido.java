package com.rocio.pedidos.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Pedido {
    private static AtomicInteger counter = new AtomicInteger(100);
    private int id;

    @NotNull(message = "El nombre es necesario")
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String nombreCliente;

    @NotNull(message = "La direccion es necesaria")
    @NotBlank(message = "La direccion esta vacia")
    private String direccionCliente;

    @NotNull(message = "El estado es necesario")
    @NotBlank(message = "El estado esta vacio")
    private String estadoPedido;

    @NotNull(message = "El monto es necesario")
    @Positive(message = "El monto debe ser positivo")
    private int montoTotal;
    private LocalDateTime fechaPedido;

    @NotNull(message = "La categoria es necesaria")
    @NotBlank(message = "La categoria esta vacia")
    private String categoriaPedido;

    public Pedido(String nombreCliente, String direccioncliente, String estadoPedido, 
        int montoTotal, LocalDateTime fechaPedido, String categoriaPedido){
        this.id = counter.getAndIncrement();
        this.nombreCliente = nombreCliente;
        this.direccionCliente = direccioncliente;
        this.estadoPedido = estadoPedido;
        this.montoTotal = montoTotal;
        this.fechaPedido = fechaPedido;
        this.categoriaPedido = categoriaPedido;
        
    }
}
