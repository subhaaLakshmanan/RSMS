package com.ridsys.rsms.models;

import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Table;
import javax.persistence.Transient;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;

@NamedNativeQuery(name = "smartcardRecharge.getBaseAddonAlacarte", query = "SELECT COALESCE(GROUP_CONCAT(CASE WHEN type = 1 THEN id ELSE NULL END ORDER BY id SEPARATOR ','), '0') AS base,COALESCE(GROUP_CONCAT(CASE WHEN type = 2 THEN id ELSE NULL END ORDER BY id SEPARATOR ','),'0') AS addon,COALESCE(GROUP_CONCAT(CASE WHEN type = 3 THEN id ELSE NULL END ORDER BY id SEPARATOR ','),'0') AS alacarte FROM package_master WHERE find_in_set(id,:channellist)", resultSetMapping = "Mapping.SmartcardRechargeDTO")
@SqlResultSetMapping(name = "Mapping.SmartcardRechargeDTO", classes = {
		@ConstructorResult(targetClass = SmartcardRechargeDTO.class, columns = {
				@ColumnResult(name = "base", type = String.class), @ColumnResult(name = "addon", type = String.class),
				@ColumnResult(name = "alacarte", type = String.class), }) })

@NamedNativeQuery(name = "smartcardRecharge.getCardNewStatus", query = "SELECT  B.operator_id AS operatorid, A.sub_id AS subid,UPPER(B.customer_name) AS cusname, A.castype AS castype,O.contact_number1 AS lcocontact, O.operator_name AS operatorname, B.address AS address,A.status AS status, B.mobile_no AS mobile,A.smartcard AS smartcard,A.boxid AS boxid, A.isblock_box AS isblockbox, E.cas_name as casname,O.lco_group_id as lcogroupid,A.bill_balance as billbalance FROM subscriber_accounts AS A JOIN subscriber_mst AS B ON B.id = A.sub_id JOIN cas_master AS E ON A.castype = E.id JOIN operator AS O ON B.operator_id = O.operator_id WHERE  A.isblock_box = FALSE AND A.smartcard = :smartcard", resultSetMapping = "Mapping.Getcardnewstatusdetail")
@SqlResultSetMapping(name = "Mapping.Getcardnewstatusdetail", classes = {
		@ConstructorResult(targetClass = SmartcardRechargeDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "cusname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "lcocontact", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "mobile", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "billbalance", type = Double.class)

		}) })

@NamedNativeQuery(name = "smartcardRecharge.getCardCurrentStatus", query = "SELECT B.operator_id AS operatorid,A.sub_id AS subid, UPPER(B.customer_name) AS cusname, A.castype AS castype,O.contact_number1 AS lco_contact, O.operator_name AS operatorname, B.address AS address,A.status AS status,B.mobile_no AS mobile,A.smartcard AS smartcard, A.boxid AS boxid, A.isblock_box AS isblockbox,E.cas_name as casname,O.lco_group_id as lcogroupid, A.bill_balance as billbalance,sp.package_id AS packageid,COALESCE(sp.updated_date, sp.created_date) AS updateddate,sp.expiry_date as expirydate FROM subscriber_accounts AS A JOIN  subscriber_mst AS B ON B.id = A.sub_id JOIN cas_master AS E ON A.castype = E.id JOIN operator AS O ON B.operator_id = O.operator_id JOIN smartcard_package AS sp ON sp.smartcard = A.smartcard WHERE A.smartcard = :smartcard", resultSetMapping = "Mapping.Getcardcurrentstatusdetail")
@SqlResultSetMapping(name = "Mapping.Getcardcurrentstatusdetail", classes = {
		@ConstructorResult(targetClass = SmartcardRechargeDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "cusname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "lcocontact", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "mobile", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "billbalance", type = Double.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class)

		}) })

