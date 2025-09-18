package com.micro.inventoryservice.repository

import com.micro.inventoryservice.model.Inventory
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.data.mongodb.repository.ReactiveMongoRepository
import reactor.core.publisher.Flux
import kotlin.collections.List

interface InventoryRepository : ReactiveMongoRepository<Inventory, String> {

    fun findBySkuCodeIn(skuCode: Flux<String>): Flux<Inventory>

}