package com.ridsys.rsms.service;

import org.springframework.stereotype.Component;

@Component
public class IsactiveService {
	public boolean true_isactive = true;
	public boolean false_isactive = false;
	public boolean true_isdefault = true;
	public boolean false_isdefault = false;
	public boolean true_fta = true;
	public boolean false_fta = false;
	public boolean true_ispercentage = true;
	public boolean false_ispercentage = false;
	public boolean true_isdelete = true;
	public boolean false_isdelete = false;
	public String initial_value = "0";
	public double initial_double_value = 0.0;
	public int initial_integer_value = 0;
	public boolean true_isoperator = true;
	public boolean false_isoperator = false;
	public String icasid = "6";
	public double ratecheck = 0;
	public String chanftatype = "1";
	public String chanpaytype = "2";
	public String chanalltype = "3";
	public String issactivetrue = "true";
	public int reportformat = 1;
	public String pin = "4321";
	public boolean isblock = false;
	public boolean true_isrecurring = true;
	public boolean true_isallocated = true;
	public boolean false_deallocated = false;
	public boolean false_isdefective = false;
	public int activation_servicetype = 1;
	public int deactivation_servicetype = 2;
	public String defectiveremarks = "Replace defective";
	public boolean uploadtypemanual = false;
	public boolean uploadtype = true;
	public boolean optypesmartcard = true;
	public boolean optypeboxid = false;
	public int idproofiddefault = 6;
	public int addressproofdefault = 2;
	public int addressproofno = 5;
	public String FirstTimeActiveRemarks = "first_time_activation";
	public int msoid = 1;
	public int planforbulk=4;
	public String comment="No Comment";
	public String remarks="Activation";
	public String baseremarks="Base";
	public String addonremarks="Addon";
	public String rechargeremarks="FIRST TIME ACTIVATION SMARTCARD RECHARGE";

}
