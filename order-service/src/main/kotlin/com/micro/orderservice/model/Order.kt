package com.micro.orderservice.model

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table


@Table(name = "orders")
class Order(
    @Id var id: Long? = null,
    val orderNumber: String,
)