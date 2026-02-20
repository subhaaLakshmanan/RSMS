package com.ridsys.rsms.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AllOpDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.MonthwiseOperatorReport;
import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.OperatorDashboardActiveDTO;
import com.ridsys.rsms.DTO.OperatorDashboardBoxDTO;
import com.ridsys.rsms.DTO.OperatorDashboardTotalDTO;
import com.ridsys.rsms.DTO.OperatornameDTO;
import com.ridsys.rsms.comm.Dateformat;

import java.math.BigDecimal;

import javax.persistence.*;
import javax.websocket.Decoder.Text;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "Operator.findByIsactive", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive=:isactive order by operator_name", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findByIsactiveDeactive", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator  order by operator_name", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findAllByOperatorid", query = "select op.Operator_ID as operatorid,op.Operator_Name as operatorname from operator op  left join (select operator_id from operator where find_in_set(operator_id,:operatorid)) excluded on excluded.operator_id=op.operator_id  where Isactive=:isactive and excluded.operator_id is null order by op.Operator_Name", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findOpListByDisOpList", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true' and Operator_Id in :oplist order by operator_name", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.findOpListByOpid", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true' and Operator_Id=:operatorid order by operator_name", resultSetMapping = "Mapping.GetOpDetails")
@NamedNativeQuery(name = "Operator.getAllOpListByIsactive", query = "select  Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true' order by Operator_Name", resultSetMapping = "Mapping.GetOpDetails")
@SqlResultSetMapping(name = "Mapping.GetOpDetails", classes = {
		@ConstructorResult(targetClass = OperatornameDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

@NamedNativeQuery(name = "Operator.getOperatorListByOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where find_in_set(Operator_ID, :operatorlist)>0", resultSetMapping = "Mapping.GetOpList")
//@NamedNativeQuery(name = "Operator.getOperatorListByNotAvailableOperatorid", query = "select operator_id as operatorid,operator_name as operatorname from operator where Operator_ID not in (:operatorlist)", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getOperatorListByNotAvailableOperatorid", query = "select o.operator_id as operatorid,o.operator_name as operatorname from operator o left join (select Operator_ID from operator where find_in_set(operator_id,:operatorlist)) excluded on o.Operator_ID=excluded.Operator_ID  where excluded.Operator_ID is null ", resultSetMapping = "Mapping.GetOpList")
//@NamedNativeQuery(name = "Operator.getDistributorListNotIndOpList", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true'  and Operator_ID NOT IN (:oplist) and isDistributor=false", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getDistributorListNotIndOpList", query = "SELECT  o.Operator_ID AS operatorid,o.Operator_Name AS operatorname FROM operator o LEFT JOIN (SELECT Operator_ID FROM operator WHERE find_in_set(operator_id,:oplist)) excluded ON o.Operator_ID = excluded.Operator_ID where o.Isactive = 'true' AND excluded.Operator_ID IS NULL AND o.isDistributor = false", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getDistributorListNotIndOperatorid", query = "select o.Operator_ID as operatorid,o.Operator_Name as operatorname from operator o LEFT JOIN (SELECT Operator_ID FROM operator WHERE find_in_set(operator_id,:oplist)) excluded ON o.Operator_ID = excluded.Operator_ID  where o.Isactive='true' AND excluded.Operator_ID IS NULL and o.isDistributor=false and o.Operator_ID !=:id", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getAvailableDistributorListByOplist", query = "select Operator_ID as operatorid,Operator_Name as operatorname from operator where Isactive='true' and isfcas=0 and find_in_set(Operator_ID,:oplist)", resultSetMapping = "Mapping.GetOpList")
@NamedNativeQuery(name = "Operator.getStreamingOperator", query = "SELECT o.Operator_ID AS operatorid, o.Operator_Name AS operatorname FROM operator o LEFT JOIN OperatorStreamData os ON o.operator_id = os.operatorid WHERE os.operatorid IS NULL", resultSetMapping = "Mapping.GetOpList")

@SqlResultSetMapping(name = "Mapping.GetOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),

		}) })

