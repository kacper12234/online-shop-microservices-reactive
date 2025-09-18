package com.micro.productservice.dto

import com.micro.productservice.model.Product

class ProductResponse(val id: String, val name: String, val price: Double, val description: String)

fun Product.toResponse() = ProductResponse(id!!, name, price, description)