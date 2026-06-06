package vehiculos_api.config.modelo;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class request implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
}