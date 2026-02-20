package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.Operator_permissionDTO;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.request.AreaRequest;
import com.ridsys.rsms.request.AreaUpdateRequest;
import com.ridsys.rsms.request.CreateOperatorRequest;
import com.ridsys.rsms.request.RechargeRequest;
import com.ridsys.rsms.request.StreetRequest;
import com.ridsys.rsms.request.StreetUpdateRequest;
import com.ridsys.rsms.responce.PagedResponse;

import javax.servlet.http.HttpServletRequest;

public interface OperatorService {

	ResponseEntity<?> createOperators(CreateOperatorRequest obj);

	ResponseEntity<?> EditOperator(OperatorDTO editobj);

	ResponseEntity<?> EditOperatorPermission(Operator_permissionDTO obj);

	ResponseEntity<?> createLcoBusiness(String name);

	ResponseEntity<?> getOperatorDetails(String role, int operatorid);

	ResponseEntity<?> getAllOperatorDetails();

	ResponseEntity<?> getOperatorList(int type, String role, String username);

	ResponseEntity<?> gelcoBusinessList();

	ResponseEntity<?> getPaymentGatewayList();

	ResponseEntity<?> getAreaListByOperatorId(int operatorid);

	ResponseEntity<?> createArea(AreaRequest area);

	ResponseEntity<?> UpdateArea(AreaUpdateRequest area);

	ResponseEntity<?> getAreaDetailsById(int id);

	ResponseEntity<?> getStreetListByAreaId(int areaid);

	ResponseEntity<?> createStreet(StreetRequest street);

	ResponseEntity<?> UpdateStreet(StreetUpdateRequest street);

	ResponseEntity<?> getStreetDetailsById(int id);

	ResponseEntity<?> getrechargeDetailsforPieChart(int packageid, int operatorid);

	ResponseEntity<?> getrechargeDetailsforBarChart(int operatorid);

	ResponseEntity<?> checkRechargeCredentials(String userid, String password, String role, int type);

	ResponseEntity<?> getRechargeDetailsByFromDateTodateOperatorid(String fromdate, String todate, int opertorid,
			String role);

	ResponseEntity<?> BulkOperatorRecharge(List<Integer> operatorlist, double amount, String remarks);

	ResponseEntity<?> singleOperatorRecharge(RechargeRequest recharge, HttpServletRequest request);

	ResponseEntity<?> getRechargeDetailsByDate(String date);

	ResponseEntity<?> getRechargeDetailsByYearAndMonth(int month, int year);

	ResponseEntity<?> getRechargeDetailsByYear(int year);

	ResponseEntity<?> getRefundDetailsByOperatorId(int operatorid, boolean isenablesmartcard);

	ResponseEntity<?> getRefundDetailsByOperatoridSmartcard(int operatorid, String smartcard);

	ResponseEntity<?> getRechargeDetailsById(int id);

	ResponseEntity<?> RefundAmount(int id, double amount, String remarks, int operatorid, boolean isenablesmartcard,
			HttpServletRequest request);

	ResponseEntity<?> checkMsoCredentials(String userid, String password, String role);

	ResponseEntity<?> getAllOperatorInvoiceBillByMonthYear(int month, int year);

	ResponseEntity<?> generateOperatorInvoiceBill(int month, int year);

	ResponseEntity<?> getAllAreaList();

	ResponseEntity<?> activeORDeactiveArea(List<Integer> id, boolean type);

	ResponseEntity<?> getAllStreetList();

	ResponseEntity<?> activeORDeactiveStreet(List<Integer> id, boolean type);

	ResponseEntity<?> getOpDetails(String role, String username);

	ResponseEntity<?> getOperatorLoginDashboardCount(String role, String username);

	ResponseEntity<?> getMonthWiseRechargeBarchart(int month, int year, int operatorid);

	ResponseEntity<?> getMonthWisePackageRechargePiechart(int month, int year, int operatorid);

	ResponseEntity<?> lcogetPaymentGatewayDetails(int operatorid);

	ResponseEntity<?> lcoOnlineInitialRequest(double amount, int operatorid, HttpServletRequest request);

	ResponseEntity<?> lcoOnlineFailurelRecharge(double amount, int operatorid, String transactionid,
			String paymentstatus, String hash);

	ResponseEntity<?> ChangeLcoPassword(String oldpassword, String newpassword, String confirmpassword, int operatorid,
			String role, String username);

	ResponseEntity<?> getPackageList(int operatorid, int type);

	ResponseEntity<?> getOperatorAllStreetList(int operatorid);

