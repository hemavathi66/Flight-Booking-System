package com.flightbooking.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	
	@Query("select b from Booking b where b.flight.id=:id")
	List<Booking> getBookingByFlightId(Integer id);
	
	
	@Query("select b from Booking b where FUNCTION('date', b.flight.departureTime) =:date")
	List<Booking> getBookingByDate(LocalDate date);
	
	List<Booking> findByStatus(Status status);
	
	@Query("select b.passengers from Booking b where b.id = :id")
	List<Passenger> getPassengerByBookinId(Integer id);
	
	@Query("select b.payment from Booking b where b.id = :id")
	List<Payment> getPaymentByBookinId(Integer id);
}
