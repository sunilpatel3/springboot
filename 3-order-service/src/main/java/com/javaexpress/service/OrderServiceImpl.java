package com.javaexpress.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.CartItemResponseDTO;
import com.javaexpress.dto.OrderResponseDTO;
import com.javaexpress.dto.PlaceOrderRequestDTO;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exceptions.ResourceNotFoundException;
import com.javaexpress.feignclients.CartFeignClient;
import com.javaexpress.feignclients.ProductFeignClient;
import com.javaexpress.feignclients.UserFeignClient;
import com.javaexpress.repository.OrderRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private UserFeignClient userFeignClient;
	
	@Autowired
	private ProductFeignClient productFeignClient;
	
	@Autowired
	private CartFeignClient cartFeignClient;
	
	
	@Override
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO request) {
		
		UserDto userDto = validateUser(request.getUserId());
		
		if(userDto == null) {
			throw new ResourceNotFoundException("User not Found in DB");
		}
		
		List<CartItemResponseDTO> cartItems = fetchCartItems(request.getUserId());
		if(cartItems == null || cartItems.isEmpty()) {
			throw new ResourceNotFoundException("Cart is Empty");
		}
		
		BigDecimal totalPrice = calculateTotalPrice(cartItems);
		
		buildOrderItems(cartItems);
		
		
		return null;
	}


	private void buildOrderItems(List<CartItemResponseDTO> cartItems) {
		
		
	}


	private BigDecimal calculateTotalPrice(List<CartItemResponseDTO> cartItems) {
		BigDecimal total = BigDecimal.ZERO;
		
		for(CartItemResponseDTO item :cartItems) {
			ProductResponseDto product = productFeignClient.getProduct(item.getProductId());
			Integer quantity = item.getQuantity(); 
			BigDecimal individualPrice = product.getPrice().multiply(BigDecimal.valueOf(quantity));
			total = total.add(individualPrice);
		}
		return total;
		
	}


	private List<CartItemResponseDTO> fetchCartItems(Long userId) {
		return cartFeignClient.getCartByUserId(userId);
	}


	private UserDto validateUser(Long userId) {
		return userFeignClient.fetchUser(userId.intValue());
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
