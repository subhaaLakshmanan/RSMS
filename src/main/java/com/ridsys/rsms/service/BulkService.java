package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface BulkService {
	ResponseEntity<?> getFirstimeActivationFilterlist(String remarks, String date);
	
	ResponseEntity<?>getFirstimeActivationRefresh(String remarks);
	
	ResponseEntity<?>uploadFirsttimeActivation(MultipartFile file,int packageid,int days,int type,String role,String plan);
	
	ResponseEntity<?>getPackageListForFirstTimeActivation(int type);

}
