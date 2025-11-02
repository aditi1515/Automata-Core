package com.automata.automata_core.service.connector.serviceImpl;

import com.automata.automata_core.ENUM.TriggerType;
import com.automata.automata_core.Entities.Connector;
import com.automata.automata_core.Entities.Trigger;
import com.automata.automata_core.Entities.Workflow;
import com.automata.automata_core.dto.connector.TriggerRequest;
import com.automata.automata_core.mapper.EventToTriggerMap;
import com.automata.automata_core.repository.ConnectorRepository;
import com.automata.automata_core.repository.TriggerRepository;
import com.automata.automata_core.repository.WorkflowRepository;
import com.automata.automata_core.service.trigger.TriggerService;
import lombok.RequiredArgsConstructor;
import org.hibernate.jdbc.Work;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TriggerServiceImpl implements TriggerService {

    private  final ConnectorRepository connectorRepository;
    private final WorkflowRepository workflowRepository;
    private  final TriggerRepository triggerRepository;
    private final EventToTriggerMap eventToTriggerMap;
    @Override
    public String createTrigger(Long workflowId,TriggerRequest triggerRequest) {
        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found with id " + workflowId));

        Connector connector = connectorRepository.findById(Long.valueOf(triggerRequest.getConnectorID()))
                .orElseThrow(() -> new RuntimeException("Connector not found with id " + triggerRequest.getConnectorID()));

        Trigger trigger = new Trigger();
        trigger.setName(triggerRequest.getName());
        trigger.setType(triggerRequest.getType());
        trigger.setPayload(triggerRequest.getPayload());
        trigger.setConnector(connector);
        trigger.setWorkflow(workflow);

        Trigger savedTrigger = triggerRepository.save(trigger);

        return savedTrigger.getName();





    }

    @Override
    public List<Trigger> findTriggers(HashMap<String, Object> eventObject,String event) {

        TriggerType triggerType = eventToTriggerMap.getTriggerType(event);
        List<Trigger> triggers = triggerRepository.findByTypeAndMetaData(triggerType,eventObject);
        return triggers;
    }


}
