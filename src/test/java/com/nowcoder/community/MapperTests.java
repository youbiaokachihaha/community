package com.nowcoder.community;

import com.nowcoder.community.dao.DiscussPostMapper;
import com.nowcoder.community.dao.UserMapper;
import com.nowcoder.community.entity.DiscussPost;
import com.nowcoder.community.entity.User;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@ContextConfiguration(classes = CommunityApplication.class)
public class MapperTests {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private DiscussPostMapper discussPostMapper;

    @Test
    public void testSelectById() {
        User user = userMapper.selectById(101);
        System.out.println(user);

        User user1 = userMapper.selectByName("nowcoder11");
        System.out.println(user1);

        User user2 = userMapper.selectByEmail("nowcoder11@sina.com");
        System.out.println(user2);


    }

    @Test
    public void testInsertUser() {
        User user3 = new User();
        user3.setUsername("test");
        user3.setPassword("123456");
        user3.setSalt("abc");
        user3.setEmail("test@qq.com");
        user3.setHeaderUrl("http://image.nowcoder.com/head/101.png");
        user3.setCreateTime(new Date());
        int rows = userMapper.insertUser(user3);
        System.out.println(rows);

        User user = userMapper.selectById(user3.getId());
        System.out.println(user);
    }

    @Test
    public void testUpdateUser() {
        int rows = userMapper.updateStatus(150, 1);
        System.out.println(rows);
        rows = userMapper.updateHeaderUrl(150, "http://image.nowcoder.com/head/102.png");
        System.out.println(rows);
    }

    @Test
    public void testUpdateHeaderUrl() {

    }

    @Test
    public void testSelectDiscussPosts() {
        List<DiscussPost> list = discussPostMapper.selectDiscussPosts(149, 0, 10);
        for (DiscussPost post : list) {
            System.out.println(post);
        }
        int rows = discussPostMapper.selectDiscussPostRows(149);
        System.out.println(rows);
    }
}
