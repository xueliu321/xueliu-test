package com.alipay.sofa.demo.server;

import com.alipay.sofa.demo.HelloFacade;
import org.springframework.stereotype.Component;

/**
 * @author xueliu
 * @version HelloFacadeImpl.java, v 0.1 2024-07-29 14:40 xueliu Exp $
 */
@Component
public class HelloFacadeImpl implements HelloFacade {
    @Override
    public String sayHello(String name) {
        return "hello " + name;
    }

    @Override
    public String test() {
        return "test";
    }


}
