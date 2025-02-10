package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.models.ForceTuning;

@Service
public interface ForceTuningService {
	ResponseEntity<?> sendForce(ForceTuning ft);

	ResponseEntity<?> getForceTuningList();
}
