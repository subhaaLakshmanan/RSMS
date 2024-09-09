package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.models.Broadcaster;
import com.ridsys.rsms.models.CategoryMaster;
import com.ridsys.rsms.models.ChannelTypeMaster;
import com.ridsys.rsms.models.DistributorMaster;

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
	
	ResponseEntity<?>multiSelectActiveForDistributor(List<Integer> id);
	
	ResponseEntity<?>multiSelectActiveForChannelType(List<Integer> id);
	
	ResponseEntity<?>multiSelectActiveForBroadcaster(List<Integer> id);
	
	ResponseEntity<?>multiSelectCategoryActive(List<Integer> id);

}
