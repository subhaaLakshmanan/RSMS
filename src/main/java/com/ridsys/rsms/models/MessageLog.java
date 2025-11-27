package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "message_log")
public class MessageLog {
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
	private boolean forcemsg = false;
	@Column(name = "delete_msg")
	private boolean deletemsg = false;
	@Column(name = "mso_id")
	private int msoid = 0;
	@Column(name = "intend_id")
	private String intendid;
	@Column(name = "no_of_time")
	private String nooftime;
	@Column(name = "time_gap")
	private String timegap;
	private String duration;
	@Column(name = "scroll_msg")
	private boolean scrollmsg=false;
	@Column(name = "language_type")
	private String languagetype;
	private int castype = 0;
	@Column(name = "font_color")
	private String fontcolor;
	@Column(name = "bg_color")
	private String bgcolor;
	@Column(name = "repeat_for")
	private String repeatfor;
	@Column(name = "delete_date")
	private String deletedate;
	@Column(name = "is_resend")
	private boolean isresend = false;
	@Column(name = "transaparancy")
	private String transparency;
	@Column(name = "service_id")
	private int serviceid = 0;

//	@Column(name="font_size")
//	private String fontsize;
	public MessageLog(String msgcontent, String intendid, String intendto, boolean forcemsg, boolean deletemsg,
			String nooftime, String duration, String timegap, String fontcolor, String bgcolor, String sentdate,
			int castype,boolean scrollmsg) {
		super();
		this.msgcontent = msgcontent;
		this.intendto = intendto;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;
		this.intendid = intendid;
		this.nooftime = nooftime;
		this.timegap = timegap;
		this.duration = duration;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.sentdate = sentdate;
		this.castype = castype;
		this.scrollmsg=scrollmsg;

	}

	public MessageLog(String msgcontent, String intendid, String intendto, boolean forcemsg, boolean deletemsg,
			String nooftime, String duration, String timegap, String fontcolor, String bgcolor, String uid,
			String sentdate, int castype, boolean isresend,boolean scrollmsg) {
		super();
		this.msgcontent = msgcontent;
		this.intendto = intendto;
		this.forcemsg = forcemsg;
		this.deletemsg = deletemsg;
		this.intendid = intendid;
		this.nooftime = nooftime;
		this.timegap = timegap;
		this.duration = duration;
		this.fontcolor = fontcolor;
		this.bgcolor = bgcolor;
		this.uid = uid;
		this.sentdate = sentdate;
		this.castype = castype;
		this.isresend = isresend;
		this.scrollmsg=scrollmsg;

	}

}
