package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AlacarteDTO;
import com.ridsys.rsms.DTO.ChannelAgeingDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.models.channel;

import javax.transaction.Transactional;

@Repository
public interface ChannelRepository extends JpaRepository<channel, Integer> {
	@Query(value = "select count(*) as count from channel where product_id=:productid", nativeQuery = true)
	int getcountbyProductid(int productid);

	@Query(value = "select channel_id from channel order by channel_id desc limit 1", nativeQuery = true)
	int getchanlastid();

	@Query(value = "select count(*) as count from channel where channel_name=:channelname", nativeQuery = true)
	int getcountbychanname(String channelname);

	@Query(value = "update channel set channel_logo=:chanlogo where channel_id=:id", nativeQuery = true)
	boolean updatechanlogo(String chanlogo, int id);

	@Query(value = "select count(*) as count from channel where service_id=:serviceid", nativeQuery = true)
	Integer getcountbyServiceid(int serviceid);

	@Query(value = "select count(*) as count from channel where channel_name=:channelname and channel_id!=:id", nativeQuery = true)
	int getcountbychannelnameId(String channelname, int id);

	@Query(value = "select count(*) as count from channel where service_id=:serviceid and channel_id!=:id", nativeQuery = true)
	int getcountbyServiceidId(int serviceid, int id);

	@Query(value = "select count(*) as count from channel where product_id=:productid and channel_id!=:id", nativeQuery = true)
	int getcountbyProductId(int productid, int id);

	@Query(value = "select coalesce((select count(*) as count from channel where product_id=:productid or service_id=:serviceid),0) as count", nativeQuery = true)
	int getcountbyProductService(int serviceid, int productid);

	@Query(value = "select * from channel where channel_id=:chanid", nativeQuery = true)
	channel getbyChannelid(int chanid);

	@Query(value = "select count(*) as count from channel where service_id=:serviceid and inr_amt=:rate", nativeQuery = true)
	Integer getcountbyServiceRate(int serviceid, double rate);

	@Query(value = "select * from channel where service_id=:serviceid and isactive=:activevalue", nativeQuery = true)
	channel getdatabyServiceid(int serviceid, boolean activevalue);

	@Modifying
	@Transactional
	@Query(value = "update channel set inr_amt=:rate,updated_date=now() where service_id=:serviceid", nativeQuery = true)
	Integer updaterateServiceId(int serviceid, double rate);

	@Query(nativeQuery = true)
	List<ChannelDTO> getallchannelbyActive(boolean active);

	@Query(nativeQuery = true)
	List<ChannelDTO> getallchannels();
	
	@Query(nativeQuery = true)
	List<ChannelDTO> getallChannelsForOperator(String productlist);

	@Query(nativeQuery = true)
//List<ChannelDTO> getallFtachannels(boolean active,String channelist,double rate);
	List<ChannelDTO> getallFtachannels(boolean active, double rate, int packageid);

	@Query(nativeQuery = true)
//List<ChannelDTO> getallPaidchannels(boolean active,String channelist,double rate);
	List<ChannelDTO> getallPaidchannels(boolean active, double rate, int packageid);

	@Query(nativeQuery = true)
//List<ChannelDTO> getallChannels(boolean active,String channelist);
	List<ChannelDTO> getallChannels(boolean active, int packageid);

	@Query(value = "select count(*) as count from channel where channel_id=:channelid", nativeQuery = true)
	int getcountChannelId(int channelid);

//@Query(value="select channel_id,channel_name,service_id,product_id,inr_amt from channel where broadcaster_id=:broadcasterid and channel_id not in(:alllist) and isactive=1",nativeQuery = true)
	@Query(nativeQuery = true)
	List<ChannelDTO> getalacarteList(String alllist, int broadcasterid);

	@Query(nativeQuery = true)
	List<ChannelDTO> getalacartelistbychan(String alllist);

	@Query(nativeQuery = true)
	List<ChannelDTO> getAddedalacartelistbychan(String chanlist, String addonlist);

	@Query(nativeQuery = true)
	List<ChannelDTO> getchanneldetails(String chanlist);
	
	@Query(nativeQuery = true,value="select group_concat(channel_id) as channel_name from channel where find_in_set(channel_id,:chanlist) and find_in_set(channel_id,:newchanlist)")
	String getExistChannelId(String chanlist,String newchanlist);

	@Query(nativeQuery = true)
	List<ChannelDTO> getChannelDetails(String chanlist);

	@Query(value = "select count(channel_id) as count from channel where find_in_set(channel_id,:chanlist) and inr_amt>:rate", nativeQuery = true)
	int getcountbychanlist(String chanlist, double rate);

	@Query(value = "select count(channel_id) as count from channel where find_in_set(channel_id,:chanlist)  and inr_amt = :rate", nativeQuery = true)
	int getcountbyFtachanlist(String chanlist, double rate);

	@Modifying
	@Transactional
	@Query(value = "update channel set isactive=:activevalue,updated_date=now() where channel_id=:id", nativeQuery = true)
	void updatechannel(int id, boolean activevalue);

	@Query(nativeQuery = true)
	ChannelDTO getchanneldetailsbyId(int chanid);

	@Query(nativeQuery = true)
	List<PackageMasterDTO> getAlacarteList();

	@Query(nativeQuery = true)
	String getOperatorListByProductid(int productid);

	@Modifying
	@Transactional
	@Query(value = "update channel set operator_list=:oplist where channel_id=:productid", nativeQuery = true)
	int updateChannelOplist(int productid, String oplist);

