package vehiculos_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import vehiculos_api.model.Trayecto;
import vehiculos_api.model.resumen_trayecto;
import vehiculos_api.repository.trayecto_repository;
import vehiculos_api.service.trayecto_service;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/entregaE2V2/trayecto")
public class trayecto_controller {
 
@Autowired
    private trayecto_service trayectoService;

    @Autowired
    private trayecto_repository trayectoRepository;



    @PostMapping("/agregar")
    public ResponseEntity<?> crearTrayecto(@RequestBody Trayecto trayecto) {
        
            Trayecto nuevoTrayecto = trayectoService.guardar(trayecto);
            return ResponseEntity.status(201).body(nuevoTrayecto);
        
        }

        @GetMapping("/rutas")
        public ResponseEntity<List<resumen_trayecto>> obtenerTodos() {
   
        List<resumen_trayecto> trayectos = trayectoService.listarTodosParaMapa();
    
         return ResponseEntity.ok(trayectos);
         
}
    
    @GetMapping("/ruta/{codigoRuta}")
    public ResponseEntity<List<Trayecto>> consultarTrayectosPorRuta(@PathVariable("codigoRuta") String codigoRuta) {{
        List<Trayecto> trayectos = trayectoService.consultarRutaOrdenada(codigoRuta);       
        if (trayectos.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }   
        return ResponseEntity.ok(trayectos);
    }
    }
    @GetMapping("/vehiculos/{placa}/trayectos")
    public ResponseEntity<List<Object[]>> obtenerTrayectosPorPlaca(@PathVariable("placa") String placa) {
        return ResponseEntity.ok(trayectoService.consultarPorPlaca(placa));
   
    }

    @GetMapping("/restricciones")
public ResponseEntity<List<Trayecto>> obtenerTrayectosRestringidos() {

        return ResponseEntity.ok(trayectoService.consultarTrayectosRestringidos());
}


     @GetMapping("/conductores/{identificacion}/rutas")
    public ResponseEntity<List<String>> obtenerRutasPorConductor(@PathVariable("identificacion") String identificacion) {
        List<String> rutas = trayectoService.consultarRutasAgrupadas(identificacion);
        return ResponseEntity.ok(rutas);
    
    }}