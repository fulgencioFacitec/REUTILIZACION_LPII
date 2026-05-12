package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Producto extends EntidadGenerica {

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false)
    private Long precio_venta = 0L;

    @Enumerated(EnumType.ORDINAL)
    @Column(columnDefinition = "INTEGER DEFAULT 1")
    private Estado estado = Estado.ACTIVO;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    public boolean isActivo() {
        return estado == null || estado == Estado.ACTIVO;
    }

    public boolean isDisponible() {
        return isActivo();
    }

    public String toString() {
        return nombre;
    }
}