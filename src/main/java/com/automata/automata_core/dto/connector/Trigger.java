package com.automata.automata_core.dto.connector;

import com.automata.automata_core.ENUM.TriggerType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;


@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = GithubIssueCreatedTrigger.class, name = "GITHUB_ISSUE_CREATED")
})
@Data
public abstract class Trigger {

    String name;
    String connectorID;
    TriggerType type;

}
