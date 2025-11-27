package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.request.MsoUpdateRequest;

@Service
public interface MsoService {
	ResponseEntity<?> getMsoDetails();

	ResponseEntity<?> uploadMsoLogo(MultipartFile file);

	ResponseEntity<?> updateMso(MsoUpdateRequest mq);
	
	
}
