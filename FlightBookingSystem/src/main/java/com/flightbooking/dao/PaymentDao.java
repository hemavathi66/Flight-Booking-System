package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;
import com.flightbooking.repository.PaymentRepository;

@Repository
public class PaymentDao {
	@Autowired
	private PaymentRepository paymentRepository;
	
	public Payment savePayment(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public List<Payment> getAllPayment(){
		return paymentRepository.findAll();
	}
	
	public Optional<Payment> getPaymentById(Integer id) {
		return paymentRepository.findById(id);
	}
	
	public List<Payment> getPaymentByStatus(Status status){
		return paymentRepository.findByStatus(status);
	}
	
	public List<Payment> getPaymentByAnount(Double amount){
		return paymentRepository.findByAmountGreaterThan(amount);
	}
	
	public List<Payment> getPaymentByMode(Mode mode){
		return paymentRepository.findByMode(mode);
	}
	
	public Page<Payment> getPaymentByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field){
		return paymentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
	}
	
	public void deletePayment(Payment payment) {
		paymentRepository.delete(payment);
		return;
	}

}
