package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.responce.OperatorStreamDataResponse;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Service
public interface SubscriberService {
	ResponseEntity<?> createSubscriber(SubscriberCreateRequest sq);

	ResponseEntity<?> getsubscriberlist(String role, int status);

	ResponseEntity<?> getexpirysubscriberlist(int operatorid, String fromdate, String todate, int format, String role,String username,int areaid,int streetid);

	ResponseEntity<?> getoperatorlist(String role);

	ResponseEntity<?> BulkSubscriberInsert(MultipartFile file, int operatorid, boolean isinsert, String role);

	ResponseEntity<?> getarealistbyOperatorid(int operatorid, String role, String username);

	ResponseEntity<?> getstreetlistbyAreaid(int areaid);

	ResponseEntity<?> getAddressprooflist();

	ResponseEntity<?> getIdprooflist();

	ResponseEntity<?> getPackagePlanList();

	ResponseEntity<?> getActiveCasList(String role);

	ResponseEntity<?> getSubDetailsBySubId(int subid);

	ResponseEntity<?> getSmartcardListBySubId(int subid,String role);

	ResponseEntity<?> getSearchDetails(String searchname, String role, String username);

	ResponseEntity<?> getNewSubscriberDetails(int subid,String role);

	ResponseEntity<?> UpdateSubscriberDetails(SubscriberEditRequest subedit);

	ResponseEntity<?> getNotallocatedSmartcardListByOpidAndCastype(int operatorid, int castype);

	ResponseEntity<?> getBoxidBySmartcard(String smartcard);

	ResponseEntity<?> addSmartcardToSubscriber(int operatorid, int castype, String smartcard, String boxid, int subid);

	ResponseEntity<?> transferLcoToSubscriber(int operatorid, int areaid, int streetid, int subid,
			boolean withsubscription, String role, int retailerid, int type,String android_id,String device_id,int ui_type,String comments ,String username,HttpServletRequest httprequest);

	ResponseEntity<?> getNotInOperatorList(int operatorid);

	ResponseEntity<?> UpdateLoginDetails(int subid, boolean islock, String password, String username,String role);

	ResponseEntity<?> getQuickOperationDetailsBySearchName(String searchname, String role,String username);

	ResponseEntity<?> getQuickOperationDetailsBySmartcard(String smartcard, String role,String username);

	ResponseEntity<?> getAllBaselistbyOperatorIdCastypeAndType(int operatorid, int castype, int type, String role);

	ResponseEntity<?> getAllBaselistByExceptPackId(int operatorid, int castype, int type, int packageid, String role);

	ResponseEntity<?> getPlanTypeList();

	ResponseEntity<?> getFirstTimeActivationConfirmation(int packageid, int plantype, String plan, String smartcard,
			String role, int type, int retailerid, HttpServletRequest httprequest);

	ResponseEntity<?> FirstTimeActivationOfCard(int packageid, int plantype, String plan, String smartcard, String role,
			String username, int billtype, double paidamount, double dueamount, int type, int retailerid,String comments,String andoridid,String deviceid,int uitype,boolean iscollected,
			HttpServletRequest httprequest);

	ResponseEntity<?> ActivationOfCard(int packageid, int plantype, String plan, String smartcard, String role,
			String username, int billtype, double paidamount, double dueamount, int type,String comments,String android_id,String device_id,int ui_type,boolean iscollected,
			int retailerid,HttpServletRequest httprequest);

	ResponseEntity<?> RefreshSmartcard(String smartcard, String role, Integer retailerid, Integer type,
			HttpServletRequest httprequest);

	ResponseEntity<?> DeactivationSmartcard(String smartcard, String role, String username, int type,
			HttpServletRequest httprequest);

	ResponseEntity<?> BlockSmartcard(String smartcard, String role, String username, int type, String reason,
			HttpServletRequest httprequest);

	ResponseEntity<?> CancelSubscriptionSmartcardDetails(String smartcard, String role, String username, int retailerid,
			HttpServletRequest request);

	ResponseEntity<?> CancelSmartcard(String smartcard, String role, String username, int type, int retailerid,String android_id,String device_id,String comments,int ui_type,
			HttpServletRequest httprequest);

