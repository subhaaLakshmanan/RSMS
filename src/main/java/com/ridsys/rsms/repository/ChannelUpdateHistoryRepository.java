package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.ChannelUpdateHistory;
@Repository
public interface ChannelUpdateHistoryRepository extends JpaRepository<ChannelUpdateHistory, Integer> {

}
