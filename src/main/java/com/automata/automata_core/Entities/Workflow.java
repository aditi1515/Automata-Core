package com.automata.automata_core.Entities;

import com.automata.automata_core.ENUM.WorkflowStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Data
public class Workflow {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long Id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "workflow_status 'INITIAL'")
    @Enumerated(value = EnumType.STRING)
    public WorkflowStatus status;

    //TODO: add trigger and actions

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;


}
