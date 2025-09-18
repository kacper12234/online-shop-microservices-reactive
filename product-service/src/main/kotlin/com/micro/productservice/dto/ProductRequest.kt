package com.micro.productservice.dto

import com.micro.productservice.model.Product

class ProductRequest(
    val name: String,
    val price: Double,
    val description: String
)

fun ProductRequest.toEntity() = Product(name = name, price = price, description = description)