//@NamedNativeQuery(name = "Operator.getOperatorlistByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard and sa.isblock_box=0 THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard and sa.isblock_box=0 THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts)  THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id  left join cas_master as cm on cm.id=sal.castype where op.operator_id=:operatorid and cm.isactive=1  and sal.operator_id>0 GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getOperatorlistByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sa.id END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() AND cm_total.isactive = 1 AND sac.isblock_box = 0 THEN sp.id END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() AND sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sp.id END) AS expiredcount,COUNT(DISTINCT CASE WHEN sac.status = 0 AND cm_total.isactive = 1 THEN sac.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sac.isblock_box = TRUE AND cm_total.isactive = 1 THEN sac.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL AND sac.smartcard IS NULL THEN sa.id END) AS boxinhand,COUNT(DISTINCT CASE WHEN cm_total.isactive = 1 THEN sa.id END) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator op LEFT JOIN smartcard_allocation sa ON sa.operator_id = op.operator_id LEFT JOIN cas_master cm_total ON sa.castype = cm_total.id AND cm_total.isactive = 1 LEFT JOIN subscriber_accounts sac ON sac.smartcard = sa.smartcard  LEFT JOIN smartcard_package sp ON sp.smartcard = sac.smartcard LEFT JOIN subscriber_mst sm ON sm.id = sac.sub_id left join lco_business lb on lb.id=op.lco_business_id where op.operator_id=:operatorid GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getOperatorlistByOperatoridReception", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sac.isblock_box = 0  THEN sa.id END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() AND sac.isblock_box = 0 THEN sp.id END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() AND sac.isblock_box = 0 THEN sp.id END) AS expiredcount,COUNT(DISTINCT CASE WHEN sac.status = 0 THEN sac.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sac.isblock_box = TRUE THEN sac.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL AND sac.smartcard IS NULL THEN sa.id END) AS boxinhand,COUNT(DISTINCT sa.id) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator op LEFT JOIN smartcard_allocation sa ON sa.operator_id = op.operator_id LEFT JOIN cas_master cm_total ON sa.castype = cm_total.id  LEFT JOIN subscriber_accounts sac ON sac.smartcard = sa.smartcard  LEFT JOIN smartcard_package sp ON sp.smartcard = sac.smartcard LEFT JOIN subscriber_mst sm ON sm.id = sac.sub_id left join lco_business lb on lb.id=op.lco_business_id where op.operator_id=:operatorid GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getOperatorEmptyDataByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,0 as connectioncount,0 as activecount,0 as expiredcount,0 as newcount,0 as blockcount,0 as boxinhand,0 as totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id   where op.operator_id=:operatorid group by op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name = "Operator.getOperatorlistByOperatorid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts)  THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id  left join cas_master as cm on cm.id=sal.castype where op.operator_id=:operatorid and cm.isactive=1 and sa.isblock_box=0 and sal.operator_id>0 GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name="Operator.getAllOperatorList",query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive FROM operator AS op JOIN lco_business AS lb ON op.lco_business_id = lb.id LEFT JOIN subscriber_mst AS sm ON op.Operator_ID = sm.operator_id LEFT JOIN subscriber_accounts AS sa ON sm.id = sa.sub_id LEFT JOIN smartcard_package AS sp ON sa.smartcard = sp.smartcard LEFT JOIN smartcard_allocation AS sal ON sa.smartcard = sal.smartcard  GROUP BY op.Operator_ID ORDER BY op.Operator_ID",resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name = "Operator.getAllOperatorList", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL THEN sa.smartcard END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard IS NOT NULL THEN sal.id END) AS boxinhand,COUNT(DISTINCT sa.smartcard) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive from operator op join lco_business lb on lb.id=op.lco_business_id left JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id left join subscriber_accounts sa on sa.smartcard=sal.smartcard left join smartcard_package sp on sp.smartcard=sa.smartcard left join subscriber_mst sm on sm.id=sa.sub_id GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
//@NamedNativeQuery(name = "Operator.getAllOperatorList", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL and sa.smartcard=sal.smartcard and cm.isactive=1 and sa.isblock_box=0 THEN sa.smartcard  END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() and sa.smartcard=sp.smartcard and sa.smartcard=sal.smartcard THEN sa.smartcard END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() and sa.smartcard=sal.smartcard and sa.smartcard=sp.smartcard and cm.isactive=1 and sa.isblock_box=0 THEN sa.smartcard END) AS expiredcount,COUNT(DISTINCT CASE WHEN sa.status = 0 and sa.smartcard=sal.smartcard and cm.isactive=1 THEN sa.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sa.isblock_box = 1 THEN sa.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sal.smartcard not in(select smartcard from subscriber_accounts) THEN sal.id END) AS boxinhand,COUNT(DISTINCT case when sal.operator_id is not null and cm.isactive=1 then sal.smartcard end) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend from operator op join lco_business lb on lb.id=op.lco_business_id left JOIN smartcard_allocation AS sal ON sal.operator_id = op.operator_id and sal.operator_id>0 left join subscriber_accounts sa on sa.smartcard=sal.smartcard left join smartcard_package sp on sp.smartcard=sa.smartcard left join subscriber_mst sm on sm.id=sa.sub_id left join cas_master as cm on cm.id=sal.castype  GROUP BY op.Operator_ID ORDER BY op.Operator_ID", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getAllOperatorList", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sa.id END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() AND cm_total.isactive = 1 AND sac.isblock_box = 0 THEN sp.id END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() AND sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sp.id END) AS expiredcount,COUNT(DISTINCT CASE WHEN sac.status = 0 AND cm_total.isactive = 1 THEN sac.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sac.isblock_box = TRUE AND cm_total.isactive = 1 THEN sac.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL AND sac.smartcard IS NULL THEN sa.id END) AS boxinhand,COUNT(DISTINCT CASE WHEN cm_total.isactive = 1 THEN sa.id END) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator op LEFT JOIN smartcard_allocation sa ON sa.operator_id = op.operator_id LEFT JOIN cas_master cm_total ON sa.castype = cm_total.id AND cm_total.isactive = 1 LEFT JOIN subscriber_accounts sac ON sac.smartcard = sa.smartcard  LEFT JOIN smartcard_package sp ON sp.smartcard = sac.smartcard LEFT JOIN subscriber_mst sm ON sm.id = sac.sub_id left join lco_business lb on lb.id=op.lco_business_id GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getAllOperatorListReception", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance,op.contact_number1 as contactnumber1,op.user_id as userid,op.password,op.is_online_payment as isonlinepayment,op.enable_force as enableforce,op.sublco_recharge as sublcorecharge,lb.name as businessname,COUNT(DISTINCT CASE WHEN sac.isblock_box = 0  THEN sa.id END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW()  AND sac.isblock_box = 0 THEN sp.id END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() AND sac.isblock_box = 0  THEN sp.id END) AS expiredcount,COUNT(DISTINCT CASE WHEN sac.status = 0  THEN sac.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sac.isblock_box = TRUE  THEN sac.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL AND sac.smartcard IS NULL THEN sa.id END) AS boxinhand,COUNT(DISTINCT sa.id ) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator op LEFT JOIN smartcard_allocation sa ON sa.operator_id = op.operator_id LEFT JOIN cas_master cm_total ON sa.castype = cm_total.id LEFT JOIN subscriber_accounts sac ON sac.smartcard = sa.smartcard  LEFT JOIN smartcard_package sp ON sp.smartcard = sac.smartcard LEFT JOIN subscriber_mst sm ON sm.id = sac.sub_id left join lco_business lb on lb.id=op.lco_business_id GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getAllLcoListByOpid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, op.area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, op.user_id as userid, op.password, op.is_online_payment as isonlinepayment, op.enable_force as enableforce, op.sublco_recharge as sublcorecharge, lb.name AS businessname,COUNT(DISTINCT CASE WHEN sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sa.id END) AS connectioncount,COUNT(DISTINCT CASE WHEN sp.expiry_date > NOW() AND cm_total.isactive = 1 AND sac.isblock_box = 0 THEN sp.id END) AS activecount,COUNT(DISTINCT CASE WHEN sp.expiry_date < NOW() AND sac.isblock_box = 0 AND cm_total.isactive = 1 THEN sp.id END) AS expiredcount,COUNT(DISTINCT CASE WHEN sac.status = 0 AND cm_total.isactive = 1 THEN sac.smartcard END) AS newcount,COUNT(DISTINCT CASE WHEN sac.isblock_box = TRUE AND cm_total.isactive = 1 THEN sac.smartcard END) AS blockcount,COUNT(DISTINCT CASE WHEN sa.smartcard IS NOT NULL AND sac.smartcard IS NULL THEN sa.id END) AS boxinhand,COUNT(DISTINCT CASE WHEN cm_total.isactive = 1 THEN sa.id END) AS totalbox,op.address,op.state,op.pincode,op.mail_id as mail,op.lco_business_id as lcobusinessid,op.name_header as nameheader,op.payment_id as paymentid,op.is_label as islabel,op.sublco_recharge as offlinepaymentsublco,op.is_wallet_share as walletshare,op.is_bulk as bulk,op.is_recuring as recurring,op.is_cancel as iscancel,op.is_full_refund as fullrefund,op.is_ridpay as isridpay,op.isplan as plan,op.isdate as date,op.isdatetodate as datetodate,op.subscriber_lock as subscriberlock,op.isactive,op.is_chat as ischat,op.is_remote as isremote,op.is_date_adjust as isdateadjust,op.is_suspend as issuspend,op.is_collection as iscollection FROM operator op LEFT JOIN smartcard_allocation sa ON sa.operator_id = op.operator_id LEFT JOIN cas_master cm_total ON sa.castype = cm_total.id AND cm_total.isactive = 1 LEFT JOIN subscriber_accounts sac ON sac.smartcard = sa.smartcard  LEFT JOIN smartcard_package sp ON sp.smartcard = sac.smartcard LEFT JOIN subscriber_mst sm ON sm.id = sac.sub_id left join lco_business lb on lb.id=op.lco_business_id where op.operator_id in :operatorid and op.Isactive='true' GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@NamedNativeQuery(name = "Operator.getAllLcoListForWalletOpid", query = "SELECT op.Operator_ID as operatorid, op.Operator_Name as operatorname, '-' as area, ROUND(op.balance, 2) AS balance, op.contact_number1 as contactnumber1, '-' as userid, '-' as password,false as isonlinepayment, false as enableforce, false as sublcorecharge, '-' AS businessname,0 AS connectioncount,0 AS activecount,0 AS expiredcount,0 AS newcount,0 AS blockcount,0 AS boxinhand,0 AS totalbox,'-' as address,'-' as state,'-' as pincode,'-' as mail,'0' as lcobusinessid,'-' as nameheader,0 as paymentid,false as islabel,false as offlinepaymentsublco,false as walletshare,false as bulk,false as recurring,false as iscancel,false as fullrefund,false as isridpay,false as plan,false as date,false as datetodate,false as subscriberlock,false as isactive,false as ischat,false as isremote,false as isdateadjust,false as issuspend,false as iscollection FROM operator op  where  op.Isactive='true' and operator_id not in(:operatorid) GROUP BY op.operator_id ORDER BY op.operator_id", resultSetMapping = "Mapping.GetAllOpDetails")
@SqlResultSetMapping(name = "Mapping.GetAllOpDetails", classes = {
		@ConstructorResult(targetClass = OperatorDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "area", type = String.class), @ColumnResult(name = "balance", type = Double.class),
				@ColumnResult(name = "contactnumber1", type = String.class),
				@ColumnResult(name = "userid", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "isonlinepayment", type = Boolean.class),
				@ColumnResult(name = "enableforce", type = Boolean.class),
				@ColumnResult(name = "sublcorecharge", type = Boolean.class),
				@ColumnResult(name = "businessname", type = String.class),
				@ColumnResult(name = "connectioncount", type = Integer.class),
				@ColumnResult(name = "activecount", type = Integer.class),
				@ColumnResult(name = "expiredcount", type = Integer.class),
				@ColumnResult(name = "newcount", type = Integer.class),
				@ColumnResult(name = "blockcount", type = Integer.class),
				@ColumnResult(name = "boxinhand", type = Integer.class),
				@ColumnResult(name = "totalbox", type = Integer.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "state", type = String.class),
				@ColumnResult(name = "pincode", type = String.class), @ColumnResult(name = "mail", type = String.class),
				@ColumnResult(name = "lcobusinessid", type = Integer.class),
				@ColumnResult(name = "nameheader", type = String.class),
				@ColumnResult(name = "paymentid", type = Integer.class),
				@ColumnResult(name = "islabel", type = Boolean.class),
				@ColumnResult(name = "offlinepaymentsublco", type = Boolean.class),
				@ColumnResult(name = "walletshare", type = Boolean.class),
				@ColumnResult(name = "bulk", type = Boolean.class),
				@ColumnResult(name = "recurring", type = Boolean.class),
				@ColumnResult(name = "iscancel", type = Boolean.class),
				@ColumnResult(name = "fullrefund", type = Boolean.class),
				@ColumnResult(name = "isridpay", type = Boolean.class),
				@ColumnResult(name = "plan", type = Boolean.class), @ColumnResult(name = "date", type = Boolean.class),
				@ColumnResult(name = "datetodate", type = Boolean.class),
				@ColumnResult(name = "subscriberlock", type = Boolean.class),
				@ColumnResult(name = "isactive", type = String.class),
				@ColumnResult(name = "ischat", type = Boolean.class),
				@ColumnResult(name = "isremote", type = Boolean.class),
				@ColumnResult(name = "isdateadjust", type = Boolean.class),
				@ColumnResult(name = "issuspend", type = Boolean.class),
				@ColumnResult(name = "iscollection", type = Boolean.class)

		}) })

