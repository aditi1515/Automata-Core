package com.automata.automata_core.repository.base;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Map;

//@EnableJpaRepositories(repositoryBaseClass = BaseRepositoryImpl.class)
@NoRepositoryBean
public class BaseRepositoryImpl<T,ID> extends SimpleJpaRepository<T,ID> implements BaseRepository<T,ID>{

    private final EntityManager em;

    public BaseRepositoryImpl(JpaEntityInformation entityInformation,EntityManager em){
        super(entityInformation,em);
        this.em = em;
    }

    @Override
    public List<T> executeNativeQuery(String sql, Map<String,Object> params, Class<T> resultType) {
        Query query = em.createNativeQuery(sql, resultType);
        if (params != null) {
            params.forEach(query::setParameter);
        }
        return query.getResultList();
    }
}