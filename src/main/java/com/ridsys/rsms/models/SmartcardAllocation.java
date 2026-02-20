package com.ridsys.rsms.models;

import com.ridsys.rsms.DTO.SmartcardAllocationDTO;

import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;
import javax.persistence.Transient;
import lombok.Data;
import lombok.NoArgsConstructor;

//@NamedNativeQuery(name = "SmartcardAllocation.getallByisnotallocatedWithFCAS", query = "SELECT sal.id,sal.smartcard,sal.box_id as boxid,sal.is_allocated as isallocated,cm.cas_name as casname,sal.operator_id as operatorid,IF(sal.cottonbox = 0, 'No CartonBox', sal.cottonbox) AS cottonbox,sal.created_date as createddate FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.is_allocated = FALSE AND sal.de_allocated = FALSE AND sal.is_defective = FALSE AND (sal.operator_id = 0 OR cm.cas_name = :casname) AND cm.isactive = 1", resultSetMapping = "Mapping.NotAllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getallByisnotallocatedReception", query = "SELECT sal.id,sal.smartcard,sal.box_id as boxid,sal.is_allocated as isallocated,cm.cas_name as casname,sal.operator_id as operatorid,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,sal.created_date as createddate,sal.chip_id as chipid FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.is_allocated = FALSE AND sal.de_allocated = FALSE AND sal.is_defective = FALSE AND sal.operator_id = 0", resultSetMapping = "Mapping.NotAllocateDetails")
@SqlResultSetMapping(name = "Mapping.NotAllocateDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {

				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "chipid", type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getallnotallocateddetails", query = "SELECT sal.id,sal.smartcard,sal.box_id as boxid,sal.is_allocated as isallocated,coalesce(sal.chip_id,'-') as chipid,cm.cas_name as casname,sal.operator_id as operatorid,sal.model,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,sal.created_date as createddate FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.is_allocated = FALSE AND sal.de_allocated = FALSE AND sal.is_defective = FALSE AND sal.operator_id = 0 AND cm.isactive = 1", resultSetMapping = "Mapping.NotAllocateAllDetails")
@SqlResultSetMapping(name = "Mapping.NotAllocateAllDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {

				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "chipid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "model", type = Integer.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "createddate", type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getbyId", query = "SELECT sal.id,sal.smartcard,sal.box_id as boxid,sal.castype,sal.operator_id as operatorid from smartcard_allocation sal where sal.id=:id", resultSetMapping = "Mapping.GetcardDetails")
@SqlResultSetMapping(name = "Mapping.GetcardDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class)

		}) })
