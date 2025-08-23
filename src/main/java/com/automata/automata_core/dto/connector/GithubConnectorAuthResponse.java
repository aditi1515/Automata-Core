package com.automata.automata_core.dto.connector;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class GithubConnectorAuthResponse implements ConnectorAuthResponse{
    private final String githubConnectorAuthURL;
}
