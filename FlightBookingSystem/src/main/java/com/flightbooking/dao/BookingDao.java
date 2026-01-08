package com.flightbooking.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;
import com.flightbooking.repository.BookingRepository;

@Repository
public class BookingDao {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	
	
	public Booking saveBooking(Booking booking) {
		return bookingRepository.save(booking);
	}
	
	public List<Booking> getAllBooking(){
		return bookingRepository.findAll();
	}
	
	public Optional<Booking> getBookingById(Integer id) {
		return bookingRepository.findById(id);
	}
	
	public List<Booking> getBookingByDate(LocalDate date){
		return bookingRepository.getBookingByDate(date);
	}
	
	public List<Booking> getBookingByFlightId(Integer id){
		return bookingRepository.getBookingByFlightId(id);
	}
	
	public List<Booking> getBookingByStatus(Status status){
		return bookingRepository.findByStatus(status);
	}
	
	public List<Passenger> getPassengerByBookingId(Integer id){
		return bookingRepository.getPassengerByBookinId(id);
	}
	
	public List<Payment> getPaymentByBookingId(Integer id){
		return bookingRepository.getPaymentByBookinId(id);
	}
	
	public void deleteBooking(Booking booking) {
		bookingRepository.delete(booking);
		
		return;
	}
	
	public Page<Booking> getBookingByPageAndSort(Integer pageNumber,Integer pageSize,String field){
		return bookingRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
	}
	
	
}
