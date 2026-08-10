package modules.auditoriaLog.repository;

import modules.auditoriaLog.entity.AuditoriaLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditoriaLogRepository extends JpaRepository<AuditoriaLogEntity, Long> {
}
