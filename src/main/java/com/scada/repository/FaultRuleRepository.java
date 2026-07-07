package com.scada.repository;
import com.scada.entities.FaultRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface FaultRuleRepository extends JpaRepository<FaultRule, Long> {
    List<FaultRule> findByCircuitName(String circuitName);

    @Transactional
    void deleteByCircuitName(String circuitName);
}
