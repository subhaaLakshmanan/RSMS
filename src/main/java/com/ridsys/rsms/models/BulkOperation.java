package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;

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
import lombok.Data;


@NamedNativeQuery(name = "BulkOperation.getAllSuccessPackageUpdationList", query = "select operator_name as operatorname,customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,'0') as expirydate,status,cas_response as casresponse,'-' as casname from bulk_operation where status > 0 order by created_date desc limit 50", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByOperatoridAndStatus", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname FROM bulk_operation WHERE operator_id = :operatorid AND status>=:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByOperatoridAndStatus", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname FROM bulk_operation WHERE operator_id = :operatorid AND status =:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByCreatedDateAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status>=:status and user_agent=:useragent", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByCreatedDateAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status=:status and user_agent=:useragent", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListBySearchnameAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status>=:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListBySearchnamedAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status= :status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkPendingAllList", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname  from bulk_operation where status=0 order by created_date desc limit 50", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByOperatoridAndStatusSublco", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname FROM bulk_operation WHERE operator_id = :operatorid AND status =:status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByOperatoridAndStatusSublco", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname FROM bulk_operation WHERE operator_id = :operatorid AND status>=:status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByCreatedDateAndStatusSublco", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status=:status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByCreatedDateAndStatusSublco", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status>=:status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListBySearchnamedAndStatusSublco", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status= :status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListBySearchnameAndStatusSublco", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,'-' as casname from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status>=:status and retailer_id=:retailerid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByCreatedDateAndStatusOpid", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status=:status and user_agent=:useragent and operator_id=:operatorid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByCreatedDateAndStatusOpid", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,bk.created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse,cm.cas_name as casname from bulk_operation bk join cas_master cm on cm.id=bk.castype where date(bk.created_date) >=:fromdate and date(bk.created_date)<=:todate and status>=:status and user_agent=:useragent and operator_id=:operatorid", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@SqlResultSetMapping(name = "Mapping.MappinggetAllDataforPackageUpdation", classes = {
		@ConstructorResult(targetClass = BulkOperationDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name="createddate",type = String.class),
				@ColumnResult(name="packagename",type = String.class),
				@ColumnResult(name="expirydate",type = String.class),
				@ColumnResult(name="status",type = Integer.class),
				@ColumnResult(name="casresponse",type = String.class),
				@ColumnResult(name="casname",type = String.class)

		}) })



@Entity
@Data
@Table(name="bulk_operation")
public class BulkOperation {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "operator_id")
    private Integer operatorId=0;

    @Column(name = "operator_name", columnDefinition = "TEXT")
    private String operatorName;

    @Column(name = "operation_type")
    private Integer operationType=0;

    @Column(name = "smartcard", length = 255)
    private String smartcard;

    @Column(name = "box_id", length = 255)
    private String boxId;

    @Column(name = "pre_package_id")
    private Integer prePackageId=0;

    @Column(name = "pre_expiry_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String preExpiryDate;

    @Column(name = "created_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;

    @Column(name = "update_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String updateDate;

    @Column(name = "new_package_id")
    private Integer newPackageId=0;

    @Column(name = "new_expiry_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String newExpiryDate;

    @Column(name = "status")
    private Integer status = 0;

    @Column(name = "castype")
    private Integer casType=0;

    @Column(name = "casname", length = 255)
    private String casName;

    @Column(name = "cas_response", columnDefinition = "TEXT")
    private String casResponse;

    @Column(name = "customer_name", columnDefinition = "TEXT")
    private String customerName;

    @Column(name = "cus_mobile_no", length = 255)
    private String cusMobileNo;

    @Column(name = "cus_address", columnDefinition = "TEXT")
    private String cusAddress;

    @Column(name = "product_type")
    private Integer productType=0;

    @Column(name = "product_name", length = 255)
    private String productName;

    @Column(name = "remarks1", columnDefinition = "TEXT")
    private String remarks1;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "remarks2", columnDefinition = "TEXT")
    private String remarks2;

    @Column(name = "extra1", columnDefinition = "TEXT")
    private String extra1;

    @Column(name = "extra2", columnDefinition = "TEXT")
    private String extra2;

    @Column(name = "extra3", columnDefinition = "TEXT")
    private String extra3;

    @Column(name = "plan_id")
    private Integer planId=0;

    @Column(name = "user_agent")
    private Integer userAgent=0;

    @Column(name = "plan_date")
    private Integer planDate=0;

    @Column(name = "retailer_id")
    private Integer retailerId = 0;

}
