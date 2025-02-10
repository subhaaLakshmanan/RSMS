package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.AllServiceDTO;
import com.ridsys.rsms.models.ActivationLog;
@Repository
public interface ActivationLogRepository extends JpaRepository<ActivationLog, Integer>{

	
}
