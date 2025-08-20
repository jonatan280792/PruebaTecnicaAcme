package com.acme.pedidos.xml;

import jakarta.xml.bind.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "EnvioPedidoRequest")
@XmlAccessorType(XmlAccessType.FIELD)
public class EnvioPedidoRequest {
    
    @XmlElement(name = "pedido")
    private String pedido;
    
    @XmlElement(name = "Cantidad")
    private String cantidad;
    
    @XmlElement(name = "EAN")
    private String ean;
    
    @XmlElement(name = "Producto")
    private String producto;
    
    @XmlElement(name = "Cedula")
    private String cedula;
    
    @XmlElement(name = "Direccion")
    private String direccion;
}
