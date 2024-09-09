//package com.ridsys.rsms.service.Impl;
//
//import com.ridsys.rsms.models.Operators;
//import com.ridsys.rsms.*;
//import com.ridsys.rsms.DTO.DashboardDTO;
//import com.ridsys.rsms.service.DashboardService;
//
//public class DashboardServiceImpl implements DashboardService {
//
//	@Override
//	public DashboardDTO getDashboardDatas(String role, String username) {
//		long total = 0;
//		long active = 0;
//		long deactive = 0;
//		long online = 0;
//		long offline = 0;
//		long block = 0;
//		long newcus = 0;
//		long delete = 0;
//
//		if (role.equals("ADMIN") || role.equals("EMPLOYEE")) {
//			total = userinfoRepository.getTotalUsersCount();
//			active = userbillinfoRepository.getActiveUsersCount();
//			deactive = userbillinfoRepository.getDeactiveUsersCount();
//			online = radacctRepository.getOnlineUsersCount();
//			offline = radacctRepository.getOfflineUsersCount();
//			block = userinfoRepository.getUnderVerificationCountAdmin();
//			newcus = userinfoRepository.getNewCustomerAll();
//			delete = userinfoRepository.getDeletedCustomerAll();
//		}
//
//		if (role.equals("OPERATOR")) {
//			Operators opobj = operatorsRepository.findByUsername(username);
//			if (opobj != null) {
//				total = userinfoRepository.getTotalUsersCountByOpid(opobj.getId());
//				active = userbillinfoRepository.getActiveUsersCountByOpid(opobj.getId());
//				deactive = userbillinfoRepository.getDeactiveUsersCountByOpid(opobj.getId());
//				online = radacctRepository.getOnlineUsersCountByOpid(opobj.getId());
//				offline = radacctRepository.getOfflineUsersCountByOpid(opobj.getId());
//				block = userinfoRepository.getUnderVerificationCountOperator(opobj.getId());
//				newcus = userinfoRepository.getNewCustomerByOperator(opobj.getId());
//				delete = userinfoRepository.getDeletedCustomerByOperator(opobj.getId());
//			}
//		}
//
//		DashboardDTO dashboardDTO = new DashboardDTO();
//		dashboardDTO.setCardcountinfo(total, active, deactive, online, offline, block, newcus, delete);
//
//		return dashboardDTO;
//	}
//
//}
