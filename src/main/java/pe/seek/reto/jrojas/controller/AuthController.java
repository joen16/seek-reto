package pe.seek.reto.jrojas.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

@Tag(name = "auth-controller", description = "Controlador que maneja operacioens de seguridad")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ResponseApi<LoginResponseDto>> login(@RequestBody LoginDto loginUserDto) throws BusinessException {
    	String methodName ="AuthController.authenticate ";
        logger.debug(methodName + "Init");         
        LoginResponseDto loginResponse = authService.login(loginUserDto);
        
        ResponseApi<LoginResponseDto> responseApi = new ResponseApi<LoginResponseDto>();
        responseApi.setCode(HttpStatus.OK.value());
        responseApi.setMessage("login exitoso");
        responseApi.setData(loginResponse);

        logger.debug(methodName + "End");
        return ResponseEntity.ok(responseApi);
    }
    
}
