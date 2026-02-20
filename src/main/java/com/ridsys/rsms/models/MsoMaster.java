package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "mso_master", uniqueConstraints = { @UniqueConstraint(columnNames = "mso_name") })
public class MsoMaster {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "mso_name")
	private String msoName;

	@Column(name = "mso_logo")
	private String msoLogo;

	@Column(name = "mso_contact")
	private String msoContact;

	@Column(name = "mso_email")
	private String msoEmail;

	@Column(name = "mso_master_password")
	private String msoMasterPassword;

	@Column(name = "unauthorized_channel")
	private String unauthorizedChannel;

	private boolean isactive = true;

	@Column(name = "mso_userid", unique = true)
	private String msoUserid;

	@Column(name = "country_id")
	private int countryId;

	@Column(name = "mso_area")
	private String msoArea;

	@Column(name = "mso_street")
	private String msoStreet;

	@Column(name = "mso_state")
	private String msoState;

	@Column(name = "mso_pincode")
	private int msoPincode = 0;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "created_date")
	private String createdDate;

	@Column(name = "pan_no")
	private String panNo;

	@Column(name = "gst_no")
	private String gstNo;

	@Column(name = "msg_user_name")
	private String msgUserName;

	@Column(name = "msg_pswd")
	private String msgPswd;

	@Column(name = "msg_from")
	private String msgFrom;

	@Column(name = "sms_code")
	private String smsCode;

	@Column(name = "toll_free")
	private String tollFree;

	@Column(name = "msg_api_key")
	private String msgApiKey;

	@Column(name = "msg_sender")
	private String msgSender;

	@Column(name = "bulk_start")
	private String bulkStart;

	@Column(name = "bulk_stop")
	private String bulkStop;

	@Column(name = "is_cancel_days")
	private int isCancelDays = 0;

	@Column(name = "hide_cash_account")
	private boolean hideCashAccount = false;

	@Column(name = "is_payment_enable")
	private boolean isPaymentEnable = false;

	private String labelmso;
	private boolean isemi = false;

	@Column(name = "report_status")
	private boolean reportStatus = false;

	@Column(name = "chipid_force")
	private boolean chipidForce = false;
	
	@Column(name = "managepack")
	private boolean managepack = false;
	
	@Column(name = "calendarrecharge")
	private boolean calendarrecharge = false;

	@Column(name = "offlinerecharge")
	private boolean offlinerecharge = true;
	
	@Column(name="ishybridmso")
	private boolean ishybridmso=false;
	
	@Column(name="ismso_smsservice")
	private boolean ismsoSmsService=false;
	private boolean isiptvsms=false;
}
