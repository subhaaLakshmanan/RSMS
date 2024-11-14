package com.ridsys.rsms.ENSCURITY;

import lombok.Data;

@Data
public class PackageInfo {
	private int product_id;
    private String start_date;
    private String end_date;
    private String intend_to;
    private String intend_id;
    private int pvr;
    private int hd_pvr;
    private int hd_status;
    private String rmn;
    private String toll_free_number;
    private String op_contact_number;
    private long subscriber_id;
    private String sms_code;
    private double balance; // for log purposy
    private double monthly_rental;
    private double day_per_view;
    private double last_recharged_amount;
    private String last_recharged_date;
    private String expiry_date;
    private int suspend_flag;
    private double recharge_amount;
    private int castype;
    private int cas_product_id;
}
