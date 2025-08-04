package pe.seek.reto.jrojas.service;

import java.util.List;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.ClienteDto;
import pe.seek.reto.jrojas.dto.request.CrearClienteDto;

public interface ClienteService {
	ClienteDto crear(CrearClienteDto input) throws BusinessException;

	List<ClienteDto> getAll() throws BusinessException;
}
