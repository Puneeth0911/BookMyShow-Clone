package com.alpha.adminService.exception;
import com.alpha.adminService.dto.ResponseStructure;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;


public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseStructure<HashMap<String, String>> handleMethodArgumentNotValidException(
			MethodArgumentNotValidException ex) {
		ResponseStructure<HashMap<String, String>> responsestructure=new ResponseStructure<HashMap<String,String>>();
		responsestructure.setStatuscode(HttpStatus.BAD_REQUEST.value());
		responsestructure.setMessage("Data validation failed, Error count: "+ex.getErrorCount());
		HashMap<String, String> map=new HashMap<String, String>();
		List<ObjectError> objectErrors=ex.getAllErrors();
		for(ObjectError objectError:objectErrors) {
			FieldError fieldError=(FieldError)objectError;
			map.put(fieldError.getField(), objectError.getDefaultMessage());
		}
		responsestructure.setData(map);
		return responsestructure;
	}
}
