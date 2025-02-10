package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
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
import javax.persistence.Transient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "SubscriberPackageHistory.getSubscriberPackHistoryByFromDateTodate", query = "select sph.smartcard,sal.box_id as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,if(date(sph.expiry_date)>date(sph.created_date),'Base Added','Base Removed') as activity,if(date(sph.expiry_date)>date(sph.created_date),'Active','InActive') as status,'SMS' as type  from subscriber_package_history as sph join package_master pm on pm.id=sph.new_package_id join smartcard_allocation sal on sal.smartcard=sph.smartcard join cas_master as cm on cm.id=sal.castype  where   cm.isactive=1 and date(sph.created_date)>=:fromdate and date(sph.created_date)<=:todate order by sph.created_date", resultSetMapping = "Mapping.GetSubPackHistory")
@NamedNativeQuery(name = "SubscriberPackageHistory.getSubscriberAddonPackHistoryByFromDateTodate", query = "select sph.smartcard,sal.box_id as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.reference_id as orderid,pm.product_name as productname,if(date(sph.updated_date)>date(sph.prev_date),'Addon Added','Addon Removed') as activity,if(date(sph.updated_date)>date(sph.prev_date),'Active','InActive') as status,'SMS' as type  from subscriber_addonpackage_history as sph join package_master as pm on pm.id=sph.addon_new_package_id join smartcard_allocation sal on sal.smartcard=sph.smartcard  join cas_master as cm on cm.id=sal.castype  where cm.isactive=1 and date(sph.prev_date)>=:fromdate and date(sph.prev_date)<=:todate  order by prev_date", resultSetMapping = "Mapping.GetSubPackHistory")
@NamedNativeQuery(name = "SubscriberPackageHistory.getSubscriberAlacarteHistoryByFromDateTodate", query = "select sph.smartcard,sal.box_id as boxid,sph.log_date as logdate,sph.expiry_date as expirydate,pm.product_id as orderid,pm.channel_name as productname,if(date(sph.expiry_date)>date(sph.log_date),'Alacarte Added','Alacarte Removed') as activity,if(date(sph.expiry_date)>date(sph.log_date),'Active','InActive') as status,'SMS' as type  from alacarte_history as sph join channel as pm on pm.channel_id=sph.new_product_id  join smartcard_allocation sal on sal.smartcard=sph.smartcard join cas_master as cm on cm.id=sal.castype where cm.isactive=1 and date(sph.log_date)>=:fromdate and date(sph.log_date)<=:todate order by log_date", resultSetMapping = "Mapping.GetSubPackHistory")
@NamedNativeQuery(name = "SubscriberPackageHistory.getSubscriberAllPackHistoryByFromDateTodate", query = "select sph.smartcard,sal.box_id as boxid,sph.created_date as logdate,sph.expiry_date as expirydate,pm.cas_product_id as orderid,pm.product_name as productname,if(date(sph.expiry_date)>date(sph.created_date),'Base Added','Base Removed') as activity,if(date(sph.expiry_date)>date(sph.created_date),'Active','InActive') as status,'SMS' as type  from subscriber_package_history as sph join package_master pm on pm.id=sph.new_package_id join smartcard_allocation sal on sal.smartcard=sph.smartcard join cas_master as cm on cm.id=sal.castype  where   cm.isactive=1 and date(sph.created_date)>=:fromdate and date(sph.created_date)<=:todate union select sph.smartcard,sal.box_id as boxid,sph.prev_date as logdate,sph.updated_date as expirydate,pm.reference_id as orderid,pm.product_name as productname,if(date(sph.updated_date)>date(sph.prev_date),'Addon Added','Addon Removed') as activity,if(date(sph.updated_date)>date(sph.prev_date),'Active','InActive') as status,'SMS' as type  from subscriber_addonpackage_history as sph join package_master as pm on pm.id=sph.addon_new_package_id join smartcard_allocation sal on sal.smartcard=sph.smartcard  join cas_master as cm on cm.id=sal.castype  where cm.isactive=1 and date(sph.prev_date)>=:fromdate and date(sph.prev_date)<=:todate  union select sph.smartcard,sal.box_id as boxid,sph.log_date as logdate,sph.expiry_date as expirydate,pm.product_id as orderid,pm.channel_name as productname,if(date(sph.expiry_date)>date(sph.log_date),'Alacarte Added','Alacarte Removed') as activity,if(date(sph.expiry_date)>date(sph.log_date),'Active','InActive') as status,'SMS' as type  from alacarte_history as sph join channel as pm on pm.channel_id=sph.new_product_id  join smartcard_allocation sal on sal.smartcard=sph.smartcard join cas_master as cm on cm.id=sal.castype where cm.isactive=1 and date(sph.log_date)>=:fromdate and date(sph.log_date)<=:todate order by logdate", resultSetMapping = "Mapping.GetSubPackHistory")
@SqlResultSetMapping(name = "Mapping.GetSubPackHistory", classes = {
		@ConstructorResult(targetClass = SubscriberPackHistoryDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "activity", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name="type",type = String.class)

		}) })

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "subscriber_package_history")
public class SubscriberPackageHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "subscriber_id")
	private int subscriberid;
	@Column(name = "expiry_date")
	private String expirydate;
	@Column(name = "old_package_id")
	private int oldpackageid = 0;
	@Column(name = "new_package_id")
	private int newpackageid = 0;
	@Column(name = "created_date")
	private String createdate;
	@Column(name = "mso_id")
	private int msoid = 0;
	private boolean isactive = true;
	private String smartcard;
	private int castype = 0;
	@Transient
	private String activity;
	@Transient
	private String status;
	@Transient
	private String type;

	public SubscriberPackageHistory(int subscriberid, int oldpackageid, int newpackageid, int castype, String smartcard,
			String createdate, String expirydate) {
		super();
		System.out.println("subscriberid:"+subscriberid);
		this.subscriberid = subscriberid;
		this.oldpackageid = oldpackageid;
		this.newpackageid = newpackageid;
		this.createdate = createdate;
		this.smartcard = smartcard;
		this.castype = castype;
		this.expirydate = expirydate;
	}

}
