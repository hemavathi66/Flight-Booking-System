package com.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;
import com.flightbooking.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> createPayment(Payment payment){
		return paymentService.savePayment(payment);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		return paymentService.getAllPayment();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id){
		return paymentService.getPaymentById(id);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable Status status){
		return paymentService.getPaymentByStatus(status);
	}
	
	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmount(@PathVariable Double amount){
		return paymentService.getPaymentByAmount(amount);
	}
	
	@GetMapping("/mode/{mode}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(@PathVariable Mode mode){
		return paymentService.getPaymentByMode(mode);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Payment>> updatePayment(@RequestBody Payment payment){
		return paymentService.updatePayment(payment);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPageAndSort(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return paymentService.getPaymentByPageAndSort(pageNumber, pageSize, field);
	}
}