@NamedNativeQuery(name = "Operator.getOperatorListByLcogroupId", query = "SELECT operator_id AS operatorid,operator_name AS operatorname,lco_group_id AS lcogroupid,COALESCE(lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator WHERE isactive ='true' AND lco_group_id = :lcogroupid", resultSetMapping = "Mapping.GetOpMembershipDetails")
@NamedNativeQuery(name = "Operator.getOperatorListByLcogroupIdOplist", query = "SELECT op.operator_id AS operatorid,op.operator_name AS operatorname,op.lco_group_id AS lcogroupid,COALESCE(op.lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator op left join (select operator_id from operator where find_in_set(operator_id,:oplist)) as excluded on excluded.operator_id=op.operator_id WHERE isactive ='true' AND lco_group_id = :lcogroupid and isDistributor=false and excluded.operator_id is null", resultSetMapping = "Mapping.GetOpMembershipDetails")
@NamedNativeQuery(name = "Operator.getDistributorMembershipListByLcogroupId", query = "SELECT operator_id AS operatorid,operator_name AS operatorname,lco_group_id AS lcogroupid,COALESCE(lco_group_updated_date, '--') AS lcogroupupdateddate FROM operator WHERE isactive ='true' and isDistributor=true AND lco_group_id = :lcogroupid", resultSetMapping = "Mapping.GetOpMembershipDetails")
@SqlResultSetMapping(name = "Mapping.GetOpMembershipDetails", classes = {
		@ConstructorResult(targetClass = OperatorDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "lcogroupid", type = Integer.class),
				@ColumnResult(name = "lcogroupupdateddate", type = String.class)

		}) })

