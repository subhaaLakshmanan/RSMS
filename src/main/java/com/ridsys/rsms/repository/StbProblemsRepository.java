package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.StbProblems;

@Repository
public interface StbProblemsRepository extends JpaRepository<StbProblems, Integer> {
@Query(value="select id,name,if(isactive,'Active','Deactive') as activedisplay,created_date from stb_problems order by name asc",nativeQuery = true)
List<Map<String, Object>> getAllStbProblemList();

@Query(value="select id from stb_problems where name=:name",nativeQuery = true)
Integer getIdByProblem(String name);

@Query(value="select count(id) as count from stb_problems where name=:name",nativeQuery = true)
Integer CheckProblemExists(String name);
	
}
