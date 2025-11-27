package com.ridsys.rsms.DTO;

import java.util.List;

import lombok.Data;

@Data
public class SubscriberInfo {
	private String intendTo;
	private String intendId;
	private int pvr;
	private int hdPvr;
	private int hdStatus;
	private String rmn;
	private String tollFreeNumber;
	private String opContactNumber;
	private long subscriberId;
	private String smsCode;
	private double balance; // for log purpose
	private double monthlyRental;
	private double dayPerView;
	private double lastRechargedAmount;
	private String lastRechargedDate;
	private String expiryDate;
	private int suspendFlag;
	private double rechargeAmount;
	private int casType;
	private List<PackageInformation> packageInfo;
	private List<PackageInformation> removePackageInfo;
	private List<PackageInformation> lcoIncomes;
	private List<PackageInformation> msoIncomes;
	private List<PackageInformation> logPackInfo;
	private int days;
	private double lcoRefund;
	private double msoAmount;
	private double customerPayAmount; //
	private double withoutBaseAmount;
	private double sublcoAmount;
	private double customerPayRate; // for without tax
	private double customerPayTax; // for tax only
	private double totalRefundToLco;
	private double cardOldBalance;
	private String oldExpiryDate;
	private int oldRemainingDays;
	private double oldDayPerView;
	private String newProductList;
	private String newProductListLog; // for log purpose
	private String removeProductList;
	private int opId;
	private String ip;
	private String remarks;
	private int suspendBy; // id by whom do
	private int resumeBy; // id by whom do
	private double totalAmountRecharge;
	private String lastUpdatedDate; // log date in smartcard recharge table
	private double basePackCusAmount;
	private double discountCusAmount;
	private double mrpCusAmount;
	private List<PackageInformation> sublcoIncomes;
	private List<PackageInformation> sublcoIncomeRefund;
	private double lcoDetectAmt;
	private double lcoCommissionAmt;
	private double emiAmt;
	private boolean isvisible;
	private double billbalance;
	private double opbalance;

}
