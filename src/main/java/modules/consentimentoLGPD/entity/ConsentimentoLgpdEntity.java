package modules.consentimentoLGPD.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import modules.usuarios.entity.UsuarioEntity;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Entity
@Table(name = "consentimentos_lgpd")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ConsentimentoLgpdEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioEntity usuario;

    @Column(nullable = false, length = 255)
    private String finalidade;

    @Column(nullable = false, length = 100)
    private String baseLegal;

    @Column(nullable = false)
    private Boolean aceito;

    @Column(nullable = false, length = 50)
    private String versaoTermo;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataConsentimento;
}
