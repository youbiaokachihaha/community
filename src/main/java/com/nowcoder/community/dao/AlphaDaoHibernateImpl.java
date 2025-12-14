package com.nowcoder.community.dao;

import org.springframework.stereotype.Repository;

// Bean名字默认为类名首字母小写，可以指定Bean名字
@Repository("alphaHibernate")
public class AlphaDaoHibernateImpl implements AlphaDao {
    @Override
    public String select() {
        return "Hibernate";
    }
}
