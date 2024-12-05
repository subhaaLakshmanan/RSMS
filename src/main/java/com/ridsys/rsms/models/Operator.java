package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.comm.Dateformat;

import java.math.BigDecimal;

import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Operator.findByIsactive", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive=:isactive order by operator_id", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findAllByOperatorid", query = "select op.Operator_ID as operatorid,op.Operator_Name as operatorname from operator op  left join (select operator_id from operator where find_in_set(operator_id,:operatorid)) excluded on excluded.operator_id=op.operator_id  where Isactive=:isactive and excluded.operator_id is null order by op.Operator_ID", resultSetMapping = "Mapping.GetOpDetails")
@SqlResultSetMapping(name = "Mapping.GetOpDetails", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

@NamedNativeQuery(name = "Operator.getOperatorListByOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where find_in_set(Operator_ID, :operatorlist)>0", resultSetMapping = "Mapping.GetOpList")
//@NamedNativeQuery(name = "Operator.getOperatorListByNotAvailableOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where Operator_ID not in (:operatorlist)", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getOperatorListByNotAvailableOperatorid", query = "select o.operator_id as operatorid,o.operator_name as operatorname from operator o left join (select Operator_ID from operator where find_in_set(operator_id,:operatorlist)) excluded on o.Operator_ID=excluded.Operator_ID  where excluded.Operator_ID is null ", resultSetMapping = "Mapping.GetOpList")
//@NamedNativeQuery(name = "Operator.getDistributorListNotIndOpList", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true'  and Operator_ID NOT IN (:oplist) and isDistributor=false", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getDistributorListNotIndOpList", query = "SELECT  o.Operator_ID AS operatorid,o.Operator_Name AS operatorname FROM operator o LEFT JOIN (SELECT Operator_ID FROM operator WHERE find_in_set(operator_id,:oplist)) excluded ON o.Operator_ID = excluded.Operator_ID where o.Isactive = 'true' AND excluded.Operator_ID IS NULL AND o.isDistributor = false", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getDistributorListNotIndOperatorid", query = "select o.Operator_ID as operatorid,o.Operator_Name as operatorname from operator o LEFT JOIN (SELECT Operator_ID FROM operator WHERE find_in_set(operator_id,:oplist)) excluded ON o.Operator_ID = excluded.Operator_ID  where o.Isactive='true' AND excluded.Operator_ID IS NULL and o.isDistributor=false and o.Operator_ID !=:id", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getAvailableDistributorListByOplist", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true' and isfcas=0 and find_in_set(Operator_ID,:oplist)", resultSetMapping = "Mapping.GetOpList")

@SqlResultSetMapping(name = "Mapping.GetOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

@NamedNativeQuery(name = "Operator.getOperatorlistByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard and sa.isblock_box=0 THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard and sa.isblock_box=0 THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts)  THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id  left join cas_master as cm on cm.id=sal.castype where op.operator_id=:operatorid and cm.isactive=1  and sal.operator_id>0 GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getOperatorEmptyDataByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,0 as connectioncount,0 as activecount,0 as expiredcount,0 as newcount,0 as blockcount,0 as boxinhand,0 as totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id   where op.operator_id=:operatorid", resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name = "Operator.getOperatorlistByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts)  THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id  left join cas_master as cm on cm.id=sal.castype where op.operator_id=:operatorid and cm.isactive=1 and sa.isblock_box=0 and sal.operator_id>0 GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name="Operator.getAllOperatorList",query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard  GROUP BY op.Operator_ID ORDER BY op.Operator_ID",resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name = "Operator.getAllOperatorList", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive from operator op join lco_business lb on lb.id=op.lco_business_id left JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id left join subscriber_accounts sa on sa.smartcard=sal.smartcard left join smartcard_package sp on sp.smartcard=sa.smartcard left join subscriber_mst sm on sm.id=sa.sub_id GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getAllOperatorList", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard and cm.isactive=1 and sa.isblock_box=0 THEN sa.smartcard  END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard and cm.isactive=1 and sa.isblock_box=0 THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard and cm.isactive=1 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts) THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null and cm.isactive=1 then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive from operator op join lco_business lb on lb.id=op.lco_business_id left JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id and sal.operator_id>0 left join subscriber_accounts sa on sa.smartcard=sal.smartcard left join smartcard_package sp on sp.smartcard=sa.smartcard left join subscriber_mst sm on sm.id=sa.sub_id left join cas_master as cm on cm.id=sal.castype  GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
@SqlResultSetMapping(name = "Mapping.GetAllOpDetails", classes = {
		@ConstructorResult(targetClass = OperatorDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "area", type = String.class), @ColumnResult(name = "balance", type = Double.class),
				@ColumnResult(name = "contactnumber1", type = String.class),
				@ColumnResult(name = "userid", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "isonlinepayment", type = Boolean.class),
				@ColumnResult(name = "enableforce", type = Boolean.class),
				@ColumnResult(name = "sublcorecharge", type = Boolean.class),
				@ColumnResult(name = "businessname", type = String.class),
				@ColumnResult(name = "connectioncount", type = Integer.class),
				@ColumnResult(name = "activecount", type = Integer.class),
				@ColumnResult(name = "expiredcount", type = Integer.class),
				@ColumnResult(name = "newcount", type = Integer.class),
				@ColumnResult(name = "blockcount", type = Integer.class),
				@ColumnResult(name = "boxinhand", type = Integer.class),
				@ColumnResult(name = "totalbox", type = Integer.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "state", type = String.class),
				@ColumnResult(name = "pincode", type = String.class), @ColumnResult(name = "mail", type = String.class),
				@ColumnResult(name = "lcobusinessid", type = Integer.class),
				@ColumnResult(name = "nameheader", type = String.class),
				@ColumnResult(name = "paymentid", type = Integer.class),
				@ColumnResult(name = "islabel", type = Boolean.class),
				@ColumnResult(name = "offlinepaymentsublco", type = Boolean.class),
				@ColumnResult(name = "walletshare", type = Boolean.class),
				@ColumnResult(name = "bulk", type = Boolean.class),
				@ColumnResult(name = "recurring", type = Boolean.class),
				@ColumnResult(name = "iscancel", type = Boolean.class),
				@ColumnResult(name = "fullrefund", type = Boolean.class),
				@ColumnResult(name = "isridpay", type = Boolean.class),
				@ColumnResult(name = "plan", type = Boolean.class), @ColumnResult(name = "date", type = Boolean.class),
				@ColumnResult(name = "datetodate", type = Boolean.class),
				@ColumnResult(name = "subscriberlock", type = Boolean.class),
				@ColumnResult(name = "isactive", type = String.class)

		}) })

@NamedNativeQuery(name = "Operator.getOperatorListByLcogroupId", query = "SELECT operator_id AS operatorid,operator_name AS operatorname,lco_group_id AS lcogroupid,COALESCE(lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator WHERE isactive ='true' AND lco_group_id = :lcogroupid", resultSetMapping = "Mapping.GetOpMembershipDetails")
@NamedNativeQuery(name = "Operator.getOperatorListByLcogroupIdOplist", query = "SELECT op.operator_id AS operatorid,op.operator_name AS operatorname,op.lco_group_id AS lcogroupid,COALESCE(op.lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator op join (select operator_id from operator where find_in_set(operator_id,:oplist)) as excluded on excluded.operator_id=op.operator_id WHERE isactive ='true' AND lco_group_id = :lcogroupid and isDistributor=false and excluded.operator_id is null", resultSetMapping = "Mapping.GetOpMembershipDetails")
@NamedNativeQuery(name = "Operator.getDistributorMembershipListByLcogroupId", query = "SELECT operator_id AS operatorid,operator_name AS operatorname,lco_group_id AS lcogroupid,COALESCE(lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator WHERE isactive ='true' and isDistributor=true AND lco_group_id = :lcogroupid", resultSetMapping = "Mapping.GetOpMembershipDetails")
@SqlResultSetMapping(name = "Mapping.GetOpMembershipDetails", classes = {
		@ConstructorResult(targetClass = OperatorDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "lcogroupupdateddate", type = String.class)

		}) })

