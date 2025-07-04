package com.javaexpress.service;

import com.javaexpress.dto.OrderResponseDTO;
import com.javaexpress.dto.PlaceOrderRequestDTO;

public interface OrderService {

	OrderResponseDTO placeOrder(PlaceOrderRequestDTO request);
}
