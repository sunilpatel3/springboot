package com.javaexpress.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.PaymentRequestDTO;
import com.javaexpress.dto.PaymentResponseDTO;
import com.javaexpress.dto.UserDto;
import com.javaexpress.feignclients.UserFeignClient;
import com.javaexpress.models.Payment;
import com.javaexpress.repository.PaymentRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private UserFeignClient userFeignClient;

	@Override
	public PaymentResponseDTO processPayment(PaymentRequestDTO request) {
		// TODO : Assingment for order communcation
		UserDto userDto = userFeignClient.fetchUser(request.getUserId().intValue());
		
		if(userDto == null) {
			throw new RuntimeException("User Not Found in Db");
		}
		
		Payment payment = new Payment();
		BeanUtils.copyProperties(request, payment);
		payment.setStatus("SUCCESS");
		
		paymentRepository.save(payment);
		
		
		return mapToDto(payment,userDto);
	}

	private PaymentResponseDTO mapToDto(Payment payment,UserDto userDto) {
		PaymentResponseDTO response = new PaymentResponseDTO();
		BeanUtils.copyProperties(payment, response);
		response.setPaymentId(payment.getId());
		response.setUserDto(userDto);
		return response;
	}
	
	
}