@NamedNativeQuery(name = "Operator.getLocalChannelOperatorList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where is_local=1 order by operator_id", resultSetMapping = "Mapping.GetlocalchannelOpList")
@NamedNativeQuery(name = "Operator.getAllDistributorList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' and isDistributor=true", resultSetMapping = "Mapping.GetlocalchannelOpList")
@NamedNativeQuery(name = "Operator.getDistributorListByLcoGroupId", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' and isDistributor=true and lco_group_id=:lcogroupid", resultSetMapping = "Mapping.GetlocalchannelOpList")
@SqlResultSetMapping(name = "Mapping.GetlocalchannelOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "contactnumber1", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "userid", type = String.class),
				@ColumnResult(name = "password", type = String.class)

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
	@Column(name = "name_header")
	private String nameheader;
	@Column(name = "user_id")
	private String userid;
	private String password;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "Created_Date")
	private String createddate;
	private String isactive;
	private BigDecimal balance;
	@Column(name = "is_online_payment")
	private boolean isonlinepayment = false;
	@Column(name = "is_bulk")
	private boolean isbulk = false;
	@Column(name = "is_recuring")
	private boolean isrecurring = false;
	@Column(name = "is_chat")
	private boolean ischat = false;
	@Column(name = "is_cancel")
	private boolean iscancel = false;
	@Column(name = "lco_list")
	private String lcolist;
	@Column(name = "subscriber_discount")
	private int subscriberdiscount;
	@Column(name = "is_collection")
	private boolean iscollection = false;
	@Column(name = "group_id")
	private String groupid;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "lco_group_updated_date")
	private String lcogroupupdateddate;
	@Column(name = "is_local")
	private boolean islocal = false;
	@Column(name = "lco_photo")
	private String lcophoto;
	@Column(name = "lco_label")
	private String lcolabel;
	@Column(name = "lco_group_id")
	private int lcogroupid = 0;
	@Column(name = "is_live_tv")
	private boolean islivetv = false;
	@Column(name = "is_dashboard")
	private boolean isdashboard = false;
	@Column(name = "is_discount")
	private boolean isdiscount = false;
	@Column(name = "sublco_recharge")
	private boolean sublcorecharge = false;
	@Column(name = "is_wallet_share")
	private boolean iswalletshare = false;
	@Column(name = "sub_discount_type")
	private int subdiscounttype = 0;
	@Column(name = "subscriber_lock")
	private boolean subscriberlock = false;
	@Column(name = "lco_business_id")
	private int lcobusinessid = 0;
	@Column(name = "is_full_refund")
	private boolean isfullrefund = false;
	private boolean isplan = false;
	private boolean isdate = false;
	private boolean isdatetodate = false;
	private boolean isfcas = false;
	@Column(name = "enable_force")
	private boolean enableforce = false;
	@Column(name = "is_ridpay")
	private boolean isridpay = false;
	@Column(name = "is_label")
	private boolean islabel = false;
	@Column(name = "payment_id")
	private int paymentid = 4;
	@Column(name = "isDistributor")
	private boolean isdistributor = false;
	@Transient
	private String createdby;
	@Column(name = "Mail_ID")
	private String mail;

	public Operator(int operatorid, String operatorname) {
		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
	}

	public Operator(String userid, String password, String operatorname, String area, String address, String state,
			String pincode, String contactnumber1, String contactnumber2, String createddate, String createdby,
			String mail, int lcogroupid, BigDecimal balance, String nameheader, int lcobusinessid, String isactive) {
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
		this.lcobusinessid = lcobusinessid;
		this.mail = mail;

	}

	public Operator(int operatorid, String operatorname, String contactnumber1, BigDecimal balance, String address,
			String createddate, String userid, String password) {

		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.address = address;
		this.contactnumber1 = contactnumber1;
		this.balance = balance;
		this.createddate = createddate;
		this.userid = userid;
		this.password = password;
	}

	public Operator(String operatorname, String address, String area, String state, String pincode,
			String contactnumber1, String mail, String createddate, String isactive, String userid, String password,
			String nameheader, boolean islocal, int lcobusinessid, int lcogroupid) {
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
		this.lcobusinessid = lcobusinessid;
		this.lcogroupid = lcogroupid;

	}

}
