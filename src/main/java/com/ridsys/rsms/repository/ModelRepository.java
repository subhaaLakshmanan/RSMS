package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Model;
@Repository
public interface ModelRepository extends JpaRepository<Model, Integer>{
	@Query(nativeQuery = true)
	List<Model> getModelList();

}
