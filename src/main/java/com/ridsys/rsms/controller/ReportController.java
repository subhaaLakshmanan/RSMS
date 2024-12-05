package com.ridsys.rsms.controller;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
		if (castype != 0 && type != 0) {
			System.out.println("username:" + username);
			return packagereportService.getPackageModificationPdfReport(fromdate, todate, castype, type, reporttype,
					response);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please check your castype and type value"));
		}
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
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
		return packagereportService.asOnDateBaseActiveOrDeactiveSubscriptionReport(operatorid, date, type, reporttype,
				role, response);

	}

	@GetMapping("/asOnDateAddonActiveOrDeactiveSubscriptionReport")
	public ResponseEntity<?> asOnDateAddonActiveOrDeactiveSubscriptionReport(
			@RequestParam @NotBlank(message = "role is must") String role,
			@RequestParam @NotBlank(message = "username is must") String username,
			@RequestParam @NotNull(message = "operatorid is must") Integer operatorid,
			@RequestParam @NotBlank(message = "date is must") String date,
			@RequestParam @NotNull(message = "type is must") Boolean type,
			@RequestParam @NotNull(message = "reporttype is must") Integer reporttype, HttpServletResponse response) {
return packagereportService.asOnDateAddonActiveOrDeactiveSubscriptionReport(operatorid,date,type,reporttype,response);
	}
	
	
}
