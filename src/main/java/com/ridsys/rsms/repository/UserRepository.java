package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.UserRoleDTO;
import com.ridsys.rsms.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	@Query(value = "select * from users where username=:username", nativeQuery = true)
	User getLoginDetails(String username);

//	@Query(value="select*from users where usernname=:username",nativeQuery = true)
//	User  findByUsername(String username);
	Optional<User> findByUsername(String username);

	Boolean existsByUsername(String username);

	Boolean existsByEmail(String email);

	@Query(value = "select id from users where username=:username", nativeQuery = true)
	Long finduseridbyUsername(String username);
	
	@Query(value="select count(id) as count from users where username=:username and id!=:id",nativeQuery = true)
	Long checkUsername(String username,Long id);
	
	@Query(value="select count(id) as count from users where email=:email and id!=:id",nativeQuery = true)
	Long checkEmail(String email,Long id);
	
	@Query(value="select * from users where username=:username and password=:password",nativeQuery = true)
	User checkUsernamePassword(String username,String password);
	
	@Query(nativeQuery = true)
	List<UserRoleDTO>getAllUserRoleList();
	
	@Query(nativeQuery = true)
	UserRoleDTO getUserDetailsById(int id);
	
	@Query(value="select  id from users order by id desc limit 1",nativeQuery = true)
	Long getMaxUserId();
	
	@Query(value="select*from users where id=:id",nativeQuery = true)
	User getUserById(Long id);
	
	@Query(value="select count(id) as count from users where username=:username and id!=:id",nativeQuery = true)
	Long getCountByUsernameId(String username,Long id);
	
	@Query(value = "select id from users where username=:username and email=:email", nativeQuery = true)
	Long finduseridbyUsernameEmail(String username,String email);
	
	@Query(value="select count(*) as count from users where username=:username and password=:password",nativeQuery = true)
	int checkcountByUsernamePassword(String username,String password);
}
