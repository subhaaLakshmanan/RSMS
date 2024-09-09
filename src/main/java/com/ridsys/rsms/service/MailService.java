package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.MailRequest;

@Service
public interface MailService {
ResponseEntity<?>sendmail(MailRequest mq);
ResponseEntity<?>getMailList();
ResponseEntity<?>getMail(Long id);
ResponseEntity<?>resendmail(Long id);
}
