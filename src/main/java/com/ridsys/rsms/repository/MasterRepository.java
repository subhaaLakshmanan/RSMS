package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Master;

@Repository
public interface MasterRepository extends JpaRepository<Master, String> {
	@Query(nativeQuery = true)
	Master findByCastype(int castype);

	@Query(value = "select*from master", nativeQuery = true)
	Master getmaster();
}
