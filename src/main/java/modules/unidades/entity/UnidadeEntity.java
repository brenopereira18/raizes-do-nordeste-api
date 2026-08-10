package modules.unidades.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.estoques.entity.EstoqueEntity;
import modules.pedidos.entity.PedidoEntity;
import modules.produtos.entity.UnidadeProdutoEntity;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "unidades")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UnidadeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String cidade;

    @Column(nullable = false, length = 2)
    private String estado;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoUnidadeEnum tipo;

    @Column(nullable = false)
    private boolean ativo = true;

    @CreatedDate
    private LocalDateTime criadoEm;

    @OneToMany(mappedBy = "unidade")
    private List<UnidadeProdutoEntity> produtos = new ArrayList<>();

    @OneToMany(mappedBy = "unidade")
    private List<EstoqueEntity> estoques = new ArrayList<>();

    @OneToMany(mappedBy = "unidade")
    private List<PedidoEntity> pedidos = new ArrayList<>();
}
