package modules.unidades.repository;

import modules.unidades.entity.UnidadeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnidadeRepository extends JpaRepository<UnidadeEntity, Long> {
}
