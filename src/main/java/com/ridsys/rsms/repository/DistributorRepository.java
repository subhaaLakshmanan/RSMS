package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ridsys.rsms.models.DistributorMaster;

import jakarta.transaction.Transactional;

public interface DistributorRepository extends JpaRepository<DistributorMaster, Integer> {
	Boolean existsByName(String name);

	@Query(value = "select id from distributor_master where distributor_name=:distributorname", nativeQuery = true)
	int getidbydistributorname(String distributorname);

	@Query(value = "select if(count(isactive)=0,'true','false') as value from distributor_master where distributor_name=:distributorname and id!=:id", nativeQuery = true)
	boolean checkdistributornameId(String distributorname, int id);

	@Query(value = "select id,distributor_name,distributor_address,distributor_contact,distributor_email,isactive,if(isactive is true,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,updated_date,created_date from distributor_master where isactive=true order by id desc", nativeQuery = true)
	List<DistributorMaster> getallactivelist();

	@Query(value = "update distributor_master set isactive=:isactive,updated_date=now(),mso_id=0 where id=:id", nativeQuery = true)
	void updatedistributor(boolean isactive, int id);

	@Query(value = "select id,distributor_name,distributor_address,distributor_contact,distributor_email,isactive,if(isactive is true,'Active','Deactive') as statusdisplay,if(mso_id is null,0,mso_id) as mso_id,updated_date,created_date from distributor_master order by id desc", nativeQuery = true)
	List<DistributorMaster> getall();

	@Query(value = "select count(*) as count from distributor_master where id=:id", nativeQuery = true)
	int getcountById(int id);
}
