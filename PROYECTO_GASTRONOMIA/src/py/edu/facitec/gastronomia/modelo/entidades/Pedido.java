package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor
public class Pedido extends EntidadGenerica {

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    @Column(nullable = false)
    private Long total = 0L;

    @Enumerated(EnumType.ORDINAL)
    @Column(columnDefinition = "INTEGER DEFAULT 1")
    private Estado estado = Estado.ACTIVO;

    @Column(length = 20)
    private String tipo = "LOCAL";

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoDetalle> detalles;

    public void calcularTotal() {
        if (detalles == null || detalles.isEmpty()) {
            this.total = 0L;
            return;
        }
        this.total = detalles.stream()
                .mapToLong(PedidoDetalle::getSubtotal)
                .sum();
    }

    public int getCantidadItems() {
        if (detalles == null) return 0;
        return detalles.stream()
                .mapToInt(PedidoDetalle::getCantidad)
                .sum();
    }

    public boolean isActivo() {
        return estado == null || estado == Estado.ACTIVO;
    }
}