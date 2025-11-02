package com.automata.automata_core.ENUM;

import java.util.HashMap;
import java.util.Map;

public enum TriggerType {

    GITHUB_ISSUE_CREATED {
        @Override
        public String getWhereClause(TriggerType type, Map<String, Object> params, HashMap<String, Object> eventObject) {
            params.put("key", "repoName");
            params.put("value", eventObject.get("repoName")); //TODO: depends on event object
            return "payload ->> :key = :value";
        }
    },
    GITHUB_PR_RAISED {
        @Override
        public String getWhereClause(TriggerType type, Map<String, Object> params, HashMap<String, Object> eventObject) {


            return "";
        }
    };

    public abstract String  getWhereClause(TriggerType type, Map<String, Object> params, HashMap<String, Object> eventObject);
}
