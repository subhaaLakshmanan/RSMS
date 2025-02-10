package com.ridsys.rsms.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.request.SmartcardAllocationInventoryRequest;

@Service
public interface SmartcardAllocationService {
	ResponseEntity<?> getnotallocatedsmartcardlist(String role);

	ResponseEntity<?> getallocatedsmartcardlist(String role);

	ResponseEntity<?> getNotallocatedsmartcarddetails(int id);

	ResponseEntity<?> allocatesmartcard(List<String> smartcardlist, boolean isemi, double totalamount, int operatorid);

	ResponseEntity<?> updateNotAllocatedSmartcard(int id, String smartcard, String boxid);

//	ResponseEntity<?>uploadsmartcardallocation(SmartcardAllocationInventoryRequest sq);
	ResponseEntity<?> uploadsmartcardallocation(int operatorid, int castype, boolean isupload, MultipartFile file,
			boolean type);

	ResponseEntity<?> createnewsmartcardallocation(int castype, int operatorid, String smartcard, String boxid);

	ResponseEntity<?> getallocatedSmartcardSearchDetails(String searchid, int opid, String role);

	ResponseEntity<?> getDeallocatedSmartcardList(String role);

	ResponseEntity<?> deleteDeallocatedSmartcard(int id);

	ResponseEntity<?> smartcarddeallocation(List<Integer> id);

	ResponseEntity<?> getsmartcardreallocationlist(String role);

	ResponseEntity<?> smartcardReallocation(List<String> id, int operatorid, boolean isemi, double totalamount);

	ResponseEntity<?> getsmartcardallocsubscriberlist();

	ResponseEntity<?> getOperatorwiseSublist(int opid);

	ResponseEntity<?> getsubscriberlist(int opid);

	ResponseEntity<?> allocateSmartcardtoSubcriber(int subid, List<Integer> id, int operatorid);

	ResponseEntity<?> getAllsmartcardForSetDefectivesmartcard();

	ResponseEntity<?> setdefectivesmartcard(List<Integer> id, String remarks);

	ResponseEntity<?> replacesmartcard(int id, String smartcard, String boxid);

	ResponseEntity<?> uploadUnpairSmartCard(MultipartFile file, boolean optype, int castype);

	ResponseEntity<?> unpairSmartCard(String id, int castype);

	ResponseEntity<?> unpairBoxId(String id, int castype);

	ResponseEntity<?> getcasListforUnpair();

	ResponseEntity<?> getAllocationMsoSmartcardListByCastype(int castype);

	ResponseEntity<?> cartonBoxUpload(MultipartFile file);

	ResponseEntity<?> getCottonBoxList(String model);

	ResponseEntity<?> getCartonBoxDetails(String model, List<String> cartonbox);

	ResponseEntity<?> UploadCartonBox(boolean isemi, double dueamount, int operatorid, int type, String subscribername,
			int areaid, int streetid, int packageid, int days, List<String> selectedlist, String role, String username,
			HttpServletRequest httprequest);

	ResponseEntity<?> getAllCartonBoxList();

	ResponseEntity<?> getEmiDetails();
}
