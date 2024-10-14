package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.CategoryMaster;

import jakarta.transaction.Transactional;

public interface CategoryRepository extends JpaRepository<CategoryMaster, Integer> {
	Boolean existsByName(String name);

	@Query(value = "select count(*) as count from category_master where category_name=:categoryname", nativeQuery = true)
	int getcountbycategoryname(String categoryname);

	@Query(value = "select id from category_master where category_name=:categoryname", nativeQuery = true)
	int getidbycategoryname(String categoryname);

	@Query(value = "select if(count(id)=0,'true','false') as count from category_master where category_name=:categoryname and id!=:id", nativeQuery = true)
	boolean checkcategorynameId(String categoryname, int id);

	@Query(value = "select id,category_name,isactive,if(mso_id is null,0,mso_id) as mso_id,updated_date,created_date from category_master where isactive=true order by id desc", nativeQuery = true)
	List<CategoryMaster> getallactivelist();

	@Modifying
	@Transactional
	@Query(value = "update category_master set isactive=:isactive,updated_date=now(),mso_id=0 where id=:id", nativeQuery = true)
	void updatecategory(boolean isactive, int id);

	@Query(value = "select id,category_name,isactive,if(mso_id is null,0,mso_id) as mso_id,updated_date,created_date from category_master order by id desc", nativeQuery = true)
	List<CategoryMaster> getall();

	@Query(value = "select count(*) as count from category_master where id=:id", nativeQuery = true)
	int getcountbyid(int id);

}
