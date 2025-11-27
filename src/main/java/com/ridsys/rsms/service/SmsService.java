package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface SmsService {
	
	ResponseEntity<?>sendPing4Sms(String opmobileno,String amount,int type,String custmobileno,String ip,String username);

	ResponseEntity<?>sendTextSms(String mobileno,String amount,int type,String customername,String remarks,String customerno,String VoucherNo,String curbal,String expirydate,String username,String ip);
}
