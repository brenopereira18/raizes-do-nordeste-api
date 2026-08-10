package modules.campanhas.repository;

import modules.campanhas.entity.CampanhaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampanhaRepository extends JpaRepository<CampanhaEntity, Long> {
}
