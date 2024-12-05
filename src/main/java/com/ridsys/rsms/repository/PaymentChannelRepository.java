package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.PaymentChannelDTO;
import com.ridsys.rsms.models.PaymentChannel;

import javax.transaction.Transactional;
@Repository
public interface PaymentChannelRepository extends JpaRepository<PaymentChannel, Long>{

	@Query(nativeQuery = true)
	List<PaymentChannelDTO>getAllPaymentChannelList();
		
	@Query(nativeQuery = true)
	PaymentChannelDTO getPaymentChannelBySeriviceId(int serviceid);
	
	@Query(value="select*from payment_channel where id=:id",nativeQuery = true)
	PaymentChannel getPayChanById(Long id);
	
	@Query(value="select if(expiry_date is null,now(),expiry_date) as expiry_date from payment_channel where operator_id=:operatorid and service_id=:serviceid",nativeQuery = true)
	String getPaymentChannelExpirydate(int operatorid,int serviceid);
	
	@Modifying
	@Transactional
	@Query(value="update payment_channel set updated_date=:updateddate,expiry_date=:expirydate where id =:id",nativeQuery = true)
	int updatePaymentChannelDate(String updateddate,String expirydate,Long id);
	
	@Modifying
	@Transactional
	@Query(value="update payment_channel set isactive=:isactive,updated_date=:updateddate,expiry_date=:expirydate where id =:id",nativeQuery = true)
	int updateExpiryDateBoss(boolean isactive,String updateddate,String expirydate,int id);
}
