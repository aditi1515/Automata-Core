package com.automata.automata_core.service.trigger;

import com.automata.automata_core.Entities.Trigger;
import com.automata.automata_core.dto.connector.TriggerRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;


public interface TriggerService {

    public String createTrigger(Long workflowId,TriggerRequest triggerRequest);
    public List<Trigger> findTriggers(HashMap<String,Object> eventObject,String event);
}