@NamedNativeQuery(name = "Operator.getLocalChannelOperatorList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where is_local=1 order by operator_id", resultSetMapping = "Mapping.GetlocalchannelOpList")
@NamedNativeQuery(name = "Operator.getAllDistributorList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' and isDistributor=true", resultSetMapping = "Mapping.GetlocalchannelOpList")
@NamedNativeQuery(name = "Operator.getAllOpList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' ", resultSetMapping = "Mapping.GetlocalchannelOpList")
@NamedNativeQuery(name = "Operator.getDistributorListByLcoGroupId", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' and isDistributor=true and lco_group_id=:lcogroupid", resultSetMapping = "Mapping.GetlocalchannelOpList")
//@NamedNativeQuery(name = "Operator.getAllLcoListByOpid", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance,address,Created_Date as createddate,user_id as userid,password  from operator where Isactive='true' and find_in_set(operator_id,:operatorid) ", resultSetMapping = "Mapping.GetlocalchannelOpList")
@SqlResultSetMapping(name = "Mapping.GetlocalchannelOpList", classes = {
		@ConstructorResult(targetClass = Operator.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "contactnumber1", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "userid", type = String.class),
				@ColumnResult(name = "password", type = String.class)

		}) })

@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionUseragentUptoThreeTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id=:operatorid and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionUseragentUptoThreeTotalReportDis", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id in :operatorid and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionUseragentFourTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where sm.operator_id=:opid and find_in_set(sm.area_id,:arealist) and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionNewUseragentUptoThreeTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id= :operatorid and  sa.isblock_box=0 and sa.status=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionNewUseragentUptoThreeTotalReportDis", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id in :operatorid and  sa.isblock_box=0 and sa.status=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")

