package pe.seek.reto.jrojas.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import pe.seek.reto.jrojas.config.exception.BusinessException;
import pe.seek.reto.jrojas.dto.ClienteDto;
import pe.seek.reto.jrojas.dto.request.CrearClienteDto;
import pe.seek.reto.jrojas.dto.response.ResponseApi;
import pe.seek.reto.jrojas.service.ClienteService;

@Tag(name = "cliente-controller", description = "Controlador que controla operaciones de clientes")
@RestController
@RequestMapping("/api/cliente")
public class ClienteController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	@Autowired
	private ClienteService clienteService; 
	
	@GetMapping("all")
	public ResponseEntity<ResponseApi<List<ClienteDto>>> finAll() throws BusinessException {
		String methodName ="ClienteController.crear ";
        logger.debug(methodName + "Init");
        
		List<ClienteDto> listDto = this.clienteService.getAll();
		
        ResponseApi<List<ClienteDto>> responseApi = new ResponseApi<List<ClienteDto>>();
        responseApi.setCode(HttpStatus.OK.value());
        responseApi.setMessage("datos obtenidos con exito");
        responseApi.setData(listDto);
        
        logger.debug(methodName + "End");         
		return ResponseEntity.ok(responseApi);
	}
	
	@PostMapping
	public ResponseEntity<ResponseApi<ClienteDto>> crear(@Validated @RequestBody CrearClienteDto input) throws BusinessException {
	   	String methodName ="ClienteController.crear ";
        logger.debug(methodName + "Init");        
        
		ClienteDto clienteDto = this.clienteService.crear(input);
		
        ResponseApi<ClienteDto> responseApi = new ResponseApi<ClienteDto>();
        responseApi.setCode(HttpStatus.OK.value());
        responseApi.setMessage("usuario creado con éxito");
        responseApi.setData(clienteDto);
        
        logger.debug(methodName + "End");         
		return ResponseEntity.ok(responseApi);
	}
	
}
