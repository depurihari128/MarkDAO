package com.Hari.Dao;

import com.Hari.Entity.Mark;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MarkDaoImpl implements MarkDao {
    private final EntityManager entityManager;
    @Autowired
    public MarkDaoImpl( EntityManager entityManager){
        this.entityManager=entityManager;
    }

    @Override
    @Transactional
    public void save(Mark theMark) {
        entityManager.persist(theMark);
    }

    @Override
    public Mark findById(Integer id) {
        return entityManager.find(Mark.class,id);
    }
}
