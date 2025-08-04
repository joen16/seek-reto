package pe.seek.reto.jrojas.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import pe.seek.reto.jrojas.model.ClienteEntity;

@Repository
public interface ClienteRepository extends ListCrudRepository<ClienteEntity, Long>{
	
}
