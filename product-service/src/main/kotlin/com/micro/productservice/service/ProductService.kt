package com.micro.productservice.service

import com.micro.productservice.dto.*
import com.micro.productservice.model.Product
import com.micro.productservice.repository.ProductRepository
import org.slf4j.LoggerFactory
import org.springframework.core.io.buffer.DataBufferUtils
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.http.codec.multipart.FilePart
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.server.ResponseStatusException
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.netty.http.client.HttpClient
import reactor.netty.resources.ConnectionProvider
import java.time.Duration

@Service
class ProductService(
    private val productRepository: ProductRepository, private val webClientBuilder: WebClient.Builder
) {

    private val log = LoggerFactory.getLogger(this::class.java)

    fun addProduct(productRequest: Mono<ProductRequest>): Mono<Void> {
        val products = productRequest.map { it.toEntity() }
        return products.map { productRepository.save(it) }.then(Mono.empty())
    }

    fun getProduct(id : String): Mono<ProductResponse> {
        return productRepository.findById()
    }

    fun updateProductStock(request: InventoryDto): Mono<Void> {
        return productRepository.existsById(request.skuCode)
            .flatMap { exists ->
                if (exists) {
                    WebClient.create()
                        .post()
                        .uri("http://inventory-service/api/inventory")
                        .body(Mono.just(request), InventoryDto::class.java)
                        .retrieve()
                        .bodyToMono(Void::class.java)
                } else {
                    Mono.empty()
                }
            }
    }

    /*fun importProducts(csv: Mono<FilePart>): Flux<ProductResponse> {
        return DataBufferUtils.join(csv.flatMapMany { it.content() })
            .flatMapMany { Flux.fromStream(it.asInputStream().bufferedReader().lines().skip(1)) }
            .map { it.split(",") }
            .map { Product(name = it[0], price = it[1].toDouble(), description = it[2]) }
            .collectList()
            .flatMapIterable { productRepository.saveAll(it) }
            .map { it.toResponse() }
    }

    fun exportProducts(): Flux<ByteArray> {
        return Flux.fromIterable(productRepository.findAll())
            .map { "${it.name},${it.price},${it.description}\n".toByteArray() }
            .startWith("name,price,description\n".toByteArray())
    }*/
}