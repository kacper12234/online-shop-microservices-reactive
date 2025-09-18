package com.micro.orderservice.repository

import com.micro.orderservice.model.OrderLineItem
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface OrderLineItemsRepository : ReactiveCrudRepository<OrderLineItem,Long>