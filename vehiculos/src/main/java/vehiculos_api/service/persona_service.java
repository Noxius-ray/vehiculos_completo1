package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import vehiculos_api.model.persona;
import vehiculos_api.model.usuario;

import vehiculos_api.repository.persona_repository;
import vehiculos_api.repository.usuario_repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

//Servicio encargado de la lógica de negocio relacionada con personas
@Service("persona_service")
public class persona_service {

    @Autowired
    private persona_repository personaRepo;

    @Autowired
    private usuario_repository usuarioRepo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; 

    //Metodo transaccional para guardar una persona
    @Transactional

    public persona guardarPersona(persona persona) {
       
        persona nuevaPersona = personaRepo.save(persona);

        
        if ("C".equalsIgnoreCase(persona.getTipo_persona())) {
            
            // Validación específica para conductores
            if (persona.getFechaVigenciaLicencia() == null) {
                throw new IllegalArgumentException("El tipo 'C' (Conductor) requiere obligatoriamente una fecha de vigencia de licencia.");
            }
            return nuevaPersona; 
        }
        
        //Verifica si la persona es de tipo "A"
        if ("A".equals(persona.getTipo_persona())) {
            usuario usuario = new usuario();
            
        
            String login = (persona.getNombre().substring(0, 1) + 
                            persona.getApellidos().substring(0, 1) + 
                            persona.getIdentificacion()).toLowerCase();
            
            usuario.setLogin(login);
            usuario.setPersona(nuevaPersona);
            
           
            String passAleatorio = UUID.randomUUID().toString().substring(0, 8);
            usuario.setPassword(passwordEncoder.encode(passAleatorio));
            
    
            usuario.setApikey(UUID.randomUUID().toString());
            
            usuarioRepo.save(usuario);
            
            System.out.println("Usuario generado: " + login + " | Pass: " + passAleatorio);
        }
      return nuevaPersona;  
    }

        //Edita una persona existente
        public persona editar(Integer id, persona detalles) {
        persona existente = personaRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));

        existente.setNombre(detalles.getNombre());
        existente.setApellidos(detalles.getApellidos());
        existente.setIdentificacion(detalles.getIdentificacion());
        existente.setTipo_identificacion(detalles.getTipo_identificacion());
        existente.setTipo_persona(detalles.getTipo_persona());

        return personaRepo.save(existente);
      
    }

    //Consulta el conteo total de personas agrupadas por tipo
    public List<Object[]> consultarConteoPorTipo() {
        return personaRepo.countTotalPersonasByTipo();
    }


    public Optional<persona> buscarPorIdentificacion(Integer identificacion) {
        return personaRepo.findByIdentificacion(identificacion);
    }

    public List<persona> listarTodas() {
        return personaRepo.findAll();
    }
    

    

}