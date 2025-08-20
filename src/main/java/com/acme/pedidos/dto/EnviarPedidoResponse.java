package com.acme.pedidos.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnviarPedidoResponse {
    
    private PedidoResponse enviarPedidoRespuesta;
}
