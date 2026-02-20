package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;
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

	@Query(value = "select coalesce((select coalesce(id,0) as id from users where username=:username),0) as id", nativeQuery = true)
	Long finduseridbyUsername(String username);
	
	
	@Query(value = "select COALESCE((SELECT id FROM users WHERE username =:username LIMIT 1), 0 ) AS id", nativeQuery = true)
	Long finduseridbyUsername1(String username);
	
	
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
	Long checkcountByUsernamePassword(String username,String password);
	
	@Query(nativeQuery = true,value="select*from users")
	List<User> getAllUser();
	
	@Query(value="select id,username from users where find_in_set(id,:userid) order by username asc",nativeQuery = true)
	List<Map<String, Object>> getAllUserByUserId(String userid);
	
	@Query(value = "select * from users where username=:username", nativeQuery = true)
	User getLoginByUsername(String username);
	
	@Query(value = "select coalesce(u.id,0) as id from users u join user_roles ur on ur.user_id=u.id where u.username=:username and ur.role_id=:roleid", nativeQuery = true)
	Long finduseridbyUsernameRoleid(String username,int roleid);
	
}
