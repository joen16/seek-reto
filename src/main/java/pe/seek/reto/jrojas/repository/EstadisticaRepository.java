package pe.seek.reto.jrojas.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import pe.seek.reto.jrojas.model.EstadisticaEntity;

@Repository
public interface EstadisticaRepository extends ListCrudRepository<EstadisticaEntity, Long>{
	
}
