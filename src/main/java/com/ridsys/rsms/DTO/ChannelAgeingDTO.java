package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class ChannelAgeingDTO {
	private int productid;
    private String productname;
    private String casname;
    private int castype;
    private int days;
    private int count1;
    private int count2;
    private int count3;
    private int count4;
    private int count5;
    private int count6;
    private int count7;
    private int count8;
    private int count9;
    private int count10;
    private int count11;
    private int type;
	public ChannelAgeingDTO(int productid, String productname, String casname, int castype, int days, int count1,
			int count2, int count3, int count4, int count5, int count6, int count7, int count8, int count9, int count10,
			int count11) {
		super();
		this.productid = productid;
		this.productname = productname;
		this.casname = casname;
		this.castype = castype;
		this.days = days;
		this.count1 = count1;
		this.count2 = count2;
		this.count3 = count3;
		this.count4 = count4;
		this.count5 = count5;
		this.count6 = count6;
		this.count7 = count7;
		this.count8 = count8;
		this.count9 = count9;
		this.count10 = count10;
		this.count11 = count11;
	}

	public ChannelAgeingDTO(int productid, String productname, String casname, int castype, int days, int count1,
			int count2, int count3, int count4, int count5, int count6, int count7, int count8, int count9, int count10,
			int count11,int type) {
		super();
		this.productid = productid;
		this.productname = productname;
		this.casname = casname;
		this.castype = castype;
		this.days = days;
		this.count1 = count1;
		this.count2 = count2;
		this.count3 = count3;
		this.count4 = count4;
		this.count5 = count5;
		this.count6 = count6;
		this.count7 = count7;
		this.count8 = count8;
		this.count9 = count9;
		this.count10 = count10;
		this.count11 = count11;
		this.type=type;
	}

    
    
}
