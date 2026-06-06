package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vehiculos_api.model.Vehiculo;
import vehiculos_api.model.Vehi_Docu;
import vehiculos_api.repository.vehiculos_repository;
import java.util.List;
import java.util.Optional;

//Servicio encargado de la lógica de negocio relacionada con vehículos
@Service("vehiculo_service")
public class vehiculo_service {

    @Autowired
    private vehiculos_repository vehiculoRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }

    public List<Vehiculo> buscarPorTipo(String tipo) {
        return vehiculoRepository.findByTipoVehiculo(tipo);
    }
    public List<Vehiculo> buscarPorTipoDocumento(Integer documentoId) {
        return vehiculoRepository.findByDocumentosAsociados_Documento_Id(documentoId);
    }

    public List<Vehiculo> buscarPorEstadoDocumento(String estado) {
        return vehiculoRepository.findByDocumentosAsociados_Estado(estado);
    }

    //Guarda un nuevo vehículo
    public Vehiculo guardar(Vehiculo vehiculo) {
        if (vehiculo.getDocumentosAsociados() == null || vehiculo.getDocumentosAsociados().isEmpty()) { //Verifica si el vehículo tiene documentos
            throw new RuntimeException("Error: Documentos obligatorios");
        }

        for (Vehi_Docu docuRelacion : vehiculo.getDocumentosAsociados()) { //Recorre todos los documentos asociados
            docuRelacion.setVehiculo(vehiculo);
            docuRelacion.setEstado("En Verificación");
        }

        return vehiculoRepository.save(vehiculo);
    }
    
    public Vehiculo editar(Integer id, Vehiculo vehiculoDetalles) {
    
    Vehiculo vehiculoExistente = vehiculoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con id: " + id));


    //Actualiza los datos del vehículo
    vehiculoExistente.setTipoVehiculo(vehiculoDetalles.getTipoVehiculo());
    vehiculoExistente.setPlaca(vehiculoDetalles.getPlaca());
    vehiculoExistente.setTipoServicio(vehiculoDetalles.getTipoServicio());
    vehiculoExistente.setTipoCombustible(vehiculoDetalles.getTipoCombustible());
    vehiculoExistente.setCapacidadPasajeros(vehiculoDetalles.getCapacidadPasajeros());
    vehiculoExistente.setColor(vehiculoDetalles.getColor());
    vehiculoExistente.setModelo(vehiculoDetalles.getModelo());
    vehiculoExistente.setMarca(vehiculoDetalles.getMarca());
    vehiculoExistente.setLinea(vehiculoDetalles.getLinea());

    //Guarda los cambios en la base de datos
    return vehiculoRepository.save(vehiculoExistente);
}
    //Elimina un vehículo según su id
    public void eliminar(Integer id) {
        vehiculoRepository.deleteById(Integer.valueOf(id));
    }
}
