package com.flightbooking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.flightbooking.dto.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(FlightNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> HandlerFNFE(FlightNotFoundException e){
		ResponseStructure<String> responseStructure = new ResponseStructure<String>();
		responseStructure.setHttpStatus(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("failure");
		responseStructure.setData(e.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> HandlerINFE(IdNotFoundException e){
		ResponseStructure<String> responseStructure = new ResponseStructure<String>();
		responseStructure.setHttpStatus(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("id not found since it does not exist");
		responseStructure.setData(e.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND); 
	}
	
	@ExceptionHandler(BookingNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> HandlerBNFE(BookingNotFoundException e){
		ResponseStructure<String> responseStructure = new ResponseStructure<String>();
		responseStructure.setHttpStatus(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("No Booking Found");
		responseStructure.setData(e.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> HandlerPNFE(PaymentNotFoundException e){
		ResponseStructure<String> responseStructure = new ResponseStructure<String>();
		responseStructure.setHttpStatus(HttpStatus.NOT_FOUND.value());
		responseStructure.setMessage("No payment Found");
		responseStructure.setData(e.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.NOT_FOUND);
	}
	
}
