package com.ridsys.rsms.models;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.BlockReportDTO;
import com.ridsys.rsms.DTO.DashboardBlockDTO;
import com.ridsys.rsms.DTO.DashboardCustomerBoxDTO;
import com.ridsys.rsms.DTO.DashboardDTO;
import com.ridsys.rsms.DTO.DashboardLcoBoxDTO;
import com.ridsys.rsms.DTO.DashboardMsoDTO;
import com.ridsys.rsms.DTO.DashboardNewDTO;
import com.ridsys.rsms.DTO.DashboardNotExpiryDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.MonthwiseLcoActivationCountDTO;
import com.ridsys.rsms.DTO.OpDashboardProductWiseDTO;
import com.ridsys.rsms.DTO.PairedBoxReportDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberCurrentPackDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberListDTO;
import com.ridsys.rsms.DTO.SubscriberNameDTO;
import com.ridsys.rsms.DTO.SuspendReportDTO;
import com.ridsys.rsms.DTO.TotalReportDTO;
import com.ridsys.rsms.DTO.UserData;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@NamedNativeQuery(name = "SubscriberMst.getNewSubscriberListReception", query = "select sm.id, sm.balance,sm.customer_name AS customername,sm.user_name AS username,sm.password,sm.is_lock AS islock,sm.area_id AS areaid,IF(sm.verification_status = 1, 'Verified', 'Not Verified') AS vstatus_display,sm.verification_status AS verificationstatus,sm.operator_id AS operatorid,sm.street_id AS streetid,sm.email,sm.address,sm.mobile_no AS mobileno,sm.employee_id AS employeeid,st.name AS streetname,o.Operator_Name AS operatorname,am.name AS areaname from subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN operator o ON o.Operator_ID = sm.operator_id and sm.id not in(select sub_id from subscriber_accounts) WHERE sm.is_delete = FALSE   ORDER BY sm.customer_name", resultSetMapping = "Mapping.GetSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getNewSubscriberListReception", query = "select sm.id, sm.balance,sm.customer_name AS customername,sm.user_name AS username,sm.password,sm.is_lock AS islock,sm.area_id AS areaid,IF(sm.verification_status = 1, 'Verified', 'Not Verified') AS vstatus_display,sm.verification_status AS verificationstatus,sm.operator_id AS operatorid,sm.street_id AS streetid,sm.email,sm.address,sm.mobile_no AS mobileno,sm.employee_id AS employeeid,st.name AS streetname,o.Operator_Name AS operatorname,am.name AS areaname from subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN operator o ON o.Operator_ID = sm.operator_id left join subscriber_accounts sa on sa.sub_id=sm.id WHERE sm.is_delete = FALSE  and sa.sub_id is null  ORDER BY sm.customer_name ", resultSetMapping = "Mapping.GetSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getNewSubscriberListAll", query = "SELECT sm.id, sm.balance,sm.customer_name AS customername,sm.user_name AS username,sm.password,sm.is_lock AS islock,sm.area_id AS areaid,IF(sm.verification_status = 1, 'Verified', 'Not Verified') AS vstatus_display,sm.verification_status AS verificationstatus,sm.operator_id AS operatorid,sm.street_id AS streetid,sm.email,sm.address,sm.mobile_no AS mobileno,sm.employee_id AS employeeid,st.name AS streetname,o.Operator_Name AS operatorname,am.name AS areaname FROM subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN operator o ON o.Operator_ID = sm.operator_id  WHERE o.isfcas = 0 AND sm.is_delete = FALSE  AND sm. id not in(select sub_id from subscriber_accounts)  ORDER BY sm.customer_name", resultSetMapping = "Mapping.GetSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getNewSubscriberListAll", query = "SELECT sm.id, sm.balance,sm.customer_name AS customername,sm.user_name AS username,sm.password,sm.is_lock AS islock,sm.area_id AS areaid,IF(sm.verification_status = 1, 'Verified', 'Not Verified') AS vstatus_display,sm.verification_status AS verificationstatus,sm.operator_id AS operatorid,sm.street_id AS streetid,sm.email,sm.address,sm.mobile_no AS mobileno,sm.employee_id AS employeeid,st.name AS streetname,o.Operator_Name AS operatorname,am.name AS areaname FROM subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN operator o ON o.Operator_ID = sm.operator_id left join subscriber_accounts sa on sa.sub_id=sm.id WHERE o.isfcas = 0 AND sm.is_delete = FALSE  AND sa.sub_id is null  ORDER BY sm.customer_name ", resultSetMapping = "Mapping.GetSubDetails")
@SqlResultSetMapping(name = "Mapping.GetSubDetails", classes = {
		@ConstructorResult(targetClass = SubscriberListDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "balance", type = Double.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "islock", type = Boolean.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "vstatus_display", type = String.class),
				@ColumnResult(name = "verificationstatus", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "streetid", type = Integer.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "employeeid", type = Integer.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "areaname", type = String.class)

		}) })

//@NamedNativeQuery(name = "SubscriberMst.getActiveSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false and subscriber_accounts.status=1 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getActiveSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id  join operator  on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where subscriber_mst.is_delete=false and subscriber_accounts.status=1 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getActiveSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and cm.isactive=1 and subscriber_mst.is_delete=false and subscriber_accounts.status=1 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getActiveSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id  join operator  on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where subscriber_mst.is_delete=false and subscriber_accounts.status=1 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and cm.isactive=1 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getDeactiveSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false and subscriber_accounts.status=2 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getDeactiveSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id  join operator  on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where subscriber_mst.is_delete=false and subscriber_accounts.status=2 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getDeactiveSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and cm.isactive=1 and subscriber_mst.is_delete=false and subscriber_accounts.status=2 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getDeactiveSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on sal.castype=cm.id  join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  cm.isactive=1 and subscriber_mst.is_delete=false and subscriber_accounts.status=2 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

//@NamedNativeQuery(name = "SubscriberMst.getSuspendSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getSuspendSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on  street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

//@NamedNativeQuery(name = "SubscriberMst.getSuspendSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and cm.isactive=1 and subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getSuspendSubscriberListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on  street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 and cm.isactive=1 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

//@NamedNativeQuery(name = "SubscriberMst.getBlockSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false and subscriber_accounts.isblock_box=1 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getBlockSubscriberListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where subscriber_mst.is_delete=false and subscriber_accounts.isblock_box=1 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

//@NamedNativeQuery(name = "SubscriberMst.getBlockSubscriebrListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and cm.isactive=1 and subscriber_mst.is_delete=false and subscriber_accounts.isblock_box=1 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getBlockSubscriebrListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where subscriber_mst.is_delete=false and subscriber_accounts.isblock_box=1 and cm.isactive=1 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

//@NamedNativeQuery(name = "SubscriberMst.getInactiveSubscriebrListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false and subscriber_mst.current_status=0 and subscriber_accounts.status=0 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getInactiveSubscriebrListReception", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  subscriber_mst.is_delete=false and subscriber_mst.current_status=0 and subscriber_accounts.status=0 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getInactiveSubscriebrListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname from subscriber_mst,area_mst,street_mst,operator,subscriber_accounts,smartcard_allocation sal,cas_master cm where sal.smartcard=subscriber_accounts.smartcard and sal.castype=cm.id and subscriber_mst.is_delete=false and subscriber_mst.current_status=0 and subscriber_accounts.status=0 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and area_mst.id=subscriber_mst.area_id and subscriber_accounts.sub_id=subscriber_mst.id and street_mst.id=subscriber_mst.street_id and operator.Operator_ID=subscriber_mst.operator_id and cm.isactive=1  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getInactiveSubscriebrListAll", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  subscriber_mst.is_delete=false and subscriber_mst.current_status=0 and subscriber_accounts.status=0 and subscriber_accounts.suspend_status=0 and subscriber_accounts.isblock_box=0 and cm.isactive=1  order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getAllSubscriebrList", query = "SELECT coalesce(subscriber_mst.id,0) as id, coalesce(subscriber_mst.balance,0) as balance,coalesce(subscriber_accounts.smartcard,'-') as smartcard,coalesce(subscriber_mst.customer_name,'-') AS customername,coalesce(subscriber_mst.user_name,'-') AS username, coalesce(subscriber_mst.password,'-') as password,coalesce(subscriber_mst.is_lock,0) AS islock,coalesce(subscriber_mst.area_id,0) AS areaid,coalesce(IF(subscriber_mst.verification_status = 1, 'Verified', 'Not Verified'),'-') AS vstatus_display,coalesce(subscriber_mst.verification_status,0) AS verificationstatus,coalesce(subscriber_mst.operator_id,0) AS operatorid,coalesce(subscriber_mst.street_id,0) AS streetid,coalesce(subscriber_mst.email,'-') as email,coalesce(subscriber_mst.address,'-') as address,coalesce(subscriber_mst.mobile_no,'-') AS mobileno,coalesce(subscriber_mst.employee_id,0) AS employeeid,street_mst.name AS streetname,operator.Operator_Name AS operatorname,area_mst.name AS areaname,coalesce(pm.product_name,'-') as productname FROM subscriber_mst left JOIN area_mst ON area_mst.id = subscriber_mst.area_id left JOIN street_mst ON street_mst.id = subscriber_mst.street_id left JOIN operator ON operator.Operator_ID = subscriber_mst.operator_id left JOIN subscriber_accounts ON subscriber_accounts.sub_id = subscriber_mst.id left JOIN smartcard_allocation sal ON sal.smartcard = subscriber_accounts.smartcard left JOIN cas_master cm ON sal.castype = cm.id left join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard left join package_master pm on pm.id=sp.package_id WHERE subscriber_mst.is_delete = FALSE AND (subscriber_accounts.status IN (2, 0, 1) OR subscriber_accounts.isblock_box = 1 OR subscriber_accounts.suspend_status = 1 OR subscriber_mst.current_status = 0 OR subscriber_mst.id NOT IN (SELECT sub_id FROM subscriber_accounts)) ORDER BY subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
//@NamedNativeQuery(name = "SubscriberMst.getAllSubscriebrList", query = "SELECT subscriber_mst.id, subscriber_mst.balance,coalesce(subscriber_accounts.smartcard,'-') as smartcard,subscriber_mst.customer_name AS customername,subscriber_mst.user_name AS username, subscriber_mst.password,subscriber_mst.is_lock AS islock,subscriber_mst.area_id AS areaid,IF(subscriber_mst.verification_status = 1, 'Verified', 'Not Verified') AS vstatus_display,subscriber_mst.verification_status AS verificationstatus,subscriber_mst.operator_id AS operatorid,subscriber_mst.street_id AS streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no AS mobileno,subscriber_mst.employee_id AS employeeid,street_mst.name AS streetname,operator.Operator_Name AS operatorname,area_mst.name AS areaname FROM subscriber_mst left JOIN area_mst ON area_mst.id = subscriber_mst.area_id left JOIN street_mst ON street_mst.id = subscriber_mst.street_id left JOIN operator ON operator.Operator_ID = subscriber_mst.operator_id left JOIN subscriber_accounts ON subscriber_accounts.sub_id = subscriber_mst.id left JOIN smartcard_allocation sal ON sal.smartcard = subscriber_accounts.smartcard left JOIN cas_master cm ON sal.castype = cm.id WHERE subscriber_mst.is_delete = FALSE AND subscriber_accounts.sub_id is null or (subscriber_accounts.status IN (2, 0, 1) OR subscriber_accounts.isblock_box = 1 OR subscriber_accounts.suspend_status = 1 OR subscriber_mst.current_status = 0 OR subscriber_mst.id NOT IN (SELECT sub_id FROM subscriber_accounts)) ORDER BY subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")
@NamedNativeQuery(name = "SubscriberMst.getSuspendDetailsByOpid", query = "select subscriber_mst.id,subscriber_mst.balance,subscriber_accounts.smartcard,customer_name as customername,subscriber_mst.user_name as username,subscriber_mst.password,subscriber_mst.is_lock as islock,subscriber_mst.area_id as areaid,if(subscriber_mst.verification_status=1,'Verified','Not Verified') as vstatus_display,subscriber_mst.verification_status as verificationstatus,subscriber_mst.operator_id as operatorid,subscriber_mst.street_id as streetid,subscriber_mst.email,subscriber_mst.address,subscriber_mst.mobile_no as mobileno,subscriber_mst.employee_id as employeeid,street_mst.name as streetname,operator.Operator_Name as operatorname,area_mst.name as areaname,pm.product_name as productname from subscriber_mst join area_mst on area_mst.id=subscriber_mst.area_id join street_mst on  street_mst.id=subscriber_mst.street_id join operator on operator.Operator_ID=subscriber_mst.operator_id join subscriber_accounts on subscriber_accounts.sub_id=subscriber_mst.id join smartcard_allocation sal on sal.smartcard=subscriber_accounts.smartcard join cas_master cm on cm.id=sal.castype join smartcard_package sp on sp.smartcard=subscriber_accounts.smartcard join package_master pm on pm.id=sp.package_id where  subscriber_mst.is_delete=false  and subscriber_accounts.suspend_status=1 and subscriber_accounts.isblock_box=0 and cm.isactive=1 and subscriber_mst.operator_id=:operatorid order by subscriber_mst.customer_name", resultSetMapping = "Mapping.GetActiveSubDetails")

