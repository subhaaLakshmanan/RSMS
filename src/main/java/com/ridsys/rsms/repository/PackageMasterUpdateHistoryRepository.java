package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.PackageMasterUpdateHistory;


@Repository
public interface PackageMasterUpdateHistoryRepository extends JpaRepository<PackageMasterUpdateHistory, Integer>{

}
