package com.alipay.sofa.demo.client;

import com.alipay.sofa.demo.model.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * @author xueliu
 * @version FeignDemoController.java, v 0.1 2024-07-29 14:56 xueliu Exp $
 */
@RestController
@RequestMapping("/scclient")
public class FeignClientDemoController {

    @Autowired
    private DemoFeignClient demoFeignClient;

    @PostMapping("/feign/hello")
    public CommonResult<String> sayHello(@RequestParam("name")String name){
        String result;
        try {
            result = demoFeignClient.sayHello("xueliu");
        } catch (Exception e) {
            return CommonResult.buildFail(e.getMessage());
        }
        return CommonResult.buildSuccess(result);
    }


    @GetMapping("/feign/test")
    public CommonResult<String> test(){
        String result;
        try {
            result = demoFeignClient.test();
        } catch (Exception e) {
            return CommonResult.buildFail(e.getMessage());
        }
        return CommonResult.buildSuccess(result);
    }


    @FeignClient(value = "${provider.application.name}")
    public interface DemoFeignClient {

        @PostMapping(value = "/scserver/hello")
        String sayHello(@RequestParam("name")String name);

        @GetMapping(value = "/scserver/test")
        String test();
    }

}
