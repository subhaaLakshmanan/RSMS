package com.ridsys.rsms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.Role;
import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

//	Role findByName(ERole roleUser);
	Optional<Role> findByName(ERole roleUser);

	@Query(value = "select*from roles where id=:id", nativeQuery = true)
	Role findRoleId(int id);

	Integer findByName(String role);

	@Query(value = "select count(id) from roles where role_name=:role and expiry_date > now()", nativeQuery = true)
	Integer CheckLicense(String role);

	@Query(value = "select id from roles where role_name=:rolename", nativeQuery = true)
	int getRoleidByRoleName(String rolename);

	@Query(value = "select useragent from roles where role_name=:rolename", nativeQuery = true)
	Integer getUseragentByRolename(String rolename);

	@Query(nativeQuery = true)
	List<Role> FindAllRoles();
	
	@Query(nativeQuery = true)
	List<Role>FindRolesExceptOpSubSublco();
	
	@Query(value="select coalesce(datediff(date(expiry_date),date(now())),0) as remainingdays from roles where id=:id",nativeQuery = true)
	Integer getRemainingDays(int id);

}
