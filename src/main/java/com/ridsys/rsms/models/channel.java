package com.ridsys.rsms.models;

import org.antlr.v4.runtime.misc.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ridsys.rsms.DTO.AlacarteDTO;
import com.ridsys.rsms.DTO.ChannelAgeingDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.ColumnResult;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NamedNativeQuery(name = "channel.getchanneldetailsbyId", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,false as ispercentage,0.00 as cusamount from channel cha,broadcaster_master b,category_master c,distributor_master d,channel_type_master ch where cha.channel_id=:chanid and cha.broadcaster_id=b.id and cha.category_id=c.id and cha.distributor_id=d.id and cha.channel_type_id=ch.id", resultSetMapping = "Mapping.GetChannelData")
//@NamedNativeQuery(name = "channel.getallchannelbyActive", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid from channel cha,broadcaster_master b,category_master c,distributor_master d,channel_type_master ch where cha.isactive=:active and cha.broadcaster_id=b.id and cha.category_id=c.id and cha.distributor_id=d.id and cha.channel_type_id=ch.id order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@NamedNativeQuery(name = "channel.getallchannelbyActive", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,cha.product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as cusamount from channel cha left join broadcaster_master b on b.id=cha.broadcaster_id left join category_master c on c.id=cha.category_id left join distributor_master d on d.id=cha.distributor_id left join channel_type_master ch on ch.id=cha.channel_type_id left join lco_commission_master lcm on lcm.product_id=cha.channel_id where cha.isactive=:active and lcm.product_type=3 and lcm.lco_group_id=1 and lcm.isDistributor=false  order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
//@NamedNativeQuery(name = "channel.getallchannels", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid from channel cha,broadcaster_master b,category_master c,distributor_master d,channel_type_master ch where cha.broadcaster_id=b.id and cha.category_id=c.id and cha.distributor_id=d.id and cha.channel_type_id=ch.id order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@NamedNativeQuery(name = "channel.getallchannels", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,cha.product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as cusamount from channel cha left join broadcaster_master b on b.id=cha.broadcaster_id left join category_master c on c.id=cha.category_id left join distributor_master d on d.id=cha.distributor_id left join channel_type_master ch on ch.id=cha.channel_type_id left join lco_commission_master lcm on lcm.product_id=cha.channel_id where lcm.product_type=3 and lcm.lco_group_id=1 and lcm.isDistributor=false order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@NamedNativeQuery(name = "channel.getallChannelsForOperator", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,cha.product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as cusamount from channel cha left join broadcaster_master b on b.id=cha.broadcaster_id left join category_master c on c.id=cha.category_id left join distributor_master d on d.id=cha.distributor_id left join channel_type_master ch on ch.id=cha.channel_type_id left join lco_commission_master lcm on lcm.product_id=cha.channel_id where lcm.product_type=3 and lcm.lco_group_id=1 and lcm.isDistributor=false and find_in_set(cha.channel_id,:productlist) order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@NamedNativeQuery(name = "channel.getAllOperatorFtachannels", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,cha.product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as cusamount from channel cha left join broadcaster_master b on b.id=cha.broadcaster_id left join category_master c on c.id=cha.category_id left join distributor_master d on d.id=cha.distributor_id left join channel_type_master ch on ch.id=cha.channel_type_id left join lco_commission_master lcm on lcm.product_id=cha.channel_id where lcm.product_type=3 and lcm.lco_group_id=1 and lcm.isDistributor=false and find_in_set(cha.channel_id,:productlist) and cha.inr_amt=0 order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@NamedNativeQuery(name = "channel.getAllOperatorPaychannels", query = "select channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,broadcaster_rate,b.broadcaster_name as broadcastername,c.category_name as categoryname,d.distributor_name as distributorname,inr_amt,ch.channel_type_name as channeltypename,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid is true,'Paid','Not Paid') as paidstatus,cha.product_id,cha.created_date,channel_logo,cha.updated_date,cha.isactive,cha.ispaid,cha.broadcaster_id as broadcasterid,cha.category_id as categoryid,cha.distributor_id as distributorid,cha.channel_type_id as channeltypeid,coalesce(lcm.is_percentage,false) as ispercentage,coalesce(lcm.commission_value,0.00) as cusamount from channel cha left join broadcaster_master b on b.id=cha.broadcaster_id left join category_master c on c.id=cha.category_id left join distributor_master d on d.id=cha.distributor_id left join channel_type_master ch on ch.id=cha.channel_type_id left join lco_commission_master lcm on lcm.product_id=cha.channel_id where lcm.product_type=3 and lcm.lco_group_id=1 and lcm.isDistributor=false and find_in_set(cha.channel_id,:productlist) and cha.inr_amt>0 order by cha.channel_id", resultSetMapping = "Mapping.GetChannelData")
@SqlResultSetMapping(name = "Mapping.GetChannelData", classes = {
		@ConstructorResult(targetClass = ChannelDTO.class, columns = {
				@ColumnResult(name = "channel_id", type = Integer.class),
				@ColumnResult(name = "channel_name", type = String.class),
				@ColumnResult(name = "channel_freq", type = Double.class),
				@ColumnResult(name = "channel_desc", type = String.class),
				@ColumnResult(name = "t_id", type = Integer.class),
				@ColumnResult(name = "service_id", type = Integer.class),
				@ColumnResult(name = "broadcaster_rate", type = Integer.class),
				@ColumnResult(name = "broadcastername", type = String.class),
				@ColumnResult(name = "categoryname", type = String.class),
				@ColumnResult(name = "distributorname", type = String.class),
				@ColumnResult(name = "inr_amt", type = Double.class),
				@ColumnResult(name = "channeltypename", type = String.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "paidstatus", type = String.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "created_date", type = String.class),
				@ColumnResult(name = "channel_logo", type = String.class),
				@ColumnResult(name = "updated_date", type = String.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "ispaid", type = Boolean.class),
				@ColumnResult(name = "broadcasterid", type = Integer.class),
				@ColumnResult(name = "categoryid", type = Integer.class),
				@ColumnResult(name = "distributorid", type = Integer.class),
				@ColumnResult(name = "channeltypeid", type = Integer.class),
				@ColumnResult(name = "ispercentage", type = Boolean.class),
				@ColumnResult(name = "cusamount", type = BigDecimal.class)

		}) })

//@NamedNativeQuery(name="channel.getallFtachannels",query = "select cha.channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,inr_amt,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid=0,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,(select count(*) as chancount from channel c where find_in_set(c.channel_id,:channelist) and inr_amt=:rate and isactive=:active) as chancount from channel cha where find_in_set(cha.channel_id,:channelist) and inr_amt=:rate and isactive=:active",resultSetMapping = "Mapping.GetChanDetails")
@NamedNativeQuery(name = "channel.getallFtachannels", query = "select cha.channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,inr_amt,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid=0,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,(select count(*) as chancount from channel c where find_in_set(c.channel_id,pk.channel_list)>0 and inr_amt=:rate and isactive=:active) as chancount,pk.package_name as packagename,pk.package_rate as packagerate,(select count(*) as subcount from smartcard_package where package_id=:packageid and smartcard in(select smartcard from subscriber_accounts where status=1) and expiry_date>=now() order by smartcard) as subcount from channel cha join packages pk on find_in_set(cha.channel_id,pk.channel_list)>0 where find_in_set(cha.channel_id,pk.channel_list) and inr_amt=:rate and cha.isactive=:active and pk.package_id=:packageid", resultSetMapping = "Mapping.GetChanDetails")
@NamedNativeQuery(name = "channel.getallPaidchannels", query = "select cha.channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,inr_amt,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid=0,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,(select count(*) as chancount from channel c where find_in_set(c.channel_id,pk.channel_list)>0 and inr_amt>:rate and isactive=:active) as chancount,pk.package_name as packagename,pk.package_rate as packagerate,(select count(*) as subcount from smartcard_package where package_id=:packageid and smartcard in(select smartcard from subscriber_accounts where status=1) and expiry_date>=now() order by smartcard) as subcount from channel cha join packages pk on find_in_set(cha.channel_id,pk.channel_list)>0 where find_in_set(cha.channel_id,pk.channel_list) and inr_amt>:rate and cha.isactive=:active and pk.package_id=:packageid", resultSetMapping = "Mapping.GetChanDetails")
//@NamedNativeQuery(name = "channel.getallPaidchannels", query = "select cha.channel_id,channel_name,channel_freq,channel_desc  from channel cha join packages pk on find_in_set(cha.channel_id,pk.channel_list)>0 where find_in_set(cha.channel_id,pk.channel_list) and inr_amt>:rate and cha.isactive=:active and pk.package_id=:packageid", resultSetMapping = "Mapping.GetChanDetails")
@NamedNativeQuery(name = "channel.getallChannels", query = "select cha.channel_id,channel_name,channel_freq,channel_desc,t_id,service_id,inr_amt,if(cha.isactive is true,'Active','Deactive') as statusdisplay,if(ispaid=0,'Paid','Not Paid') as paidstatus,product_id,cha.created_date,(select count(*) as chancount from channel c where find_in_set(c.channel_id,pk.channel_list)>0  and isactive=:active) as chancount,pk.package_name as packagename,pk.package_rate as packagerate,(select count(*) as subcount from smartcard_package where package_id=:packageid and smartcard in(select smartcard from subscriber_accounts where status=1) and expiry_date>=now() order by smartcard) as subcount from channel cha join packages pk on find_in_set(cha.channel_id,pk.channel_list)>0 where find_in_set(cha.channel_id,pk.channel_list)  and cha.isactive=:active and pk.package_id=:packageid", resultSetMapping = "Mapping.GetChanDetails")
@SqlResultSetMapping(name = "Mapping.GetChanDetails", classes = {
		@ConstructorResult(targetClass = ChannelDTO.class, columns = {
				@ColumnResult(name = "channel_id", type = Integer.class),
				@ColumnResult(name = "channel_name", type = String.class),
				@ColumnResult(name = "channel_freq", type = Double.class),
				@ColumnResult(name = "channel_desc", type = String.class),
				@ColumnResult(name = "t_id", type = Integer.class),
				@ColumnResult(name = "service_id", type = Integer.class),
				@ColumnResult(name = "inr_amt", type = Double.class),
				@ColumnResult(name = "statusdisplay", type = String.class),
				@ColumnResult(name = "paidstatus", type = String.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "created_date", type = String.class),
				@ColumnResult(name = "chancount", type = Integer.class),
				@ColumnResult(name = "packagename", type = String.class),
				@ColumnResult(name = "packagerate", type = Double.class),
				@ColumnResult(name = "subcount", type = Integer.class)

		}) })

@NamedNativeQuery(name = "channel.getalacartelistbychan", query = "select c.channel_id,c.channel_name,c.service_id,c.product_id,c.inr_amt,c.isactive from channel c left join(select channel_id from channel where find_in_set(channel_id,:alllist)) excluded on excluded.channel_id=c.channel_id where c.isactive=1  and excluded.channel_id is null", resultSetMapping = "Mapping.GetalacartechanDetails")
//@NamedNativeQuery(name = "channel.getalacartelistbychan", query = "select channel_id,channel_name,service_id,product_id,inr_amt from channel where channel_id not in(:alllist) and isactive=1", resultSetMapping = "Mapping.GetalacartechanDetails")
//@NamedNativeQuery(name = "channel.getalacarteList", query = "select channel_id,channel_name,service_id,product_id,inr_amt from channel where broadcaster_id=:broadcasterid and channel_id not in(:alllist) and isactive=1", resultSetMapping = "Mapping.GetalacartechanDetails")
@NamedNativeQuery(name = "channel.getalacarteList", query = "select c.channel_id,c.channel_name,c.service_id,c.product_id,c.inr_amt,c.isactive from channel c left join(select channel_id from channel where find_in_set(channel_id,:alllist)) excluded on excluded.channel_id=c.channel_id where broadcaster_id=:broadcasterid  and isactive=1 and excluded.channel_id is null", resultSetMapping = "Mapping.GetalacartechanDetails")
@NamedNativeQuery(name = "channel.getchanneldetails", query = "select channel_id,channel_name,service_id,product_id,inr_amt,isactive from channel where find_in_set(channel_id,:chanlist)", resultSetMapping = "Mapping.GetalacartechanDetails")
@NamedNativeQuery(name = "channel.getChannelDetails", query = "select channel_id,channel_name,service_id,product_id,inr_amt,isactive from channel where find_in_set(channel_id,:chanlist) and isactive=1", resultSetMapping = "Mapping.GetalacartechanDetails")
//@NamedNativeQuery(name = "channel.getExistChannelDetails", query = "select channel_id,channel_name,service_id,product_id,inr_amt from channel where find_in_set(channel_id,:existchanlist) and find_in_set(channel_id,:newchanlist)", resultSetMapping = "Mapping.GetalacartechanDetails")

@SqlResultSetMapping(name = "Mapping.GetalacartechanDetails", classes = {
		@ConstructorResult(targetClass = ChannelDTO.class, columns = {
				@ColumnResult(name = "channel_id", type = Integer.class),
				@ColumnResult(name = "channel_name", type = String.class),
				@ColumnResult(name = "service_id", type = Integer.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "inr_amt", type = Double.class),
				@ColumnResult(name = "isactive", type = Boolean.class)

		}) })

//@NamedNativeQuery(name = "channel.getAddedalacartelistbychan", query = "select ch.channel_id,ch.channel_name,ch.service_id,ch.product_id,ch.inr_amt,bm.broadcaster_name as broadcastername from channel ch,broadcaster_master  bm where bm.id=ch.broadcaster_id and find_in_set(ch.channel_id,:chanlist) and ch.channel_id not in (:addonlist)", resultSetMapping = "Mapping.GetDetails")
@NamedNativeQuery(name = "channel.getAddedalacartelistbychan", query = "select ch.channel_id,ch.channel_name,ch.service_id,ch.product_id,ch.inr_amt,bm.broadcaster_name as broadcastername from channel ch join broadcaster_master bm on bm.id=ch.broadcaster_id  left join (select channel_id from channel where find_in_set(channel_id,:addonlist)) excluded on ch.channel_id=excluded.channel_id where excluded.channel_id is null and find_in_set(ch.channel_id,:chanlist)", resultSetMapping = "Mapping.GetDetails")

@SqlResultSetMapping(name = "Mapping.GetDetails", classes = {
		@ConstructorResult(targetClass = ChannelDTO.class, columns = {
				@ColumnResult(name = "channel_id", type = Integer.class),
				@ColumnResult(name = "channel_name", type = String.class),
				@ColumnResult(name = "service_id", type = Integer.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "inr_amt", type = Double.class),
				@ColumnResult(name = "broadcastername", type = String.class)

		}) })

@NamedNativeQuery(name = "channel.getAlacarteList", query = "SELECT c.channel_id as packageid, c.channel_name as productname, c.product_id as orderid FROM channel AS c JOIN package_master AS pm ON pm.reference_id = c.channel_id WHERE pm.is_delete = 0 GROUP BY c.channel_id, c.channel_name, c.product_id", resultSetMapping = "Mapping.GetAlacarteList")
@SqlResultSetMapping(name = "Mapping.GetAlacarteList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "packageid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "orderid", type = Integer.class),

		}) })

