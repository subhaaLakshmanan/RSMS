package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "ScrollVersion.getLastTenListScroll", query = "select sc.id as id,intend_id as intendid,intend_to as intendto,scroll_msg as scrollmsg,scroll_color as scrollcolor,scroll_bg_color as scrollbgcolor,if(repeat_for is null,'-',repeat_for) as repeatfor,if(transparency is null,'-',transparency) as transparency,if(time_gap is null,'-',time_gap) as timegap,if(duration is null,'-',duration) as duration,c.cas_name as casname,if(is_force is true,'Force','Not Force') as forcemsg,if(is_delete is true,'Delete','Not Delete') as deletemsg,sc.created_date as createddate,sc.is_force as isforce,sc.is_delete as isdelete from scroll_version sc,cas_master c  where sc.is_resend=0 and c.id=sc.castype order by sc.id desc limit 10", resultSetMapping = "Mapping.getscrolldetails")
@NamedNativeQuery(name = "ScrollVersion.getById", query = "select sc.id as id,intend_id as intendid,intend_to as intendto,scroll_msg as scrollmsg,scroll_color as scrollcolor,scroll_bg_color as scrollbgcolor,if(repeat_for is null,'-',repeat_for) as repeatfor,if(transparency is null,'-',transparency) as transparency,if(time_gap is null,'-',time_gap) as timegap,if(duration is null,'-',duration) as duration,c.cas_name as casname,if(is_force is true,'Force','Not Force') as forcemsg,if(is_delete is true,'Delete','Not Delete') as deletemsg,sc.created_date as createddate,sc.is_force as isforce,sc.is_delete as isdelete from scroll_version sc,cas_master c  where sc.id=:id and sc.castype=c.id", resultSetMapping = "Mapping.getscrolldetails")
@SqlResultSetMapping(name = "Mapping.getscrolldetails", classes = {
		@ConstructorResult(targetClass = ScrollVersion.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "scrollmsg", type = String.class),
				@ColumnResult(name = "scrollcolor", type = String.class),
				@ColumnResult(name = "scrollbgcolor", type = String.class),
				@ColumnResult(name = "repeatfor", type = String.class),
				@ColumnResult(name = "transparency", type = String.class),
				@ColumnResult(name = "timegap", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "forcemsg", type = String.class),
				@ColumnResult(name = "deletemsg", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "isforce", type = Boolean.class),
				@ColumnResult(name = "isdelete", type = Boolean.class)

		}) })

