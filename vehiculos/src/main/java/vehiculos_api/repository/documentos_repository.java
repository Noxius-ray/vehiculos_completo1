package vehiculos_api.repository;

import vehiculos_api.model.Documento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Repositorio encargado de acceder a los datos de la entidad Documento
@Repository
public interface documentos_repository extends JpaRepository<Documento, Integer> {
}