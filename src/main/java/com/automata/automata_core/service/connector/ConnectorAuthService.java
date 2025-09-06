package com.automata.automata_core.service.connector;

import com.automata.automata_core.dto.connector.ConnectorAuthResponse;
import com.automata.automata_core.dto.connector.ConnectorPayload;

public interface ConnectorAuthService {

    public ConnectorAuthResponse createGithubUrl(ConnectorPayload connectorPayload);


}
