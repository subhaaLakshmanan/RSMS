package com.ridsys.rsms.responce;

import java.util.List;
import java.util.Map;

public class JwtResponse {
	private String token;
	private String type = "Bearer";
	private Long id;
	private String username;
	private String email;
	private List<String> roles;
	private Map<String, Boolean> navigationmap;
	private String access_ip;
	private boolean islco;
	private String password;
	boolean istopsubscription = false;
	boolean islcorecharge = false;
	boolean isinventoryupload = false;
	boolean isversion = false;

	
	public boolean isIstopsubscription() {
		return istopsubscription;
	}

	public void setIstopsubscription(boolean istopsubscription) {
		this.istopsubscription = istopsubscription;
	}

	public boolean isIslcorecharge() {
		return islcorecharge;
	}

	public void setIslcorecharge(boolean islcorecharge) {
		this.islcorecharge = islcorecharge;
	}

	public boolean isIsinventoryupload() {
		return isinventoryupload;
	}

	public void setIsinventoryupload(boolean isinventoryupload) {
		this.isinventoryupload = isinventoryupload;
	}

	public boolean isIsversion() {
		return isversion;
	}

	public void setIsversion(boolean isversion) {
		this.isversion = isversion;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isIslco() {
		return islco;
	}

	public void setIslco(boolean islco) {
		this.islco = islco;
	}

	public String getAccess_ip() {
		return access_ip;
	}

	public void setAccess_ip(String access_ip) {
		this.access_ip = access_ip;
	}

	public JwtResponse(String accessToken, Long id, String username, String email, List<String> roles,
			Map<String, Boolean> navigationmap, String access_ip, boolean islco, boolean istopsubscription,
			boolean islcorecharge, boolean isinventoryupload, boolean isversion) {
		this.token = accessToken;
		this.id = id;
		this.username = username;
		this.email = email;
		this.roles = roles;
		this.navigationmap = navigationmap;
		this.access_ip = access_ip;
		this.islco = islco;
		this.istopsubscription = istopsubscription;
		this.islcorecharge = islcorecharge;
		this.isinventoryupload = isinventoryupload;
		this.isversion = isversion;
	}

	public String getAccessToken() {
		return token;
	}

	public void setAccessToken(String accessToken) {
		this.token = accessToken;
	}

	public String getTokenType() {
		return type;
	}

	public void setTokenType(String tokenType) {
		this.type = tokenType;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public List<String> getRoles() {
		return roles;
	}

	public Map<String, Boolean> getNavigationmap() {
		return navigationmap;
	}

	public void setNavigationmap(Map<String, Boolean> navigationmap) {
		this.navigationmap = navigationmap;
	}
}
