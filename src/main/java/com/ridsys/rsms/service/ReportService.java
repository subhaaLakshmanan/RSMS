package com.ridsys.rsms.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface ReportService {

	ResponseEntity<?> getPackageModificationPdfReport(String fromdate, String todate, int castype, int type,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> getChannelModificationPdfReport(String fromdate, String todate, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getComboModificationPdfReport(int reporttype, HttpServletResponse response);

	ResponseEntity<?> getProductwiseHistoricalPackAddonAndAlacarteReport(String fromdate, String todate,
			int producttype, int reporttype, HttpServletResponse response);

	ResponseEntity<?> getWeeklyActiveOrDeactiveSubscriptionReport(int month, int year, int datetype, boolean type,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> asOnDateBaseActiveOrDeactiveSubscriptionReport(int operatorid, String date, boolean type,
			int reporttype, String role,int castype, HttpServletResponse response);

	ResponseEntity<?> asOnDateAddonActiveOrDeactiveSubscriptionReport(int operatorid, String date, boolean type,
			int reporttype,String role,int castype, HttpServletResponse response);

	ResponseEntity<?> asOnDateAlacarteActiveOrDeactiveSubscriptionReport(String date, boolean type, int reporttype,String role,int castype,
			HttpServletResponse response);

	ResponseEntity<?> asOnDateAllProductActiveOrDeactiveSubscriptionReport(String date, int operatorid, boolean type,
			int reporttype,String role, HttpServletResponse response);

	ResponseEntity<?> getDashboardPdfReport(int type, int reporttype, String role, HttpServletResponse response);

	ResponseEntity<?> getOperatorDashboardPdfReport(int type, int reporttype, String role, int operatorid,
			String yearmonth, String fromdate, String todate, String username, HttpServletResponse response);

	ResponseEntity<?> getAllServiceHistoryReport(String fromdate, String todate, int reporttype, String smartcard,
			HttpServletResponse response);

	ResponseEntity<?> GetTotalSmartcardReport(int reporttype, String role, HttpServletResponse response);

	ResponseEntity<?> GetPairedSmartcardReport(int reporttype, HttpServletResponse response);

	ResponseEntity<?> GetBlockSmartcardReport(int reporttype, HttpServletResponse response);

	ResponseEntity<?> GetAsonDateSuspendReport(int reporttype, String date, String role, HttpServletResponse response);

	ResponseEntity<?> GetSuspendReportByDuration(int reporttype, String fromdate, String todate, String role,
			HttpServletResponse response);

	ResponseEntity<?> GetSuspendHistoryReport(int reporttype, String fromdate, String todate, String smartcard,
			String role, HttpServletResponse response);

	ResponseEntity<?> GetScrollHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response);

	ResponseEntity<?> GetMailHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response);

	ResponseEntity<?> GetFingerPrintHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response);

	ResponseEntity<?> GetMessageHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response);

	ResponseEntity<?> GetNetworkSmartcardCountReport(int reporttype, String date, String role,
			HttpServletResponse response);

	ResponseEntity<?> GetNetworkSmartcardCountOperatorwiseReport(int reporttype, String date, String role,
			HttpServletResponse response);

	ResponseEntity<?> GetNetworkSmartcardStatusCountReport(int reporttype, String date, HttpServletResponse response);

	ResponseEntity<?> getOverallReport(int month, int year, int datetype, int reporttype, HttpServletResponse response);

	ResponseEntity<?> uploadFileForSynchronizationReport(MultipartFile file, String fromdate, String todate, int type,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> getPrintBillReport(int id, HttpServletResponse response);

	ResponseEntity<?> getRechargeLogReport(String fromdate, String todate, int operatorid,
			HttpServletResponse response);

	ResponseEntity<?> getRechargeLogFilterWiseReport(String date, int month, int year, int type,
			HttpServletResponse response);

	ResponseEntity<?> getChannelReport(String type, String role, String username, HttpServletResponse response);

	ResponseEntity<?> getPackageReport(int packageid, HttpServletResponse response);

	ResponseEntity<?> getPackageMasterReport(int castype, int reporttype, HttpServletResponse response);

	ResponseEntity<?> getAddonReport(int id, HttpServletResponse response);

	ResponseEntity<?> getAllAddonReport(String role, String username, HttpServletResponse response);

	ResponseEntity<?> getNotAllocatedReport(int reporttype, String role, HttpServletResponse response);

	ResponseEntity<?> getAllocatedSmartcardReport(String smartcard, int operatorid, int reporttype, String role,
			HttpServletResponse response);

	ResponseEntity<?> getDallocatedSmartcardReport(int reporttype, String role, HttpServletResponse response);

	ResponseEntity<?> getReallocatedSmartcardReport(int reportype, HttpServletResponse response);

	ResponseEntity<?> GetOnlineOrOfflinePaymentReport(int reporttype, String fromdate, String todate, int operatorid,
			int sublcoid, int subid, boolean isonline, int type, HttpServletResponse response);

	ResponseEntity<?> getOverallUniversalReport(int month, int year, int datetype, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getOverallReportBase(int month, int year, int datetype, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getBroadcasterReport(int month, int year, int datetype, int reporttype, int broadcasterid,
			int type, HttpServletResponse response);

	ResponseEntity<?> getBroadcasterReportCasewise(int month, int year, int datetype, int reporttype, int broadcasterid,
			int type, int castype, HttpServletResponse response);

	ResponseEntity<?> getExcludingReport(String fromdate, String todate, int month, int year, int datetype, int type,
			int reporttype, int operatorid, int reportgentype, HttpServletResponse response);

	ResponseEntity<?> getIncludingReport(String fromdate, String todate, int month, int year, int datetype, int type,
			int reporttype, int operatorid, HttpServletResponse response, int reportgentype, String role);

	ResponseEntity<?> getMonthwisePaymentCollection(int month, int year, HttpServletResponse response,
			int reportgentype);

	ResponseEntity<?> getVisible(int month, int year, HttpServletResponse response);

	ResponseEntity<?> GetRechargeHistoryReport(int reporttype, String fromdate, String todate, int operatorid,
			int sublcoid, int useragent, String smartcard, int type, String role, int subid,
			HttpServletResponse response,int groupid);

	ResponseEntity<?> GetOnlinePaymentHistory(int reporttype, String fromdate, String todate, int operatorid,
			int sublcoid, String smartcard, int type, String role, boolean isspecial, String username, int subid,
			HttpServletResponse response);

	ResponseEntity<?> GetRefreshData(String transactionid, int subid, int operatorid, int type, String role,
			HttpServletResponse response, HttpServletRequest request,String username);

	ResponseEntity<?> getSubscriberBill(int month, int year, String smartcard, int reporttype,
			HttpServletResponse response, String role);

	ResponseEntity<?> WalletShareReport(String fromdate, String todate, String role, int operatorid, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> UserRechargeHistory(String fromdate, String todate, String role, int userid, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getUserDetails(String role, int userid);

	ResponseEntity<?> getModelDetails();

	ResponseEntity<?> lcoactivesubcount(String model, int operatorid, int casid, int reporttype, boolean batch,String districtname,
			HttpServletResponse response);

	ResponseEntity<?> lcowiseactiveexpirycount(String month, String year, String todate, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> GetTotalOperatorReport(int reporttype, String role, HttpServletResponse response);

	ResponseEntity<?> getLcoTransferReport(String smartcard, int operatorid, String fromdate, String todate,
			int reporttype, HttpServletResponse response,String role,String username);

	ResponseEntity<?> offlinepaymentsublco(String fromdate, String todate, int operatorid, int retailerid,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> getLcoInvoice(int operatorid, int month, int year, int reporttype, HttpServletResponse response);

	ResponseEntity<?> getBulkFirstActivationReport(int reporttype, String date, String remark, int type,
			HttpServletResponse response);

	ResponseEntity<?> getServiceLogReport(String fromdate, String todate, String smartcard, int operatorid,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> getExpiryPackagePdf(String fromdate, String todate, int operatorid, String role,
			HttpServletResponse response);

	ResponseEntity<?> getOpLoginReportByOpid(int operatorid, int type, int reporttype, String role, String username,
			HttpServletResponse response);

	ResponseEntity<?> getBillCollectionReport(int operatorid, int bill_tye, int useragent, String fromdate,
			String todate, String searchname, int reporttype, String username, String role,
			HttpServletResponse response);

	ResponseEntity<?> getlcoMonthwiseActivationReport(int operatorid, String fromdate, String todate, int reporttype,
			HttpServletResponse response);

	ResponseEntity<?> getBillCollectionSmartcardReport(int operatorid, String smartcard, String fromdate, String todate,
			int reporttype, HttpServletResponse response);

	ResponseEntity<?> getcomboPackageUpdateHistoryReport(String fromdate, String todate, int packageid, String role,
			int reporttype, int packagetype, HttpServletResponse response);

	ResponseEntity<?> getPackageReferenceReport(String fromdate, String todate, String role, int reporttype,
			int packagetype, HttpServletResponse response);

	ResponseEntity<?> getCaswiseFirsttimeActivationReport(String date, int month, int year, int type, int operatorid,
			String role, int reporttype, int castype, HttpServletResponse response);

	ResponseEntity<?> getpackageListforReport(String role, String username);

	ResponseEntity<?> getaddonpackageListforReport(String role, String username);
	
	
	ResponseEntity<?> asOnDateCasewiseAllProductActiveOrDeactiveSubscriptionReport(String date, int operatorid, boolean type,
			int reporttype, int castype,int optype,String role,HttpServletResponse response);
	
	ResponseEntity<?>getYearlyPaymentCollection(int year,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getPaymentCollectionReport(int month,int year,HttpServletResponse response,int reporttype);
	
	ResponseEntity<?>getDistrictList(String role,String username);
	
	ResponseEntity<?>getReparidSmartcardList(String role,String username,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getAreaAndStreetWiseReport(String role,String username,int operatorid,int areaid,int streetid,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getChannelOrPackageAgeingReport(int reporttype,int type,HttpServletResponse response);
	
	ResponseEntity<?>uploadFileReconcialiationReport(MultipartFile file,String fromdate,String todate,int reporttype,boolean isupload,HttpServletResponse response);
	
	ResponseEntity<?>GetTransactionGroupList();
	
	ResponseEntity<?>getLcowiseMonthwiseActiveCountReport(String role,String username,int month,int year,int operatorid,int reporttype,HttpServletResponse httpresponse);

	ResponseEntity<?> GetDepairReport(int reporttype, HttpServletResponse response);

//ResponseEntity<?>getSearchData(String searchname,String role);

//	ResponseEntity<?> GetOnlineRechargeReport(String fromdate, String todate, int reporttype, int type, int operatorid,
//			int retailerid, String smartcard, HttpServletResponse response);

}
