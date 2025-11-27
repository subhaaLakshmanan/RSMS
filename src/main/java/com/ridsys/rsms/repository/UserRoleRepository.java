package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.UserRole;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
	@Query(value = "select * from user_roles where user_id=:userid", nativeQuery = true)
	UserRole findbyid(long userid);

	@Query(value = "select user_id from user_roles where role_id=:roleid", nativeQuery = true)
	Long getUseridByRoleId(int roleid);
	
	@Query(value="select group_concat(user_id) as id from user_roles where role_id=:roleid",nativeQuery = true)
	String getAllUserByRole(int roleid);
}
