package py.edu.facitec.gastronomia.modelo.entidades;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Categoria extends EntidadGenerica {

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Enumerated(EnumType.ORDINAL)
    @Column(columnDefinition = "INTEGER DEFAULT 1")
    private Estado estado = Estado.ACTIVO;

    @OneToMany(mappedBy = "categoria")
    private List<Producto> productos;

    public boolean isActivo() {
        return estado == null || estado == Estado.ACTIVO;
    }

    public String toString() {
        return descripcion;
    }
}