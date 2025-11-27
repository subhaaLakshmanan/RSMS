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
import com.ridsys.rsms.DTO.MessageHistoryReporDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "MessageHistory.getLastTenList", query = "select mh.id as id,intend_id as intendid,intend_to as intendto,msg_content as msgcontent,font_color as fontcolor,bg_color as bgcolor,repeat_for as repeatfor, transaparancy as transparency,time_gap as timegap,duration,c.cas_name as casname,if(force_msg is true,'Force','Not Force') as forcedis,if(delete_msg is true,'Delete','Not Delete') as deletedis,mh.sent_date as sentdate,mh.force_msg as forcemsg,mh.delete_msg as deletemsg from message_history mh,cas_master c  where is_resend=0 and mh.castype=c.id order by mh.id desc limit 10", resultSetMapping = "Mapping.getMesagedetails")
@NamedNativeQuery(name = "MessageHistory.getById", query = "select mh.id as id,intend_id as intendid,intend_to as intendto,msg_content as msgcontent,font_color as fontcolor,bg_color as bgcolor,repeat_for as repeatfor, transaparancy as transparency,time_gap as timegap,duration,c.cas_name as casname,if(force_msg is true,'Force','Not Force') as forcedis,if(delete_msg is true,'Delete','Not Delete') as deletedis,mh.sent_date as sentdate,mh.force_msg as forcemsg,mh.delete_msg as deletemsg from message_history mh,cas_master c  where mh.id=:id and mh.castype=c.id", resultSetMapping = "Mapping.getMesagedetails")
@SqlResultSetMapping(name = "Mapping.getMesagedetails", classes = {
		@ConstructorResult(targetClass = MessageHistory.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "msgcontent", type = String.class),
				@ColumnResult(name = "fontcolor", type = String.class),
				@ColumnResult(name = "bgcolor", type = String.class),
				@ColumnResult(name = "repeatfor", type = String.class),
				@ColumnResult(name = "transparency", type = String.class),
				@ColumnResult(name = "timegap", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "forcedis", type = String.class),
				@ColumnResult(name = "deletedis", type = String.class),
				@ColumnResult(name = "sentdate", type = String.class),
				@ColumnResult(name = "forcemsg", type = Boolean.class),
				@ColumnResult(name = "deletemsg", type = Boolean.class)

		}) })

@NamedNativeQuery(name = "MessageHistory.getByForceactivelastrecord", query = "SELECT id,IF(msg_content IS NOT NULL AND LENGTH(msg_content) > 0, msg_content, 'N/A') AS msgcontent,sent_date as sentdate,intend_id as intendid,intend_to as intendto,coalesce(uid,'-') as uid,force_msg as forcemsg,delete_msg as deletemsg, scroll_msg as scrollmsg,language_type as languagetype,castype,bg_color as bgcolor,delete_date as deletedate,duration,font_color as fontcolor,font_size as fontsize,is_resend as isresend,mso_id as msoid,position,repeat_for as repeatfor,service_id as serviceid,time_gap as timegap,transaparancy as transparency FROM  message_history WHERE intend_id = :intendid AND force_msg = TRUE ORDER BY id DESC LIMIT 1", resultSetMapping = "Mapping.GetLastMessageDetails")
@SqlResultSetMapping(name = "Mapping.GetLastMessageDetails", classes = {
		@ConstructorResult(targetClass = MessageHistory.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "msgcontent", type = String.class),
				@ColumnResult(name = "sentdate", type = String.class),
				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class), @ColumnResult(name = "uid", type = String.class),
				@ColumnResult(name = "forcemsg", type = Boolean.class),
				@ColumnResult(name = "deletemsg", type = Boolean.class),
				@ColumnResult(name = "scrollmsg", type = Boolean.class),
				@ColumnResult(name = "languagetype", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "bgcolor", type = String.class),
				@ColumnResult(name = "deletedate", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "fontcolor", type = String.class),
				@ColumnResult(name = "fontsize", type = String.class),
				@ColumnResult(name = "isresend", type = Boolean.class),
				@ColumnResult(name = "msoid", type = Integer.class),
				@ColumnResult(name = "position", type = String.class),
				@ColumnResult(name = "repeatfor", type = String.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "timegap", type = String.class),
				@ColumnResult(name = "transparency", type = String.class),

		}) })

