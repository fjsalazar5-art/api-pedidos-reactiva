package com.grupo5.apipedidosreactiva.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private PedidoService pedidoService;

    @BeforeEach
    void setUp() {
        pedidoService = new PedidoService();
    }

    // Prueba 1: Obtener todos los pedidos
    @Test
    void obtenerTodosDebeRetornarSeisPedidos() {

        StepVerifier.create(pedidoService.obtenerTodos())
                .expectNextCount(6)
                .verifyComplete();
    }

    // Prueba 2: Obtener pedidos aprobados con total mayor o igual a 100
    @Test
    void obtenerAprobadosDebeRetornarCuatroPedidos() {

        StepVerifier.create(pedidoService.obtenerAprobados())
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

        StepVerifier.create(pedidoService.obtenerAprobados())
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

        List<String> clientes =
                pedidoService.obtenerClientesUnicosOrdenados();

        assertEquals(
                List.of("ANA", "CARLOS", "LUIS", "MARIA", "PEDRO"),
                clientes
        );
    }

    // Prueba 5: Buscar un pedido inexistente
    @Test
    void obtenerPorIdInexistenteDebeRetornarVacio() {

        StepVerifier.create(pedidoService.obtenerPorId(99L))
                .verifyComplete();
    }
}