@NamedNativeQuery(name = "ScrollVersion.getScrollHistoryReportByFromdateTodate", query = "select sv.scroll_msg scrollmessage,sv.scroll_font_size as fontsize,sv.scroll_position as scrollposition,sv.scroll_version as scrollversion,sv.scroll_bg_color as scrollbgcolor,sv.scroll_color as scrollcolor,sv.created_date as createddate,sv.updated_date as updateddate,sv.intend_to as intendto,sv.intend_id as intendid,sv.repeat_for as repeatfor,coalesce(sv.duration,'-',sv.duration) as duration,coalesce(sv.time_gap,'-',sv.time_gap) as timegap,sv.language_type as languagetype,sv.is_force as isforce,coalesce(sv.transparency,'-',sv.transparency) as transparency,sv.castype,sv.service_id as serviceid,ca.cas_name as casname,CASE  WHEN sv.scroll_color = '0,128,0' THEN 'Green'  WHEN sv.scroll_color = '0,0,255' THEN 'Blue' WHEN sv.scroll_color = '255,255,0' THEN 'Yellow' WHEN sv.scroll_color = '255,105,180' THEN 'Pink' WHEN sv.scroll_color = '0,0,0' THEN 'Black' WHEN sv.scroll_color = '255,0,0' THEN 'Red' ELSE 'White' end as scrollcolordisplay,CASE WHEN sv.scroll_bg_color = '0,128,0' THEN 'Green' WHEN sv.scroll_bg_color = '0,0,255' THEN 'Blue'  WHEN sv.scroll_bg_color = '255,255,0' THEN 'Yellow' WHEN sv.scroll_bg_color = '255,105,180' THEN 'Pink' WHEN sv.scroll_bg_color = '0,0,0' THEN 'Black' WHEN sv.scroll_bg_color = '255,0,0' THEN 'Red'  ELSE 'White' end as scrollbgcolordisplay from scroll_version sv join cas_master ca on ca.id=sv.castype where sv.is_resend=0 and date(sv.created_date) between :fromdate and :todate", resultSetMapping = "Mapping.GetScrollHistoryReport")
@SqlResultSetMapping(name = "Mapping.GetScrollHistoryReport", classes = {
		@ConstructorResult(targetClass = ScrollHistoryReportDTO.class, columns = {

				@ColumnResult(name = "scrollmessage", type = String.class),
				@ColumnResult(name = "fontsize", type = String.class),
				@ColumnResult(name = "scrollposition", type = String.class),
				@ColumnResult(name = "scrollversion", type = Integer.class),
				@ColumnResult(name = "scrollbgcolor", type = String.class),
				@ColumnResult(name = "scrollcolor", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "repeatfor", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "timegap", type = String.class),
				@ColumnResult(name = "languagetype", type = String.class),
				@ColumnResult(name = "isforce", type = Boolean.class),
				@ColumnResult(name = "transparency", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "scrollcolordisplay", type = String.class),
				@ColumnResult(name = "scrollbgcolordisplay", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "scroll_version")
public class ScrollVersion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Lob
	@Column(name = "scroll_msg")
	private String scrollmsg;
	@Column(name = "scroll_font_size")
	private String scrollfontsize;
	@Column(name = "scroll_position")
	private String scrollposition;
	@Column(name = "scroll_version")
	private int scrollversion = 0;
	@Column(name = "scroll_color")
	private String scrollcolor;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "created_date")
	private String createddate;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "intend_id")
	private String intendid;
	private String duration;
	private String frequency;
	@Column(name = "time_gap")
	private String timegap;
	@Column(name = "language_type")
	private String languagetype;
	@Column(name = "scroll_bg_color")
	private String scrollbgcolor;
	private String transparency;
	@Column(name = "is_force")
	private boolean isforce = false;
	@Column(name = "is_delete")
	private boolean isdelete = false;
	@Column(name = "is_resend")
	private boolean isresend = false;
	@Column(name = "repeat_for")
	private String repeatfor;
	@Column(name = "service_id")
	private int serviceid = 0;
	private int castype = 0;
	@Transient
	private String casname;
	@Transient
	private String forcemsg;
	@Transient
	private String deletemsg;
	@Transient
	private String bgcolordisplay;
	@Transient
	private String fontcolordisplay;

	public ScrollVersion(String scrollmsg, String scrollfontsize, String scrollposition, int scrollversion,
			String scrollcolor, String intendid, String intendto, String timegap, String repeatfor, String duration,
			String languagetype, String scrollbgcolor, String transparency, int castype, boolean isforce,
			boolean isresend, int serviceid, String createddate) {
		super();
//		System.out.println("forcemsg***:" + id + "inedndid");
		this.scrollmsg = scrollmsg;
		this.scrollfontsize = scrollfontsize;
		this.scrollposition = scrollposition;
		this.scrollversion = scrollversion;
		this.scrollcolor = scrollcolor;
		this.createddate = createddate;
		this.intendto = intendto;
		this.intendid = intendid;
		this.duration = duration;
		this.timegap = timegap;
		this.languagetype = languagetype;
		this.scrollbgcolor = scrollbgcolor;
		this.transparency = transparency;
		this.isforce = isforce;
		this.isresend = isresend;
		this.repeatfor = repeatfor;
		this.serviceid = serviceid;
		this.castype = castype;
	}

	public ScrollVersion(int id, String intendid, String intendto, String scrollmsg, String scrollcolor,
			String scrollbgcolor, String repeatfor, String transparency, String timegap, String duration,
			String casname, String forcemsg, String deletemsg, String createddate, boolean isforce, boolean isdelete) {
		super();
//		System.out.println("forcemsg:" + id + "inedndid");
		this.id = id;
		this.scrollcolor = scrollcolor;
		this.intendto = intendto;
		this.intendid = intendid;
		this.duration = duration;
		this.timegap = timegap;
		this.scrollbgcolor = scrollbgcolor;
		this.transparency = transparency;
		this.repeatfor = repeatfor;
		this.casname = casname;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;
		this.scrollmsg = scrollmsg;
		this.createddate = createddate;
		this.isforce = isforce;
		this.isdelete = isdelete;
	}

}
