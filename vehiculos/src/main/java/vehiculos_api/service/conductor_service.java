package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vehiculos_api.model.conductor;
import vehiculos_api.repository.conductor_repository;
import java.util.List;

//Servicio encargado de la lógica de negocio relacionada con conductores
@Service("conductor_service")
public class conductor_service {

    @Autowired
    private conductor_repository conductorRepository;

   //Busca conductores según su estado
    public List<conductor> buscarPorEstado(String estado) {
        return conductorRepository.findByEstadoConductor(estado);
    }


    //Guarda una nueva asociación entre conductor y vehículo
    public conductor guardar(conductor nuevaAsociacion) {

        if (nuevaAsociacion.getEstadoConductor() == null) {
            nuevaAsociacion.setEstadoConductor("EA");
        }
        return conductorRepository.save(nuevaAsociacion);
    }

//Cambia el estado de un conductor usando su id.
public conductor cambiarEstadoPorId(Integer id, String nuevoEstado) {

    conductor registro = conductorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("No se encontró la asociación con ID: " + id));

    registro.setEstadoConductor(nuevoEstado);
    return conductorRepository.save(registro);
}
    public List<conductor> listarConductoresAptos() {
        return conductorRepository.findByEstadoConductor("PO");
    }

}