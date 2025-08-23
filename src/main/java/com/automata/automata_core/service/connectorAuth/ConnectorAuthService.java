package com.automata.automata_core.service.connectorAuth;

import com.automata.automata_core.dto.connector.ConnectorAuthResponse;
import com.automata.automata_core.dto.connector.ConnectorCreateRequest;

public interface ConnectorAuthService {

    public ConnectorAuthResponse createGithubUrl(ConnectorCreateRequest connectorCreateRequest);


}
