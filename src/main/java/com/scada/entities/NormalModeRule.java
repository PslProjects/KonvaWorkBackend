package com.scada.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "normal_mode_rule")
public class NormalModeRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "circuit_name", nullable = false, length = 100)
    private String circuitName;

    @Column(name = "controlled_signal", nullable = false, length = 50)
    private String controlledSignal;

    @Column(name = "preconditions", columnDefinition = "LONGTEXT", nullable = false)
    private String preconditions;      // JSON string: [["RS5","RS14"],["RS1","RS3"]]

    @Column(name = "reverse_json", columnDefinition = "LONGTEXT")
    private String reverseJson;        // JSON string nullable

    @Column(name = "priority")
    private Integer priority = 1;

    // ---- getters / setters ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCircuitName() {
        return circuitName;
    }

    public void setCircuitName(String circuitName) {
        this.circuitName = circuitName;
    }

    public String getControlledSignal() {
        return controlledSignal;
    }

    public void setControlledSignal(String controlledSignal) {
        this.controlledSignal = controlledSignal;
    }

    public String getPreconditions() {
        return preconditions;
    }

    public void setPreconditions(String preconditions) {
        this.preconditions = preconditions;
    }

    public String getReverseJson() {
        return reverseJson;
    }

    public void setReverseJson(String reverseJson) {
        this.reverseJson = reverseJson;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}
