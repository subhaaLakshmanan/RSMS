package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.request.UpdateAreaChangeRequest;
import com.ridsys.rsms.request.UpdateLcoChangeRequest;

import javax.servlet.http.HttpServletRequest;

@Service
public interface BulkService {
	ResponseEntity<?> getBulkOperationFilterlist(String remarks, String date, int optype);

	ResponseEntity<?> getBulkOperationRefreshList(String remarks, int optype);

	ResponseEntity<?> uploadFirsttimeActivation(MultipartFile file, int packageid, int type, int plantype, String role,
			String plan, int retailerid,HttpServletRequest httprequest);

	ResponseEntity<?> getPackageListForFirstTimeActivation(int type);

//	ResponseEntity<?>getDeactivationFilterlist(String remarks,String date);
//	
//	ResponseEntity<?>getDeactivationRefresh(String remarks);

	ResponseEntity<?> uploadFileforDeactivation(MultipartFile file, int type, String reason, String role,int retailerid,
			HttpServletRequest httprequest);

	ResponseEntity<?> getAllBulkPackageListByOperatoridAndStatus(int operatorid, int status, int type);

	ResponseEntity<?> getAllBulkPackageListByFromdateTodateAndStatus(String fromdate, String todate, int status,
			int type);

	ResponseEntity<?> getAllBulkPackageListBySearchnameAndStatus(String searchname, int status, int type);

	ResponseEntity<?> BulkReactivationByOperatorid(int operatorid, int retailerid, int type, boolean status,
			String role, HttpServletRequest httprequest);

	ResponseEntity<?> RecurringlistByOperatorIdSearchname(int operatorid, String searchname, int type);

	ResponseEntity<?> BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist,boolean isrecurring);

	ResponseEntity<?> getExpirySubscriberDetailsByDatePackAndOperatorId(String fromdate, String todate, int packageid,
			int operatorid);

	ResponseEntity<?> bulkPackageUpdationConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
			int packageid, int operatorid);

	ResponseEntity<?> bulkPackageUpdation(List<SubscriberDetails> selectedsublist, int packageid, String role, int opid,
			int plantype);

	ResponseEntity<?> getAddonlistByCastype(int castype);

	ResponseEntity<?> getAlacartelistByCasType(int castype);

	ResponseEntity<?> uploadFileForAddonAndAlacarteActivation(MultipartFile file, 
			List<String> selectedlist, String role, int type, boolean iscollected, int retailerid, int optype,
			HttpServletRequest httprequest);

	ResponseEntity<?> uploadFileForSubscriptionExtend(MultipartFile file, String role, int days, int type, int optype,
			boolean iscollected, int retailerid, HttpServletRequest httprequest);

	ResponseEntity<?> uploadFileForBaseChange(MultipartFile file, String role, int packageid, int type, int optype,
			int billtype, int retailerid, double paidamount, double dueamount, HttpServletRequest httprequest);

	ResponseEntity<?> getBulkPackageServiceStatus();

	ResponseEntity<?> StartOrStopBulkPackageService(boolean type);

	ResponseEntity<?> getLcochangeSubscriberList(int operatorid, int areaid, int streetid);

	ResponseEntity<?> updateLcoChangeSubscriber(UpdateLcoChangeRequest lc, HttpServletRequest httprequest);

	ResponseEntity<?> getAreaChangeSubscriberList(int operatorid);

	ResponseEntity<?> updateAreaChangeSubscriber(UpdateAreaChangeRequest ac);

	ResponseEntity<?> uploadFileForSubscriptionCancel(MultipartFile file, String role, int type, int retailerid,
			int optype, HttpServletRequest httprequest);

	ResponseEntity<?> uploadFileForBulkLcoTransfer(MultipartFile file, int operatorid, int areaid, int streetid,
			String role, int type, int retailerid, int optype, HttpServletRequest httprequest);

	ResponseEntity<?> getPackageListBulkPackageUpdation(int castype);

}
