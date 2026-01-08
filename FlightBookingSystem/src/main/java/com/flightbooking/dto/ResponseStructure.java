package com.flightbooking.dto;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private Integer httpStatus;
	private String message;
	private T data;
	

}
