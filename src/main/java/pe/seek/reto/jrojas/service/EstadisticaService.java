package pe.seek.reto.jrojas.service;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.EstadisticaDto;

public interface EstadisticaService {
	 EstadisticaDto get() throws BusinessException;
}
