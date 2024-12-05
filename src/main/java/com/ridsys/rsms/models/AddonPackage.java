package com.ridsys.rsms.models;

import javax.persistence.SqlResultSetMapping;

import com.ridsys.rsms.DTO.PackageMasterDTO;

import javax.annotation.Generated;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQuery;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name="AddonPackage.getReferenceById",query = "select ap.addon_package_name,round(ap.addon_package_rate,2) as addon_package_rate,ap.order_id,ap.is_active from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name",resultSetMapping = "Mapping.GetaddonDetails")
@SqlResultSetMapping(name = "Mapping.GetaddonDetails",classes = {
				@ConstructorResult(targetClass = AddonPackage.class,columns = {
				@ColumnResult(name="addon_package_name",type = String.class),
				@ColumnResult(name="addon_package_rate",type=Double.class),
				@ColumnResult(name="order_id",type=Integer.class),
				@ColumnResult(name="is_active",type = Boolean.class),
							
				
		})
})
//@NamedNativeQuery(name="addonpackage.getaddoniddetails",query = " select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where find_in_set(order_id,:addonlist)",resultSetMapping = "Mapping.GetaddonIdDetails")
//@SqlResultSetMapping(name = "Mapping.GetaddonIdDetails",classes = {
//				@ConstructorResult(targetClass = addonpackage.class,columns = {
//				@ColumnResult(name="id",type = Integer.class),
//				@ColumnResult(name="addon_package_name",type = String.class),
//				@ColumnResult(name="order_id",type=Integer.class),
//				@ColumnResult(name="addon_package_rate",type=Double.class),
//				@ColumnResult(name="is_active",type = Boolean.class),
//							
//				
//		})
//})


@NamedNativeQuery(name="AddonPackage.getaddoniddetails",query = " select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where find_in_set(order_id,:addonlist)",resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name="addonpackage.getavilablechan",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name="AddonPackage.getavilablechan",query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null  and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name="AddonPackage.getavilablechans",query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null  and addon_channel_list !='' and a.id!=:id and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name="addonpackage.getavilablechanbyChAddBroad",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and id not in(:addonlist) and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name="AddonPackage.getavilablechanbyChAddBroad",query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist) and product_type=:producttype group by package_id) and excluded.id is null and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name="addonpackage.getaddonavilablechanbyChAddBroad",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist)  and product_type=:producttype group by package_id) and id not in(:addonlist) and id!=:id and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name="AddonPackage.getaddonavilablechanbyChAddBroad",query = "select a.id,a.addon_package_name,a.order_id,a.addon_package_rate,a.is_active from addonpackage a left join(select id from addonpackage where find_in_set(id,:addonlist)) excluded on excluded.id=a.id where a.id not in (select package_id from combo_packages where find_in_set(reference_id,:chanlist)  and product_type=:producttype group by package_id) and excluded.id is null and a.id!=:id and addon_channel_list !='' and addon_channel_list !='0' and addon_channel_list !='0,' and addon_channel_list is not null and broadcaster_id=:broadcasterid",resultSetMapping = "Mapping.Getaddondetail")
//@NamedNativeQuery(name="addonpackage.getaddedaddonlist",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id in(select cp.reference_id from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name) and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@NamedNativeQuery(name="AddonPackage.getAddedaddonlist",query = "select id,addon_package_name,order_id,addon_package_rate,is_active from addonpackage where id in(select cp.reference_id from combo_packages cp,addonpackage ap where cp.package_id=:packageid and cp.package_type=:packagetype and cp.reference_id=ap.id  and cp.product_type=:producttype order by addon_package_name) and addon_channel_list is not null",resultSetMapping = "Mapping.Getaddondetail")
@SqlResultSetMapping(name = "Mapping.Getaddondetail",classes = {
				@ConstructorResult(targetClass = AddonPackage.class,columns = {
						@ColumnResult(name="id",type = Integer.class),
						@ColumnResult(name="addon_package_name",type = String.class),
						@ColumnResult(name="order_id",type=Integer.class),
				@ColumnResult(name="addon_package_rate",type=Double.class),
					@ColumnResult(name="is_active",type = Boolean.class),
							
				
		})
})
@NamedNativeQuery(name="AddonPackage.getById",query = "select id,addon_package_name,addon_package_rate,order_id,is_active,broadcaster_id,addon_channel_list,addon_package_description from addonpackage where id=:id",resultSetMapping = "Mapping.getIddetails")
@SqlResultSetMapping(name = "Mapping.getIddetails",classes = {
				@ConstructorResult(targetClass = AddonPackage.class,columns = {
				@ColumnResult(name="id",type = Integer.class),
				@ColumnResult(name="addon_package_name",type = String.class),
				@ColumnResult(name="addon_package_rate",type=Double.class),
				@ColumnResult(name="order_id",type=Integer.class),
				@ColumnResult(name="is_active",type = Boolean.class),
				@ColumnResult(name="broadcaster_id",type=Integer.class),
				@ColumnResult(name="addon_channel_list",type = String.class),
				@ColumnResult(name="addon_package_description",type = String.class)
							
				
		})
})

