package vehiculos_api.repository;

import vehiculos_api.model.Vehi_Docu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

//Repositorio encargado de acceder a los datos de la entidad Vehi_Docu
@Repository
public interface Vehi_Docu_repository extends JpaRepository<Vehi_Docu, Long> {
    List<Vehi_Docu> findByEstado(String estado);
    List<Vehi_Docu> findByDocumentoId(Long documentoId);
    @Modifying
    @Query("UPDATE Vehi_Docu d SET d.estado = :estado WHERE d.fechaVencimiento < :hoy AND d.estado != :estado")
    int actualizarDocumentosVencidos(@Param("hoy") java.time.LocalDate hoy, @Param("estado") String estado);
}