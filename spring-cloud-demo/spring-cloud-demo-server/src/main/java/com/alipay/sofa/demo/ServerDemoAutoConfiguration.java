package com.alipay.sofa.demo;

import com.alibaba.cloud.nacos.NacosDiscoveryProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.*;

/**
 * @author xueliu
 * @version DemoServerAutoConfiguration.java, v 0.1 2024/8/27 09:55 xueliu Exp $
 */
@Configuration
public class ServerDemoAutoConfiguration {
    @Bean
    public NacosDiscoveryProperties nacosProperties() {
        NacosDiscoveryProperties nacosDiscoveryProperties = new NacosDiscoveryProperties();
        Map<String, String> metadata = nacosDiscoveryProperties.getMetadata();
        metadata.put("testLabel", "4");
        return nacosDiscoveryProperties;
    }
//
//    @Bean
//    public HandlerExceptionResolver customHandlerExceptionResolver() {
//        return new CustomExceptionHandler();
//    }


}
