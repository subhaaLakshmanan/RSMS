package com.ridsys.rsms.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackageDate {
	private int id;
	private String smartcard;
	private String expirydate;
	private int packageid;
	private String updateddate;
	private String logdate;
	private Integer monthup;
	private Integer yearup;
	private Integer dayup;
	private Integer monthexp;
	private Integer yearexp;
	private Integer dayexp;
	private String monthupstr;
	private String monthexpstr;
	private int noofdays;
		
		
	public PackageDate(String smartcard,  String logdate, String updateddate,String expirydate, Integer monthup, Integer yearup,
			Integer dayup, Integer monthexp, Integer yearexp, Integer dayexp) {
		super();
		System.out.println("smartcard"+smartcard+"logdate"+logdate);
		  this.smartcard = smartcard;
		    this.logdate = logdate;
		    this.updateddate = updateddate;
		    this.expirydate = expirydate;
		    this.monthup = monthup != null ? monthup : 0;
		    this.yearup = yearup != null ? yearup : 0;
		    this.dayup = dayup != null ? dayup : 0;
		    this.monthexp = monthexp != null ? monthexp : 0;
		    this.yearexp = yearexp != null ? yearexp : 0;
		    this.dayexp = dayexp != null ? dayexp : 0;
		   
	}
	
}
