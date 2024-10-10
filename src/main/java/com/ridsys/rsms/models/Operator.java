package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.comm.Dateformat;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Operator.findByIsactive", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive=:isactive", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findAllByOperatorid", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive=:isactive and Operator_Id not in(:operatorid)", resultSetMapping = "Mapping.GetOpDetails")
@SqlResultSetMapping(name = "Mapping.GetOpDetails", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })
@NamedNativeQuery(name = "Operator.getOperatorListByOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where find_in_set(operator_id, :operatorlist)>0", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getOperatorListByNotAvailableOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where operator_id not in (:operatorlist)", resultSetMapping = "Mapping.GetOpList")
@SqlResultSetMapping(name = "Mapping.GetOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

@NamedNativeQuery(name="Operator.getOperatorlistByOperatorid",query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard where op.operator_id=:operatorid GROUP BY op.Operator_ID ORDER BY op.Operator_ID",resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name="Operator.getAllOperatorList",query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard  GROUP BY op.Operator_ID ORDER BY op.Operator_ID",resultSetMapping = "Mapping.GetAllOpDetails")
@SqlResultSetMapping(name="Mapping.GetAllOpDetails",classes = {
		@ConstructorResult(targetClass = OperatorDTO.class,columns = {
				@ColumnResult(name="operatorid",type = Integer.class),
				@ColumnResult(name="operatorname",type = String.class),
				@ColumnResult(name="area",type = String.class),
				@ColumnResult(name="balance",type = Double.class),
				@ColumnResult(name="contactnumber1",type = String.class),
				@ColumnResult(name="userid",type = String.class),
				@ColumnResult(name="password",type = String.class),
				@ColumnResult(name="isonlinepayment",type = Boolean.class),
				@ColumnResult(name="enableforce",type = Boolean.class),
				@ColumnResult(name="sublcorecharge",type = Boolean.class),
				@ColumnResult(name="businessname",type = String.class),
				@ColumnResult(name="connectioncount",type = Integer.class),
				@ColumnResult(name="activecount",type = Integer.class),
				@ColumnResult(name="expiredcount",type = Integer.class),
				@ColumnResult(name="newcount",type = Integer.class),
				@ColumnResult(name="blockcount",type = Integer.class),
				@ColumnResult(name="boxinhand",type = Integer.class),
				@ColumnResult(name="totalbox",type = Integer.class),
				@ColumnResult(name="address",type = String.class),
				@ColumnResult(name = "state",type = String.class),
				@ColumnResult(name="pincode",type = String.class),
				@ColumnResult(name="mail",type = String.class),
				@ColumnResult(name="lcobusinessid",type = Integer.class),
				@ColumnResult(name="nameheader",type = String.class),
				@ColumnResult(name="paymentid",type = Integer.class),
				@ColumnResult(name="islabel",type = Boolean.class),
				@ColumnResult(name="offlinepaymentsublco",type = Boolean.class),
				@ColumnResult(name="walletshare",type = Boolean.class),
				@ColumnResult(name="bulk",type = Boolean.class),
				@ColumnResult(name="recurring",type = Boolean.class),
				@ColumnResult(name="iscancel",type = Boolean.class),
				@ColumnResult(name="fullrefund",type = Boolean.class),
				@ColumnResult(name="isridpay",type = Boolean.class),
				@ColumnResult(name="plan",type = Boolean.class),
				@ColumnResult(name="date",type = Boolean.class),
				@ColumnResult(name="datetodate",type = Boolean.class),
				@ColumnResult(name="subscriberlock",type = Boolean.class),
				@ColumnResult(name="isactive",type = Boolean.class)
				
			
				
		})
})

@NamedNativeQuery(name = "Operator.getOperatorListByLcogroupId", query = "SELECT operator_id AS operatorid,operator_name AS operatorname,lco_group_id AS lcogroupid,COALESCE(lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator WHERE isactive ='true' AND lco_group_id = :lcogroupid", resultSetMapping = "Mapping.GetOpMembershipDetails")
@SqlResultSetMapping(name = "Mapping.GetOpMembershipDetails", classes = {
		@ConstructorResult(targetClass = OperatorDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name="operatorname",type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name="lcogroupupdateddate",type = String.class)
			
						}) })

@NamedNativeQuery(name = "Operator.getLocalChannelOperatorList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address  from operator where is_local=1", resultSetMapping = "Mapping.GetlocalchannelOpList")
@SqlResultSetMapping(name = "Mapping.GetlocalchannelOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name="contactnumber1",type = String.class),
				@ColumnResult(name="balance",type = Double.class),
				@ColumnResult(name="address",type = String.class)

		}) })


