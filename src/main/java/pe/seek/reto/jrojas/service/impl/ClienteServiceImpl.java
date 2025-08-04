package pe.seek.reto.jrojas.service.impl;

import java.util.Date;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.ClienteDto;
import pe.seek.reto.jrojas.dto.EstadisticaDto;
import pe.seek.reto.jrojas.dto.request.CrearClienteDto;
import pe.seek.reto.jrojas.model.ClienteEntity;
import pe.seek.reto.jrojas.model.EstadisticaEntity;
import pe.seek.reto.jrojas.repository.ClienteRepository;
import pe.seek.reto.jrojas.repository.EstadisticaRepository;
import pe.seek.reto.jrojas.service.ClienteService;
import pe.seek.reto.jrojas.service.EstadisticaService;

@Service
public class ClienteServiceImpl implements ClienteService {
	
	private static final Logger logger = LogManager.getLogger(ClienteServiceImpl.class);
	
	private ModelMapper modelMapper;
	   
	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private EstadisticaRepository estadisticaRepository;
	
	@Autowired
	private EstadisticaService estadisticaService;
	
	/*
	 * Permite crear un nuevo cliente
	 */
	@Transactional
	public ClienteDto crear(CrearClienteDto input) throws BusinessException {
		String methodName ="ClienteService.authenticate ";
        logger.debug(methodName + "Init");
        
        // guardamos cliente
        this.modelMapper= new ModelMapper(); 
        ClienteEntity userEntity = this.modelMapper.map(input, ClienteEntity.class);
        ClienteEntity newClienteEntity = clienteRepository.save(userEntity);
        ClienteDto cleinteDto = this.modelMapper.map(newClienteEntity, ClienteDto.class);
        

        EstadisticaEntity newEstadistica = new EstadisticaEntity();
        // calculamos estadistica        
        OptionalDouble avgEdad = clienteRepository.findAll().stream()
                .mapToDouble(ClienteEntity::getEdad)
                .average();
        List<ClienteEntity> listCliente =  clienteRepository.findAll();
        
        if(avgEdad.isPresent()) {
        	newEstadistica.setPromedioEdad((int)avgEdad.getAsDouble());
        } else {
        	newEstadistica.setPromedioEdad(0);
        }
        
        newEstadistica.setDesviacionEdad(calcularDesviacionEstandar(listCliente));
        newEstadistica.setFechaRegistro(new Date());
        
        estadisticaRepository.save(newEstadistica);
        
		logger.debug(methodName + "End");
        return cleinteDto;
	}
	
	/*
	 * Permite obtener todos los clientes
	 */
	public List<ClienteDto> getAll() throws BusinessException {
		String methodName ="ClienteService.getAll ";
        logger.debug(methodName + "Init");
        
        this.modelMapper= new ModelMapper();
        List<ClienteEntity> listEntity = clienteRepository.findAll();
        EstadisticaDto estadisticaDto = estadisticaService.get();
        
        List<ClienteDto> listDto = listEntity
        		  .stream()
        		  .map(user ->  {
        			  ClienteDto dto = modelMapper.map(user, ClienteDto.class);
        			  dto.setEsperanzaVida(estadisticaDto.getPromedioEdad());
        			  return dto;
        		  })
        		  .collect(Collectors.toList());
        
		logger.debug(methodName + "End");
        return listDto;
	}
	
	/*
	 * permite calcular desviacion estandar
	 */
	private  double calcularDesviacionEstandar(List<ClienteEntity> personas) {
        int n = personas.size();
        if (n <= 1) return 0.0;

        // Calcular media
        double suma = 0;
        for (ClienteEntity p : personas) {
            suma += p.getEdad();
        }
        double media = suma / n;

        // Calcular la suma de los cuadrados de las diferencias
        double sumaDiferenciasCuadrado = 0;
        for (ClienteEntity p : personas) {
            double diferencia = p.getEdad() - media;
            sumaDiferenciasCuadrado += Math.pow(diferencia, 2);
        }

        // Desviación estándar muestral
        return Math.sqrt(sumaDiferenciasCuadrado / (n - 1));
    }
}
