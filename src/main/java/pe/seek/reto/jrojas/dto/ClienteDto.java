package pe.seek.reto.jrojas.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteDto {
	private String nombre;
	private String apellido;
	private int edad;
	private Date fechaNacimiento;
	private int esperanzaVida;
}
