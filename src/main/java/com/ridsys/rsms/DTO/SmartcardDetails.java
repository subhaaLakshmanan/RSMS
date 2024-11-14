package com.ridsys.rsms.DTO;

import com.ridsys.rsms.models.AddonpackageMst;
import com.ridsys.rsms.models.SubscriberAccounts;

import lombok.Data;

@Data
public class SmartcardDetails {
	 private String customername;
	    private String mobileno;
	    private Long subaccountsid;
	    private String operatorname;
	    private String email;
	    private String smartcard;
	    private String boxid;
	    private String newboxid;
	    private int status;
	    private int smartpackcount;
	    private String smartpackagename;
	    private String expirydate;
	    private boolean forcemsg;
	    private String statusdisplay;
	    private String pinnumber;
	    private String address;
	    private int acount;
	    private int dcount;
	    private int tcount;
	    private int ncount;
	    private int bcount;
	    private int operatorid;
	    private int orderid;
	    private int totalcomplaint;
	    private AddonpackageMst getaddonpack;
	    private String message;
	    private String areaname;
	    private String streetname;
	    private String employeename;
	    private SubscriberAccounts subaccounts;
	    private boolean pvrsupport;
	    private String pvrdisplay;
	    private boolean isboxblock;
	    private String activationdate;
	    private String deactivationdate;
	    private String reactivationdate;
	    private String createddate;
	    private int currentstatus;
	    private int addonid;
	    private int channelcount;
	    private String addonpackagename;
	    private double packagerate;
	    private String smssentdate; 
	    private String forcemsgdate; 
	    private String fplogdate;
	    private String otalogdate;
	    private double opbalance;
	    private int castype;
	    private int subid;
	    private int totallco;
	    private int totalchannels;
	    private int paychannels;
	    private int ftachannels;
	    private int suspendstatus;
	    private boolean isrecuring;
	    private int packageid;
	    private String package_status;
	    private boolean boxstatus;
	    private double cardbalance;
	    private int newpackageid;
	    private boolean castypedisplay;
	    private int firstTimeActivationDisable;
	    private boolean showPairUnpair;
	    private String logdate;
	    private boolean statusSus;
	  	    
}
