package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ChannelServiceLog;
@Repository
public interface ChannelServiceLogRepository extends JpaRepository<ChannelServiceLog, Integer>{

}
