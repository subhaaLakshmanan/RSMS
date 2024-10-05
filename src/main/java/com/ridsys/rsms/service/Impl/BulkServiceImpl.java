package com.ridsys.rsms.service.Impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.BulkPackageDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.THREAD.BulkActiveThread;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkOperation;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.repository.BulkOperationRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class BulkServiceImpl implements BulkService {
	@Autowired
	private BulkServiceHistoryRepository bulkservicehistoryRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private CommonClass c;
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private IsactiveService is;
	@Autowired
	private CASAPI casapi;
	@Autowired
	private BulkOperationRepository bulkoperationRepository;

	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private ProductTypeService pt;
	DecimalFormat df2 = new DecimalFormat(".##");

	@Override
	public ResponseEntity<?> getFirstimeActivationFilterlist(String remarks, String date) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {
			list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		if (!list.isEmpty()) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.noContent().build();
		}
	}

	@Override
	public ResponseEntity<?> getFirstimeActivationRefresh(String remarks) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {

			list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (!list.isEmpty()) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.noContent().build();
		}
	}

	@Override
	public ResponseEntity<?> getPackageListForFirstTimeActivation(int type) {
		Map<String, Object> responseMap = new HashMap<>();
		try {
			Map<String, Object> packageMap = new HashMap<>();
			for (PackageMasterDTO p : packagemasterRepository.getallPackageListByType(type)) {
				String key = p.getProductname() + "(" + p.getPackageid() + ")";
				packageMap.put(key, p.getPackageid());
			}
			responseMap.put("packageid", packageMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (!responseMap.isEmpty()) {
			return ResponseEntity.ok(responseMap);
		} else {
			return ResponseEntity.noContent().build();
		}

	}

	@Override
	public ResponseEntity<?> uploadFirsttimeActivation(MultipartFile file, int packageid, int plantype, int type,
			String role, String plan, HttpServletRequest httprequest) {
		String result = "";
		if (file != null && !file.isEmpty()) {

			String filepath = c.uploadFileCommon(file, type);
			result = readBulkActivationData(filepath, packageid, type, plantype, plan, role, httprequest);

		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	private String readBulkActivationData(String filepath, int packageid, int type, int plantype, String plan,
			String role, HttpServletRequest httprequest) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkActivation(sheet, packageid, type, plantype, plan, role, httprequest);
			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
			String role, HttpServletRequest httprequest) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();

			int z = 1;
			int rownum = 0;
			List<String> smartcardlist = new ArrayList<>();
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();
				if (rownum > 0) {
					String smartcard = "";
					String box_id = "";

					// MANDATORY
					try {
						switch (row.getCell(0).getCellType()) {
						case STRING:
							smartcard = row.getCell(0).getStringCellValue().trim();
							break;
						case NUMERIC:
							smartcard = String.valueOf((long) row.getCell(0).getNumericCellValue());
							break;
						default:
							smartcard = "";
							break;
						}
						if (row.getCell(1) != null) {
							switch (row.getCell(1).getCellType()) {
							case STRING:
								box_id = row.getCell(1).getStringCellValue().trim();
								break;
							case NUMERIC:
								box_id = String.valueOf((long) row.getCell(1).getNumericCellValue());
								break;
							default:
								box_id = "";
								break;
							}
						} else {
							System.out.println("Cell " + 1 + " is null");
						}
					} catch (Exception e) {
						System.out.println(e.getMessage());
					} finally {
					}

					System.out.println("smartcard: " + smartcard);
					System.out.println("box_id: " + box_id);

					int smartcardlength = smartcard.length();
					String ensmartcard = "";
					System.out.println("smartcard length==:" + smartcardlength);
					if (smartcardlength == 16) {
						String WithoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
						System.out.println("last digit  " + WithoutLastDigit);
						ensmartcard = WithoutLastDigit.substring(7, WithoutLastDigit.length());
						int casid = smartcardallocationRepository.getCastype(ensmartcard);
						if (casid == 7) {
							smartcard = ensmartcard;
						} else {
							smartcard = smartcard;
						}
					} else {
						smartcard = smartcard;
					}
					System.out.println("smartcard is ----" + smartcard);

					if (type == 1) {

						if (c.checksmartcardnew(smartcard)) {
							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
							// CHECK MANDATORY FIELDS ARE AVAILABLE
							if (!smartcard.isEmpty()) {
								smartcardlist.add(smartcard);
							} else {
								System.out.println("@@: " + smartcard);
							}
						}
						if ((rownum % 10) == 0) {

							BulkActiveThread bat = new BulkActiveThread("Activethread_set::" + (rownum / 10),
									smartcardlist, packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks,
									httprequest.getRemoteAddr(), c, casapi, bulkservicehistoryRepository);
							smartcardlist = new ArrayList<>();
							Thread.sleep(50);
						}
					} else if (type == 2) {
						if (c.checkSubAccountsSmartcard(smartcard)) {
							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
							// CHECK MANDATORY FIELDS ARE AVAILABLE
							if (!smartcard.isEmpty()) {
								smartcardlist.add(smartcard);
							} else {
								System.out.println("@@: " + smartcard);
							}
						}
						if ((rownum % 10) == 0) {
							BulkDeactiveThread bdt = new BulkDeactiveThread("Deactivationthread_set::" + (rownum / 10),
									smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
									is.bulkdeactivationremark, casapi, bulkservicehistoryRepository);// for type 2 plan
																										// value holds
																										// reason
																										// ,packageid
																										// holds
																										// useragent and
																										// plantype hold
																										// force status
							smartcardlist = new ArrayList<>();
							Thread.sleep(50);
						}
					}
					z++;
				}

			}
			if (type == 1) {
				if (smartcardlist.size() > 0) {

					BulkActiveThread bat = new BulkActiveThread("Activethread_set::" + (rownum / 10), smartcardlist,
							packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks,
							httprequest.getRemoteAddr(), c, casapi, bulkservicehistoryRepository);
					smartcardlist = new ArrayList<>();

				}
				result = "BULK ACTIVATION STARTED,It will update on background!...";

			} else if (type == 2) {
				if (smartcardlist.size() > 0) {

					BulkDeactiveThread bdt = new BulkDeactiveThread("Deactivationthread_set::" + (rownum / 10),
							smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
							is.bulkdeactivationremark, casapi, bulkservicehistoryRepository);
					smartcardlist = new ArrayList<>();

					result = "BULK DEACTIVATION STARTED,It will update on background!...";

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk service IMPL:" + e.getMessage());
		}
		return result;

	}

	@Override
	public ResponseEntity<?> getDeactivationFilterlist(String remarks, String date) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {
			list = bulkservicehistoryRepository.getDeactivationFilterlist(remarks, date);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
		if (!list.isEmpty()) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.noContent().build();
		}
	}

	@Override
	public ResponseEntity<?> getDeactivationRefresh(String remarks) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {

			list = bulkservicehistoryRepository.getDeactivationRefresh(remarks);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (!list.isEmpty()) {
			return ResponseEntity.ok(list);
		} else {
			return ResponseEntity.noContent().build();
		}
	}

	@Override
	public ResponseEntity<?> uploadFileforDeactivation(MultipartFile file, int type, String reason, String role,
			HttpServletRequest httprequest) {
		String result = "";
		if (file != null && !file.isEmpty()) {

			String filepath = c.uploadFileCommon(file, type);
			int userAgent = c.getUseragentByRole(role);
			int force_status = is.initial_integer_value;

			result = readBulkActivationData(filepath, userAgent, type, force_status, reason, role, httprequest);

		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListByOperatoridAndStatus(int operatorid, int status) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (status == 0) {
				list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatus(operatorid, status);
			} else {
				list = bulkoperationRepository.getPackageBulkListByOperatoridAndStatus(operatorid, status);
			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListByFromdateTodateAndStatus(String fromdate, String todate,
			int status) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (status == 0) {
				list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatus(fromdate, todate, status);
			} else {
				list = bulkoperationRepository.getPackageBulkListByCreatedDateAndStatus(fromdate, todate, status);
			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListBySearchnameAndStatus(String searchname, int status) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (status == 0) {
				list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatus("%" + searchname + "%",
						status);
			} else {
				list = bulkoperationRepository.getPackageBulkListBySearchnameAndStatus("%" + searchname + "%", status);
			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> BulkReactivationByOperatorid(int operatorid, int retailerid, int type, boolean status,
			String role, HttpServletRequest httprequest) {
		String result = "";
		try {
			List<SmartcardPackage> smartcardlist = new ArrayList<>();
			if (operatorid == 0) {
				if (status) {
					smartcardlist = smartcardpackageRepository.getSmartcardListActive();
				} else {
					smartcardlist = smartcardpackageRepository.getSmartcardListDeactive();
				}

			} else {
				if (status) {
					smartcardlist = smartcardpackageRepository.getSmartcardListByOperatorIdActive(operatorid);
				} else {
					smartcardlist = smartcardpackageRepository.getSmartcardListByOperatorIdDeactive(operatorid);
				}

			}
			if (smartcardlist.size() > 0) {

				for (SmartcardPackage s : smartcardlist) {

					result = casapi.SmartcardReactivation(s.getSmartcard(), role, retailerid, type,
							httprequest.getRemoteAddr(), is.bulkreactivateremarks);

					result = casapi.Smartcard_Refresh(s.getSmartcard(), retailerid, type, role,
							httprequest.getRemoteAddr(), is.bulkreactivateremarks);
					if (result.contains("Success")) {
						BulkServiceHistory bsh = new BulkServiceHistory(s.getSmartcard(),
								String.valueOf(s.getOperatorid()), is.bulkreactivateremarks,
								Dateformat.getcurrentdatetime(), result);
						bulkservicehistoryRepository.save(bsh);

					}

				}

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> RecurringlistByOperatorIdSearchname(int operatorid, String searchname, int type) {
		List<RecurringSubscriberDTO> list = new ArrayList<>();
		try {

			// type 1 is total ,type 2 is isrecurring ture and type 3 is isrecurring false

			if (type == 1) {
				if (searchname == null || searchname.equals("")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatorid(operatorid);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndSearchname(operatorid,
							"%" + searchname + "%");
				}
			} else {

				boolean isrecurring = type == 2 ? true : false;

				if (searchname == null || searchname.equals("")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndIsrecuring(operatorid,
							isrecurring);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridSearchnameAndIsrecuring(
							operatorid, "%" + searchname + "%", isrecurring);
				}

			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist) {
		String result = "";
		try {
			if (recurringlist.size() > 0) {
				for (RecurringSubscriberDTO r : recurringlist) {
					if (c.UpdateIsRecurringSubscriberAccounts(r.getSmartcard(), r.isIsrecurring())) {

						c.UpdateIsRecurringSmartcardPackage(r.getSmartcard(), r.isIsrecurring());

						c.UpdateIsRecurringAddonpackage(r.getSmartcard(), r.isIsrecurring());

						c.UpdateIsRecurringAlacarte(r.getSmartcard(), r.isIsrecurring());

						result = "Success";

						String remarks = r.isIsrecurring() ? "Recuring On" : "Recuring Off";

						BulkServiceHistory bsh = new BulkServiceHistory(r.getSmartcard(),
								String.valueOf(r.getPackageid()), remarks, Dateformat.getcurrentdatetime(), result);
						bulkservicehistoryRepository.save(bsh);

					} else {
						result = "Failed";
					}

				}
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getExpirySubscriberDetailsByDatePackAndOperatorId(String fromdate, String todate,
			int packageid, int operatorid) {
		List<SubscriberDetails> list = new ArrayList<>();
		try {

			if (fromdate == null || todate == null) {
				fromdate = Dateformat.getCurrentDatetime();
				todate = Dateformat.getCurrentDatetime();
			}
			list = packageid == 0
					? smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatorid(fromdate, todate,
							operatorid)
					: smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridAndOrderId(fromdate,
							todate, operatorid, packageid);
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getbulkpackageUpdationConfirmation(String smartcard, int type,
			List<SubscriberDetails> selectedsublist, int plantype, int packageid, int operatorid) {
		List<BulkPackageDTO> rl_list = new ArrayList<>();
		try {
			int days = c.getPlanDays(plantype);
			
			Map<String, Integer> counts = new HashMap<String, Integer>();
			int listsize = selectedsublist.size();
			if (packageid == 0) {
				for (SubscriberDetails str : selectedsublist) {
					if (counts.containsKey(String.valueOf(str.getPackageid()))) {
						counts.put(String.valueOf(str.getPackageid()),
								counts.get(String.valueOf(str.getPackageid())) + 1);
					} else {
						counts.put(String.valueOf(str.getPackageid()), 1);
					}
				}
				rl_list = new ArrayList<>();
				double total_lco_price = 0.0;
				double total_customerprice = 0.0;
				double lco_balance = c.getOperatorBalance(operatorid);
				for (Map.Entry<String, Integer> entry : counts.entrySet()) {
//                  System.out.println(entry.getKey() + " = " + entry.getValue());
					int package_id = Integer.valueOf(entry.getKey());
					int count = Integer.valueOf(entry.getValue());
//                  System.out.println("count:" + count);
					double lco_amount_single = c.amount_calculation(days, package_id);
//                  System.out.println("lco_amount_single:" + lco_amount_single);
					double cus_amount_single = c.customer_amount_calculation(days, package_id);
//                  System.out.println("cus_amount_single:" + cus_amount_single);
					double pack_amount_lco = (lco_amount_single * count);
//                  System.out.println("pack_amount_lco:" + pack_amount_lco);
					double pack_amount_cus = (cus_amount_single * count);
//                  System.out.println("pack_amount_cus:" + pack_amount_cus);
					BulkPackageDTO rl = new BulkPackageDTO();
					rl.setPackagename(c.getPackageMasterByBase(package_id).getProductname());
					rl.setLcoamount(Double.valueOf(df2.format(pack_amount_lco)));
					rl.setMrp(Double.valueOf(df2.format(pack_amount_cus)));
					rl.setLcocommission(Double.valueOf(df2.format(lco_amount_single)));
					rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));
					rl.setDays(days);
					rl.setCount(count);

					System.out.println("total_lco_amount=" + pack_amount_lco);
					total_lco_price += pack_amount_lco;
					total_customerprice += pack_amount_cus;
					rl_list.add(rl);
				}
				BulkPackageDTO rl = new BulkPackageDTO();
				rl.setLcobalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
				rl.setTotallcoamount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
				rl.setTotalcustomeramount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price
				if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
					rl.setAmountstatus(is.true_isactive);
				}

			} else {

				rl_list = new ArrayList<>();
				double total_lco_price = 0.0;
				double total_customerprice = 0.0;
				double lco_balance = c.getOperatorBalance(operatorid);
				int castype = c.getSubAccountsDetailsBySmartcard(smartcard).getCastype();
				int package_id = packagemasterRepository.getbyReferenceCasAndType(packageid, castype, pt.basetype)
						.getId();

				int count = listsize;
//	                System.out.println("count:" + count);
				double lco_amount_single = c.amount_calculation(days, package_id);
//	                System.out.println("lco_amount_single:" + lco_amount_single);
				double cus_amount_single = c.customer_amount_calculation(days, package_id);
//	                System.out.println("cus_amount_single:" + cus_amount_single);
				double pack_amount_lco = (lco_amount_single * count);
//	                System.out.println("pack_amount_lco:" + pack_amount_lco);
				double pack_amount_cus = (cus_amount_single * count);
//	                System.out.println("pack_amount_cus:" + pack_amount_cus);
				BulkPackageDTO rl = new BulkPackageDTO();
				rl.setPackagename(c.getPackageMasterByBase(package_id).getProductname());
				rl.setLcoamount(Double.valueOf(df2.format(pack_amount_lco)));
				rl.setMrp(Double.valueOf(df2.format(pack_amount_cus)));
				rl.setLcocommission(Double.valueOf(df2.format(lco_amount_single)));
				rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));
				rl.setDays(days);
				rl.setCount(count);

//	                System.out.println("total_lco_amount=" + pack_amount_lco);
				total_lco_price += pack_amount_lco;
				total_customerprice += pack_amount_cus;
				rl_list.add(rl);

				rl.setLcobalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
				rl.setTotallcoamount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
				rl.setTotalcustomeramount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price
				if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
					rl.setAmountstatus(is.true_isactive);
				}

			}
			if(!rl_list.isEmpty())
			{
				return ResponseEntity.ok(rl_list);
			}
			else
			{
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> bulkPackageUpdation(List<SubscriberDetails> selectedsublist, int packageid, String role,
			boolean isallpack, int opid, int plantype) {
		try {
			List<Integer> producttype = new ArrayList<>();
			BulkOperation bo = new BulkOperation();
			int userAgent = c.getUseragentByRole(role);
			Long before_id = c.getmaxBulkId();

			if (isallpack) {
				producttype.add(pt.basetype);
				producttype.add(pt.addontype);
				producttype.add(pt.channeltype);
			} else {
				producttype.add(pt.basetype);
			}

			for (Integer ptype : producttype) {
				for (SubscriberDetails sp : selectedsublist) {
					bo.setSmartcard(sp.getSmartcard());
					bo.setBoxId(sp.getBoxid());
					bo.setCasName(sp.getCasname());
					bo.setRemarks1(role);
					bo.setCusMobileNo(sp.getMobileno());
					bo.setCusAddress(sp.getAddress());
					bo.setOperatorName(c.getOperator(opid).getOperatorname());
					bo.setOperationType(pt.basetype); // package updation=1
					bo.setProductType(ptype);// base package1
					bo.setCasType(sp.getCastype());
					bo.setNewExpiryDate(sp.getExpirydate());
					bo.setOperatorId(opid);
					bo.setCustomerName(sp.getCustomername());
					bo.setUserAgent(userAgent);
					bo.setPlanId(plantype);
//	                    System.out.println(" customer name :  "+ sp.getCustomer_name_display());

					if (ptype == 1) {
						if (packageid == 0) {
							bo.setNewPackageId(Integer.parseInt(sp.getPackageid()));
						} else {
							int new_package_id = packagemasterRepository
									.getbyReferenceCasAndType(packageid, sp.getCastype(), pt.basetype).getId();
							bo.setNewPackageId(new_package_id);
						}
						bo.setPrePackageId(Integer.parseInt(sp.getPackageid()));
						bo.setPreExpiryDate(sp.getExpirydate());
						bo.setProductName(sp.getProductname());
						bo.setCreatedDate(Dateformat.getCurrentDatetime());
						bulkoperationRepository.save(bo);

					} else if (ptype == 2) {
						List<PackageMasterDTO> addonlist = packagemasterRepository
								.getAddondetailsBySmartcard(sp.getSmartcard());

						if (!addonlist.isEmpty()) {
							for (PackageMasterDTO addon : addonlist) {
								bo.setPrePackageId(addon.getPackageid());
								bo.setPreExpiryDate(addon.getExpirydate());
								bo.setProductName(addon.getProductname());
								bo.setNewPackageId(addon.getPackageid());
								bo.setCreatedDate(Dateformat.getcurrentdatetime());
								bulkoperationRepository.save(bo);
							}
						}

					} else if (ptype == 3) {
						List<PackageMasterDTO> alacartelist = packagemasterRepository
								.getAlacartedetailsBySmartcard(sp.getSmartcard());

						if (!alacartelist.isEmpty()) {
							for (PackageMasterDTO a : alacartelist) {
								bo.setPrePackageId((int) a.getPackageid());
								bo.setPreExpiryDate(a.getExpirydate());
								bo.setProductName(a.getProductname());
								bo.setNewPackageId((int) a.getPackageid());
								bulkoperationRepository.save(bo);
							}
						}
					}

				}

			}

			Long after_id = c.getmaxBulkId();
			if (after_id > before_id) {

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Bulk package updated successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Bulk package updated Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}
}
