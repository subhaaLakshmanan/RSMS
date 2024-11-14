package com.ridsys.rsms.service;

import java.util.List;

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
	
	ResponseEntity<?>sublcoUpdateArea(int retailerid,String arealist);
	
	ResponseEntity<?>getsublcoDatewiseReport(int retailerid,int operatorid,String fromdate,String todate);
	
	ResponseEntity<?>getsublcoMonthwiseReport(int retailerid,int operatorid,int month,int year);
	
	ResponseEntity<?>getsublcoMonthwisePdfReport(int retailerid,int operatorid,int month,int year,HttpServletResponse response);
	
	ResponseEntity<?>getallPermissionList(int retailerid);
	
	ResponseEntity<?>sublcoUpdatePermission(int retailerid,String permissionlist);
	
	ResponseEntity<?>getPaymentGateWayList();
	
	ResponseEntity<?>sublcoUpdatePaymentGateway(int retailerid,int paymentid);
}
