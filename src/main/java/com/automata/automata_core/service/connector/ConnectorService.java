package com.automata.automata_core.service.connector;

import com.automata.automata_core.dto.connector.CreateConnectorRequest;

public interface ConnectorService {

    public long createConnector(CreateConnectorRequest createConnectorRequest);
    public void saveInstallationId(String installationId,String connectorId);
}
