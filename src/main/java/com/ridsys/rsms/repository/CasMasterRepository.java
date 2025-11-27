package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.CasMaster;

@Repository
public interface CasMasterRepository extends JpaRepository<CasMaster, Integer> {

	@Query(value = "select*from cas_master where isactive=true order by id", nativeQuery = true)
	List<CasMaster> findallisactive();
	
	@Query(value = "select*from cas_master order by id", nativeQuery = true)
	List<CasMaster> findallCAS();

	@Query(value = "select count(id) as count from cas_master where isactive=true and id=:castype", nativeQuery = true)
	int getCountByCastype(int castype);

	@Query(nativeQuery = true)
	List<CasMaster> getallByIsactiveWithFCAS();

	@Query(nativeQuery = true)
	List<CasMaster> getallByIsactiveIcas();

	@Query(nativeQuery = true)
	List<CasMaster> getallCasForUnpair();

	@Query(value = "select*from cas_master where id=:castype", nativeQuery = true)
	CasMaster getByCasType(int castype);
	
	@Query(value="select count(id) as count from cas_master where username=:username",nativeQuery = true)
	Integer getCountByUsername(String username);
	
	@Query(value="select count(id) as count from cas_master where cas_name=:casname",nativeQuery = true)
	Integer getCountByCasname(String casname);
	
	@Query(value="select Max(id) from cas_master",nativeQuery = true)
	Integer getMaxId();
	
	@Query(value="select count(id) as count from cas_master where username=:username and id!=:id",nativeQuery = true)
	Integer getCountByUsernameAndId(String username,int id);
	
	@Query(value="select count(id) as count from cas_master where cas_name=:casname and id!=:id",nativeQuery = true)
	Integer getCountByCasnameAndId(String casname,int id);
	
	@Query(value = "select count(id) as count from cas_master where  id=:castype", nativeQuery = true)
	int getCountByCasId(int castype);
	
	@Query(nativeQuery = true)
	List<CasMaster> findAllCasMaster();
	
	@Modifying
	@Transactional
	@Query(value="update cas_master set isactive=:isactive where id=:id",nativeQuery = true)
	Integer updateIsactive(int id,boolean isactive);
	
	@Query(value="select group_concat(cas_name) as cas_name  from cas_master where id not in (1) and isactive=1",nativeQuery = true)
	String getCasenameWithoutRcas();
	
	@Query(value="select count(id) as count  from cas_master where id not in (1) and isactive=1",nativeQuery = true)
	Integer getCountWithoutRcas();
	
	@Query(value="select group_concat(id) as id  from cas_master where id not in (1) and isactive=1",nativeQuery = true)
	String getIdWithoutRcas();
	
	@Query(value = "select*from cas_master where isactive=true order by id", nativeQuery = true)
	List<CasMaster> findallAdmin();
	
//	@Query(nativeQuery = true)
//	List<CasMaster>getallByIsactive();

}
