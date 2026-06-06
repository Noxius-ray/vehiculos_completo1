package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.Vehiculo;
import vehiculos_api.service.vehiculo_service;
import java.util.List;

//Controlador REST encargado de manejar las operaciones relacionadas con vehículos
@RestController
@RequestMapping("/entregaE2V2")
public class vehiculo_controller { 

    @Autowired
    @Qualifier("vehiculo_service")
    private vehiculo_service vehiculoService;

    //Endpoint para agregar un vehículo
    @PostMapping("/vehiculos/agregar")
    public boolean agregarVehiculo(@RequestBody @Validated Vehiculo vehiculo) {
        return vehiculoService.guardar(vehiculo) != null;
    }

    //Endpoint para listar todos los vehículos
    @GetMapping("/vehiculos")
    public List<Vehiculo> listadoVehiculos() {
        return vehiculoService.listarTodos();
    }

    //Endpoint para buscar un vehículo por placa
    @GetMapping("/vehiculos/placa/{placa}")
    public Vehiculo getByPlaca(@PathVariable("placa") String placa) {
        return vehiculoService.buscarPorPlaca(placa).orElse(null);
    }

    //Endpoint para buscar vehículos por tipo
    @GetMapping("/vehiculos/tipo/{tipo}")
    public List<Vehiculo> getByTipo(@PathVariable("tipo") String tipo) {
        return vehiculoService.buscarPorTipo(tipo);
    }

    //Endpoint para buscar vehículos según el tipo de documento asociado
    @GetMapping("/vehiculos/documento-tipo/{id}")
    public List<Vehiculo> getByDocumentoTipo(@PathVariable Integer id) {
        return vehiculoService.buscarPorTipoDocumento(id);
    }

    //Endpoint para buscar vehículos según el estado de sus documentos
    @GetMapping("/vehiculos/documento-estado/{estado}")
    public List<Vehiculo> getByEstadoDoc(@PathVariable String estado) {
        return vehiculoService.buscarPorEstadoDocumento(estado);
    }

    //Endpoint para editar un vehículo existente
    @PutMapping("/vehiculos/editar/{id}")
public ResponseEntity<Vehiculo> editarVehiculo(@PathVariable Integer id, @RequestBody Vehiculo vehiculoDetalles) {
    try {
        Vehiculo vehiculoActualizado = vehiculoService.editar(id, vehiculoDetalles);
        return new ResponseEntity<>(vehiculoActualizado, HttpStatus.OK);
    } catch (RuntimeException e) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    } catch (Exception e) {
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

    //Endpoint para eliminar un vehículo
    @DeleteMapping("/vehiculos/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        vehiculoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}