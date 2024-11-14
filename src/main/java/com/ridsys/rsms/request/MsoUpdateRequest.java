package com.ridsys.rsms.request;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class MsoUpdateRequest {
	@NotNull(message = "msoname is must")
	@NotEmpty(message = "msoname is must")
	private String msoname;
	@NotNull(message = "msoarea is must")
	@NotEmpty(message = "msoarea is must")
	private String msoarea;
	@NotNull(message = "msostreet is must")
	@NotEmpty(message = "msostreet is must")
	private String msostreet;
	@NotNull(message = "msostate is must")
	@NotEmpty(message = "msostate is must")
	private String msostate;
	@NotNull(message = "msopincode is must")
	@Min(100000)
	@Max(999999)
	private Integer msopincode;
	@NotNull(message = "msoemail is must")
	@NotEmpty(message = "msoemail is must")
	private String msoemail;
	@NotNull(message = "msocontact is must")
	@NotEmpty(message = "msocontact is must")
	private String msocontact;
	@NotNull(message = "panno is must")
	@NotEmpty(message = "panno")
	private String panno;
	@NotNull(message = "gstno is must")
	@NotEmpty(message = "gst no is must")
	private String gstno;
	@NotNull(message = "isemi is must")
	private Boolean isemi;
	@NotNull(message = "reportstatus is must")
	private Boolean reportstatus;
	@NotNull(message = "chipidforce is must")
	private Boolean chipidforce;
	@NotNull(message = "calendarrecharge is must")
	private Boolean calendarrecharge;
	@NotNull(message = "managepack is must")
	private Boolean managepack;
}
