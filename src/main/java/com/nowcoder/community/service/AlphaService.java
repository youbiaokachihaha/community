package com.nowcoder.community.service;

import com.nowcoder.community.dao.AlphaDao;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * AlphaService
 *
 * @author nowcoder
 * description: bean管理初始化与销毁
 */

//    Bean只实例化一次，可以通过scope属性设置实例化策略，默认为singleton，即容器中只会存在一个实例，每次获取都是同一个实例。可以设置为prototype，每次获取都会创建一个新的实例。
@Service
//@Scope("prototype")
public class AlphaService {
    public AlphaService() {
        System.out.println("实例化AlphaService");
    }

    @PostConstruct
    public void init() {
//         初始化bean，在构造器之后执行
        System.out.println("初始化AlphaService");
    }

    @PreDestroy
    public void destroy() {
//         销毁bean，在容器关闭时执行
        System.out.println("销毁AlphaService");
    }

    @Autowired
    private AlphaDao alphaDao;

    public String find() {
        return alphaDao.select();
    }
}