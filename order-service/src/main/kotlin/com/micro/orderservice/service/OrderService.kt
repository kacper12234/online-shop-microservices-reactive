package com.micro.orderservice.service

import com.micro.orderservice.dto.*
import com.micro.orderservice.model.Order
import com.micro.orderservice.repository.OrderLineItemsRepository
import com.micro.orderservice.repository.OrderRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.netty.http.client.HttpClient
import reactor.netty.resources.ConnectionProvider
import java.time.Duration
import java.util.*

@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val orderLineItemsRepository: OrderLineItemsRepository,
    private val webClientBuilder: WebClient.Builder
) {
    //private val log = LoggerFactory.getLogger(this::class.java)


    fun placeOrder(orderRequest: OrderRequest): Mono<ResponseEntity<String>> {
        val order = Order(
            orderNumber = UUID.randomUUID().toString(),
        )
        val inventoryRequest = InventoryOrderRequest(orderRequest.orderLineItemDto.map { it.toInventoryRequest() })
        val connectionProvider = ConnectionProvider.builder("myConnectionPool")
            .maxConnections(3000)
            .pendingAcquireMaxCount(3000)
            .build();
        val clientHttpConnector = ReactorClientHttpConnector(HttpClient.create(connectionProvider));
        return webClientBuilder.clientConnector(clientHttpConnector).build().put()
            .uri { it.host("inventory-service").path("/api/inventory").build() }
            .body(Mono.just(inventoryRequest), InventoryOrderRequest::class.java).retrieve()
            .bodyToMono(Array<String>::class.java).flatMap {
                if (it.isNotEmpty()) Mono.just(
                    ResponseEntity("Product ${it.joinToString()} is out of stock", HttpStatus.NOT_FOUND)
                )
                else orderRepository.save(order)
                    .flatMap { order -> saveOrderLineItems(order.id!!, orderRequest.orderLineItemDto) }
            }
    }

    private fun saveOrderLineItems(
        orderId: Long, orderLineItemDto: List<OrderLineItemDto>
    ): Mono<ResponseEntity<String>> {
        return orderLineItemsRepository.saveAll(Flux.fromIterable(orderLineItemDto).map { it.toEntity(orderId) })
            .then(Mono.just(ResponseEntity.status(HttpStatus.CREATED).build()))
    }

    fun delay(): Mono<Void> {
        return Mono.empty<Void>().delayElement(Duration.ofMillis(100))
    }
}