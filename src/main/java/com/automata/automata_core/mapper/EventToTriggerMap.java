package com.automata.automata_core.mapper;

import com.automata.automata_core.ENUM.TriggerType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class EventToTriggerMap {

    Map<String , TriggerType> eventTriggerType = new HashMap<>();

    EventToTriggerMap(){
        eventTriggerType.put("ISSUE_CREATED",TriggerType.GITHUB_ISSUE_CREATED);
    }
    public TriggerType getTriggerType(String event){

        return  eventTriggerType.get(event);
    }

}
