package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;

import jakarta.persistence.Column;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SqlResultSetMapping;
import jakarta.persistence.Table;
import lombok.Data;


@NamedNativeQuery(name = "BulkOperation.getAllSuccessPackageUpdationList", query = "select operator_name as operatorname,customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,'0') as expirydate,status,cas_response as casresponse from bulk_operation where status > 0 order by created_date desc limit 50", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByOperatoridAndStatus", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse FROM bulk_operation WHERE operator_id = :operatorid AND status=:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByOperatoridAndStatus", query = "SELECT operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse FROM bulk_operation WHERE operator_id = :operatorid AND status > :status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListByCreatedDateAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse from bulk_operation where date(created_date) >=:fromdate and date(created_date)<=:todate and status=:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListByCreatedDateAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse from bulk_operation where date(created_date) >=:fromdate and date(created_date)<=:todate and status > :status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkListBySearchnameAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status=:status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getAllPackageBulkListBySearchnamedAndStatus", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse from bulk_operation where (smartcard  like :searchname or box_id like :searchname) and status > :status", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
@NamedNativeQuery(name = "BulkOperation.getPackageBulkPendingAllList", query = "select operator_name as operatorname, customer_name as customername,smartcard,box_id as boxid,created_date as createddate,product_name as packagename,coalesce(new_expiry_date,0) as expirydate,status,cas_response as casresponse  from bulk_operation where status=0 order by created_date desc limit 50", resultSetMapping = "Mapping.MappinggetAllDataforPackageUpdation")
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
				@ColumnResult(name="casresponse",type = String.class)

		}) })



@Entity
@Data
@Table(name="bulk_operation")
public class BulkOperation {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "operator_id")
    private Integer operatorId;

    @Column(name = "operator_name", columnDefinition = "TEXT")
    private String operatorName;

    @Column(name = "operation_type")
    private Integer operationType;

    @Column(name = "smartcard", length = 255)
    private String smartcard;

    @Column(name = "box_id", length = 255)
    private String boxId;

    @Column(name = "pre_package_id")
    private Integer prePackageId;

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
    private Integer newPackageId;

    @Column(name = "new_expiry_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String newExpiryDate;

    @Column(name = "status")
    private Integer status = 0;

    @Column(name = "castype")
    private Integer casType;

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
    private Integer productType;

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
    private Integer planId;

    @Column(name = "user_agent")
    private Integer userAgent;

    @Column(name = "plan_date")
    private Integer planDate;

    @Column(name = "retailer_id")
    private Integer retailerId = 0;

}
