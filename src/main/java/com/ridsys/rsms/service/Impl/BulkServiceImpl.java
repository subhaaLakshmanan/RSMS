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

import org.apache.commons.lang3.StringUtils;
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
import com.ridsys.rsms.THREAD.BulkAddonActivationThread;
import com.ridsys.rsms.THREAD.BulkAddonRemoveThread;
import com.ridsys.rsms.THREAD.BulkAlacarteActivationThread;
import com.ridsys.rsms.THREAD.BulkAlacarteRemoveThread;
import com.ridsys.rsms.THREAD.BulkBaseChangeThread;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.THREAD.BulkSubscriptionExtendThread;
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

//	private final int bulkFirsttimeactivationlisttype = 1;
//	private final int bulkReactivationlisttype = 3;
//	private final int bulkAddonlisttype = 4;
//	private final int bulkAlacartelisttype = 5;
//	private final int bulkDeactivationlisttype = 2;
//	private final int bulkAddonremovelist=6;
//	private final int bulkalacarteremovelist=7;
//	private final int bulksubscriptionlistype=8;
//	private final int bulkBasechangefilterlist=9;

	private int bulkoperationaddontype = 3;
	private int bulkopertionalacartetype = 4;
	private int bulkoperationaddonremovetype = 5;
	private int bulkopertionalacarteremovetype = 6;

	@Override
	public ResponseEntity<?> getBulkOperationFilterlist(String remarks, String date, int type) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {

			date = date == null ? Dateformat.getTodayDate() : date;
			switch (type) {
			case 1:// firsttimeactivation

			{
				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
				break;
			}
			case 2:// deactivation
			{
				list = bulkservicehistoryRepository.getDeactivationFilterlist(remarks, date);
				break;
			}
			case 3:// reactivation
			{
				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
				break;
			}
			case 4: {// addon

				list = bulkservicehistoryRepository.getBulkAddonFilterList(remarks, date);
				break;
			}
			case 5:// alacarte
			{
				list = bulkservicehistoryRepository.getBulkAddonFilterList(remarks, date);
				break;
			}
			case 6:// addon remove
			{
				list = bulkservicehistoryRepository.getBulkAddonAlacareRemovefilterList(remarks, date);
				break;
			}
			case 7:// alacarte remove
			{
				list = bulkservicehistoryRepository.getBulkAddonAlacareRemovefilterList(remarks, date);
				break;
			}
			case 8:// bulk subscription
			{
				list = bulkservicehistoryRepository.getBulkSubscriberExtendFilterList(remarks, date);
				break;
			}
			case 9: {
				list = bulkservicehistoryRepository.getBulkSubscriberExtendFilterList(remarks, date);
				break;
			}
			default:
				break;

			}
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
	public ResponseEntity<?> getBulkOperationRefreshList(String remarks, int type) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {
			switch (type) {
			case 1: {// activation

				list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);
				break;
			}
			case 2:// deactivation
			{
				list = bulkservicehistoryRepository.getDeactivationRefresh(remarks);
				break;
			}
			case 3:// reactivation
			{
				list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);
				break;
			}
			case 4: {// addon
				list = bulkservicehistoryRepository.getBulkAddonRefreshList(remarks);
				break;
			}
			case 5:// alacarte
			{
				list = bulkservicehistoryRepository.getBulkAddonRefreshList(remarks);
				break;
			}
			case 6:// addon remove
			{
				list = bulkservicehistoryRepository.getBulkAddonAlacareRemoveRefreshList(remarks);
				break;
			}
			case 7:// alacarte remove
			{
				list = bulkservicehistoryRepository.getBulkAddonAlacareRemoveRefreshList(remarks);
				break;
			}
			case 8: {
				list = bulkservicehistoryRepository.getBulkSubscriberExtendRefreshList(remarks);
				break;
			}
			case 9: {
				list = bulkservicehistoryRepository.getBulkSubscriberExtendRefreshList(remarks);
				break;
			}
			default:
				break;
			}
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

