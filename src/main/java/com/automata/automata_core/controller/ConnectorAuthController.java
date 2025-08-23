package com.automata.automata_core.controller;

import com.automata.automata_core.dto.connector.ConnectorAuthResponse;
import com.automata.automata_core.dto.connector.ConnectorCreateRequest;
import com.automata.automata_core.service.connectorAuth.ConnectorAuthService;
import com.automata.automata_core.service.connectorAuth.serviceImpl.ConnectorAuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/connector/auth/")
@RequiredArgsConstructor
public class ConnectorAuthController {

    private final ConnectorAuthService connectorAuthService;

    @PostMapping(value = "/github")
    public ConnectorAuthResponse githubConnectorAuth(@RequestBody ConnectorCreateRequest connectorCreateRequest) {

        return connectorAuthService.createGithubUrl(connectorCreateRequest);

    }

    @GetMapping(value = "/github/post-install")
    public void githubCallbackController(@RequestParam("installation_id") Long installationId,
                                         @RequestParam(value = "setup_action", required = false) String setupAction, @RequestParam(value="state") String state) {

        System.out.println("User redirected after github app installation");
    }

}
