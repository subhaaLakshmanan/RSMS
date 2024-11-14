package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.request.CasMasterCreateRequest;
import com.ridsys.rsms.request.CasMasterUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.CasService;
import com.ridsys.rsms.service.IsactiveService;

@Service
public class CasServiceImpl implements CasService {
	@Autowired
	private CasMasterRepository casmasterRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private MasterRepository masterRepository;

	@Override
	public ResponseEntity<?> getallcaslist() {
		return new ResponseEntity<List<CasMaster>>(casmasterRepository.findallisactive(), HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getAllCasList() {
		List<CasMaster> list = new ArrayList<>();
		try {

			list = casmasterRepository.findAllCasMaster();
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> createCas(CasMasterCreateRequest cc) {
		try {
			if (allInputsValid(cc)) {
				Integer ucount = casmasterRepository.getCountByUsername(cc.getUname());
				Integer ccount = casmasterRepository.getCountByCasname(cc.getCasname());
				Integer idcount = casmasterRepository.getCountByCasId(cc.getId());

				if (ucount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Uname is already exists"));
				}
				if (ccount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Casname is already exists"));
				}
				if (idcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse(" Given cas is already exists"));

				}

				CasMaster cm = new CasMaster(cc.getCasname(), cc.getUname(), cc.getPassword(), cc.getReferenceurl(),
						cc.getVendor(), cc.getAddress(), cc.getWebsite(), cc.getEmail(), cc.getContactno(),
						is.true_isactive, Dateformat.getcurrentdatetime(), cc.getId());
				casmasterRepository.save(cm);

				System.out.println("password:" + cc.getPassword());

				Master m = new Master(cc.getPassword(), Dateformat.getcurrentdatetime(), cc.getServerip(),
						String.valueOf(cc.getServerport()), is.groupid, is.duration, is.repeatfor, is.repeatfor,
						is.xmlpath, is.true_isactive, casmasterRepository.getMaxId());
				masterRepository.save(m);

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Cas master Created Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private boolean allInputsValid(CasMasterCreateRequest cc) {
		return cc.getCasname() != null && cc.getUname() != null && cc.getPassword() != null && cc.getAddress() != null
				&& cc.getVendor() != null && cc.getReferenceurl() != null && cc.getWebsite() != null
				&& cc.getEmail() != null && cc.getContactno() != null && cc.getServerip() != null
				&& cc.getServerport() != null && cc.getSmartcardlength() != null && cc.getBoxidlength() != null
				&& cc.getPassword() != null && cc.getSmartcardlength() != 0 && cc.getBoxidlength() != 0
				&& cc.getId() != 0;
	}

	@Override
	public ResponseEntity<?> updateCas(CasMasterUpdateRequest cc) {
		try {

			if (allUpdateInputValid(cc)) {

				CasMaster cm = casmasterRepository.getByCasType(cc.getId());
				if (cm == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given is cas not available"));
				}

				int ucount = casmasterRepository.getCountByUsernameAndId(cc.getUname(), cc.getId());
				if (ucount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Username is already exists"));
				}
				int ccount = casmasterRepository.getCountByCasnameAndId(cc.getCasname(), cc.getId());
				if (ccount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Casname is already exists"));
				}

				cm.setAddress(cc.getAddress());
				cm.setCasname(cc.getCasname());
				cm.setEmail(cc.getEmail());
				cm.setReferenceurl(cc.getReferenceurl());
				cm.setWebsite(cc.getWebsite());
				cm.setContactno(cc.getContactno());
				cm.setIsactive(cc.getIsactive());
				cm.setVendor(cc.getVendor());
				cm.setUsername(cc.getUname());
				cm.setPassword(cc.getPassword());
				cm.setUpdateddate(Dateformat.getCurrentDatetime());
				casmasterRepository.save(cm);

				masterRepository.UpdateMaster(cc.getServerip(), String.valueOf(cc.getServerport()), cc.getBoxidlength(),
						cc.getSmartcardlength(), cc.getId());

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Cas master Updated Successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private boolean allUpdateInputValid(CasMasterUpdateRequest cc) {
		return cc.getCasname() != null && cc.getContactno() != null && cc.getAddress() != null && cc.getEmail() != null
				&& cc.getIsactive() != null && cc.getAddress() != null && cc.getBoxidlength() != null
				&& cc.getBoxidlength() != 0 && cc.getSmartcardlength() != null && cc.getSmartcardlength() != 0
				&& cc.getPassword() != null && cc.getUname() != null && cc.getReferenceurl() != null
				&& cc.getWebsite() != null && cc.getServerip() != null && cc.getServerport() != null
				&& cc.getVendor() != null && cc.getId() != 0;
	}

	@Override
	public ResponseEntity<?> activeORDeactiveCas(List<Integer> id, boolean type) {
		boolean result = is.false_isactive;
		try {
			if (id == null || id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one cas"));
			}
			for (Integer c : id) {
				if (casmasterRepository.updateIsactive(c, type) > 0) {
					result = is.true_isactive;
				} else {
					result = is.false_isactive;
				}
			}
			if (result) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Casmaster Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Casmaster Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

}
