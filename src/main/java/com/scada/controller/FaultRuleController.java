package com.scada.controller;

import com.scada.entities.FaultRule;
import com.scada.repository.FaultRuleRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/fault-rule")
//@CrossOrigin(origins = "*")   // apne existing CORS config se match karo
public class FaultRuleController {

    private final FaultRuleRepository repo;
    public FaultRuleController(FaultRuleRepository repo) { this.repo = repo; }

    @GetMapping("/by-circuit")
    public List<FaultRule> getByCircuit(@RequestParam String name) {
        return repo.findByCircuitName(name);
    }

    @PostMapping
    public FaultRule create(@RequestBody FaultRule rule) {
        return repo.save(rule);
    }

    @PutMapping("/{id}")
    public FaultRule update(@PathVariable Long id, @RequestBody FaultRule rule) {
        rule.setId(id);
        return repo.save(rule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }

    @DeleteMapping("/by-circuit")
    @Transactional
    public void deleteByCircuit(@RequestParam String name) {
        repo.deleteByCircuitName(name);
    }
}
