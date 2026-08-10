package modules.pagamentos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.pedidos.entity.PedidoEntity;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "pagamento",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_pagamento_pedido",
            columnNames = "pedido_id"
        )
    }
)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PagamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false, unique = true)
    private PedidoEntity pedido;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusPagamentoEnum status;

    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pagamento", nullable = false, length = 20)
    private FormaPagamentoEnum formaPagamento;

    @Column(name = "valor_cobrado", nullable = false, precision = 10, scale = 2)
    @DecimalMin(value = "0.01", message = "O valor cobrado deve ser maior que zero")
    private BigDecimal valorCobrado;

    @Column(name = "payload_retorno", columnDefinition = "TEXT")
    private String payloadRetorno;

    @CreatedDate
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    private LocalDateTime atualizadoEm;

}
