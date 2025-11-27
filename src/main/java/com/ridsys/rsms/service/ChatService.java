package com.ridsys.rsms.service;



import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.OpenAIRequest;
import com.ridsys.rsms.responce.OpenAIResponse;


@Service
public class ChatService {
	 private final OpenAIFeignClient openAIFeignClient;

	    public ChatService(OpenAIFeignClient openAIFeignClient) {
	        this.openAIFeignClient = openAIFeignClient;
	    }

	    public String ask(String userPrompt) {
	        // Prepare the message list
	        List<OpenAIRequest.Message> messages = Arrays.asList(
	            new OpenAIRequest.Message("user", userPrompt)
	        );

	        // Create the OpenAI request
	        OpenAIRequest request = new OpenAIRequest("openai/gpt-3.5-turbo", messages);

	        // Send the request and get the response
	        OpenAIResponse response = openAIFeignClient.chat(request);

	        // Extract and return the content from the first choice
	        return response.getChoices().get(0).getMessage().getContent();
	    }
}
