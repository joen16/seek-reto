package pe.seek.reto.jrojas.service.impl;

import java.util.Optional;
import java.util.OptionalLong;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.EstadisticaDto;
import pe.seek.reto.jrojas.model.EstadisticaEntity;
import pe.seek.reto.jrojas.repository.EstadisticaRepository;
import pe.seek.reto.jrojas.service.EstadisticaService;

@Service
public class EstadisticaServiceImpl implements EstadisticaService {
	
	private static final Logger logger = LogManager.getLogger(EstadisticaServiceImpl.class);
	
	private ModelMapper modelMapper;
	   
	@Autowired
	private EstadisticaRepository estadisticaRepository;
	
	/*
	 * Permite obtener los datos de estadistica
	 */
	public EstadisticaDto get() throws BusinessException {
		String methodName ="EstadisticaServiceImpl.get ";
        logger.debug(methodName + "Init");
        
        this.modelMapper= new ModelMapper(); 
       EstadisticaDto estadisticaDto = new EstadisticaDto();
        
        
        OptionalLong maxId = estadisticaRepository.findAll().stream()
                .mapToLong(EstadisticaEntity::getId)
                .max();
        
        if(maxId.isPresent()) {
        	Optional<EstadisticaEntity> estadisticaEtt =  estadisticaRepository.findById(maxId.getAsLong());
        	if(estadisticaEtt.isPresent()) {
        		 estadisticaDto = this.modelMapper.map(estadisticaEtt, EstadisticaDto.class);
        	}
        }       
        
		logger.debug(methodName + "End");
        return estadisticaDto;
	}
	
}
