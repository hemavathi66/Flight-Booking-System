package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Flight;
import com.flightbooking.exception.FlightNotFoundException;
import com.flightbooking.exception.IdNotFoundException;

@Service
public class FlightService {
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> saveFlight(Flight flight){
		ResponseStructure<Flight> responseStructure = new ResponseStructure<Flight>();
		responseStructure.setHttpStatus(HttpStatus.CREATED.value());
		responseStructure.setMessage("Flight data inserted successful");
		responseStructure.setData(flightDao.saveFlight(flight));
		return new ResponseEntity<ResponseStructure<Flight>>(responseStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlight(){
		ResponseStructure<List<Flight>> responseStructure = new ResponseStructure<List<Flight>>();
		List<Flight> flights = flightDao.getAllFlights();
		if(!flights.isEmpty()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Fight data getting");
			responseStructure.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new FlightNotFoundException("No Fight is found");
		}
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id){
		ResponseStructure<Flight> responseStructure = new ResponseStructure<Flight>();
		Optional<Flight> opt = flightDao.getFlightById(id);
		if(opt.isPresent()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Flight data is fetched");
			responseStructure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Flight>>(responseStructure,HttpStatus.OK);
		}else {
			throw new FlightNotFoundException("Flight not Found For this Id");
		}		
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(String source,String destination){
		ResponseStructure<List<Flight>> responseStructure = new ResponseStructure<List<Flight>>();
		List<Flight> flights = flightDao.getFlightBySourceAndDestination(source, destination);
		if(!flights.isEmpty()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Flight data is fetched on source and destination");
			responseStructure.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new FlightNotFoundException("No flight is there for this route");
		}
	}
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(String airline){
		ResponseStructure<List<Flight>> responseStructure = new ResponseStructure<List<Flight>>();
		List<Flight> flights = flightDao.getFlightByAirline(airline);
		if(!flights.isEmpty()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Flights data is fetched on airline");
			responseStructure.setData(flights);
			return new ResponseEntity<ResponseStructure<List<Flight>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new FlightNotFoundException("No flight is there for this airline");
		}
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight){
		if(flight.getId()==null) {
			throw new IdNotFoundException("Id is not found since you must have to pass the Id");
		}else {
			Optional<Flight> opt = flightDao.getFlightById(flight.getId());
			if(opt.isPresent()) {
				ResponseStructure<Flight> responseStructure = new ResponseStructure<Flight>();
				responseStructure.setHttpStatus(HttpStatus.CREATED.value());
				responseStructure.setMessage("Flight record updated Successfully");
				responseStructure.setData(opt.get());
				return new ResponseEntity<ResponseStructure<Flight>>(responseStructure,HttpStatus.CREATED);
			}else {
				throw new IdNotFoundException("Flight is not availble for the Id");
			}
		}
		
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id){
		ResponseStructure<String> responseStructure = new ResponseStructure<String>();
		Optional<Flight> opt = flightDao.getFlightById(id);
		if(opt.isPresent()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Success");
			responseStructure.setData("Data deleted successfully");
			flightDao.deleteFlight(opt.get());
			return new ResponseEntity<ResponseStructure<String>>(responseStructure,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("Id is not available in the database");
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightByPageAndSort(Integer pageNumber,Integer pageSize,String sort){
		ResponseStructure<Page<Flight>> responseStructure = new ResponseStructure<Page<Flight>>();
		Page<Flight> flights = flightDao.getByPageAndSort(pageNumber, pageSize, sort);
		if(!flights.isEmpty()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Flight details fetching successfully");
			responseStructure.setData(flights);
			return new ResponseEntity<ResponseStructure<Page<Flight>>>(responseStructure,HttpStatus.OK);
		}else {
			throw new FlightNotFoundException("Flight is not present");
		}
	}
}
