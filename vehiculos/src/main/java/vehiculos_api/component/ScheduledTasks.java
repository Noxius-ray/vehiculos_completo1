package vehiculos_api.component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import ch.qos.logback.classic.Logger;
import jakarta.transaction.Transactional;
import vehiculos_api.model.Trayecto;
import vehiculos_api.repository.Vehi_Docu_repository;
import vehiculos_api.repository.conductor_repository;

import vehiculos_api.repository.trayecto_repository;
import vehiculos_api.service.GoogleGeocoder;


    
@Component
public class ScheduledTasks {  

    private static final Logger logger = (Logger) LoggerFactory.getLogger(ScheduledTasks.class);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
     @Autowired
    private conductor_repository IconductorRepository; 
    
    @Autowired
    private Vehi_Docu_repository vehiculoDocumentoRepository;

    @Autowired
    private trayecto_repository trayectoRepository;

    @Autowired
    private GoogleGeocoder googleGeocoder;

    // Cron Licencias: Verifica vigencias cada 2 minutos (120000 ms) como pide el PDF
    @Scheduled(fixedRate = 120000)
    @Transactional
    public void verificarLicenciasConductores() {
        logger.info("Cron Licencias :: Ejecutando - {}", dateTimeFormatter.format(LocalDateTime.now()));
        try {
            int modificados = IconductorRepository.actualizarEstadoConductoresVencidos(LocalDate.now(), "RO");
            logger.info("Cron Licencias :: Se cambiaron a RO {} conductores.", modificados);
        } catch (Exception e) {
            logger.error("Error en Cron Licencias: {}", e.getMessage());
        }
    }

    // Cron Documentos: Verifica vigencias de vehículos cada 2 minutos (120000 ms)
    @Scheduled(fixedRate = 120000)
    @Transactional
    public void verificarDocumentosVehiculos() {
        logger.info("Cron Documentos :: Ejecutando - {}", dateTimeFormatter.format(LocalDateTime.now()));
        try {
            int modificados = vehiculoDocumentoRepository.actualizarDocumentosVencidos(LocalDate.now(), "Vencido");
            logger.info("Cron Documentos :: Se marcaron como Vencido {} documentos.", modificados);
        } catch (Exception e) {
            logger.error("Error en Cron Documentos: {}", e.getMessage());
        }
    }

     @Scheduled(fixedRate = 30000) 
     @Transactional
    public void procesarCoordenadasPendientes() {
        List<Trayecto> pendientes = trayectoRepository.findTrayectosSinCoordenadas();

        if (pendientes.isEmpty()) {
            return;
        }

        System.out.println("====== [CRON] Detectados " + pendientes.size() + " trayectos sin georreferenciación ======");

        for (Trayecto t : pendientes) {
            System.out.println("-> Solicitando a Google Maps la ubicación: " + t.getUbicacion());
            
            double[] coordenadas = googleGeocoder.obtenerCoordenadas(t.getUbicacion());

            if (coordenadas != null && coordenadas.length == 2) {
                // 🔥 LA CLAVE: Forzamos el comando UPDATE real directo en las tablas de Postgres
                trayectoRepository.actualizarCoordenadasDirecto(t.getId(), coordenadas[0], coordenadas[1]);
                
                System.out.println("-> [EXITOSO] Guardado ID " + t.getId() + " con Lat: " + coordenadas[0] + " y Lng: " + coordenadas[1]);
            } else {
                System.out.println("-> [FALLÓ] No se pudieron inyectar coordenadas para: " + t.getUbicacion());
            }
        }
    }
}