@NamedNativeQuery(name = "smartcardRecharge.getSmartcardRechargeBySmartcard", query = "select id,smartcard,new_base as newBase,new_expiry_date as newExpiryDate,new_addon as newAddon,new_alacarte as newAlacarte,new_day_per_view as newDayPerView,new_balance as newBalance,log_date as logDate,old_base as oldBase,old_addon as oldAddon,old_alacarte as oldAlacarte,old_expiry_date as oldExpiryDate from smartcard_recharge where smartcard=:smartcard order by id desc limit 1", resultSetMapping = "Mapping.RechargeInfo")
@SqlResultSetMapping(name = "Mapping.RechargeInfo", classes = {
		@ConstructorResult(targetClass = smartcardRecharge.class, columns = {
				@ColumnResult(name = "id", type = Long.class), 
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "newBase", type = Integer.class),
				@ColumnResult(name = "newExpiryDate", type = String.class),
				@ColumnResult(name = "newAddon", type = String.class),
				@ColumnResult(name = "newAlacarte", type = String.class),
				@ColumnResult(name = "newDayPerView", type = Double.class),
				@ColumnResult(name = "newBalance", type = Double.class),
				@ColumnResult(name = "logDate", type = String.class),
				@ColumnResult(name = "oldBase", type = Integer.class),
				@ColumnResult(name = "oldAddon", type = String.class),
				@ColumnResult(name = "oldAlacarte", type = String.class),
				@ColumnResult(name = "oldExpiryDate", type = String.class)

		}) })


