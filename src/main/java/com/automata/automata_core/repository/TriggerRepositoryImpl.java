package com.automata.automata_core.repository;

import com.automata.automata_core.ENUM.TriggerType;
import com.automata.automata_core.Entities.Trigger;
import com.automata.automata_core.repository.base.BaseRepositoryImpl;
import jakarta.persistence.EntityManager;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@NoRepositoryBean
public class TriggerRepositoryImpl extends BaseRepositoryImpl<Trigger,Long> implements TriggerRepository {

    public TriggerRepositoryImpl(JpaEntityInformation entityInformation, EntityManager em) {
        super(entityInformation, em);
    }

    @Override
    public List<Trigger> findByTypeAndMetaData(TriggerType type, HashMap<String, Object> eventObject) {

        String baseSql = "Select * from Trigger where type = :type and ";
        Map<String,Object> params = new HashMap<>();

        String whereClause = type.getWhereClause(type,params,eventObject);
        String finalSql  = baseSql + whereClause;

        params.put("type" , type.name());
        List<Trigger> fetchedTriggers = executeNativeQuery(finalSql,params, Trigger.class);
        return fetchedTriggers;
    }
}