	ResponseEntity<?> PinChange(String smartcard, String role, int type, int retailerid, int pinnumber,
			HttpServletRequest httprequest);

	ResponseEntity<?> PvrChange(String smartcard, String role, int type, int retailerid, boolean pvrstatus,
			HttpServletRequest httpreques);

	ResponseEntity<?> SendMessage(String smartcard, String role, String duration, String timegap, String repeatfor,
			String message, boolean forcemessage);

	ResponseEntity<?> DeleteForceMessage(String smartcard, String role);

	ResponseEntity<?> ForceTuning(String smartcard);

	ResponseEntity<?> checkLoginCredentials(String username, String password, int type);

	ResponseEntity<?> GetSubscriberIdListByOperatorId(int operatorid,int subid);

	ResponseEntity<?> LcoTransferSmartcard(String role, int operatorid, int newsubid, boolean withsubscription,
			String smartcard, int retailerid, int type, String android_id,String device_id,int ui_type,String comments,HttpServletRequest httprequest,String username);

	ResponseEntity<?> BoxidChange(String smartcard, String boxid, String role, Integer retailerid, Integer type,
			HttpServletRequest httprequest);

	ResponseEntity<?> SmartcardSuspend(String smartcard, String role, int retailerid, int type, String reason,
			String username, HttpServletRequest httprequest);

	ResponseEntity<?> SmartcardResume(String smartcard, String role, int retailerid, int type, String username,
			HttpServletRequest httpRequest);

	ResponseEntity<?> ReactivationofSmartcard(String smartcard, String role, int retailerid, int type, String username,
			HttpServletRequest httrequest);

	ResponseEntity<?> getChannellistByPackageIdAndProductType(int packageid, int producttype);

	ResponseEntity<?> getPdfBillReport(String smartcard, int subid, String role, HttpServletResponse httpresponse);

	ResponseEntity<?> getPdfSmartcardRechargeReport(String smartcard, HttpServletResponse httpresponse);

	ResponseEntity<?> SubscriberRechargeDetails(int subid, String input, HttpServletResponse httpresponse);

	ResponseEntity<?> getCasformReport(int subid, HttpServletResponse httpresponse);

	ResponseEntity<?> UnpairdSmartcardOrBoxId(String smartcard, Boolean ischeck, String role, int retailerid, int type,String android_id,String device_id,int ui_type,String comments,
			HttpServletRequest httprequest);

	ResponseEntity<?> PairSmartcardOrBoxid(String smartcard, String boxid, boolean ischeck, String role, int retailerid,
			int type, HttpServletRequest httprequest);

	ResponseEntity<?> managePackageCalculation(String smartcard, int plantype, String plan, int type, String role,
			List<PackageMasterDTO> notexpirylist, int retailerid, List<PackageMasterDTO> selectedpacklist,
			HttpServletRequest httprequest);

	ResponseEntity<?> managePackageRecharge(String smartcard, int plantype, String plan, int type, String role,
			List<PackageMasterDTO> notexpirylist, int retailerid, List<PackageMasterDTO> selectedpacklist,
			boolean iscollected, String username,String comment,double dueamount,double paidamount,String android_id,String device_id,int ui_type,int billtype, HttpServletRequest httprequest);

	ResponseEntity<?> getAddonPackageDetails(String smartcard, String role);

	ResponseEntity<?> baseChangeConfirmation(String smartcard, String role, int type, int plantype, String plan,
			int packageid, int retailerid, HttpServletRequest httprequest);

	ResponseEntity<?> baseChangeofSmartcardPackage(int packageid, int plantype, String plan, String smartcard,
			String role, String username, int billtype, double paidamount, double dueamount, int type, int retailerid,
			boolean iscollected,String comments,String androidid,String deviceid,int uitype, HttpServletRequest httprequest);

	ResponseEntity<?> addAddonConfirmation(String smartcard, List<PackageMaster> addonlist, String role, int retailerid,
			int type, HttpServletRequest httprequest);

	ResponseEntity<?> addAdonForSmartcard(String smartcard, String role, String username, int type, boolean iscollected,
			int retailerid, List<PackageMaster> selectedaddonlist,double dueamount,double paidamount,String android_id,String device_id,int ui_type,String comments,int billtype, HttpServletRequest httprequest);

