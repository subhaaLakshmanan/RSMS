package com.ridsys.rsms.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ReportService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/report")
@Validated
public class ReportController {

	@Autowired
	private ReportService packagereportService;

	@GetMapping("/getPackageModificationPdfReport")
	public ResponseEntity<?> getPackageModificationPdfReport(
			@RequestParam @NotBlank(message = "role can't be empty") String role,
			@RequestParam @NotBlank(message = "username is not empty") String username,
			@RequestParam @NotBlank(message = "fromdate is not null") String fromdate,
			@RequestParam @NotBlank(message = "operatorid is not null") String todate,
			@RequestParam @NotNull(message = "fromdate is not empty") Integer castype,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype") Integer reporttype, HttpServletResponse response) {

		System.out.println("username:" + username);
		return packagereportService.getPackageModificationPdfReport(fromdate, todate, castype, type, reporttype,
				response);

	}

	@GetMapping("/getChannelModificationPdfReport")
	public ResponseEntity<?> getChannelModificationPdfReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getChannelModificationPdfReport(fromdate, todate, reporttype, response);

	}

	@GetMapping("/getComboModificationPdfReport")
	public ResponseEntity<?> getComboModificationPdfReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getComboModificationPdfReport(reporttype, response);

	}

	@GetMapping("/getProductwiseHistoricalPackAddonAndAlacarteReport")
	public ResponseEntity<?> getProductwiseHistoricalPackAddonAndAlacarteReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "product type is must") Integer producttype,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getProductwiseHistoricalPackAddonAndAlacarteReport(fromdate, todate, producttype,
				reporttype, response);

	}

	@GetMapping("/getWeeklyActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> getWeeklyActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getWeeklyActiveOrDeactiveSubscriptionReport(month, year, datetype, type, reporttype,
				response);

	}

	@GetMapping("/asOnDateBaseActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateBaseActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "castype is must")Integer castype,
			HttpServletResponse response) {
		return packagereportService.asOnDateBaseActiveOrDeactiveSubscriptionReport(operatorid, date, type, reporttype,
				role,castype, response);

	}

	@GetMapping("/asOnDateAddonActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateAddonActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, 
			@RequestParam @NotNull(message = "castype is must")Integer castype,
			HttpServletResponse response) {
		return packagereportService.asOnDateAddonActiveOrDeactiveSubscriptionReport(operatorid, date, type, reporttype,role,castype,
				response);
	}

	@GetMapping("/asOnDateAlacarteActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateAlacarteActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, 
			@RequestParam @NotNull(message = "reporttype is must") Integer castype,
			HttpServletResponse response) {
		return packagereportService.asOnDateAlacarteActiveOrDeactiveSubscriptionReport(date, type, reporttype,role,castype,
				response);
	}

	@GetMapping("/asOnDateAllProductActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateAllProductActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.asOnDateAllProductActiveOrDeactiveSubscriptionReport(date, operatorid, type,
				reporttype,role, response);
	}

	@GetMapping("/GetDashboardReportPdf")
	public ResponseEntity<?> getDashboardPdfReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getDashboardPdfReport(type, reporttype, role, response);
	}

	@GetMapping("/GetOperatorDashboardPdfReport")
	public ResponseEntity<?> getOperatorDashboardPdfReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, @RequestParam String yearmonth,
			@RequestParam String fromdate, @RequestParam String todate, HttpServletResponse response) {
		return packagereportService.getOperatorDashboardPdfReport(type, reporttype, role, operatorid, yearmonth,
				fromdate, todate, username, response);
	}

	@GetMapping("/GetAllServiceHistoryReport")
	public ResponseEntity<?> GetHistoryReportPdf(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getAllServiceHistoryReport(fromdate, todate, reporttype, smartcard, response);
	}

	@GetMapping("/GetTotalSmartcardReport")
	public ResponseEntity<?> GetTotalSmartcardReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetTotalSmartcardReport(reporttype, role, response);
	}

	@GetMapping("/GetPairedSmartcardReport")
	public ResponseEntity<?> GetPairedSmartcardReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetPairedSmartcardReport(reporttype, response);
	}

	@GetMapping("/GetBlockSmartcardReport")
	public ResponseEntity<?> GetBlockSmartcardReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetBlockSmartcardReport(reporttype, response);
	}

	@GetMapping("/GetAsonDateSuspendReport")
	public ResponseEntity<?> GetAsonDateSuspendReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetAsonDateSuspendReport(reporttype, date, role, response);
	}

	@GetMapping("/GetSuspendReportByDuration")
	public ResponseEntity<?> GetSuspendReportByDuration(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetSuspendReportByDuration(reporttype, fromdate, todate, role, response);
	}

	@GetMapping("/GetSuspendHistoryReport")
	public ResponseEntity<?> GetSuspendHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetSuspendHistoryReport(reporttype, fromdate, todate, smartcard, role, response);
	}

	@GetMapping("/GetScrollHistoryReport")
	public ResponseEntity<?> GetScrollHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetScrollHistoryReport(reporttype, fromdate, todate, response);
	}

	@GetMapping("/GetMailHistoryReport")
	public ResponseEntity<?> GetMailHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetMailHistoryReport(reporttype, fromdate, todate, response);
	}

	@GetMapping("/GetFingerPrintHistoryReport")
	public ResponseEntity<?> GetFingerPrintHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetFingerPrintHistoryReport(reporttype, fromdate, todate, response);
	}

	@GetMapping("/GetMessageHistoryReport")
	public ResponseEntity<?> GetMessageHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetMessageHistoryReport(reporttype, fromdate, todate, response);
	}

	@GetMapping("/GetNetworkSmartcardCountReport")
	public ResponseEntity<?> GetNetworkSmartcardCountReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String date,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetNetworkSmartcardCountReport(reporttype, date, role, response);
	}

	@GetMapping("/GetNetworkSmartcardCountOperatorwiseReport")
	public ResponseEntity<?> GetNetworkSmartcardCountOperatorwiseReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String date,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetNetworkSmartcardCountOperatorwiseReport(reporttype, date, role, response);
	}

	@GetMapping("/GetNetworkSmartcardStatusCountReport")
	public ResponseEntity<?> GetNetworkSmartcardStatusCountReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetNetworkSmartcardStatusCountReport(reporttype, date, response);
	}

	@GetMapping("/getOverallReport")
	public ResponseEntity<?> getOverallReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getOverallReport(month, year, datetype, reporttype, response);

	}

	@PostMapping("/uploadFileForSynchronizationReport")
	public ResponseEntity<?> uploadFileForSynchronizationReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletResponse response) {

		return packagereportService.uploadFileForSynchronizationReport(file, fromdate, todate, type, reporttype,
				response);

	}
	// opdashboard recharge log report

	@GetMapping("/getPrintBillReport")
	public ResponseEntity<?> getPrintBillReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "id") Integer id, HttpServletResponse response) {
		return packagereportService.getPrintBillReport(id, response);

	}

	@GetMapping("/getRechargeLogReport")
	public ResponseEntity<?> getRechargeLogReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, HttpServletResponse response) {
		return packagereportService.getRechargeLogReport(fromdate, todate, operatorid, response);

	}

	@GetMapping("/getRechargeLogFilterWiseReport")
	public ResponseEntity<?> getRechargeLogFilterWiseReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletResponse response) {
		return packagereportService.getRechargeLogFilterWiseReport(date, month, year, type, response);

	}

