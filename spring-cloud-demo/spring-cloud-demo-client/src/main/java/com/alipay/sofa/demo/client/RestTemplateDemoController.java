package com.alipay.sofa.demo.client;

import com.alibaba.csp.sentinel.EntryType;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alipay.sofa.demo.model.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * @author xueliu
 * @version RestTemplateDemoController.java, v 0.1 2024-07-29 14:56 xueliu Exp $
 */
@RestController
@RequestMapping("/scclient")
public class RestTemplateDemoController {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${provider.application.name}")
    private String provider;

    @PostMapping("/rt/hello")
    public CommonResult<String> sayHelloByRt(@RequestParam("name") String name) {
        String result;
        try {
            result = doCall("hello", name, HttpMethod.POST, String.class, provider);
        } catch (Exception e) {
            return CommonResult.buildFail(e.getMessage());
        }
        return CommonResult.buildSuccess(result);
    }

    private <T> T doCall(String method, Object body, HttpMethod httpMethod, Class<T> returnClass, String provider) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromUriString("http://" + provider + "/scserver/" + method)
                .queryParam("name", "xueliu");
        HttpEntity<?> entity = new HttpEntity<>(body);
        ResponseEntity<T> exchange = restTemplate.exchange(builder.build().encode().toUri(), httpMethod, entity, returnClass);
        return exchange.getBody();
    }

    @RequestMapping("/testDegrade0")
    public String testDegrade0(@RequestParam("name") String name){
        if("1".equalsIgnoreCase(name)){
            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return name;
    }

    int a = 0;
    @RequestMapping("/testDegrade1")
    public String testDegrade1(){

        a ++ ;
        if(a % 3 == 0){
            //模拟异常
            throw new RuntimeException("请求取余数为0了");
        }
        return "success";
    }

    @SentinelResource(value = "testDegrade2", entryType = EntryType.OUT, fallback = "myFallback", blockHandler = "myBlockHandler")
    @RequestMapping("/testDegrade2")
    public String testDegrade2(){
        a++ ;
        if(a % 3 == 0){
            throw new RuntimeException("请求取余数为0了");
        }
        return "success";
    }

    public String myFallback(Throwable throwable) {
        return "进入myFallback逻辑 业务异常";
    }

    public String myBlockHandler(BlockException blockException) {
        return "进入myBlockHandler逻辑";
    }
}
