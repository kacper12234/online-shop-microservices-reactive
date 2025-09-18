package com.micro.productservice.controller

import com.micro.productservice.dto.InventoryDto
import com.micro.productservice.dto.ProductRequest
import com.micro.productservice.dto.ProductResponse
import com.micro.productservice.service.ProductService
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.codec.multipart.FilePart
import org.springframework.http.server.reactive.ServerHttpResponse
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono


@RestController
@RequestMapping("/api/product")
class ProductController(private val productService: ProductService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun addProduct(@RequestBody productRequest: Flux<ProductRequest>): Mono<Void> {
        return productService.addProduct(productRequest)
    }

    @PostMapping("updateStock")
    @ResponseStatus(HttpStatus.CREATED)
    fun updateStock(@RequestBody request: InventoryDto): Mono<Void> {
        return productService.updateProductStock(request)
    }


    /*@PostMapping("import")
    @ResponseStatus(HttpStatus.CREATED)
    fun importProducts(@RequestPart("csv") csv: Mono<FilePart>): Flux<ProductResponse> {
        return productService.importProducts(csv)
    }

    @GetMapping("export")
    fun exportProducts(response: ServerHttpResponse): Mono<Void> {
        response.headers.apply {
            set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=products.csv")
            set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE)
        }
        return response.writeWith(productService.exportProducts().map { response.bufferFactory().wrap(it) })
    }*/
}