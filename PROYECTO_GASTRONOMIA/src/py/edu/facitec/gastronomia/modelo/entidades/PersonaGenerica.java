package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;

@MappedSuperclass
@Getter @Setter
public abstract class PersonaGenerica extends EntidadGenerica {

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 100)
    private String apellido;

    @Column(nullable = false, unique = true, length = 20)
    private String ci;

    @Column(unique = true, length = 100)
    private String email;

    @Column(length = 20)
    private String telefono;

    @Enumerated(EnumType.ORDINAL)
    @Column(columnDefinition = "INTEGER DEFAULT 1")
    private Estado estado = Estado.ACTIVO;

    public String getNombreCompleto() {
        if (apellido == null || apellido.isEmpty()) return nombre;
        return nombre + " " + apellido;
    }

    public boolean isActivo() {
        return estado == null || estado == Estado.ACTIVO;
    }
}