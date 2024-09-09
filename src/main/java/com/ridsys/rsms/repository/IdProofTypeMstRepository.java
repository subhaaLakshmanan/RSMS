package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.IdProofTypeMst;

@Repository
public interface IdProofTypeMstRepository extends JpaRepository<IdProofTypeMst, Integer> {
	@Query(value="select*from id_proof_type_mst where is_delete=false",nativeQuery = true)
	List<IdProofTypeMst> getAllActiveIdProof();
}
