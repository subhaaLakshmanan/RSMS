package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.request.SubscriberCreateRequest;

@Service
public interface SubscriberService {
	ResponseEntity<?> createSubscriber(SubscriberCreateRequest sq);

	ResponseEntity<?> getsubscriberlist(String role, int status);

	ResponseEntity<?> getexpirysubscriberlist(int operatorid, String fromdate, String todate, int format, String role);

	ResponseEntity<?> getoperatorlist(String role);

	ResponseEntity<?> BulkSubscriberInsert(MultipartFile file, int operatorid, boolean isinsert);

	ResponseEntity<?> getarealistbyOperatorid(int operatorid);

	ResponseEntity<?> getstreetlistbyAreaid(int areaid);

	ResponseEntity<?> getAddressprooflist();

	ResponseEntity<?> getIdprooflist();

	ResponseEntity<?> getPackagePlanList();

	ResponseEntity<?> getActiveCasList();
	
	ResponseEntity<?>getSubDetailsBySubId(int subid);
	
	ResponseEntity<?>getSmartcardListBySubId(int subid);
	
	ResponseEntity<?>getSearchDetails(String searchname,String role);
}