@NamedNativeQuery(name = "channel.getOperatorListByProductid", query = " select case when (operator_list IS NULL OR operator_list = '' OR operator_list = 'null') THEN 0 ELSE operator_list END AS operatorlist from channel where channel_id=:productid", resultSetMapping = "Mapping.GetAlacarteOperatorList")
@SqlResultSetMapping(name = "Mapping.GetAlacarteOperatorList", classes = {
		@ConstructorResult(targetClass = PackageMasterDTO.class, columns = {
				@ColumnResult(name = "operatorlist", type = String.class),

		}) })

//@NamedNativeQuery(name = "channel.getNotInSubscribedChannelListBySubscribernew", query = "SELECT cm.category_name AS categoryname,ctm.channel_type_name AS channeltypename,c.category_id AS categoryid, c.channel_type_id as channeltypeid,pm.id AS pid,c.channel_id AS channel_id, c.product_id AS product_id, pm.cas_product_id AS casproductid,c.service_id AS service_id,c.broadcaster_id AS broadcasterid, bm.broadcaster_name AS broadcastername, c.channel_name AS channel_name,ROUND(pm.rate, 2) AS rate,ROUND(pm.tax, 2) AS tax,ROUND(pm.lco_commission, 2) AS lcocommission,ROUND((pm.rate + pm.tax), 2) AS customeramount,ROUND(pm.mso_amount, 2) AS lcoamount FROM channel AS c JOIN package_master AS pm ON pm.reference_id = c.channel_id JOIN  broadcaster_master AS bm ON bm.id = c.broadcaster_id JOIN  category_master AS cm ON cm.id = c.category_id JOIN channel_type_master AS ctm ON ctm.id = c.channel_type_id WHERE c.channel_id NOT IN (:channellist) AND c.isactive = 1 AND pm.type = 3 AND pm.cas_type = :castype AND c.inr_amt > 0 AND FIND_IN_SET(c.channel_id, :productlist) ORDER BY  bm.broadcaster_name, c.channel_name", resultSetMapping = "Mapping.getNotInSubscribedChannelListBySubscriber")
@NamedNativeQuery(name = "channel.getNotInSubscribedChannelListBySubscribernew", query = "SELECT cm.category_name AS categoryname,ctm.channel_type_name AS channeltypename,c.category_id AS categoryid, c.channel_type_id as channeltypeid,pm.id AS pid,c.channel_id AS channel_id, c.product_id AS product_id, pm.cas_product_id AS casproductid,c.service_id AS service_id,c.broadcaster_id AS broadcasterid, bm.broadcaster_name AS broadcastername, c.channel_name AS channel_name,ROUND(pm.rate, 2) AS rate,ROUND(pm.tax, 2) AS tax,ROUND(pm.lco_commission, 2) AS lcocommission,ROUND((pm.rate + pm.tax), 2) AS customeramount,ROUND(pm.mso_amount, 2) AS lcoamount FROM channel AS c JOIN package_master AS pm ON pm.reference_id = c.channel_id JOIN  broadcaster_master AS bm ON bm.id = c.broadcaster_id JOIN  category_master AS cm ON cm.id = c.category_id JOIN channel_type_master AS ctm ON ctm.id = c.channel_type_id left join (select channel_id from channel where find_in_set(channel_id,:channellist)) excluded on excluded.channel_id=c.channel_id WHERE excluded.channel_id is null  AND c.isactive = 1 AND pm.type = 3 AND pm.cas_type = :castype AND c.inr_amt > 0 AND FIND_IN_SET(c.channel_id, :productlist) ORDER BY  bm.broadcaster_name, c.channel_name", resultSetMapping = "Mapping.getNotInSubscribedChannelListBySubscriber")
@SqlResultSetMapping(name = "Mapping.getNotInSubscribedChannelListBySubscriber", classes = {
		@ConstructorResult(targetClass = ChannelDTO.class, columns = {
				@ColumnResult(name = "categoryname", type = String.class),
				@ColumnResult(name = "channeltypename", type = String.class),
				@ColumnResult(name = "categoryid", type = Integer.class),
				@ColumnResult(name = "channeltypeid", type = Integer.class),
				@ColumnResult(name = "pid", type = Integer.class),
				@ColumnResult(name = "channel_id", type = Integer.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "service_id", type = Integer.class),
				@ColumnResult(name = "broadcasterid", type = Integer.class),
				@ColumnResult(name = "broadcastername", type = String.class),
				@ColumnResult(name = "channel_name", type = String.class),
				@ColumnResult(name = "rate", type = Double.class), @ColumnResult(name = "tax", type = Double.class),
				@ColumnResult(name = "lcocommission", type = Double.class),
				@ColumnResult(name = "customeramount", type = Double.class),
				@ColumnResult(name = "lcoamount", type = Double.class),

		}) })

