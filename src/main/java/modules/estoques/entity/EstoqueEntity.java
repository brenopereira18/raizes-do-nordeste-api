package modules.estoques.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.produtos.entity.ProdutoEntity;
import modules.unidades.entity.UnidadeEntity;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "estoques",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_estoque_unidade_produto",
            columnNames = {"unidade_id", "produto_id"}
        )
    }
)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EstoqueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "unidade_id", nullable = false)
    private UnidadeEntity unidade;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoEntity produto;

    @Column(nullable = false)
    private Integer quantidade;

    @UpdateTimestamp
    private LocalDateTime atualizadoEm;
}