@NamedNativeQuery(name="AddonPackage.getAddonIdDetails",query = "select ap.id,ucase(ap.addon_package_name) as addon_package_name,ap.addon_package_rate,ap.order_id,ap.broadcaster_id,ap.is_active,ap.addon_channel_list,addon_package_description,ucase(bm.broadcaster_name) as broadcaster_name, case when ap.is_active=true then 'Active' else 'De-Active' end as status from addonpackage ap,broadcaster_master bm where ap.broadcaster_id=bm.id and ap.id=:id",resultSetMapping = "Mapping.getviewlist")
@SqlResultSetMapping(name = "Mapping.getviewlist",classes = {
				@ConstructorResult(targetClass = AddonPackage.class,columns = {
				@ColumnResult(name="id",type = Integer.class),
				@ColumnResult(name="addon_package_name",type = String.class),
				@ColumnResult(name="addon_package_rate",type=Double.class),
				@ColumnResult(name="order_id",type=Integer.class),
				@ColumnResult(name="is_active",type = Boolean.class),
				@ColumnResult(name="broadcaster_id",type=Integer.class),
				@ColumnResult(name="addon_channel_list",type = String.class),
				@ColumnResult(name="addon_package_description",type = String.class),
				@ColumnResult(name="broadcaster_name",type=String.class),
				@ColumnResult(name="status",type = String.class)
							
				
		})
})

@NamedNativeQuery(name="AddonPackage.getAddonListByType",query = "SELECT ap.id as packageid, ap.addon_package_name as productname, ap.order_id as orderid FROM addonpackage AS ap JOIN package_master AS pm ON pm.reference_id = ap.order_id WHERE pm.is_delete = 0 GROUP BY ap.id, ap.addon_package_name, ap.order_id",resultSetMapping = "Mapping.GetAddonList")
@SqlResultSetMapping(name = "Mapping.GetAddonList",classes = {
				@ConstructorResult(targetClass = PackageMasterDTO.class,columns = {
				@ColumnResult(name="packageid",type = Integer.class),
				@ColumnResult(name="productname",type=String.class),
				@ColumnResult(name="orderid",type=Integer.class)
				
							
				
		})
})

@NamedNativeQuery(name="AddonPackage.getOperatorListByProductid",query = " select case when (operator_list IS NULL OR operator_list = '' OR operator_list = 'null') THEN 0 ELSE operator_list END AS operatorlist from addonpackage where id=:productid",resultSetMapping = "Mapping.GetAddonOperatorList")
@SqlResultSetMapping(name = "Mapping.GetAddonOperatorList",classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class,columns = {
				@ColumnResult(name="operatorlist",type=String.class),
					
				
				
		})
})


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="addonpackage",uniqueConstraints = {@UniqueConstraint(columnNames = "addon_package_name")})
public class AddonPackage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String addon_package_name;
	private Double addon_package_rate;
	private String addon_package_description;
	private String addon_package_logo;
	private String created_date;
	private int order_id=0;
	private int broadcaster_id=0;
	private String updated_date;
	private int created_by=0;
	private boolean is_active=true;
	@Lob
	@Column(name="addon_channel_list")
	private String addon_channel_list;
	private int mso_id=0;
	@Lob
	@Column(name="operator_list")
	private String operator_list;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private String broadcaster_name;
	@Transient
	private String status;
	@Transient
	private double customeramount;
	@Transient
	private boolean ispercentage;
	public AddonPackage(String addon_package_name, Double addon_package_rate, int order_id, boolean is_active) {
		super();
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
	}
	
	
	
	public AddonPackage(int id,String addon_package_name,int order_id,  Double addon_package_rate, boolean is_active) {
		super();
		this.id=id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
	}



	public AddonPackage(String addon_package_name, Double addon_package_rate, String addon_package_description,
			String created_date, int order_id, int broadcaster_id, int created_by, boolean is_active) {
		super();
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.addon_package_description = addon_package_description;
		this.created_date = created_date;
		this.order_id = order_id;
		this.broadcaster_id = broadcaster_id;
		this.created_by = created_by;
		this.is_active = is_active;
	}
	public AddonPackage(int id,String addon_package_name, Double addon_package_rate, int order_id, boolean is_active,int broadcaster_id,String addon_channel_list,String addon_package_description) {
		super();
		this.id=id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
		this.broadcaster_id=broadcaster_id;
		this.addon_channel_list=addon_channel_list;
		this.addon_package_description=addon_package_description;
	}
	public AddonPackage(int id,String addon_package_name, Double addon_package_rate, int order_id, boolean is_active,int broadcaster_id,String addon_channel_list,String addon_package_description,
			String broadcaster_name,String status) {
		super();
		this.id=id;
		this.addon_package_name = addon_package_name;
		this.addon_package_rate = addon_package_rate;
		this.order_id = order_id;
		this.is_active = is_active;
		this.broadcaster_id=broadcaster_id;
		this.addon_channel_list=addon_channel_list;
		this.addon_package_description=addon_package_description;
		this.broadcaster_name=broadcaster_name;
		this.status=status;
	}
}
