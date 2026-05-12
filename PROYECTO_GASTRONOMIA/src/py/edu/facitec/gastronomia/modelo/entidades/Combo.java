package py.edu.facitec.gastronomia.modelo.entidades;

import java.util.List;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Combo extends EntidadGenerica {

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private Double precio = 0.0;

    @Enumerated(EnumType.ORDINAL)
    @Column(columnDefinition = "INTEGER DEFAULT 1")
    private Estado estado = Estado.ACTIVO;

    @OneToMany(mappedBy = "combo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ComboDetalle> detalles;

    public boolean isActivo() {
        return estado == null || estado == Estado.ACTIVO;
    }

    public String toString() {
        return nombre;
    }
}