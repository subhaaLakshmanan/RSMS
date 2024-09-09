package com.ridsys.rsms.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import jakarta.persistence.FieldResult;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;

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
	private int subId;

	@Column(name = "operator_id")
	private int operatorId;

	@Column(name = "old_balance")
	private double oldBalance;

	@Column(name = "recharge_amount")
	private double rechargeAmount;

	@Column(name = "new_balance")
	private double newBalance;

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
	private int newBase; // Changed to int

	@Column(name = "new_addon")
	private String newAddon;

	@Column(name = "new_alacarte")
	private String newAlacarte;

	@Column(name = "new_day_per_view")
	private double newDayPerView;

	private int castype;

	@Column(name = "old_day_per_view")
	private double oldDayPerView;

	@Column(name = "old_base")
	private int oldBase; // Changed to int

	@Column(name = "old_addon")
	private String oldAddon;

	@Column(name = "old_alacarte")
	private String oldAlacarte;

	@Column(name = "remarks1")
	private String remarks1;

	@Column(name = "remarks2")
	private String remarks2;

	@Column(name = "user_agent")
	private int userAgent;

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

	@Column(name = "last_recharge_amount")
	private double lastRechargeAmount;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "last_recharge_date")
	private String lastRechargeDate;

	public smartcardRecharge(double oldDayPerView, String smartcard, int subId, int operatorId,
			double newDayPerView,
			int userAgent, String remarks1, String newExpiryDate, int oldBase,int castype,
			 String oldAddon, String oldAlacarte, int newBase, String newAddon, String newAlacarte,
			double rechargeAmount, double oldBalance, double newBalance, String subRmn, String opContact, String opName,
			String smsCode, String tollFree, String lastRechargeDate, double lastRechargeAmount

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
	}

}
