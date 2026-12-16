package com.grupo5.apipedidosreactiva.controller;

import com.grupo5.apipedidosreactiva.model.Pedido;
import com.grupo5.apipedidosreactiva.service.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    // Inyección por constructor
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // GET: Obtener todos los pedidos
    @GetMapping
    public Flux<Pedido> obtenerTodos() {
        return pedidoService.obtenerTodos();
    }

    // GET: Obtener pedidos aprobados
    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return pedidoService.obtenerAprobados();
    }

    // GET: Obtener un pedido por ID
    @GetMapping("/{id}")
    public Mono<Pedido> obtenerPorId(@PathVariable Long id) {
        return pedidoService.obtenerPorId(id)
                .switchIfEmpty(Mono.error(
                        new org.springframework.web.server.ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Pedido no encontrado"
                        )
                ));
    }

    // GET: Obtener nombres únicos de clientes
    @GetMapping("/clientes")
    public List<String> obtenerClientes() {
        return pedidoService.obtenerClientesUnicosOrdenados();
    }

    // GET: Mostrar mensaje de estado
    @GetMapping("/mensaje")
    public Mono<String> obtenerMensaje() {
        return Mono.just(pedidoService.obtenerMensajeEstado());
    }

    // GET: Enviar eventos mediante Server-Sent Events (SSE)
    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Pedido> obtenerEventos() {
        return pedidoService.obtenerTodos()
                .take(5)
                .delayElements(Duration.ofSeconds(1));
    }
}
