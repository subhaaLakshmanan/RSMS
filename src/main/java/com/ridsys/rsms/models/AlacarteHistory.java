package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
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

@NamedNativeQuery(name = "AlacarteHistory.getAsonDateActiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id   join cas_master cm  on cm.id=sal.castype where  cm.isactive=1 and sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date>=:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
@NamedNativeQuery(name = "AlacarteHistory.getAsonDateDectiveAlacarteSubscriptionReport", query = "select 'ALACARTE' as type, pm.cas_product_id as productid,cm.cas_name as casname,ch.channel_name as productname,ch.product_id as casproductid,sa.smartcard as smartcard,sa.boxid as boxid,sph.expiry_date as expirydate,sph.log_date as logdate from  alacarte_history sph join subscriber_accounts sa on sa.smartcard=sph.smartcard join channel as ch on ch.channel_id=sph.new_product_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join package_master pm on pm.cas_product_id=ch.channel_id  join cas_master cm  on cm.id=sal.castype where  cm.isactive=1 and sph.id in(select max(id) from alacarte_history where log_date<=:date group by smartcard,new_product_id) and sph.log_date<=:date and sph.expiry_date<:date and pm.cas_type=sph.castype", resultSetMapping = "Mapping.GetAsondateAlacarteSubscriptionReport")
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
	private String logdate;
	@Column(name = "expiry_date")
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
