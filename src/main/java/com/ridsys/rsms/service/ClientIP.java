package com.ridsys.rsms.service;

import javax.servlet.http.HttpServletRequest;

public interface ClientIP {

	String fetchClientIpAddr();
	String getClientIpAddress(HttpServletRequest request);

}
