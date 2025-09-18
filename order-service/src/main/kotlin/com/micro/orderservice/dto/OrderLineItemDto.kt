package com.micro.orderservice.dto

import com.micro.orderservice.model.OrderLineItem

class OrderLineItemDto(
    val id: Long,
    val skuCode: String,
    val price: Double,
    val quantity: Int
)

fun OrderLineItemDto.toEntity(orderId: Long) = OrderLineItem(skuCode = skuCode, price = price, quantity = quantity, orderId = orderId)
fun OrderLineItem.toDto() = OrderLineItemDto(id!!,skuCode,price,quantity)
fun OrderLineItemDto.toInventoryRequest() = InventoryRequest(skuCode,quantity)