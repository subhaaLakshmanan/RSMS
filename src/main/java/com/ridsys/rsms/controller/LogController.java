package com.ridsys.rsms.controller;


import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Log;
import com.ridsys.rsms.service.ClientIP;
import com.ridsys.rsms.service.LogService;
@CrossOrigin(origins = "*",maxAge = 3600)
@RestController
@RequestMapping("/api/log")
public class LogController {
	@Autowired
	com.ridsys.rsms.repository.LogRepository logRepository;
	
	
	@Autowired
	ClientIP clientIP;
	@Autowired
	private LogService logservice;
	
	@GetMapping("/IP")
	public String Index(javax.servlet.http.HttpServletRequest request) {

		String ClintIpAddress = clientIP.getClientIpAddress(request);
		System.out.println(request.getLocalAddr());
		System.out.println(request.getRemoteHost());
		System.out.println(request.getRemoteUser());
		System.out.println(request.getRequestURI());
		System.out.println(request.getLocalName());
		System.out.println(ClintIpAddress);
		System.out.println(request.getRemoteAddr());
		System.out.println(request.getRequestURL());
		System.out.println(request.getAuthType());
		return "IP_ADDRESS : " + ClintIpAddress;

	}

	@GetMapping("/IP1")
	public String Index1(javax.servlet.http.HttpServletRequest request) {
		String remoteAddr = "";
		if (request != null) {
			remoteAddr = request.getHeader("X-FORWARDED-FOR");
			if (remoteAddr == null || "".equals(remoteAddr)) {
				remoteAddr = request.getRemoteAddr();
			}
		}
		System.out.println(request.getRemoteHost());
		System.out.println(request.getRemoteAddr());
		System.out.println(remoteAddr);
		String ipAddress = request.getHeader("X-FORWARDED-FOR");
		ipAddress = request.getRemoteAddr();
		System.out.println(ipAddress);

		return remoteAddr;
	}
	@PostMapping("/createLogs")
	public void createLogs(HttpServletRequest request, @RequestBody Log log) {
//System.out.println(log.getData());
//		 System.out.println(log);
//		String ClintIpAddress = clientIP.getClientIpAddress(request);
//		log.setAccess_ip(clientIP.getClientIpAddress(request));
//		log.setAccess_ip(clientIP.fetchClientIpAddr());
//		System.out.println(log.getAccess_ip());
		log.setLog_date(Dateformat.getcurrentdatetime());
//		System.out.println(fetchClientIpAddr());
		logRepository.save(log);

	}
	
	@GetMapping("/GetLogDetails")
	public ResponseEntity<?>getlogdetails(@RequestParam @NotBlank(message = "role is must")String role,@RequestParam @NotBlank(message = "username is must")String username,@RequestParam @NotBlank(message = "fromdate is must")String fromdate,@RequestParam @NotBlank(message = "todate is must")String todate)
	{
		return logservice.getlogdetails(fromdate, todate);
	}
}
