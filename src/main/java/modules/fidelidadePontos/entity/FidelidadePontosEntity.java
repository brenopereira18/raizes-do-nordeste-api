package modules.fidelidadePontos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.pedidos.entity.PedidoEntity;
import modules.usuarios.entity.UsuarioEntity;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Entity
@Table(name = "fidelidade_pontos")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class FidelidadePontosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private UsuarioEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private PedidoEntity pedido;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPontosEnum tipo;

    @Column(nullable = false)
    private Integer pontos;

    @CreatedDate
    private LocalDateTime criadoEm;
}
