package com.ridsys.rsms.service;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.MessageRequest;

@Service
public interface MessageService {
ResponseEntity<?>sendmessage(MessageRequest mq);
ResponseEntity<?>getMessagelist();
ResponseEntity<?>getMessage(int id);
ResponseEntity<?>resendMessage(int id);
ResponseEntity<?>stopMessage(int id);
}
