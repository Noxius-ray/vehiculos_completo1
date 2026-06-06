package vehiculos_api.repository;

import vehiculos_api.model.usuario;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;


//Repositorio encargado de acceder a los datos de la entidad usuario
public interface usuario_repository extends JpaRepository<usuario, Integer> {

    Optional<usuario> findByLogin(String login);
    
    Optional<usuario> findByApikey(String apikey);
    
    Optional<usuario> findByLoginAndApikey(String login, String apikey);
}