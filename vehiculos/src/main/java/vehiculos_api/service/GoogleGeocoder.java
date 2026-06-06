package vehiculos_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
public class GoogleGeocoder {

    // 🔑 Coloca aquí tu misma API Key real de Google Maps
    private static final String API_KEY = "AIzaSyC46KSs5Z1fSnLc3LrJmoRsQKqcBu9FiFU";

    public static double[] obtenerCoordenadas(String direccion) {
        try {
            String direccionCodificada = URLEncoder.encode(direccion, StandardCharsets.UTF_8);
            String url = "https://maps.googleapis.com/maps/api/geocode/json?address=" + direccionCodificada + "&key=" + API_KEY;

            RestTemplate restTemplate = new RestTemplate();
            
            // 🚀 Mapeo genérico a Map para evitar problemas de Jackson con JsonNode
            Map<String, Object> respuesta = restTemplate.getForObject(url, Map.class);

            if (respuesta != null && "OK".equals(respuesta.get("status"))) {
                List<Map<String, Object>> results = (List<Map<String, Object>>) respuesta.get("results");
                
                if (results != null && !results.isEmpty()) {
                    Map<String, Object> geometry = (Map<String, Object>) results.get(0).get("geometry");
                    Map<String, Object> location = (Map<String, Object>) geometry.get("location");

                    double lat = ((Number) location.get("lat")).doubleValue();
                    double lng = ((Number) location.get("lng")).doubleValue();

                    return new double[]{lat, lng};
                }
            } else {
                System.out.println("====== [ERROR GOOGLE] ====== Respuesta denegada o incompleta: " + (respuesta != null ? respuesta.get("status") : "null"));
            }
        } catch (Exception e) {
            System.out.println("====== [ERROR GOOGLE] ====== Error procesando la petición HTTP: " + e.getMessage());
        }
        return null;
    }
}