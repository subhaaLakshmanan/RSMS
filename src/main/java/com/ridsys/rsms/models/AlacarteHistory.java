package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AlacarteDaysDTO;
import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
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

@NamedNativeQuery(name = "AlacarteHistory.getAsonDateActiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id   join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,new_product_id from alacarte_history where log_date<=:date group by smartcard,new_product_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1  and sph.log_date<=:date and sph.expiry_date>=:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateDectiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,new_product_id from alacarte_history where log_date<=:date group by smartcard,new_product_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.log_date<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateReceptionActiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.creted_at as logdate from  alacarte sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.channel_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,channel_id from alacarte where created_at<=:date group by smartcard,channel_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.created_at<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateReceptionDeactiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.created_at as logdate from  alacarte sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.channel_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,channel_id from alacarte where created_at<=:date group by smartcard,channel_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.created_at<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateReceptionCaswiseActiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.creted_at as logdate from  alacarte sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.channel_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,channel_id from alacarte where created_at<=:date group by smartcard,channel_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.created_at<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype and sa.castype=:castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateReceptionCaswiseDeactiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.created_at as logdate from  alacarte sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.channel_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,channel_id from alacarte where created_at<=:date group by smartcard,channel_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.created_at<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype and sa.castype=:castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")

@NamedNativeQuery(name = "AlacarteHistory.getAsonDateActiveCasewiseAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id   join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,new_product_id from alacarte_history where log_date<=:date group by smartcard,new_product_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1  and sph.log_date<=:date and sph.expiry_date>=:date and pm.cas_type=sph.castype and sa.castype=:castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateDectiveCasewiseAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype join (select max(id) as id,smartcard,new_product_id from alacarte_history where log_date<=:date group by smartcard,new_product_id) latest_sph on latest_sph.id=sph.id where  cm.isactive=1 and sph.log_date<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype and sa.castype=:castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@SqlResultSetMapping(name = "Mapping.GetAsondateAlacarteSubscriptionReport", classes = {
		@ConstructorResult(targetClass = AlacarteSubscriptionDTO.class, columns = {
				@ColumnResult(name = "type", type = String.class),
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "logdate", type = String.class),

		}) })


@NamedNativeQuery(name = "AlacarteHistory.getAllDays", query = "select  coalesce(sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((log_date<:startdate and expiry_date>:startdate),:startdate,log_date))),0) as days from alacarte_history where new_product_id=:channelid and castype=:castype and  (year(log_date)=year(now()) or year(expiry_date)=year(now())) group by smartcard", resultSetMapping = "Mapping.GetAllDays")
@NamedNativeQuery(name = "AlacarteHistory.getAllBaseDays", query = "select  coalesce(sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((created_date<:startdate and expiry_date>:startdate),:startdate,created_date))),0) as days from subscriber_package_history where id in(select max(id) from subscriber_package_history where date(created_date)<=:date group by smartcard) and new_package_id=:packageid and castype=:castype and  (year(created_date)=year(now()) or year(expiry_date)=year(now())) and date(created_date)>=:startdate and date(created_date)<=:date group by smartcard", resultSetMapping = "Mapping.GetAllDays")
@NamedNativeQuery(name = "AlacarteHistory.getAllAlacarteDays", query = "select coalesce(sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((log_date<:startdate and expiry_date>:startdate),:startdate,log_date))),0) as days from addonpackage_log where addon_package_id=:packageid and castype=:castype and  (year(log_date)=year(now()) or year(expiry_date)=year(now())) and date(log_date)>=:date group by smartcard", resultSetMapping = "Mapping.GetAllDays")
@NamedNativeQuery(name = "AlacarteHistory.getAllAddonDays", query = "select coalesce(sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((log_date<:startdate and expiry_date>:startdate),:startdate,log_date))),0) as days from addonpackage_log where addon_package_id=:packageid and  (year(log_date)=year(now()) or year(expiry_date)=year(now())) and date(log_date)>=:date group by smartcard", resultSetMapping = "Mapping.GetAllDays")
@NamedNativeQuery(name = "AlacarteHistory.getAllBasePackDays", query = "select sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((created_date<:startdate and expiry_date>:startdate),:startdate,created_date))) as days from subscriber_package_history where id in(select max(id) from subscriber_package_history where date(expiry_date)<=:date and new_package_id=:packageid group by smartcard) and new_package_id=:packageid and (year(created_date)=year(now()) or year(expiry_date)=year(now())) group by smartcard", resultSetMapping = "Mapping.GetAllDays")
@NamedNativeQuery(name = "AlacarteHistory.getBasePackAllDays", query = "select  sum(datediff(if(expiry_date>=now(),now(),expiry_date),if((created_date<:startdate and expiry_date>:startdate),:startdate,created_date))) as days from subscriber_package_history where id in(select max(id) from subscriber_package_history group by smartcard) and new_package_id=:packageid and castype=:castype and  (year(created_date)=year(now()) or year(expiry_date)=year(now())) group by smartcard", resultSetMapping = "Mapping.GetAllDays")

@SqlResultSetMapping(name = "Mapping.GetAllDays", classes = {
		@ConstructorResult(targetClass = AlacarteDaysDTO.class, columns = {
				@ColumnResult(name = "days", type = Integer.class),
				
		}) })





@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "alacarte_history")
public class AlacarteHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "old_product_id")
	private String oldproductid;
	@Column(name = "new_product_id")
	private String newproductid;
	@Column(name = "log_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String logdate;
	@Column(name = "expiry_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String expirydate;
	private String smartcard;
	private int castype=0;
	private boolean isactive=true;

	public AlacarteHistory(String expirydate, String oldproductid, String newproductid, String smartcard, int castype,
			String logdate) {
		super();
		this.newproductid = newproductid;
		this.logdate = logdate;
		this.expirydate = expirydate;
		this.smartcard = smartcard;
		this.castype = castype;
		this.oldproductid=oldproductid;
	}

}
