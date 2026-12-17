
package com.grupo5.apipedidosreactiva.service;

import com.grupo5.apipedidosreactiva.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>();

    // Predicate: identifica pedidos aprobados con total >= 100
    private final Predicate<Pedido> pedidoAprobado =
            pedido -> pedido.getEstado().equalsIgnoreCase("APROBADO")
                    && pedido.getTotal() >= 100;

    // Function: convierte el nombre del cliente a mayúsculas
    private final Function<Pedido, String> obtenerClienteMayusculas =
            pedido -> pedido.getCliente().toUpperCase();

    // Consumer: muestra el resumen de cada pedido en consola
    private final Consumer<Pedido> mostrarResumen =
            pedido -> System.out.println("Pedido: " + pedido);

    // Supplier: proporciona un mensaje de estado
    private final Supplier<String> mensajeEstado =
            () -> "Consulta de pedidos realizada correctamente";

    public PedidoService() {

        pedidos.add(new Pedido(1L, "Luis", 150.0, "APROBADO"));
        pedidos.add(new Pedido(2L, "Carlos", 100.0, "APROBADO"));
        pedidos.add(new Pedido(3L, "Maria", 80.0, "PENDIENTE"));
        pedidos.add(new Pedido(4L, "Ana", 200.0, "APROBADO"));
        pedidos.add(new Pedido(5L, "Carlos", 300.0, "PENDIENTE"));
        pedidos.add(new Pedido(6L, "Ana", 120.0, "APROBADO"));
    }

    // Obtener todos los pedidos y mostrar su resumen de forma reactiva
    public Flux<Pedido> obtenerTodos() {
        return Flux.fromIterable(pedidos)
                .doOnNext(mostrarResumen);
    }

    // Obtener pedidos aprobados con total mayor o igual a 100
    public Flux<Pedido> obtenerAprobados() {
        return Flux.fromIterable(pedidos)
                .filter(pedidoAprobado);
    }

    // Buscar pedido por ID
    public Mono<Pedido> obtenerPorId(Long id) {
        return Flux.fromIterable(pedidos)
                .filter(pedido -> pedido.getId().equals(id))
                .next();
    }

    // Obtener clientes de pedidos aprobados, sin duplicados y ordenados
    public List<String> obtenerClientesUnicosOrdenados() {
        return pedidos.stream()
                .filter(pedidoAprobado)
                .map(obtenerClienteMayusculas)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    // Mostrar resumen de pedidos
    public void mostrarResumenPedidos() {
        pedidos.forEach(mostrarResumen);
    }

    // Obtener mensaje de estado
    public String obtenerMensajeEstado() {
        return mensajeEstado.get();
    }
}
