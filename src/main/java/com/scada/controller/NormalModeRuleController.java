package com.scada.controller;
import com.scada.entities.NormalModeRule;
import com.scada.repository.NormalModeRuleRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/normal-mode-rule")
//@CrossOrigin(origins = "*")   // apne existing CORS config se match karo
public class NormalModeRuleController {
    private final NormalModeRuleRepository repo;

    public NormalModeRuleController(NormalModeRuleRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/by-circuit")
    public List<NormalModeRule> getByCircuit(@RequestParam String name) {
        return repo.findByCircuitName(name);
    }

    @PostMapping
    public NormalModeRule create(@RequestBody NormalModeRule rule) {
        return repo.save(rule);
    }

    @PutMapping("/{id}")
    public NormalModeRule update(@PathVariable Long id, @RequestBody NormalModeRule rule) {
        rule.setId(id);
        return repo.save(rule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @DeleteMapping("/by-circuit")
    @Transactional
    public void deleteByCircuit(@RequestParam String name) {
        repo.deleteByCircuitName(name);
    }

}
