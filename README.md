
# API Reactiva de Pedidos

## 1. Descripción del proyecto

Este proyecto consiste en el desarrollo de una API REST reactiva para gestionar pedidos utilizando Java 21, Spring Boot y Spring WebFlux.

La API permite consultar pedidos, filtrar pedidos aprobados, buscar pedidos por identificador y transmitir información mediante eventos Server-Sent Events (SSE).

Los datos se almacenan temporalmente en memoria, sin utilizar una base de datos.

## 2. Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring WebFlux
- Maven
- Project Reactor (Mono y Flux)
- Java Streams
- JUnit 5
- StepVerifier
- WebTestClient
- IntelliJ IDEA

## 3. Arquitectura del proyecto

El proyecto utiliza una arquitectura por capas:

- **Model:** contiene la clase Pedido y sus atributos.
- **Service:** contiene la lógica de negocio y el procesamiento reactivo.
- **Controller:** expone los endpoints REST para acceder a los pedidos.

## 4. Estructura del proyecto

```text
src/
├── main/
│   └── java/
│       └── com/grupo5/apipedidosreactiva/
│           ├── ApiPedidosReactivaApplication.java
│           ├── controller/
│           │   └── PedidoController.java
│           ├── model/
│           │   └── Pedido.java
│           └── service/
│               └── PedidoService.java
└── test/
    └── java/
        └── com/grupo5/apipedidosreactiva/
            ├── controller/
            │   └── PedidoControllerTest.java
            └── service/
                └── PedidoServiceTest.java
```

## 5. Endpoints disponibles

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/api/pedidos` | Obtener todos los pedidos |
| GET | `/api/pedidos/aprobados` | Obtener pedidos aprobados con total mayor o igual a 100 |
| GET | `/api/pedidos/{id}` | Buscar un pedido por ID |
| GET | `/api/pedidos/clientes` | Obtener nombres únicos y ordenados de clientes |
| GET | `/api/pedidos/mensaje` | Obtener mensaje de estado |
| GET | `/api/pedidos/eventos` | Transmitir pedidos mediante SSE |

## 6. Programación reactiva

La aplicación utiliza Project Reactor mediante:

- **Mono:** representa un resultado asíncrono de cero o un elemento.
- **Flux:** representa un flujo asíncrono de cero o varios elementos.
- **filter():** permite filtrar pedidos según condiciones.
- **delayElements():** introduce un intervalo entre los eventos enviados mediante SSE.

También se utiliza programación funcional mediante Predicate, Function, Consumer y Supplier, además de Java Streams para transformar, ordenar y eliminar elementos duplicados.

## 7. Pruebas automatizadas

Se implementaron pruebas utilizando JUnit 5, StepVerifier y WebTestClient.

Las pruebas verifican:

- Obtención de todos los pedidos.
- Filtrado de pedidos aprobados.
- Exclusión de pedidos pendientes.
- Obtención de clientes únicos y ordenados.
- Búsqueda de pedidos inexistentes.
- Respuesta HTTP 200 del endpoint de pedidos aprobados.
- Respuesta HTTP 404 cuando no existe un pedido.

## 8. Ejecución del proyecto

Para ejecutar la aplicación desde Maven:

```bash
mvn spring-boot:run
```

La API esta disponible en:

```text
http://localhost:8080
```

Para ejecutar las pruebas automatizadas:

```bash
mvn test
```

## 9. Resultados

La ejecución de las pruebas automatizadas mediante Maven finalizó correctamente:

- Pruebas ejecutadas: 8.
- Pruebas fallidas: 0.
- Errores: 0.
- Resultado: BUILD SUCCESS.

Los endpoints fueron probados localmente y respondieron según el comportamiento esperado.

## 10. Autor

Francisco Javier Salazar Valverde
