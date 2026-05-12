package py.edu.facitec.gastronomia.modelo.entidades;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
public class PedidoDetalle extends EntidadGenerica {

    @Column(nullable = false)
    private Integer cantidad = 1;

    @Column(length = 200)
    private String observacion;

    @Column(nullable = false)
    private Long precioUnitario = 0L;

    @Column(nullable = false)
    private Long subtotal = 0L;

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "combo_id")
    private Combo combo;

    public void calcularSubtotal() {
        if (precioUnitario == null || cantidad == null) {
            this.subtotal = 0L;
            return;
        }
        this.subtotal = precioUnitario * cantidad;
    }
}