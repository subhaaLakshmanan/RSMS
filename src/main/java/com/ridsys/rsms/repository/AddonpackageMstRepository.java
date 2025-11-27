package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddonpackageMst;

import javax.transaction.Transactional;

@Repository
public interface AddonpackageMstRepository extends JpaRepository<AddonpackageMst, Integer> {
	@Query(value = "select * from addonpackage_mst where smartcard=:smartcard order by id desc limit 1", nativeQuery = true)
	AddonpackageMst getBySmartcard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage_mst set expiry_date =:expirydate ,is_recuring=:isrecurring where smartcard=:smartcard and package_id =:packageid", nativeQuery = true)
	int update_Expirydate(String smartcard, String expirydate, boolean isrecurring, int packageid);

//this method available in twice but isrecurring is available
	@Query(value = "select count(id)  as count from addonpackage_mst where smartcard=:smartcard and package_id=:packageid and is_active=true", nativeQuery = true)
	int get_count_smartcard_packid(String smartcard, int packageid);

	@Query(value = "select * from addonpackage_mst where smartcard=:smartcard and package_id=:packageid and is_active=true", nativeQuery = true)
	AddonpackageMst getBySubId_PackageId(String smartcard, int packageid);

	@Query(value = "SELECT COUNT(pm.id) AS count FROM package_master AS pm JOIN addonpackage_mst AS am ON pm.id = am.package_id JOIN addonpackage AS ap ON ap.order_id = pm.reference_id WHERE am.castype = pm.cas_type AND am.smartcard = :smartcard AND ((:status = 0 AND am.expiry_date < NOW()) OR (:status = 1 AND am.expiry_date > NOW()))", nativeQuery = true)
	int getAddonCountBySmartcardStatus(String smartcard, int status);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage_mst set expiry_date =:expirydate where smartcard=:smartcard and package_id =:packageid", nativeQuery = true)
	int update_Expirydate(String smartcard, String expirydate, int packageid);

	@Query(value = " select pm.cas_product_id as orderid from package_master as pm join addonpackage_mst am on am.package_id=pm.id where am.smartcard=:smartcard and pm.type=2 and pm.cas_type=:castype and am.is_active=true and am.expiry_date>now()", nativeQuery = true)
	List<Integer> getAllActiveAddonProductList(String smartcard, int castype);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage_mst set is_recuring =:isrecuring where smartcard =:smartcard and expiry_date >now()", nativeQuery = true)
	Integer UddateIsrecuringAddonPacakgeMst(String smartcard, boolean isrecuring);

	@Query(value = "select count(*) as count from addonpackage_mst where package_id=:packageid and smartcard in(select smartcard from subscriber_accounts where status=1) and expiry_date>=now()  order by smartcard", nativeQuery = true)
	Integer getAddonCountById(int packageid);

	@Query(value = "select count(id) as count from addonpackage_mst where smartcard=:smartcard and expiry_date>now()", nativeQuery = true)
	int getactiveaddonCountSmartard(String smartcard);

	@Query(value = "select package_id from addonpackage_mst where smartcard=:smartcard and expiry_date>now()", nativeQuery = true)
	List<Integer> getactiveaddonIdSmartard(String smartcard);

	@Modifying
	@Transactional
	@Query(value = "update addonpackage_mst set smartcard =:newsmartcard where smartcard=:oldsmartcard and expiry_date>now()", nativeQuery = true)
	Integer replace_smartcard(String newsmartcard, String oldsmartcard);
}
