package com.acme.pedidos.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequest {
    
    @NotBlank(message = "El número de pedido es obligatorio")
    private String numPedido;
    
    @NotNull(message = "La cantidad del pedido es obligatoria")
    @Positive(message = "La cantidad debe ser mayor a 0")
    private Integer cantidadPedido;
    
    @NotBlank(message = "El código EAN es obligatorio")
    private String codigoEAN;
    
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombreProducto;
    
    @NotBlank(message = "El número de documento es obligatorio")
    private String numDocumento;
    
    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;
}
