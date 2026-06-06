package vehiculos_api.config;

import java.util.List;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import vehiculos_api.config.modelo.constans;

@EnableWebSecurity
@Configuration

//Clase principal de configuración de seguridad
public class WebSecurityConfig {

    @Autowired
    private JWTAuthorizationFilter jwtAuthorizationFilter;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    

    //Configuración principal de seguridad HTTP
    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
            
           .cors(cors -> cors.configurationSource(corsConfigurationSource()))
             //sercicios que podemos usar sin token
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(authz -> authz
                .requestMatchers(constans.LOGIN_URL).permitAll() 
                .requestMatchers("/mapa.html", "/index.html", "/static/**").permitAll()
                .requestMatchers("/entregaE2V2/trayecto/agregar").permitAll()
                .requestMatchers("/entregaE2V2/vehiculos/agregar").permitAll()
                .requestMatchers("/entregaE2V2/conductor/pueden-operar").permitAll()
                .requestMatchers("/entregaE2V2/vehiculo-documentos/estado/vencido").permitAll()
                .requestMatchers("/entregaE2V2/vehiculos/placa/**").permitAll() 
                .requestMatchers("/entregaE2V2/personas/reporte-conteo").permitAll()
                .requestMatchers("/entregaE2V2/trayecto/restricciones").permitAll()
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-resources/**", "/webjars/**").permitAll()
             .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .anyRequest().authenticated())
            .addFilterAfter(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);

            
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost", "http://127.0.0.1")); 
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true); 

        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}

