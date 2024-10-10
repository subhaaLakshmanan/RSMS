package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.TaxMaster;
@Repository
public interface TaxMasterRepository extends JpaRepository<TaxMaster, Integer> {
@Query(value="select round(sum(percentage),2) as count from tax_mst where is_delete=false and tax_type='ALL PRODUCT'",nativeQuery = true)
double gettaxpercentage();

@Query(value="select coalesce(round(sum(percentage),2),0) as count from tax_mst where is_delete=false and tax_type='PAYMENT LOCAL CHANNEL'",nativeQuery = true)
double getLocalChannelPercentage();
}
