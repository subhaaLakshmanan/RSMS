package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.IdProofTypeMst;

@Repository
public interface IdProofTypeMstRepository extends JpaRepository<IdProofTypeMst, Integer> {
	@Query(value = "select*from id_proof_type_mst where is_delete=false order by id", nativeQuery = true)
	List<IdProofTypeMst> getAllActiveIdProof();

	@Query(nativeQuery = true)
	List<IdProofTypeMst>getAllIdProofList();
	
	@Query(value="select count(id) as count from id_proof_type_mst where proof_name=:proofname",nativeQuery = true)
	Integer getCountByProofName(String proofname);
	
	@Query(nativeQuery = true)
	IdProofTypeMst getIdProofTypeById(int id);
	
	@Query(value="select count(id) as count from id_proof_type_mst where proof_name=:proofname and id!=:id",nativeQuery = true)
	Integer getCountByProofNameAndId(String proofname,int id);
	
	@Modifying
	@Transactional
	@Query(value="update id_proof_type_mst set is_delete=:isdelete where id=:id",nativeQuery = true)
	Integer updateIsdelete(int id,boolean isdelete);
	
	@Query(value = "select coalesce(id,0) as id from id_proof_type_mst where proof_name='Others' order by id limit 1", nativeQuery = true)
    Integer getIdProofOthers();
	
	
}
