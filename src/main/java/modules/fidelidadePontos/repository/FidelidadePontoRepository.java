package modules.fidelidadePontos.repository;

import modules.fidelidadePontos.entity.FidelidadePontosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FidelidadePontoRepository extends JpaRepository<FidelidadePontosEntity, Long> {
}
