package com.acme.pedidos.service;

import com.acme.pedidos.dto.PedidoRequest;
import com.acme.pedidos.dto.PedidoResponse;
import com.acme.pedidos.xml.EnvioPedidoRequest;
import com.acme.pedidos.xml.EnvioPedidoResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;

/**
 * Servicio encargado de transformar datos entre formatos JSON y XML
 * Utiliza JAXB para las conversiones de objetos Java a XML y viceversa
 * 
 * @author Jonatan Rojas
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TransformacionService {

    /**
     * Convierte los datos del pedido de JSON a XML según el mapeo requerido
     * por el servicio SOAP externo
     */
    public EnvioPedidoRequest transformarJsonToXml(PedidoRequest pedidoRequest) {
        log.info("Transformando JSON a XML para pedido: {}", pedidoRequest.getNumPedido());
        
        EnvioPedidoRequest xmlRequest = new EnvioPedidoRequest();
        xmlRequest.setPedido(pedidoRequest.getNumPedido());
        xmlRequest.setCantidad(String.valueOf(pedidoRequest.getCantidadPedido()));
        xmlRequest.setEan(pedidoRequest.getCodigoEAN());
        xmlRequest.setProducto(pedidoRequest.getNombreProducto());
        xmlRequest.setCedula(pedidoRequest.getNumDocumento());
        xmlRequest.setDireccion(pedidoRequest.getDireccion());
        
        return xmlRequest;
    }

    /**
     * Convierte la respuesta XML del servicio externo a formato JSON
     * para retornar al cliente
     */
    public PedidoResponse transformarXmlToJson(EnvioPedidoResponse xmlResponse) {
        log.info("Transformando XML a JSON para código: {}", xmlResponse.getCodigo());
        
        PedidoResponse jsonResponse = new PedidoResponse();
        jsonResponse.setCodigoEnvio(xmlResponse.getCodigo());
        jsonResponse.setEstado(xmlResponse.getMensaje());
        
        return jsonResponse;
    }

    /**
     * Utilidad para convertir cualquier objeto JAXB a String XML
     * Útil para logging y debugging
     */
    public String convertirObjetoToXml(Object objeto) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(objeto.getClass());
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(objeto, writer);
        return writer.toString();
    }

    /**
     * Utilidad para convertir un String XML a objeto JAXB
     * Se usa para procesar las respuestas del servicio externo
     */
    public <T> T convertirXmlToObjeto(String xml, Class<T> clase) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(clase);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        
        StringReader reader = new StringReader(xml);
        return (T) unmarshaller.unmarshal(reader);
    }
}
