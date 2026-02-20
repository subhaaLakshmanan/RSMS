package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.models.BulkServiceHistory;

import javax.transaction.Transactional;

@Repository
public interface BulkServiceHistoryRepository extends JpaRepository<BulkServiceHistory, Integer> {
	@Query(nativeQuery = true)
	List<BulkServiceDTO> getFirstimeActivationFilterlist(String remarks, String date);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO> getFirstimeActivationFilterlistUsername(String remarks, String date,String username);
	
	

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getFirstTimeActivationRefresh(String remarks);

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getDeactivationFilterlist(String remarks, String date);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO> getDeactivationFilterlistUsername(String remarks, String date,String username);
	
	

	@Query(nativeQuery = true)
	List<BulkServiceDTO> getDeactivationRefresh(String remarks);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkAddonFilterList(String remarks,String date);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkAddonRefreshList(String remarks);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkAddonAlacareRemovefilterList(String remarks,String date);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkAddonAlacareRemoveRefreshList(String remarks);
	
	@Query(value="SELECT * FROM bulk_service_history WHERE remarks LIKE :remarks  AND smartcard = :smartcard ORDER BY id DESC LIMIT 1",nativeQuery = true)
	BulkServiceHistory getBulkServiceHistoryBySmartcardAndRemarks(String smartcard,String remarks);
	
	@Query(value="select max(id) id from bulk_service_history where remarks like :remarks and smartcard=:smartcard",nativeQuery = true)
	int getMaxIdFromBulkServiceHistory(String smartcard,String remarks);
	
	@Modifying
	@Transactional
	@Query(value="Update  bulk_service_history set status = :status,updated_date = now() where id=:id",nativeQuery = true)
	int updateBulkAddonServiceStatus(String status,int id);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkSubscriberExtendFilterList(String remarks,String date);
	
	
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkSubscriberExtendFilterListUsername(String remarks,String date,String username);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getBulkSubscriberExtendRefreshList(String remarks);
	
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getReactivateFilterlist(String remarks,String date);
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getReactivateFilterlistUsername(String remarks,String date,String username);
	
	
	
	@Query(nativeQuery = true)
	List<BulkServiceDTO>getReactivateRefresh(String remarks);
	
	@Modifying
	@Transactional
	@Query(value="Update  bulk_service_history set status =:status,updated_date = now(),extend_date =:extendate where id=:id",nativeQuery = true)
	Integer UpdateBulksubscriptionStatus(String status,String extendate,int id);
	
	@Modifying
	@Transactional
	@Query(value="Update  bulk_service_history set status =:status,updated_date = now(),extend_date =:extendate,adding_package_id=:packageid where id=:id",nativeQuery = true)
	Integer UpdateBulkActivationStatus(String status,String extendate,int id,String packageid);
	
	
	
	@Query(value="select id,smartcard,package_id,adding_package_id,days,role,username from bulk_service_history where  remarks = :remarks and status='Initiated' order by id desc limit 100",nativeQuery=true)
	List<Map<String,Object>>getFirstTimeActivationList(String remarks);
	
	@Modifying
	@Transactional
	@Query(value="Update  bulk_service_history set status =:status,updated_date = now(),days=:days,adding_package_id=:packageid where id=:id",nativeQuery = true)
	Integer UpdateBulkDeactivationStatus(String status,int id,int days,String packageid);
	
	
	@Modifying
	@Transactional
	@Query(value="Update  bulk_service_history set status =:status,updated_date = now() where id=:id",nativeQuery = true)
	Integer UpdateBulkCancelStatus(String status,int id);
	
}
