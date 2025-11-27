package com.ridsys.rsms.service;

import org.springframework.stereotype.Service;

@Service
public interface TextMessageService {
	String getCustomername();
    String getCustomerid();
    String getExpirydate();
    String getMobileno();
}
