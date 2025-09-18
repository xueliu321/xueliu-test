/*
 * Copyright 2013-2023 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.alipay.sofa.demo.client;

import com.alipay.sofa.demo.model.CommonResult;
//import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


/**
 * Example of responsive discovery client.
 *
 * @author fangjian0423, MieAh
 */
//@RestController
//public class WebClientController {
//
//	@Resource
//	private WebClient.Builder webClientBuilder;
//
//	@Value("${provider.application.name}")
//	private String provider;
//
//	@PostMapping("/web/hello")
//	public Mono<CommonResult<Object>> sayHelloByWebClient(@RequestParam("name") String name) {
//		return doCall("hello", name)
//				.map(result -> CommonResult.buildSuccess(result))
//				.onErrorReturn(CommonResult.buildFail("Error occurred"));
//	}
//
//	private Mono<String> doCall(String method, Object body) {
//		String url = String.format("http://%s/scserver/%s", provider, method);
//
//		return webClientBuilder.build()
//				.post()
//				.uri(url)
//				.retrieve()
//				.bodyToMono(String.class);
//	}
//
//}
