package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.RecurringSubscriberDTO;

import jakarta.servlet.http.HttpServletRequest;

@Service
public interface BulkService {
	ResponseEntity<?> getFirstimeActivationFilterlist(String remarks, String date);
	
	ResponseEntity<?>getFirstimeActivationRefresh(String remarks);
	
	ResponseEntity<?>uploadFirsttimeActivation(MultipartFile file,int packageid,int days,int type,String role,String plan,HttpServletRequest httprequest);
	
	ResponseEntity<?>getPackageListForFirstTimeActivation(int type);
	
	ResponseEntity<?>getDeactivationFilterlist(String remarks,String date);
	
	ResponseEntity<?>getDeactivationRefresh(String remarks);
	
	ResponseEntity<?>uploadFileforDeactivation(MultipartFile file,int type,String reason,String role,HttpServletRequest httprequest);
	
	ResponseEntity<?>getAllBulkPackageListByOperatoridAndStatus(int operatorid,int status);
	
	ResponseEntity<?>getAllBulkPackageListByFromdateTodateAndStatus(String fromdate,String todate,int status);
	
	ResponseEntity<?>getAllBulkPackageListBySearchnameAndStatus(String searchname,int status);
	
	ResponseEntity<?>BulkReactivationByOperatorid(int operatorid,int retailerid,int type,boolean status,String role,HttpServletRequest httprequest);
	
	ResponseEntity<?>RecurringlistByOperatorIdSearchname(int operatorid,String searchname,int type);
	
	ResponseEntity<?>BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist);
	
	ResponseEntity<?>getExpirySubscriberDetailsByDatePackAndOperatorId(String fromdate,String todate,int packageid,int operatorid);

}
