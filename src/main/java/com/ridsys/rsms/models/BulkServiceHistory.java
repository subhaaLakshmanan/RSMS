package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.BulkServiceDTO;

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

@NamedNativeQuery(name = "BulkServiceHistory.getFirstimeActivationFilterlist", query = "SELECT bsh.smartcard,bsh.package_id as packageid,bsh.adding_package_id as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,coalesce(datediff(date(sp.expiry_date),date(bsh.created_date))+1,0) as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) =:date ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getFirstimeActivationFilterlistUsername", query = "SELECT bsh.smartcard,bsh.package_id as packageid,bsh.adding_package_id as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,coalesce(datediff(date(sp.expiry_date),date(bsh.created_date))+1,0) as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) =:date and bsh.username=:username ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getFirstTimeActivationRefresh", query = "SELECT bsh.smartcard,bsh.package_id as packageid,bsh.adding_package_id as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,coalesce(datediff(date(sp.expiry_date),date(bsh.created_date))+1,0) as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id WHERE bsh.remarks = :remarks  ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getDeactivationFilterlist", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as packageid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,bsh.days as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  where bsh.remarks = :remarks and  date(bsh.created_date) = :date order by bsh.id desc", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getDeactivationFilterlistUsername", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as packageid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,bsh.days as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  where bsh.remarks = :remarks and  date(bsh.created_date) = :date and bsh.username=:username order by bsh.id desc", resultSetMapping = "Mapping.GetFirstTimeDetails")
@NamedNativeQuery(name = "BulkServiceHistory.getDeactivationRefresh", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as packageid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks,coalesce(pm.product_name,'-') as packagename,coalesce(sp.expiry_date,'-') as expirydate,bsh.days as days,op.Operator_Name as operatorname FROM bulk_service_history bsh left join package_master pm on pm.id=bsh.adding_package_id left join smartcard_package sp on sp.smartcard=bsh.smartcard join subscriber_accounts sa on sa.smartcard=bsh.smartcard join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id  where bsh.remarks = :remarks  order by bsh.id desc", resultSetMapping = "Mapping.GetFirstTimeDetails")
@SqlResultSetMapping(name = "Mapping.GetFirstTimeDetails", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonFilterList", query = "SELECT bsh.smartcard, GROUP_CONCAT(pm.product_name, '(', pm.reference_id, ')' SEPARATOR ', ') AS packagename ,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM  bulk_service_history bsh JOIN  package_master pm ON FIND_IN_SET(pm.id, bsh.adding_package_id)  WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) = :date GROUP BY bsh.id  ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonRefreshList", query = "SELECT bsh.smartcard, GROUP_CONCAT(pm.product_name, '(', pm.reference_id, ')' SEPARATOR ', ') AS packagename ,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM  bulk_service_history bsh JOIN package_master pm ON FIND_IN_SET(pm.id, bsh.adding_package_id) WHERE bsh.remarks = :remarks GROUP BY bsh.id ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonAlacareRemovefilterList", query = "select bsh.smartcard,GROUP_CONCAT(pm.product_name SEPARATOR ',') as packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate from bulk_service_history bsh join package_master pm on FIND_IN_SET(pm.id,bsh.package_id) where bsh.remarks = :remarks  and  date(bsh.created_date) = :date   group by bsh.id order by bsh.id desc", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkAddonAlacareRemoveRefreshList", query = "SELECT bsh.smartcard,coalesce(GROUP_CONCAT(pm.product_name SEPARATOR ', '),'0') AS packagename,bsh.adding_package_id as addingpackageid,bsh.package_id as packageid,bsh.status,bsh.remarks,bsh.created_date as createddate,bsh.updated_date as updateddate,extend_date as extenddate FROM bulk_service_history bsh JOIN package_master pm ON FIND_IN_SET(pm.id, bsh.package_id) WHERE bsh.remarks = :remarks GROUP BY bsh.id ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkAddonFilterLis")
@SqlResultSetMapping(name = "Mapping.GetBulkAddonFilterLis", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "extenddate", type = String.class)

		}) })

