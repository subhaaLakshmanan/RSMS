package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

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

	@Query(value = "select count(*) as count from channel where product_id=:productid or service_id=:serviceid", nativeQuery = true)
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

	@Query(value = "select*from channel where isactive=true", nativeQuery = true)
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
}
