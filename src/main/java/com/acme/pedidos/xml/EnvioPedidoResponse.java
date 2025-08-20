package com.acme.pedidos.xml;

import jakarta.xml.bind.annotation.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "EnvioPedidoResponse")
@XmlAccessorType(XmlAccessType.FIELD)
public class EnvioPedidoResponse {
    
    @XmlElement(name = "Codigo")
    private String codigo;
    
    @XmlElement(name = "Mensaje")
    private String mensaje;
}
