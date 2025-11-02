package com.automata.automata_core.dto.connector;

import com.automata.automata_core.ENUM.TriggerType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;



@Data
public  class TriggerRequest {

  private  String name;
   private String connectorID;
  private  TriggerType type;

    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
            property = "type",
            visible = true
    )
    @JsonSubTypes({
            @JsonSubTypes.Type(value = GithubIssueCreatedPayload.class, name = "GITHUB_ISSUE_CREATED"),
            @JsonSubTypes.Type(value = GithubPRRaisedPayload.class, name = "GITHUB_PR_RAISED")
    })
   private TriggerPayload payload;

}
