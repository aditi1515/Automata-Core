package com.automata.automata_core.dto.connector;

import com.automata.automata_core.ENUM.ConnectorType;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GithubCreateConnectorRequest implements  CreateConnectorRequest{

    ConnectorType connectorType;
    String connectorName;
    String state;

}
