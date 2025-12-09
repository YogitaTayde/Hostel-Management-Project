package com.example.demo.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.Exception.FloorServiceException;
@Component
@ControllerAdvice
public class FloorServiceExceptionHandler {
	@ExceptionHandler( FloorServiceException.class)
 public ResponseEntity<String> floorExceptionHandler(FloorServiceException floorServiceException){
	return new ResponseEntity<String>(floorServiceException.getErrorMessage(), floorServiceException.getHttpStatus());
}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGlobalException(Exception exception) {
		return new ResponseEntity<String>(exception.getMessage(), HttpStatus.BAD_REQUEST);
	}

}
