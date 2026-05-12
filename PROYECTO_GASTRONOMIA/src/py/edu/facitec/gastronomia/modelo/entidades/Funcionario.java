package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Funcionario extends PersonaGenerica {

    @Column(nullable = false, length = 50)
    private String cargo;

    public String toString() {
        return getNombreCompleto() + " - " + cargo;
    }
}