package com.alipay.sofa.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@ImportResource({"classpath*:META-INF/spring/*.xml"})
public class SpringCloudDemoClient2Application {
    public static void main(String[] args) {
        SpringApplication.run(SpringCloudDemoClient2Application.class, args);
    }
}
