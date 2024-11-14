package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.TaxMaster;

@Repository
public interface TaxMasterRepository extends JpaRepository<TaxMaster, Integer> {
	@Query(value = "select round(sum(percentage),2) as count from tax_mst where is_delete=false and tax_type='ALL PRODUCT'", nativeQuery = true)
	double gettaxpercentage();

	@Query(value = "select coalesce(round(sum(percentage),2),0) as count from tax_mst where is_delete=false and tax_type='PAYMENT LOCAL CHANNEL'", nativeQuery = true)
	double getLocalChannelPercentage();
	
	@Query(nativeQuery = true)
	List<TaxMaster>getAllTaxMasterList();
	
	@Query(nativeQuery = true)
	TaxMaster getTaxMasterById(int id);
	
	@Query(value="select count(*) as count from tax_mst where tax_name=:taxname and tax_type=:taxtype",nativeQuery = true)
	Integer getCountByTaxNameAndTaxType(String taxname,String taxtype);
	
	@Query(value="select count(*) as count from tax_mst where tax_name=:taxname and tax_type=:taxtype and id!=:id",nativeQuery = true)
	Integer getCountByTaxNameAndTaxTypeAndId(String taxname,String taxtype,int id);
	
	@Modifying
	@Transactional
	@Query(value="update tax_mst set is_delete=:isdelete where id=:id",nativeQuery = true)
	Integer updateIsdelete(int id,boolean isdelete);
}
