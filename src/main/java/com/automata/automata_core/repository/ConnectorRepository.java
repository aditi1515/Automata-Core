package com.automata.automata_core.repository;


import com.automata.automata_core.Entities.Connector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConnectorRepository extends JpaRepository<Connector,Long> {
}
