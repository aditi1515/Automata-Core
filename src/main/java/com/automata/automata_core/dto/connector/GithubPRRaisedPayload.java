package com.automata.automata_core.dto.connector;

import lombok.Data;

@Data
public class GithubPRRaisedPayload implements TriggerPayload{
    private String repo;         // which repository
    private String branch;       // source branch of the PR
    private String targetBranch; // target branch of the PR
    private String author;       // who raised the PR
    private String title;
}
