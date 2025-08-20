package com.acme.pedidos.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnviarPedidoRequest {
    
    @NotNull(message = "Los datos del pedido son obligatorios")
    @Valid
    private PedidoRequest enviarPedido;
}
