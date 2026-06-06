package vehiculos_api.config.modelo;

import lombok.Getter;
import lombok.AllArgsConstructor;
import java.io.Serializable;

@Getter
@AllArgsConstructor
public class response implements Serializable {
    private static final long serialVersionUID = -8091879091924046844L;
    
    private final String jwttoken;
}