package vehiculos_api.model;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.io.Serializable;

    @Entity
    @Table(name = "tmp_trayecto")
    @Getter
    @Setter
    public class excel_trayecto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trayecto_tmp")
    private Integer idTrayectoTmp;

    @Column(name = "excel_vehiculo_id")
    private String vehiculoId;

    @Column(name = "excel_persona_id")
    private String personaId;

    @Column(name = "excel_codigo_ruta")
    private String codigoRuta;

    @Column(name = "excel_ubicacion")
    private String ubicacion;

    @Column(name = "excel_orden_parada")
    private String ordenParada;

    @Column(name = "excel_latitud")
    private String latitud;

    @Column(name = "excel_longitud")
    private String longitud;

    @Column(name = "excel_login_usuario")
    private String loginUsuario;


    @Column(nullable = false)
    private String estado; 

    @Column(length = 500)
    private String observacion;

    @Column(name = "id_cargue", nullable = false)
    private Double idCargue;

  
    public excel_trayecto() {
    }
    }


