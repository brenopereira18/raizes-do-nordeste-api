package modules.produtos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.unidades.entity.UnidadeEntity;
import org.springframework.data.annotation.Id;

@Entity
@Table(
    name = "unidade_produtos",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_unidade_produto",
            columnNames = {"unidade_id", "produto_id"}
        )
    }
)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UnidadeProdutoEntity {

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
    private boolean disponivel = true;
}
