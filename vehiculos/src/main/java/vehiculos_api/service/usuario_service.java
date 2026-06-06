package vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import vehiculos_api.model.usuario;
import vehiculos_api.repository.usuario_repository;
import java.util.UUID;

//Servicio encargado de la lógica de negocio relacionada con usuarios
@Service("usuario_service")
public class usuario_service {

    @Autowired
    private usuario_repository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    //Regenera la API Key de un usuario
    public String regenerarApiKey(String login) {
        usuario user = usuarioRepository.findByLogin(login)
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado con login: " + login));
        if (user == null) {
            throw new RuntimeException("Usuario no encontrado: " + login);
        }

     String nuevaKey = UUID.randomUUID().toString();
        user.setApikey(nuevaKey);
        usuarioRepository.save(user);
        
        return nuevaKey;
    }

    //Cambia la contraseña de un usuario
    public usuario cambiarPassword(String login, String nuevoPass) {
        usuario user = usuarioRepository.findByLogin(login)
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado con login: " + login));
        if (user == null) {
            throw new RuntimeException("Usuario no encontrado: " + login);
        }

        user.setPassword(passwordEncoder.encode(nuevoPass));
        return usuarioRepository.save(user);
    }



    //Busca un usuario según su login
    public usuario buscarPorLogin(String login) {
        return usuarioRepository.findByLogin(login)
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado con login: " + login));
    }
    //Busca un usuario según su login y api
    public usuario buscarporloginyapi(String username, String apikey) {
        return usuarioRepository.findByLoginAndApikey(username, apikey)
                .orElseThrow(() -> new RuntimeException("Usuario o APIKey no válidos"));
    }
}