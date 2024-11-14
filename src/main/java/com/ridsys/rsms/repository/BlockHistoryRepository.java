package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.BlockHistory;
@Repository
public interface BlockHistoryRepository extends JpaRepository<BlockHistory, Integer>{

}