@NamedNativeQuery(name = "SmartcardAllocation.getAllocatedSmartcardlist", query = "SELECT distinct sa.smartcard,sa.box_id AS boxid, op.operator_name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,ca.cas_name AS casname,CASE WHEN sa.is_allocated THEN 'Allocated' ELSE 'Not Allocated' END AS allocationstatus,CASE WHEN sa.is_defective THEN 'Defective' ELSE 'Not Defective' END AS defectivedisplay,CASE WHEN sa.is_emi THEN 'Emi Available' ELSE 'Emi Not Available' END AS emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN cas_master ca ON sa.castype = ca.id JOIN operator op ON sa.operator_id =0 WHERE  sa.de_allocated = TRUE group by sa.smartcard", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getsearchdetailsReception", query = "SELECT sa.smartcard AS smartcard,sa.box_id AS boxid,op.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name as casname,IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.isactive = 1 AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname) AND sa.operator_id = :opid UNION SELECT sa.smartcard AS smartcard,sa.box_id AS boxid,op.Operator_Name as operatorname,sa.cottonbox,cm.cas_name as casname,IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.id = :castype AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname) AND sa.operator_id = :opid", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getsearchdetailsAll", query = "SELECT sa.smartcard AS smartcard, sa.box_id AS boxid, op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.isactive = 1 AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname) AND sa.operator_id = :opid", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getsearchdetailsAllReception", query = "SELECT sa.smartcard AS smartcard,sa.box_id AS boxid,op.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname,IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,IF(sa.is_emi, 'Yes', 'No') AS emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE  cm.isactive = 1 AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname OR sa.operator_id = :opid) UNION SELECT sa.smartcard AS smartcard,sa.box_id AS boxid,op.Operator_Name AS operatorname,sa.cottonbox,cm.cas_name AS casname,IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,IF(sa.is_emi, 'Yes', 'No') AS emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.id =:castype AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname OR sa.operator_id = :opid)", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getsearchdetailsAlls", query = "select sa.smartcard as smartcard,sa.box_id as boxid ,op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No')as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype from smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype where cm.isactive=1 and sa.isactive=1 and (sa.smartcard like :searchname or sa.box_id like :searchname or sa.operator_id=:opid)", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getOperatorwiseSublist", query = "select sa.smartcard as smartcard,sa.box_id as boxid ,op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No')as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype from smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype where cm.isactive=1 and op.Operator_ID=sa.operator_id and (sa.sub_id is null or sa.sub_id=0) and sa.operator_id=:opid", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getAllSmartcardList", query = "select sa.smartcard as smartcard,sa.box_id as boxid ,op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No')as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype from smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype where sa.sub_id!=0 and sa.sub_id is not null", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getAllocatedListAllByOpid", query = "SELECT sa.smartcard AS smartcard, sa.box_id AS boxid, op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.isactive = 1 AND sa.isactive = 1  AND sa.operator_id = :opid", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getAllocatedListAllBySearchname", query = "SELECT sa.smartcard AS smartcard, sa.box_id AS boxid, op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE cm.isactive = 1 AND sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname)", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getAllocatedListReceptionByOpid", query = "SELECT sa.smartcard AS smartcard, sa.box_id AS boxid, op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE  sa.isactive = 1  AND sa.operator_id = :opid", resultSetMapping = "Mapping.AllocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getAllocatedListReceptionBySearchname", query = "SELECT sa.smartcard AS smartcard, sa.box_id AS boxid, op.Operator_Name AS operatorname, CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox,cm.cas_name AS casname, IF(sa.is_allocated, 'Allocated', 'Not Allocated') AS allocationstatus,IF(sa.is_defective, 'Yes', 'No') AS defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,sa.id as id,coalesce(sa.chip_id,'-') as chipid,sa.operator_id as operatorid,sa.castype FROM smartcard_allocation sa JOIN operator op ON sa.operator_id = op.Operator_ID JOIN cas_master cm ON cm.id = sa.castype WHERE  sa.isactive = 1 AND (sa.smartcard LIKE :searchname OR sa.box_id LIKE :searchname)", resultSetMapping = "Mapping.AllocateDetails")
@SqlResultSetMapping(name = "Mapping.AllocateDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "allocationstatus", type = String.class),
				@ColumnResult(name = "defectivedisplay", type = String.class),
				@ColumnResult(name = "emidisplay", type = String.class),
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "chipid", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getDeAllocatedSmartcardlistReception", query = "SELECT  sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM  smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE sa.is_defective = false  AND cm.isactive = 1  AND sa.isdelete = false  AND sa.de_allocated = false AND sa2.smartcard IS NULL UNION SELECT  sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS box_id,  o.Operator_Name AS operatorname,if(sa.cottonbox='0','No carton box',sa.cottonbox) as cottonbox,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE cm.id = :castype  AND sa.is_defective = false  AND sa.isdelete = false  AND sa.de_allocated = false  AND sa2.smartcard IS NULL", resultSetMapping = "Mapping.DeallocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getDeAllocatedSmartcardlistAll", query = "SELECT sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE  sa.is_defective = false AND cm.isactive = 1 AND sa.isdelete = false AND sa.de_allocated = false AND sa2.smartcard IS NULL", resultSetMapping = "Mapping.DeallocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getReallocationsmartcardlist", query = "SELECT sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = 0 JOIN cas_master cm ON cm.id = sa.castype WHERE sa.de_allocated=true group by smartcard", resultSetMapping = "Mapping.DeallocateDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getDeallocatedListReception", query = "SELECT  sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,CASE WHEN sa.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sa.cottonbox AS CHAR) END AS cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM  smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE sa.is_defective = false  AND cm.isactive = 1  AND sa.isdelete = false  AND sa.de_allocated = true AND sa2.smartcard IS NULL UNION SELECT  sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS box_id,  o.Operator_Name AS operatorname,if(sa.cottonbox='0','No carton box',sa.cottonbox) as cottonbox,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE cm.id = :castype  AND sa.is_defective = false  AND sa.isdelete = false  AND sa.de_allocated = true  AND sa2.smartcard IS NULL", resultSetMapping = "Mapping.DeallocateDetails")
//@NamedNativeQuery(name = "SmartcardAllocation.getDeallocatedListAll", query = "SELECT sa.id AS id, IF(sa.smartcard IS NULL, 0, sa.smartcard) AS smartcard,sa.box_id AS boxid,  o.Operator_Name AS operatorname,if(sa.cottonbox='0','No cotton box',sa.cottonbox) as cottonbox ,cm.cas_name as casname,if(sa.is_allocated,'Allocated','Not Allocated') as allocationstatus,if(sa.is_defective,'Yes','No') as defectivedisplay,if(sa.is_emi,'Yes','No') as emidisplay,if(sa.de_allocated,'Yes','No') as deallocateddisplay,sa.isdelete,coalesce(sa.chip_id,'-') as chipid FROM smartcard_allocation AS sa JOIN operator AS o ON sa.operator_id = o.Operator_ID JOIN cas_master cm ON cm.id = sa.castype LEFT JOIN subscriber_accounts sa2 ON sa.smartcard = sa2.smartcard WHERE  sa.is_defective = false AND cm.isactive = 1 AND sa.isdelete = false AND sa.de_allocated = true AND sa2.smartcard IS NULL", resultSetMapping = "Mapping.DeallocateDetails")
@SqlResultSetMapping(name = "Mapping.DeallocateDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "allocationstatus", type = String.class),
				@ColumnResult(name = "defectivedisplay", type = String.class),
				@ColumnResult(name = "emidisplay", type = String.class),
				@ColumnResult(name = "deallocateddisplay", type = String.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "chipid", type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getAllSmartcardByOperatorCasTypeIsNotAllocated", query = "SELECT smartcard_allocation.id,smartcard_allocation.smartcard,smartcard_allocation.operator_id as operatorid,smartcard_allocation.castype,smartcard_allocation.box_id as boxid FROM smartcard_allocation LEFT JOIN subscriber_accounts ON smartcard_allocation.smartcard = subscriber_accounts.smartcard  WHERE subscriber_accounts.smartcard IS NULL and is_allocated=true and operator_id=:operatorid and (smartcard_allocation.sub_id=0 or smartcard_allocation.sub_id is null)  and smartcard_allocation.castype =:castype and smartcard_allocation.smartcard is not NULL", resultSetMapping = "Mapping.GetNotallocatedsmartlist")
@NamedNativeQuery(name = "SmartcardAllocation.getAllSmartcardByOperatorCasTypeIsNotAllocated1", query = "SELECT smartcard_allocation.id,smartcard_allocation.smartcard,smartcard_allocation.operator_id as operatorid,smartcard_allocation.castype,smartcard_allocation.box_id as boxid FROM smartcard_allocation LEFT JOIN subscriber_accounts ON smartcard_allocation.smartcard = subscriber_accounts.smartcard  WHERE subscriber_accounts.smartcard IS NULL and is_allocated=true and operator_id=:operatorid and (smartcard_allocation.sub_id=0 or smartcard_allocation.sub_id is null)  and find_in_set(smartcard_allocation.castype,:castype) and smartcard_allocation.smartcard is not NULL", resultSetMapping = "Mapping.GetNotallocatedsmartlist")
@NamedNativeQuery(name = "SmartcardAllocation.getAllBoxidByOperatorCasTypeIsNotAllocated", query = "SELECT smartcard_allocation.id,smartcard_allocation.smartcard,smartcard_allocation.operator_id as operatorid,smartcard_allocation.castype,smartcard_allocation.box_id as boxid FROM smartcard_allocation LEFT JOIN subscriber_accounts ON smartcard_allocation.box_id = subscriber_accounts.boxid  WHERE subscriber_accounts.boxid IS NULL and is_allocated=true and operator_id=:operatorid and (smartcard_allocation.sub_id=0 or smartcard_allocation.sub_id is null)  and find_in_set(smartcard_allocation.castype,:castype) and smartcard_allocation.box_id is not NULL", resultSetMapping = "Mapping.GetNotallocatedsmartlist")
@SqlResultSetMapping(name = "Mapping.GetNotallocatedsmartlist", classes = {
		@ConstructorResult(targetClass = SmartcardAllocationDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "boxid", type = String.class)

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getNetworkActivecount", query = "SELECT  COUNT(sph.smartcard) AS totalcount,ca.cas_name casname FROM  subscriber_accounts sa JOIN  smartcard_allocation sal ON sal.smartcard = sa.smartcard JOIN cas_master ca ON ca.id =sal.castype AND ca.isactive = 1 JOIN  subscriber_mst sm ON sm.id = sa.sub_id JOIN  operator op ON sm.operator_id = op.operator_id LEFT JOIN ( SELECT MAX(id) AS max_id, smartcard  FROM subscriber_package_history  WHERE created_date <= :date GROUP BY smartcard ) sph_max ON sph_max.smartcard = sa.smartcard LEFT JOIN subscriber_package_history sph ON sph.id = sph_max.max_id JOIN package_master pm ON pm.id = sph.new_package_id AND pm.type = 1 WHERE sph.created_date <= :date AND sph.expiry_date >= :date AND sa.isblock_box = 0 GROUP BY sa.castype,ca.cas_name", resultSetMapping = "Mapping.GetNetworkCountReport")
@NamedNativeQuery(name = "SmartcardAllocation.getNetworkDectivecount", query = "SELECT COUNT(sph.smartcard) AS totalcount,ca.cas_name as casname FROM subscriber_accounts sa JOIN smartcard_allocation sal ON sal.smartcard = sa.smartcard JOIN cas_master ca ON ca.id=sal.castype AND ca.isactive = 1 JOIN subscriber_mst sm ON sm.id = sa.sub_id JOIN operator op ON sm.operator_id = op.operator_id JOIN  subscriber_package_history sph ON sph.smartcard = sa.smartcard JOIN (SELECT MAX(id) AS max_id, smartcard FROM subscriber_package_history WHERE created_date <= :date GROUP BY smartcard) sph_max ON sph_max.smartcard = sa.smartcard AND sph_max.max_id = sph.id JOIN package_master pm ON pm.id = sph.new_package_id AND pm.type = 1 WHERE sph.created_date < :date AND sph.expiry_date < :date AND sa.isblock_box = 0 GROUP BY sa.castype,ca.cas_name", resultSetMapping = "Mapping.GetNetworkCountReport")
@SqlResultSetMapping(name = "Mapping.GetNetworkCountReport", classes = {
		@ConstructorResult(targetClass = SmartcardAllocationDTO.class, columns = {
				@ColumnResult(name = "totalcount", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "SmartcardAllocation.getCartonBoxDetails", query = "select sal.id,smartcard,box_id as boxid,is_allocated as isallocated,sal.operator_id as operatorid,sal.chip_id as chipid,sal.cottonbox,SUBSTRING(box_id,5,3) as model from smartcard_allocation sal where (sub_id is null or sub_id=0) and is_allocated=0  and de_allocated=false and is_defective=false and find_in_set(cottonbox,:cottonbox) and SUBSTRING(box_id,5,3) = :model and cottonbox !=0 ", resultSetMapping = "Mapping.GetCartonboxDetails")

@NamedNativeQuery(name = "SmartcardAllocation.getOpCartonBoxDetails", query = "select sal.id,smartcard,box_id as boxid,is_allocated as isallocated,sal.operator_id as operatorid,sal.chip_id as chipid,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,SUBSTRING(box_id,5,3) as model from smartcard_allocation sal where (sub_id is null or sub_id=0) and is_allocated=true  and de_allocated=false and is_defective=false and find_in_set(cottonbox,:cottonbox) and SUBSTRING(box_id,5,3) = :model and cottonbox !=0  and sal.operator_id=:operatorid", resultSetMapping = "Mapping.GetCartonboxDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getOperatorCartonBoxDetails", query = "select sal.id,smartcard,box_id as boxid,is_allocated as isallocated,sal.operator_id as operatorid,coalesce(sal.chip_id,'-') as chipid,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,coalesce(SUBSTRING(box_id,5,3),0) as model from smartcard_allocation sal where (sub_id is null or sub_id=0) and is_allocated=true  and de_allocated=false and is_defective=false  and sal.operator_id in :operatorid", resultSetMapping = "Mapping.GetCartonboxDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getCartonboxList", query = "select sal.id,smartcard,box_id as boxid,is_allocated as isallocated,sal.operator_id as operatorid,sal.chip_id as chipid,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,SUBSTRING(box_id,5,3) as model  from smartcard_allocation sal where (sub_id is null or sub_id=0) and is_allocated=0 and operator_id=0 and de_allocated=false and is_defective=false  and cottonbox !=0", resultSetMapping = "Mapping.GetCartonboxDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getCartonBoxDetailsByModel", query = "select sal.id,smartcard,box_id as boxid,is_allocated as isallocated,sal.operator_id as operatorid,sal.chip_id as chipid,CASE WHEN sal.cottonbox IS NULL THEN 'No CartonBox' ELSE CAST(sal.cottonbox AS CHAR) END AS cottonbox,SUBSTRING(box_id,5,3) as model from smartcard_allocation sal where (sub_id is null or sub_id=0) and is_allocated=true  and de_allocated=false and is_defective=false and SUBSTRING(box_id,5,3) = :model and sal.operator_id=:operatorid", resultSetMapping = "Mapping.GetCartonboxDetails")

@SqlResultSetMapping(name = "Mapping.GetCartonboxDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "chipid", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "model", type = Integer.class) }) })

@NamedNativeQuery(name = "SmartcardAllocation.getSearchSmartcard", query = "select smartcard,box_id as boxid from smartcard_allocation where smartcard like :searchname or box_id like :searchname or chip_id like :searchname or model like :searchname limit 25", resultSetMapping = "Mapping.GetSearchDetails")
@NamedNativeQuery(name = "SmartcardAllocation.getSmartcardList", query = "select smartcard,box_id as boxid from smartcard_allocation", resultSetMapping = "Mapping.GetSearchDetails")
@SqlResultSetMapping(name = "Mapping.GetSearchDetails", classes = {
		@ConstructorResult(targetClass = SmartcardAllocation.class, columns = {

				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class), }) })

@Entity
@Data
@NoArgsConstructor
@Table(name = "smartcard_allocation")
public class SmartcardAllocation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String smartcard;
	@Column(name = "box_id")
	private String boxid;
	@Column(name = "operator_id")
	private int operatorid = 0;
	@Column(name = "created_date")
	private String createdate;
	@Column(name = "updated_date")
	private String updateddate;
	private boolean isactive = true;
	private boolean isdelete = false;
	@Column(name = "sub_id")
	private int subid = 0;
	@Column(name = "allocation_date")
	private String allocationdate;
	@Column(name = "updated_by")
	private String updatedby;
	@Lob
	private String ip;
	@Column(name = "is_allocated")
	private boolean isallocated = false;
	@Column(name = "de_allocated")
	private boolean deallocated = false;
	@Column(name = "is_defective")
	private boolean isdefective = false;
	private int castype = 0;
	@Column(name = "retailer_id")
	private Long retailerid;
//	@Column(name = "model_code")
//	private String modelcode;
	@Column(name = "chip_id")
	private String chipid;
	private int model;
	@Column(name = "due_amount")
	private double dueamount = 0.00;
	@Column(name = "total_amount")
	private double totalamount = 0.00;
	@Column(name = "is_emi")
	private boolean isemi = false;
	private String cottonbox;
	@Transient
	private String casname;
	@Transient
	private String defectivedisplay;
	@Transient
	private String emidisplay;
	@Transient
	private String allocationstatus;
	@Transient
	private String operatorname;
	@Transient
	private String deallocateddisplay;

	public SmartcardAllocation(int id, String smartcard, String boxid, boolean isallocated, String casname,
			int operatorid, String cottonbox, String createddate, String chipid) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.operatorid = operatorid;
		this.isallocated = isallocated;
		this.casname = casname;
		this.cottonbox = cottonbox;
		this.createdate = createddate;
		this.chipid = chipid;
	}

	public SmartcardAllocation(int id, String smartcard, String boxid, boolean isallocated, String chipid,
			String casname, int operatorid, int model, String cottonbox, String createddate) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.operatorid = operatorid;
		this.isallocated = isallocated;
		this.casname = casname;
		this.chipid = chipid;
		this.model = model;
		this.cottonbox = cottonbox;
		this.createdate = createddate;

	}

	public SmartcardAllocation(String smartcard, String boxid, int operatorid, int castype, int model, String chipid,
			String createdate, boolean isactive, boolean isdelete, Long retailerid) {
		super();
//		System.out.println("insert smartcard allocation******************+smartcard" + smartcard);

		this.smartcard = smartcard;
		this.boxid = boxid;
		this.operatorid = operatorid;
		this.createdate = createdate;
		this.isactive = isactive;
		this.isdelete = isdelete;
		this.castype = castype;
		this.chipid = chipid;
		this.model = model;
		this.retailerid = retailerid;
	}

	public SmartcardAllocation(int id, String smartcard, String boxid, int castype, int operatorid) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.castype = castype;
		this.operatorid = operatorid;
	}

	public SmartcardAllocation(int id, String smartcard, String boxid, String cottonbox, String casname,
			String allocationstatus, String defectivedisplay, String emidisplay) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.cottonbox = cottonbox;
		this.casname = casname;
		this.defectivedisplay = defectivedisplay;
		this.emidisplay = emidisplay;
		this.allocationstatus = allocationstatus;
//		this.chipid = chipid;
	}

	public SmartcardAllocation(int castype, String smartcard, String boxid, int operatorid, boolean isallocated,
			boolean isactive, boolean isdelete, String createdate, String allocationdate) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.createdate = createdate;
		this.isactive = isactive;
		this.isdelete = isdelete;
		this.allocationdate = allocationdate;
		this.isallocated = isallocated;
		this.castype = castype;
		this.operatorid = operatorid;
	}

	public SmartcardAllocation(String smartcard, String boxid, String operatorname, String cottonbox, String casname,
			String allocationstatus, String defectivedisplay, String emidisplay, int id, String chipid, int operatorid,
			int castype) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.operatorname = operatorname;
		this.cottonbox = cottonbox;
		this.casname = casname;
		this.allocationstatus = allocationstatus;
		this.defectivedisplay = defectivedisplay;
		this.emidisplay = emidisplay;
		this.chipid = chipid;
		this.operatorid = operatorid;
		this.castype = castype;

	}

	public SmartcardAllocation(int id, String smartcard, String boxid, String operatorname, String cottonbox,
			String casname, String allocationstatus, String defectivedisplay, String emidisplay,
			String deallocateddisplay, boolean isdelete, String chipid) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.cottonbox = cottonbox;
		this.casname = casname;
		this.defectivedisplay = defectivedisplay;
		this.emidisplay = emidisplay;
		this.allocationstatus = allocationstatus;
		this.deallocateddisplay = deallocateddisplay;
		this.isdelete = isdelete;
		this.operatorname = operatorname;
		this.chipid = chipid;
	}

	public SmartcardAllocation(int id, String smartcard, String boxid, boolean isallocated, int operatorid,
			String chipid, String cottonbox, int model) {
		super();
		this.id = id;
		this.smartcard = smartcard;
		this.boxid = boxid;
		this.operatorid = operatorid;
		this.isallocated = isallocated;
		this.chipid = chipid;
		this.cottonbox = cottonbox;
		this.model = model;
	}

	public SmartcardAllocation(String smartcard, String boxid) {
		super();
		this.smartcard = smartcard;
		this.boxid = boxid;
	}

}
