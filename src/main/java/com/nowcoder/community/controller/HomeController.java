package com.nowcoder.community.controller;

import com.nowcoder.community.entity.DiscussPost;
import com.nowcoder.community.entity.Page;
import com.nowcoder.community.service.DiscussPostService;
import com.nowcoder.community.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private DiscussPostService discussPostService;

    @RequestMapping(path = "/index", method = RequestMethod.GET)
    public String getIndexPage(Model model, Page page) {
        //   方法调用前，springmvc会自动实例化Model和Page，
        //   并将page注入model，我们就可以在thymeleaf中直接访问page的属性了
        page.setRows(discussPostService.findDiscussPostsRows(0));
        page.setPath("/index");

        //    查询用户的帖子
        List<DiscussPost> list = discussPostService.findDiscussPosts(0, page.getOffset(), page.getLimit());
        List<Map<String, Object>> discussPosts = new ArrayList<Map<String, Object>>();
        if (list != null) {
            for (DiscussPost post : list) {
                Map<String, Object> map = new HashMap<String, Object>();
                map.put("post", post);
                map.put("user", userService.findUserById(post.getUserId()));
                discussPosts.add(map);
            }
        }
//        System.out.println(discussPosts);
        model.addAttribute("discussPosts", discussPosts);
        return "/index";
    }
}
