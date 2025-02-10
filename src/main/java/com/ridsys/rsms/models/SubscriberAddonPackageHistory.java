package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.comm.Dateformat;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "SubscriberAddonPackageHistory.getAsondateAllOperatorActiveAddonpackageSubscriptionReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid,op.operator_name as operatorname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  where  sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date>=:date  and pm.type=2 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsondateAddonSubscriptionReport")
@NamedNativeQuery(name = "SubscriberAddonPackageHistory.getAsondateOperatorwiseActiveAddonpackageSubscriptionReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid,op.operator_name as operatorname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst sm on sm.id=sa.sub_id join operator on op.operator_id=sm.operator_id  where  sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<=:date and sph.updated_date>=:date  and pm.type=2 and sa.isblock_box=0 and sm.operator_id=:operatorid", resultSetMapping = "Mapping.GetAsondateAddonSubscriptionReport")
@NamedNativeQuery(name = "SubscriberAddonPackageHistory.getAsondateAllOperatorDeactiveAddonpackageSubscriptionReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid,op.operator_name as operatorname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard  join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id where  sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<:date and sph.updated_date< :date  and pm.type=2 and sa.isblock_box=0", resultSetMapping = "Mapping.GetAsondateAddonSubscriptionReport")
@NamedNativeQuery(name = "SubscriberAddonPackageHistory.getAsondateOperatorwiseDeactiveAddonpackageSubscriptionReport", query = "select sph.smartcard as smartcard,sa.boxid as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,sm.customer_name as customername,sm.id as subid,sm.operator_id as operatorid,op.operator_name as operatorname from subscriber_addonpackage_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard  join package_master pm on pm.id=sph.addon_new_package_id join subscriber_mst sm on sm.id=sa.sub_id join operator as op on op.operator_id=sm.operator_id where  sph.id in(select max(id) from subscriber_addonpackage_history where prev_date<=:date group by smartcard,addon_new_package_id) and sph.prev_date<:date and sph.updated_date< :date  and pm.type=2 and sa.isblock_box=0 and sm.operator_id=:operatorid", resultSetMapping = "Mapping.GetAsondateAddonSubscriptionReport")
@SqlResultSetMapping(name = "Mapping.GetAsondateAddonSubscriptionReport", classes = {
		@ConstructorResult(targetClass = AddonPackageSubscriptionDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "subscriber_addonpackage_history")
public class SubscriberAddonPackageHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "subscriber_id")
	private int subscriberid = 0;
	@Column(name = "updated_date")
	private String expirydate;
	@Column(name = "addon_old_package_id")
	private int addonoldpackageid = 0;
	@Column(name = "addon_new_package_id")
	private int addonnewpackageid = 0;
	@Column(name = "prev_date")
	private String prevdate;
	@Column(name = "mso_id")
	private int msoid = 0;
	private String smartcard;
	private int castype = 0;

	public SubscriberAddonPackageHistory(int subscriberid, int addonnewpackageid, int addonoldpackageid,
			String expirydate, String smartcard, int castype, String prevdate) {
		super();
		this.subscriberid = subscriberid;
		this.addonoldpackageid = addonoldpackageid;
		this.addonnewpackageid = addonnewpackageid;
		this.expirydate = expirydate;
		this.msoid = msoid;
		this.smartcard = smartcard;
		this.castype = castype;
		this.prevdate = prevdate;
	}

}
