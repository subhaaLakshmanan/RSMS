package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.NavigationMaster;


@Repository
public interface NavigationRepository extends JpaRepository<NavigationMaster, Integer> {

	
	@Query(nativeQuery = true)
	List<NavigationMaster>getAllNavigationMasters();
	
	@Query(nativeQuery = true)
	List<NavigationMaster>getNotAvailableNavigationListByNaviationList(String navigationlist);
	

	@Query(nativeQuery = true)
	List<NavigationMaster>getAvailableNaviationByNavigationList(List<Integer> navigationlist);
	
	@Query(nativeQuery = true)
	List<NavigationMaster>getAvailableNavigationNamesByNavigationList(List<Integer> navigationlist);
	
	
	
}
