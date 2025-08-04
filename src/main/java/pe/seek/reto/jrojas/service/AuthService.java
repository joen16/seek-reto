package pe.seek.reto.jrojas.service;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.request.LoginDto;
import pe.seek.reto.jrojas.dto.response.LoginResponseDto;

public interface AuthService {
	LoginResponseDto login(LoginDto input) throws BusinessException;
}
