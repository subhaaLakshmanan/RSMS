package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.LocalChannelCreateRequest;

@Service
public interface LocalChannelService {

	ResponseEntity<?> getAllLocalChannelList();
	
	ResponseEntity<?>getLocalChannelList();
	
	ResponseEntity<?>getLocalChannelOperatorlist();
	
	ResponseEntity<?>getLocalCreationAmountDetails(double channelrate,boolean istax);
	
	ResponseEntity<?>createLocalChannel(int channelid, int operatorid, double tax, double lcoprice,
			boolean istax, double channelrate, int lcn);
	
	ResponseEntity<?>updateLocalChannel(Long id, int channelId, int operatorId, double tax, double lcoPrice,
			boolean isTax, double channelRate, int lcn, boolean isActive);
	
	ResponseEntity<?>getLocalChannelByServiceid(int serviceid);
	
	ResponseEntity<?>getLocalChannelPayConfirmation(double paidamount, int serviceid, boolean iscredit);
	
	ResponseEntity<?>payLocalChannel(double paidamount, boolean iscredit, int serviceid, String role,
			int days, String newexpirydate);
	
	ResponseEntity<?>getAllLocalChannelBroadcasterList();
	
	ResponseEntity<?>createLocalChannelLTB(LocalChannelCreateRequest lc);
}
