package com.automata.automata_core.Entities;

import com.automata.automata_core.ENUM.ConnectorStatus;
import com.automata.automata_core.ENUM.ConnectorType;
import com.vladmihalcea.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.HashMap;

@Entity
@Data
public class Connector {

    @Column(name = "id", nullable = false, unique = true)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long Id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private ConnectorType type;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false,columnDefinition = "connector_status Default 'INITIAL'")
    private ConnectorStatus status;

    @Type(JsonType.class)  // Hibernate knows this is JSONB
    @Column(columnDefinition = "JSONB")
    private HashMap<String, String> metaData = new HashMap<>();
    @Column
    @CreationTimestamp
    private Instant createdAt;

    @Column
    @UpdateTimestamp
    private Instant updatedAt;


}
