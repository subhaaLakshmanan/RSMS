package com.ridsys.rsms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.DiscountMst;

import javax.transaction.Transactional;

@Repository
public interface DiscountMstRepository extends JpaRepository<DiscountMst, Integer> {
	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.smartcard = :smartcard", nativeQuery = true)
	int countByOperatorAndPackageAndSmartcard(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("smartcard") String smartcard);

	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id = :packageId AND d.area_id = :areaId", nativeQuery = true)
	int countByOperatorAndPackageAndArea(@Param("opId") int opId, @Param("packageId") int packageId,
			@Param("areaId") int areaId);

	@Query(value = "SELECT COUNT(d.id) FROM discount_mst d WHERE d.operator_id = :opId AND d.package_id	 = :packageId AND d.area_id =0", nativeQuery = true)
	int countByOperatorAndPackageAndAreaZero(@Param("opId") int opId, @Param("packageId") int packageId);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.smartcard = :smartcard AND d.package_id = :packageId AND d.operator_id = :operatorId", nativeQuery = true)
	Optional<Double> findDiscountBySmartcard(@Param("smartcard") String smartcard, @Param("packageId") int packageId,
			@Param("operatorId") int operatorId, @Param("mrp") double mrp);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.area_id = :areaId AND d.package_id = :packageId AND d.operator_id = :operatorId", nativeQuery = true)
	Optional<Double> findDiscountByAreaId(@Param("areaId") int areaId, @Param("packageId") int packageId,
			@Param("operatorId") int operatorId, @Param("mrp") double mrp);

	@Query(value = "SELECT CASE WHEN d.isPercentage = true THEN :mrp * (d.discount_value / 100) ELSE d.discount_value END FROM discount_mst d WHERE d.area_id = 0 AND d.package_id = :packageId AND d.operator_id = :operatorId", nativeQuery = true)
	Optional<Double> findDiscountDefault(@Param("packageId") int packageId, @Param("operatorId") int operatorId,
			@Param("mrp") double mrp);

	@Modifying
	@Transactional
	@Query(value = "update discount_mst set discount_value=0,updated_date =now() where operator_id =:operatorid", nativeQuery = true)
	Integer ResetDiscount(int operatorid);

	@Query(value = "select count(id) as count from discount_mst where operator_id=:operatorid and package_id=:packageid and sub_discount_type=:discounttype and no_of_month=:month", nativeQuery = true)
	Integer getCountByOperatoridPackAndPlan(int operatorid, int discounttype, int month);

	@Query(value = "select coalesce(discount_value,0) as discountvalue,discount_value,ispercentage from discount_mst where sub_discount_type=:discounttype and no_of_month=:month and package_id=:packageid and operator_id=:operatorid", nativeQuery = true)
	Double getDiscountvalueBy(int operatorid, int discounttype, int month, int packageid);
}
