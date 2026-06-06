package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.model.usuario;
import vehiculos_api.service.usuario_service;

//Controlador REST encargado de manejar las operaciones relacionadas con usuarios
@RestController
@RequestMapping("/entregaE2V2")
public class usuario_controller {

    @Autowired
    private usuario_service usuarioService;

    //Endpoint para cambiar la contraseña de un usuario
    @PutMapping("/usuario/cambiar-password/{login}")
    public ResponseEntity<usuario> cambiarPassword(
            @PathVariable String login, 
            @RequestBody String nuevoPass) {
        try {
            return ResponseEntity.ok(usuarioService.cambiarPassword(login, nuevoPass));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    //Endpoint para regenerar la API Key de un usuario.
    @GetMapping("/usuario/regenerar-apikey/{login}")
    public ResponseEntity<String> regenerarApiKey(@PathVariable String login) {
        try {
            String nuevaKey = usuarioService.regenerarApiKey(login);
            return ResponseEntity.ok(nuevaKey);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //Endpoint para buscar un usuario por login
    @GetMapping("/usuario/buscar/{login}")
    public ResponseEntity<usuario> buscarPorLogin(@PathVariable String login) {
        usuario user = usuarioService.buscarPorLogin(login);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }
    
}
