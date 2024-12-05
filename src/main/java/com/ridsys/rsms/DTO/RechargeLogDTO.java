package com.ridsys.rsms.DTO;


import javax.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RechargeLogDTO {
private Double amount;
private String month;
private String packagename;
private String monthname;
private int count;
private String transactiongroupname;
private String operatorname;
private int operatorid;
private double lcoamount;
private double currentbalance;
private double oldbalance;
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
private double balance;
private int packageid;
private double tax;
private double mrp;
private double customeramount;
private String expirydate;




public RechargeLogDTO(Double amount, String month,int transactiongrouptype,String packagename) {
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
public RechargeLogDTO(int operatorid,String operatorname, double amount, String transactionremarks,String transactiondate, 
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
public RechargeLogDTO(int id, int operatorid,int transactiongrouptype,String transactiondate,String transactionremarks,  String transactionremarks1,int castype,double amount, int days, int packageid, String referenceid, String packagename,double balance,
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


public RechargeLogDTO(int id,int packageid, String referenceid, int transactiongrouptype,String transactiongroupname,double tax, String transactiondate, String packagename,int days,    double lcoamount,
		double mrp, double customeramount,
		String expirydate) {
	super();
	System.out.println("id"+id+"packageid"+packageid+"referenceid"+referenceid);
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
public RechargeLogDTO(int id,String transactiongroupname,String operatorname, int operatorid, double lcoamount,double oldbalance,double currentbalance, 
		String transactiondate, String transactionremarks) {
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
}


}
