package com.ridsys.rsms.request;

import lombok.Data;

@Data
public class SubscriberEditRequest {

	private String customername;
	private int id;
	private String customerlastname;
	private String dateofbirth;
	private String address;
	private String landlineno;
	private boolean islivetv;
	private String casformid;
	private String fathername;
	private String mobileno;
	private String installaddress;
	private int dummyarea;
	private int customerno;
}
