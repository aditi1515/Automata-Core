package com.automata.automata_core.controller;

import com.automata.automata_core.dto.connector.TriggerRequest;
import com.automata.automata_core.service.trigger.TriggerService;
import com.automata.automata_core.service.workflow.WorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/workflow")
@RequiredArgsConstructor
public class WorkflowController {

    private final WorkflowService workflowService;
    private final TriggerService triggerService;

    @PostMapping(value = "/create/{name}")
    public ResponseEntity<String> createWorkflow(@PathVariable String name) {

        Long workflowId = workflowService.create(name);
        return ResponseEntity.ok("Workflow saved with name = " + workflowId);
    }

    @PostMapping(value = "/{workflowId}/triggers")
    public ResponseEntity<String> addTrigger(@PathVariable Long workflowId,@RequestBody TriggerRequest triggerRequest) {

        String triggerName = triggerService.createTrigger(workflowId,triggerRequest);
        return ResponseEntity.ok("Trigger saved with name = " + triggerName);


    }

/*TODO: mapping for github event types and our local trigger type
TODO: fetch all triggers with this type from DB
*/

}
