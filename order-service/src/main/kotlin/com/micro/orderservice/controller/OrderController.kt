package com.micro.orderservice.controller

import com.micro.orderservice.dto.OrderRequest
import com.micro.orderservice.service.OrderService
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.time.Duration

@RestController
@RequestMapping("/api/order")
class OrderController(private val orderService: OrderService) {

    @PostMapping
    //@ResponseStatus(HttpStatus.CREATED)
    fun addOrder(@RequestBody orderRequest: OrderRequest): Mono<ResponseEntity<String>> {
        return orderService.placeOrder(orderRequest)
    }
}