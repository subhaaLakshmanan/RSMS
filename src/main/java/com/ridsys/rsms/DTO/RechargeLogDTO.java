package com.ridsys.rsms.DTO;


import java.math.BigDecimal;

import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RechargeLogDTO {
private BigDecimal amount;
private String month;
private String packagename;
private String monthname;
private int count;
private String transactiongroupname;
private String operatorname;
private int operatorid;
private BigDecimal lcoamount;
private BigDecimal currentbalance;
private BigDecimal oldbalance;
private String transactiondate;
private String transactionremarks;
private int id;
private String address;
private String contactnumber;
private String transactionremarks1;
private int days;
private String referenceid;
private int castype;
private int transactiongrouptype;
private BigDecimal balance;
private int packageid;
private BigDecimal tax;
private BigDecimal mrp;
private BigDecimal customeramount;
private String expirydate;
//
private double recharge;
private double cash;
private double online;
private double cheque;
private double detection;
private double total;
private String transactionid;
private double account;
private String transaction_date;
private String mode;
private double walletcredit;
private double walletshare;
private double sharepaid;
private double ridpaydetection;
private double ridpaycredit;
private double free;



public RechargeLogDTO(BigDecimal amount, String month,int transactiongrouptype,String packagename) {
	super();
	System.out.println("count:"+amount+"month"+month+"packagename:"+packagename);
	this.amount = amount;
	this.month = month;
	this.transactiongrouptype=transactiongrouptype;
	this.packagename=packagename;
	
	
}
public RechargeLogDTO(int count, String month, String packagename) {
	super();
	
	this.count = count;
	this.month = month;
	this.packagename = packagename;
}
public RechargeLogDTO(int operatorid,String operatorname, BigDecimal amount, String transactionremarks,String transactiondate, 
		String address, String contactnumber) {
	super();
	this.amount = amount;
	this.operatorname = operatorname;
	this.transactiondate = transactiondate;
	this.transactionremarks = transactionremarks;
	this.address = address;
	this.contactnumber = contactnumber;
	this.operatorid=operatorid;
}
public RechargeLogDTO(int id, int operatorid,int transactiongrouptype,String transactiondate,String transactionremarks,  String transactionremarks1,int castype,BigDecimal amount, int days, int packageid, String referenceid, String packagename,BigDecimal balance,
		String operatorname
		
		) {
	super();
	this.amount = amount;
	this.packagename = packagename;
	this.operatorid = operatorid;
	this.transactiondate = transactiondate;
	this.transactionremarks = transactionremarks;
	this.id = id;
	this.transactionremarks1 = transactionremarks1;
	this.days = days;
	this.referenceid = referenceid;
	this.castype = castype;
	this.transactiongrouptype = transactiongrouptype;
	this.balance=balance;
	this.packageid=packageid;
	this.operatorname=operatorname;
}


public RechargeLogDTO(int id,int packageid, String referenceid, int transactiongrouptype,String transactiongroupname,BigDecimal tax, String transactiondate, String packagename,int days,    BigDecimal lcoamount,
		BigDecimal mrp, BigDecimal customeramount,
		String expirydate) {
	super();
//	System.out.println("id************************"+id+"packageid"+packageid+"referenceid"+referenceid);
	this.packagename = packagename;

	this.lcoamount = lcoamount;
	this.transactiondate = transactiondate;
	this.id = id;
	this.days = days;
	this.referenceid = referenceid;
	this.transactiongrouptype = transactiongrouptype;
	this.tax = tax;
	this.mrp = mrp;
	this.customeramount = customeramount;
	this.expirydate = expirydate;
	this.packageid=packageid;
}
public RechargeLogDTO(int id,String transactiongroupname,String operatorname, int operatorid, BigDecimal lcoamount,BigDecimal oldbalance,BigDecimal currentbalance, 
		String transactiondate, String transactionremarks,String mode) {
	super();
	this.operatorname = operatorname;
	this.operatorid = operatorid;
	this.lcoamount = lcoamount;
	this.currentbalance = currentbalance;
	this.oldbalance = oldbalance;
	this.transactiondate = transactiondate;
	this.transactionremarks = transactionremarks;
	this.id = id;
	this.transactiongroupname=transactiongroupname;
	this.mode=mode;
}

//
public RechargeLogDTO(String transactiondate,int operatorid,String operatorname, double total,String transactiongroupname,String address,String contactnumber,String transactionid, 
String transactionremarks,int transactiongrouptype) {
	super();
	this.transactiondate=transactiondate;
	this.operatorid = operatorid;
	this.operatorname = operatorname;
	this.total = total;
	this.transactiongroupname=transactiongroupname;
	this.address = address;
	this.contactnumber = contactnumber;
	this.transactionid = transactionid;
	this.transactionremarks = transactionremarks;
	this.transactiongrouptype=transactiongrouptype;
}
public RechargeLogDTO( int operatorid,String operatorname, String transactiondate,double total,String transactiongroupname,String address,String contactnumber,String transactionid, 
String transactionremarks,int transactiongrouptype,String packagename) {
	super();
	this.operatorid = operatorid;
	this.operatorname = operatorname;
	this.total = total;
	this.transactiongroupname=transactiongroupname;
	this.address = address;
	this.contactnumber = contactnumber;
	this.transactionid = transactionid;
	this.transactionremarks = transactionremarks;
	this.transactiongrouptype=transactiongrouptype;
	this.packagename=packagename;
	this.transactiondate=transactiondate;
}

public RechargeLogDTO(String transaction_date,Double cheque,Double cash,Double account,Double online,Double detection,Double total) {
	super();
	System.out.println("testing:"+transaction_date+"checque:"+cheque+"cash:"+cash+"account:"+account+"online:"+online+"detection:"+detection+"total:"+total);
	this.transaction_date=transaction_date;
	this.cheque=cheque;
	this.cash=cash;
	this.account=account;
	this.online=online;
	this.detection=detection;
	this.total=total;
}
public RechargeLogDTO(String transaction_month,double walletcredit, double walletshare,double online,double detection, double sharepaid, double free, double ridpaycredit, 
		 double ridpaydetection, double total ) {
	super();
	this.online = online;
	this.free = free;
	this.detection = detection;
	this.total = total;
	this.transaction_date = transaction_month;
	this.walletcredit = walletcredit;
	this.walletshare = walletshare;
	this.sharepaid = sharepaid;
	this.ridpaydetection = ridpaydetection;
	this.ridpaycredit = ridpaycredit;
}

}
