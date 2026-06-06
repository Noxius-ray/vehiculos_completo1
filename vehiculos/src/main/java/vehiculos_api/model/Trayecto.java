package vehiculos_api.model;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.io.Serializable;

    @Entity
    @Table(name = "trayecto")
    @Getter
    @Setter
    public class Trayecto implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "persona_id", nullable = false)
    private persona persona; 

    @ManyToOne
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo; 

    @Column(name = "codigo_ruta", nullable = false)
    private String codigoRuta;

    @Column(nullable = false)
    private String ubicacion;

    @Column(name = "orden_parada", nullable = false)
    private Integer ordenParada;

    @Column(name = "latitud")
    private Double latitud;

    @Column(name = "longitud")
    private Double longitud;

    @Column(name = "login_usuario", nullable = false)
    private String usuarioLogin;

    }