@NamedNativeQuery(name = "channel.getLocalChannelList", query = "SELECT channel_id as channelid,channel_name as channelname,service_id as serviceid,product_id FROM  channel WHERE broadcaster_id = :broadcasterid AND isactive = 1 AND service_id NOT IN (SELECT service_id FROM payment_channel) order by channel_name", resultSetMapping = "Mapping.GetLocalList")
@SqlResultSetMapping(name = "Mapping.GetLocalList", classes = {
		@ConstructorResult(targetClass = channel.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "product_id", type = Integer.class),

		}) })
//
@NamedNativeQuery(name = "channel.GetAllCasChannelByBroadcasterId", query = "select c.channel_id as channelid,ucase(c.channel_name) as channelname,pm.cas_type as castype,ucase(ca.cas_name) as casname from channel c,package_master pm,cas_master ca where c.isactive=true and c.broadcaster_id=:bid and pm.is_delete=false and pm.is_active=true and pm.reference_id=c.channel_id and pm.type=3 and ca.id=pm.cas_type  and ca.isactive=1 order by channel_name", resultSetMapping = "Mapping.getchannellist")
@SqlResultSetMapping(name = "Mapping.getchannellist", classes = {
		@ConstructorResult(targetClass = channel.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "casname", type = String.class),

		}) })

