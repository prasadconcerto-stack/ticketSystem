package Ticket_System.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import Ticket_System.TaskService.TaskService;

@RestControllerAdvice
public class GlobalExceptionHandler {
	 private static final Logger logger =
	            LoggerFactory.getLogger(
	            		GlobalExceptionHandler.class);
	 
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handle1(Exception e) {
		  logger.error(e.getMessage());		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}

	@ExceptionHandler(InvalidTicketOperationException.class)
	public ResponseEntity<String> handle2(Exception e) {
		  logger.error(e.getMessage());	
		return ResponseEntity.badRequest().body(e.getMessage());
	}
}
