package com.automata.automata_core.controller;

import com.automata.automata_core.dto.connector.Trigger;
import com.automata.automata_core.service.connector.WorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/workflow")
@RequiredArgsConstructor
public class WorkflowController {

    private final WorkflowService workflowService;

    @PostMapping(value = "/create/{name}")
    public ResponseEntity<String> createWorkflow(@PathVariable String name) {

        String workflowName = workflowService.create(name);
        return ResponseEntity.ok("Workflow saved with name = " + workflowName);
    }

    @PostMapping(value = "/trigger/add")
    public void addTrigger(@RequestBody Trigger trigger) {

        System.out.println(trigger);

    }

}
