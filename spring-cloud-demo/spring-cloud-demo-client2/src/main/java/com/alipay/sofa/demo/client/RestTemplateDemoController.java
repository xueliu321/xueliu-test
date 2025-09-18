package com.alipay.sofa.demo.client;

import com.alipay.sofa.demo.model.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public CommonResult<String> sayHelloByRt(String name) {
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
}
