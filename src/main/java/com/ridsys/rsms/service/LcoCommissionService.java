package com.ridsys.rsms.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.DTO.LcoCommissionDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.request.UpdateLcoMembershipRequest;

public interface LcoCommissionService {
	ResponseEntity<?> getLcogroupmasterList();
	
	ResponseEntity<?>getLcocommissionListByLcoGroupid(int lcogroupid);
	
	ResponseEntity<?>getlcoCommissionDetailsById(int id);
	
	ResponseEntity<?>updateLcoCommission(int id,boolean istax,boolean ispercentage,double commission,double rate);
	
	ResponseEntity<?>getproductMembershipList(int producttype,int lcogroupid);
	
	ResponseEntity<?>addProductMembsership(int producttype,int lcogroupid,List<LcoCommissionDTO> id,String role);
	
	ResponseEntity<?>getLcoGroupdetails();
	
	ResponseEntity<?>createLcoGroup(String groupname);
	
	ResponseEntity<?>getMembershipCountForReport();
	
	ResponseEntity<?>getOperatorListByLcoGroupId(int lcogroupid);
	
	ResponseEntity<?>updateLcoMembership(UpdateLcoMembershipRequest updatelcoreq);
	
	ResponseEntity<?> getLcogroupmasterListNotInLcogroupId(int lcogroupid);
	
	ResponseEntity<?>getOperatorMembershipFUPList();
	
	ResponseEntity<?>createLcoMembershipFUP(int operatorid,int usedcount,int sharecount);
	
	ResponseEntity<?>getLcoMembershipFUPDetails(int id);
	
	ResponseEntity<?>updateLcoMembershipFUPDetails(int id,int sharecount,int lcogroupid);
	
	ResponseEntity<?>getDistributorCommissionListByLcoGroupId(int lcogroupid);
	
	ResponseEntity<?>updateDistributorCommission(int id,double msoamount);
	
	ResponseEntity<?>getDistributroProductMembershipList(int producttype,int lcogroupid);
	
	ResponseEntity<?>addDistributorProductMembership(int producttype,int lcogroupid,List<LcoCommissionDTO> id,String role);
	
	ResponseEntity<?>GetDistributorGroupDetails();
	
	ResponseEntity<?>GetDistributorListNotInDistributor();
	
	ResponseEntity<?>createDistributorGroup(int distributorgroupid);
	
	ResponseEntity<?>getAvailableAndNotAvailableDistributorList(int distributorid);
	
	ResponseEntity<?>updateDistributor(int distributorid,String distributorlist);
	
	ResponseEntity<?>getDistributorMembershipDetailsByLcogroupid(int lcogroupid);
	
	ResponseEntity<?>updateDistributorMembership(UpdateLcoMembershipRequest lc);
	
	ResponseEntity<?>removeDistributor(int distributorid,boolean isdistributor);

}
