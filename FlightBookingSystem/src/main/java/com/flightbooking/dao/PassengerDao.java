package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Passenger;
import com.flightbooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	@Autowired
	private PassengerRepository passengerRepository;
	
	public Passenger savePassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> getAllPassenger(){
		return passengerRepository.findAll();
	}
	
	public Optional<Passenger> getPassengerById(Integer id) {
		return passengerRepository.findById(id);
	}
	
	public List<Passenger> getPassengerByContactNumber(Long contactNumber){
		return passengerRepository.findByContactNumber(contactNumber);
	}
	
	public Page<Passenger> getPassengerByPageAndSort(Integer pageNumber,Integer pageSize,String field){
		return passengerRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));
	}
}
