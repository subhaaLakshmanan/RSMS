package com.ridsys.rsms.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.service.CasService;

@Service
public class CasServiceImpl implements CasService {
	@Autowired
	CasMasterRepository casmasterRepository;

	public ResponseEntity<?> getallcaslist() {
		return new ResponseEntity<List<CasMaster>>(casmasterRepository.findallisactive(), HttpStatus.OK);
	}
}
