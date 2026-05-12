package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class ComboDetalle extends EntidadGenerica {

    @Column(nullable = false)
    private Integer cantidad = 1;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "combo_id")
    private Combo combo;
}