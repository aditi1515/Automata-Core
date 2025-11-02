package com.automata.automata_core.dto.connector;

import com.automata.automata_core.ENUM.TriggerType;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data //TODO: Study this
public class GithubIssueCreatedTrigger extends TriggerRequest {

private String repoName;


}