@NamedNativeQuery(name = "Operator.getOperatorDashboarReceptionNewUseragentFourTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid  from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id=:opid and find_in_set(sm.area_id,:arealist) and sa.isblock_box=0 and sa.status=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarAllUseragentUptoThreeTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id=:operatorid and sa.isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarAllUseragentUptoThreeTotalReportDis", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id in :operatorid and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")

@NamedNativeQuery(name = "Operator.getOperatorDashboarAllUseragentFourTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id   where sm.operator_id=:opid and find_in_set(sm.area_id,:arealist) and sa.isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarAllNewUseragentUptoThreeTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id= :operatorid and  sa.isblock_box=0 and sa.status=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarAllNewUseragentUptoThreeTotalReportDis", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id in :operatorid and  sa.isblock_box=0 and sa.status=0", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")

@NamedNativeQuery(name = "Operator.getOperatorDashboarAllNewUseragentFourTotalReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid  from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id   where  sm.operator_id=:opid and find_in_set(sm.area_id,:arealist) and sa.isblock_box=0 and sa.status=0  and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")
@NamedNativeQuery(name = "Operator.getOperatorDashboarAllNewUserAdminReport", query = "select if(sa.status = 0,'-',sa.expiry_date) as expirydate,if(sa.activation_date is NULL,'-',sa.activation_date) as activationdate,sm.customer_name_l as customernamelast,sm.area_id as areaid,sm.photo,sm.is_lock as islock,sm.user_name as username,sm.password,op.operator_id as operatorid,op.operator_name as operatorname,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,am.name as areaname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,coalesce(sal.cottonbox,'-') as cottonbox,sm.hybrid_id as hybid from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join operator op on op.operator_id=sm.operator_id join area_mst am on am.id=sm.area_id  where  sm.operator_id= :operatorid and  sa.isblock_box=0 and sa.status=0 and cm.isactive=true", resultSetMapping = "Mapping.GetOperatorDashboarTotalReport")

@SqlResultSetMapping(name = "Mapping.GetOperatorDashboarTotalReport", classes = {
		@ConstructorResult(targetClass = OperatorDashboardTotalDTO.class, columns = {
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "customernamelast", type = String.class),
				@ColumnResult(name = "areaid", type = Integer.class),
				@ColumnResult(name = "photo", type = String.class),
				@ColumnResult(name = "islock", type = Boolean.class),
				@ColumnResult(name = "username", type = String.class),
				@ColumnResult(name = "password", type = String.class),
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "areaname", type = String.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name="hybid",type = Long.class)

		}) })

