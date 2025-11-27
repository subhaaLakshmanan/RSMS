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

import com.ridsys.rsms.DTO.MailHistoryReportDTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "MailLog.getLastTenList", query = "select ml.id as id,intend_id as intendid,intend_to as intendto,sender,mail_title as mailtitle,message,expiry_date as expirydate,if(is_resend is true,'No Send','Resend') as resenddis,is_resend as isresend,c.cas_name as casname from mail_log ml,cas_master c  where is_resend=0 and ml.castype=c.id order by ml.id desc limit 10", resultSetMapping = "Mapping.getMailetails")
@NamedNativeQuery(name = "MailLog.getById", query = "select ml.id as id,intend_id as intendid,intend_to as intendto,sender,mail_title as mailtitle,message,expiry_date as expirydate,if(is_resend is true,'No Send','Resend') as resenddis,is_resend as isresend,c.cas_name as casname from mail_log ml,cas_master c  where  ml.id=:id and ml.castype=c.id", resultSetMapping = "Mapping.getMailetails")
@SqlResultSetMapping(name = "Mapping.getMailetails", classes = {
		@ConstructorResult(targetClass = MailLog.class, columns = { @ColumnResult(name = "id", type = Long.class),
				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "sender", type = String.class),
				@ColumnResult(name = "mailtitle", type = String.class),
				@ColumnResult(name = "message", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "resenddis", type = String.class),
				@ColumnResult(name = "isresend", type = Boolean.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "MailLog.getMailHistoryByFromdateTodate", query = "select m.intend_id as intendid,m.intend_to as intendto,m.sender,m.mail_title as mailtitle,m.message,m.log_date as sentdate,m.expiry_date as expirydate,ca.cas_name as casname from mail_log m join cas_master ca on ca.id=m.castype where m.is_resend=0 and date(m.log_date) between :fromdate and :todate", resultSetMapping = "Mapping.GetMailHistoryReport")
@SqlResultSetMapping(name = "Mapping.GetMailHistoryReport", classes = {
		@ConstructorResult(targetClass = MailHistoryReportDTO.class, columns = {

				@ColumnResult(name = "intendid", type = String.class),
				@ColumnResult(name = "intendto", type = String.class),
				@ColumnResult(name = "sender", type = String.class),
				@ColumnResult(name = "mailtitle", type = String.class),
				@ColumnResult(name = "message", type = String.class),
				@ColumnResult(name = "sentdate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })



@Entity
@Data
@NoArgsConstructor
@Table(name = "mail_log")
public class MailLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "intend_to")
	private String intendto;
	@Column(name = "intend_id")
	private String intendid;
	private String sender;
	@Column(name = "mail_title")
	private String mailtitle;
	private String message;
	@Column(name = "log_date")
	private String logdate;
	@Column(name = "expiry_date")
	private String expirydate;
	@Column(name = "is_resend")
	private boolean isresend = false;
	private int castype = 0;
	@Column(name = "mail_id")
	private int mailid = 0;
	@Transient
	private String resenddis;
	@Transient
	private String casname;
	@Transient
	private int d_type;

	public MailLog(String intendid, String intendto, String sender, String mailtitle, String message, String expirydate,
			boolean isresend, int castype, int mailid, String logdate) {
		super();
//		System.out.println("isresend***********:" + isresend);
		this.intendto = intendto;
		this.intendid = intendid;
		this.sender = sender;
		this.mailtitle = mailtitle;
		this.message = message;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.isresend = isresend;
		this.castype = castype;
		this.mailid = mailid;
	}

	public MailLog(Long id, String intendid, String intendto, String sender, String mailtitle, String message,
			String expirydate, String resenddis, boolean isresend, String casname) {
		super();
		this.id = id;
		this.intendto = intendto;
		this.intendid = intendid;
		this.sender = sender;
		this.mailtitle = mailtitle;
		this.message = message;
		this.expirydate = expirydate;
		this.isresend = isresend;
		this.resenddis = resenddis;
		this.casname = casname;
	}

}
