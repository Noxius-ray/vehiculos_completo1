package vehiculos_api.repository;

import vehiculos_api.model.persona;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;



//Repositorio encargado de acceder a los datos de la entidad persona
public interface persona_repository extends JpaRepository<persona, Integer> {

    //Busca una persona según su identificación.
    Optional<persona> findByIdentificacion(Integer identificacion);

    //Consulta personalizada usando JPQL
    @Query("SELECT p.tipo_persona, COUNT(p) FROM persona p GROUP BY p.tipo_persona")
    
    List<Object[]> countTotalPersonasByTipo();
    
}