@NamedNativeQuery(name = "Operator.getOpDashboardReceptionActivePackageReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id=:operatorid and sp.expiry_date>now() and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionActivePackageReportDis", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id in :operatorid and sp.expiry_date>now() and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionDeactivePackageReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id=:operatorid and sp.expiry_date<now() and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionDeactivePackageReportDis", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id in :operatorid and sp.expiry_date<now() and sa.isblock_box=0", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionBlockReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where  sm.operator_id=:operatorid and sa.isblock_box=1", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionBlockReportDis", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where  sm.operator_id in :operatorid and sa.isblock_box=1", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardAllActivePackageReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id=:operatorid and sp.expiry_date>now() and sa.isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardAllDeactivePackageReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where sm.operator_id=:operatorid and sp.expiry_date<now() and sa.isblock_box=0 and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@NamedNativeQuery(name = "Operator.getOpDashboardAllBlockReport", query = "select coalesce(sm.customer_name_l,'-',sm.customer_name_l) as customernamelast,sm.id as subid,cm.cas_name as casname,sa.smartcard as smartcard, sa.isblock_box as isblockbox, sa.status as status,sa.boxid as boxid,sm.customer_name as customername,sm.address as address,sm.mobile_no as mobileno,sp.package_id as packageid,sp.expiry_date as expirydate ,pm.product_name as productname,case when sa.status=1 then 'Active'  when sa.status=2 and not isblock_box then 'Deactive' when sa.status=2 and isblock_box then 'Blocked' else  'New' end as statusdisplay,sa.activation_date as activationdate,coalesce(sal.cottonbox,'-') as cottonbox from smartcard_allocation sal join cas_master as cm on cm.id=sal.castype join subscriber_accounts as sa on sa.smartcard=sal.smartcard join subscriber_mst as sm on sm.id=sa.sub_id join smartcard_package as sp on sp.smartcard=sa.smartcard join package_master as pm on pm.id=sp.package_id  where  sm.operator_id=:operatorid and sa.isblock_box=1 and cm.isactive=1", resultSetMapping = "Mapping.GetOperatorDashboardActiveReport")
@SqlResultSetMapping(name = "Mapping.GetOperatorDashboardActiveReport", classes = {
		@ConstructorResult(targetClass = OperatorDashboardActiveDTO.class, columns = {
				@ColumnResult(name = "customernamelast", type = String.class),
				@ColumnResult(name = "subid", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "isblockbox", type = Boolean.class),
				@ColumnResult(name = "status", type = Integer.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "customername", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "mobileno", type = String.class),
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "expirydate", type = String.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "activationdate", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class)

		}) })

//@NamedNativeQuery(name = "Operator.getOpDashboardReceptionBoxInHand", query = "select   smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where smartcard not in(select smartcard from subscriber_accounts) and operator_id=:operatorid  order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionBoxInHand", query = "select   smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where  operator_id=:operatorid and not exists (select 1 from subscriber_accounts s where s.smartcard=sa.smartcard) and sa.smartcard is not null order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionTotalBox", query = "select  smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where operator_id=:operatorid  order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
@NamedNativeQuery(name = "Operator.getOpDashboardReceptionTotalBoxDis", query = "select  smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where operator_id in :operatorid  order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
//@NamedNativeQuery(name = "Operator.getOpDashboardAllBoxInHand", query = "select   smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where smartcard not in(select smartcard from subscriber_accounts) and operator_id=:operatorid and cm.isactive=1  order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
@NamedNativeQuery(name = "Operator.getOpDashboardAllBoxInHand", query = "select smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where  operator_id=:operatorid and cm.isactive=1 and not exists (select 1 from subscriber_accounts s where s.smartcard=sa.smartcard) and sa.smartcard is not null  order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")

@NamedNativeQuery(name = "Operator.getOpDashboardAllTotalBox", query = "select smartcard,box_id as boxid,cm.cas_name as casname,sa.created_date as connectiondate,coalesce(sa.cottonbox,'-') as cottonbox,coalesce(sa.allocation_date,'-') as allocationdate from smartcard_allocation sa join cas_master cm on cm.id=sa.castype where operator_id=:operatorid and cm.isactive=1 order by sa.created_date", resultSetMapping = "Mapping.GetOperatorDashboardBoxHandReport")
@SqlResultSetMapping(name = "Mapping.GetOperatorDashboardBoxHandReport", classes = {
		@ConstructorResult(targetClass = OperatorDashboardBoxDTO.class, columns = {
				@ColumnResult(name = "smartcard", type = String.class),
				@ColumnResult(name = "boxid", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "connectiondate", type = String.class),
				@ColumnResult(name = "cottonbox", type = String.class),
				@ColumnResult(name = "allocationdate", type = String.class)

		}) })

@NamedNativeQuery(name = "Operator.getAllOprList", query = "select Operator_ID as operatorid,Operator_Name as operatorname,Contact_Number1 as contactnumber1,balance  from operator where Isactive='true' ", resultSetMapping = "Mapping.GetMappingAllOpDetails")
@SqlResultSetMapping(name = "Mapping.GetMappingAllOpDetails", classes = {
		@ConstructorResult(targetClass = AllOpDTO.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "contactnumber1", type = String.class),
				@ColumnResult(name = "balance", type = BigDecimal.class),

		}) })