@SqlResultSetMapping(name = "Mapping.GetActiveSubDetails", classes = {
		@ConstructorResult(targetClass = SubscriberListDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), 
				@ColumnResult(name = "balance", type = Double.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "islock", type = Boolean.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "vstatus_display", type = String.class),
				@ColumnResult(name = "verificationstatus", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "streetid", type = Integer.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "employeeid", type = Integer.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "productname", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getSublistByOperatorid", query = "select  id,customer_name as customername from subscriber_mst where operator_id=:opid", resultSetMapping = "Mapping.GetSubIdDetails")
@SqlResultSetMapping(name = "Mapping.GetSubIdDetails", classes = {
		@ConstructorResult(targetClass = SubscriberMst.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),

		}) })

@NamedNativeQuery(name = "SubscriberMst.getSubById", query = " select sm.id,sm.customer_name as customername,sm.customer_name_l as customernamelast,sm.mobile_no as mobileno,if(op.group_id is null, '0',op.group_id) as groupid,op.operator_name as operatorname,am.name as areaname,am.pincode,sm.operator_id as operatorid,sm.email,sm.address,sm.install_address as installaddress,sm.address_proof as addressproof,sm.area_id as areaid,sm.street_id as streetid,sm.user_name as username,sm.password from subscriber_mst as sm join operator op on sm.operator_id=op.operator_id join area_mst am on sm.area_id=am.id where sm.id=:subid", resultSetMapping = "Mapping.GetDetailsSub")
//@NamedNativeQuery(name = "SubscriberMst.getSubByHybridId", query = "select sm.id,sm.customer_name as customername,sm.customer_name_l as customernamelast,sm.mobile_no as mobileno,if(op.group_id is null, '0',op.group_id) as groupid,op.operator_name as operatorname,am.name as areaname,am.pincode,sm.operator_id as operatorid,sm.email,sm.address,sm.install_address as installaddress,sm.address_proof as addressproof,sm.area_id as areaid,sm.street_id as streetid,sm.user_name as username,sm.password from subscriber_mst as sm join operator op on sm.operator_id=op.operator_id join area_mst am on sm.area_id=am.id where sm.hybrid_id=:hybridid", resultSetMapping = "Mapping.GetDetailsSub")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberDetailsforInsertSmartcard", query = "SELECT sm.id,sm.customer_name as customername,sm.customer_name_l customernamelast,sm.mobile_no as mobileno, COALESCE(op.group_id, '0') AS groupid,op.operator_name as operatorname, am.name AS areaname,am.pincode,sm.operator_id as operatorid,sm.email,sm.address,sm.install_address as installaddress,sm.address_proof as addressproof,sm.area_id as areaid,sm.street_id as streetid,sm.user_name as username,sm.password FROM subscriber_mst AS sm JOIN area_mst AS am ON sm.area_id = am.id LEFT JOIN  operator AS op ON sm.operator_id = op.operator_id AND op.operator_id = am.operator_id WHERE sm.id = :subid", resultSetMapping = "Mapping.GetDetailsSub")
@SqlResultSetMapping(name = "Mapping.GetDetailsSub", classes = {
		@ConstructorResult(targetClass = SubscriberMst.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "customernamelast", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "groupid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "pincode", type = Integer.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "installaddress", type = String.class),
				@ColumnResult(name = "addressproof", type = String.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "streetid", type = Integer.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getSubDetailsBySubId", query = "SELECT sm.id, sm.photo, sm.isLive_tv as islivetv, sm.customer_name as customername, sm.is_lock as islock, ROUND(sm.balance, 2) AS subbalance,sm.user_name as username, sm.password, sm.mobile_no as mobileno, sm.address, am.name AS areaname, op.operator_id AS operatorid, st.name AS streetname, op.operator_name AS operatorname,op.contact_number1 AS operatorcontact, ROUND(op.balance, 2) AS opbalance, sm.casform_id as casformid, sm.connection_date as connectiondate FROM subscriber_mst AS sm JOIN area_mst AS am ON sm.operator_id = am.operator_id JOIN street_mst AS st ON am.id = st.area_id AND sm.street_id = st.id JOIN operator AS op ON sm.operator_id = op.operator_id WHERE sm.id = :subid", resultSetMapping = "Mapping.GetSubDetailsBySubid")
@SqlResultSetMapping(name = "Mapping.GetSubDetailsBySubid", classes = {
		@ConstructorResult(targetClass = SubscriberDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "photo", type = String.class),
				@ColumnResult(name = "islivetv", type = Boolean.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "islock", type = Boolean.class),
				@ColumnResult(name = "subbalance", type = Double.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "operatorcontact", type = String.class),
				@ColumnResult(name = "opbalance", type = Double.class),
				@ColumnResult(name = "casformid", type = String.class),
				@ColumnResult(name = "connectiondate", type = String.class)

		}) })
@NamedNativeQuery(name = "SubscriberMst.getUpdateSubscriberDetails", query = "SELECT s.id,s.customer_name as customername,s.customer_id as customerid,s.customer_name_l as customernamelast,s.father_name as fathername,s.date_of_birth as dateofbirth,s.email,s.address,s.install_address as installaddress,s.mobile_no as mobileno,s.landline_number as landlineno,s.photo,s.id_proof as idproof,s.id_proof_type_id as idprooftypeid,s.address_proof_type_id as addressprooftypeid,s.connection_date as connectiondate,s.connection_amount as connectionamount,s.due_amount as dueamount,s.employee_id as employeeid,s.disconnection_date as disconnectiondate,s.reconnection_date as reconnectiondate,s.reconnection_amount as reconnectionamount,s.opening_balance as openingbalance,s.current_status as currentstatus,s.created_by as createdby,s.activation_date as activationdate,s.is_delete as isdelete,s.is_active as isactive,s.address_proof as addressproof,s.disconnection_reason as disconnectionreason,s.reconnection_reason as reconnectionreason,s.mso_id as msoid,s.area_id as areaid,s.street_id as streetid,s.updated_date as updateddate,s.operator_id as operatorid,s.casform_id as casformid,s.form_submission_date as formsubmissiondate,s.verification_status as verificationstatus,round(o.balance,2) as opbalance,s.user_name as username,s.password,s.is_lock as islock,s.islive_tv as islivetv, a.name AS areaname, st.name AS streetname, o.Operator_Name AS operatorname, i.proof_name AS prooftypename, adr.address_name AS addresstypename,s.balance as subbalance,coalesce(s.hybrid_id,0) as hybridid FROM subscriber_mst s JOIN area_mst a ON a.id = s.area_id JOIN  street_mst st ON st.id = s.street_id JOIN  operator o ON o.Operator_ID = s.operator_id JOIN id_proof_type_mst i ON i.id = s.id_proof_type_id JOIN address_proof_type_mst adr ON adr.id = s.address_proof_type_id WHERE  s.id = :subid", resultSetMapping = "Mapping.GetSubscriberDetails")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberDetails", query = "SELECT s.id,s.customer_name as customername,s.customer_id as customerid,s.customer_name_l as customernamelast,s.father_name as fathername,s.date_of_birth as dateofbirth,s.email,s.address,s.install_address as installaddress,s.mobile_no as mobileno,s.landline_number as landlineno,s.photo,s.id_proof as idproof,s.id_proof_type_id as idprooftypeid,s.address_proof_type_id as addressprooftypeid,s.connection_date as connectiondate,s.connection_amount as connectionamount,s.due_amount as dueamount,s.employee_id as employeeid,s.disconnection_date as disconnectiondate,s.reconnection_date as reconnectiondate,s.reconnection_amount as reconnectionamount,s.opening_balance as openingbalance,s.current_status as currentstatus,s.created_by as createdby,s.activation_date as activationdate,s.is_delete as isdelete,s.is_active as isactive,s.address_proof as addressproof,s.disconnection_reason as disconnectionreason,s.reconnection_reason as reconnectionreason,s.mso_id as msoid,s.area_id as areaid,s.street_id as streetid,s.updated_date as updateddate,s.operator_id as operatorid,s.casform_id as casformid,s.form_submission_date as formsubmissiondate,s.verification_status as verificationstatus,round(o.balance,2) as opbalance,s.user_name as username,s.password,s.is_lock as islock,s.islive_tv as islivetv, a.name AS areaname, st.name AS streetname, o.Operator_Name AS operatorname, i.proof_name AS prooftypename, adr.address_name AS addresstypename,s.balance as subbalance,coalesce(s.hybrid_id,0) as hybridid FROM subscriber_mst s JOIN area_mst a ON a.id = s.area_id JOIN  street_mst st ON st.id = s.street_id JOIN  operator o ON o.Operator_ID = s.operator_id JOIN id_proof_type_mst i ON i.id = s.id_proof_type_id JOIN address_proof_type_mst adr ON adr.id = s.address_proof_type_id WHERE  s.id = :subid", resultSetMapping = "Mapping.GetSubscriberDetails")
@NamedNativeQuery(name = "SubscriberMst.getSubByHybridId", query = "SELECT s.id,s.customer_name as customername,s.customer_id as customerid,s.customer_name_l as customernamelast,s.father_name as fathername,s.date_of_birth as dateofbirth,s.email,s.address,s.install_address as installaddress,s.mobile_no as mobileno,s.landline_number as landlineno,s.photo,s.id_proof as idproof,s.id_proof_type_id as idprooftypeid,s.address_proof_type_id as addressprooftypeid,s.connection_date as connectiondate,s.connection_amount as connectionamount,s.due_amount as dueamount,s.employee_id as employeeid,s.disconnection_date as disconnectiondate,s.reconnection_date as reconnectiondate,s.reconnection_amount as reconnectionamount,s.opening_balance as openingbalance,s.current_status as currentstatus,s.created_by as createdby,s.activation_date as activationdate,s.is_delete as isdelete,s.is_active as isactive,s.address_proof as addressproof,s.disconnection_reason as disconnectionreason,s.reconnection_reason as reconnectionreason,s.mso_id as msoid,s.area_id as areaid,s.street_id as streetid,s.updated_date as updateddate,s.operator_id as operatorid,s.casform_id as casformid,s.form_submission_date as formsubmissiondate,s.verification_status as verificationstatus,round(o.balance,2) as opbalance,s.user_name as username,s.password,s.is_lock as islock,s.islive_tv as islivetv, a.name AS areaname, st.name AS streetname, o.Operator_Name AS operatorname, i.proof_name AS prooftypename, adr.address_name AS addresstypename,s.balance as subbalance,coalesce(s.hybrid_id,0) as hybridid FROM subscriber_mst s JOIN area_mst a ON a.id = s.area_id JOIN  street_mst st ON st.id = s.street_id JOIN  operator o ON o.Operator_ID = s.operator_id JOIN id_proof_type_mst i ON i.id = s.id_proof_type_id JOIN address_proof_type_mst adr ON adr.id = s.address_proof_type_id WHERE  s.hybrid_id=:hybridid", resultSetMapping = "Mapping.GetSubscriberDetails")
@SqlResultSetMapping(name = "Mapping.GetSubscriberDetails", classes = {
		@ConstructorResult(targetClass = SubscriberMst.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "customerid", type = String.class),
				@ColumnResult(name = "customernamelast", type = String.class),
				@ColumnResult(name = "fathername", type = String.class),
				@ColumnResult(name = "dateofbirth", type = String.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "installaddress", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "landlineno", type = String.class),
				@ColumnResult(name = "photo", type = String.class),
				@ColumnResult(name = "idproof", type = String.class),
				@ColumnResult(name = "idprooftypeid", type = Integer.class),
				@ColumnResult(name = "addressprooftypeid", type = Integer.class),
				@ColumnResult(name = "connectiondate", type = String.class),
				@ColumnResult(name = "connectionamount", type = Double.class),
				@ColumnResult(name = "dueamount", type = Double.class),
				@ColumnResult(name = "employeeid", type = Integer.class),
				@ColumnResult(name = "disconnectiondate", type = String.class),
				@ColumnResult(name = "reconnectiondate", type = String.class),
				@ColumnResult(name = "reconnectionamount", type = Double.class),
				@ColumnResult(name = "openingbalance", type = Double.class),
				@ColumnResult(name = "currentstatus", type = Integer.class),
				@ColumnResult(name = "createdby", type = Integer.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "isdelete", type = Boolean.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "addressproof", type = String.class),
				@ColumnResult(name = "disconnectionreason", type = Integer.class),
				@ColumnResult(name = "reconnectionreason", type = Integer.class),
				@ColumnResult(name = "msoid", type = Integer.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "streetid", type = Integer.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "casformid", type = String.class),
				@ColumnResult(name = "formsubmissiondate", type = String.class),
				@ColumnResult(name = "verificationstatus", type = Integer.class),
				@ColumnResult(name = "opbalance", type = Double.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "islock", type = Boolean.class),
				@ColumnResult(name = "islivetv", type = Boolean.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "prooftypename", type = String.class),
				@ColumnResult(name = "addresstypename", type = String.class),
				@ColumnResult(name = "subbalance", type = BigDecimal.class),
				@ColumnResult(name = "hybridid", type = Long.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getRecurringSubscriberListByOperatorid", query = "SELECT sa.smartcard,sa.boxid,sa.is_recuring as isrecurring,sm.customer_name as customername, sm.address, sp.expiry_date as expirydate,sp.package_id as packageid,cm.cas_name as casname,pm.product_name as productname,0 as customeramount FROM subscriber_accounts AS sa JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard join cas_master cm on cm.id=sa.castype join package_master pm on pm.id=sp.package_id  WHERE sm.operator_id = :operatorid AND sa.status = 1 AND sp.expiry_date > NOW() ORDER BY  sa.sub_id", resultSetMapping = "Mapping.getRecurringList")
@NamedNativeQuery(name = "SubscriberMst.getRecurringSubscriberListByOperatoridAndSearchname", query = "select  sa.smartcard,sa.boxid,sa.is_recuring as isrecurring,sm.customer_name as customername, sm.address, sp.expiry_date as expirydate,sp.package_id as packageid,cm.cas_name as casname,pm.product_name as productname,0 as customeramount from subscriber_accounts as sa JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard join cas_master cm on cm.id=sa.castype join package_master pm on pm.id=sp.package_id  where  sm.operator_id=:operatorid and sa.status=1 and (sa.smartcard like :searchname or sa.boxid like :searchname  or sm.customer_name like :searchname) order by sa.sub_id", resultSetMapping = "Mapping.getRecurringList")
@NamedNativeQuery(name = "SubscriberMst.getRecurringSubscriberListByOperatoridAndIsrecuring", query = "SELECT sa.smartcard,sa.boxid,sa.is_recuring as isrecurring,sm.customer_name as customername, sm.address, sp.expiry_date as expirydate,sp.package_id as packageid,cm.cas_name as casname,pm.product_name as productname,0 as customeramount FROM subscriber_accounts AS sa JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard join cas_master cm on cm.id=sa.castype join package_master pm on pm.id=sp.package_id  WHERE sm.operator_id = :operatorid AND sa.status = 1 AND sp.expiry_date > NOW() and sa.is_recuring=:isrecuring ORDER BY  sa.sub_id", resultSetMapping = "Mapping.getRecurringList")
@NamedNativeQuery(name = "SubscriberMst.getRecurringSubscriberListByOperatoridSearchnameAndIsrecuring", query = "select  sa.smartcard,sa.boxid,sa.is_recuring as isrecurring,sm.customer_name as customername, sm.address, sp.expiry_date as expirydate,sp.package_id as packageid,cm.cas_name as casname,pm.product_name as productname,0 as customeramount from subscriber_accounts as sa JOIN subscriber_mst AS sm ON sm.id = sa.sub_id JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard join cas_master cm on cm.id=sa.castype join package_master pm on pm.id=sp.package_id  where  sm.operator_id=:operatorid and sa.status=1 and (sa.smartcard like :searchname or sa.boxid like :searchname  or sm.customer_name like :searchname) and sa.is_recuring=:isrecuring order by sa.sub_id", resultSetMapping = "Mapping.getRecurringList")
@SqlResultSetMapping(name = "Mapping.getRecurringList", classes = {
		@ConstructorResult(targetClass = RecurringSubscriberDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "isrecurring", type = Boolean.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customeramount", type = BigDecimal.class)

		}) })

//@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatorid", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,sp.expiry_date  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,pm.product_name as productname FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard join package_master pm on  pm.id=sp.package_id join packages p on p.order_id=pm.reference_id  WHERE sm.operator_id =:operatorid", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
//@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaId", query = " SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,sp.expiry_date  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,pm.product_name as productname from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard join package_master pm on  pm.id=sp.package_id join packages p on p.order_id=pm.reference_id where sm.operator_id= :operatorid and sm.area_id=:areaid", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
//@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,sp.expiry_date  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,pm.product_name as productname from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard join package_master pm on  pm.id=sp.package_id join packages p on p.order_id=pm.reference_id  where sm.operator_id=:operatorid and sm.area_id=:areaid  and st.id=:streetid", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberListByOpid", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,'' as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,op.operator_name as operatorname,coalesce(sm.hybrid_id,0) as hybid FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN area_mst am on am.id=sm.area_id join street_mst st on st.id=sm.street_id join operator op on op.operator_id=sm.operator_id join smartcard_allocation sl on sl.smartcard=sa.smartcard WHERE sm.operator_id  in :opid", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberListByOpidModel", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,'' as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,op.operator_name as operatorname,coalesce(sm.hybrid_id,0) as hybid FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN area_mst am on am.id=sm.area_id join street_mst st on st.id=sm.street_id join operator op on op.operator_id=sm.operator_id join smartcard_allocation sl on sl.smartcard=sa.smartcard WHERE sm.operator_id  in :opid and SUBSTRING(sl.box_id,5,3) = :model", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberListByOpidModelCotton", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,'' as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,op.operator_name as operatorname,coalesce(sm.hybrid_id,0) as hybid FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id JOIN area_mst am on am.id=sm.area_id join street_mst st on st.id=sm.street_id join operator op on op.operator_id=sm.operator_id join smartcard_allocation sl on sl.smartcard=sa.smartcard WHERE sm.operator_id  in :opid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton", resultSetMapping = "Mapping.getLcoChangeSubscriberList")
@SqlResultSetMapping(name = "Mapping.getLcoChangeSubscriberList", classes = {
		@ConstructorResult(targetClass = LcoChangeDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "cartonbox", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "hybid", type = Long.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatorid", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  WHERE sm.operator_id in :operatorid and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaId", query = " SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id where sm.operator_id in :operatorid and sm.area_id=:areaid and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  where sm.operator_id in :operatorid and sm.area_id=:areaid  and st.id=:streetid and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridRetailerid", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  join retailer_master rm on rm.operator_id=sm.operator_id WHERE sm.operator_id =:operatorid and rm.retailer_id=:retailerid and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdRetailerid", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id where sm.operator_id= :operatorid and rm.area_id in :areaid and rm.retailer_id=:retailerid and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetailerid", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id  where sm.operator_id=:operatorid and rm.area_id in :areaid  and st.id=:streetid and rm.retailer_id=:retailerid and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")

@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridRetaileridModel", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  join retailer_master rm on rm.operator_id=sm.operator_id WHERE sm.operator_id =:operatorid and rm.retailer_id=:retailerid and sm.area_id=rm.area_id and SUBSTRING(sl.box_id,5,3) = :model and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridRetaileridModelCartonbox", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  join retailer_master rm on rm.operator_id=sm.operator_id WHERE sm.operator_id =:operatorid and rm.retailer_id=:retailerid and sm.area_id=rm.area_id and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridModel", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid, CASE  WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  WHERE sm.operator_id in :operatorid and SUBSTRING(sl.box_id,5,3) = :model and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridModelCartonbox", query = "SELECT sm.id,am.name AS areaname,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status FROM subscriber_mst sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  WHERE sm.operator_id in :operatorid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModel", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id where sm.operator_id= :operatorid and rm.area_id in :areaid and rm.retailer_id=:retailerid and SUBSTRING(sl.box_id,5,3) = :model and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModelCarton", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id where sm.operator_id= :operatorid and rm.area_id in :areaid and rm.retailer_id=:retailerid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdModel", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id where sm.operator_id in :operatorid and sm.area_id=:areaid and SUBSTRING(sl.box_id,5,3) = :model and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdModelCarton", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id where sm.operator_id in :operatorid and sm.area_id=:areaid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModel", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id  where sm.operator_id=:operatorid and rm.area_id in :areaid  and st.id=:streetid and rm.retailer_id=:retailerid and SUBSTRING(sl.box_id,5,3) = :model and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModelCarton", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,coalesce(sa.activation_date,'-'),sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id join retailer_master rm on rm.operator_id=sm.operator_id  where sm.operator_id=:operatorid and rm.area_id in :areaid  and st.id=:streetid and rm.retailer_id=:retailerid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sm.area_id=rm.area_id and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModel", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  where sm.operator_id in :operatorid and sm.area_id=:areaid  and st.id=:streetid and SUBSTRING(sl.box_id,5,3) = :model and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModelCarton", query = "SELECT am.name AS areaname,sm.id,sm.customer_name as customername,st.name AS streetname, sa.smartcard, sa.boxid, sm.mobile_no as mobileno,coalesce(sp.expiry_date,'-')  as expirydate,sm.operator_id as operatorid,coalesce(sl.cottonbox,0) as cartonbox,'0' as operatorname,if(sa.reactivation_date is NULL,sa.activation_date,sa.reactivation_date) as activationdate,coalesce(pm.product_name,'-') as productname,coalesce(sm.hybrid_id,0) as hybid,CASE WHEN sp.expiry_date > NOW() THEN 'Active' WHEN sp.expiry_date < NOW() THEN 'Expired' ELSE 'New' END AS status from subscriber_mst  sm JOIN subscriber_accounts sa ON sm.id = sa.sub_id left JOIN smartcard_package sp ON sa.smartcard = sp.smartcard JOIN street_mst st ON sm.street_id = st.id JOIN area_mst am ON am.id = sm.area_id join smartcard_allocation sl on sl.smartcard=sa.smartcard left join package_master pm on  pm.id=sp.package_id left join packages p on p.order_id=pm.reference_id  where sm.operator_id in :operatorid and sm.area_id=:areaid  and st.id=:streetid and SUBSTRING(sl.box_id,5,3) = :model and sl.cottonbox in :carton and sa.isblock_box=false", resultSetMapping = "Mapping.getLcoAreaChangeSubscriberList")
@SqlResultSetMapping(name = "Mapping.getLcoAreaChangeSubscriberList", classes = {
		@ConstructorResult(targetClass = LcoChangeDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class), @ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "cartonbox", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "hybid", type = Long.class), @ColumnResult(name = "status", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getAreaChangeListByOperatorId", query = "SELECT sm.id,sa.smartcard AS smartcard,sm.customer_name as customername,coalesce(sm.father_name,'-') as fathername,am.name AS areaname,st.name AS streetname,sm.address,sm.mobile_no as mobileno,coalesce(sl.cottonbox,0) as cartonbox,coalesce(sm.hybrid_id,0) as hybid FROM subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN subscriber_accounts sa ON sm.id = sa.sub_id join smartcard_allocation sl on sl.operator_id=sm.operator_id and sa.smartcard=sl.smartcard WHERE sm.operator_id in :operatorid and sa.isblock_box=false", resultSetMapping = "Mapping.getAreaChangeSubscriberList")
@NamedNativeQuery(name = "SubscriberMst.getAreaChangeListByOperatorIdAreaid", query = "SELECT sm.id,sa.smartcard AS smartcard,sm.customer_name as customername,coalesce(sm.father_name,'-') as fathername,am.name AS areaname,st.name AS streetname,sm.address,sm.mobile_no as mobileno,coalesce(sl.cottonbox,0) as cartonbox,coalesce(sm.hybrid_id,0) as hybid FROM subscriber_mst sm JOIN area_mst am ON am.id = sm.area_id JOIN street_mst st ON st.id = sm.street_id JOIN subscriber_accounts sa ON sm.id = sa.sub_id join smartcard_allocation sl on sl.operator_id=sm.operator_id and sa.smartcard=sl.smartcard WHERE sm.operator_id = :operatorid and sm.area_id in :areaid and sa.isblock_box=false", resultSetMapping = "Mapping.getAreaChangeSubscriberList")
@SqlResultSetMapping(name = "Mapping.getAreaChangeSubscriberList", classes = {
		@ConstructorResult(targetClass = AreaChangeDTO.class, columns = {
				@ColumnResult(name = "id", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "fathername", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "streetname", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "cartonbox", type = String.class), @ColumnResult(name = "hybid", type = Long.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionActiveOrDeactiveReport", query = "select op.operator_name as operatorname,sa.smartcard,sa.expiry_date as expirydate,sa.boxid,sa.activation_date as activationdate,ca.cas_name as casname,sa.sub_id as subid,sm.customer_name as customername,pm.product_name as productname,pm.id as packageid from subscriber_accounts as sa  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  join packages as p on p.order_id=pm.reference_id join cas_master as ca on ca.id=sa.castype join smartcard_allocation as sall on sall.smartcard=sa.smartcard  join operator as op on op.operator_id=sall.operator_id where  sa.isblock_box=false and sa.status=:status", resultSetMapping = "Mapping.GetDashboardActiveReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllActiveOrDeactiveReport", query = "select op.operator_name as operatorname,sa.smartcard,sa.expiry_date as expirydate,sa.boxid,sa.activation_date as activationdate,ca.cas_name as casname,sa.sub_id as subid,sm.customer_name as customername,pm.product_name as productname,pm.id as packageid from subscriber_accounts as sa  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  join packages as p on p.order_id=pm.reference_id join cas_master as ca on ca.id=sa.castype join smartcard_allocation as sall on sall.smartcard=sa.smartcard and sall.castype=ca.id join operator as op on op.operator_id=sall.operator_id where  sa.isblock_box=false and sa.status=:status and ca.isactive=1", resultSetMapping = "Mapping.GetDashboardActiveReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardActiveReport", classes = {
		@ConstructorResult(targetClass = DashboardDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionNewReport", query = "select op.operator_name as operatorname,sa.smartcard,sa.boxid,sa.created_date as createddate,ca.cas_name as casname,sa.sub_id as subid,sm.customer_name as customername from subscriber_accounts as sa  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as ca on ca.id=sall.castype join operator as op on op.operator_id=sall.operator_id where  sa.status=0 ", resultSetMapping = "Mapping.GetDashboardNewReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllNewReport", query = "select op.operator_name as operatorname,sa.smartcard,sa.boxid,sa.created_date as createddate,ca.cas_name as casname,sa.sub_id as subid,sm.customer_name as customername from subscriber_accounts as sa  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as ca on ca.id=sall.castype join operator as op on op.operator_id=sall.operator_id where ca.isactive=1 and sa.status=0", resultSetMapping = "Mapping.GetDashboardNewReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardNewReport", classes = {
		@ConstructorResult(targetClass = DashboardNewDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionNotExpiryReport", query = "select op.operator_name as operatorname,pm.product_name as productname,sm.customer_name as customername,sa.sub_id as subid,sp.smartcard,sp.expiry_date as expirydate,sp.updated_date as updateddate,cm.cas_name as casname,pm.cas_product_id as casproductid,sa.boxid,coalesce(sa.activation_date,'-') as activationdate from smartcard_package as sp join package_master as pm on pm.id=sp.package_id  join subscriber_accounts as sa on sa.smartcard=sp.smartcard  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as cm on cm.id=sall.castype join operator as op on op.operator_id=sall.operator_id where sp.expiry_date>=now() and sa.status=1 ", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
//@NamedNativeQuery(name = "SubscriberMst.getDashboardAllNotExpiryReport", query = "select op.operator_name as operatorname,pm.product_name as productname,sm.customer_name as customername,sa.sub_id as subid,sp.smartcard,sp.expiry_date as expirydate,sp.updated_date as updateddate,cm.cas_name as casname,pm.cas_product_id as casproductid,sa.boxid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id  join subscriber_accounts as sa on sa.smartcard=sp.smartcard  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as cm on cm.id=sall.castype join operator as op on op.operator_id=sall.operator_id where sp.expiry_date>=now() and sa.status=1 and cm.isactive=1", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllNotExpiryReport", query = "select op.operator_name as operatorname,pm.product_name as productname,sm.customer_name as customername,sa.sub_id as subid,sph2.smartcard,sph2.expiry_date as expirydate,'-' as updateddate,cm.cas_name as casname,pm.cas_product_id as casproductid,sa.boxid,coalesce(sa.activation_date,'-') as activationdate from subscriber_accounts sa join subscriber_mst sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as cm on cm.id=sall.castype join operator as op on op.operator_id=sall.operator_id JOIN (SELECT id, smartcard, new_package_id, expiry_date FROM subscriber_package_history WHERE id = (SELECT MAX(id) FROM subscriber_package_history sph3 WHERE sph3.smartcard = subscriber_package_history.smartcard)) AS sph2 ON sph2.smartcard = sa.smartcard join package_master as pm on pm.id=sph2.new_package_id  where sph2.expiry_date>=now() and sa.status=1 and cm.isactive=1 and sa.isblock_box=0", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionExpiryReport", query = "select op.operator_name as operatorname,pm.product_name as productname,sm.customer_name as customername,sa.sub_id as subid,sp.smartcard,sp.expiry_date as expirydate,sp.updated_date as updateddate,cm.cas_name as casname,pm.cas_product_id as casproductid,sa.boxid,coalesce(sa.activation_date,'-') as activationdate from smartcard_package as sp join package_master as pm on pm.id=sp.package_id  join subscriber_accounts as sa on sa.smartcard=sp.smartcard  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as cm on cm.id=sall.castype join operator as op on op.operator_id=sall.operator_id where sp.expiry_date<now() and sa.status=1 ", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
//@NamedNativeQuery(name = "SubscriberMst.getDashboardAllExpiryReport", query = "select op.operator_name as operatorname,pm.product_name as productname,sm.customer_name as customername,sa.sub_id as subid,sp.smartcard,sp.expiry_date as expirydate,sp.updated_date as updateddate,cm.cas_name as casname,pm.cas_product_id as casproductid,sa.boxid from smartcard_package as sp join package_master as pm on pm.id=sp.package_id  join subscriber_accounts as sa on sa.smartcard=sp.smartcard  join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master as cm on cm.id=sall.castype join operator as op on op.operator_id=sall.operator_id where sp.expiry_date<now() and sa.status=1 and cm.isactive=1", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllExpiryReport", query = "SELECT op.operator_name AS operatorname,pm.product_name AS productname,sm.customer_name AS customername, sa.sub_id AS subid, sa.smartcard,sa.expiry_date AS expirydate,'-' AS updateddate,cm.cas_name AS casname,pm.cas_product_id AS casproductid, sa.boxid,coalesce(sa.activation_date,'-') as activationdate FROM  subscriber_accounts sa JOIN subscriber_mst sm ON sm.id = sa.sub_id JOIN smartcard_allocation sall ON sall.smartcard = sa.smartcard JOIN cas_master cm ON cm.id = sall.castype JOIN operator op ON op.operator_id = sall.operator_id JOIN (SELECT sph1.id,sph1.smartcard,sph1.expiry_date,sph1.new_package_id FROM subscriber_package_history sph1 JOIN (SELECT MAX(id) AS max_id, smartcard FROM  subscriber_package_history GROUP BY smartcard) sph_max ON sph_max.max_id = sph1.id) sph2 ON sph2.smartcard = sa.smartcard JOIN package_master pm ON pm.id = sph2.new_package_id WHERE sph2.expiry_date < NOW() AND sa.status = 1 AND cm.isactive = 1  AND sa.isblock_box = 0", resultSetMapping = "Mapping.GetDashboardNotExpiryReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardNotExpiryReport", classes = {
		@ConstructorResult(targetClass = DashboardNotExpiryDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionBlockReport", query = "select op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no mobileno,sa.smartcard,sa.updated_date as blockeddate,sa.sub_id as subid,sa.boxid,ca.cas_name as casname,sp.package_id as packageid,sp.expiry_date as expirydate,pm.product_name as productname,coalesce(sa.activation_date,'-') as activationdate from smartcard_package sp join subscriber_accounts sa on sa.smartcard=sp.smartcard join subscriber_mst sm on sm.id=sa.sub_id  join package_master pm on pm.id=sp.package_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master ca on ca.id=sall.castype join operator op on op.operator_id=sall.operator_id where sa.isblock_box=true", resultSetMapping = "Mapping.GetDashboardBlockReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllBlockReport", query = "select op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no mobileno,sa.smartcard,sa.updated_date as blockeddate,sa.sub_id as subid,sa.boxid,ca.cas_name as casname,sp.package_id as packageid,sp.expiry_date as expirydate,pm.product_name as productname,coalesce(sa.activation_date,'-') as activationdate from smartcard_package sp join subscriber_accounts sa on sa.smartcard=sp.smartcard join subscriber_mst sm on sm.id=sa.sub_id  join package_master pm on pm.id=sp.package_id join smartcard_allocation as sall on sall.smartcard=sa.smartcard join cas_master ca on ca.id=sall.castype join operator op on op.operator_id=sall.operator_id where sa.isblock_box=true and  ca.isactive=1", resultSetMapping = "Mapping.GetDashboardBlockReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardBlockReport", classes = {
		@ConstructorResult(targetClass = DashboardBlockDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "blockeddate", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class), @ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionMsoBoxReport", query = "SELECT case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox' else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox  FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.operator_id = 0 AND sal.is_allocated = 0", resultSetMapping = "Mapping.GetDashboardMsoReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllMsoBoxReport", query = "SELECT case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox'else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox  FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE sal.operator_id = 0 AND sal.is_allocated = 0 and cm.isactive=1", resultSetMapping = "Mapping.GetDashboardMsoReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllInventroyReport", query = "SELECT case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox'else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox  FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype WHERE cm.isactive=1", resultSetMapping = "Mapping.GetDashboardMsoReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionInventroyReport", query = "SELECT case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox'else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox  FROM smartcard_allocation sal JOIN cas_master cm ON cm.id = sal.castype", resultSetMapping = "Mapping.GetDashboardMsoReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardMsoReport", classes = {
		@ConstructorResult(targetClass = DashboardMsoDTO.class, columns = {
				@ColumnResult(name = "cottonboxdisplay", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionLcoBoxReport", query = "select case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox'else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,op.operator_name as operatorname from smartcard_allocation sal join cas_master cm on cm.id=sal.castype join operator op on op.operator_id=sal.operator_id where sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)", resultSetMapping = "Mapping.GetDashboardLcoReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllLcoBoxReport", query = "select case when sal.cottonbox is null then 'No cottonbox' when sal.cottonbox = '0' then 'No cottonbox'else sal.cottonbox end as cottonboxdisplay,sal.smartcard,sal.box_id as boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,op.operator_name as operatorname  from smartcard_allocation sal join cas_master cm on cm.id=sal.castype join operator op on op.operator_id=sal.operator_id where cm.isactive=1 and sal.operator_id!=0 and (sal.sub_id=0 or sal.sub_id is null)", resultSetMapping = "Mapping.GetDashboardLcoReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardLcoReport", classes = {
		@ConstructorResult(targetClass = DashboardLcoBoxDTO.class, columns = {
				@ColumnResult(name = "cottonboxdisplay", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getDashboardReceptionCustomerBoxReport", query = "select sa.smartcard,sa.boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no as mobileno  from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sal.operator_id where sa.status=0", resultSetMapping = "Mapping.GetDashboardCustomerReport")
@NamedNativeQuery(name = "SubscriberMst.getDashboardAllCustomerBoxReport", query = "select sa.smartcard,sa.boxid,cm.cas_name as casname,is_allocated as isallocated,if(is_allocated,'Allocated','Not Allocated') as statusdisplay,op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no as mobileno from smartcard_allocation sal join subscriber_accounts sa on sa.smartcard=sal.smartcard join cas_master cm on cm.id=sal.castype join subscriber_mst sm on sm.id=sa.sub_id join operator op on op.operator_id=sal.operator_id where sa.status=0 and cm.isactive=1", resultSetMapping = "Mapping.GetDashboardCustomerReport")
@SqlResultSetMapping(name = "Mapping.GetDashboardCustomerReport", classes = {
		@ConstructorResult(targetClass = DashboardCustomerBoxDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "isallocated", type = Boolean.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getBaseProductwiseSubscriberByOperatorid", query = "select distinct sp.package_id as packageid,pm.product_name as productname,round(pm.rate,2) as rate,count(distinct sa.sub_id) as subcount,GROUP_CONCAT(CONCAT(sm.customer_name, ' | ', sm.mobile_no, ' | ', sa.smartcard, ' | ', sa.boxid, ' | ', DATE_FORMAT(sp.created_date, '%d-%m-%Y %h:%m:%s'), ' | ', DATE_FORMAT(sp.expiry_date, '%d-%m-%Y %h:%m:%s') ) ORDER BY sm.customer_name SEPARATOR '\\n') AS subscriberdetails from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join smartcard_package sp on sp.smartcard=sa.smartcard join package_master pm on pm.id=sp.package_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master cm on cm.id=sal.castype where  cm.isactive=1 and sm.operator_id=:operatorid and pm.is_active=true and pm.is_delete=false group by sp.package_id order by sp.expiry_date,sm.customer_name asc", resultSetMapping = "Mapping.GetOpDashboardProductwiseReport")
@NamedNativeQuery(name = "SubscriberMst.getAddonProductwiseSubscriberByOperatorid", query = "select am.package_id as packageid,pm.product_name as productname,round(pm.rate,2) as rate,count(distinct sa.sub_id) as subcount,  COUNT(DISTINCT sa.sub_id) AS subscriber_count,GROUP_CONCAT(CONCAT(sm.customer_name, ' | ', sm.mobile_no, ' | ', sa.smartcard, ' | ', sa.boxid, ' | ', DATE_FORMAT(am.created_at, '%d-%m-%Y %h:%m:%s'), ' | ', DATE_FORMAT(am.expiry_date, '%d-%m-%Y %h:%m:%s')) ORDER BY sm.customer_name SEPARATOR '\\n' ) AS subscriberdetails   from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join addonpackage_mst am on am.smartcard=sa.smartcard join package_master pm on pm.id=am.package_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master cm on cm.id=sal.castype where  cm.isactive=1 and sm.operator_id=:operatorid and pm.is_active=true and pm.is_delete=false group by pm.id order by am.expiry_date,sm.customer_name asc", resultSetMapping = "Mapping.GetOpDashboardProductwiseReport")
@NamedNativeQuery(name = "SubscriberMst.getAlacarteProductwiseSubscriberByOperatorid", query = "select distinct al.channel_id as packageid,c.channel_name as productname,round(inr_amt,2) as rate,  COUNT(DISTINCT sa.sub_id) AS subcount,  GROUP_CONCAT(CONCAT(sm.customer_name, ' | ', sm.mobile_no, ' | ', sa.smartcard, ' | ', sa.boxid, ' | ', DATE_FORMAT(al.created_at, '%d-%m-%Y %h:%m:%s'), ' | ', DATE_FORMAT(al.expiry_date, '%d-%m-%Y %h:%m:%s') )  ORDER BY sm.customer_name SEPARATOR '\\n' ) AS subscriberdetails  from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join alacarte al on al.smartcard=sa.smartcard join channel c on c.channel_id=al.channel_id join smartcard_allocation sal on sal.smartcard=sa.smartcard join cas_master cm on cm.id=sal.castype where cm.isactive=1 and sm.operator_id=:operatorid group by c.channel_id order by al.expiry_date,sm.customer_name asc", resultSetMapping = "Mapping.GetOpDashboardProductwiseReport")
@SqlResultSetMapping(name = "Mapping.GetOpDashboardProductwiseReport", classes = {
		@ConstructorResult(targetClass = OpDashboardProductWiseDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "rate", type = BigDecimal.class),
				@ColumnResult(name = "subcount", type = Integer.class),
				@ColumnResult(name = "subscriberdetails", type = String.class),

		}) })

@NamedNativeQuery(name = "SubscriberMst.getTotalSmartcardReportReception", query = "SELECT CASE WHEN status = 0 THEN 'New' WHEN status = 2 THEN CASE WHEN sa.isblock_box = TRUE THEN 'Blocked' WHEN sp.expiry_date < NOW() THEN 'Deactive' ELSE 'Active' END WHEN status = 1 THEN  CASE WHEN sa.suspend_status = 1 THEN 'Suspend' WHEN sp.expiry_date > NOW() THEN 'Active' ELSE 'Expired' END ELSE 'Undefine' END AS status,sm.casform_id AS casformid,sm.email AS email, sm.landline_number AS landline, IF(sm.install_address IS NULL, sm.address, sm.install_address) AS installaddress, sm.user_name as username,sm.password,IF(sm.is_lock = 0, 'Disable', 'Enable') AS lockstatus, sa.sub_id AS subid, sa.created_date AS createddate,coalesce(pm.product_name,'-') AS productname,sm.customer_name AS customername,sm.mobile_no AS mobileno,sa.boxid AS boxid,sm.address AS address,sa.smartcard AS smartcard,coalesce(sal.chip_id,'NO CHIPID') as chipid,op.operator_name as operatorname,cm.cas_name as casname FROM    subscriber_mst AS sm JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id left JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard JOIN cas_master AS cm ON cm.id = (SELECT castype FROM smartcard_allocation WHERE smartcard = sa.smartcard) LEFT JOIN package_master AS pm ON pm.id = sp.package_id LEFT JOIN smartcard_allocation AS sal ON sal.smartcard = sa.smartcard join operator op on op.operator_id=sal.operator_id", resultSetMapping = "Mapping.GetTotalSmartcardReport")
//@NamedNativeQuery(name = "SubscriberMst.getTotalSmartcardReportAll", query = "SELECT CASE WHEN status = 0 THEN 'New' WHEN status = 2 THEN CASE WHEN sa.isblock_box = TRUE THEN 'Blocked' WHEN sp.expiry_date < NOW() THEN 'Deactive' ELSE 'Active' END WHEN status = 1 THEN  CASE WHEN sa.suspend_status = 1 THEN 'Suspend' WHEN sp.expiry_date > NOW() THEN 'Active'ELSE 'Expired' END ELSE 'Undefine' END AS status,sm.casform_id AS casformid,sm.email AS email, sm.landline_number AS landline, IF(sm.install_address IS NULL, sm.address, sm.install_address) AS installaddress, sm.user_name as username,sm.password,IF(sm.is_lock = 0, 'Disable', 'Enable') AS lockstatus, sa.sub_id AS subid, sa.created_date AS createddate,coalesce(pm.product_name,'-') AS productname,sm.customer_name AS customername,sm.mobile_no AS mobileno,sa.boxid AS boxid,sm.address AS address,sa.smartcard AS smartcard,coalesce(sal.chip_id,'NO CHIPID') as chipid,op.operator_name as operatorname FROM    subscriber_mst AS sm JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id left JOIN smartcard_package AS sp ON sp.smartcard = sa.smartcard JOIN cas_master AS cm ON cm.id = (SELECT castype FROM smartcard_allocation WHERE smartcard = sa.smartcard)LEFT JOIN package_master AS pm ON pm.id = sp.package_id LEFT JOIN smartcard_allocation AS sal ON sal.smartcard = sa.smartcard join operator op on op.operator_id=sal.operator_id where cm.isactive=1", resultSetMapping = "Mapping.GetTotalSmartcardReport")
@NamedNativeQuery(name = "SubscriberMst.getTotalSmartcardReportAll", query = "SELECT CASE WHEN status = 0 THEN 'New' WHEN status = 2 THEN CASE WHEN sa.isblock_box = TRUE THEN 'Blocked' WHEN maxsp.expiry_date < NOW() THEN 'Deactive' ELSE 'Active' END WHEN status = 1 THEN  CASE WHEN sa.suspend_status = 1 THEN 'Suspend' WHEN maxsp.expiry_date > NOW() THEN 'Active'ELSE 'Expired' END ELSE 'Undefine' END AS status,sm.casform_id AS casformid,sm.email AS email, sm.landline_number AS landline, IF(sm.install_address IS NULL, sm.address, sm.install_address) AS installaddress, sm.user_name as username,sm.password,IF(sm.is_lock = 0, 'Disable', 'Enable') AS lockstatus, sa.sub_id AS subid, sa.created_date AS createddate,coalesce(pm.product_name,'-') AS productname,sm.customer_name AS customername,sm.mobile_no AS mobileno,sa.boxid AS boxid,sm.address AS address,sa.smartcard AS smartcard,coalesce(sal.chip_id,'NO CHIPID') as chipid,op.operator_name as operatorname,cm.cas_name as casname FROM    subscriber_mst AS sm JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id left JOIN cas_master AS cm ON cm.id = (SELECT castype FROM smartcard_allocation WHERE smartcard = sa.smartcard) LEFT JOIN smartcard_allocation AS sal ON sal.smartcard = sa.smartcard join operator op on op.operator_id=sal.operator_id join(SELECT smartcard, MAX(id) as maxid,new_package_id,expiry_date FROM subscriber_package_history GROUP BY smartcard) as maxsp on sa.smartcard=maxsp.smartcard left join subscriber_package_history sph on sph.smartcard=maxsp.smartcard and sph.id=maxsp.maxid join package_master pm on pm.id=maxsp.new_package_id  where cm.isactive=1 union SELECT 'NEW' AS status,sm.casform_id AS casformid,sm.email AS email, sm.landline_number AS landline, IF(sm.install_address IS NULL, sm.address, sm.install_address) AS installaddress, sm.user_name as username,sm.password,IF(sm.is_lock = 0, 'Disable', 'Enable') AS lockstatus, sa.sub_id AS subid, sa.created_date AS createddate,'-' AS productname,sm.customer_name AS customername,sm.mobile_no AS mobileno,sa.boxid AS boxid,sm.address AS address,sa.smartcard AS smartcard,coalesce(sal.chip_id,'NO CHIPID') as chipid,op.operator_name as operatorname,cm.cas_name as casname FROM    subscriber_mst AS sm JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id join cas_master cm on cm.id= (SELECT castype FROM smartcard_allocation WHERE smartcard = sa.smartcard) LEFT JOIN smartcard_allocation AS sal ON sal.smartcard = sa.smartcard join operator op on op.operator_id=sal.operator_id where sa.status=0 and cm.isactive=1", resultSetMapping = "Mapping.GetTotalSmartcardReport")

@SqlResultSetMapping(name = "Mapping.GetTotalSmartcardReport", classes = {
		@ConstructorResult(targetClass = TotalReportDTO.class, columns = {
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "casformid", type = String.class),
				@ColumnResult(name = "email", type = String.class),
				@ColumnResult(name = "landline", type = String.class),
				@ColumnResult(name = "installaddress", type = String.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "lockstatus", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "chipid", type = String.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "casname", type = String.class)

		}) })

//@NamedNativeQuery(name = "SubscriberMst.getAllPairedBoxReport", query = "select sm.address as address,sa.smartcard as smartcard,sa.boxid as boxid,sa.created_date as createddate,sa.sub_id as subid,sm.customer_name as customername,sm.operator_id as operatorid,cm.cas_name as casname from subscriber_mst sm  join subscriber_accounts as sa on sa.sub_id=sm.id join smartcard_allocation as sal on sal.smartcard=sa.smartcard  join cas_master as cm on cm.id=sal.castype  where  isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetPaireddReport")
@NamedNativeQuery(name = "SubscriberMst.getAllPairedBoxReport", query = "select sm.address as address,sa.smartcard as smartcard,sa.boxid as boxid,sa.created_date as createddate,sa.sub_id as subid,sm.customer_name as customername,sm.operator_id as operatorid,cm.cas_name as casname from subscriber_mst sm  join subscriber_accounts as sa on sa.sub_id=sm.id join smartcard_allocation as sal on sal.smartcard=sa.smartcard  join cas_master as cm on cm.id=sal.castype where  isblock_box=0 and cm.isactive=1  AND EXISTS (SELECT 1 FROM subscriber_package_history sp WHERE sp.smartcard = sa.smartcard)  union all select sm.address as address,sa.smartcard as smartcard,sa.boxid as boxid,sa.created_date as createddate,sa.sub_id as subid,sm.customer_name as customername,sm.operator_id as operatorid,cm.cas_name as casname from subscriber_mst sm  join subscriber_accounts as sa on sa.sub_id=sm.id join smartcard_allocation as sal on sal.smartcard=sa.smartcard  join cas_master as cm on cm.id=sal.castype where sa.status=0 and isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetPaireddReport")
@SqlResultSetMapping(name = "Mapping.GetPaireddReport", classes = {
		@ConstructorResult(targetClass = PairedBoxReportDTO.class, columns = {
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class), }) })

//@NamedNativeQuery(name = "SubscriberMst.getAllBlockReport", query = "select op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,sa.updated_date as blockeddate,sa.sub_id as subid,sa.boxid,ca.cas_name as casname,sp.package_id as packageid,sp.expiry_date as expirydate,pm.product_name as productname from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id  join smartcard_package sp on sp.smartcard=sa.smartcard join smartcard_allocation as sal on sal.smartcard=sa.smartcard join cas_master ca on ca.id=sal.castype join package_master pm on pm.id=sp.package_id join operator as op on op.operator_id=sal.operator_id where sa.isblock_box=true and  ca.isactive=1", resultSetMapping = "Mapping.GetBlockReport")
@NamedNativeQuery(name = "SubscriberMst.getAllBlockReport", query = "select op.operator_name as operatorname,sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,sa.updated_date as blockeddate,sa.sub_id as subid,sa.boxid,ca.cas_name as casname,sp.package_id as packageid,sp.expiry_date as expirydate,pm.product_name as productname from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id  join smartcard_package sp on sp.smartcard=sa.smartcard join smartcard_allocation as sal on sal.smartcard=sa.smartcard join cas_master ca on ca.id=sal.castype join package_master pm on pm.id=sp.package_id join operator as op on op.operator_id=sal.operator_id JOIN (SELECT smartcard, expiry_date, new_package_id  FROM subscriber_package_history  WHERE (smartcard, id) IN (SELECT smartcard, MAX(id) FROM subscriber_package_history GROUP BY smartcard)) AS spp ON spp.smartcard = sa.smartcard  where sa.isblock_box=true and  ca.isactive=1", resultSetMapping = "Mapping.GetBlockReport")
@SqlResultSetMapping(name = "Mapping.GetBlockReport", classes = {
		@ConstructorResult(targetClass = BlockReportDTO.class, columns = {
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "blockeddate", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class), @ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "productname", type = String.class) }) })

@NamedNativeQuery(name = "SubscriberMst.getSuspendReportReception", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)<=:date and issuspend=1 ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
//@NamedNativeQuery(name = "SubscriberMst.getSuspendReportAll", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)<=:date and issuspend=1 and ca.isactive=1 ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")

@NamedNativeQuery(name = "SubscriberMst.getSuspendReportAll", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from  smartcard_suspend ss  join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype join smartcard_package sp on sp.smartcard=ss.smartcard  join(select smartcard,max(id) as maxid from smartcard_suspend where date(created_date)<=:date group by smartcard) as latest_suspend on ss.smartcard=latest_suspend.smartcard and ss.id=latest_suspend.maxid  where  date(ss.created_date)<=:date and issuspend=1 and ca.isactive=1 and ss.smartcard in(select smartcard from subscriber_package_history group by smartcard) ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportReceptionFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and issuspend=1  ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
//@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportAllFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and issuspend=1 and ca.isactive=1  ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportAllFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype join(select smartcard,max(id) as maxid from smartcard_suspend where date(created_date)>=:fromdate and date(created_date)<=:todate group by smartcard) as latest_suspend on ss.smartcard=latest_suspend.smartcard and ss.id=latest_suspend.maxid  where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and issuspend=1 and ca.isactive=1 and ss.smartcard in(select smartcard from subscriber_package_history group by smartcard)  ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")

@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportReceptionSmartcardFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and issuspend=1 and ss.smartcard=:smartcard ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
//@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportAllSmartcardFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and issuspend=1 and ss.smartcard=:smartcard and ca.isactive=1 ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")
@NamedNativeQuery(name = "SubscriberMst.getSuspendHisReportAllSmartcardFromdateTodate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype join (select smartcard,max(id) as maxid from smartcard_suspend where date(created_date)>=:fromdate and date(created_date)<=:todate group by smartcard) as latest_suspend on ss.smartcard=latest_suspend.smartcard and ss.id=latest_suspend.maxid   where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and ss.smartcard=:smartcard and ca.isactive=1 and ss.smartcard in(select smartcard from subscriber_package_history group by smartcard) ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")

@NamedNativeQuery(name = "SubscriberMst.getSuspendHistoryReportFrAndToDate", query = "select ss.issuspend,ss.id,ss.smartcard,if(ss.issuspend is true,ss.remaining_days,0) as remainingdays,DATEDIFF(if(ss.updated_date is null,now(),ss.updated_date),ss.created_date) as dayssuspend,if(ss.issuspend is true,'Suspend','Resumed') as status,ss.created_date as createddate,if(ss.updated_date is null,'-',ss.updated_date) as updateddate,DATE(DATE_ADD(ss.created_date,INTERVAL ss.remaining_days DAY)) as oldexpirydate,if(ss.issuspend is true,DATE(sp.expiry_date),DATE(DATE_ADD(ss.updated_date,INTERVAL ss.remaining_days DAY))) as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_package sp join smartcard_suspend ss on ss.smartcard=sp.smartcard join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype join(select smartcard,max(id) as maxid from smartcard_suspend where date(created_date)>=:fromdate and date(created_date)<=:todate group by smartcard) as latest_suspend on ss.smartcard=latest_suspend.smartcard and ss.id=latest_suspend.maxid  where  date(ss.created_date)>=:fromdate and date(ss.created_date)<=:todate and ca.isactive=1 and ss.smartcard in(select smartcard from subscriber_package_history group by smartcard)  ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendReport")

@SqlResultSetMapping(name = "Mapping.GetSuspendReport", classes = {
		@ConstructorResult(targetClass = SuspendReportDTO.class, columns = {
				@ColumnResult(name = "issuspend", type = Boolean.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "remainingdays", type = Integer.class),
				@ColumnResult(name = "dayssuspend", type = Integer.class),
				@ColumnResult(name = "status", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "updateddate", type = String.class),
				@ColumnResult(name = "oldexpirydate", type = String.class),
				@ColumnResult(name = "newexpirydate", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getCurrentPackByOpidPackid", query = "select sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,sa.boxid,DATE_FORMAT(sp.created_date, '%d-%m-%Y %H:%m:%s') as createddate,DATE_FORMAT(sp.expiry_date, '%d-%m-%Y %H:%m:%s') as expirydate from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join smartcard_package sp on sp.smartcard=sa.smartcard where  sm.operator_id =:operatorid and sp.package_id=:packid  ORDER BY sp.expiry_date,sm.customer_name ASC", resultSetMapping = "Mapping.GetCurrentPackDetails")
@NamedNativeQuery(name = "SubscriberMst.getCurrentAddonPackByOpidPackid", query = "select sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,sa.boxid, DATE_FORMAT(am.created_at, '%d-%m-%Y %H:%m:%s') as createddate ,DATE_FORMAT(am.expiry_date, '%d-%m-%Y %h:%m:%s') as expirydate from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join addonpackage_mst am on am.smartcard=sa.smartcard where   sm.operator_id =:operatorid and am.package_id=:packid  ORDER BY am.expiry_date,sm.customer_name ASC", resultSetMapping = "Mapping.GetCurrentPackDetails")
@NamedNativeQuery(name = "SubscriberMst.getCurrentAlacartePackByOpidPackid", query = "select sm.customer_name as customername,sm.mobile_no as mobileno,sa.smartcard,sa.boxid,DATE_FORMAT(al.created_at, '%d-%m-%Y %H:%m:%s') as createddate ,DATE_FORMAT(al.expiry_date, '%d-%m-%Y %h:%m:%s') as expirydate from subscriber_mst sm join subscriber_accounts sa on sa.sub_id=sm.id join alacarte al on al.smartcard=sa.smartcard where sm.operator_id = :operatorid and al.channel_id=:packid  ORDER BY al.expiry_date,sm.customer_name ASC", resultSetMapping = "Mapping.GetCurrentPackDetails")
@SqlResultSetMapping(name = "Mapping.GetCurrentPackDetails", classes = {
		@ConstructorResult(targetClass = SubscriberCurrentPackDTO.class, columns = {
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "expirydate", type = String.class) }) })

//@NamedNativeQuery(name = "SubscriberMst.getSubscriberidByOperatorid", query = "select customer_name as customername,id from subscriber_mst where is_delete=false and operator_id=:operatorid order by customer_name", resultSetMapping = "Mapping.GetSubscriberId")
//@NamedNativeQuery(name = "SubscriberMst.getSubscriberidByOperatoridExceptsubid", query = "select customer_name as customername,id from subscriber_mst where is_delete=false and operator_id=:operatorid and id not in (:subid) order by customer_name", resultSetMapping = "Mapping.GetSubscriberId")
//@SqlResultSetMapping(name = "Mapping.GetSubscriberId", classes = {
//		@ConstructorResult(targetClass = SubscriberMst.class, columns = {
//				@ColumnResult(name = "customername", type = String.class),
//				@ColumnResult(name = "id", type = Integer.class),
//
//		}) })

@NamedNativeQuery(name = "SubscriberMst.getSublcoSubList", query = "select sm.customer_name as customername,amt.name as area,COALESCE(sm.mobile_no, '0') AS mobileno,coalesce(sm.user_name,'-') as username, coalesce(sm.password,'-') as password,CAST(COALESCE(sm.hybrid_id, 0) AS CHAR) AS hybridid,'' as services  from subscriber_mst sm join area_mst amt on amt.id=sm.area_id  join operator op on op.operator_id=sm.operator_id where sm.is_delete=false and sm.area_id in :areaid and sm.hybrid_id!=0 order by connection_date desc", resultSetMapping = "Mapping.GetSublcosublist")
@SqlResultSetMapping(name = "Mapping.GetSublcosublist", classes = {
		@ConstructorResult(targetClass = UserData.class, columns = {
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "area", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "hybridid", type = Long.class),
				@ColumnResult(name = "services", type = String.class)

		}) })

@NamedNativeQuery(name = "SubscriberMst.getSubscriberidByOperatorid", query = "select customer_name as customername,id from subscriber_mst where is_delete=false and operator_id=:operatorid order by customer_name", resultSetMapping = "Mapping.GetDataforSubscriber")
@NamedNativeQuery(name = "SubscriberMst.getSubscriberidByOperatoridExceptsubid", query = "select customer_name as customername,id from subscriber_mst where is_delete=false and operator_id=:operatorid and id not in (:subid) order by customer_name", resultSetMapping = "Mapping.GetDataforSubscriber")
@SqlResultSetMapping(name = "Mapping.GetDataforSubscriber", classes = {
		@ConstructorResult(targetClass = SubscriberNameDTO.class, columns = {
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "id", type = Integer.class),

		}) })

@NamedNativeQuery(name = "SubscriberMst.getAllLcowiseMonthwiseActiveCount", query = "SELECT E.operator_id as operatorid, E.operator_name as operatorname, E.contact_number1 as mobileno, :month AS monthname,  COUNT(DISTINCT CASE WHEN date(L.log_date) <=:fromdate AND L.service_type = 1  THEN A.smartcard END) AS opencount,   COUNT(DISTINCT CASE WHEN date(L.log_date) <= :todate AND L.service_type = 1  THEN A.smartcard END) AS closecount FROM subscriber_accounts A JOIN subscriber_mst B ON B.id = A.sub_id JOIN smartcard_package C ON C.smartcard = A.smartcard JOIN package_master D ON D.id = C.package_id JOIN operator E ON E.operator_id = B.operator_id JOIN (SELECT smartcard, service_type, log_date FROM (SELECT smartcard,service_type,log_date,ROW_NUMBER() OVER (PARTITION BY smartcard ORDER BY log_date DESC) rn FROM (SELECT smartcard, service_type, log_date FROM activation_log WHERE date(log_date) <=:todate UNION ALL SELECT smartcard, service_type, log_date FROM deactivation_log WHERE log_date <=:todate) t) x WHERE rn = 1) L ON L.smartcard = A.smartcard WHERE A.isblock_box = FALSE AND B.operator_id = :operatorid GROUP BY  E.operator_id,E.operator_name, E.contact_number1", resultSetMapping = "Mapping.LcoWiseActiveCount")
@NamedNativeQuery(name = "SubscriberMst.getLcowiseMonthwiseActiveCount", query = "SELECT E.operator_id as operatorid, E.operator_name as operatorname, E.contact_number1 as mobileno,:month AS monthname,  COUNT(DISTINCT CASE WHEN date(L.log_date) <=:fromdate AND L.service_type = 1  THEN A.smartcard END) AS opencount,   COUNT(DISTINCT CASE WHEN date(L.log_date) <= :todate AND L.service_type = 1  THEN A.smartcard END) AS closecount FROM subscriber_accounts A JOIN subscriber_mst B ON B.id = A.sub_id JOIN smartcard_package C ON C.smartcard = A.smartcard JOIN package_master D ON D.id = C.package_id JOIN operator E ON E.operator_id = B.operator_id join smartcard_allocation sa on sa.smartcard=A.smartcard join cas_master cm on cm.id=sa.castype JOIN (SELECT smartcard, service_type, log_date FROM (SELECT smartcard,service_type,log_date,ROW_NUMBER() OVER (PARTITION BY smartcard ORDER BY log_date DESC) rn FROM (SELECT smartcard, service_type, log_date FROM activation_log WHERE date(log_date) <=:todate UNION ALL SELECT smartcard, service_type, log_date FROM deactivation_log WHERE log_date <=:todate) t) x WHERE rn = 1) L ON L.smartcard = A.smartcard WHERE A.isblock_box = FALSE and cm.isactive=1 AND B.operator_id = :operatorid GROUP BY  E.operator_id,E.operator_name, E.contact_number1", resultSetMapping = "Mapping.LcoWiseActiveCount")
@SqlResultSetMapping(name = "Mapping.LcoWiseActiveCount", classes = {
		@ConstructorResult(targetClass = MonthwiseLcoActivationCountDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "monthname", type = String.class),
				@ColumnResult(name = "opencount", type = Integer.class),
				@ColumnResult(name = "closecount", type = Integer.class)

		}) })

//@NamedNativeQuery(name = "SubscriberMst.getSuspendReportReceptionFromdateTodate", query = "select ss.smartcard,ss.created_date as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_suspend ss join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where  issuspend=true and date(ss.created_date) between :fromdate and :todate group by smartcard ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendDatewiseReport")
//@NamedNativeQuery(name = "SubscriberMst.getSuspendReportAllFromdateTodate", query = "select ss.smartcard,ss.created_date as newexpirydate,ss.sub_id as subid,ca.cas_name as casname,sm.customer_name as customername,sm.mobile_no as mobileno,pm.product_name as productname,sa.boxid,ss.package_id as packageid from smartcard_suspend ss join subscriber_mst sm on sm.id=ss.sub_id join subscriber_accounts sa on sa.smartcard=ss.smartcard join package_master pm on pm.id=ss.package_id join cas_master ca on ca.id=ss.castype where   issuspend=true and date(ss.created_date) between :fromdate and :todate and ca.isactive=1 group by smartcard ORDER BY ss.created_date", resultSetMapping = "Mapping.GetSuspendDatewiseReport")
//@SqlResultSetMapping(name = "Mapping.GetSuspendDatewiseReport", classes = {
//		@ConstructorResult(targetClass = SuspendReportDTO.class, columns = {
//				@ColumnResult(name = "smartcard", type = String.class),
//				@ColumnResult(name = "newexpirydate", type = String.class),
//				@ColumnResult(name = "subid", type = Integer.class),
//				@ColumnResult(name = "casname", type = String.class),
//				@ColumnResult(name = "customername", type = String.class),
//				@ColumnResult(name = "mobileno", type = String.class),
//				@ColumnResult(name = "productname", type = String.class),
//				@ColumnResult(name = "boxid", type = String.class),
//				@ColumnResult(name = "packageid", type = Integer.class),
//
//		}) })

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "subscriber_mst")
public class SubscriberMst {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "customer_name")
	private String customername;
	@Column(name = "customer_id")
	private String customerid;
	@Column(name = "customer_name_l")
	private String customernamelast;
	@Column(name = "father_name")
	private String fathername;
	@Column(name = "date_of_birth")
	private String dateofbirth;
	private String email;
	private String address;
	@Lob
	@Column(name = "install_address")
	private String installaddress;
	@Column(name = "mobile_no")
	private String mobileno;
	@Column(name = "landline_number")
	private String landlineno;
	private String photo;
	@Column(name = "id_proof")
	private String idproof;
	@Column(name = "id_proof_type_id")
	private int idprooftypeid = 0;
	@Column(name = "address_proof_type_id")
	private int addressprooftypeid = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "connection_date")
	private String connectiondate;
	@Column(name = "connection_amount")
	private double connectionamount = 0.00;
	@Column(name = "due_amount")
	private double dueamount = 0.00;
	@Column(name = "employee_id")
	private int employeeid = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "disconnection_date")
	private String disconnectiondate;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "reconnection_date")
	private String reconnectiondate;
	@Column(name = "reconnection_amount")
	private double reconnectionamount = 0.00;
	@Column(name = "opening_balance")
	private double openingbalance = 0.00;
	@Column(name = "current_status")
	private int currentstatus = 0;
	@Column(name = "created_by")
	private int createdby = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "activation_date")
	private String activationdate;
	@Column(name = "is_delete")
	private boolean isdelete = false;
	@Column(name = "is_active")
	private boolean isactive = true;
	@Column(name = "address_proof")
	private String addressproof;
	@Column(name = "disconnection_reason")
	private int disconnectionreason = 0;
	@Column(name = "reconnection_reason")
	private int reconnectionreason = 0;
	@Column(name = "mso_id")
	private int msoid = 0;
	private String smartcard;
	@Column(name = "area_id")
	private int areaid = 0;
	@Column(name = "street_id")
	private int streetid = 0;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "updated_date")
	private String updateddate;
	@Column(name = "operator_id")
	private int operatorid = 0;
	@Column(name = "casform_id")
	private String casformid;
	@JsonFormat(pattern = "yyyy:MM:dd")
	@Column(name = "form_submission_date")
	private String formsubmissiondate;
	@Column(name = "verification_status")
	private int verificationstatus = 0;
	private double balance = 0.00;
	@Column(name = "user_name")
	private String username;
	private String password;
	@Column(name = "is_lock")
	private boolean islock = false;
	@Column(name = "islive_tv")
	private boolean islivetv = false;

	@Column(name = "hybrid_id")
	private Long hybridid = 0l;

	@Transient
	private String vstatus_display;
	@Transient
	private String areaname;
	@Transient
	private String streetname;
	@Transient
	private String operatorname;
	@Transient
	private String groupid;
	@Transient
	private int pincode;
	@Transient
	private String boxid;
	@Transient
	private String prooftypename;
	@Transient
	private String addresstypename;
	@Transient
	private String expirydate;
	@Transient
	private String operatorcontact;
	@Transient
	private String role;
	@Transient
	private double opbalance;
	@Transient
	private boolean isinsert;
	@Transient
	private BigDecimal subbalance;
	@Transient
	private String productname;
	
	@Column(name = "number_of_device")
	private int numberofdevice;
	private boolean islive;
	private boolean isvod;
	private boolean status;
	@JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
	@Column(name = "status_updated_time")
	private String statusupdatedtime; 
	private int pin;

	public SubscriberMst(String casformid, String customername, String customernamelast, String fathername,
			String dateofbirth, int areaid, int streetid, String address, String mobileno, String idproof,
			int idprooftypeid, int addressprooftypeid, String connectiondate, double openingbalance, int currentstatus,
			boolean isdelete, boolean isactive, String addressproof, String installaddress, String landlineno,
			String email, int operatorid, String formsubmissiondate, double balance, boolean islock,int numberofdevice

	) {
		super();

		this.customername = customername;
		this.customernamelast = customernamelast;
		this.fathername = fathername;
		this.dateofbirth = dateofbirth;
		this.email = email;
		this.address = address;
		this.installaddress = installaddress;
		this.mobileno = mobileno;
		this.landlineno = landlineno;
		this.idproof = idproof;
		this.idprooftypeid = idprooftypeid;
		this.addressprooftypeid = addressprooftypeid;
		this.connectiondate = connectiondate;
		this.openingbalance = openingbalance;
		this.currentstatus = currentstatus;
		this.isdelete = isdelete;
		this.isactive = isactive;
		this.addressproof = addressproof;
		this.areaid = areaid;
		this.streetid = streetid;
		this.operatorid = operatorid;
		this.casformid = casformid;
		this.formsubmissiondate = formsubmissiondate;
		this.balance = balance;
		this.islock = islock;
		this.numberofdevice=numberofdevice;
	}

	public SubscriberMst(int id, double balance, String customername, String username, String password, boolean islock,
			int areaid, String vstatus_display, int verificationstatus, int operatorid, int streetid, String email,
			String address, String mobileno, int employeeid, String streetname, String operatorname, String areaname) {
		super();
		this.id = id;
		this.customername = customername;
		this.email = email;
		this.mobileno = mobileno;
		this.employeeid = employeeid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.operatorid = operatorid;
		this.verificationstatus = verificationstatus;
		this.balance = balance;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.vstatus_display = vstatus_display;
		this.areaname = areaname;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.address = address;
	}

	public SubscriberMst(int id, double balance, String smartcard, String customername, String username,
			String password, boolean islock, int areaid, String vstatus_display, int verificationstatus, int operatorid,
			int streetid, String email, String address, String mobileno, int employeeid, String streetname,
			String operatorname, String areaname) {
		super();
		this.id = id;
		this.customername = customername;
		this.smartcard = smartcard;
		this.email = email;
		this.mobileno = mobileno;
		this.employeeid = employeeid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.operatorid = operatorid;
		this.verificationstatus = verificationstatus;
		this.balance = balance;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.vstatus_display = vstatus_display;
		this.areaname = areaname;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.address = address;

	}

	public SubscriberMst(int id, double balance, String smartcard, String customername, String username,
			String password, boolean islock, int areaid, String vstatus_display, int verificationstatus, int operatorid,
			int streetid, String email, String address, String mobileno, int employeeid, String streetname,
			String operatorname, String areaname, String productname) {
		super();
		this.id = id;
		this.customername = customername;
		this.smartcard = smartcard;
		this.email = email;
		this.mobileno = mobileno;
		this.employeeid = employeeid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.operatorid = operatorid;
		this.verificationstatus = verificationstatus;
		this.balance = balance;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.vstatus_display = vstatus_display;
		this.areaname = areaname;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.address = address;
		this.productname = productname;
	}

	public SubscriberMst(int id, String customername) {
		super();
		this.id = id;
		this.customername = customername;
	}

	public SubscriberMst(int id, String customername, String customernamelast, String mobileno, String groupid,
			String operatorname, String areaname, int pincode, int operatorid, String email, String address,
			String installaddress, String addressproof, int areaid, int streetid, String username, String password) {
		super();
		this.id = id;
		this.customername = customername;
		this.customernamelast = customernamelast;
		this.mobileno = mobileno;
		this.operatorid = operatorid;
		this.areaname = areaname;
		this.operatorname = operatorname;
		this.groupid = groupid;
		this.pincode = pincode;
		this.email = email;
		this.address = address;
		this.installaddress = installaddress;
		this.addressproof = addressproof;
		this.areaid = areaid;
		this.streetid = streetid;
		this.username = username;
		this.password = password;
	}

	public SubscriberMst(int id, String customername, String customerid, String customernamelast, String fathername,
			String dateofbirth, String email, String address, String installaddress, String mobileno, String landlineno,
			String photo, String idproof, int idprooftypeid, int addressprooftypeid, String connectiondate,
			double connectionamount, double dueamount, int employeeid, String disconnectiondate,
			String reconnectiondate, double reconnectionamount, double openingbalance, int currentstatus, int createdby,
			String activationdate, boolean isdelete, boolean isactive, String addressproof, int disconnectionreason,
			int reconnectionreason, int msoid, int areaid, int streetid, String updateddate, int operatorid,
			String casformid, String formsubmissiondate, int verificationstatus, double opbalance, String username,
			String password, boolean islock, boolean islivetv, String areaname, String streetname, String operatorname,
			String prooftypename, String addresstypename, BigDecimal subbalance, Long hybridid

	) {
		super();
		this.id = id;
		this.customername = customername;
		this.customerid = customerid;
		this.customernamelast = customernamelast;
		this.fathername = fathername;
		this.dateofbirth = dateofbirth;
		this.email = email;
		this.address = address;
		this.installaddress = installaddress;
		this.mobileno = mobileno;
		this.landlineno = landlineno;
		this.photo = photo;
		this.idproof = idproof;
		this.idprooftypeid = idprooftypeid;
		this.addressprooftypeid = addressprooftypeid;
		this.connectiondate = connectiondate;
		this.connectionamount = connectionamount;
		this.dueamount = dueamount;
		this.employeeid = employeeid;
		this.disconnectiondate = disconnectiondate;
		this.reconnectiondate = reconnectiondate;
		this.reconnectionamount = reconnectionamount;
		this.openingbalance = openingbalance;
		this.currentstatus = currentstatus;
		this.createdby = createdby;
		this.activationdate = activationdate;
		this.isdelete = isdelete;
		this.isactive = isactive;
		this.addressproof = addressproof;
		this.disconnectionreason = disconnectionreason;
		this.reconnectionreason = reconnectionreason;
		this.msoid = msoid;
		this.areaid = areaid;
		this.streetid = streetid;
		this.updateddate = updateddate;
		this.operatorid = operatorid;
		this.casformid = casformid;
		this.formsubmissiondate = formsubmissiondate;
		this.verificationstatus = verificationstatus;
		this.opbalance = opbalance;
		this.username = username;
		this.password = password;
		this.islock = islock;
		this.islivetv = islivetv;
		this.areaname = areaname;
		this.streetname = streetname;
		this.operatorname = operatorname;
		this.prooftypename = prooftypename;
		this.addresstypename = addresstypename;
		this.balance = subbalance.doubleValue();
		this.hybridid = hybridid;
	}

	public SubscriberMst(String customername, int id) {
		super();
		this.id = id;
		this.customername = customername;
	}

}
