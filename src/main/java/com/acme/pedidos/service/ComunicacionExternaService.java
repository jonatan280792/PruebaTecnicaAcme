package com.acme.pedidos.service;

import com.acme.pedidos.xml.EnvioPedidoRequest;
import com.acme.pedidos.xml.EnvioPedidoResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * Servicio encargado de la comunicación con el sistema externo de la empresa
 * Maneja el envío de pedidos XML al endpoint externo y procesa las respuestas
 * 
 * @author Jonatan Rojas
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ComunicacionExternaService {

    @Value("${acme.external.endpoint:https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84}")
    private String externalEndpoint;

    private final RestTemplate restTemplate;
    private final TransformacionService transformacionService;

    /**
     * Envía el pedido XML al servicio externo y retorna la respuesta
     * Este es el punto de integración con el sistema SOAP de la empresa
     */
    public EnvioPedidoResponse enviarPedidoExterno(EnvioPedidoRequest xmlRequest) {
        try {
            log.info("Enviando pedido al servicio externo: {}", xmlRequest.getPedido());
            
            // Convertir el objeto JAXB a String XML para el envío
            String xmlString = transformacionService.convertirObjetoToXml(xmlRequest);
            log.debug("XML generado: {}", xmlString);
            
            // Configurar headers para la petición SOAP
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_XML);
            
            // Crear la entidad HTTP con el XML
            HttpEntity<String> entity = new HttpEntity<>(xmlString, headers);
            
            // Realizar la petición POST al servicio externo
            ResponseEntity<String> response = restTemplate.exchange(
                externalEndpoint,
                HttpMethod.POST,
                entity,
                String.class
            );
            
            log.info("Respuesta recibida del servicio externo: {}", response.getStatusCode());
            log.debug("Contenido de la respuesta: {}", response.getBody());
            
            // Procesar la respuesta XML y convertirla a objeto
            if (response.getBody() != null) {
                return transformacionService.convertirXmlToObjeto(response.getBody(), EnvioPedidoResponse.class);
            } else {
                throw new RuntimeException("Respuesta vacía del servicio externo");
            }
            
        } catch (Exception e) {
            log.error("Error al comunicarse con el servicio externo: {}", e.getMessage(), e);
            throw new RuntimeException("Error en la comunicación externa: " + e.getMessage(), e);
        }
    }
}
