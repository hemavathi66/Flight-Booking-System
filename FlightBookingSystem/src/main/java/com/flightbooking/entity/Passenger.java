package com.flightbooking.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.flightbooking.enums.Gender;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Passenger {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private Integer age;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	private String SeatNumber;
	private Long contactNumber;
	@JsonIgnore
	@JoinColumn
	@ManyToOne(cascade = CascadeType.ALL)
	private Booking booking;
	
}
