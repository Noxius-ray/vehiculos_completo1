package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.Vehi_Docu;
import vehiculos_api.service.Vehi_Docu_service;
import java.util.List;

//Controlador REST encargado de manejar las consultas relacionadas entre vehículos y documentos
@RestController
@RequestMapping("/entregaE2V2")
public class Vehi_Docu_controller {

    @Autowired
    @Qualifier("Vehi_Docu_service")
    private Vehi_Docu_service vehiDocuService;


    //Endpoint para buscar relaciones vehículo-documento por estado
    @GetMapping("/vehiculo-documentos/estado/{estado}")
    public List<Vehi_Docu> getByEstado(@PathVariable("estado") String estado) {
        return vehiDocuService.buscarPorEstado(estado);
    }
}