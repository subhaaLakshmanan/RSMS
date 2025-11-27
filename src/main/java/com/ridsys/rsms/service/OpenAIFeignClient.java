package com.ridsys.rsms.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;

import com.ridsys.rsms.request.OpenAIRequest;
import com.ridsys.rsms.responce.OpenAIResponse;
import com.ridsys.rsms.security.OpenAIClientConfig;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@FeignClient(name = "openai", url = "https://openrouter.ai/api", configuration = OpenAIClientConfig.class)
public interface OpenAIFeignClient {
	@PostMapping(value = "/v1/chat/completions", consumes = MediaType.APPLICATION_JSON_VALUE)
    OpenAIResponse chat(@RequestBody OpenAIRequest request);
}
