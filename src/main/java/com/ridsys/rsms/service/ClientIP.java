package com.ridsys.rsms.service;

import jakarta.servlet.http.HttpServletRequest;

public interface ClientIP {

	String fetchClientIpAddr();
	String getClientIpAddress(HttpServletRequest request);

}
