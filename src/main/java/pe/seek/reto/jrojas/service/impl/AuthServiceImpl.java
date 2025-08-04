package pe.seek.reto.jrojas.service.impl;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.controller.AuthController;
import pe.seek.reto.jrojas.dto.UsuarioDto;
import pe.seek.reto.jrojas.dto.request.LoginDto;
import pe.seek.reto.jrojas.dto.response.LoginResponseDto;
import pe.seek.reto.jrojas.dto.response.ResponseApi;
import pe.seek.reto.jrojas.model.UsuarioEntity;
import pe.seek.reto.jrojas.repository.UsuarioRepository;
import pe.seek.reto.jrojas.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
	
	private static final Logger logger = LogManager.getLogger(AuthServiceImpl.class);
	
	@Autowired
	private JwtServiceImpl jwtService;
	
	@Autowired
	private UsuarioRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;


	/*
	 * Permite realizar autenticacion de usuario y generar token de seguridad
	 */
	public LoginResponseDto login(LoginDto input) throws BusinessException {
		String methodName ="AuthService.authenticate ";
        logger.debug(methodName + "Init");
        LoginResponseDto response = new LoginResponseDto();
        
        try {
        	authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(input.getUsername(), input.getPassword()));	
		} catch (BadCredentialsException e) {
			throw new BusinessException("Usuario no encontrado o no existe");
		}
        	
		Optional<UsuarioEntity> userEntity = userRepository.findByUsername(input.getUsername());
		if(userEntity.isPresent()) {
	        String jwtToken = jwtService.generateToken(userEntity.get());
	        response.setToken(jwtToken);
		} else {
			throw new BusinessException("Usuario no encontrado o no existe");
		}        
		logger.debug(methodName + "End");
        return response;
	}
}
