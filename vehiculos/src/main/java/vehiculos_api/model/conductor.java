package vehiculos_api.model; 

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;



@Entity
@Table(name = "conductor")
@Getter
@Setter
public class conductor implements Serializable {

    //Identificador único del conductor
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    //Relación muchos a uno con Vehiculo
    @ManyToOne
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private Vehiculo vehiculo; 

    //Relación muchos a uno con persona
    @ManyToOne
    @JoinColumn(name = "persona_id", nullable = false) 
    private persona persona; 

    @Column(name = "fecha_asociacion", nullable = false)
    private LocalDate fechaAsociacion;

    @Column(name = "estado_conductor", nullable = false)
    private String estadoConductor; 
}