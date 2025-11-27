package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PackageMasterUpdateHistory;


@Repository
public interface PackageMasterUpdateHistoryRepository extends JpaRepository<PackageMasterUpdateHistory, Integer>{

	@Query(value="select package_id as packageid,coalesce(product_name_pre,'-') as productnamepre,log_date,coalesce(product_name_cur,'-') as productnamecur,coalesce(cas_type_cur,0) as castypecur,coalesce(reference_id_pre,'-') as referenceidpre,coalesce(reference_id_cur,'-') as referenceidcur,coalesce(rate_pre,0) as ratepre,coalesce(rate_cur,0) as ratecur,coalesce(cas_product_id_pre,0) as casproductpre,coalesce(cas_product_id_cur,0) as casproductcur,coalesce(round(lco_commission_pre,2),0) as lcocommissionpre,coalesce(round(lco_commission_cur,2),0) as lcocommissioncur from package_master_update_history where date(log_date) between :fromdate and :todate",nativeQuery = true)
	List<Map<String, Object>>getPackageReferenceDetailsByFrAndToDate(String fromdate,String todate);
	
	@Query(value="select package_id as packageid,coalesce(product_name_pre,'-') as productnamepre,log_date,coalesce(product_name_cur,'-') as productnamecur,coalesce(cas_type_cur,0) as castypecur,coalesce(reference_id_pre,'-') as referenceidpre,coalesce(reference_id_cur,'-') as referenceidcur,coalesce(rate_pre,0) as ratepre,coalesce(rate_cur,0) as ratecur,coalesce(cas_product_id_pre,0) as casproductpre,coalesce(cas_product_id_cur,0) as casproductcur,coalesce(round(lco_commission_pre,2),0) as lcocommissionpre,coalesce(round(lco_commission_cur,2),0) as lcocommissioncur from package_master_update_history where date(log_date) between :fromdate and :todate and type_cur=:type",nativeQuery = true)
	List<Map<String, Object>>getPackageReferenceDetaislByFrTodateAndType(String fromdate,String todate,int type);
	
}