@NamedNativeQuery(name = "Operator.getMonthwiseLcoReport", query = "SELECT   op.Operator_ID as operatorid,UPPER(op.Operator_Name) AS operatorname,op.contact_number1 as contactno, op.created_date as createddate, op.address as address, opc.count AS opcount,clc.count AS ccount FROM operator op JOIN (SELECT sm.operator_id AS opid, COUNT(sa.smartcard) AS count  FROM  subscriber_mst sm JOIN subscriber_accounts sa ON sa.sub_id = sm.id WHERE  sa.activation_date <:fromdate AND sa.status != 0     AND sm.operator_id = :operatorid GROUP BY sm.operator_id) AS opc ON op.operator_id = opc.opid JOIN (SELECT sm.operator_id AS opid,COUNT(sa.smartcard) AS count FROM subscriber_mst sm JOIN subscriber_accounts sa ON sa.sub_id = sm.id  WHERE sa.activation_date <=:todate AND sa.status != 0 AND sm.operator_id = :operatorid GROUP BY sm.operator_id) AS clc ON op.operator_id = clc.opid WHERE op.operator_id = :operatorid", resultSetMapping = "Mapping.GetMappingMonthwiseReport")
@SqlResultSetMapping(name = "Mapping.GetMappingMonthwiseReport", classes = {
		@ConstructorResult(targetClass = MonthwiseOperatorReport.class, columns = {
				@ColumnResult(name = "operatorid", type = Integer.class),
				@ColumnResult(name = "operatorname", type = String.class),
				@ColumnResult(name = "contactno", type = Long.class),
				@ColumnResult(name = "createddate", type = String.class),
				@ColumnResult(name = "address", type = String.class),
				@ColumnResult(name = "opcount", type = Integer.class),
				@ColumnResult(name = "ccount", type = Integer.class),

		}) })




