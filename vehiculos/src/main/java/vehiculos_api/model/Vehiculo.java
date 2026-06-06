package vehiculos_api.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "vehiculo")
@Getter
@Setter
public class Vehiculo implements Serializable {

    //Identificador único del vehículo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "tipo_vehiculo", nullable = false)
    private String tipoVehiculo;

    @Column(nullable = false, unique = true, length = 6)
    private String placa;

    @Column(name = "tipo_servicio", nullable = false)
    private String tipoServicio;

    @Column(name = "tipo_combustible", nullable = false)
    private String tipoCombustible;

    @Column(name = "capacidad_pasajeros", nullable = false)
    private Integer capacidadPasajeros;

    @Column(nullable = false, length = 7)
    private String color;

    @Column(nullable = false)
    private Integer modelo;

    @Column(nullable = false, length = 255)
    private String marca;

    @Column(nullable = false, length = 255)
    private String linea;

    //Relación uno a muchos con Vehi_Docu
    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL)
    private List<Vehi_Docu> documentosAsociados;

    public Vehiculo() {}
}

