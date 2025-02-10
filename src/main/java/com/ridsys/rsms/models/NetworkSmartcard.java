package com.ridsys.rsms.models;

import java.util.List;

import lombok.Data;

@Data
public class NetworkSmartcard {
	private List<SmartcardStatus> smartcardstatus;
	private int tacount;
	private int tdcount;
	private int tnotexpirycount;
	private int texpirycount;
	private int tblockcount;

}
