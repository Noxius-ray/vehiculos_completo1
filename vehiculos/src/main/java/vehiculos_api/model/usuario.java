
package vehiculos_api.model;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import java.io.Serializable;


    @Entity
    @Table(name = "usuario")
    @Getter
    @Setter
    public class usuario implements Serializable {

        //Identificador único del usuario
         @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String login;

    //Relación uno a uno con la entidad persona
    @OneToOne
    @JoinColumn(name = "idpersona", unique = true, nullable = false)
    private persona persona;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String apikey;


    }
