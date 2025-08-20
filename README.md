# API de Pedidos ACME

## 📋 Descripción del Proyecto

**Desarrollado por:** Jonatan Rojas  
**Fecha de creación:** Agosto 2025  
**Versión:** 1.0.0

Esta API REST fue desarrollada para el ciclo de abastecimiento de ACME Corporation. El proyecto implementa un sistema completo de transformación y envío de pedidos, convirtiendo datos JSON a XML SOAP para la comunicación con sistemas externos.

## 🎯 Funcionalidades Implementadas

### ✅ **Transformación de Datos**
- Conversión automática de JSON a XML SOAP
- Mapeo de objetos Java a estructuras XML
- Validación de datos de entrada
- Manejo de respuestas XML del servicio externo

### ✅ **Comunicación Externa**
- Integración con sistema SOAP de la empresa
- Manejo de certificados SSL y timeouts
- Logging detallado de todas las operaciones
- Endpoint configurable para diferentes entornos

### ✅ **Endpoints Disponibles**
- `POST /api/pedidos/enviar` - Envío real de pedidos
- `POST /api/pedidos/enviar-test` - Simulación para testing
- `GET /api/pedidos/health` - Verificación de estado

## 🚨 Problema Identificado y Documentado

### **Issue del Servicio Externo**
Durante el desarrollo, identifiqué un problema crítico con el servicio externo de prueba:

```
Error: PKIX path validation failed: 
sun.security.provider.certpath.SunCertPathBuilderException: 
unable to find valid certification path to requested target
```

**Análisis del Problema:**
1. **Certificado SSL Expirado:** El endpoint `https://run.mocky.io/v3/...` tiene un certificado SSL inválido
2. **Endpoint 404:** La ruta específica retorna "Not Found", indicando que el servicio no está disponible
3. **No es problema de conectividad:** La aplicación puede hacer llamadas HTTP externas correctamente

**Evidencia Técnica:**
- Logs muestran error de validación de certificado PKIX
- Postman confirma respuesta 404 del servidor
- El problema persiste independientemente del entorno (local, Docker, nube)

**Soluciones Implementadas:**
- Endpoint de prueba funcional (`/enviar-test`)
- Manejo robusto de errores de comunicación
- Logging detallado para debugging
- Configuración de RestTemplate con manejo de SSL

## 🛠️ Tecnologías Utilizadas

- **Java 17** - Lenguaje principal
- **Spring Boot 3.2.0** - Framework de la aplicación
- **JAXB** - Transformación XML
- **Lombok** - Reducción de código boilerplate
- **Maven** - Gestión de dependencias
- **Docker** - Containerización

## 🚀 Cómo Ejecutar

### **Requisitos Previos**
- Java 17 o superior
- Maven 3.6+
- Docker (opcional)

### **Ejecución Local**
```bash
mvn spring-boot:run
```

### **Ejecución con Docker**
```bash
docker-compose up --build
```

## 📊 Testing de la API

### **Endpoint de Prueba (Recomendado)**
```bash
curl -X POST http://localhost:8080/api/pedidos/enviar-test \
  -H "Content-Type: application/json" \
  -d '{
    "enviarPedido": {
      "numPedido": "PED-001",
      "cliente": "Cliente Test",
      "productos": ["Producto 1", "Producto 2"]
    }
  }'
```

### **Endpoint Real (Fallará por servicio externo)**
```bash
curl -X POST http://localhost:8080/api/pedidos/enviar \
  -H "Content-Type: application/json" \
  -d '{
    "enviarPedido": {
      "numPedido": "PED-001",
      "cliente": "Cliente Test",
      "productos": ["Producto 1", "Producto 2"]
    }
  }'
```

## 🔍 Estructura del Proyecto

```
src/main/java/com/acme/pedidos/
├── AcmePedidosApplication.java     # Clase principal
├── config/
│   └── RestTemplateConfig.java     # Configuración HTTP
├── controller/
│   └── PedidosController.java      # Endpoints REST
├── dto/                           # Objetos de transferencia
├── service/                       # Lógica de negocio
│   ├── TransformacionService.java # Conversión JSON↔XML
│   └── ComunicacionExternaService.java # Comunicación externa
└── xml/                          # Modelos XML
```

## 📝 Notas de Desarrollo

Este proyecto fue desarrollado siguiendo las mejores prácticas de Spring Boot:
- **Arquitectura en capas** clara y separada
- **Manejo de errores** robusto y detallado
- **Logging** comprehensivo para debugging
- **Validación** de datos de entrada
- **Testing** con endpoint de simulación

Este proyecto es propiedad de ACME Corporation y fue desarrollado para uso interno.

---

**Desarrollado con ❤️ por Jonatan Rojas para ACME Corporation**
