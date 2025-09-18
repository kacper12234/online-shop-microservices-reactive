package com.micro.inventoryservice.service

import com.micro.inventoryservice.dto.InventoryRequest
import com.micro.inventoryservice.model.Inventory
import com.micro.inventoryservice.repository.InventoryRepository
import com.micro.inventoryservice.util.ZxingBarcodeGenerator
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

@Service
class InventoryService(private val inventoryRepository: InventoryRepository) {

    @Transactional(readOnly = true)
    fun updateIfInStock(orders: Flux<InventoryRequest>): Mono<List<String>> {
        val stocksAfterOrder =
            inventoryRepository.findBySkuCodeIn(orders.map { it.skuCode }).collectMap({ it.skuCode }) { it.quantity }
                .flatMapMany { stockMap ->
                    orders.map {
                        Inventory(it.skuCode, stockMap.getOrDefault(it.skuCode, 0) - it.quantity)
                    }
                }
        return stocksAfterOrder.filter { it.quantity < 0 }.map { it.skuCode }.switchIfEmpty(
            inventoryRepository.saveAll(stocksAfterOrder).then(Mono.empty())
        ).collectList()
    }

    fun updateStock(request: InventoryRequest): Mono<Void> {
        return inventoryRepository.save(Inventory(request.skuCode, request.quantity)).then()
    }

    fun generateBarCode(code: String): Mono<ByteArray> {
        return ZxingBarcodeGenerator.generateBarCode(code)
    }
}