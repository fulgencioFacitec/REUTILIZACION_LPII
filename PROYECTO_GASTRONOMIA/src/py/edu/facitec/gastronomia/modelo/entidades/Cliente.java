package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Cliente extends PersonaGenerica {

    @Column(length = 200)
    private String direccion;

    public String toString() {
        return getNombreCompleto() + " (" + getCi() + ")";
    }
}