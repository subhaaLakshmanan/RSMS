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
import lombok.Data;
import lombok.NoArgsConstructor;
@NamedNativeQuery(name="MailLog.getLastTenList",query = "select ml.id as id,intend_id as intendid,intend_to as intendto,sender,mail_title as mailtitle,message,expiry_date as expirydate,if(is_resend is true,'No Send','Resend') as resenddis,is_resend as isresend,c.cas_name as casname from mail_log ml,cas_master c  where is_resend=0 order by ml.id desc limit 10",resultSetMapping = "Mapping.getMailetails")
@NamedNativeQuery(name="MailLog.getById",query = "select ml.id as id,intend_id as intendid,intend_to as intendto,sender,mail_title as mailtitle,message,expiry_date as expirydate,if(is_resend is true,'No Send','Resend') as resenddis,is_resend as isresend,c.cas_name as casname from mail_log ml,cas_master c  where  ml.id=:id and ml.castype=c.id",resultSetMapping = "Mapping.getMailetails")
@SqlResultSetMapping(name = "Mapping.getMailetails",classes = {
		@ConstructorResult(targetClass = MailLog.class,columns = {
				@ColumnResult(name="id",type = Long.class),
				@ColumnResult(name="intendid",type=String.class),
				@ColumnResult(name="intendto",type=String.class),
				@ColumnResult(name="sender",type=String.class),
				@ColumnResult(name="mailtitle",type=String.class),
				@ColumnResult(name="message",type = String.class),
				@ColumnResult(name="expirydate",type = String.class),
				@ColumnResult(name="resenddis",type = String.class),
				@ColumnResult(name="isresend",type = Boolean.class),
				@ColumnResult(name="casname",type = String.class),
			
				
		})
})


@Entity
@Data
@NoArgsConstructor
@Table(name="mail_log")
public class MailLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
	@Column(name="intend_to")
	private String intendto;
	@Column(name="intend_id")
	private String intendid;
	private String sender;
	@Column(name="mail_title")
	private String mailtitle;
	private String message;
	@Column(name="log_date")
	private String logdate;
	@Column(name="expiry_date")
	private String expirydate;
	@Column(name="is_resend")
	private boolean isresend;
	private int castype;
	@Column(name="mail_id")
	private int mailid;
	@Transient
	private String resenddis;
	@Transient
	private String casname;
	@Transient
	private int d_type;
	public MailLog(String intendid,String intendto,  String sender, String mailtitle, String message,String expirydate, boolean isresend, int castype, int mailid, String logdate
			) {
		super();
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
	public MailLog(Long id,String intendid, String intendto, String sender, String mailtitle, String message, String expirydate,
			String resenddis,boolean isresend,String casname) {
		super();
		this.id=id;
		this.intendto = intendto;
		this.intendid = intendid;
		this.sender = sender;
		this.mailtitle = mailtitle;
		this.message = message;
		this.expirydate = expirydate;
		this.isresend = isresend;
		this.resenddis = resenddis;
		this.casname=casname;
	}
	
	
	
}
