package com.automata.automata_core.service.connector.serviceImpl;

import com.automata.automata_core.ENUM.ConnectorStatus;
import com.automata.automata_core.ENUM.MetaDataKeys;
import com.automata.automata_core.Entities.Connector;
import com.automata.automata_core.dto.connector.CreateConnectorRequest;
import com.automata.automata_core.dto.connector.GithubCreateConnectorRequest;
import com.automata.automata_core.repository.ConnectorRepository;
import com.automata.automata_core.service.connector.ConnectorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class GithubConnectorServiceImpl implements ConnectorService {
    private final ConnectorRepository connectorRepository;

    @Override
    public long createConnector(CreateConnectorRequest createConnectorRequest) {

        Connector connector = new Connector();
        GithubCreateConnectorRequest githubCreateConnectorRequest = (GithubCreateConnectorRequest)createConnectorRequest;
        connector.setName(githubCreateConnectorRequest.getConnectorName());
        connector.setType(githubCreateConnectorRequest.getConnectorType());
        HashMap<String,String> metaData = new HashMap<>();
        metaData.put(MetaDataKeys.CONNECTOR_STATE.toString(), githubCreateConnectorRequest.getState());
        connector.setMetaData(metaData);



        return this.connectorRepository.save(connector).getId();
    }

    @Override
    public void saveInstallationId(String installationId, String connectorId) {

        Optional<Connector> connectorOptional = connectorRepository.findById(Long.valueOf(connectorId));
        if(!connectorOptional.isPresent()){
            throw new RuntimeException("Connector with this id not found " + connectorId);
        }
        Connector connector = connectorOptional.get();
        connector.getMetaData().put(String.valueOf(MetaDataKeys.GITHUB_INSTALLATION_ID),installationId);
        connector.setStatus(ConnectorStatus.ACTIVE);

        this.connectorRepository.save(connector);
    }
;}
