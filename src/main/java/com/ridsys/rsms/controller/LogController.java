package com.ridsys.rsms.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.service.ClientIP;
@CrossOrigin(origins = "*",maxAge = 3600)
@RestController
@RequestMapping("/api/log")
public class LogController {
	@Autowired
	com.ridsys.rsms.repository.LogRepository logRepository;
	
	@Autowired
	ClientIP clientIP;
	
	@GetMapping("/IP")
	public String Index(jakarta.servlet.http.HttpServletRequest request) {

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
	public String Index1(jakarta.servlet.http.HttpServletRequest request) {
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
	

}
