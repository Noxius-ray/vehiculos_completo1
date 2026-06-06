package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.conductor;
import vehiculos_api.service.conductor_service;

import java.util.List;

//Controlador REST encargado de manejar y las operaciones relacionadas con conductores
@RestController
@RequestMapping("/entregaE2V2")
public class conductor_controller {

    @Autowired
    private conductor_service conductorService;

    //Endpoint para agregar un conductor o asociarlo a un vehiculo
    @PostMapping("/conductor/agregar")
    public ResponseEntity<conductor> asociarVehiculo(@RequestBody conductor nuevaAsociacion) {
        return ResponseEntity.ok(conductorService.guardar(nuevaAsociacion));
    }

    //Endpoint para cambiar el estado de un conductor
    @PutMapping("conductor/cambiar-estado/{id}")
    public ResponseEntity<conductor> cambiarEstado(
        @PathVariable Integer id, 
        @RequestBody conductor datos) {
    try {
        // Actualiza el estado del conductor
        return ResponseEntity.ok(conductorService.cambiarEstadoPorId(id, datos.getEstadoConductor()));
    } catch (RuntimeException e) {
        return ResponseEntity.notFound().build();
    }
}
    //Endpoint para listar conductores aptos para operar
    @GetMapping("conductor/pueden-operar")
    public List<conductor> listarConductoresAptos() {
        return conductorService.listarConductoresAptos();
    }

    //Endpoint para buscar conductores
    @GetMapping("/conductor/buscar-por-estado/{estado}")
    public List<conductor> buscarPorEstado(@PathVariable String estado) { // Cambiado a @PathVariable
    return conductorService.buscarPorEstado(estado);
    }   
}