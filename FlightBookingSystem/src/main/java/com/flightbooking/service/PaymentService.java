package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.flightbooking.dao.PaymentDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Mode;
import com.flightbooking.enums.Status;
import com.flightbooking.exception.IdNotFoundException;
import com.flightbooking.exception.PaymentNotFoundException;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentDao paymentDao;
	
	public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment){
		ResponseStructure<Payment> responseStructure = new ResponseStructure<Payment>();
		responseStructure.setHttpStatus(HttpStatus.CREATED.value());
		responseStructure.setMessage("Passenger data is inserted");
		responseStructure.setData(paymentDao.savePayment(payment));
		return new ResponseEntity<ResponseStructure<Payment>>(responseStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		List<Payment> payments = paymentDao.getAllPayment();
		if(!payments.isEmpty()) {
			ResponseStructure<List<Payment>> responseStructure = new ResponseStructure<List<Payment>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Data fetched successfully");
			responseStructure.setData(payments);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new PaymentNotFoundException("Payment Data is not there");
		}
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id){
		Optional<Payment> opt = paymentDao.getPaymentById(id);
		if(opt.isPresent()) {
			ResponseStructure<Payment> responseStructure = new ResponseStructure<Payment>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Payment details loaded");
			responseStructure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Payment>>(responseStructure,HttpStatus.OK);
		}else {
			throw new PaymentNotFoundException("Payment Data is not there for the Id");
		}
	
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(Status status){
		List<Payment> payment = paymentDao.getPaymentByStatus(status);
		if(!payment.isEmpty()) {
			ResponseStructure<List<Payment>> responseStructure = new ResponseStructure<List<Payment>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Payment details are getting");
			responseStructure.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new PaymentNotFoundException("Payment data is not there for this status");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByAmount(Double amount){
		List<Payment> payment = paymentDao.getPaymentByAnount(amount);
		if(!payment.isEmpty()) {
			ResponseStructure<List<Payment>> responseStructure = new ResponseStructure<List<Payment>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Payment details are getting");
			responseStructure.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new PaymentNotFoundException("Payment data is not there for this amount");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByMode(Mode mode){
		List<Payment> payment = paymentDao.getPaymentByMode(mode);
		if(!payment.isEmpty()) {
			ResponseStructure<List<Payment>> responseStructure = new ResponseStructure<List<Payment>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Payment details are getting");
			responseStructure.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new PaymentNotFoundException("Payment data is not there for this mode");
		}
	}
	
	public ResponseEntity<ResponseStructure<Payment>> updatePayment(Payment payment){
		if(payment.getId() == null) {
			throw new IdNotFoundException("Id must be passed");
		}else {
			Optional<Payment> opt = paymentDao.getPaymentById(payment.getId());
			if(opt.isPresent()) {
				ResponseStructure<Payment> responseStructure = new ResponseStructure<Payment>();
				responseStructure.setHttpStatus(HttpStatus.OK.value());
				responseStructure.setMessage("Data updated");
				responseStructure.setData(payment);
				return new ResponseEntity<ResponseStructure<Payment>>(responseStructure,HttpStatus.OK);
			}else {
				throw new IdNotFoundException("Id is not availble in the DataBase");
			}
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPageAndSort(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		ResponseStructure<Page<Payment>> responseStructure = new ResponseStructure<Page<Payment>>();
		responseStructure.setHttpStatus(HttpStatus.OK.value());
		responseStructure.setMessage("Getting Page By Sort");
		responseStructure.setData(paymentDao.getPaymentByPaginationAndSorting(pageNumber, pageSize, field));
		return new ResponseEntity<ResponseStructure<Page<Payment>>>(responseStructure,HttpStatus.OK);
	}
	
	
	

}
