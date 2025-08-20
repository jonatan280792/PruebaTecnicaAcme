package com.acme.pedidos.controller;

import com.acme.pedidos.dto.*;
import com.acme.pedidos.service.ComunicacionExternaService;
import com.acme.pedidos.service.TransformacionService;
import com.acme.pedidos.xml.EnvioPedidoRequest;
import com.acme.pedidos.xml.EnvioPedidoResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/**
 * Controlador REST para la gestión de pedidos ACME
 * Maneja las operaciones de envío y transformación de pedidos
 * 
 * @author Jonatan Rojas
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Slf4j
public class PedidosController {

    private final TransformacionService transformacionService;
    private final ComunicacionExternaService comunicacionExternaService;

    /**
     * Endpoint principal para procesar pedidos
     * Recibe JSON, lo convierte a XML, envía al servicio externo y retorna respuesta
     */
    @PostMapping("/enviar")
    public ResponseEntity<EnviarPedidoResponse> enviarPedido(
            @Valid @RequestBody EnviarPedidoRequest request) {
        
        try {
            log.info("Recibida petición para enviar pedido: {}", 
                    request.getEnviarPedido().getNumPedido());
            
            // Paso 1: Convertir el JSON de entrada a formato XML SOAP
            EnvioPedidoRequest xmlRequest = transformacionService
                    .transformarJsonToXml(request.getEnviarPedido());
            
            // Paso 2: Enviar el XML al servicio externo de la empresa
            EnvioPedidoResponse xmlResponse = comunicacionExternaService
                    .enviarPedidoExterno(xmlRequest);
            
            // Paso 3: Convertir la respuesta XML del servicio externo a JSON
            PedidoResponse jsonResponse = transformacionService
                    .transformarXmlToJson(xmlResponse);
            
            // Paso 4: Construir la respuesta final para el cliente
            EnviarPedidoResponse finalResponse = new EnviarPedidoResponse();
            finalResponse.setEnviarPedidoRespuesta(jsonResponse);
            
            log.info("Pedido procesado exitosamente. Código de envío: {}", 
                    jsonResponse.getCodigoEnvio());
            
            return ResponseEntity.ok(finalResponse);
            
        } catch (Exception e) {
            log.error("Error al procesar el pedido: {}", e.getMessage(), e);
            throw new RuntimeException("Error al procesar el pedido: " + e.getMessage(), e);
        }
    }

    /**
     * Endpoint de prueba que simula la respuesta del servicio externo
     * Útil para testing y cuando el servicio externo no esté disponible
     */
    @PostMapping("/enviar-test")
    public ResponseEntity<EnviarPedidoResponse> enviarPedidoTest(
            @Valid @RequestBody EnviarPedidoRequest request) {
        
        try {
            log.info("Recibida petición de PRUEBA para enviar pedido: {}", 
                    request.getEnviarPedido().getNumPedido());
            
            // Simular el flujo completo sin depender del servicio externo
            EnvioPedidoRequest xmlRequest = transformacionService
                    .transformarJsonToXml(request.getEnviarPedido());
            
            log.info("XML generado para prueba: {}", 
                    transformacionService.convertirObjetoToXml(xmlRequest));
            
            // Simular respuesta del servicio externo con datos de ejemplo
            EnvioPedidoResponse xmlResponse = new EnvioPedidoResponse();
            xmlResponse.setCodigo("80375472");
            xmlResponse.setMensaje("Entregado exitosamente al cliente (SIMULADO)");
            
            // Procesar la respuesta simulada igual que la real
            PedidoResponse jsonResponse = transformacionService
                    .transformarXmlToJson(xmlResponse);
            
            EnviarPedidoResponse finalResponse = new EnviarPedidoResponse();
            finalResponse.setEnviarPedidoRespuesta(jsonResponse);
            
            log.info("Pedido de PRUEBA procesado exitosamente. Código de envío: {}", 
                    jsonResponse.getCodigoEnvio());
            
            return ResponseEntity.ok(finalResponse);
            
        } catch (Exception e) {
            log.error("Error al procesar el pedido de prueba: {}", e.getMessage(), e);
            throw new RuntimeException("Error al procesar el pedido de prueba: " + e.getMessage(), e);
        }
    }

    /**
     * Endpoint de salud para verificar que la API esté funcionando
     * Útil para monitoreo y health checks
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("API de Pedidos ACME funcionando correctamente");
    }
}
