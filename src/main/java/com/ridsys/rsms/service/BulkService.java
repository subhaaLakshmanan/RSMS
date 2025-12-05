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
import javax.servlet.http.HttpServletResponse;

@Service
public interface BulkService {
	ResponseEntity<?> getBulkOperationFilterlist(String remarks, String date, int optype,String role,String username);

	ResponseEntity<?> getBulkOperationRefreshList(String remarks, int optype);

	ResponseEntity<?> uploadFirsttimeActivation(MultipartFile file, int packageid, int type, int plantype, String role,
			String plan, int retailerid,HttpServletRequest httprequest,String username);

	ResponseEntity<?> getPackageListForFirstTimeActivation(int type);

//	ResponseEntity<?>getDeactivationFilterlist(String remarks,String date);
//	
//	ResponseEntity<?>getDeactivationRefresh(String remarks);

	ResponseEntity<?> uploadFileforDeactivation(MultipartFile file, int type, String reason, String role,int retailerid,
			HttpServletRequest httprequest,String username);

	ResponseEntity<?> getAllBulkPackageListByOperatoridAndStatus(int operatorid, int status, int type,String role,String username);

	ResponseEntity<?> getAllBulkPackageListByFromdateTodateAndStatus(String fromdate, String todate, int status,
			int type,String role,String username);

	ResponseEntity<?> getAllBulkPackageListBySearchnameAndStatus(String searchname, int status, int type,String role,String username);

	ResponseEntity<?> BulkReactivationByOperatorid(int operatorid, int retailerid, int type, boolean status,
			String role, HttpServletRequest httprequest);

	ResponseEntity<?> RecurringlistByOperatorIdSearchname(int operatorid, String searchname, int type);

	ResponseEntity<?> BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist,boolean isrecurring);

	ResponseEntity<?> getExpirySubscriberDetailsByDatePackAndOperatorId(String fromdate, String todate, int packageid,
			int operatorid,String role,String username,int areaid,int streetid);

	ResponseEntity<?> bulkPackageUpdationConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
			int packageid, int operatorid,String role,int retailerid,HttpServletRequest request,String plan);

	ResponseEntity<?> bulkPackageUpdation(List<SubscriberDetails> selectedsublist, int packageid, String role, int opid,
			int plantype,String plan,int retailerid);

	ResponseEntity<?> getAddonlistByCastype(int castype);

	ResponseEntity<?> getAlacartelistByCasType(int castype);

	ResponseEntity<?> uploadFileForAddonAndAlacarteActivation(MultipartFile file, 
			List<String> selectedlist, String role, int type, boolean iscollected, int retailerid, int optype,double dueamount,double paidamount,String android_id,String device_id,int ui_type,String comments,
			int billtype,HttpServletRequest httprequest);

	ResponseEntity<?> uploadFileForSubscriptionExtend(MultipartFile file, String role, int days, int type, int optype,
			boolean iscollected, int retailerid,String comments,double dueamount,double paidamount,int bill_type,String android_id,String device_id,int ui_type,String username, HttpServletRequest httprequest);

	ResponseEntity<?> uploadFileForBaseChange(MultipartFile file, String role, int packageid, int type, int optype,
			int billtype, int retailerid, double paidamount, double dueamount,String comments,String android_id,String device_id,int ui_type,boolean iscollected, HttpServletRequest httprequest);

	ResponseEntity<?> getBulkPackageServiceStatus();

	ResponseEntity<?> StartOrStopBulkPackageService(boolean type);

	ResponseEntity<?> getLcochangeSubscriberList(int operatorid, int areaid, int streetid,String role,String username,String model,List<String>cartonbox);

	ResponseEntity<?> updateLcoChangeSubscriber(UpdateLcoChangeRequest lc, HttpServletRequest httprequest);

	ResponseEntity<?> getAreaChangeSubscriberList(int operatorid,String role,String username);

	ResponseEntity<?> updateAreaChangeSubscriber(UpdateAreaChangeRequest ac);

	ResponseEntity<?> uploadFileForSubscriptionCancel(MultipartFile file, String role, int type, int retailerid,
			int optype,String comments,String android_id,String device_id,int ui_type, HttpServletRequest httprequest,String username);

	ResponseEntity<?> uploadFileForBulkLcoTransfer(MultipartFile file, int operatorid, int areaid, int streetid,
			String role, int type, int retailerid, int optype,String username, HttpServletRequest httprequest);

	ResponseEntity<?> getPackageListBulkPackageUpdation(int castype);
	
	ResponseEntity<?>uploadFileforPackageUpdation(MultipartFile file, int type,String role,String username,int planid,String plan,int retailerid,HttpServletRequest httprequest);
	
	ResponseEntity<?>uploadFileforSmartcardRefresh(MultipartFile file,int retailerid,String role,int uploadtype,HttpServletRequest request);
	
	ResponseEntity<?>uploadFileBulkOperatorCreation(MultipartFile file,String role,String username,HttpServletRequest request);
	
	ResponseEntity<?> bulkFirsttimeActivation(List<String> smartcardlist, int packageid, int type, int plantype, String role,
			String plan, int retailerid,HttpServletRequest httprequest,String username);
	
	void getBulkQRDownload(int operatorid,int castype,int status,int retailerid,HttpServletResponse response);
	
	ResponseEntity<?>getCurrentProductList(String role,String username,String smartcard,int operatorid);
}
