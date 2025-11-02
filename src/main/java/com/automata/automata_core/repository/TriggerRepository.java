package com.automata.automata_core.repository;

import com.automata.automata_core.ENUM.TriggerType;
import com.automata.automata_core.Entities.Trigger;
import com.automata.automata_core.repository.base.BaseRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.HashMap;
import java.util.List;

@NoRepositoryBean
public interface TriggerRepository  extends BaseRepository<Trigger,Long> {

    List<Trigger> findByTypeAndMetaData(TriggerType type, HashMap<String, Object> eventObject);
}
