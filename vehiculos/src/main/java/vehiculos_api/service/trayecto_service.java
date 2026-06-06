package vehiculos_api.service;
import vehiculos_api.model.Trayecto;
import vehiculos_api.model.resumen_trayecto;
import vehiculos_api.repository.trayecto_repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


//Servicio encargado de la gestión de trayectos
@Service("trayecto_service")
public class trayecto_service {
    //Repositorio encargado del acceso a los datos de trayecto
    @Autowired
    private trayecto_repository trayectoRepo; 

    //Registra un nuevo trayecto en el sistema
    public Trayecto guardar(Trayecto trayecto) {

       int personaId = trayecto.getPersona().getId();
       int vehiculoId = trayecto.getVehiculo().getId();
        
        // Validación del estado del conductor
        if (trayectoRepo.countConductorPO(personaId) == 0) {
            throw new IllegalStateException("Creación rechazada: El conductor no tiene el estado 'PO' (Puede Operar).");
        }

        // REGLA 2: Documentos del vehículo deben estar Habilitados
        if (trayectoRepo.countDocumentosInvalidos(vehiculoId) > 0) {
            throw new IllegalStateException("Creación rechazada: El vehículo posee documentos que no están en estado 'Habilitado'.");
        }
        
        return trayectoRepo.save(trayecto);
    }
    //obtiene los trayectos validos para visualizarlos en mapas
    public List<resumen_trayecto> listarTodosParaMapa() {
    return trayectoRepo.findByLatitudIsNotNullAndLongitudIsNotNull();
    }
    //consula los trayectos de ruta especifica con secuencia de paradas
    public List<Trayecto> consultarRutaOrdenada(String codigoRuta) {
        return trayectoRepo.findByCodigoRutaOrderByOrdenParadaAsc(codigoRuta);
    }
   //Obtiene todas las rutas asociadas a un conductor
    public List<String> consultarRutasAgrupadas(String identificacion) {
        List<String> codigos = trayectoRepo.findCodigosAgrupadosPorConductor(identificacion);
        
        // Control de estado opcional pero recomendado
        if (codigos.isEmpty()) {
            throw new IllegalArgumentException("El conductor no tiene rutas asignadas o no existe.");
        }
        
        return codigos;
}
//Obtiene los trayectos que presentan restricciones operativas
public List<Trayecto> consultarTrayectosRestringidos() {
        return trayectoRepo.findTrayectosConRestricciones();
    }

//consulta los trayectos y conductores asociados a una placa
public List<Object[]> consultarPorPlaca(String placa) {
    return trayectoRepo.findRutasYConductoresPorPlaca(placa);
}
}