package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.ForceTuningDTO;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.models.ForceTuning;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.repository.ForceTuningRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ForceTuningService;

@Service
public class ForceTuningImpl implements ForceTuningService {
	@Autowired
	MsoMasterRepository msomasterRepository;
	private final RSMSAPI a;
	@Autowired
	private ForceTuningRepository forcetuningRepository;

	@Autowired
	public ForceTuningImpl(RSMSAPI a) {
		this.a = a;
	}

	public ResponseEntity<?> sendForce(ForceTuning forcetune) {
		String result = "";
		try {
			String id = "";
			String intend_to = "";
			if (forcetune.getIntendto().equals("1")) {
				id = "1";
				intend_to = "mso";
			}
			if (forcetune.getIntendto().equals("2")) {
				id = forcetune.getIntendid();
				intend_to = "cardonly";
			}
			if (forcetune.getIntendto().equals("3")) {
				id = String.valueOf(forcetune.getIntendid());
				intend_to = "lco";
			}
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			result = a.forcetuning(id, intend_to, msoid, password);

		} catch (Exception e) {
			System.out.print("Force Tune Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getForceTuningList() {
		List<ForceTuningDTO> forcelist = new ArrayList<>();
		try {
			forcelist = forcetuningRepository.getAllForceTuningData();
			if (forcelist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(forcelist);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
	}
}