	ResponseEntity<?> getAllLcoList(int operatorid);

	ResponseEntity<?> updatedistributorDiscount(String operatorid, int distributorid, int packageid, double msoamount,
			double oldmsoamount, double newmsoamount);

	ResponseEntity<?> checkLcoForceMessage(int operatorid);

	ResponseEntity<?> lcoOfflineWalletShare(int operatorid, int selectedopid, double amount, String remarks);

	ResponseEntity<?> updateLcoDiscountBytype(int operatorid, int discountype, boolean isdiscount);

	ResponseEntity<?> getPlanDiscountDetailsByOpidPackageid(int operatorid, int orderid, double customer_amount,
			double lco_commission, boolean ismso, double mso_amount,int packagetype);

	ResponseEntity<?> updatePlanwiseDiscount(int operatorid, int orderid, String plan_discount, int type,int packagetype);

	ResponseEntity<?> getLcoDiscountListByOpidAreaid(int operatorid, int areaid, int type, boolean ismso,int packagetype);

	ResponseEntity<?> getSmartcardWiseDiscountList(int operatorid, int areaid, String smartcard,int packagetype);

	ResponseEntity<?> updateDiscountByArea(int operatorid, int areaid, int packageid, boolean ispercentage,
			double commission, double old_customeramount, double new_customeramount, String smartcard,
			double discount_value, double mso_amount,int packagetype);

	ResponseEntity<?> billCollectionReport(int operatorid, int bill_type, int useragent, String fromdate, String todate,
			String searchname);

	ResponseEntity<?> updatePaybill(int operatorid, String smartcard, double paid_amount, int status, int useragent,
			int retailerid, int type);

	ResponseEntity<?> getBulkRechargeList(int operatorid, int areaid, int streetid, int orderid, String fromdate,
			String todate, String role, HttpServletRequest request);

	ResponseEntity<?> getSublcoDiscountList(int operatorid, int retailerid);

	ResponseEntity<?> updateSublcoDiscount(int operatorid, int retailerid, int packageid, boolean isgst,
			double msoamount, double old_msoamount, double new_msoamount);

	ResponseEntity<?> getDistributorPackageList(int operatorid, int distributorid);

	ResponseEntity<?> getRetailerListByOpid(int operatorid);

	ResponseEntity<?> retailerOfflineRecharge(int operatorid, int retailerid, double amount);

	ResponseEntity<?> updateSublcoRate(int operatorid, int retailerid, int discounttype);

	ResponseEntity<?> resetPayBill(List<Integer> resetid);

	PagedResponse<OperatorDTO> searchOperators(String operatorname, int page, int size);

	ResponseEntity<?> getDynamicReportName(String role, String username, int operatorid);

	ResponseEntity<?> getDynamicReportButtonName(String role, String username, int operatorid, int reportid);

	ResponseEntity<?> getDynamicReportList(String role, String username, int operatorid, int reportid, String fromdate,
			String todate, int spinid);

	ResponseEntity<?> getLcoAccountsReport(String role, String username, int operatorid, String fromdate, String todate,
			int useragent, int status, int retailerid);

	ResponseEntity<?> getDistributorReport(String role, String username, int distributorid, int operatorid,
			String fromdate, String todate);

	ResponseEntity<?> getDynamicSpinList(String role, String username, int operatorid, int reporttype);

	ResponseEntity<?> lcoRazorPayInitialRequest(double amount, int operatorid, String androidid, String deviceid,
			String role, int type, HttpServletRequest request);

	ResponseEntity<?> getlcoRazorPayFailureOrSuccess(int operatorid, String orderid, String rsmsOrderid,
			String signature, String paymentid, boolean status, String role, String androidid, String deviceid,
			int type, HttpServletRequest request);
	
	ResponseEntity<?> lcoAgriPayInitialRequest(double amount, int operatorid, String androidid, String deviceid,
			int type, String role, HttpServletRequest request);
	
	ResponseEntity<?>lcoAgripaySuccessOrFailure(int operatorid, String tspl_responce, String android_id,
			String device_id, String role, int type, HttpServletRequest request);
	
	ResponseEntity<?>getActiveDeactivePackageCountByOpid(String role,String username,int operatorid);
	
	ResponseEntity<?>getActiveORDeactiveSubListByPackageOpid(String role,String username,int operatorid,int referenceid,int stauts);
	
	ResponseEntity<?>payoutApi(String role,String username,String date);
	
	ResponseEntity<?>getDistributorDashboardCount(String role,String username);
	
	

}
