package com.automata.automata_core.Entities;

import com.automata.automata_core.ENUM.ConnectorType;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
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

    @Column
    private Instant createdAt;

    @Column
    private Instant updatedAt;


}
