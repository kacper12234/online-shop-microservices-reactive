package com.micro.productservice.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(value = "product")
class Product(
    @Id var id: String? = null,
    val name: String,
    val price: Double,
    val description: String
)