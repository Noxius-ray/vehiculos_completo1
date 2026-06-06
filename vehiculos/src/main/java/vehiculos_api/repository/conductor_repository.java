package vehiculos_api.repository;

import vehiculos_api.model.conductor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

//Repositorio encargado de acceder a los datos de la entidad conductor
@Repository
public interface conductor_repository extends JpaRepository<conductor, Integer> {
    

    //Busca todos los conductores según su estado
    List<conductor> findByEstadoConductor(String estadoConductor);
    
    conductor findByVehiculoIdAndPersonaId(Integer vehiculoId, Integer personaId);
    @Modifying
    @Query(value = "UPDATE conductor SET estado_conductor = :estado " +
                   "WHERE estado_conductor != :estado " +
                   "AND persona_id IN (SELECT id FROM persona WHERE fecha_vigencia_licencia < :hoy)", 
           nativeQuery = true)
    int actualizarEstadoConductoresVencidos(@Param("hoy") LocalDate hoy, @Param("estado") String estado);
}