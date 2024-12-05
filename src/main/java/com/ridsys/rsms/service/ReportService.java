package com.ridsys.rsms.service;

import javax.servlet.http.HttpServletResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface ReportService {

	ResponseEntity<?>getPackageModificationPdfReport(String fromdate,String todate,int castype,int type,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getChannelModificationPdfReport(String fromdate,String todate,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getComboModificationPdfReport(int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getProductwiseHistoricalPackAddonAndAlacarteReport(String fromdate,String todate,int producttype,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>getWeeklyActiveOrDeactiveSubscriptionReport(int month,int year,int datetype,boolean type,int reporttype,HttpServletResponse response);
	
	ResponseEntity<?>asOnDateBaseActiveOrDeactiveSubscriptionReport(int operatorid,String date,boolean type,int reporttype,String role,HttpServletResponse response);
	
	ResponseEntity<?>asOnDateAddonActiveOrDeactiveSubscriptionReport(int operatorid,String date,boolean type,int reporttype,HttpServletResponse response);
}
