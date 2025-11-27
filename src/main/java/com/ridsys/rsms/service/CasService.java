package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.request.CasMasterCreateRequest;
import com.ridsys.rsms.request.CasMasterUpdateRequest;

public interface CasService {
	ResponseEntity<?> getallcaslist(String role);
	
	ResponseEntity<?>getAllCasList();

	ResponseEntity<?> createCas(CasMasterCreateRequest cc);

	ResponseEntity<?> updateCas(CasMasterUpdateRequest cc);
	
	ResponseEntity<?>activeORDeactiveCas(List<Integer> id,boolean type);
}
