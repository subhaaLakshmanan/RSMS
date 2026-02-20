package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;
import com.ridsys.rsms.request.AddNewUserRequest;
import com.ridsys.rsms.request.TaxMasterCreateRequest;
import com.ridsys.rsms.request.TaxMasterUpdateRequest;
import com.ridsys.rsms.request.UpdateUserRequest;

public interface MasterService {

	ResponseEntity<?> createBroadcaster(Broadcaster brodcaster);

	ResponseEntity<?> createCategory(CategoryMaster category);

	ResponseEntity<?> createChannelType(ChannelTypeMaster channeltype);

	ResponseEntity<?> createDistributor(DistributorMaster dis);

	ResponseEntity<?> updateDistributor(DistributorMaster dis);

	ResponseEntity<?> updateChanneltype(ChannelTypeMaster channeltype);

	ResponseEntity<?> updateCategory(CategoryMaster category);

	ResponseEntity<?> updateBroadcaster(Broadcaster broadcaster);

	ResponseEntity<?> deleteCategory(String role, String username, List<Integer> id);

	ResponseEntity<?> deleteBroadcaster(String role, String username, List<Integer> id);

	ResponseEntity<?> deleteChanneltype(String role, String username, List<Integer> id);

	ResponseEntity<?> deleteDistributor(String role, String username, List<Integer> id);

	ResponseEntity<?> getbroadcasterlist(String role, String username, int type);

	ResponseEntity<?> getcategorylist(String role, String username, int type);

	ResponseEntity<?> getdistributorlist(String role, String username, int type);

	ResponseEntity<?> getchanneltypelist(String role, String username, int type);

	ResponseEntity<?> multiSelectActiveForDistributor(List<Integer> id);

	ResponseEntity<?> multiSelectActiveForChannelType(List<Integer> id);

	ResponseEntity<?> multiSelectActiveForBroadcaster(List<Integer> id);

	ResponseEntity<?> multiSelectCategoryActive(List<Integer> id);

	ResponseEntity<?> getAllPackagePlanList();

	ResponseEntity<?> createPackagePlan(int months);

	ResponseEntity<?> updatePackagePlan(int days, boolean isactive, int id);

	ResponseEntity<?> activeORDeactivePackagePlan(List<Integer> id, boolean type);

	ResponseEntity<?> getLocalChannelList();

	ResponseEntity<?> createLocalChannel(String channelname, String url, MultipartFile logo, int categoryid);

	ResponseEntity<?> updateLocalChannel(String channelname, String url, MultipartFile logo, int categoryid,
			boolean isactive, int id);

	ResponseEntity<?> getAllAdMasterList();

	ResponseEntity<?> createAdMaster(String adname, String adurl, String siteurl);

	ResponseEntity<?> updateAdmaster(String adname, String adurl, String siteurl, boolean isactive, int id);

	ResponseEntity<?> getAllRoles();

	ResponseEntity<?> getAllIdProofList();

	ResponseEntity<?> createIdProof(String idproofname);

	ResponseEntity<?> updateIdProof(String idproofname, boolean isdelete, int id);

	ResponseEntity<?> activeORDeactiveIdProof(List<Integer> id, boolean type);

	ResponseEntity<?> getAllAddressProofList();

	ResponseEntity<?> createAddressProof(String addressproofname);

	ResponseEntity<?> updateAddressProof(String addressproofname, boolean isdelete, int id);

	ResponseEntity<?> activeORDeactiveAddressProof(List<Integer> id, boolean type);

	ResponseEntity<?> getAllTaxList();

	ResponseEntity<?> createTax(TaxMasterCreateRequest tq);

	ResponseEntity<?> updateTax(TaxMasterUpdateRequest tq);

	ResponseEntity<?> activeORDeactiveTax(List<Integer> id, boolean type);

	ResponseEntity<?> getAllLoginList();

	ResponseEntity<?> addNewUser(AddNewUserRequest ar);
	
	ResponseEntity<?>updateUser(UpdateUserRequest ur);
	
	ResponseEntity<?>getLoginList();
	
	ResponseEntity<?>updateLiscense(String date);
	
	ResponseEntity<?>getallNavigationList(int loginid);
	
	ResponseEntity<?>loginUpdatePermission(int loginid,String navigationlist);
	
	ResponseEntity<?> createStreamUrl(String streamurl,String servername);
	ResponseEntity<?> UpdateStreamUrl(String streamurl,String servername,int streamid);
	ResponseEntity<?> StreamUrlList();

}
