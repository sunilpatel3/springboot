package com.javaexpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.OrderResponseDTO;
import com.javaexpress.dto.PlaceOrderRequestDTO;
import com.javaexpress.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping
	public OrderResponseDTO placeOrder(@RequestBody PlaceOrderRequestDTO request) {
		log.info("OrderController placeOrder {}",request.getUserId());
		return orderService.placeOrder(request);
	}
}
