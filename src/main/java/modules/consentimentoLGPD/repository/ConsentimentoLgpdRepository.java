package modules.consentimentoLGPD.repository;

import modules.consentimentoLGPD.entity.ConsentimentoLgpdEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsentimentoLgpdRepository extends JpaRepository<ConsentimentoLgpdEntity, Long> {
}
