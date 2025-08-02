package com.Hari.Dao;

import com.Hari.Entity.Mark;

public interface MarkDao {
    void save(Mark theMark);
    Mark findById(Integer id);
}
