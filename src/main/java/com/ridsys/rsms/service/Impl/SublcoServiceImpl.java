package com.ridsys.rsms.service.Impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.PdfFileGenerator;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PaymentGatewayMaster;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.PaymentGatewayMasterRepository;
import com.ridsys.rsms.repository.PermissionMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.request.SublcoCreateRequest;
import com.ridsys.rsms.request.SublcoUpdateRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.SublcoService;

@Service
public class SublcoServiceImpl implements SublcoService {
	@Autowired
	private CommonClass c;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private AreaMstRepository areamstRepository;

	@Autowired
	private RechargeLogRepository rechargelogRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;

	@Autowired
	private PackagesRepository packagesRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private addonpackageRepository addonpackageRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private PermissionMasterRepository permissionmasterRepository;

	@Autowired
	private PaymentGatewayMasterRepository paymentgatewaymasterRepository;

	@Override
	public ResponseEntity<?> getAllSublcoListByOperatorId(int operatorid) {
		try {
			List<RetailerMaster> list = c.getAllRetailerMasterByOperatorId(operatorid);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoCreate(SublcoCreateRequest sub) {
		try {

			if (sub.getRetailername() != null && sub.getAddress() != null && sub.getContactno() != null
					&& sub.getContactno2() != null && sub.getPassword() != null) {
				int maxid = retailermasterRepository.getMaxRetailerId();
				maxid = maxid + 1;
				String uid = maxid + "@" + sub.getOperatorid();
				System.out.println("retailername:" + sub.getRetailername() + "contactno" + sub.getContactno()
						+ "password:" + sub.getPassword() + "alternate:" + sub.getContactno2());
				int mcount = retailermasterRepository.getCountByMobileno(sub.getContactno());
				int pcount = retailermasterRepository.getCountByPassword(sub.getPassword());

				if (mcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobileno is already exists"));
				} else if (pcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Password is already exists"));
				} else {

					RetailerMaster rm = new RetailerMaster(sub.getRetailername(), sub.getContactno(),
							sub.getContactno2(), sub.getAddress(), sub.getPassword(), sub.getOperatorid(),
							is.true_isactive, uid, Dateformat.getcurrentdatetime(), is.defaultareaid);
					retailermasterRepository.save(rm);
					if (rm != null) {
						return ResponseEntity.status(HttpStatus.OK)
								.body(new MessageResponse("Sublco Created Successfully"));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Sublco creation Failed"));
					}
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdate(SublcoUpdateRequest sub) {
		try {

			if (sub.getRetailername() != null && sub.getAddress() != null && sub.getContactno() != null
					&& sub.getContactno2() != null && sub.getPassword() != null) {
				int mcount = retailermasterRepository.getCountByMobilenoRetailerId(sub.getContactno(),
						sub.getRetailerid());
				int pcount = retailermasterRepository.getCountByPasswordRetailerid(sub.getPassword(),
						sub.getRetailerid());
				System.out.println("mcount:" + mcount + "pcount:" + pcount);
				if (mcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Mobileno is already exists"));
				} else if (pcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Password is already exists"));
				} else {
					RetailerMaster rm = retailermasterRepository.getByRetailerId(sub.getRetailerid());
					rm.setRetailerName(sub.getRetailername());
					rm.setAddress(sub.getAddress());
					rm.setContactNo(sub.getContactno());
					rm.setContactNo2(sub.getContactno2());
					rm.setPassword(sub.getPassword());
					rm.setUpdatedDate(Dateformat.getCurrentDatetime());
					retailermasterRepository.save(rm);
					if (rm != null) {
						return ResponseEntity.status(HttpStatus.OK)
								.body(new MessageResponse("Sublco Updated Successfully"));
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Sublco Updation Failed"));
					}

				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoDelete(List<Integer> id, boolean type) {
		try {
			boolean result = false;
			if (id.size() > 0) {

				boolean isactive = type ? is.true_isactive : is.false_isactive;
				for (int i = 0; i < id.size(); i++) {
					System.out.println("id:" + id.get(i));
					if (retailermasterRepository.updateIsactive(id.get(i), isactive) > 0) {
						result = true;
					}
				}
				if (result) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one sublco for Updation"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getallAreaList(int retailerid, int operatorid) {
		Map<String, Object> map = new HashMap<>();
		try {
			RetailerMaster rm = retailermasterRepository.getByRetailerId(retailerid);
			map.put("notadded", c.getNotAvailableAreaListByOperatorIdArealist(operatorid, rm.getAreaId()));
			map.put("added", areamstRepository.getAreaListbyOperatorIdArealistIn(operatorid, rm.getAreaId()));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (map.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(map);
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdateArea(int retailerid, String arealist) {
		try {
			if (arealist.length() > 0) {
				System.out.println("arealist:" + arealist);
				if (retailermasterRepository.UdpateAreaId(arealist, retailerid) > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Area Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Area Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one area"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getsublcoDatewiseReport(int retailerid, int operatorid, String fromdate, String todate) {
		List<SublcoReportDTO> list = new ArrayList<>();
		try {

			fromdate = fromdate == null ? Dateformat.getcurrentdate_ymd() : fromdate;
			todate = todate == null ? Dateformat.getcurrentdate_ymd() : todate;
			list = rechargelogRepository.getRechargeListByFromdateTodateRetailerIdAndOperatorId(fromdate, todate,
					retailerid, operatorid);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getsublcoMonthwiseReport(int retailerid, int operatorid, int month, int year) {
		List<SublcoReportDTO> list = new ArrayList<>();
		try {
			list = rechargelogRepository.getRechargeListByMonthYearRetailerIdAndOperatorId(month, year, retailerid,
					operatorid);
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getsublcoMonthwisePdfReport(int retailerid, int operatorid, int month, int year,
			HttpServletResponse response) {
		try {
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=Request_History_Report_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			MsoMaster msoobj = c.getMsoMaster();
			Operator operatorobject = c.getOperator(operatorid);
			SubscriberMst sub = subscribermstRepository.getbyOperatorid(operatorid);
			int castype = subscriberaccountsRepository.getCastypeBysubId(sub.getId());
			System.out.println("castype:" + castype + "retailerid:" + retailerid + "operatorid:" + operatorid);
			String ip = c.getmaster(castype).getServerIp();

			System.out.println(
					"castype:" + castype + "ip:" + ip + "retailerid:" + retailerid + "operatorid:" + operatorid);

			RetailerMaster retailerobject = retailermasterRepository.getRetailerMasterByRetailerId(retailerid);

			List<SublcoReportDTO> list = rechargelogRepository.getRechargeListByMonthYearRetailerIdAndOperatorId(month,
					year, retailerid, operatorid);
			System.out.println("list:" + list + "retailerobject:" + retailerobject);
			List<RechargeLogDTO> rechargelist = new ArrayList<>();
			List<PackageInformation> currentpackages = new ArrayList<>();
			List<String> smartcards = new ArrayList<>();
			List<SubscriberAccounts> subscriberaccounts = new ArrayList<>();

			PdfFileGenerator exporter = new PdfFileGenerator(rechargelist, currentpackages, packagesRepository,
					addonpackageRepository, channelRepository, packagemasterRepository, c, smartcardpackageRepository);
			exporter.SublcoMonthwisePDFReport(msoobj, ip, month, year, operatorobject, retailerobject, list, response);

			return ResponseEntity.ok().build();

		} catch (Exception e) {
			System.err.println("Exception in sublcomonthwise pdf report: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error generating report: " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getallPermissionList(int retailerid) {
		Map<String, Object> map = new HashMap<>();
		try {
			RetailerMaster rm = retailermasterRepository.getRetailerPermissionByRetailerId(retailerid);
			System.out.println("retailerid***:" + rm.getRetailerId() + "permission:" + rm.getPermission());
			map.put("notadded", c.getNotAvailablePermissionMasterByRetailerIdPermissionList(rm.getPermission()));
			map.put("added",
					permissionmasterRepository.getAvailablePermissionMasterByPermissionList(rm.getPermission()));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (map.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
		} else {
			return ResponseEntity.ok(map);
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdatePermission(int retailerid, String permissionlist) {
		try {
			if (permissionlist.length() > 0) {
				System.out.println("permissionlist:" + permissionlist);
				if (retailermasterRepository.UpdatePermission(permissionlist, retailerid) > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Permission Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Permission Updation Failed"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one Permission"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getPaymentGateWayList() {
		Map<String, Long> responsemap = new HashMap<>();
		try {
			for (PaymentGatewayMaster p : paymentgatewaymasterRepository.getPaymentGateWayList()) {
				responsemap.put(p.getGatewayname() + "(" + p.getId() + ")", p.getId());
			}
			if (!responsemap.isEmpty()) {
				return ResponseEntity.ok(responsemap);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No Content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> sublcoUpdatePaymentGateway(int retailerid, int paymentid) {
		try {
			if (retailerid == 0 || paymentid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			} else {
				if (retailermasterRepository.UpdatePaymentId(retailerid, paymentid) > 0) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Sublco Paymentgateway Updated Successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Sublco Paymentgateway Updation Failed"));
				}
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}
}
