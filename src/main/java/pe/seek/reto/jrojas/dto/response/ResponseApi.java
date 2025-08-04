package pe.seek.reto.jrojas.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseApi<T> {

	private int code;
	private String message;
	private T data;
	
}
