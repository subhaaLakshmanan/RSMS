package com.ridsys.rsms.models;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name="MessageHistory.getLastTenList",query = "select mh.id as id,intend_id as intendid,intend_to as intendto,msg_content as msgcontent,font_color as fontcolor,bg_color as bgcolor,repeat_for as repeatfor, transaparancy as transparency,time_gap as timegap,duration,c.cas_name as casname,if(force_msg is true,'Force','Not Force') as forcedis,if(delete_msg is true,'Delete','Not Delete') as deletedis,mh.sent_date as sentdate,mh.force_msg as forcemsg,mh.delete_msg as deletemsg from message_history mh,cas_master c  where is_resend=0 order by mh.id desc limit 10",resultSetMapping = "Mapping.getMesagedetails")
@NamedNativeQuery(name="MessageHistory.getById",query = "select mh.id as id,intend_id as intendid,intend_to as intendto,msg_content as msgcontent,font_color as fontcolor,bg_color as bgcolor,repeat_for as repeatfor, transaparancy as transparency,time_gap as timegap,duration,c.cas_name as casname,if(force_msg is true,'Force','Not Force') as forcedis,if(delete_msg is true,'Delete','Not Delete') as deletedis,mh.sent_date as sentdate,mh.force_msg as forcemsg,mh.delete_msg as deletemsg from message_history mh,cas_master c  where mh.id=:id and mh.castype=c.id",resultSetMapping = "Mapping.getMesagedetails")
@SqlResultSetMapping(name = "Mapping.getMesagedetails",classes = {
		@ConstructorResult(targetClass = MessageHistory.class,columns = {
				@ColumnResult(name="id",type = Integer.class),
				@ColumnResult(name="intendid",type=String.class),
				@ColumnResult(name="intendto",type=String.class),
				@ColumnResult(name="msgcontent",type=String.class),
				@ColumnResult(name="fontcolor",type=String.class),
				@ColumnResult(name="bgcolor",type = String.class),
				@ColumnResult(name="repeatfor",type = String.class),
				@ColumnResult(name="transparency",type = String.class),
				@ColumnResult(name="timegap",type = String.class),
				@ColumnResult(name="duration",type = String.class),
				@ColumnResult(name="casname",type = String.class),
				@ColumnResult(name="forcedis",type = String.class),
				@ColumnResult(name="deletedis",type = String.class),
				@ColumnResult(name="sentdate",type = String.class),
				@ColumnResult(name="forcemsg",type = Boolean.class),
				@ColumnResult(name="deletemsg",type = Boolean.class)
				
				
				
		})
})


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
	private String sentdate;
	private String uid;
	@Column(name = "force_msg")
	private boolean forcemsg;
	@Column(name = "delete_msg")
	private boolean deletemsg;
	@Column(name = "mso_id")
	private int msoid;
	@Column(name = "intend_id")
	private String intendid;
	@Column(name = "scroll_msg")
	private boolean scrollmsg;
	@Column(name = "language_type")
	private String languagetype;
	private int castype;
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
	private String deletedate;
	@Column(name = "is_resend")
	private boolean isresend;
	@Column(name="transaparancy")
	private String transparency;
	private String position;
	@Column(name = "font_size")
	private String fontsize;
	@Column(name = "service_id")
	private int serviceid;
	@Transient
	private String forcedis;
	@Transient
	private String deletedis;
	@Transient
	private String casname;

	public MessageHistory(String intendid, String intendto, String msgcontent, String fontcolor, String bgcolor,
			String repeatfor, String duration, String timegap, boolean forcemsg, int castype, boolean isresend,
			String transparency, int serviceid, String fontsize,String sentdate) 
	{
		super();
		this.intendto = intendto;
		this.intendid = intendid;
		this.msgcontent=msgcontent;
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
		this.forcemsg=forcemsg;
		this.sentdate=sentdate;
		
	}

	public MessageHistory(String intendid,String intendto,String msgcontent, String fontcolor, String bgcolor, String repeatfor, String duration,
			 String timegap,boolean forcemsg,  int castype,boolean isresend,String transparency,int serviceid, String fontsize ,String uid,String sentdate
			
			) {
		super();
		System.out.println("forcemsg****"+forcemsg);
		this.intendto = intendto;
		this.intendid = intendid;
		this.msgcontent=msgcontent;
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
		this.uid=uid;
		this.sentdate=sentdate;
	}

	public MessageHistory(int id,String intendid,String intendto,String msgcontent,  String fontcolor, String bgcolor, String repeatfor,String transparency,String timegap, String duration,
			String casname,String forcedis,String deletedis,String sentdate, boolean forcemsg, boolean deletemsg
			
			) {
		super();
		this.id=id;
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
		this.casname=casname;
		this.forcedis=forcedis;
		this.deletedis=deletedis;
		this.sentdate=sentdate;
		this.forcemsg=forcemsg;
		this.deletemsg=deletemsg;
		
	}
	

}
