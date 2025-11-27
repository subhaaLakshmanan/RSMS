package com.ridsys.rsms.service;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.SublcoCreateRequest;
import com.ridsys.rsms.request.SublcoUpdateRequest;

@Service
public interface SublcoService {

	ResponseEntity<?>getAllSublcoListByOperatorId(int operatorid);
	
	ResponseEntity<?>sublcoCreate(SublcoCreateRequest sub);
	
	ResponseEntity<?>sublcoUpdate(SublcoUpdateRequest sub);
	
	ResponseEntity<?>sublcoDelete(List<Integer> id,boolean type);
	
	ResponseEntity<?>getallAreaList(int retailerid,int operatorid);
	
	ResponseEntity<?>sublcoUpdateArea(int retailerid,String arealist,boolean webtype,boolean areatype);
	
	ResponseEntity<?>getsublcoDatewiseReport(int retailerid,int operatorid,String fromdate,String todate);
	
	ResponseEntity<?>getsublcoMonthwiseReport(int retailerid,int operatorid,int month,int year);
	
	ResponseEntity<?>getsublcoMonthwisePdfReport(int retailerid,int operatorid,int month,int year,HttpServletResponse response);
	
	ResponseEntity<?>getallPermissionList(int retailerid);
	
	ResponseEntity<?>sublcoUpdatePermission(int retailerid,String permissionlist,boolean webtype,boolean permissiontype);
	
	ResponseEntity<?>getPaymentGateWayList();
	
	ResponseEntity<?>sublcoUpdatePaymentGateway(int retailerid,int paymentid);
	
	ResponseEntity<?>getSublcoLoginDashboardCount(String role,String username,int retailerid);
	
	ResponseEntity<?>getSublcoDetails(String role,String username);
	
	ResponseEntity<?>changeSublcoPassword(String oldpassword,String newpassword,String confirmpassword,int retailerid,String role,String username);
	
	ResponseEntity<?>sublcoOnlineInitialRequest(double amount,int retailerid,HttpServletRequest response);
	
	ResponseEntity<?>sublcoOnlineFailurelRecharge(double amount,int retailerid,String transactionid,String paymentstatus,String hash);
	
	ResponseEntity<?>sublcoOnlinerechargeRazorpayInitialRequest(double amount, int retailerid, String androidid,
			String deviceid, int type, String role, HttpServletRequest request);
	
	ResponseEntity<?>sublcoRazorpayFailureorSuccess(int retailerid, String orderid, String rsmsOrderid,
			String signature, String paymentid, boolean status, int type, String androidid, String deviceid,
			String role, HttpServletRequest request);
	
	ResponseEntity<?>sublcoAgripayOnlineRechargeRequest(int retailerid, double amount, String android_id,
			String device_id, String role, int type, HttpServletRequest request);
	
	ResponseEntity<?>sublcoAgripayFailureorSuccess(int retailerid, String tspl_responce, String android_id,
			String device_id, int type, String role, HttpServletRequest request);
	
	ResponseEntity<?>getSublcoRechargeHistory(String fromdate,String todte,int retailerid,int status);
}
