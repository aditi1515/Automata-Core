package com.automata.automata_core.service.connector.serviceImpl;

import com.automata.automata_core.Entities.Workflow;
import com.automata.automata_core.repository.WorkflowRepository;
import com.automata.automata_core.service.connector.WorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkflowServiceImpl implements WorkflowService {

    private final WorkflowRepository workflowRepository;
    @Override
    public String create(String name) {

        Workflow workflow = new Workflow();
        workflow.setName(name);
       Workflow savedWorkflow =  workflowRepository.save(workflow);
       return savedWorkflow.getName();

    }
}
