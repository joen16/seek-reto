package pe.seek.reto.jrojas.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.request.CrearClienteDto;
import pe.seek.reto.jrojas.dto.request.LoginDto;
import pe.seek.reto.jrojas.dto.response.LoginResponseDto;
import pe.seek.reto.jrojas.dto.response.ResponseApi;
import pe.seek.reto.jrojas.service.AuthService;

@Tag(name = "health-check-controller", description = "Controlador de soporte")
@RestController
@RequestMapping("/api/health-check")
public class HealthCheckController {
	
	private static final Logger logger = LoggerFactory.getLogger(HealthCheckController.class);


    @GetMapping()
    public ResponseEntity check(){
        return ResponseEntity.ok(null);
    }
    
}
