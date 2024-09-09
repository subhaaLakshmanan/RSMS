package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface AreaMstService {
	ResponseEntity<?> getallarealist();
}
