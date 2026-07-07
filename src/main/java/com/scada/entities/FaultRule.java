package com.scada.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "fault_rule")
public class FaultRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "circuit_name", nullable = false, length = 100)
    private String circuitName;

    @Column(name = "fault_line", nullable = false, length = 50)
    private String faultLine;          // LG8, LG24, LG38 etc.

    @Column(name = "controlled_signal", nullable = false, length = 50)
    private String controlledSignal;   // RS8, RS18 etc.

    @Column(name = "resolution", columnDefinition = "LONGTEXT", nullable = false)
    private String resolution;         // JSON string: ["RS4","RS5","RS12"]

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

    public String getFaultLine() {
        return faultLine;
    }

    public void setFaultLine(String faultLine) {
        this.faultLine = faultLine;
    }

    public String getControlledSignal() {
        return controlledSignal;
    }

    public void setControlledSignal(String controlledSignal) {
        this.controlledSignal = controlledSignal;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }
}