package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Flight;
import com.flightbooking.repository.FlightRepository;

@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	public Flight saveFlight(Flight flight) {
		return flightRepository.save(flight);
	}
	
	public List<Flight> getAllFlights(){
		return flightRepository.findAll();
	}
	
	public Optional<Flight> getFlightById(Integer id) {
		return flightRepository.findById(id);
	}
	
	public List<Flight> getFlightBySourceAndDestination(String source,String destination){
		return flightRepository.findBySourceAndDestination(source,destination);
	}
	
	public List<Flight> getFlightByAirline(String airline){
		return flightRepository.findByAirline(airline);
	}
	
	public void deleteFlight(Flight flight) {
		flightRepository.delete(flight);
		return;
	}
	
	public Page<Flight> getByPageAndSort(Integer pageNumber,Integer pageSize,String sort){
		return flightRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(sort)));
	}
}
