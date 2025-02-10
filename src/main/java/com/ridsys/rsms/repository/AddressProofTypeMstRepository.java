package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddressProofTypeMst;

@Repository
public interface AddressProofTypeMstRepository extends JpaRepository<AddressProofTypeMst, Integer> {
	@Query(value = "select*from address_proof_type_mst where is_delete=false order by id", nativeQuery = true)
	List<AddressProofTypeMst> getAllActiveAddressProof();
	
	@Query(nativeQuery = true)
	List<AddressProofTypeMst>getAllAddressProofList();
	
	@Query(value="select count(id) as count from address_proof_type_mst where address_name=:addressname",nativeQuery = true)
	Integer getCountByAddressProofName(String addressname);
	
	@Query(value="select count(id) as count from address_proof_type_mst where address_name=:addressname and id!=:id",nativeQuery = true)
	Integer getCountByAddressProofNameAndId(String addressname,int id);
	
	@Query(nativeQuery = true)
	AddressProofTypeMst getAddressProofMasterById(int id);
	
	@Modifying
	@Transactional
	@Query(value="update address_proof_type_mst set is_delete=:isdelete where id=:id",nativeQuery = true)
	Integer updateIsdelete(int id,boolean isdelete);
	
	
}
