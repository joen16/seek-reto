package pe.seek.reto.jrojas.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDto {
	@NotEmpty(message = "username is required")
	private String username;
	@NotEmpty(message = "password is required")
	private String password;
}