@NamedNativeQuery(name = "MessageHistory.getMessageHistoryByFromdateTodate", query = "select mh.msg_content as messagecontent,mh.sent_date as sentdate,CASE WHEN LENGTH(mh.intend_id) = 20 OR mh.intend_id = 1 THEN mh.intend_id ELSE (SELECT op.operator_name  FROM operator op WHERE mh.intend_id = op.operator_id  LIMIT 1)  END AS intendid,upper(mh.intend_to) as intendto,mh.uid,mh.force_msg as forcemsg,mh.delete_msg as deletemsg,mh.scroll_msg as scrollmsg,mh.language_type as languagetype,mh.font_color as fontcolor,mh.bg_color as bgcolor,mh.repeat_for as repeatfor,mh.duration,mh.transaparancy as transparency,mh.time_gap as timegap,ca.cas_name as casname, coalesce(CASE WHEN mh.font_color IS NULL OR mh.font_color = '' OR mh.font_color ='0' THEN 'Not available' WHEN mh.font_color = '0,128,0' THEN 'Green'  WHEN mh.font_color = '0,0,255' THEN 'Blue' WHEN mh.font_color = '255,255,0' THEN 'Yellow' WHEN mh.font_color = '255,105,180' THEN 'Pink' WHEN mh.font_color = '0,0,0' THEN 'Black' WHEN mh.font_color = '255,0,0' THEN 'Red' ELSE 'White' end,'Not available') as fontcolordisplay,coalesce(CASE WHEN mh.bg_color IS NULL OR mh.bg_color = '' OR mh.bg_color='0' THEN 'Not available' WHEN mh.bg_color = '0,128,0' THEN 'Green' WHEN mh.bg_color = '0,0,255' THEN 'Blue'  WHEN mh.bg_color = '255,255,0' THEN 'Yellow' WHEN mh.bg_color = '255,105,180' THEN 'Pink' WHEN mh.bg_color = '0,0,0' THEN 'Black' WHEN mh.bg_color = '255,0,0' THEN 'Red'  ELSE 'White' end,'Not available') as bgcolordisplay from message_history mh join cas_master ca on ca.id=mh.castype where mh.is_resend=0 and date(mh.sent_date) between :fromdate and :todate", resultSetMapping = "Mapping.GetMessageHistoryReport")
@SqlResultSetMapping(name = "Mapping.GetMessageHistoryReport", classes = {
		@ConstructorResult(targetClass = MessageHistoryReporDTO.class, columns = {
				@ColumnResult(name = "messagecontent", type = String.class),
				@ColumnResult(name = "deletemsg", type = Boolean.class),
				@ColumnResult(name = "scrollmsg", type = Boolean.class),
				@ColumnResult(name = "languagetype", type = String.class),
				@ColumnResult(name = "fontcolor", type = String.class),
				@ColumnResult(name = "bgcolor", type = String.class),
				@ColumnResult(name = "repeatfor", type = String.class),
				@ColumnResult(name = "duration", type = String.class),
				@ColumnResult(name = "transparency", type = String.class),
				@ColumnResult(name = "timegap", type = String.class),
				@ColumnResult(name = "sentdate", type = String.class),
				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class), 
				@ColumnResult(name = "uid", type = String.class),
				@ColumnResult(name = "forcemsg", type = Boolean.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "fontcolordisplay", type = String.class),
				@ColumnResult(name = "bgcolordisplay", type = String.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "message_history")
public class MessageHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "msg_content")
	private String msgcontent;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "sent_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String sentdate;
	private String uid;
	@Column(name = "force_msg")
	private boolean forcemsg = false;
	@Column(name = "delete_msg")
	private boolean deletemsg = false;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "intend_id")
	private String intendid;
	@Column(name = "scroll_msg")
	private boolean scrollmsg = false;
	@Column(name = "language_type")
	private String languagetype;
	private int castype = 0;
	@Column(name = "font_color")
	private String fontcolor;
	@Column(name = "bg_color")
	private String bgcolor;
	@Column(name = "repeat_for")
	private String repeatfor;
	private String duration;
	@Column(name = "time_gap")
	private String timegap;
	@Column(name = "delete_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String deletedate;
	@Column(name = "is_resend")
	private boolean isresend = false;
	@Column(name = "transaparancy")
	private String transparency;
	private String position;
	@Column(name = "font_size")
	private String fontsize;
	@Column(name = "service_id")
	private int serviceid = 0;
	@Transient
	private String forcedis;
	@Transient
	private String deletedis;
	@Transient
	private String casname;
	@Transient
	private String fontcolordisplay;
	@Transient
	private String bgcolordisplay;

	public MessageHistory(String intendid, String intendto, String msgcontent, String fontcolor, String bgcolor,
			String repeatfor, String duration, String timegap, boolean forcemsg, int castype, boolean isresend,
			String transparency, int serviceid, String fontsize, String sentdate) {
		super();
		this.intendto = intendto;
		this.intendid = intendid;
		this.msgcontent = msgcontent;
		this.castype = castype;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.timegap = timegap;
		this.isresend = isresend;
		this.transparency = transparency;
		this.fontsize = fontsize;
		this.serviceid = serviceid;
		this.forcemsg = forcemsg;
		this.sentdate = sentdate;

	}

	public MessageHistory(String intendid, String intendto, String msgcontent, String fontcolor, String bgcolor,
			String repeatfor, String duration, String timegap, boolean forcemsg, int castype, boolean isresend,
			String transparency, int serviceid, String fontsize, String uid, String sentdate

	) {
		super();
//		System.out.println("forcemsg****" + forcemsg);
		this.intendto = intendto;
		this.intendid = intendid;
		this.msgcontent = msgcontent;
		this.forcemsg = forcemsg;
		this.castype = castype;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.timegap = timegap;
		this.isresend = isresend;
		this.transparency = transparency;
		this.fontsize = fontsize;
		this.serviceid = serviceid;
		this.uid = uid;
		this.sentdate = sentdate;
	}

	public MessageHistory(int id, String intendid, String intendto, String msgcontent, String fontcolor, String bgcolor,
			String repeatfor, String transparency, String timegap, String duration, String casname, String forcedis,
			String deletedis, String sentdate, boolean forcemsg, boolean deletemsg

	) {
		super();
		this.id = id;
		this.msgcontent = msgcontent;
		this.intendto = intendto;
		this.sentdate = sentdate;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;
		this.intendid = intendid;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.timegap = timegap;
		this.transparency = transparency;
		this.casname = casname;
		this.forcedis = forcedis;
		this.deletedis = deletedis;
		this.sentdate = sentdate;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;

	}

	public MessageHistory(int id, String msgcontent, String sentdate, String intendid, String intendto, String uid,
			boolean forcemsg, boolean deletemsg, boolean scrollmsg, String languagetype, int castype, String bgcolor,
			String deletedate, String duration, String fontcolor, String fontsize, boolean isresend, int msoid,
			String position, String repeatfor, int serviceid, String timegap, String transparency) {
		super();
		this.id = id;
		this.msgcontent = msgcontent;
		this.intendto = intendto;
		this.sentdate = sentdate;
		this.uid = uid;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;
		this.msoid = msoid;
		this.intendid = intendid;
		this.scrollmsg = scrollmsg;
		this.languagetype = languagetype;
		this.castype = castype;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.repeatfor = repeatfor;
		this.duration = duration;
		this.timegap = timegap;
		this.deletedate = deletedate;
		this.isresend = isresend;
		this.transparency = transparency;
		this.position = position;
		this.fontsize = fontsize;
		this.serviceid = serviceid;
	}

}
