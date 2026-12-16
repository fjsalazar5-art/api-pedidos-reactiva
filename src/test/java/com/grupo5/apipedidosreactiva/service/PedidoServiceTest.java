
package com.grupo5.apipedidosreactiva.service;

import com.grupo5.apipedidosreactiva.model.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private PedidoService pedidoService;

    @BeforeEach
    void setUp() {
        // Arrange: preparar el servicio antes de cada prueba
        pedidoService = new PedidoService();
    }

    // Prueba 1: Obtener todos los pedidos
    @Test
    void obtenerTodosDebeRetornarSeisPedidos() {

        // Arrange
        PedidoService servicio = pedidoService;

        // Act
        Flux<Pedido> resultado = servicio.obtenerTodos();

        // Assert
        StepVerifier.create(resultado)
                .expectNextCount(6)
                .verifyComplete();
    }

    // Prueba 2: Obtener pedidos aprobados con total >= 100
    @Test
    void obtenerAprobadosDebeRetornarCuatroPedidos() {

        // Arrange
        PedidoService servicio = pedidoService;

        // Act
        Flux<Pedido> resultado = servicio.obtenerAprobados();

        // Assert
        StepVerifier.create(resultado)
                .expectNextMatches(pedido ->
                        pedido.getEstado().equals("APROBADO")
                                && pedido.getTotal() >= 100)
                .expectNextMatches(pedido ->
                        pedido.getEstado().equals("APROBADO")
                                && pedido.getTotal() >= 100)
                .expectNextMatches(pedido ->
                        pedido.getEstado().equals("APROBADO")
                                && pedido.getTotal() >= 100)
                .expectNextMatches(pedido ->
                        pedido.getEstado().equals("APROBADO")
                                && pedido.getTotal() >= 100)
                .verifyComplete();
    }

    // Prueba 3: No debe incluir pedidos pendientes
    @Test
    void obtenerAprobadosNoDebeIncluirPendientes() {

        // Arrange
        PedidoService servicio = pedidoService;

        // Act
        Flux<Pedido> resultado = servicio.obtenerAprobados();

        // Assert
        StepVerifier.create(resultado)
                .expectNextMatches(pedido ->
                        !pedido.getEstado().equals("PENDIENTE"))
                .expectNextMatches(pedido ->
                        !pedido.getEstado().equals("PENDIENTE"))
                .expectNextMatches(pedido ->
                        !pedido.getEstado().equals("PENDIENTE"))
                .expectNextMatches(pedido ->
                        !pedido.getEstado().equals("PENDIENTE"))
                .verifyComplete();
    }

    // Prueba 4: Obtener clientes únicos y ordenados
    @Test
    void obtenerClientesUnicosDebeEstarOrdenado() {

        // Arrange
        PedidoService servicio = pedidoService;

        // Act
        List<String> clientes =
                servicio.obtenerClientesUnicosOrdenados();

        // Assert
        assertEquals(
                List.of("ANA", "CARLOS", "LUIS"),
                clientes
        );
    }

    // Prueba 5: Buscar un pedido inexistente
    @Test
    void obtenerPorIdInexistenteDebeRetornarVacio() {

        // Arrange
        PedidoService servicio = pedidoService;
        Long idInexistente = 99L;

        // Act
        Mono<Pedido> resultado =
                servicio.obtenerPorId(idInexistente);

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }
}
