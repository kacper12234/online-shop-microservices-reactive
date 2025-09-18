package com.micro.orderservice.model

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table

@Table
class OrderLineItem(
    @Id var id : Long? = null,
    val skuCode: String,
    val price: Double,
    val quantity: Int,
    @Column("order_id") var orderId: Long? = null
)
