package pe.seek.reto.jrojas.config.exception;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.tomcat.util.http.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import io.jsonwebtoken.ExpiredJwtException;
import io.swagger.v3.oas.models.responses.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import pe.seek.reto.jrojas.controller.AuthController;
import pe.seek.reto.jrojas.dto.response.ResponseApi;

@RestControllerAdvice
public class GlobalExceptionHandler {
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ResponseApi<Object> handleGeneralException(Exception ex, HttpServletRequest request) {
    	logger.error(ex.getMessage());
        return error("An unexpected error occurred", 500, request.getRequestURI());
    }
	
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(NoResourceFoundException.class)
    public ResponseApi<Object> handleResourceNotFoundException(NoResourceFoundException ex, HttpServletRequest request) {
        return error("Resource not found", 404, request.getRequestURI());
    }
	
	@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
	@ExceptionHandler(ExpiredJwtException.class)
    public ResponseApi<Object> handleResourceNotFoundException(ExpiredJwtException ex, HttpServletRequest request) {
        return error("Session expired", 403, request.getRequestURI());
    }

	@ResponseStatus(value = HttpStatus.UNPROCESSABLE_ENTITY)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseApi<Object> handleResourceNotFoundException(MethodArgumentNotValidException ex, HttpServletRequest request) {
		// Collect all validation errors
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getDefaultMessage())
                .collect(Collectors.toList());
    	logger.error(ex.getMessage());
        return error(String.join(", ", errors), 422, request.getRequestURI());
    }
	
    @ResponseStatus(value = HttpStatus.UNPROCESSABLE_ENTITY)
    @ExceptionHandler(BusinessException.class)
    public ResponseApi<Object> handleResourceNotFoundException(BusinessException ex, HttpServletRequest request) {
    	logger.error(ex.getMessage());
        return error(ex.getMessage(), 422, request.getRequestURI());
    }

    
   private  static <T> ResponseApi<T> error(String message, int errorCode, String path) {
	   ResponseApi<T> response = new ResponseApi<>();
        response.setMessage(message);
        response.setCode(errorCode);
        response.setData(null);        
        return response;
    }
}