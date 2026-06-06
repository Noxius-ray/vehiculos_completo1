package vehiculos_api.model;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.io.Serializable;


    @Entity
    @Table(name = "documentos")
    @Getter
    @Setter
    public class Documento implements Serializable {

        //Identificador único del documento
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(name = "codigo_documento", nullable = false, unique = true, length = 20)
        private String codigo_documento;

        @Column(name = "nombre_documento", nullable = false, length = 100)
        private String nombre_documento;

        @Column(name = "aplica_a", nullable = false)
        private String aplica_a; 

        @Column(name = "obligatoriedad", nullable = false)
        private String obligatoriedad; 

        @Column(columnDefinition = "TEXT")
        private String descripcion;

        public Documento() {}



    }


