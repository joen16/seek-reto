package pe.seek.reto.jrojas.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EstadisticaDto {
	private int promedioEdad;
	private Double desviacionEdad;
	private Date fechaRegistro;
}
