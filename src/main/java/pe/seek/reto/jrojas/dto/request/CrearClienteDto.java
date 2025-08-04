package pe.seek.reto.jrojas.dto.request;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CrearClienteDto {
	@NotEmpty(message = "nombre is required")

	private String nombre;
	@NotEmpty(message = "apellido is required")
	private String apellido;
	@Min(value = 0, message = "edad valor minimo 0")
	@Max(value = 100, message = "edad valor maximo 100")
	private int edad;
	@NotNull(message = "fechaNacimiento is required")
	@PastOrPresent(message = "fechaNacimiento must be in the past or present")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private Date fechaNacimiento;
}
