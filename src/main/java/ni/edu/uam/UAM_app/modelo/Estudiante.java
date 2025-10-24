package ni.edu.uam.UAM_app.modelo;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "estudiante")
@Getter
@Setter
public class Estudiante {

    @Id
    @Column(name = "cif", length = 20)
    private String cif;

    @Column(name = "nombres", length = 30, nullable = false)
    @Required(message = "Nombre no puede quedar vacío...")
    private String nombres;

    @Column(name = "apellidos", length = 30, nullable = false)
    @Required(message = "Apellido no puede quedar vacío...")
    private String apellidos;

    @Column(name = "fecha_nac")
    private LocalDate fechaNac;

}
