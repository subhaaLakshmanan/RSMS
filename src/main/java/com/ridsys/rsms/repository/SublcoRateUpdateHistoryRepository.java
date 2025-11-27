package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.SublcoRateUpdateHistory;
@Repository
public interface SublcoRateUpdateHistoryRepository extends JpaRepository<SublcoRateUpdateHistory, Integer>
{

}
