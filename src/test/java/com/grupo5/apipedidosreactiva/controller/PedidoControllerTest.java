package com.grupo5.apipedidosreactiva.controller;

import com.grupo5.apipedidosreactiva.service.PedidoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.reactive.server.WebTestClient;

class PedidoControllerTest {

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        webTestClient = WebTestClient
                .bindToController(new PedidoController(new PedidoService()))
                .build();
    }

    // Prueba 1: Endpoint de pedidos aprobados
    @Test
    void obtenerAprobadosDebeRetornarEstado200() {

        webTestClient.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(4);
    }

    // Prueba 2: Pedido inexistente
    @Test
    void obtenerPedidoInexistenteDebeRetornar404() {

        webTestClient.get()
                .uri("/api/pedidos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}
