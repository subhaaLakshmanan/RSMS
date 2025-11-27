package com.ridsys.rsms.DTO;

import java.math.BigDecimal;

import javax.persistence.ColumnResult;

import com.ridsys.rsms.responce.RechargeLogHistoryResponse;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RechargeLogHistoryDTO {

	private boolean isDistributor;
	private String extra2;
	private int type;
	private int packageid;
	private String extra1;
	private String comment;
	private String areaname;
	private String address;
	private String extra3;
	private String remarks2;
	private int transactiontype;
	private String customername;
	private String referenceid;
	private String productname;
	private int days;
	private String expirydate;
	private String transactiondate;
	private BigDecimal oldbalance;
	private BigDecimal lcoamount;
	private BigDecimal currentbalance;
	private String transactiongroup;
	private String remarks1;
	private String remarks;
	private String useragent;
	private int operatorid;
	private String operatorname;
	private double disamount;
	private double sublcoamount;
	private double disoldbalance;
	private double sublcooldbalance;
	private double disnewbalance;
	private double sublconewbalance;
	private boolean isrefund;
	private int transactiongrouptype;
	private int customerno;
	private int dummyarea;
	private String boxid;
	private String casformid;
	private BigDecimal creditamount;
	private BigDecimal debitamount;
	private RechargeLogHistoryResponse RechargeLogHistoryResponse;
	
	

	public RechargeLogHistoryDTO(boolean isDistributor, boolean isrefund, int transactiongrouptype, String extra2,
			int type, int packageid, String extra1, String comment, String areaname, String address, String extra3,
			String remarks2, int transactiontype, String customername, String referenceid, String productname, int days,
			String expirydate, String transactiondate, BigDecimal oldbalance, BigDecimal lcoamount,
			BigDecimal currentbalance, String transactiongroup, String remarks1, String remarks, String useragent,
			int operatorid, String operatorname, String boxid, String casformid, BigDecimal creditamount,
			BigDecimal debitamount) {
		super();

		this.isDistributor = isDistributor;
		this.isrefund = isrefund;
		this.transactiongrouptype = transactiongrouptype;
		this.extra2 = extra2;
		this.type = type;
		this.packageid = packageid;
		this.extra1 = extra1;
		this.comment = comment;
		this.areaname = areaname;
		this.address = address;
		this.extra3 = extra3;
		this.remarks2 = remarks2;
		this.transactiontype = transactiontype;
		this.customername = customername;
		this.referenceid = referenceid;
		this.productname = productname;
		this.days = days;
		this.expirydate = expirydate;
		this.transactiondate = transactiondate;
		this.oldbalance = oldbalance;
		this.lcoamount = lcoamount;
		this.currentbalance = currentbalance;
		this.transactiongroup = transactiongroup;
		this.remarks1 = remarks1;
		this.remarks = remarks;
		this.useragent = useragent;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.boxid = boxid;
		this.casformid = casformid;
		this.creditamount = creditamount;
		this.debitamount = debitamount;
	}

	public RechargeLogHistoryDTO(int customerno, int dummyarea, String extra1, String comment, String address,
			String areaname, String extra3, String remarks2, int transactiontype, String customername,
			String referenceid, String productname, int days, String expirydate, String transactiondate,
			BigDecimal oldbalance, BigDecimal lcoamount, BigDecimal currentbalance, String transactiongroup,
			String remarks1, String remarks, String useragent, int operatorid, String operatorname, String boxid,
			String casformid, BigDecimal creditamount, BigDecimal debitamount) {
		super();
//		System.out.println("get data"+referenceid);
		this.customerno = customerno;
		this.dummyarea = dummyarea;
		this.extra1 = extra1;
		this.comment = comment;
		this.address = address;
		this.areaname = areaname;
		this.extra3 = extra3;
		this.remarks2 = remarks2;
		this.transactiontype = transactiontype;
		this.customername = customername;
		this.referenceid = referenceid;
		this.productname = productname;
		this.days = days;
		this.expirydate = expirydate;
		this.transactiondate = transactiondate;
		this.oldbalance = oldbalance;
		this.lcoamount = lcoamount;
		this.currentbalance = currentbalance;
		this.transactiongroup = transactiongroup;
		this.remarks1 = remarks1;
		this.remarks = remarks;
		this.useragent = useragent;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.boxid = boxid;
		this.casformid = casformid;
		this.creditamount = creditamount;
		this.debitamount = debitamount;
	}

	public RechargeLogHistoryDTO(String address, String extra1, String areaname, int transactiontype,
			String customername, String referenceid, String productname, int days, String expirydate,
			String transactiondate, BigDecimal oldbalance, BigDecimal lcoamount, BigDecimal currentbalance,
			String remarks, String useragent, int operatorid, String operatorname, String boxid, String casformid,
			BigDecimal creditamount, BigDecimal debitamount) {
		super();

		this.address = address;
		this.extra1 = extra1;
		this.areaname = areaname;
		this.transactiontype = transactiontype;
		this.customername = customername;
		this.referenceid = referenceid;
		this.productname = productname;
		this.days = days;
		this.expirydate = expirydate;
		this.transactiondate = transactiondate;
		this.oldbalance = oldbalance;
		this.lcoamount = lcoamount;
		this.currentbalance = currentbalance;
		this.remarks = remarks;
		this.useragent = useragent;
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.boxid = boxid;
		this.casformid = casformid;
		this.creditamount = creditamount;
		this.debitamount = debitamount;
	}

}
