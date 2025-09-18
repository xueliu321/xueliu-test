package com.alipay.sofa.demo.server;


import com.alipay.sofa.demo.HelloFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author xueliu
 * @version TestController.java, v 0.1 2024-07-29 14:42 xueliu Exp $
 */
@RestController
@RequestMapping("/scserver")
public class TestController {

    @Autowired
    private HelloFacade helloFacade;

    @PostMapping("/hello")
    public String sayHello(@RequestParam(value = "name", required = false, defaultValue = "World") String name) throws Exception {
//        throw new Exception("test");
        return "instance1 " + helloFacade.sayHello(name);
    }

    @GetMapping("/test")
    public String test() {
        return "test4";
//        return helloFacade.test();
    }
}
