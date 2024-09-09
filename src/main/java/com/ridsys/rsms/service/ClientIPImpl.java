package com.ridsys.rsms.service;

import java.net.InetAddress;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;


@Service
public class ClientIPImpl implements ClientIP {
	private Logger logger = LoggerFactory.getLogger(ClientIPImpl.class);

	private final String LOCALHOST_IPV4 = "127.0.0.1";

	private final String LOCALHOST_IPV6 = "0:0:0:0:0:0:0:1";
	private final String LOCALHOST = "000.000.000.000";

	public String fetchClientIpAddr() {
		HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.getRequestAttributes()))
				.getRequest();
		String ip = Optional.ofNullable(request.getHeader("X-FORWARDED-FOR")).orElse(request.getRemoteAddr());
		if (ip.equals("0:0:0:0:0:0:0:1"))
			ip = "127.0.0.1";
		Assert.isTrue(ip.chars().filter($ -> $ == '.').count() == 3, "Illegal IP: " + ip);
		return ip;
	}

	public String getClientIpAddress(HttpServletRequest request) {
		String clientIpAddress = request.getHeader("X - FORWARDED FOR");
		clientIpAddress = request.getRemoteAddr();
		if (LOCALHOST_IPV4.equals(clientIpAddress) || LOCALHOST_IPV6.equals(clientIpAddress)
				|| LOCALHOST.equals(clientIpAddress)) {
			try {
				InetAddress inetAddress = InetAddress.getLocalHost();
				clientIpAddress = inetAddress.getHostAddress();
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
			}
		}
		if (clientIpAddress.length() > 15 && clientIpAddress.indexOf(",") > 0) {

			clientIpAddress = clientIpAddress.substring(0, clientIpAddress.indexOf(","));
		} else {
			clientIpAddress = request.getRemoteAddr();
		}
		return clientIpAddress;
	}

}
