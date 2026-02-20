package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.DTO.MailHistoryReportDTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Fingerprint.getFingerprintReportByFromdateTodate", query = "select fp.intend_id as intendid,fp.message,fp.position,fp.bg_color as bgcolor,fp.font_size as fontsize,fp.font_color as fontcolor,fp.duration,fp.log_date as date,coalesce(fp.next_fp,'-',fp.next_fp) as nextfp,ca.cas_name as casname, CASE  WHEN fp.font_color = '0,128,0' THEN 'Green'  WHEN fp.font_color = '0,0,255' THEN 'Blue' WHEN fp.font_color = '255,255,0' THEN 'Yellow' WHEN fp.font_color = '255,105,180' THEN 'Pink' WHEN fp.font_color = '0,0,0' THEN 'Black' WHEN fp.font_color = '255,0,0' THEN 'Red' ELSE 'White' end as fontcolordisplay,CASE WHEN fp.bg_color = '0,128,0' THEN 'Green' WHEN fp.bg_color = '0,0,255' THEN 'Blue'  WHEN fp.bg_color = '255,255,0' THEN 'Yellow' WHEN fp.bg_color = '255,105,180' THEN 'Pink' WHEN fp.bg_color = '0,0,0' THEN 'Black' WHEN fp.bg_color = '255,0,0' THEN 'Red'  ELSE 'White' end as bgcolordisplay from finger_print_log fp join cas_master ca on ca.id=fp.castype where date(fp.log_date) between :fromdate and :todate", resultSetMapping = "Mapping.GetFingerprintReport")
@SqlResultSetMapping(name = "Mapping.GetFingerprintReport", classes = {
		@ConstructorResult(targetClass = FingerprintHistoryReportDTO.class, columns = {

				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "message", type = String.class),
				@ColumnResult(name = "position", type = String.class),
				@ColumnResult(name = "bgcolor", type = String.class),
				@ColumnResult(name = "fontsize", type = String.class),
				@ColumnResult(name = "fontcolor", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "date", type = String.class), @ColumnResult(name = "nextfp", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "fontcolordisplay", type = String.class),
				@ColumnResult(name = "bgcolordisplay", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "finger_print_log")
public class Fingerprint {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "intend_id")
	private String intendid;
	private String position;
	private String message;
	@Column(name = "bg_color")
	private String bgcolor;
	@Column(name = "font_size")
	private String fontsize;
	@Column(name = "font_color")
	private String fontcolor;
	private String duration;
	@Column(name = "log_date")
	 @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "next_fp")
	private String nextfp;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "end_date")
	 @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String enddate;
	
	@Column(name = "start_date")
	 @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String startdate;
	@Column(name = "repeat_for")
	private String repeatfor;
	@Column(name = "castype")
	private int castype = 0;
	@Column(name = "service_id")
	private int serviceid = 0;
	@Column(name = "time_gap")
	private String timegap;
	private String transparancy;
	@Column(name = "fp_type")
	private String fptype;
	private String type;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "is_force")
	private boolean isforce = false;
	@Column(name = "is_resend")
	private boolean isresend = false;
	@Column(name = "position_type")
	private String positiontype;
	private int x = 0;
	private int y = 0;
	@Column(name = "show_style")
	private int showstyle = 0;
	private boolean isdelete = false;
	@Transient
	private String extra1;
	@Transient
	private String extra2;
	@Transient
	private String extra3;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private String covertype;
	@Transient
	private String display_status;
	@Transient
	private boolean visible;
	@Transient
	private String hh;
	@Transient
	private String mm;
	@Transient
	private String ss;
	@Transient
	private String font_style;
	@Transient
	private String servicename;
	@Transient
	private String casname;
	@Transient
	private String lconame;
	@Transient
	private String fontcolordisplay;
	@Transient
	private String bgcolordisplay;

	public Fingerprint(String bgcolor, String duration, String fontcolor, String fontsize, String intendid,
			String message, String position, String repeatfor, String startdate, String enddate, int castype,
			String positiontype, int x, int y, String type, String fptype, String timegap, String transparancy,
			boolean isforce, int serviceid, String intendto, String logdate,boolean isdelete) {
		super();
		this.bgcolor = bgcolor;
		this.duration = duration;
		this.fontcolor = fontcolor;
		this.fontsize = fontsize;
		this.intendid = intendid;
		this.message = message;
		this.position = position;
		this.repeatfor = repeatfor;
		this.startdate = startdate;
		this.enddate = enddate;
		this.castype = castype;
		this.positiontype = positiontype;
		this.x = x;
		this.y = y;
		this.type = type;
		this.fptype = fptype;
		this.timegap = timegap;
		this.transparancy = transparancy;
		this.isforce = isforce;
		this.serviceid = serviceid;
		this.intendto = intendto;
		this.logdate = logdate;
		this.isdelete=isdelete;

	}

	public Fingerprint(String bgcolor, String duration, String fontcolor, String fontsize, String intendid,
			String message, String position, String repeatfor, String enddate, int castype, String positiontype, int x,
			int y, String type, String fptype, String timegap, String transparancy, boolean isforce, int serviceid,
			String intendto, String startdate, String logdate,boolean isdelete) {
		super();
		this.bgcolor = bgcolor;
		this.duration = duration;
		this.fontcolor = fontcolor;
		this.fontsize = fontsize;
		this.intendid = intendid;
		this.message = message;
		this.position = position;
		this.repeatfor = repeatfor;
		this.enddate = enddate;
		this.castype = castype;
		this.positiontype = positiontype;
		this.x = x;
		this.y = y;
		this.type = type;
		this.fptype = fptype;
		this.timegap = timegap;
		this.transparancy = transparancy;
		this.isforce = isforce;
		this.serviceid = serviceid;
		this.intendto = intendto;
		this.startdate = startdate;
		this.logdate = logdate;
		this.isdelete=isdelete;

	}
	
	public Fingerprint(String bgcolor, String duration, String fontcolor, String fontsize, String intendid,
			String message, String position, String repeatfor, String startdate, String enddate, int castype,
			String positiontype, int x, int y, String type, String fptype, String timegap, String transparancy,
			boolean isforce, int serviceid, String intendto, String logdate,boolean isdelete,String nextfp) {
		super();
		this.bgcolor = bgcolor;
		this.duration = duration;
		this.fontcolor = fontcolor;
		this.fontsize = fontsize;
		this.intendid = intendid;
		this.message = message;
		this.position = position;
		this.repeatfor = repeatfor;
		this.startdate = startdate;
		this.enddate = enddate;
		this.castype = castype;
		this.positiontype = positiontype;
		this.x = x;
		this.y = y;
		this.type = type;
		this.fptype = fptype;
		this.timegap = timegap;
		this.transparancy = transparancy;
		this.isforce = isforce;
		this.serviceid = serviceid;
		this.intendto = intendto;
		this.logdate = logdate;
		this.isdelete=isdelete;
		this.nextfp=nextfp;

	}
}
