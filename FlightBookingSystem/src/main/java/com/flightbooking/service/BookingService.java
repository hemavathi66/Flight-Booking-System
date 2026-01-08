package com.flightbooking.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.BookingDao;
import com.flightbooking.dao.FlightDao;
import com.flightbooking.dto.ResponseStructure;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;
import com.flightbooking.entity.Payment;
import com.flightbooking.enums.Status;
import com.flightbooking.exception.BookingNotFoundException;
import com.flightbooking.exception.FlightNotFoundException;
import com.flightbooking.exception.IdNotFoundException;

@Service
public class BookingService {
	@Autowired
	private BookingDao bookingDao;
	@Autowired
	private FlightDao flightDao;

	public ResponseEntity<ResponseStructure<Booking>> saveBooking(Booking booking) {
		if (booking.getFlight().getId() == null) {
			throw new FlightNotFoundException("You must have to select Flight");
		}
		Optional<Flight> opt = flightDao.getFlightById(booking.getFlight().getId());
		if (opt.isPresent() && booking.getPassengers().size()>0 && booking.getPayment()!=null) {
			ResponseStructure<Booking> responseStructure = new ResponseStructure<Booking>();
			for (Passenger p : booking.getPassengers()) {
				p.setBooking(booking);
			}
			Payment pay = booking.getPayment();
			pay.setBooking(booking);
			pay.setAmount(opt.get().getPrice() * booking.getPassengers().size());
			booking.setFlight(opt.get());
			responseStructure.setHttpStatus(HttpStatus.CREATED.value());
			responseStructure.setMessage("Booking data inserted successfully");
			responseStructure.setData(bookingDao.saveBooking(booking));
			return new ResponseEntity<ResponseStructure<Booking>>(responseStructure, HttpStatus.CREATED);
		} else {
			throw new IdNotFoundException("Flight is not Present");
		}

	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBooking() {
		ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<List<Booking>>();
		List<Booking> bookings = bookingDao.getAllBooking();
		if (!bookings.isEmpty()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("All booking Record Fetched");
			responseStructure.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("No record found");
		}
	}

	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id) {
		ResponseStructure<Booking> responseStructure = new ResponseStructure<Booking>();
		Optional<Booking> opt = bookingDao.getBookingById(id);
		if (opt.isPresent()) {
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Record is feched for the Id");
			responseStructure.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Booking>>(responseStructure, HttpStatus.OK);

		} else {
			throw new IdNotFoundException("Record is not there for Id");

		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer id) {
		List<Booking> bookings = bookingDao.getBookingByFlightId(id);
		if (!bookings.isEmpty()) {
			ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<List<Booking>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Getting Booking details");
			responseStructure.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("Booking details is not there");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDate date) {
		List<Booking> bookings = bookingDao.getBookingByDate(date);
		if (!bookings.isEmpty()) {
			ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<List<Booking>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Booking details is fetching");
			responseStructure.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("Booking details is not there");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(Status status) {
		List<Booking> booking = bookingDao.getBookingByStatus(status);
		if (!booking.isEmpty()) {
			ResponseStructure<List<Booking>> responseStructure = new ResponseStructure<List<Booking>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Getting passenger by Status");
			responseStructure.setData(booking);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("No record is available for the status");
		}
	}

	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByBookingId(Integer id) {
		List<Passenger> passenger = bookingDao.getPassengerByBookingId(id);
		if (!passenger.isEmpty()) {
			ResponseStructure<List<Passenger>> responseStructure = new ResponseStructure<List<Passenger>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Getting passenger by Status");
			responseStructure.setData(passenger);
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("No record is available for this Booking Id");
		}
	}

	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByBookingId(Integer id) {
		List<Payment> payment = bookingDao.getPaymentByBookingId(id);
		if (!payment.isEmpty()) {
			ResponseStructure<List<Payment>> responseStructure = new ResponseStructure<List<Payment>>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("Getting payment by Status");
			responseStructure.setData(payment);
			return new ResponseEntity<ResponseStructure<List<Payment>>>(responseStructure, HttpStatus.OK);
		} else {
			throw new BookingNotFoundException("No record is available for this Booking Id");
		}
	}

	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Booking booking) {
		if (booking.getId() == null) {
			throw new IdNotFoundException("Id must be passed");
		} else {
			Optional<Booking> opt = bookingDao.getBookingById(booking.getId());
			if (opt.isPresent()) {
				ResponseStructure<Booking> responseStructure = new ResponseStructure<Booking>();
				responseStructure.setHttpStatus(HttpStatus.CREATED.value());
				responseStructure.setMessage("Booking details updated successfully");
				Payment pay = booking.getPayment();
				pay.setAmount(opt.get().getFlight().getPrice() * booking.getPassengers().size());
				responseStructure.setData(bookingDao.saveBooking(opt.get()));
				
				return new ResponseEntity<ResponseStructure<Booking>>(responseStructure, HttpStatus.CREATED);
			} else {
				throw new IdNotFoundException("Id is not available in the database");
			}
		}
	}

	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id) {
		Optional<Booking> opt = bookingDao.getBookingById(id);
		if (opt.isPresent()) {
			ResponseStructure<String> responseStructure = new ResponseStructure<String>();
			responseStructure.setHttpStatus(HttpStatus.OK.value());
			responseStructure.setMessage("success");
			responseStructure.setData("Record deleted successfully");
			
			bookingDao.deleteBooking(opt.get());
			
			return new ResponseEntity<ResponseStructure<String>>(responseStructure, HttpStatus.OK);
		}else {
			throw new IdNotFoundException("Record is not availble for this id");
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPageAndSort(Integer pageNumber,Integer pageSize,String field){
		ResponseStructure<Page<Booking>> responseStructure = new ResponseStructure<Page<Booking>>();
		responseStructure.setHttpStatus(HttpStatus.OK.value());
		responseStructure.setMessage("Getting data in page and sort");
		responseStructure.setData(bookingDao.getBookingByPageAndSort(pageNumber, pageSize, field));
		return new ResponseEntity<ResponseStructure<Page<Booking>>>(responseStructure,HttpStatus.OK);
	}

}
