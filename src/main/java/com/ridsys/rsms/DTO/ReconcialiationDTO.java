package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ReconcialiationDTO {
	private int id;
	private String smsproductname;
	private String casproductname;
	private int smsproductid;
	private int casproductid;
	private String smschannelname;
	private String caschannelname;
	private String smsmismatch;
	private String casmismatch;
	private String logdate;
	private int producttype;
	private boolean ismatch;
	private String status;
	private double rate;
	private int chancasprodictid;
	private String caschanproduct;
	private int type;
	

	public ReconcialiationDTO(int id, String smsproductname, int smsproductid, String casproductname, int casproductid,int producttype,String logdate,boolean ismatch,
			String smschannelname, String caschannelname, String smsmismatch, String casmismatch
			) {
		super();
		System.out.println("testing***********");
		this.id = id;
		this.smsproductname = smsproductname;
		this.casproductname = casproductname;
		this.smsproductid = smsproductid;
		this.casproductid = casproductid;
		this.smschannelname = smschannelname;
		this.caschannelname = caschannelname;
		this.smsmismatch = smsmismatch;
		this.casmismatch = casmismatch;
		this.logdate = logdate;
		this.ismatch = ismatch;
	}
	
	

}
