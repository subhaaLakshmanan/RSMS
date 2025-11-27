package com.ridsys.rsms.DTO;

import java.util.List;

import lombok.Data;

@Data
public class BulkPackageResponse {
//	private List<BulkPackageDTO> packages;
	private double totalLcoAmount;
//	private double totalCustomerAmount;
	private double lcoBalance;
	private boolean amountStatus;
}
