package com.micro.inventoryservice.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document
class Inventory(
    @Id val skuCode: String,
    val quantity: Int
)