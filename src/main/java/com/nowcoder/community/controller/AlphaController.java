package com.nowcoder.community.controller;

import com.nowcoder.community.service.AlphaService;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.PrintWriter;
import java.util.*;

@Controller
public class AlphaController {
    @RequestMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @Autowired
    private AlphaService alphaService;


    @RequestMapping("/alphaData")
    @ResponseBody
    public String getData() {
        return alphaService.find();
    }

    @RequestMapping("/http")
    public void http(HttpServletRequest request, HttpServletResponse response) {
//        获取请求数据
        System.out.println(request.getMethod());
        System.out.println(request.getContextPath());
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String name = headerNames.nextElement();
            String value = request.getHeader(name);
            System.out.println(name + ":" + value);
        }
        System.out.println(request.getParameter("code"));

        //      返回响应数据
        response.setContentType("text/html;charset=utf-8");
        try (PrintWriter writer = response.getWriter()) {
            writer.write("这是响应数据");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //    get请求 /students?current=1&limit=10
    @RequestMapping(path = "/students", method = RequestMethod.GET)
    @ResponseBody
    public String getStudent(@RequestParam(name = "current", required = false, defaultValue = "1") int current,
                             @RequestParam(name = "limit", required = false, defaultValue = "10") int limit) {
        System.out.println(current);
        System.out.println(limit);
        return "张三";
    }

    //    /students/123
    @RequestMapping(path = "/students/{id}", method = RequestMethod.GET)
    @ResponseBody
    public String getStudent(@PathVariable("id") int id) {
        System.out.println(id);
        return "张三";
    }

    //    Post请求
    @RequestMapping(path = "/alpha/students", method = RequestMethod.POST)
    @ResponseBody
    public String addStudent(@RequestParam("name") String name,
                             @RequestParam("age") int age) {
        System.out.println(name);
        System.out.println(age);
        return "success";
    }

    //    响应html数据
    @RequestMapping(path = "/teacher", method = RequestMethod.GET)
    public ModelAndView getTeacher() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("name", "张三");
        modelAndView.addObject("age", 30);
        modelAndView.setViewName("/demo/view");
        return modelAndView;
    }

    // 返回view 并添加数据
    @RequestMapping(path = "/school", method = RequestMethod.GET)
    public String getSchool(Model model) {
        model.addAttribute("name", "学校");
        model.addAttribute("age", 30);
        return "/demo/view";
    }

    //    响应json数据，异步请求
    //    Java对象-》json字符串-》JS对象
    @RequestMapping(path = "/emp", method = RequestMethod.GET)
    @ResponseBody
    public Map<String, Object> getEmployee() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "张三");
        map.put("age", 30);
        return map;
    }
    @RequestMapping(path = "/emps", method = RequestMethod.GET)
    @ResponseBody
    public List<Map<String, Object>> getEmployees() {
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        map.put("name", "张三");
        map.put("age", 30);
        list.add(map);
        map.put("name", "李四");
        map.put("age", 20);
        list.add(map);
        map.put("name", "王五");
        map.put("age", 25);
        list.add(map);
        return list;
    }
}