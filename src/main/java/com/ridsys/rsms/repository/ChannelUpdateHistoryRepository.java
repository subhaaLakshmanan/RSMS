package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.models.ChannelUpdateHistory;
@Repository
public interface ChannelUpdateHistoryRepository extends JpaRepository<ChannelUpdateHistory, Integer> {
@Query(nativeQuery = true)
List<ChannelModificationDTO> getChannelModificationByFromdateTodate(String fromdate,String todate);
}
