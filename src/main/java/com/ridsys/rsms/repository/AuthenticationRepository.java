package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Authentication;
@Repository
public interface AuthenticationRepository extends JpaRepository<Authentication, Integer>{
@Query(value="select*from authentication where username=:username and password=:password and type=:type",nativeQuery = true)
Authentication getByUsernameAndPassword(String username,String password,int type);
}
