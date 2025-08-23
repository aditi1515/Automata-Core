package com.automata.automata_core.service.connectorAuth.serviceImpl;

import com.automata.automata_core.dto.connector.ConnectorAuthResponse;
import com.automata.automata_core.dto.connector.ConnectorCreateRequest;
import com.automata.automata_core.dto.connector.GithubConnectorAuthResponse;
import com.automata.automata_core.service.connectorAuth.ConnectorAuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class ConnectorAuthServiceImpl implements ConnectorAuthService {

    @Value("${automata.connector.github.clientId}")
    private String clientID;

    @Value("${automata.connector.github.redirectURI}")
    private String redirectURI;

    @Value("${automata.connector.github.scope}")
    private String scope;

    @Value("${automata.connector.github.githubAuthURL}")
    private String githubAuthURL;

    @Override
    public ConnectorAuthResponse createGithubUrl(ConnectorCreateRequest connectorCreateRequest) {
        String state = UUID.randomUUID().toString();
        String githubUrl = githubAuthURL + "state="+state;

        //TODO: save state in connector table to find the connector after callback
        return new GithubConnectorAuthResponse(githubUrl);
    }
}
