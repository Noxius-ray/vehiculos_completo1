package vehiculos_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehiculos_api.config.JWTAuthtenticationConfig;
import vehiculos_api.config.modelo.request;
import vehiculos_api.config.modelo.response;
import vehiculos_api.model.usuario;
import vehiculos_api.service.usuario_service;

//Controlador REST encargado de la autenticación JWT
@RestController
//Permite solicitudes desde otros dominios
@CrossOrigin
public class jwt_controller {

    @Autowired
    private JWTAuthtenticationConfig jwtAuthtenticationConfig;

    @Autowired
    private usuario_service usuarioService;

    //Endpoint de autenticación
    @RequestMapping(
            value = "/authenticate", 
            method = RequestMethod.POST,
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> createAuthenticationToken(
            @RequestBody request authenticationRequest, 
            @RequestHeader("APIkey") String APIKey) throws Exception {
        
       
        System.out.println("********************************************************************");
        System.out.println("User: [" + authenticationRequest.getUsername() + "]");
        System.out.println("APIKey: [" + APIKey + "]");
        System.out.println("********************************************************************");

   
        usuario user = usuarioService.buscarporloginyapi(authenticationRequest.getUsername(), APIKey);

      
        final String token = jwtAuthtenticationConfig.getJWTToken(user.getLogin());

        System.out.println("Token generado: [" + token + "]");
        System.out.println("********************************************************************");

   
        return ResponseEntity.ok(new response(token));
    }
}