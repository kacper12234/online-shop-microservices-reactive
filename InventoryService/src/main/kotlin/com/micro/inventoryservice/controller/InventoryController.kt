package com.micro.inventoryservice.controller

import com.micro.inventoryservice.dto.InventoryOrderRequest
import com.micro.inventoryservice.dto.InventoryRequest
import com.micro.inventoryservice.service.InventoryService
import org.springframework.context.annotation.Bean
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.converter.BufferedImageHttpMessageConverter
import org.springframework.http.converter.HttpMessageConverter
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.awt.image.BufferedImage


@RestController
@RequestMapping("/api/inventory")
class InventoryController(private val inventoryService: InventoryService) {

    @PutMapping
    fun productInStock(@RequestBody request: InventoryOrderRequest) : Mono<List<String>> {
        return inventoryService.updateIfInStock(Flux.fromIterable(request.orders))
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun updateStock(@RequestBody request : InventoryRequest): Mono<Void>{
        return inventoryService.updateStock(request)
    }

    @GetMapping("barcode/{code}", produces = [MediaType.IMAGE_PNG_VALUE])
    fun generateBarcode(@PathVariable code : String): Mono<ByteArray> {
        return inventoryService.generateBarCode(code)
    }

    @Bean
    fun createImageHttpMessageConverter(): HttpMessageConverter<BufferedImage?>? {
        return BufferedImageHttpMessageConverter()
    }
}