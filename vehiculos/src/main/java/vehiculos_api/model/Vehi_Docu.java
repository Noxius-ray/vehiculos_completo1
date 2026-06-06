package vehiculos_api.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

    @Entity
    @Table(name = "vehiculo_documentos")
    @Getter
    @Setter
    public class Vehi_Docu implements Serializable {

        //Identificador único del registro
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ID")
        private Long id;

        //Relación muchos a uno con Vehiculo
        @ManyToOne
        @JoinColumn(name = "vehiculo_id", nullable = false)
        @com.fasterxml.jackson.annotation.JsonIgnore //Evita ciclos infinitos al convertir el objeto a JSON
        private Vehiculo vehiculo;

        //Relación muchos a uno con Documento
        @ManyToOne
        @JoinColumn(name = "documento_id", nullable = false)
        private Documento documento;

        @Column(name = "FechaExpedicion", nullable = false)
        private LocalDate fechaExpedicion;

        @Column(name = "FechaVencimiento", nullable = false)
        private LocalDate fechaVencimiento;

        @Column(name = "estado_documento", nullable = false)
        private String estado;

        //Archivo PDF asociado al documento
       
        @Column(name = "archivo_pdf", columnDefinition = "TEXT")
        private String archivoPdf;

        public Vehi_Docu() {}


    }

