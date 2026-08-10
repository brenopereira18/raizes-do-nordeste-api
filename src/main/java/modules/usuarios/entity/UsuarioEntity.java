package modules.usuarios.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.auditoriaLog.entity.AuditoriaLogEntity;
import modules.consentimentoLGPD.entity.ConsentimentoLgpdEntity;
import modules.fidelidadePontos.entity.FidelidadePontosEntity;
import modules.pedidos.entity.PedidoEntity;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "senha_hash", nullable = false)
    private String senhaHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleEnum roleEnum;

    @OneToMany(mappedBy = "cliente")
    private List<PedidoEntity> pedidos = new ArrayList<>();

    @OneToMany(mappedBy = "cliente")
    private List<FidelidadePontosEntity> movimentacoesPontos = new ArrayList<>();

    @OneToMany(mappedBy = "usuario")
    private List<AuditoriaLogEntity> auditorias = new ArrayList<>();

    @OneToMany(mappedBy = "usuario")
    private List<ConsentimentoLgpdEntity> consentimentos = new ArrayList<>();

    @Column(nullable = false)
    private boolean ativo;

    @Column(name = "criado_em", nullable = false)
    private LocalDateTime criadoEm;

    @Column(name = "atualizado_em", nullable = false)
    private LocalDateTime atualizadoEm;
}
