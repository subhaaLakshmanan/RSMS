package com.ridsys.rsms.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
public class OpenAIRequest {
	
	 private String model;
	    private List<Message> messages;
	    private double temperature = 0.7;

	    public OpenAIRequest() {}

	    public OpenAIRequest(String model, List<Message> messages) {
	        this.model = model;
	        this.messages = messages;
	    }

	    @Data
	    public static class Message {
	        private String role;
	        private String content;

	        public Message() {}

	        public Message(String role, String content) {
	            this.role = role;
	            this.content = content;
	        }
	    }

}