@NamedNativeQuery(name = "channel.getAllFtaChannels", query = "select channel_id as channelid,channel_name as channelname,service_id as serviceid,bm.broadcaster_name as broadcastername,product_id,inr_amt as inramount  from channel ch join broadcaster_master bm on bm.id=ch.broadcaster_id where find_in_set(channel_id,:chanlist) and inr_amt=0  order by broadcaster_name", resultSetMapping = "Mapping.MappinAllLocalChannels")
@NamedNativeQuery(name = "channel.getAllChannels", query = "select channel_id as channelid,channel_name as channelname,service_id as serviceid,bm.broadcaster_name as broadcastername,product_id,round(inr_amt) as inramount from channel ch join broadcaster_master bm on bm.id=ch.broadcaster_id where find_in_set(channel_id,:chanlist)", resultSetMapping = "Mapping.MappinAllLocalChannels")
@SqlResultSetMapping(name = "Mapping.MappinAllLocalChannels", classes = {
		@ConstructorResult(targetClass = channel.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "broadcastername", type = String.class),
				@ColumnResult(name = "product_id", type = Integer.class),
				@ColumnResult(name = "inramount", type = Double.class),

		}) })

//@NamedNativeQuery(name = "channel.getAlacartelistByCastype", query = "select pm.cas_product_id casproductid,pm.product_name as productname,ch.channel_name as channelname,ch.inr_amt as rate,pm.type as type,pm.is_active as isactive,ch.service_id as serviceid from package_master as pm join channel as ch on ch.channel_id=pm.reference_id where pm.type=3 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetallalacarteChannels")
@NamedNativeQuery(name = "channel.getAlacartelistByCastype", query = "select pm.cas_product_id casproductid,pm.product_name as productname,ch.channel_name as channelname,ch.inr_amt as rate,pm.type as type,pm.is_active as isactive,ch.service_id as serviceid,coalesce(bm.broadcaster_name,'-') as broadcastername from package_master as pm join channel as ch on ch.channel_id=pm.reference_id  join broadcaster_master bm on bm.id=ch.broadcaster_id where pm.type=3 and pm.cas_type=:castype", resultSetMapping = "Mapping.GetallalacarteChannels")
@SqlResultSetMapping(name = "Mapping.GetallalacarteChannels", classes = {
		@ConstructorResult(targetClass = AlacarteDTO.class, columns = {
				@ColumnResult(name = "casproductid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "rate", type = Double.class), 
				@ColumnResult(name = "type", type = Integer.class),
				@ColumnResult(name = "isactive", type = Boolean.class),
				@ColumnResult(name = "serviceid", type = Integer.class),
				@ColumnResult(name = "broadcastername", type = String.class)

		}) })

@NamedNativeQuery(name = "channel.getchannelId", query = " select c.channel_id as channelid,c.channel_name as channelname,c.inr_amt as inramount,b.broadcaster_name as broadcastername from channel c join broadcaster_master b on b.id=c.broadcaster_id where c.channel_id=:channelid", resultSetMapping = "Mapping.GetChanneldetails")
@SqlResultSetMapping(name = "Mapping.GetChanneldetails", classes = {
		@ConstructorResult(targetClass = channel.class, columns = {
				@ColumnResult(name = "channelid", type = Integer.class),
				@ColumnResult(name = "channelname", type = String.class),
				@ColumnResult(name = "inramount", type = Double.class),
				@ColumnResult(name = "broadcastername", type = String.class)

		}) })

@NamedNativeQuery(name = "channel.getAllAlacarteList", query = "select c.channel_id as productid,ucase(c.channel_name) as productname,ucase(ca.cas_name) as casname,pm.cas_type as castype,0 as days,0 as count1,0 as count2,0 as count3,0 as count4,0 as count5,0 as count6,0 as count7,0 as count8,0 as count9,0 as count10,0 as count11 from channel c join package_master pm on pm.reference_id=c.channel_id join cas_master ca on ca.id=pm.cas_type where pm.is_delete=false and pm.is_active=true and c.isactive=true and pm.type=3 order by channel_name ", resultSetMapping = "Mapping.GetChannelAgeingDetails")
@SqlResultSetMapping(name = "Mapping.GetChannelAgeingDetails", classes = {
		@ConstructorResult(targetClass = ChannelAgeingDTO.class, columns = {
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "count1", type = Integer.class),
				@ColumnResult(name = "count2", type = Integer.class),
				@ColumnResult(name = "count3", type = Integer.class),
				@ColumnResult(name = "count4", type = Integer.class),
				@ColumnResult(name = "count5", type = Integer.class),
				@ColumnResult(name = "count6", type = Integer.class),
				@ColumnResult(name = "count7", type = Integer.class),
				@ColumnResult(name = "count8", type = Integer.class),
				@ColumnResult(name = "count9", type = Integer.class),
				@ColumnResult(name = "count10", type = Integer.class),
				@ColumnResult(name = "count11", type = Integer.class),

		}) })

