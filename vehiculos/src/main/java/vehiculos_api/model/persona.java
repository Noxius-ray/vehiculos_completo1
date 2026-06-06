package vehiculos_api.model;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;


    @Entity
    @Table(name = "persona")
    @Getter
    @Setter
    public class persona implements Serializable {

        //Identificador único de la persona
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(name = "identificacion", nullable = false)
        private Integer identificacion;

        @Column(name = "tipo_identificacion", nullable = false)
        private String tipo_identificacion;

        @Column(name = "nombre", nullable = false, length = 32)
        private String nombre;

        @Column(name = "apellidos", nullable = false, length = 32)
        private String apellidos;


        @Column(name = "tipo_persona", nullable = false)
        private String tipo_persona; 
        
        @Column(name = "licencia_conduccion", columnDefinition = "TEXT")
        private String licenciaConduccion;

        @Column(name = "fecha_vigencia_licencia")
        private LocalDate fechaVigenciaLicencia;


        public persona() {}

    }

