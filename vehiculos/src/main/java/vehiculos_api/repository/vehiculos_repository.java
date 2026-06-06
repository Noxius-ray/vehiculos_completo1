package vehiculos_api.repository;
import vehiculos_api.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

//Repositorio encargado de acceder a los datos de la entidad Vehiculo
@Repository
public interface vehiculos_repository extends JpaRepository<Vehiculo, Integer> {
    Optional<Vehiculo> findByPlaca(String placa);

    List<Vehiculo> findByTipoVehiculo(String tipoVehiculo);

    List<Vehiculo> findByDocumentosAsociados_Documento_Id(Integer id);

    List<Vehiculo> findByDocumentosAsociados_Estado(String estado);
   

}