//channel report
	@GetMapping("/getChannelReport")
	public ResponseEntity<?> getChannelReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "type is must") String type, HttpServletResponse response) {
		return packagereportService.getChannelReport(type, role, username, response);

	}
	// package report

	@GetMapping("/getPackageReport")
	public ResponseEntity<?> getChannelReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer packageid, HttpServletResponse response) {
		return packagereportService.getPackageReport(packageid, response);

	}

	// package master report

	@GetMapping("/getPackageMasterReport")
	public ResponseEntity<?> getPackageMasterReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer castype,
			@RequestParam @NotNull(message = "reporttype is required") Integer reporttype,
			HttpServletResponse response) {
		return packagereportService.getPackageMasterReport(castype, reporttype, response);

	}

	@GetMapping("/getAddonReport")
	public ResponseEntity<?> getAddonReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer id, HttpServletResponse response) {
		return packagereportService.getAddonReport(id, response);

	}

	@GetMapping("/getAllAddonReport")
	public ResponseEntity<?> getAllAddonReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username, HttpServletResponse response) {
		return packagereportService.getAllAddonReport(role, username, response);

	}

	// not allocated

	@GetMapping("/getNotAllocatedReport")
	public ResponseEntity<?> getNotAllocatedReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getNotAllocatedReport(reporttype, role, response);

	}

	// allocated report
	@GetMapping("/getAllocatedSmartcardReport")
	public ResponseEntity<?> getAllocatedSmartcardReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username, @RequestParam String smartcard,
			@RequestParam @NotNull(message = "opertorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "type is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getAllocatedSmartcardReport(smartcard, operatorid, reporttype, role, response);

	}

	// deallocated report
	@GetMapping("/getDallocatedSmartcardReport")
	public ResponseEntity<?> getDallocatedSmartcardReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getDallocatedSmartcardReport(reporttype, role, response);

	}

	// deallocated report
	@GetMapping("/getReallocatedSmartcardReport")
	public ResponseEntity<?> getReallocatedSmartcardReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "type is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getReallocatedSmartcardReport(reporttype, response);

	}

	// mso reports

	@GetMapping("GetOnlineOrOfflinePaymentReport")
	public ResponseEntity<?> GetOnlineOrOfflinePaymentReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "sublcoid is must") Integer sublcoid,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam @NotNull(message = "isonline is must") Boolean isonline,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetOnlineOrOfflinePaymentReport(reporttype, fromdate, todate, operatorid, sublcoid,
				subid, isonline, type, response);
	}

