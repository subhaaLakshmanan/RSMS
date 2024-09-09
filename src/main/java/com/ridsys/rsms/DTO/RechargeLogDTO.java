package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RechargeLogDTO {
private double amount;
private int month;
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


public RechargeLogDTO(double amount, int month, String packagename) {
	super();
	this.amount = amount;
	this.month = month;
	this.packagename = packagename;
}
public RechargeLogDTO(int count, int month, String packagename) {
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
}
public RechargeLogDTO(int id, int operatorid,int transactiongrouptype,String transactiondate,String transactionremarks,  String transactionremarks1,int castype,double amount, int days, int packageid, String referenceid, String packagename,double balance 
		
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
}

}
