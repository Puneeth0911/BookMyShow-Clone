package com.alpha.theaterService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.alpha.theaterService.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(TheaterNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleTheaterNotFoundException(TheaterNotFoundException e) {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Theater ID not found");
		rs.setData(e.getMessage());
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(MovieNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleMovieNotFound(MovieNotFoundException ex) {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage(ex.getMessage());
		rs.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(ShowNotFoundException.class)
	public ResponseEntity<String> handleShowNotFound(ShowNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ResponseStructure<String>> handleIllegalArgument(IllegalArgumentException ex) {
		ResponseStructure<String> rs = new ResponseStructure<>();
		rs.setStatuscode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage(ex.getMessage());
		rs.setData(null);
		return new ResponseEntity<>(rs, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseStructure<HashMap<String, List<String>>> handleMethodArgumentNotValidException(
			MethodArgumentNotValidException ex) {
		ResponseStructure<HashMap<String, List<String>>> responsestructure = new ResponseStructure<HashMap<String, List<String>>>();
		responsestructure.setStatuscode(HttpStatus.BAD_REQUEST.value());
		responsestructure.setMessage("Data validation failed, Error count: " + ex.getErrorCount());
		HashMap<String, List<String>> map = new HashMap<String, List<String>>();
		List<ObjectError> objectErrors = ex.getAllErrors();
		for (ObjectError objectError : objectErrors) {
			FieldError fieldError = (FieldError) objectError;
			map.computeIfAbsent(fieldError.getField(), key -> new ArrayList<>()).add(objectError.getDefaultMessage());
		}
		responsestructure.setData(map);
		return responsestructure;
	}
}