//@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendFilterList", query = "SELECT DISTINCT bsh.smartcard,pm.product_name AS packagename,bsh.adding_package_id AS addingpackageid, coalesce(bsh.package_id,0) AS packageid,bsh.status,bsh.remarks,bsh.created_date AS createddate,bsh.updated_date AS updateddate, extend_date AS extenddate,coalesce(DATEDIFF(DATE(extend_date), DATE(bsh.created_date)),0) AS days,old.packagename AS oldpackagename FROM bulk_service_history bsh left JOIN  smartcard_package sp ON sp.smartcard = bsh.smartcard left JOIN subscriber_package_history sph ON sph.smartcard = bsh.smartcard left JOIN package_master pm ON pm.id = bsh.package_id AND sph.new_package_id = bsh.package_id LEFT JOIN ( SELECT sr.smartcard,  pm.product_name AS packagename FROM smartcard_recharge sr left JOIN bulk_service_history bsh2 ON bsh2.smartcard = sr.smartcard left JOIN package_master pm ON pm.id = sr.old_base WHERE sr.id IN (SELECT MAX(id) FROM smartcard_recharge GROUP BY smartcard) AND bsh2.remarks = :remarks and date(bsh2.created_date)=:date) AS old ON old.smartcard = bsh.smartcard WHERE bsh.remarks = :remarks and date(bsh.created_date)=:date ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkSubscriptionFilterLis")
//@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendRefreshList", query = "SELECT DISTINCT bsh.smartcard,pm.product_name AS packagename,bsh.adding_package_id AS addingpackageid, coalesce(bsh.package_id,0) AS packageid,bsh.status,bsh.remarks,bsh.created_date AS createddate,bsh.updated_date AS updateddate, extend_date AS extenddate,coalesce(DATEDIFF(DATE(extend_date), DATE(bsh.created_date)),0) AS days,old.packagename AS oldpackagename FROM bulk_service_history bsh JOIN  smartcard_package sp ON sp.smartcard = bsh.smartcard JOIN subscriber_package_history sph ON sph.smartcard = bsh.smartcard left JOIN package_master pm ON pm.id = bsh.package_id AND sph.new_package_id=bsh.package_id LEFT JOIN ( SELECT sr.smartcard,  pm.product_name AS packagename FROM smartcard_recharge sr JOIN bulk_service_history bsh2 ON bsh2.smartcard = sr.smartcard JOIN package_master pm ON pm.id = sr.old_base WHERE sr.id IN (SELECT MAX(id) FROM smartcard_recharge GROUP BY smartcard) AND bsh2.remarks = :remarks) AS old ON old.smartcard = bsh.smartcard WHERE bsh.remarks = :remarks ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkSubscriptionFilterLis")

@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendFilterList", query = "WITH LatestRecharge AS ( SELECT  sr.smartcard, pm.product_name AS packagename, ROW_NUMBER() OVER (PARTITION BY sr.smartcard ORDER BY sr.id DESC) AS rn FROM smartcard_recharge sr LEFT JOIN package_master pm ON pm.id = sr.old_base LEFT JOIN bulk_service_history bsh2 ON bsh2.smartcard = sr.smartcard WHERE bsh2.remarks = :remarks AND DATE(bsh2.created_date) = :date) SELECT DISTINCT bsh.smartcard,pm.product_name AS packagename, bsh.adding_package_id AS addingpackageid,COALESCE(bsh.package_id, 0) AS packageid,bsh.status,bsh.remarks,bsh.created_date AS createddate,bsh.updated_date AS updateddate,extend_date AS extenddate,COALESCE(DATEDIFF(DATE(extend_date), DATE(bsh.created_date))+1, 0) AS days,old.packagename AS oldpackagename FROM bulk_service_history bsh LEFT JOIN smartcard_package sp ON sp.smartcard = bsh.smartcard LEFT JOIN subscriber_package_history sph ON sph.smartcard = bsh.smartcard LEFT JOIN package_master pm ON pm.id = bsh.package_id AND sph.new_package_id = bsh.package_id LEFT JOIN LatestRecharge old ON old.smartcard = bsh.smartcard AND old.rn = 1 WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) = :date ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkSubscriptionFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendRefreshList", query = "WITH LatestRecharge AS ( SELECT  sr.smartcard, pm.product_name AS packagename, ROW_NUMBER() OVER (PARTITION BY sr.smartcard ORDER BY sr.id DESC) AS rn FROM smartcard_recharge sr LEFT JOIN package_master pm ON pm.id = sr.old_base LEFT JOIN bulk_service_history bsh2 ON bsh2.smartcard = sr.smartcard WHERE bsh2.remarks = :remarks) SELECT DISTINCT bsh.smartcard,pm.product_name AS packagename, bsh.adding_package_id AS addingpackageid,COALESCE(bsh.package_id, 0) AS packageid,bsh.status,bsh.remarks,bsh.created_date AS createddate,bsh.updated_date AS updateddate,extend_date AS extenddate,COALESCE(DATEDIFF(DATE(extend_date), DATE(bsh.created_date))+1, 0) AS days,old.packagename AS oldpackagename FROM bulk_service_history bsh LEFT JOIN smartcard_package sp ON sp.smartcard = bsh.smartcard LEFT JOIN subscriber_package_history sph ON sph.smartcard = bsh.smartcard LEFT JOIN package_master pm ON pm.id = bsh.package_id AND sph.new_package_id = bsh.package_id LEFT JOIN LatestRecharge old ON old.smartcard = bsh.smartcard AND old.rn = 1 WHERE bsh.remarks = :remarks ORDER BY bsh.id DESC;", resultSetMapping = "Mapping.GetBulkSubscriptionFilterLis")
@NamedNativeQuery(name = "BulkServiceHistory.getBulkSubscriberExtendFilterListUsername", query = "WITH LatestRecharge AS ( SELECT  sr.smartcard, pm.product_name AS packagename, ROW_NUMBER() OVER (PARTITION BY sr.smartcard ORDER BY sr.id DESC) AS rn FROM smartcard_recharge sr LEFT JOIN package_master pm ON pm.id = sr.old_base LEFT JOIN bulk_service_history bsh2 ON bsh2.smartcard = sr.smartcard WHERE bsh2.remarks = :remarks AND DATE(bsh2.created_date) = :date) SELECT DISTINCT bsh.smartcard,pm.product_name AS packagename, bsh.adding_package_id AS addingpackageid,COALESCE(bsh.package_id, 0) AS packageid,bsh.status,bsh.remarks,bsh.created_date AS createddate,bsh.updated_date AS updateddate,extend_date AS extenddate,COALESCE(DATEDIFF(DATE(extend_date), DATE(bsh.created_date))+1, 0) AS days,old.packagename AS oldpackagename FROM bulk_service_history bsh LEFT JOIN smartcard_package sp ON sp.smartcard = bsh.smartcard LEFT JOIN subscriber_package_history sph ON sph.smartcard = bsh.smartcard LEFT JOIN package_master pm ON pm.id = bsh.package_id AND sph.new_package_id = bsh.package_id LEFT JOIN LatestRecharge old ON old.smartcard = bsh.smartcard AND old.rn = 1 WHERE bsh.remarks = :remarks AND DATE(bsh.created_date) = :date and bsh.username=:username ORDER BY bsh.id DESC", resultSetMapping = "Mapping.GetBulkSubscriptionFilterLis")
@SqlResultSetMapping(name = "Mapping.GetBulkSubscriptionFilterLis", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "packageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "extenddate", type = String.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "oldpackagename", type = String.class),

		}) })

