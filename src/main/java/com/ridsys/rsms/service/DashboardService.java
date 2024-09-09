package com.ridsys.rsms.service;

import com.ridsys.rsms.DTO.DashboardDTO;

public interface DashboardService {
	DashboardDTO getDashboardDatas(String role, String username);
}