@NamedNativeQuery(name = "smartcardRecharge.getSmartcardRechargeDetails", query = "SELECT id, smartcard,log_date as logDate,old_day_per_view as oldDayPerView,new_day_per_view as newDayPerView,old_expiry_date as oldExpiryDate,new_expiry_date as newExpiryDate,old_balance as oldBalance,recharge_amout as rechargeAmount,new_balance as newBalance,remarks1,remarks2,CONCAT(new_base, ',', new_addon, ',', new_alacarte) AS newProduct,CONCAT(old_base, ',', old_addon, ',', old_alacarte) AS oldProduct from smartcard_recharge where smartcard=:smartcard order by id desc", resultSetMapping = "Mapping.SmartcardRechargeInfo")
@SqlResultSetMapping(name = "Mapping.SmartcardRechargeInfo", classes = {
		@ConstructorResult(targetClass = smartcardRecharge.class, columns = {
				@ColumnResult(name = "id", type = Long.class), @ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "logDate", type = String.class),
				@ColumnResult(name = "oldDayPerView", type = Double.class),
				@ColumnResult(name = "newDayPerView", type = Double.class),
				@ColumnResult(name = "oldExpiryDate", type = String.class),
				@ColumnResult(name = "newExpiryDate", type = String.class),
				@ColumnResult(name = "oldBalance", type = Double.class),
				@ColumnResult(name = "rechargeAmount", type = Double.class),
				@ColumnResult(name = "newBalance", type = Double.class),
				@ColumnResult(name = "remarks1", type = String.class),
				@ColumnResult(name = "remarks2", type = String.class),
				@ColumnResult(name = "newProduct", type = String.class),
				@ColumnResult(name = "oldProduct", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "smartcard_recharge")
public class smartcardRecharge {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String smartcard;

	@Column(name = "sub_id")
	private int subId = 0;

	@Column(name = "operator_id")
	private int operatorId = 0;

	@Column(name = "old_balance")
	private double oldBalance = 0.00;

	@Column(name = "recharge_amout")
	private double rechargeAmount = 0.00;

	@Column(name = "new_balance")
	private Double newBalance = 0.00;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "old_expiry_date")
	private String oldExpiryDate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "new_expiry_date")
	private String newExpiryDate;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "log_date")
	private String logDate;

	@Column(name = "new_base")
	private Integer newBase = 0; // Changed to int

	@Column(name = "new_addon")
	private String newAddon = "0";

	@Column(name = "new_alacarte")
	private String newAlacarte = "0";

	@Column(name = "new_day_per_view")
	private Double newDayPerView = 0.00;

	private int castype = 0;

	@Column(name = "old_day_per_view")
	private double oldDayPerView = 0.00;

	@Column(name = "old_base")
	private int oldBase = 0; // Changed to int

	@Column(name = "old_addon")
	private String oldAddon;

	@Column(name = "old_alacarte")
	private String oldAlacarte;

	@Column(name = "remarks1")
	private String remarks1;

	@Column(name = "remarks2")
	private String remarks2;

	@Column(name = "user_agent")
	private int userAgent = 0;

	@Column(name = "toll_free")
	private String tollFree;

	@Column(name = "sms_code")
	private String smsCode;

	@Column(name = "sub_rmn")
	private String subRmn;

	@Column(name = "op_contact")
	private String opContact;

	@Column(name = "op_name")
	private String opName;

	@Column(name = "last_recharge_amout")
	private double lastRechargeAmount = 0.00;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "last_recharge_date")
	private String lastRechargeDate;

	@Transient
	private String oldProduct;
	@Transient
	private String newProduct;

	public smartcardRecharge(double oldDayPerView, String smartcard, int subId, int operatorId, double newDayPerView,
			int userAgent, String remarks1, String newExpiryDate, int oldBase, int castype, String oldAddon,
			String oldAlacarte, int newBase, String newAddon, String newAlacarte, double rechargeAmount,
			double oldBalance, double newBalance, String subRmn, String opContact, String opName, String smsCode,
			String tollFree, String lastRechargeDate, double lastRechargeAmount, String logDate

	) {
		super();
//		this.id = id;
		this.smartcard = smartcard;
		this.subId = subId;
		this.operatorId = operatorId;
		this.oldBalance = oldBalance;
		this.rechargeAmount = rechargeAmount;
		this.newBalance = newBalance;
//		this.oldExpiryDate = oldExpiryDate;
		this.newExpiryDate = newExpiryDate;
//		this.logDate = logDate;
		this.newBase = newBase;
		this.newAddon = newAddon;
		this.newAlacarte = newAlacarte;
		this.newDayPerView = newDayPerView;
		this.castype = castype;
		this.oldDayPerView = oldDayPerView;
		this.oldBase = oldBase;
		this.oldAddon = oldAddon;
		this.oldAlacarte = oldAlacarte;
		this.remarks1 = remarks1;
		this.userAgent = userAgent;
		this.tollFree = tollFree;
		this.smsCode = smsCode;
		this.opContact = opContact;
		this.opName = opName;
		this.lastRechargeAmount = lastRechargeAmount;
		this.lastRechargeDate = lastRechargeDate;
		this.logDate = logDate;
	}

	public smartcardRecharge(Long id, String smartcard, int newBase, String newExpiryDate, String newAddon,
			String newAlacarte, double newDayPerView, double newBalance, String logDate,int oldBase,String oldAddon,String oldAlacarte,String oldExpiryDate) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.newExpiryDate = newExpiryDate;
		this.newBase = newBase;
		this.newAddon = newAddon;
		this.newAlacarte = newAlacarte;
		this.newDayPerView = newDayPerView;
		this.newBalance = newBalance;
		this.logDate = logDate;
		this.oldBase=oldBase;
		this.oldAddon=oldAddon;
		this.oldAlacarte=oldAlacarte;
		this.oldExpiryDate=oldExpiryDate;
	}

	public smartcardRecharge(Long id, String smartcard, String logDate, double oldDayPerView, Double newDayPerView,
			String oldExpiryDate, String newExpiryDate, double oldBalance, double rechargeAmount, Double newBalance,

			String remarks1, String remarks2, String newProduct, String oldProduct) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.oldBalance = oldBalance;
		this.rechargeAmount = rechargeAmount;
		this.newBalance = newBalance;
		this.oldExpiryDate = oldExpiryDate;
		this.newExpiryDate = newExpiryDate;
		this.logDate = logDate;
		this.newDayPerView = newDayPerView;
		this.oldDayPerView = oldDayPerView;
		this.remarks1 = remarks1;
		this.remarks2 = remarks2;
		this.oldProduct = oldProduct;
		this.newProduct = newProduct;
	}

}
