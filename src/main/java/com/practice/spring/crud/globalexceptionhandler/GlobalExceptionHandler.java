package com.practice.spring.crud.globalexceptionhandler;

import java.time.LocalDateTime;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.practice.spring.crud.dto.ApiError;
import com.practice.spring.crud.exceptions.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex) {

		ApiError apiError = new ApiError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setHttpStatusCode(HttpStatus.NOT_FOUND.value());
		apiError.setMessage(ex.getMessage());
		apiError.setError("Not Found");

		return new ResponseEntity<ApiError>(apiError, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleBadRequest(IllegalArgumentException ex) {

		ApiError apiError = new ApiError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setHttpStatusCode(HttpStatus.BAD_REQUEST.value());
		apiError.setMessage(ex.getMessage());
		apiError.setError("Bad Request");

		return new ResponseEntity<ApiError>(apiError, HttpStatus.BAD_REQUEST);

	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleBadMathodArguments(MethodArgumentNotValidException ex) {
		ApiError apiError = new ApiError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setHttpStatusCode(HttpStatus.BAD_REQUEST.value());
		apiError.setMessage(ex.getMessage());
		return new ResponseEntity<ApiError>(apiError, HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiError> handleTypeMismatchArguments(MethodArgumentTypeMismatchException ex) {
		ApiError apiError = new ApiError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setHttpStatusCode(HttpStatus.BAD_REQUEST.value());
		apiError.setMessage(ex.getMessage());
		return new ResponseEntity<ApiError>(apiError, HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler({OptimisticLockingFailureException.class, ObjectOptimisticLockingFailureException.class})
	public ResponseEntity<ApiError> handleOptimisticLockException(Exception ex) {
		ApiError apiError = new ApiError();
		apiError.setMessage(ex.getMessage());
		return new ResponseEntity(apiError, HttpStatus.CONFLICT);
		
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleServerError(Exception ex) {

		ApiError apiError = new ApiError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setHttpStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		apiError.setMessage(ex.getMessage());
		apiError.setError("Internal Server Error");

		return new ResponseEntity<ApiError>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);

	}
	
	

}
