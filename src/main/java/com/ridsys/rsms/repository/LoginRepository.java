package com.ridsys.rsms.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Login;
@Repository
public interface LoginRepository extends JpaRepository<Login, Integer>{
@Query(value="select * from login where role not in ('Inventory')",nativeQuery = true)
List<Login>getAllLoginDetails();
	
@Modifying
@Transactional
@Query(value="update login set expiry_date=:date where role not in('Inventory')",nativeQuery =true)
Integer updateLiscense(String date);

@Query(nativeQuery = true,value="select*from login where username=:username and password=:password and role=:role")
Login checkusernameAndPassword(String username,String password,String role);

@Query(nativeQuery = true,value="select *from login where role=:role")
Login getIdbyRole(String role);

@Query(value="select coalesce(datediff(date(expiry_date),date(now())),0) as remainingdays from login where id=:id",nativeQuery = true)
Integer getRemainingDays(int id);


@Query(value = "select count(id) from login where role=:role and expiry_date > now()", nativeQuery = true)
Integer CheckLicense(String role);

@Query(nativeQuery = true)
Login getLoginByRole(String role);


@Query(value="select * from login",nativeQuery = true)
List<Login>getAllLogin();

@Query(value="select*from login where id=:id",nativeQuery = true)
Login getLoginById(int id);

@Modifying
@Transactional
@Query(value="update login set permission=:permission where id=:id",nativeQuery = true)
Integer UpdatePermission(String permission,int id);

@Query(value="select role from login where role in('LCO','ROLE_INVENTORYUPLOAD','ROLE_TOPSUBSCRIPTION','ROLE_LOGINSETTINGS','ROLE_VERSION','LCORECHARGE')",nativeQuery = true)
List<String> getPermissionroles();



}