///////integration
	@GetMapping("/getOverallUniversalReport")
	public ResponseEntity<?> getReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype, HttpServletResponse response) {
		return packagereportService.getOverallUniversalReport(month, year, datetype, reporttype, response);

	}

	@GetMapping("/getOverallBaseReport")
	public ResponseEntity<?> getBaseReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype, HttpServletResponse response) {
		return packagereportService.getOverallReportBase(month, year, datetype, reporttype, response);

	}

	@GetMapping("/getIsvisible")
	public ResponseEntity<?> getIsvisible(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year, HttpServletResponse response) {
		return packagereportService.getVisible(month, year, response);

	}

	@GetMapping("/getBroadcasterReport")
	public ResponseEntity<?> getBroadcasterReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "broadcaster is must") Integer broadcasterid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletResponse response) {
		return packagereportService.getBroadcasterReport(month, year, datetype, reporttype, broadcasterid, type,
				response);

	}

	@GetMapping("/getBroadcasterReportCaswise")
	public ResponseEntity<?> getBroadcasterReportCasewise(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "broadcaster is must") Integer broadcasterid,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "castype is must") Integer castype, HttpServletResponse response) {
		return packagereportService.getBroadcasterReportCasewise(month, year, datetype, reporttype, broadcasterid, type,
				castype, response);

	}

	@GetMapping("/getExcludingReport")
	public ResponseEntity<?> getExcludingReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,
			HttpServletResponse response) {
		return packagereportService.getExcludingReport(fromdate, todate, month, year, datetype, type, reporttype,
				operatorid, reportgentype, response);

	}

	@GetMapping("/getMonthwisePaymentCollection")
	public ResponseEntity<?> getMonthwisePaymentCollection(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,
			HttpServletResponse response) {
		return packagereportService.getMonthwisePaymentCollection(month, year, response, reportgentype);

	}

	@GetMapping("/getIncludingReport")
	public ResponseEntity<?> getIncludingReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "datetype is must") Integer datetype,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,

			HttpServletResponse response) {
		return packagereportService.getIncludingReport(fromdate, todate, month, year, datetype, type, reporttype,
				operatorid, response, reportgentype, role);

	}

	@GetMapping("GetRechargeHistoryReport")
	public ResponseEntity<?> GetRechargeHistoryReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "sublcoid is must") Integer sublcoid,
			@RequestParam @NotNull(message = "useragent is must") Integer useragent,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam(required = false) Integer groupid,
			HttpServletResponse response) {
		return packagereportService.GetRechargeHistoryReport(reporttype, fromdate, todate, operatorid, sublcoid,
				useragent, smartcard, type, role, subid, response,groupid);
	}

	@GetMapping("GetOnlinePaymentHistory")
	public ResponseEntity<?> GetOnlinePaymentHistory(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "sublcoid is must") Integer sublcoid,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "isspecial is must") Boolean isspecial,
			@RequestParam @NotNull(message = "subid is must") Integer subid, HttpServletResponse response) {
		return packagereportService.GetOnlinePaymentHistory(reporttype, fromdate, todate, operatorid, sublcoid,
				smartcard, type, role, isspecial, username, subid, response);
	}

	@GetMapping("GetRefreshData")
	public ResponseEntity<?> GetRefreshData(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "subid is must") Integer subid,
			@RequestParam @NotBlank(message = "transactionid is must") String transactionid,
			@RequestParam @NotNull(message = "type is must") Integer type, HttpServletResponse response,
			HttpServletRequest request) {
		return packagereportService.GetRefreshData(transactionid, subid, operatorid, type, role, response, request,username);
	}

	@GetMapping("WalletShareReport")
	public ResponseEntity<?> WalletShareReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer operatorid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.WalletShareReport(fromdate, todate, role, operatorid, reporttype, response);
	}

	@GetMapping("/getSubscriberBill")
	public ResponseEntity<?> getSubscriberBill(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,
			HttpServletResponse response) {
		System.out.println("month start********:" + month + "year:" + year);
		return packagereportService.getSubscriberBill(month, year, smartcard, reportgentype, response, role);

	}

	@GetMapping("UserRechargeHistory")
	public ResponseEntity<?> UserRechargeHistory(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "userid is must") Integer userid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.UserRechargeHistory(fromdate, todate, role, userid, reporttype, response);
	}

	@GetMapping("/getUserDetails")
	public ResponseEntity<?> getUserDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username,
			@RequestParam @NotNull(message = "userid is required") Integer userid) {

		return packagereportService.getUserDetails(role, userid);

	}

	@GetMapping("/getModelDetails")
	public ResponseEntity<?> getModelDetails(@RequestParam @NotBlank(message = "role is required") String role,
			@RequestParam @NotBlank(message = "username is required") String username) {

		return packagereportService.getModelDetails();

	}

	@GetMapping("lcowiseactivesubscription")
	public ResponseEntity<?> lcoactivesubcount(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "Model is must") String model,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "batch is must") Boolean batch,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotBlank(message = "areaname is must") String districtname,
			HttpServletResponse response) {
		return packagereportService.lcoactivesubcount(model, operatorid, castype, reporttype, batch,districtname, response);
	}

	@GetMapping("lcowiseactiveexpirycount")
	public ResponseEntity<?> lcowiseactiveexpirycount(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "month is must") String month,
			@RequestParam @NotBlank(message = "year is must") String year,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.lcowiseactiveexpirycount(month, year, todate, reporttype, response);
	}

	@GetMapping("/GetTotalOperatorReport")
	public ResponseEntity<?> GetTotalOperatorReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetTotalOperatorReport(reporttype, role, response);
	}

	@GetMapping("getLcoTransferReport")
	public ResponseEntity<?> getLcoTransferReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getLcoTransferReport(smartcard, operatorid, fromdate, todate, reporttype, response,role,username);
	}

	@GetMapping("offlinepaymentsublco")
	public ResponseEntity<?> offlinepaymentsublco(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "retailerid is must") Integer retailerid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.offlinepaymentsublco(fromdate, todate, operatorid, retailerid, reporttype,
				response);
	}

	@GetMapping("getLcoInvoice")
	public ResponseEntity<?> getLcoInvoice(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getLcoInvoice(operatorid, month, year, reporttype, response);
	}

	@GetMapping("getBulkFirstTimeActivationReport")
	public ResponseEntity<?> getBulkFirstTimeActivationReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotBlank(message = "remarks is must") String remark,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getBulkFirstActivationReport(reporttype, date, remark, type, response);
	}

	@GetMapping("getServiceLogReport")
	public ResponseEntity<?> getServiceLogReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotBlank(message = "smartcard is must") String smartcard,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getServiceLogReport(fromdate, todate, smartcard, operatorid, reporttype, response);
	}

	@GetMapping("/getExpiryPackagePdf")
	public ResponseEntity<?> getExpiryPackagePdf(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid, HttpServletResponse response) {
		return packagereportService.getExpiryPackagePdf(fromdate, todate, operatorid, role, response);
	}

	// operatorlogin

	@GetMapping("/getOpLoginReportByOpid")
	public ResponseEntity<?> getOpLoginReportByOpid(@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotNull(message = "operatorid is must") Integer operatorid, @NotNull(message = "type must") Integer type,
			@NotNull(message = "report type must") Integer reporttype, HttpServletResponse response

	) {
		return packagereportService.getOpLoginReportByOpid(operatorid, type, reporttype, role, username, response);
	}

	@GetMapping("/getBillCollectionReport")
	public ResponseEntity<?> getBillCollectionReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@NotNull(message = "operatorid is must") Integer operatorid,
			@NotNull(message = "bill type must") Integer bill_type,
			@NotNull(message = "useragent type is must") Integer useragent,
			@NotBlank(message = "fromdate is must") String fromdate,
			@NotBlank(message = "todate is must") String todate,
			@NotBlank(message = "searchname is must") String searchname,
			@NotNull(message = "report  must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getBillCollectionReport(operatorid, bill_type, useragent, fromdate, todate,
				searchname, reporttype, username, role, response);
	}

	@GetMapping("/getlcoMonthwiseActivationReport")
	public ResponseEntity<?> getlcoMonthwiseActivationReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@NotBlank(message = "username is must") String username,
			@NotNull(message = "operatorid is must") Integer operatorid,
			@NotBlank(message = "fromdate must") String fromdate, @NotBlank(message = "todate must") String todate,
			@NotNull(message = "report type is must") Integer reporttype, HttpServletResponse response

	) {
		return packagereportService.getlcoMonthwiseActivationReport(operatorid, fromdate, todate, reporttype, response);
	}

	@GetMapping("/getBillCollectionSmartcardReport")
	public ResponseEntity<?> getBillCollectionSmartcardReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@NotNull(message = "operatorid is must") Integer operatorid,
			@NotBlank(message = "fromdate is must") String fromdate,
			@NotBlank(message = "todate is must") String todate,
			@NotBlank(message = "smartcard is must") String smartcard,
			@NotNull(message = "report  must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.getBillCollectionSmartcardReport(operatorid, smartcard, fromdate, todate,
				reporttype, response);
	}

	@GetMapping("/getcomboPackageUpdateHistoryReport")
	public ResponseEntity<?> getcomboPackageUpdateHistoryReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "packageid is must") Integer packageid,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype, HttpServletResponse response) {
		return packagereportService.getcomboPackageUpdateHistoryReport(fromdate, todate, packageid, role, reporttype,
				packagetype, response);
	}

	@GetMapping("/getPackageReferenceReport")
	public ResponseEntity<?> getPackageReferenceReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "packagetype is must") Integer packagetype, HttpServletResponse response) {
		return packagereportService.getPackageReferenceReport(fromdate, todate, role, reporttype, packagetype,
				response);
	}

	@GetMapping("/getCaswiseFirsttimeActivationReport")
	public ResponseEntity<?> getCaswiseFirsttimeActivationReport(
			@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "todate is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "type is must") Integer type,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "castype is must") Integer castype, HttpServletResponse response) {
		return packagereportService.getCaswiseFirsttimeActivationReport(date, month, year, type, operatorid, role,
				reporttype, castype, response);
	}

	@GetMapping("/getpackageListforReport")
	public ResponseEntity<?> getpackageListforReport(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packagereportService.getpackageListforReport(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/getaddonpackageListforReport")
	public ResponseEntity<?> getaddonpackageListforReport(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packagereportService.getaddonpackageListforReport(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}

	@GetMapping("/asOnDateCasewiseAllProductActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateCasewiseAllProductActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "castype is must") Integer castype,
			@RequestParam @NotNull(message = "optype is must")Integer optype,
			HttpServletResponse response) {
		return packagereportService.asOnDateCasewiseAllProductActiveOrDeactiveSubscriptionReport(date, operatorid, type,
				reporttype, castype, optype,role,response);
	}

	@GetMapping("/getYearlyPaymentCollection")
	public ResponseEntity<?> getYearlyPaymentCollection(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,
			HttpServletResponse response) {
		return packagereportService.getYearlyPaymentCollection(year, reportgentype, response);

	}

	// this one for ajk
	@GetMapping("/getPaymentCollectionReport")
	public ResponseEntity<?> getPaymentCollectionReport(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "reportgeneratetype is must") Integer reportgentype,
			HttpServletResponse response) {
		return packagereportService.getPaymentCollectionReport(month, year, response, reportgentype);

	}

	@GetMapping("/getDistrictList")
	public ResponseEntity<?> getDistrictList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username) {
		if (role != null && username != null) {
			return packagereportService.getDistrictList(role, username);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getReparidSmartcardList")
	public ResponseEntity<?> getReparidSmartcardList(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must")Integer reporttype,
			HttpServletResponse response) {
		if (role != null && username != null) {
			return packagereportService.getReparidSmartcardList(role, username,reporttype,response);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}
	
	@GetMapping("/getAreaAndStreetWiseReport")
	public ResponseEntity<?> getAreaAndStreetWiseReport(@RequestParam @NotEmpty(message = "role is must") String role,
			@RequestParam @NotEmpty(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must")Integer operatorid,
			@RequestParam @NotNull(message = "areaid is must")Integer areaid,
			@RequestParam @NotNull(message = "streetid is must")Integer streetid,
			@RequestParam @NotNull(message = "reporttype is must")Integer reporttype,
			HttpServletResponse response) {
		if (role != null && username != null) {
			return packagereportService.getAreaAndStreetWiseReport(role, username,operatorid,areaid,streetid,reporttype,response);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Please check your input"));
		}
	}
	@GetMapping("/getChannelOrPackageAgeingReport")
	public ResponseEntity<?> getChannelOrPackageAgeingReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "type is must")Integer type,
			HttpServletResponse response) {
		return packagereportService.getChannelOrPackageAgeingReport(reporttype,type, response);

	}
	@PostMapping("/uploadFileReconcialiationReport")
	public ResponseEntity<?> uploadFileReconcialiationReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "file is must") MultipartFile file,
			@RequestParam @NotBlank(message = "fromdate is must") String fromdate,
			@RequestParam @NotBlank(message = "todate is must") String todate,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype,
			@RequestParam @NotNull(message = "isupload is must")Boolean isupload,
			 HttpServletResponse response) {

		return packagereportService.uploadFileReconcialiationReport(file, fromdate, todate, reporttype,isupload,
				response);

	}
	@GetMapping("/GetTransactionGroupList")
	public ResponseEntity<?> GetTransactionGroupList(@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username) {

					return packagereportService.GetTransactionGroupList();
	}
	
	@GetMapping("/getLcowiseMonthwiseActiveCountReport")
	public ResponseEntity<?> getLcowiseMonthwiseActiveCountReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "month is must") Integer month,
			@RequestParam @NotNull(message = "year is must") Integer year,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotNull(message = "reporttype is must")Integer reporttype,HttpServletResponse response) {
		return packagereportService.getLcowiseMonthwiseActiveCountReport(role, username,month,year,operatorid,reporttype,response);
	}

	@GetMapping("/GetDePairReport")
	public ResponseEntity<?> GetDePairReport(@RequestParam @NotBlank(message = "role is must ") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.GetDepairReport(reporttype, response);
	}


//	@GetMapping("/getSearchData")
//	public ResponseEntity<?> getSearchData(@RequestParam @NotBlank(message = "role is must") String role, @NotBlank(message = "username is must") String username,
//			@NotBlank(message = "searchname is must") String searchname) {
//		return packagereportService.getSearchData(searchname,role);
//	}
}