	@Query(value = "select*from channel where isactive=true order by channel_name", nativeQuery = true)
	List<channel> getActiveChannellist();

	@Query(value = "select*from channel where channel_id=:channelid", nativeQuery = true)
	channel getChannelBychannelId(int channelid);

	@Query(value = "select coalesce(group_concat(channel_id),'0') as id from channel", nativeQuery = true)
	String getChannelIds();

	@Query(value = "select coalesce(group_concat(channel_id),'0') as id from channel where operator_list not like :operatorid", nativeQuery = true)
	String getChannelIdByOperatorid(String operatorid);

	@Query(nativeQuery = true)
	List<ChannelDTO> getNotInSubscribedChannelListBySubscribernew(int castype, String productlist, String channellist);

	@Query(nativeQuery = true)
	List<channel> getLocalChannelList(int broadcasterid);

	@Query(value = "select count(channel_id) as count from channel where isactive=1 and inr_amt>0", nativeQuery = true)
	Integer getAllPayChannelCount();

	@Query(value = "select count(channel_id) as count from channel where isactive=1 and inr_amt=0", nativeQuery = true)
	Integer getAllFtaChannelCount();

	@Query(value = "select * from channel where service_id=:serviceid", nativeQuery = true)
	channel getByServiceid(int serviceid);
	
	@Modifying
	@Transactional
	@Query(value = "update channel set product_id=:orderid where channel_id=:channelid", nativeQuery = true)
	int updateChannelProductid(int orderid, int channelid);
	
	@Query(value = "SELECT IFNULL(GROUP_CONCAT(channel_name, ''), '') AS channel_name  FROM channel  WHERE broadcaster_id=:broadcasterid and  FIND_IN_SET(channel_id,:referenceid) > 0", nativeQuery = true)
	String Channelnamefindinset(int broadcasterid,String referenceid);
	
	@Query(value = "select group_concat(channel_name) as channel_name from channel where  FIND_IN_SET(channel_id,:channelid)", nativeQuery = true)
	String Channelname(String channelid);
	
	@Query(nativeQuery = true)
	List<channel> GetAllCasChannelByBroadcasterId(int bid);
	
	@Query(value = "SELECT COALESCE(GROUP_CONCAT(channel_name), 'NO CHANNEL') AS channel_name FROM channel WHERE channel_id IN (:refid) and isactive=1", nativeQuery = true)
	String getChannelNameByRefId(String refid);
	
	@Query(value = "select coalesce(group_concat(channel_id),'0') as id  from channel where broadcaster_id=:broadcasterid", nativeQuery = true)
	String getChannelListByBroadcasterId(int broadcasterid);
	
	@Query(nativeQuery = true)
	List<channel>getAllFtaChannels(String chanlist);
	
	@Query(nativeQuery = true)
	List<channel>getAllChannels(String chanlist);
	
	@Query(nativeQuery = true)
	List<AlacarteDTO> getAlacartelistByCastype(int castype);
	
	@Query(value="select group_concat(channel_id,'') as channel_id from channel  where channel_id in  (select reference_id from combo_packages where package_type=2 and package_id in(select package_id from packages where order_id=:orderid))",nativeQuery = true)
	String getComboAlacarteChannel(int orderid);
	
	
	@Query(value="select coalesce((group_concat(c.channel_id,'')),'0') as channel_id from channel as c,alacarte as a where a.channel_id=c.channel_id and a.smartcard=:smartcard and a.expiry_date>now()",nativeQuery = true)
	String getAlacarteChannelsBySmartcard(String smartcard);
	
	@Query(value = "select*from channel where isactive=true and channel_id=:channelid", nativeQuery = true)
	channel getChannellist(int channelid);
	
	@Query(nativeQuery = true)
	channel getchannelId(int channelid);
	
	@Query(value = "select group_concat(channel_name) as channel_name from channel where  FIND_IN_SET(channel_id,:channelid) and FIND_IN_SET(channel_id,:chanlist)", nativeQuery = true)
	String ChannelnameByChanlist(String channelid,String chanlist);
	
	@Query(value="select*from channel where find_in_set(channel_id,:channelid)",nativeQuery = true)
	List<channel> getChannellistByChannId(String channelid);
	
	@Query(nativeQuery = true)
	List<ChannelAgeingDTO>getAllAlacarteList();
	
	@Query(nativeQuery = true)
	List<ChannelAgeingDTO>getAllBaseList();
	
	@Query(value = "select coalesce(group_concat(product_id),'0') as product_id from channel where channel_id in :channelid and isactive=true", nativeQuery = true)
	String getProductListByChannelid(List<Integer> channelid);
	
	@Query(value = "select*from channel where product_id=:channelid and isactive=true", nativeQuery = true)
	channel getChannelActiveByProductid(int channelid);

	@Query(value="SELECT GROUP_CONCAT(CONCAT(channel_name, '-(', channel_id, ')')) AS formatted_name FROM channel WHERE channel_id IN :productid",nativeQuery = true)
	String getChannelNameByProductid(List<Integer> productid);
	
	@Query(value = "select*from channel  order by channel_name", nativeQuery = true)
	List<channel> getAllChannellist();
	
	@Query(nativeQuery = true)
	List<ChannelDTO>getAllOperatorFtachannels(String productlist);
	
	@Query(nativeQuery = true)
	List<ChannelDTO>getAllOperatorPaychannels(String productlist);
	
	
}
