package com.ridsys.rsms.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.service.AreaMstService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class AreaMstServiceImpl implements AreaMstService {
	@Autowired
	AreaMstRepository areamstRepository;

	public ResponseEntity<?> getallarealist() {
		IsactiveService iss = new IsactiveService();
		return new ResponseEntity<List<AreaMst>>(areamstRepository.getallactiveArea(iss.false_isactive), HttpStatus.OK);
	}
}
