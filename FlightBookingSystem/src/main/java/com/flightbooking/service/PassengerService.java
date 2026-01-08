package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.PassengerDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Passenger;
import com.flightbooking.exception.IdNotFoundException;

@Service
public class PassengerService {
	@Autowired
	private PassengerDao passengerDao;
	
	
	public ResponseEntity<ResponseStructure<Passenger>> savePassenger(Passenger passenger){
		ResponseStructure<Passenger> responseStructure = new ResponseStructure<>();
		responseStructure.setHttpStatus(HttpStatus.CREATED.value());
		responseStructure.setMessage("Passenger data inserted successfully");
		responseStructure.setData(passengerDao.savePassenger(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(responseStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(){
		ResponseStructure<List<Passenger>> responseStructure = new ResponseStructure<List<Passenger>>();
		responseStructure.setHttpStatus(HttpStatus.OK.value());
		responseStructure.setMessage("Getting all the data");
		responseStructure.setData(passengerDao.getAllPassenger());
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(responseStructure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id){
		ResponseStructure<Passenger> responseStructure = new ResponseStructure<Passenger>();
		Optional<Passenger> opt = passengerDao.getPassengerById(id);
		if(opt.isPresent()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Getting passenger By id");
			responseStructure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Passenger>>(responseStructure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("Passenger data is not available");
		}
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger){
		ResponseStructure<Passenger> responseStructure = new ResponseStructure<Passenger>();
		if(passenger.getId()==null) {
			throw new IdNotFoundException("Id must be passed");
		}else {
			Optional<Passenger> opt = passengerDao.getPassengerById(passenger.getId());
			if(opt.isPresent()) {
				responseStructure.setHttpStatus(HttpStatus.CREATED.value());
				responseStructure.setMessage("Data updated successfully");
				responseStructure.setData(passengerDao.savePassenger(passenger));
				return new ResponseEntity<ResponseStructure<Passenger>>(responseStructure,HttpStatus.CREATED);
			}else {
				throw new IdNotFoundException("Id not found exception");
			}
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(Long contactNumber){
		ResponseStructure<List<Passenger>> responseStructure = new ResponseStructure<List<Passenger>>();
		responseStructure.setHttpStatus(HttpStatus.OK.value());
		responseStructure.setMessage("Getting All Passenger");
		responseStructure.setData(passengerDao.getPassengerByContactNumber(contactNumber));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(responseStructure,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPageAndSort(Integer pageNumber,Integer pageSize,String field){
		ResponseStructure<Page<Passenger>> responseStructure = new ResponseStructure<Page<Passenger>>();
		responseStructure.setHttpStatus(HttpStatus.OK.value());
		responseStructure.setMessage("Data is showing in Page and Sort");
		responseStructure.setData(passengerDao.getPassengerByPageAndSort(pageNumber, pageSize, field));
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(responseStructure,HttpStatus.OK);
	}
	
	
}
