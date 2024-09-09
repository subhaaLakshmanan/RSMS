package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.CasMaster;

@Repository
public interface CasMasterRepository extends JpaRepository<CasMaster, Integer> {

	@Query(value = "select*from cas_master where isactive=true", nativeQuery = true)
	List<CasMaster> findallisactive();

	@Query(value = "select count(id) as count from cas_master where isactive=true and id=:castype", nativeQuery = true)
	int getCountByCastype(int castype);

	@Query(nativeQuery = true)
	List<CasMaster> getallByIsactiveWithFCAS();

	@Query(nativeQuery = true)
	List<CasMaster> getallByIsactiveIcas();

	@Query(nativeQuery = true)
	List<CasMaster> getallCasForUnpair();

	@Query(value = "select*from cas_master where id=:castype", nativeQuery = true)
	CasMaster getByCasType(int castype);

}
