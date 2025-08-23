package com.automata.automata_core.dto.connector;

import com.automata.automata_core.ENUM.ConnectorType;
import lombok.Data;

@Data
public class ConnectorCreateRequest {

    private String connectorName;
    private ConnectorType connectorType;

}
