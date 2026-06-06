package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vehiculos_api.model.Vehi_Docu;
import vehiculos_api.repository.Vehi_Docu_repository;
import java.util.List;

//Servicio encargado de la lógica de negocio relacionada con la entidad Vehi_Docu
@Service("Vehi_Docu_service")
public class Vehi_Docu_service {

    @Autowired

    private Vehi_Docu_repository vehiDocuRepository;

    public List<Vehi_Docu> buscarPorEstado(String estadoRecibido) {
    
    String normalizado = estadoRecibido.trim().toLowerCase();
    String estadoReal = estadoRecibido;


    //Verifica diferentes variaciones del estado "en verificacion"
    if (normalizado.equals("en-verificacion") || 
        normalizado.equals("en verificacion") || 
        normalizado.equals("verificacion") ||
        normalizado.equals("en_verificacion")) {
        
        estadoReal = "en verificacion"; 
    }

    //Consulta los registros usando el estado procesado
    return vehiDocuRepository.findByEstado(estadoReal);
}
}