//	@Override
//	public ResponseEntity<?> getDeactivationFilterlist(String remarks, String date) {
//		List<BulkServiceDTO> list = new ArrayList<>();
//		try {
//			list = bulkservicehistoryRepository.getDeactivationFilterlist(remarks, date);
//
//		} catch (Exception e) {
//			System.out.println("Exception:" + e.getMessage());
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
//		}
//		if (!list.isEmpty()) {
//			return ResponseEntity.ok(list);
//		} else {
//			return ResponseEntity.noContent().build();
//		}
//	}
//
//	@Override
//	public ResponseEntity<?> getDeactivationRefresh(String remarks) {
//		List<BulkServiceDTO> list = new ArrayList<>();
//		try {
//
//			list = bulkservicehistoryRepository.getDeactivationRefresh(remarks);
//		} catch (Exception e) {
//			System.out.println("Exception:" + e.getMessage());
//		}
//		if (!list.isEmpty()) {
//			return ResponseEntity.ok(list);
//		} else {
//			return ResponseEntity.noContent().build();
//		}
//	}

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

	public ResponseEntity<?> bulkPackageUpdaionConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
			int packageid, int operatorid) {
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
//				int castype = c.getSubAccountsDetailsBySmartcard(smartcard).getCastype();
				int package_id = packagemasterRepository.getbyReferenceCasAndType(packageid, pt.rcastype, pt.basetype)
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
			if (!rl_list.isEmpty()) {
				return ResponseEntity.ok(rl_list);
			} else {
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

					if (ptype == pt.basetype) {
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

					} else if (ptype == pt.addontype) {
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

					} else if (ptype == pt.channeltype) {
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

	@Override
	public ResponseEntity<?> getAddonlistByCastype(int castype) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {

			for (PackageMasterDTO p : packagemasterRepository.getAddonlistByCastype(castype)) {
				String key = p.getProductname() + "(" + p.getId() + ")";
				responseMap.put(key, p.getId());
			}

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
	public ResponseEntity<?> getAlacartelistByCasType(int castype) {
		Map<String, Integer> responseMap = new HashMap<>();
		try {

			for (PackageMasterDTO p : packagemasterRepository.getAlacartelistByCastype(castype)) {
				String key = p.getProductname() + "(" + p.getId() + ")";
				responseMap.put(key, p.getId());
			}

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
	public ResponseEntity<?> uploadFileForAddonAndAlacarteActivation(MultipartFile file, int castype,
			List<String> addonlist, String role, int type, boolean iscollected, int retailerid, int optype,
			HttpServletRequest httprequest) {
		String result = "";
		if (file != null && !file.isEmpty()) {

			String filepath = c.uploadFileCommon(file, optype);
			int userAgent = c.getUseragentByRole(role);

			result = readBulkAddonAndAlacarteData(filepath, addonlist, type, castype, role, userAgent, iscollected,
					retailerid, optype, httprequest);

		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	private String readBulkAddonAndAlacarteData(String filepath, List<String> addonlist, int type, int castype,
			String role, int userAgent, boolean iscollected, int retailerid, int optype,
			HttpServletRequest httprequest) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			if (optype == 3 || optype == 4) {
				result = processRowsForBulkAddonAlacarteActivation(sheet, addonlist, type, castype, role, userAgent,
						iscollected, retailerid, optype, httprequest);
			} else {
				result = processRowsForBulkAddonAlacarteRemove(sheet, addonlist, type, castype, role, userAgent,
						iscollected, retailerid, optype, httprequest);
			}
			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception in read bulkaddon data: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	public String processRowsForBulkAddonAlacarteActivation(Sheet sheet, List<String> selectedlist, int type,
			int castype, String role, int userAgent, boolean iscollected, int retailerid, int optype,
			HttpServletRequest httprequest) {
		String result = "";
		try {

			if (selectedlist.size() > 0) {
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

						try {
							if (row.getCell(0) != null) {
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
							}
						} catch (Exception e) {
							System.out.println("Exception in read xls data:" + e.getMessage());
						} finally {
						}

						if (optype == bulkoperationaddontype) {
							if (!smartcard.isEmpty()) {

								smartcardlist.add(smartcard);

								String adding_product_ids_addon = "0";
								String addon_Product_id = "0";

								adding_product_ids_addon = (StringUtils.join(selectedlist, ","));
								System.out.println("adding_product_ids_addon  :  " + adding_product_ids_addon);

								String existproductlist = c.GetCardCurrentChannellist(smartcard, userAgent);

								System.out.println("existproductlist   :  " + existproductlist);

								addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard,
										existproductlist, adding_product_ids_addon, castype);

								addon_Product_id = addon_Product_id == null ? "0" : addon_Product_id;

								System.out.println("new_addon_product_list   :    " + addon_Product_id);

								BulkServiceHistory blog = new BulkServiceHistory();

								blog.setPackageid(addon_Product_id);
								blog.setAddingpackageid(adding_product_ids_addon);
								blog.setRemarks("addon_add");
								blog.setSmartcard(smartcard);
								blog.setCreateddate(Dateformat.getcurrentdatetime());
								bulkservicehistoryRepository.save(blog);

							}

							if ((rownum % 10) == 0) {
								BulkAddonActivationThread bulk_addon_active_thread = new BulkAddonActivationThread(
										"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
										iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository,
										pt, c, casapi);
								smartcardlist = new ArrayList<>();
								Thread.sleep(50);
							}

						}

						else if (optype == bulkopertionalacartetype) {

							if (!smartcard.isEmpty()) {
								smartcardlist.add(smartcard);

								String product_ids = "0";
								String adding_product_ids = "0";

								for (String productId : selectedlist) {

									adding_product_ids = "0".equals(adding_product_ids) ? productId + ","
											: adding_product_ids + productId + ",";

									if (c.checkAlacarteExpiryStatus(smartcard, Integer.parseInt(productId))) {
										product_ids = "0".equals(product_ids) ? productId + ","
												: product_ids + productId + ",";

									}
								}

								product_ids = product_ids.equals("0") ? product_ids
										: product_ids.substring(0, product_ids.length() - 1);
								adding_product_ids = adding_product_ids.equals("0") ? adding_product_ids
										: adding_product_ids.substring(0, adding_product_ids.length() - 1);

								BulkServiceHistory blog = new BulkServiceHistory();
								blog.setPackageid(product_ids);
								blog.setAddingpackageid(adding_product_ids);
								blog.setRemarks(pt.bulkAlacartefilterRemarks);
								blog.setSmartcard(smartcard);
								blog.setCreateddate(Dateformat.getCurrentDatetime());
								bulkservicehistoryRepository.save(blog);

							}

							if ((rownum % 10) == 0) {

								BulkAlacarteActivationThread bulk_addon_active_thread = new BulkAlacarteActivationThread(
										"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
										iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository,
										pt, c, casapi);
								smartcardlist = new ArrayList<>();
								Thread.sleep(50);
							}

						}

						z++;

					}

				}
				if (optype == bulkoperationaddontype) {
					if (smartcardlist.size() > 0) {

						BulkAddonActivationThread bulk_addon_active_thread = new BulkAddonActivationThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi);
						smartcardlist = new ArrayList<>();
					}
				} else if (optype == bulkopertionalacartetype) {
					if (smartcardlist.size() > 0) {

						BulkAlacarteActivationThread bulk_addon_active_thread = new BulkAlacarteActivationThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi);
						smartcardlist = new ArrayList<>();
					}
				}

				result = "BULK PRODUCT ACTIVATION STARTED,It will update on background!...";

			} else {
				result = "Please select product";

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in process rows for bulk addon activation:" + e.getMessage());
		}
		return result;
	}

	public String processRowsForBulkAddonAlacarteRemove(Sheet sheet, List<String> selectedlist, int type, int castype,
			String role, int userAgent, boolean iscollected, int retailerid, int optype,
			HttpServletRequest httprequest) {
		String result = "";
		try {

			if (selectedlist.size() > 0) {
				Iterator<Row> rowIterator = sheet.iterator();

				int z = 1;
				int rownum = 0;
				List<String> smartcardlist = new ArrayList<>();
				while (rowIterator.hasNext()) {
					Row row = rowIterator.next();
					rownum = row.getRowNum();
					if (rownum > 0) {
						String smartcard = "";

						try {
							if (row.getCell(0) != null) {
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
							}

						} catch (Exception e) {
							System.out.println("Exception in read xls data:" + e.getMessage());
						} finally {
						}

						if (optype == bulkoperationaddonremovetype) {
							if (!smartcard.isEmpty()) {

								smartcardlist.add(smartcard);

							}
							if ((rownum % 10) == 0) {
								BulkAddonRemoveThread addon_remove_thread = new BulkAddonRemoveThread(
										"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, castype,
										userAgent, retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi);
								System.out.println("row num === 10  " + smartcardlist.size());
								System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
								smartcardlist = new ArrayList<>();
								Thread.sleep(50);

							}

						}

						else if (optype == bulkopertionalacarteremovetype) {

							if (!smartcard.isEmpty()) {
								smartcardlist.add(smartcard);

							}

							if ((rownum % 10) == 0) {
								BulkAlacarteRemoveThread alacarte_remove_thread = new BulkAlacarteRemoveThread(
										"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, castype,
										userAgent, retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi);
								System.out.println("row num === 10  " + smartcardlist.size());
								System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
								smartcardlist = new ArrayList<>();
								Thread.sleep(50);

							}

						}

						z++;

					}

				}
				if (optype == bulkoperationaddonremovetype) {
					if (smartcardlist.size() > 0) {

						BulkAddonRemoveThread addon_remove_thread = new BulkAddonRemoveThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, castype, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi);
						System.out.println("row number 1 :  " + smartcardlist.size());

						smartcardlist = new ArrayList<>();
					}
				} else if (optype == bulkopertionalacarteremovetype) {
					if (smartcardlist.size() > 0) {

						BulkAlacarteRemoveThread alacarte_remove_thread = new BulkAlacarteRemoveThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, castype, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi);
						System.out.println("row number 1 :  " + smartcardlist.size());

						smartcardlist = new ArrayList<>();
					}
				}

				result = "BULK PRODUCT REMOVE STARTED It will update on Background!....";

			} else {
				result = "Please select product";

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in process rows for bulk addon remove:" + e.getMessage());
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForSubscriptionExtend(MultipartFile file, String role, int days, int type,
			int optype, boolean iscollected, int retailerid, HttpServletRequest httprequest) {
		try {
			String result = "";
			if (file != null && !file.isEmpty()) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				result = readBulkSubscriptionExtendData(filepath, type, userAgent, optype, days, httprequest,
						iscollected, retailerid);

			}
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in upload file bulk subscription extend:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private String readBulkSubscriptionExtendData(String filepath, int type, int userAgent, int optype, int days,
			HttpServletRequest httprequest, boolean iscollected, int retailerid) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkSubscriptionExtend(sheet, type, optype, days, userAgent,
							httprequest.getRemoteAddr(), iscollected, retailerid);
					
			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception in read bulk subscription extend data: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForBulkSubscriptionExtend(Sheet sheet, int type, int optype, int days, int userAgent,
			String ip, boolean iscollected, int retailerid) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			List<String> smartcardlist = new ArrayList<>();
			List<String> Subscribtion_date_List = new ArrayList<>();
			int z = 1;
			int rownum = 0;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();
				if (rownum > 0) {
					String smartcard = "";
					String Subscribtion_date = "";
					System.out.println("rownum: " + rownum);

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

					} catch (Exception e) {
						System.out.println(e.getMessage());
					} finally {
					}

					if (!smartcard.isEmpty()) {
						smartcardlist.add(smartcard);

						String expiry_date = c.getexistingSmartcardRechargeExpiryDate(smartcard);

						System.out.println("   expiry date  : " + expiry_date);
						Subscribtion_date_List.add(expiry_date);
						BulkServiceHistory blog = new BulkServiceHistory();

						blog.setRemarks(pt.bulkSubscriptionExtendFilterRemarks);
						blog.setSmartcard(smartcard);
						blog.setExtenddate(expiry_date);
						blog.setCreateddate(Dateformat.getcurrentdatetime());
						bulkservicehistoryRepository.save(blog);

						if ((rownum % 10) == 0) {
							BulkSubscriptionExtendThread Update_subscriptio_thread = new BulkSubscriptionExtendThread(
									"Activethread_set :: " + (rownum / 10), smartcardlist, days, userAgent, retailerid,
									iscollected, type, ip, bulkservicehistoryRepository, pt, c, casapi);
							System.out.println("row num === 10  " + smartcardlist.size());
							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
							smartcardlist = new ArrayList<>();
							Thread.sleep(50);

						}

					}
					z++;
				}

			}
			if (smartcardlist.size() > 0) {
				BulkSubscriptionExtendThread Update_subscriptio_thread = new BulkSubscriptionExtendThread(
						"Activethread_set :: " + (rownum / 10), smartcardlist, days, userAgent, retailerid, iscollected,
						type, ip, bulkservicehistoryRepository, pt, c, casapi);
				System.out.println("row number 1 :  " + smartcardlist.size());
				smartcardlist = new ArrayList<>();
			}
			result = "BULK UPDATE RECHARGE STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
			System.err.println("Exception in process rows for bulk subscriptionextend: " + e.getMessage());
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForBaseChange(MultipartFile file, String role, int packageid, int type,
			int optype, int billtype, int retailerid,double paidamount,double dueamount, HttpServletRequest httprequest) {
		try {
			
			String result = "";
			if (file != null && !file.isEmpty()) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				result = readBulkBaseChangeData(filepath, type,userAgent, optype,packageid,httprequest, billtype, retailerid,
					paidamount,dueamount);
						
			}
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in upload file bulk base change:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		
	}

	private String readBulkBaseChangeData(String filepath, int type, int userAgent, int optype, int packageid,
			HttpServletRequest httprequest, int billtype, int retailerid,double paidamount,double dueamount) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			
					result=processRowsForBulkBaseChange(sheet, type, optype, packageid, userAgent, httprequest.getRemoteAddr(),
							billtype, retailerid,paidamount,dueamount);

			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception in read bulk basechange data: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}
	private String processRowsForBulkBaseChange(Sheet sheet, int type, int optype, int packageid, int userAgent,
			String ip, int billtype, int retailerid,double paidamount,double dueamount) {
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

					} catch (Exception e) {
						System.out.println(e.getMessage());
					} finally {
					}
					if (!smartcard.isEmpty()) {
						smartcardlist.add(smartcard);

						if ((rownum % 10) == 0) {
							BulkBaseChangeThread Update_base_subscription_thread = new BulkBaseChangeThread(
									"Activethread_set :: " + (rownum / 10), smartcardlist, packageid, userAgent,
									retailerid, billtype, ip, type, paidamount,dueamount,bulkservicehistoryRepository, pt, c, casapi);
							System.out.println("row num === 10  " + smartcardlist.size());
							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
							smartcardlist = new ArrayList<>();
							Thread.sleep(50);

						}
					}

					z++;

				}

			}
			if (smartcardlist.size() > 0) {

				BulkBaseChangeThread Update_base_subscription_thread = new BulkBaseChangeThread(
						"Activethread_set :: " + (rownum / 10), smartcardlist, packageid, userAgent, retailerid,
						billtype, ip, type, paidamount,dueamount,bulkservicehistoryRepository, pt, c, casapi);
				System.out.println("row number 1 :  " + smartcardlist.size());
				smartcardlist = new ArrayList<>();
			}

			result = "BULK UPDATE BASE CHANGE STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
		}
return result;
	}
}
