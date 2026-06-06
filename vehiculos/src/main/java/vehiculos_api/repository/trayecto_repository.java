package vehiculos_api.repository;
import java.util.List;
import java.util.Map;

import vehiculos_api.model.Trayecto;
import vehiculos_api.model.resumen_trayecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;



@Repository
public interface trayecto_repository extends JpaRepository<Trayecto, Integer> {

    List<Trayecto> findByCodigoRuta(String codigoRuta);
    @Query("SELECT t FROM Trayecto t WHERE t.latitud IS NULL OR t.longitud IS NULL OR t.latitud = 0.0 OR t.longitud = 0.0")
    List<Trayecto> findTrayectosSinCoordenadas();
    
    List<Trayecto> findByCodigoRutaOrderByOrdenParadaAsc(String codigoRuta);
    // 1. Verifica si el conductor tiene estado PO
    @Query(value = "SELECT COUNT(*) FROM conductor WHERE persona_id = :personaId AND estado_conductor = 'PO'", nativeQuery = true)
    int countConductorPO(@Param("personaId") int personaId);

    // 2. Verifica si el vehículo tiene algún documento que NO sea Habilitado
    @Query(value = "SELECT COUNT(*) FROM vehiculo_documentos WHERE vehiculo_id = :vehiculoId AND estado_documento != 'Habilitado'", nativeQuery = true)
    int countDocumentosInvalidos(@Param("vehiculoId") int vehiculoId);

   @Query("SELECT DISTINCT t.codigoRuta FROM Trayecto t WHERE t.persona.identificacion = :identificacion")
    List<String> findCodigosAgrupadosPorConductor(@Param("identificacion") String identificacion);
    @Query("SELECT DISTINCT t.codigoRuta, t.persona.identificacion FROM Trayecto t WHERE t.vehiculo.placa = :placa")
    List<Object[]> findRutasYConductoresPorPlaca(@Param("placa") String placa);

   @Query(value = "SELECT DISTINCT t.* FROM trayecto t " +
                   "LEFT JOIN vehiculo_documentos vd ON t.vehiculo_id = vd.vehiculo_id " +
                   "LEFT JOIN conductor c ON t.persona_id = c.persona_id " +
                   "WHERE vd.estado_documento = 'Vencido' OR c.estado_conductor = 'RO'", 
           nativeQuery = true)


    List<Trayecto> findTrayectosConRestricciones();

    @Modifying
    @Transactional
    @Query("UPDATE Trayecto t SET t.latitud = :lat, t.longitud = :lng WHERE t.id = :id")
    void actualizarCoordenadasDirecto(@Param("id") Integer id, @Param("lat") Double lat, @Param("lng") Double lng);




    List<resumen_trayecto> findByLatitudIsNotNullAndLongitudIsNotNull();


    
}