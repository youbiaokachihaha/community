package com.nowcoder.community.dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository
@Primary
public class AlphaDaoMybaitisImpl implements AlphaDao {
    @Override
    public String select() {
        return "Mybaits";
    }
}
