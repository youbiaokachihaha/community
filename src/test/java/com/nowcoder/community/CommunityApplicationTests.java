package com.nowcoder.community;

import com.nowcoder.community.service.AlphaService;
import com.nowcoder.community.dao.AlphaDao;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import java.text.SimpleDateFormat;
import java.util.Date;


@RunWith(SpringRunner.class)
@SpringBootTest
@ContextConfiguration(classes = CommunityApplication.class)
public class CommunityApplicationTests implements ApplicationContextAware {
    private ApplicationContext applicationContext;

    //获取IOC容器
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    @Test
    public void testApplicationContext() {
        System.out.println("ApplicationContext: " + applicationContext);
//        有两个实现类，不知道选哪个，所以报错，需要加上@Primary注解,指定
//        好处：调用的地方不用变，只需要再写一个实现类，加上@Primary注解，就可以了，依赖的是接口，而不是具体的实现类
        AlphaDao alphaDao = applicationContext.getBean(AlphaDao.class);
        System.out.println("AlphaDao: " + alphaDao.select());  //Mybatis

//         还想获取Hibernate 可以取名字，然后getBean("hibernate")
        alphaDao = applicationContext.getBean("alphaHibernate", AlphaDao.class);
        System.out.println("AlphaDao: " + alphaDao.select()); //Hibernate

    }

    @Test
    public void testBeanManagement() {
//    Bean只实例化一次，单例模式，可以使用@Scope注解指定,单例还是多例
        AlphaService alphaService = applicationContext.getBean(AlphaService.class);
        System.out.println("alphaService: " + alphaService);

//        AlphaService alphaService1 = applicationContext.getBean(AlphaService.class);
//        System.out.println("alphaService: " + alphaService1);
    }

    @Test
    public void testBeanConfig() {
        SimpleDateFormat simpleDateFormat = applicationContext.getBean(SimpleDateFormat.class);
        System.out.println("simpleDateFormat: " + simpleDateFormat.format(new Date())); //simpleDateFormat: 2025-05-03 21:18:08

    }

    //    依赖注入，自动装配，不需要在xml配置bean，直接在类上加注解，自动注入
    //    如果不想注入Mybatis，可以加上@Qualifier注解，指定Bean的名字，
    @Autowired
    @Qualifier("alphaHibernate")
    private AlphaDao alphaDao;

    @Autowired
    private AlphaService alphaService;

    @Autowired
    private SimpleDateFormat simpleDateFormat;

    @Test
    public void testDI() {
        System.out.println("alphaDao: " + alphaDao); //com.nowcoder.community.dao.AlphaDaoMybaitisImpl@33e3bd2e ,加了@Qualifier注解，指定Bean的名字 输出alphaDao: com.nowcoder.community.dao.AlphaDaoHibernateImpl@27e44e9c
        System.out.println("alphaService1: " + alphaService); //alphaService1: com.nowcoder.community.Service.AlphaService@634e1b39
        System.out.println("simpleDateFormat: " + simpleDateFormat); //simpleDateFormat: java.text.SimpleDateFormat@4f76f1a0

    }
}