	ResponseEntity<?> getAlacarteDetails(String smartcard, String role);

	ResponseEntity<?> addAlacarteConfirmation(String smartcard, List<ChannelDTO> selectedalacartelist, String role,
			int retailerid, int type, HttpServletRequest httprequest);

	ResponseEntity<?> addAlacarteForSmartcard(String smartcard, String role, String username, int type,
			boolean iscollected, int retailerid, List<ChannelDTO> selectedalacartelist, double dueamount,double paidamount,String android_id,String device_id,int ui_type,String comments,int billtype,HttpServletRequest httprequest);

	ResponseEntity<?> removeProductDetails(String smartcard, String role);

	ResponseEntity<?> removeProductConfirmation(String smartcard, String role, int type,
			List<PackageInformation> selectedproductlist, HttpServletRequest httprequest, int retailerid,
			String username);
	
	ResponseEntity<?> removeProductForSmartcard(String smartcard, String role, String username, int type,
			int retailerid, boolean iscollected, List<PackageInformation> removeproductlist,String android_id,String device_id,int ui_type,String comments,int billtype,
			HttpServletRequest httprequest);

	ResponseEntity<?> getDashboardBoxPieChart(String role);

	ResponseEntity<?> getDashboardStbBarChart(String role);

	ResponseEntity<?> getDashboardProductDetails();

	ResponseEntity<?> getDashboardSubscribtionBarChartDetails(String role, String date);

	ResponseEntity<?> getSearchSmartcard(String searchname);

	ResponseEntity<?> getCasFormActivationReport(String role, String searchname, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getDataBysmartcardOrBoxid(String role, String username, int type, String smartcard,
			HttpServletResponse response);

	ResponseEntity<?> SmartcardChange(String role, String username, String oldsmartcard, String newsmartcard,
			String boxid, int type, HttpServletRequest httprequest);

	ResponseEntity<?> BoxChange(String role, String username, String oldboxid, String newboxid, String smartcard,
			HttpServletRequest httprequest);

	ResponseEntity<?> getSmartcardBoxidList(int type);

	ResponseEntity<?> subscriberOnlineInitialRequest(double amount, int subid, HttpServletRequest httprequest);
	
	ResponseEntity<?>subscriberOnlineFailurelRecharge(double amount,int subid,String transactionid, String paymentstatus,String hash,String role,String username);
	
	ResponseEntity<?>getSubscriberDetails(String role,String username);
	
	ResponseEntity<?>changeSubscriberPassword(String oldpassword,String newpassword,String confirmpassword,int subid);
	
	ResponseEntity<?>generateQrCode(String role,String username,String smartcard);
	
//	ResponseEntity<?>downloadQR(String smartcard);
	
	ResponseEntity<?>swapSubscriberSmartcard(String oldsmartcard,String newsmartcard,int type,int retailerid,String role,String username,HttpServletRequest request);

	ResponseEntity<?>getDashboardCaswiseBoxDetails(String role);
	
	ResponseEntity<?>getDashboardMonthwiseFirstTimeActivationDetails(String role);
	
	ResponseEntity<?>createSubscriberConfirmation(SubscriberCreateRequest sq);
	
	ResponseEntity<?>QRSmartcardMigration(String role,String username,String smartcard,int operatorid,int subid,String android_id,String device_id,HttpServletRequest request);
	
	ResponseEntity<?>updateAccountInformationIcas(String smartcard,String role,String username);
	
	ResponseEntity<?>getSmartcardDetails(String role,String username,String smartcard,String hybridid);
	
	ResponseEntity<?>getSmartcardList(String role,String username,Long hybridid);
	
	ResponseEntity<?> SignoutDevice(String smartcard,HttpServletRequest httprequest);
	ResponseEntity<?> GetOperatorListNotInStream();
	ResponseEntity<?> createOperatorStream(String streamurl,int operatorid);
	ResponseEntity<?> UpdateOperatorStreamUrl(String streamurl,int operatorid,int id);
	
	 List<OperatorStreamDataResponse>  getOperatorStreamData();
	
}
