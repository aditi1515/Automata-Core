package com.automata.automata_core.controller;

import com.automata.automata_core.dto.connector.ConnectorAuthResponse;
import com.automata.automata_core.dto.connector.ConnectorPayload;
import com.automata.automata_core.service.connector.ConnectorAuthService;
import com.automata.automata_core.service.connector.ConnectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/connector/auth/")
@RequiredArgsConstructor
public class ConnectorAuthController {

    private final ConnectorAuthService connectorAuthService;
    private final ConnectorService connectorService;

    @PostMapping(value = "/github")
    public ConnectorAuthResponse githubConnectorAuth(@RequestBody ConnectorPayload connectorPayload) {

        return connectorAuthService.createGithubUrl(connectorPayload);

    }

    @GetMapping(value = "/github/post-install")
    public void githubCallbackController(@RequestParam("installation_id") Long installationId,
                                         @RequestParam(value = "setup_action", required = false) String setupAction, @RequestParam(value="state") String state) {

        connectorService.saveInstallationId(String.valueOf(installationId),state);
    }

}
