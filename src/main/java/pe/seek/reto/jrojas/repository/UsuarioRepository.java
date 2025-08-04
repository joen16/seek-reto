package pe.seek.reto.jrojas.repository;

import java.util.Optional;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import pe.seek.reto.jrojas.model.UsuarioEntity;

@Repository
public interface UsuarioRepository extends ListCrudRepository<UsuarioEntity, Long>{
	 Optional<UsuarioEntity> findByUsername(String username);
}
