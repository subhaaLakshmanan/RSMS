package com.ridsys.rsms.service;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface HybridService {
	Map<String, Object> getHybridInfo(Long hybridid, String role);

	ResponseEntity<?> updatehybridid(Long hybridid, String mobileno, String role,String username);

	ResponseEntity<?> uploadPhoto(MultipartFile file, Long hybrid, String role, String username, int type);

	ResponseEntity<?> updatepassword(String role, Long hybridid, String password);

	ResponseEntity<?> checkUser(String role, String username, String userid, String mobileno,int id);
	
	ResponseEntity<?> getSublcoSublist(String role,Long hybridid);
	
	ResponseEntity<?> updateUsernameHybridId(Long hybridid,String userid,String password, String role,int id,String mobileno);
	
	ResponseEntity<?>subscriberEdit(Long hybridid,int areaid,int streetid,String password,String customername,String mobileno);
	
	ResponseEntity<?>userCheck(String role, String userid,String mobileno);
	
	ResponseEntity<?>updateUsernameMobileHybridId(Long hybridid,String mobileno,String role,String userid,String newuserid,String newmobileno,String password,String olduserid);
	
}