@Entity
@Data
@NoArgsConstructor
@Table(name = "operator")
public class Operator {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Operator_ID")
	private int operatorid;
	@Column(name = "Operator_Name", length = 50)
	private String operatorname;
	@Column(name = "Address", length = 100)
	private String address;
	@Column(name = "area", length = 50)
	private String Area;
	@Column(name = "State", length = 50)
	private String state;
	@Column(name = "Pincode")
	private String pincode;
	@Column(name = "Contact_Number1" ,length = 10)
	private String contactnumber1;
	@Column(name = "Contact_Number2")
	private String contactnumber2;
	@Column(name = "name_header", length = 10)
	private String nameheader;
	@Column(name = "user_id", length = 20, unique = true)
	private String userid;
	private String password;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "Created_Date")
	private String createddate;
	private String isactive;
	@Column(name = "balance", nullable = false, precision = 10, scale = 2)
	private BigDecimal balance = BigDecimal.ZERO;
	@Column(name = "is_online_payment")
	private boolean isonlinepayment = false;
	@Column(name = "is_bulk")
	private boolean isbulk = true;
	@Column(name = "is_recuring")
	private boolean isrecurring = true;
	@Column(name = "is_chat")
	private boolean ischat = true;
	@Column(name = "is_cancel")
	private boolean iscancel = true;
	@Column(name = "lco_list", columnDefinition = "TEXT")
	private String lcolist;
	@Column(name = "subscriber_discount")
	private int subscriberdiscount;
	@Column(name = "is_collection")
	private boolean iscollection = true;
	@Column(name = "group_id")
	private String groupid;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "lco_group_updated_date")
	private String lcogroupupdateddate;
	@Column(name = "is_local")
	private boolean islocal = false;
	@Column(name = "lco_photo", columnDefinition = "TEXT")
	private String lcophoto;
	@Column(name = "lco_label")
	private String lcolabel;
	@Column(name = "lco_group_id")
	private int lcogroupid = 0;
	@Column(name = "is_live_tv")
	private boolean islivetv = true;
	@Column(name = "is_dashboard")
	private boolean isdashboard = true;
	@Column(name = "is_discount")
	private boolean isdiscount = false;
	@Column(name = "sublco_recharge")
	private boolean sublcorecharge = false;
	@Column(name = "is_wallet_share")
	private boolean iswalletshare = false;
	@Column(name = "sub_discount_type")
	private int subdiscounttype = 0;
	@Column(name = "subscriber_lock")
	private boolean subscriberlock = false;
	@Column(name = "lco_business_id")
	private int lcobusinessid = 0;
	@Column(name = "is_full_refund")
	private boolean isfullrefund = false;
	private boolean isplan = true;
	private boolean isdate = true;
	private boolean isdatetodate = true;
	private boolean isfcas = false;
	@Column(name = "enable_force")
	private boolean enableforce = false;
	@Column(name = "is_ridpay")
	private boolean isridpay = true;
	@Column(name = "is_label")
	private boolean islabel = false;
	@Column(name = "payment_id")
	private int paymentid = 4;
	@Column(name = "isDistributor")
	private boolean isdistributor = false;
	@Transient
	private String createdby;
	@Column(name = "Mail_ID", length = 50)
	private String mail;
	@Column(name = "is_remote")
	private boolean isremote = true;
	@Column(name = "is_date_adjust")
	private boolean isdateadjust = true;
	@Column(name = "is_suspend")
	private boolean issuspend = true;
	@Column(name = "online_lco")
	private boolean onlinelco = false;
	@Column(name = "online_mso")
	private boolean onlinemso = true;
	@Column(name = "model_list", columnDefinition = "TEXT")
	private String modellist;
	@Column(name = "credit_limit", nullable = false, precision = 10, scale = 2)
	private BigDecimal creditLimit = BigDecimal.ZERO;

	@Column(name = "is_mso", nullable = false)
	private boolean isMso = false;

	@Column(name = "commission", nullable = false, precision = 10, scale = 2)
	private BigDecimal commission = BigDecimal.ZERO;

	@Column(name = "activation", nullable = false)
	private boolean activation = false;

	@Column(name = "reactivation", nullable = false)
	private boolean reactivation = false;

	@Column(name = "api_key", length = 255)
	private String apiKey;

	@Column(name = "salt", length = 255)
	private String salt;

	@Column(name = "registration_status", length = 255)
	private String registrationStatus;

	@Column(name = "chipupdate_force", nullable = false)
	private boolean chipupdateForce = false;

	@Column(name = "chipid_skip_date")
	@JsonFormat(pattern = "yyyy-MM-dd")
	private String chipidSkipDate;

	@Column(name = "ismsodiscount")
	private boolean ismsodiscount = false;
	
	@Column(name="hybrid_id")
	private Long hybridid=0l;
	
	@Column(name="issms_service")
	private boolean issmsService=false;

	public Operator(int operatorid, String operatorname) {
		super();
//		System.out.println("operatorname***************:"+operatorname);
		this.operatorid = operatorid;
		this.operatorname = operatorname;
	}

	public Operator(String userid, String password, String operatorname, String area, String address, String state,
			String pincode, String contactnumber1, String contactnumber2, String createddate, String createdby,
			String mail, int lcogroupid, BigDecimal balance, String nameheader, int lcobusinessid, String isactive) {
		super();
		this.operatorname = operatorname;
		this.address = address;
		this.Area = area;
		this.state = state;
		this.pincode = pincode;
		this.contactnumber1 = contactnumber1;
		this.contactnumber2 = contactnumber2;
		this.nameheader = nameheader;
		this.userid = userid;
		this.password = password;
		this.createddate = createddate;
		this.isactive = isactive;
		this.balance = balance;
		this.lcogroupid = lcogroupid;
		this.createdby = createdby;
		this.lcobusinessid = lcobusinessid;
		this.mail = mail;

	}

	public Operator(int operatorid, String operatorname, String contactnumber1, BigDecimal balance, String address,
			String createddate, String userid, String password) {

		super();
		this.operatorid = operatorid;
		this.operatorname = operatorname;
		this.address = address;
		this.contactnumber1 = contactnumber1;
		this.balance = balance;
		this.createddate = createddate;
		this.userid = userid;
		this.password = password;
	}

	public Operator(String operatorname, String address, String area, String state, String pincode,
			String contactnumber1, String mail, String createddate, String isactive, String userid, String password,
			String nameheader, boolean islocal, int lcobusinessid, int lcogroupid, String contactnumber2) {
		super();
		this.operatorname = operatorname;
		this.address = address;
		Area = area;
		this.state = state;
		this.pincode = pincode;
		this.contactnumber1 = contactnumber1;
		this.userid = userid;
		this.password = password;
		this.createddate = createddate;
		this.isactive = isactive;
		this.islocal = islocal;
		this.mail = mail;
		this.lcobusinessid = lcobusinessid;
		this.lcogroupid = lcogroupid;
		this.contactnumber2 = contactnumber2;

	}

}
