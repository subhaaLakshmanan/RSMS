package com.ridsys.rsms.service;

import java.util.List;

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

import javax.servlet.http.HttpServletRequest;

public interface OperatorService {

	ResponseEntity<?> createOperators(CreateOperatorRequest obj);

	ResponseEntity<?> EditOperator(OperatorDTO editobj);

	ResponseEntity<?> EditOperatorPermission(Operator_permissionDTO obj);

	ResponseEntity<?> createLcoBusiness(String name);
	
	ResponseEntity<?>getOperatorDetails(String role,int operatorid);
	
	ResponseEntity<?>getAllOperatorDetails();
	
	ResponseEntity<?>getOperatorList(int type);
	
	ResponseEntity<?>gelcoBusinessList();
	
	ResponseEntity<?>getPaymentGatewayList();
	
	ResponseEntity<?>getAreaListByOperatorId(int operatorid);
	
	ResponseEntity<?>createArea(AreaRequest area);
	
	ResponseEntity<?>UpdateArea(AreaUpdateRequest area);
	
	ResponseEntity<?>getAreaDetailsById(int id);
	
	ResponseEntity<?>getStreetListByAreaId(int areaid);
	
	ResponseEntity<?>createStreet(StreetRequest street);
	
	ResponseEntity<?>UpdateStreet(StreetUpdateRequest street);
	
	ResponseEntity<?>getStreetDetailsById(int id);
	
	ResponseEntity<?>getrechargeDetailsforPieChart(int packageid,int operatorid);
	
	ResponseEntity<?>getrechargeDetailsforBarChart(int operatorid);
	
	ResponseEntity<?>checkRechargeCredentials(String userid,String password,String role,int type);
	
	ResponseEntity<?>getRechargeDetailsByFromDateTodateOperatorid(String fromdate,String todate,int opertorid,String role);
	
	ResponseEntity<?>BulkOperatorRecharge(List<Integer> operatorlist,double amount,String remarks);
	
	ResponseEntity<?>singleOperatorRecharge(RechargeRequest recharge,HttpServletRequest request);
	
	ResponseEntity<?>getRechargeDetailsByDate(String date);
	
	ResponseEntity<?>getRechargeDetailsByYearAndMonth(int month,int year);
	
	ResponseEntity<?>getRechargeDetailsByYear(int year);
	
	ResponseEntity<?>getRefundDetailsByOperatorId(int operatorid,boolean isenablesmartcard);
	
	ResponseEntity<?>getRefundDetailsByOperatoridSmartcard(int operatorid,String smartcard);
	
	ResponseEntity<?>getRechargeDetailsById(int id);
	
	ResponseEntity<?>RefundAmount(int id,double amount,String remarks,int operatorid,boolean isenablesmartcard,HttpServletRequest request);
	
	ResponseEntity<?>checkMsoCredentials(String userid,String password,String role);
	
	ResponseEntity<?>getAllOperatorInvoiceBillByMonthYear(int month,int year);
	
	ResponseEntity<?>generateOperatorInvoiceBill(int month,int year);
	
	ResponseEntity<?>getAllAreaList();
	
	ResponseEntity<?>activeORDeactiveArea(List<Integer> id,boolean type);
	
	ResponseEntity<?>getAllStreetList();
	
	ResponseEntity<?>activeORDeactiveStreet(List<Integer>id,boolean type);
}
