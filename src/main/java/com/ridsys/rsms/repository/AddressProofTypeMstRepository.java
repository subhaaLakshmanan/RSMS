package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddressProofTypeMst;

@Repository
public interface AddressProofTypeMstRepository extends JpaRepository<AddressProofTypeMst, Integer> {
	@Query(value = "select*from address_proof_type_mst where is_delete=false", nativeQuery = true)
	List<AddressProofTypeMst> getAllActiveAddressProof();
}