@NamedNativeQuery(name = "BulkServiceHistory.getReactivateFilterlist", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as lcoid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks from bulk_service_history bsh where bsh.remarks = :remarks and  date(bsh.created_date) = :date order by bsh.id desc ", resultSetMapping = "Mapping.GetReactivatehistory")
@NamedNativeQuery(name = "BulkServiceHistory.getReactivateFilterlistUsername", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as lcoid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks from bulk_service_history bsh where bsh.remarks = :remarks and  date(bsh.created_date) = :date and bsh.username=:username order by bsh.id desc ", resultSetMapping = "Mapping.GetReactivatehistory")

@NamedNativeQuery(name = "BulkServiceHistory.getReactivateRefresh", query = "select bsh.smartcard,coalesce(bsh.package_id,0) as lcoid,coalesce(bsh.adding_package_id,0) as addingpackageid,bsh.status,bsh.created_date as createddate,bsh.remarks from bulk_service_history bsh where bsh.remarks = :remarks  order by bsh.id desc ", resultSetMapping = "Mapping.GetReactivatehistory")
@SqlResultSetMapping(name = "Mapping.GetReactivatehistory", classes = {
		@ConstructorResult(targetClass = BulkServiceDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "lcoid", type = String.class),
				@ColumnResult(name = "addingpackageid", type = String.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "remarks", type = String.class),

		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bulk_service_history")
public class BulkServiceHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String smartcard;
	@Column(name = "package_id")
	private String packageid;
	@Column(name = "adding_package_id")
	private String addingpackageid;
	private String status;
	@Column(name = "extend_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String extenddate;
	private String remarks;
	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createddate;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updateddate;
	@Column(name = "request_id")
	private int requestid = 0;
	private int days = 0;
	@Column(name = "role")
	private String role;
	@Column(name="username")
	private String username;

	public BulkServiceHistory(String smartcard, String status, String remarks, String createddate, int requestid) {
		super();
//		System.out.println("bulkdeactivation**************" + smartcard + "packid" + requestid);
		this.smartcard = smartcard;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.addingpackageid = String.valueOf(requestid);
	}

	public BulkServiceHistory(String smartcard, String packageid, String remarks, String createddate, String status) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
	}

	public BulkServiceHistory(String smartcard, String status, String remarks, String createddate, int requestid,
			int days) {
		super();
//		System.out.println("bulkdeactivation**************" + smartcard + "packid" + requestid);
		this.smartcard = smartcard;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.addingpackageid = String.valueOf(requestid);
		this.days = days;
	}

	public BulkServiceHistory(String smartcard, String packageid, String remarks, String createddate, String status,
			String addingpackageid) {
		super();
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.status = status;
		this.remarks = remarks;
		this.createddate = createddate;
		this.addingpackageid = addingpackageid;
	}

	public BulkServiceHistory(String smartcard, String packageid, String addingpackageid, String remarks,
			String createddate, String role, int days,String status,String username) {
		super();
		
		System.out.println("smartcard:"+smartcard+"packageid:"+packageid+"addingpack:"+addingpackageid+"reamkrs:"+remarks+"createddte:"+createddate+"role:"+role+"days:"+days+"status:"+status+"username:"+username);
		this.smartcard = smartcard;
		this.packageid = packageid;
		this.remarks = remarks;
		this.createddate = createddate;
		this.addingpackageid = addingpackageid;
		this.role = role;
		this.days = days;
		this.status=status;
		this.username=username;

	}

}
