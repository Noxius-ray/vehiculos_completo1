package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.persona;
import vehiculos_api.service.persona_service;

import java.util.List;

//Controlador REST encargado de manejar las operaciones relacionadas con personas
@RestController
@RequestMapping("/entregaE2V2")
public class persona_controller {

    @Autowired
    private persona_service personaService;


    //Endpoint para guardar una persona
    @PostMapping("/persona/guardar")
    public ResponseEntity<persona> guardar(@RequestBody persona p) {
        return ResponseEntity.ok(personaService.guardarPersona(p));
    }


    //Endpoint para listar todas las personas
    @GetMapping("/personas")
    public List<persona> listar() {
        return personaService.listarTodas();
    }

    //Endpoint para buscar una persona por número de identificación
    @GetMapping("/personas/buscar-por-identificacion/{identificacion}")
    public ResponseEntity<persona> buscarPorIdentificacion(@PathVariable Integer identificacion) {
        return personaService.buscarPorIdentificacion(identificacion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Endpoint para generar un reporte de conteo por tipo de persona
    @GetMapping("/personas/reporte-conteo")
    public List<Object[]> consultarConteo() {
        return personaService.consultarConteoPorTipo();
    }


    //Endpoint para editar una persona existente
    @PutMapping("/personas/editar/{id}")
    public ResponseEntity<persona> editar(@PathVariable Integer id, @RequestBody persona detalles) {
        try {
            return ResponseEntity.ok(personaService.editar(id, detalles));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
