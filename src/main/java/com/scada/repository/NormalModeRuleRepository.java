package com.scada.repository;

import com.scada.entities.NormalModeRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface NormalModeRuleRepository extends JpaRepository<NormalModeRule, Long> {

    List<NormalModeRule> findByCircuitName(String circuitName);

    @Transactional
    void deleteByCircuitName(String circuitName);
}