@Entity
@Data
@NoArgsConstructor
@Table(name = "operator")
public class Operator {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Operator_ID")
	private int operatorid;
	@Column(name = "Operator_Name")
	private String operatorname;
	@Column(name = "Address")
	private String address;
	@Column(name = "area")
	private String Area;
	@Column(name = "State")
	private String state;
	@Column(name = "Pincode")
	private String pincode;
	@Column(name = "Contact_Number1")
	private String contactnumber1;
	@Column(name = "Contact_Number2")
	private String contactnumber2;
	@Column(name="name_header")
	private String nameheader;
	@Column(name = "user_id")
	private String userid;
	private String password;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "Created_Date")
	private String createddate;
	private String isactive;
	private double balance;
	@Column(name="is_online_payment")
	private boolean isonlinepayment;
	@Column(name="is_bulk")
	private boolean isbulk;
	@Column(name="is_recuring")
	private boolean isrecurring;
	@Column(name="is_chat")
	private boolean ischat;
	@Column(name="is_cancel")
	private boolean iscancel;
	@Column(name="lco_list")
	private String lcolist;
	@Column(name="subscriber_discount")
	private int subscriberdiscount;
	@Column(name="is_collection")
	private boolean iscollection;
	@Column(name="group_id")
	private String groupid;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name="lco_group_updated_date")
	private String lcogroupupdateddate;
	@Column(name="is_local")
	private boolean islocal;
	@Column(name="lco_photo")
	private String lcophoto;
	@Column(name="lco_label")
	private String lcolabel;
	@Column(name="lco_group_id")
	private int lcogroupid;
	@Column(name="is_live_tv")
	private boolean islivetv;
	@Column(name="is_dashboard")
	private boolean isdashboard;
	@Column(name="is_discount")
	private boolean isdiscount;
	@Column(name="sublco_recharge")
	private boolean sublcorecharge;
	@Column(name="is_wallet_share")
	private boolean iswalletshare;
	@Column(name="sub_discount_type")
	private int subdiscounttype;
	@Column(name="subscriber_lock")
	private boolean subscriberlock;
	@Column(name="lco_business_id")
	private int lcobusinessid;
	@Column(name="is_full_refund")
	private boolean isfullrefund;
	private boolean isplan;
	private boolean isdate;
	private boolean isdatetodate;
	private boolean isfcas;
	@Column(name="enable_force")
	private boolean enableforce;
	@Column(name="is_ridpay")
	private boolean isridpay;
	@Column(name="is_label")
	private boolean islabel;
	@Column(name = "payment_id")
	private int paymentid;
	private String vlan;
	@Transient
	private String createdby;
	@Column(name = "Mail_ID")
	private String mail;

	public Operator(int operatorid, String operatorname) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
	}

	public Operator(String userid, String password,String operatorname, String area,String address, String state, String pincode,
			String contactnumber1, String contactnumber2, String createddate,String createdby,String mail,int lcogroupid,double balance,String nameheader, 
			int lcobusinessid, String isactive,String vlan) {
		super();
		this.operatorname = operatorname;
		this.address = address;
		this.Area = area;
		this.state = state;
		this.pincode = pincode;
		this.contactnumber1 = contactnumber1;
		this.contactnumber2 = contactnumber2;
		this.nameheader = nameheader;
		this.userid = userid;
		this.password = password;
		this.createddate = createddate;
		this.isactive = isactive;
		this.balance = balance;
		this.lcogroupid = lcogroupid;
		this.createdby = createdby;
		this.lcobusinessid=lcobusinessid;
		this.mail=mail;
		this.vlan=vlan;
	}

	public Operator(int operatorid, String operatorname, String contactnumber1, double balance,String address) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.address = address;
		this.contactnumber1 = contactnumber1;
		this.balance = balance;
	}

	
	public Operator(String operatorname, String address, String area, String state, String pincode,
			String contactnumber1,String mail,  String createddate, String isactive,String userid,String password, 
			String nameheader,boolean islocal,int lcobusinessid,int lcogroupid,String vlan) {
		super();
		this.operatorname = operatorname;
		this.address = address;
		Area = area;
		this.state = state;
		this.pincode = pincode;
		this.contactnumber1 = contactnumber1;
		this.userid = userid;
		this.password = password;
		this.createddate = createddate;
		this.isactive = isactive;
		this.islocal = islocal;
		this.mail = mail;
		this.lcobusinessid=lcobusinessid;
		this.lcogroupid=lcogroupid;
		this.vlan=vlan;
	}

	
}
