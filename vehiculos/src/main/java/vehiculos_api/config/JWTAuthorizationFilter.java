package vehiculos_api.config;

// Importaciones necesarias para manejar JWT, filtros HTTP y seguridad
import io.jsonwebtoken.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import static vehiculos_api.config.modelo.constans.*;

//Clase encargada de validar el token JWT enviado en cada petición.
@Component
public class JWTAuthorizationFilter extends OncePerRequestFilter {
    

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
   

        
        try {
        
               if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
              response.setStatus(HttpServletResponse.SC_OK);
               return; 
           }  
            
            // Obtiene el encabezado Authorization del request
            String header = request.getHeader(HEADER_AUTHORIZACION_KEY);
            //verifica que el header exista y que inicie con bearer
            if (header != null && header.startsWith(TOKEN_BEARER_PREFIX)) {
                String token = header.replace(TOKEN_BEARER_PREFIX, "");
                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(getSigningKey(SUPER_SECRET_KEY)).build()
                        .parseClaimsJws(token).getBody();
                //Verifica si el token contiene roles/permisos
                if (claims.get("authorities") != null) {
                    List<String> authorities = (List<String>) claims.get("authorities");
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            claims.getSubject(), null, authorities.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
            // Continúa con la siguiente etapa del filtro
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.sendError(HttpServletResponse.SC_FORBIDDEN, e.getMessage());
        }
    }
     @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
    String path = request.getRequestURI();
    return path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs")|| path.contains("/swagger-ui") || 
               path.contains("/v3/api-docs") || 
               path.contains("/authenticate") || 
               path.contains("/mapa.html") || 
               path.contains("/index.html");
}
}