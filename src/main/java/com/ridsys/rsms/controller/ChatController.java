package com.ridsys.rsms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.service.ChatService;

@RestController
@RequestMapping("/chat")
public class ChatController {
	  private final ChatService chatService;

	    public ChatController(ChatService chatService) {
	        this.chatService = chatService;
	    }

	    @GetMapping
	    public ResponseEntity<String> ask(@RequestParam String prompt) {
	        String answer = chatService.ask(prompt);
	        return ResponseEntity.ok(answer);
	    }
}
