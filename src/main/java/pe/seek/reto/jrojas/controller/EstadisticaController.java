package pe.seek.reto.jrojas.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.EstadisticaDto;
import pe.seek.reto.jrojas.dto.response.ResponseApi;
import pe.seek.reto.jrojas.service.EstadisticaService;

@Tag(name = "cliente-controller", description = "Controlador que disponibilida operaciones de estadisticas")
@RestController
@RequestMapping("/api/estadistica")
public class EstadisticaController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	@Autowired
	private EstadisticaService estadisticaService; 
	
	@GetMapping()
	public ResponseEntity<ResponseApi<EstadisticaDto>> get() throws BusinessException {
		String methodName ="EstadisticaController.get ";
        logger.debug(methodName + "Init");
        
        EstadisticaDto dto = this.estadisticaService.get();
		
        ResponseApi<EstadisticaDto> responseApi = new ResponseApi<EstadisticaDto>();
        responseApi.setCode(HttpStatus.OK.value());
        responseApi.setMessage("datos obtenidos con exito");
        responseApi.setData(dto);
        
        logger.debug(methodName + "End");         
		return ResponseEntity.ok(responseApi);
	}
	
	
}
