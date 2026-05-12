package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;

@MappedSuperclass
@Getter @Setter
public abstract class EntidadGenerica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fecha_registro", updatable = false)
    private java.time.LocalDateTime fechaRegistro = java.time.LocalDateTime.now();

    @Column(name = "fecha_actualizacion")
    private java.time.LocalDateTime fechaActualizacion = java.time.LocalDateTime.now();

    @PreUpdate
    public void preUpdate() {
        this.fechaActualizacion = java.time.LocalDateTime.now();
    }

    public boolean isNuevo() {
        return this.id == null;
    }
}