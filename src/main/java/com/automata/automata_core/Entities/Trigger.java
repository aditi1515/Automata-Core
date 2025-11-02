package com.automata.automata_core.Entities;

import com.automata.automata_core.ENUM.TriggerType;
import com.vladmihalcea.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Type;

@Data
@Entity
public class Trigger {

    @Column
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column
    private  String name;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private TriggerType type;

    @Type(JsonType.class)
    @Column(columnDefinition = "JSONB")
    private Object payload;
    //TODO: why use Object as type here

    @ManyToOne
    @JoinColumn(name = "connector_id",nullable = false)
    private Connector connector;

    @ManyToOne
    @JoinColumn(name="workflow_id",nullable = false)
    private Workflow workflow;

}
