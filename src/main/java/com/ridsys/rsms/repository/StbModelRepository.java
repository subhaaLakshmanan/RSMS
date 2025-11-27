package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.StbModel;
@Repository
public interface StbModelRepository extends JpaRepository<StbModel, Integer>{

	@Query(value="select id,model,model_no as modelno,mrp,if(is_active,'Active','Deactive') as status,is_active as isactive,created_date as createddate,updated_date as updateddate from stb_model",nativeQuery = true)
	List<Map<String, Object>>getAllStbModel();
	
	@Query(value="select count(id) as count from stb_model where model_no=:modelno",nativeQuery = true)
	Integer checkModel(int modelno);
	
	@Query(value="select count(id) count from stb_model where id!=:id and model_no=:modelno",nativeQuery = true)
	Integer checkModelByIdModelno(int modelno,int id);
	
	@Query(value="select*from stb_model where id=:id",nativeQuery = true)
	StbModel getStbModelById(int id);
}
