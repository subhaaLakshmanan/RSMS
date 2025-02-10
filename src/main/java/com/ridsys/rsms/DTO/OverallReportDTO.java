package com.ridsys.rsms.DTO;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OverallReportDTO {
	private String productname;
	private int casproductid;
	private String casname;
	private int w1;
	private int w2;
	private int w3;
	private int w4;
	private int avg;
	private String monthyear;
	private int castype;

	@JsonInclude(JsonInclude.Include.NON_EMPTY) // Include only if not empty
	private int type;
	@JsonInclude(JsonInclude.Include.NON_EMPTY) // Include only if not empty
	private int id;
	private List<OverallReportDTO> packageDetails = new ArrayList<>();

	public OverallReportDTO(int casproductid, String productname, int castype, int w1, int w2, int w3, int w4,
			int avg) {
		super();
		this.casproductid = casproductid;
		this.productname = productname;
		this.castype = castype;
		this.w1 = w1;
		this.w2 = w2;
		this.w3 = w3;
		this.w4 = w4;
		this.avg = avg;
	}
	
	
	public OverallReportDTO(int casproductid,int castype,int id,String productname) {
		super();
		this.casproductid = casproductid;
		this.castype=castype;
		this.id=id;
		this.productname=productname;
	}
	
	public OverallReportDTO(int casproductid,String productname,int castype,String casname) {
		super();
		this.casproductid = casproductid;
		this.productname = productname;
		this.castype=castype;
		this.casname=casname;
	}
}
