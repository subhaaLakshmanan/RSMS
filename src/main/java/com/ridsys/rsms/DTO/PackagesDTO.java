package com.ridsys.rsms.DTO;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.ColumnResult;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PackagesDTO {

	private int packageid;
	private String packagename;
	private BigDecimal mrp;
	private double tax;
	private BigDecimal customeramount;
	private BigDecimal lcoamount;
	private String channellist;
	private String casname;
	private int count1;
	private int count2;
	private int count3;
	private int count4;
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	private boolean isactive;
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	private List<ChannelDTO> channellistname;
	@JsonInclude(JsonInclude.Include.NON_EMPTY)
	private int casproductid;

	public PackagesDTO(int packageid, String packagename, BigDecimal mrp, double tax, BigDecimal customeramount,
			BigDecimal lcoamount, String channellist, String casname) {
		super();
		this.packageid = packageid;
		this.packagename = packagename;
		this.mrp = mrp;
		this.tax = tax;
		this.customeramount = customeramount;
		this.lcoamount = lcoamount;
		this.channellist = channellist;
		this.casname = casname;
	}
	public PackagesDTO(int casproductid,String packagename,String channellist, boolean isactive) {
		super();
		this.packagename = packagename;
		this.casproductid = casproductid;
		this.isactive = isactive;
		this.channellist=channellist;
	}
}
