package com.automata.automata_core.dto.connector;

import lombok.Data;

@Data
public class GithubIssueCreatedPayload implements TriggerPayload{

    String repoName;
    String event;
}