@NamedNativeQuery(name = "channel.getAllBaseList", query = "select pm.id  as productid, ucase(pm.product_name) as productname,ucase(ca.cas_name) as casname,pm.cas_type as castype,0 as days,0 as count1,0 as count2,0 as count3,0 as count4,0 as count5,0 as count6,0 as count7,0 as count8,0 as count9,0 as count10,0 as count11,pm.type from package_master pm join cas_master ca on ca.id=pm.cas_type  where  pm.is_delete=false and pm.is_active=true and  pm.type in (1,2) order by pm.product_name", resultSetMapping = "Mapping.GetPackageAgeingDetails")
@SqlResultSetMapping(name = "Mapping.GetPackageAgeingDetails", classes = {
		@ConstructorResult(targetClass = ChannelAgeingDTO.class, columns = {
				@ColumnResult(name = "productid", type = Integer.class),
				@ColumnResult(name = "productname", type = String.class),
				@ColumnResult(name = "casname", type = String.class),
				@ColumnResult(name = "castype", type = Integer.class),
				@ColumnResult(name = "days", type = Integer.class),
				@ColumnResult(name = "count1", type = Integer.class),
				@ColumnResult(name = "count2", type = Integer.class),
				@ColumnResult(name = "count3", type = Integer.class),
				@ColumnResult(name = "count4", type = Integer.class),
				@ColumnResult(name = "count5", type = Integer.class),
				@ColumnResult(name = "count6", type = Integer.class),
				@ColumnResult(name = "count7", type = Integer.class),
				@ColumnResult(name = "count8", type = Integer.class),
				@ColumnResult(name = "count9", type = Integer.class),
				@ColumnResult(name = "count10", type = Integer.class),
				@ColumnResult(name = "count11", type = Integer.class),
				@ColumnResult(name="type",type = Integer.class)

		}) })



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "channel", uniqueConstraints = { @UniqueConstraint(columnNames = "channel_name") })
public class channel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "channel_id")
	private int channelid;
	@NotNull
	@Column(name = "channel_name")
	private String channelname;
	@Column(name = "channel_logo")
	private String channellogo;
	@Column(name = "channel_freq")
	@NotNull
	private double channelfrequency = 0.00;
	@Column(name = "channel_desc")
	@NotNull
	private String channeldescription;
	@NotNull
	@Column(name = "t_id")
	private int tsid = 0;
	@NotNull
	@Column(name = "service_id")
	private int serviceid = 0;
	@NotNull
	@Column(name = "broadcaster_rate")
	private int broadcasterrate = 0;
	@NotNull
	@Column(name = "broadcaster_id")
	private int broadcasterid = 0;
	@NotNull
	@Column(name = "category_id")
	private int categoryid = 0;
	@NotNull
	@Column(name = "distributor_id")
	private int distributorid = 0;
	@NotNull
	@Column(name = "inr_amt")
	private double inramount = 0.00;
	@NotNull
	@Column(name = "channel_type_id")
	private int channeltypeid = 0;
	@Column(name = "mso_id")
	private Integer msoid = 0;
	@NotNull
	private boolean ispaid = false;
	@NotNull
	@Column(name = "product_id")
	private int product_id = 0;
	@Column(name = "isactive")
	private boolean isactive = true;
	@Column(name = "created_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String createddate;
	@Column(name = "updated_date")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private String updated_date;
	@Column(name = "operator_list")
	private String operatorlist;
	@Transient
	private String statusdisplay;
	@Transient
	private String role;
	@Transient
	private String username;
	@Transient
	private String broadcastername;
	@Transient
	private String categoryname;
	@Transient
	private String channeltypename;
	@Transient
	private String distributorname;
	@Transient
	private String filepath;
	@Transient
	private int castype;
	@Transient
	private String casname;

	public channel(String channelname, double channelfrequency, int tsid, int serviceid, int broadcasterid,
			int categoryid, int distributorid, double inramount, int channeltypeid, boolean isactive,
			String createddate, int product_id, String channeldescription,String operatorlist) {
		super();
//		System.out.println("testing((((((((((((((((((((((((" + channelname);
		this.channelname = channelname;
		this.channelfrequency = channelfrequency;
		this.tsid = tsid;
		this.serviceid = serviceid;
		this.broadcasterid = broadcasterid;
		this.categoryid = categoryid;
		this.distributorid = distributorid;
		this.inramount = inramount;
		this.channeltypeid = channeltypeid;
		this.product_id = product_id;
		this.isactive = isactive;
		this.createddate = createddate;
		this.channeldescription = channeldescription;
		this.operatorlist=operatorlist;
	}

	public channel(String channelname, double channelfrequency, int tsid, int serviceid, int broadcasterid,
			int categoryid, int distributorid, double inramount, int channeltypeid, boolean isactive,
			String createddate, int product_id, String channeldescription, boolean ispaid, String operatorlist) {
		super();
//		System.out.println("testing______" + channelname);
		this.channelname = channelname;
		this.channelfrequency = channelfrequency;
		this.tsid = tsid;
		this.serviceid = serviceid;
		this.broadcasterid = broadcasterid;
		this.categoryid = categoryid;
		this.distributorid = distributorid;
		this.inramount = inramount;
		this.channeltypeid = channeltypeid;
		this.product_id = product_id;
		this.isactive = isactive;
		this.createddate = createddate;
		this.channeldescription = channeldescription;
		this.ispaid = ispaid;
		this.operatorlist = operatorlist;
	}

	public channel(String channelname, double channelfrequency, int tsid, int serviceid, int broadcasterid,
			int categoryid, int distributorid, double inramount, int channeltypeid, boolean isactive,
			String updated_date, int product_id, String channeldescription, int channelid, String operatorlist) {
		super();
//		System.out.println("testing((((((((((((((((((((((((" + channelname);
		this.channelname = channelname;
		this.channelfrequency = channelfrequency;
		this.tsid = tsid;
		this.serviceid = serviceid;
		this.broadcasterid = broadcasterid;
		this.categoryid = categoryid;
		this.distributorid = distributorid;
		this.inramount = inramount;
		this.channeltypeid = channeltypeid;
		this.product_id = product_id;
		this.isactive = isactive;
		this.updated_date = updated_date;
//		this.createddate = createddate;
		this.channeldescription = channeldescription;
		this.channelid = channelid;
		this.operatorlist = operatorlist;
	}

	public channel(int channelid, String channelname, int serviceid, int product_id) {
		super();
		this.channelid = channelid;
		this.channelname = channelname;
		this.serviceid = serviceid;
		this.product_id = product_id;
	}

	public channel(int channelid, String channelname, int castype, String casname) {
		super();
		this.channelid = channelid;
		this.channelname = channelname;
		this.castype = castype;
		this.casname = casname;

	}

	public channel(int channelid, String channelname, int serviceid, String broadcastername, int product_id,
			double inramount) {
		super();
		this.channelid = channelid;
		this.channelname = channelname;
		this.serviceid = serviceid;
		this.product_id = product_id;
		this.broadcastername = broadcastername;
		this.inramount = inramount;
	}

	public channel(int channelid, String channelname, double inramount, String broadcastername) {
		super();
		this.channelid = channelid;
		this.channelname = channelname;
		this.broadcastername = broadcastername;
		this.inramount = inramount;
	}

}
