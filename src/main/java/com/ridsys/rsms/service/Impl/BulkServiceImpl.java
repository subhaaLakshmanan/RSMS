package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import org.springframework.http.codec.multipart.PartHttpMessageWriter;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lowagie.text.Cell;
import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.BulkPackageDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.THREAD.BulkActiveThread;
import com.ridsys.rsms.THREAD.BulkAddonActivationThread;
import com.ridsys.rsms.THREAD.BulkAddonRemoveThread;
import com.ridsys.rsms.THREAD.BulkAlacarteActivationThread;
import com.ridsys.rsms.THREAD.BulkAlacarteRemoveThread;
import com.ridsys.rsms.THREAD.BulkBaseChangeThread;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.THREAD.BulkLcoChangeThread;
import com.ridsys.rsms.THREAD.BulkServiceStart;
import com.ridsys.rsms.THREAD.BulkSubscriptionCancelThread;
import com.ridsys.rsms.THREAD.BulkSubscriptionExtendThread;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkOperation;
import com.ridsys.rsms.models.BulkPackageUpdationServiceStatus;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.BulkOperationRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.request.UpdateAreaChangeRequest;
import com.ridsys.rsms.request.UpdateLcoChangeRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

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

	@Autowired
	private RSMSAPI a;

	@Autowired
	private PackageManage pm;

	@Autowired
	private EntityManager entityManager;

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
//	private final int bulkRefreshfilterlist=10;

	private int bulkoperationaddontype = 3;
	private int bulkopertionalacartetype = 4;
	private int bulkoperationaddonremovetype = 5;
	private int bulkopertionalacarteremovetype = 6;

	@Override
	public ResponseEntity<?> getBulkOperationFilterlist(String remarks, String date, int type) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {

			date = date == null || date.equals("null") ? Dateformat.getcurrentdate_ymd() : date;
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
//				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
				list = bulkservicehistoryRepository.getReactivateFilterlist(remarks, date);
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
			case 9: {// base change
				list = bulkservicehistoryRepository.getBulkSubscriberExtendFilterList(remarks, date);
				break;
			}
			case 10: {
				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
				break;
			}
			case 11:// cancel subscription
			{
				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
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
//				list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);

				list = bulkservicehistoryRepository.getReactivateRefresh(remarks);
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
			case 8: {// subscription extend
				list = bulkservicehistoryRepository.getBulkSubscriberExtendRefreshList(remarks);
				break;
			}
			case 9: {// base change
				list = bulkservicehistoryRepository.getBulkSubscriberExtendRefreshList(remarks);
				break;
			}
			case 10: {
				list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);
				break;
			}
			case 11:// cancel subscription
			{
				list = bulkservicehistoryRepository.getFirstTimeActivationRefresh(remarks);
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
		Map<String, Object> packageMap = new LinkedHashMap<>();
		try {
			boolean is_mv_client = c.getMsoMaster().getMsoName().contains("AJK");

			for (PackageMasterDTO p : packagemasterRepository.getallPackageListByType(type)) {
				if (is_mv_client && p.getCasproductid() == 5) {
					continue; // Skip adding this package to the pack_list if it's an MV client and the
								// product name starts with "FTA"
				}
				String key = p.getProductname() + "(" + p.getPackageid() + ")";
				packageMap.put(key, p.getPackageid());
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (!packageMap.isEmpty()) {
			return ResponseEntity.ok(packageMap);
		} else {
			return ResponseEntity.noContent().build();
		}

	}

	@Override
	public ResponseEntity<?> uploadFirsttimeActivation(MultipartFile file, int packageid, int type, int plantype,
			String role, String plan, int retailerid, HttpServletRequest httprequest) {
		String result = "";

		System.out.println("file:****" + file);
		if (file != null && !file.isEmpty() && packageid != 0 && plantype != 0 && type != 0) {

			String filepath = c.uploadFileCommon(file, type);
			System.out.println("filepath:****" + filepath);
			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkActivationData(filepath, packageid, type, plantype, plan, role, retailerid, httprequest);

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please select file, package id and plantype"));
		}
		if (result.contains("BULK ACTIVATION STARTED")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	private String readBulkActivationData(String filepath, int packageid, int type, int plantype, String plan,
			String role, int retailerid, HttpServletRequest httprequest) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkActivation(sheet, packageid, type, plantype, plan, role, retailerid,
					httprequest);
			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "File upload:" + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
			String role, int retailerid, HttpServletRequest httprequest) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			System.out.println("Processing bulk activation with type:" + type + ", packageid:" + packageid
					+ ", plantype:" + plantype + ", plan:" + plan);
			int z = 1;
			int rownum = 0;
			List<String> smartcardlist = new ArrayList<>();

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();

				if (rownum > 0) { // Skip header row
					String smartcard = "";
					String box_id = "";

					// Process smartcard and box_id
					try {
						smartcard = getCellValue(row.getCell(0));
						box_id = getCellValue(row.getCell(1));
					} catch (Exception e) {
						System.out.println("Error processing row " + rownum + ": " + e.getMessage());
					}

					if (smartcard != null && !smartcard.isEmpty()) {
						System.out.println("Processing smartcard: " + smartcard);
						if (smartcard.length() == 16) {
							smartcard = adjustSmartcard(smartcard);
						}

						if (type == 1 && c.checksmartcardnew(smartcard)) {
							smartcardlist.add(smartcard);
						} else if (type == 2 && c.checkSubAccountsSmartcard(smartcard)) {
							System.out.println("deactivation***********: " + smartcard);
							smartcardlist.add(smartcard);
						}
					}

					// After every 10 rows, start a new thread to process bulk
					// activation/deactivation
					if (rownum % 10 == 0) {
						System.out.println("thread call***********: " + smartcardlist.size());
						System.out.println("row call***********: " + rownum);
						result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan,
								plantype, role, retailerid, httprequest);
						Thread.sleep(50); // Optional sleep between batches
						smartcardlist.clear();

					}
					z++;
				}
			}
			System.out.println("smartcardlist.size:" + smartcardlist.size());

			// If there are any remaining smartcards after the loop, start the final thread

			if (smartcardlist.size() > 0) {
				if (type == 1) {
					result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan, plantype,
							role, retailerid, httprequest);
					smartcardlist.clear();
//					result = "BULK ACTIVATION STARTED, It will update in the background!";
				} else {
					result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan, plantype,
							role, retailerid, httprequest);
					smartcardlist.clear();
//					result = "BULK DEACTIVATION STARTED, It will update in the background!";
				}

			}

//			else {
//				result = type == 1 ? "smartcard is not available please check your file"
//						: "Smartcard is not available or Not Active. Please check your file.";
//
//			}

//			else {
//				if (type == 1 && smartcardlist.isEmpty()) {
//					result = "Please check your file";
//				} else {
//					result = "Smartcard is not available or Not Active. Please check your file.";
//				}
//			}

		} catch (Exception e) {
			System.out.println("Exception in bulk service IMPL: " + e.getMessage());
		}
		if (result.contains("BULK DEACTIVATION STARTED") || result.contains("BULK ACTIVATION STARTED")) {
			return result;
		} else {
			return "Smartcard is not available or Not Active. Please check your file.";
		}

	}

	// Helper method to extract cell value
	private String getCellValue(org.apache.poi.ss.usermodel.Cell cell) {
		if (cell == null) {
			return "";
		}

		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue().trim();
		case NUMERIC:
			return String.valueOf((long) cell.getNumericCellValue());
		default:
			return "";
		}
	}

	// Helper method to adjust smartcard
	private String adjustSmartcard(String smartcard) {
		String WithoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
		return WithoutLastDigit.substring(7, WithoutLastDigit.length());
	}

	// Method to start threads for bulk activation or deactivation
	private String startThreadForBulkActivationOrDeactivation(int type, List<String> smartcardlist, int packageid,
			String plan, int plantype, String role, int retailerid, HttpServletRequest httprequest) {
		System.out.println("smartcardlistsize:" + smartcardlist.size());
		String result = "";
		if (type == 1) { // Bulk activation
			BulkActiveThread bat = new BulkActiveThread("Activethread::" + System.currentTimeMillis(), smartcardlist,
					packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks, httprequest.getRemoteAddr(), c,
					casapi, bulkservicehistoryRepository, retailerid, pt, packagemasterRepository, pm,
					httprequest.getSession(), entityManager);

			bat.start();
			result = "BULK ACTIVATION STARTED, It will update in the background!";

		} else if (type == 2) { // Bulk deactivation
			System.out.println("smartcardlistsize deactivation:" + smartcardlist.size());
			BulkDeactiveThread deact = new BulkDeactiveThread("Deactivationthread::" + System.currentTimeMillis(),
					smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
					is.bulkdeactivationremark, casapi, bulkservicehistoryRepository, c);
			deact.start();
			result = "BULK DEACTIVATION STARTED, It will update in the background!";

		}
		return result;

	}

//	private String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
//			String role, HttpServletRequest httprequest) {
//		String result = "";
//		try {
//			Iterator<Row> rowIterator = sheet.iterator();
//			System.out.println("type:" + type + "packageid:" + packageid + "plantype:" + plantype + "plan:" + plan
//					+ "sheet:" + sheet);
//			int z = 1;
//			int rownum = 0;
//			List<String> smartcardlist = new ArrayList<>();
//			while (rowIterator.hasNext()) {
//				Row row = rowIterator.next();
//				rownum = row.getRowNum();
//				if (rownum > 0) {
//					String smartcard = "";
//					String box_id = "";
//
//					// MANDATORY
//					try {
//						switch (row.getCell(0).getCellType()) {
//						case STRING:
//							smartcard = row.getCell(0).getStringCellValue().trim();
//							break;
//						case NUMERIC:
//							smartcard = String.valueOf((long) row.getCell(0).getNumericCellValue());
//							break;
//						default:
//							smartcard = "";
//							break;
//						}
//						if (row.getCell(1) != null) {
//							switch (row.getCell(1).getCellType()) {
//							case STRING:
//								box_id = row.getCell(1).getStringCellValue().trim();
//								break;
//							case NUMERIC:
//								box_id = String.valueOf((long) row.getCell(1).getNumericCellValue());
//								break;
//							default:
//								box_id = "";
//								break;
//							}
//						} else {
//							System.out.println("Cell " + 1 + " is null");
//						}
//					} catch (Exception e) {
//						System.out.println(e.getMessage());
//					} finally {
//					}
//
//					System.out.println("smartcard: " + smartcard);
//					System.out.println("box_id: " + box_id);
//
//					int smartcardlength = smartcard.length();
//					String ensmartcard = "";
//					System.out.println("smartcard length==:" + smartcardlength);
//					if (smartcardlength == 16) {
//						String WithoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
//						System.out.println("last digit  " + WithoutLastDigit);
//						ensmartcard = WithoutLastDigit.substring(7, WithoutLastDigit.length());
//						int casid = smartcardallocationRepository.getCastype(ensmartcard);
//						if (casid == pt.enscurity) {
//							smartcard = ensmartcard;
//						} else {
//							smartcard = smartcard;
//						}
//					} else {
//						smartcard = smartcard;
//					}
//					System.out.println(
//							"smartcard is ----" + smartcard + "type:" + type + "plantype:" + plantype + "plan:" + plan);
//
//					if (type == 1) {
//						System.out.println("type1start***");
//						if (c.checksmartcardnew(smartcard)) {
//							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
//							// CHECK MANDATORY FIELDS ARE AVAILABLE
//							if (!smartcard.isEmpty()) {
//								smartcardlist.add(smartcard);
//							} else {
//								System.out.println("@@: " + smartcard);
//							}
//						}
//						if ((rownum % 10) == 0) {
//
//							BulkActiveThread bat = new BulkActiveThread("Activethread_set::" + (rownum / 10),
//									smartcardlist, packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks,
//									httprequest.getRemoteAddr(), c, casapi, bulkservicehistoryRepository,
//									httprequest.getSession(), entityManager);
////							threadService.startbulkActiveThread();
//							smartcardlist = new ArrayList<>();
//							
//						
//							
//							Thread.sleep(50);
//						}
//					} else if (type == 2) {
//						System.out.println("type2start***");
//						if (c.checkSubAccountsSmartcard(smartcard)) {
//							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
//							// CHECK MANDATORY FIELDS ARE AVAILABLE
//							if (!smartcard.isEmpty()) {
//								smartcardlist.add(smartcard);
//							} else {
//								System.out.println("@@: " + smartcard);
//							}
//						}
//						if ((rownum % 10) == 0) {
//							BulkDeactiveThread bdt = new BulkDeactiveThread("Deactivationthread_set::" + (rownum / 10),
//									smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
//									is.bulkdeactivationremark, casapi, bulkservicehistoryRepository, c);// for type 2
//																										// plan
//																										// value holds
//																										// reason
//																										// ,packageid
//																										// holds
//																										// useragent and
//																										// plantype hold
//																										// force status
//							smartcardlist = new ArrayList<>();
//							Thread.sleep(50);
//						}
//					}
//					z++;
//				}
//
//			}
//			if (type == 1) {
//				System.out.println("type1***********:" + smartcardlist.size());
//				if (smartcardlist.size() > 0) {
//					System.out.println("type1:**********activation" + type);
//					BulkActiveThread bat = new BulkActiveThread("Activethread_set::" + (rownum / 10), smartcardlist,
//							packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks,
//							httprequest.getRemoteAddr(), c, casapi, bulkservicehistoryRepository,
//							httprequest.getSession(), entityManager);
//					
////					threadService.startbulkActiveThread();
//					
//					smartcardlist = new ArrayList<>();
//					result = "BULK ACTIVATION STARTED,It will update on background!...";
//				} else {
//					result = "Smartcard is not available Please check your file";
//				}
//
//			} else if (type == 2) {
//				System.out.println("type2***********:");
//				if (smartcardlist.size() > 0) {
//
//					BulkDeactiveThread bdt = new BulkDeactiveThread("Deactivationthread_set::" + (rownum / 10),
//							smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
//							is.bulkdeactivationremark, casapi, bulkservicehistoryRepository, c);
//					smartcardlist = new ArrayList<>();
//
//					result = "BULK DEACTIVATION STARTED,It will update on background!...";
//
//				} else {
//					result = "Smartcard is not active status or smartcard is not available please check your file";
//				}
//			}
//			System.out.println("result***********:" + result);
//
//		} catch (Exception e) {
//			System.out.println("Exception in bulk service IMPL:" + e.getMessage());
//		}
//		return result;
//
//	}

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
			int retailerid, HttpServletRequest httprequest) {
		String result = "";
		if (file != null && !file.isEmpty() && type != 0) {

			String filepath = c.uploadFileCommon(file, type);
			int userAgent = c.getUseragentByRole(role);
			int force_status = is.initial_integer_value;

			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkActivationData(filepath, userAgent, type, force_status, reason, role, retailerid,
					httprequest);

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		}
		if (result.contains("BULK DEACTIVATION STARTED")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListByOperatoridAndStatus(int operatorid, int status, int type) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (type == 1) {// type 1 is pending list

				list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatus(operatorid, status);

			} else {// type 2 is success list

				if (status == 0) {
					list = bulkoperationRepository.getPackageBulkListByOperatoridAndStatus(operatorid, status);
				} else {
					list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatus(operatorid, status);
					System.out.println("listsize:" + list.size());
				}

			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListByFromdateTodateAndStatus(String fromdate, String todate, int status,
			int type) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (type == 1) {// type 1 is for pending

				list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatus(fromdate, todate, status);
			} else {

				if (status == 0) {
					list = bulkoperationRepository.getPackageBulkListByCreatedDateAndStatus(fromdate, todate, status);
				} else {
					list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatus(fromdate, todate,
							status);
				}
			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAllBulkPackageListBySearchnameAndStatus(String searchname, int status, int type) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			if (type == 1) {
				list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatus("%" + searchname + "%",
						status);
			} else {
				if (status == 0) {
					list = bulkoperationRepository.getPackageBulkListBySearchnameAndStatus("%" + searchname + "%",
							status);
				} else {
					list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatus("%" + searchname + "%",
							status);
				}
			}
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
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
			System.out.println("operatorid:" + operatorid);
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
								Dateformat.getcurrentdatetime(), result,String.valueOf(s.getPackageid()));
						bulkservicehistoryRepository.save(bsh);

					}

				}

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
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
				if (searchname == null || searchname.equals("") || searchname.equals("0")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatorid(operatorid);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndSearchname(operatorid,
							"%" + searchname + "%");
				}
			} else {

				boolean isrecurring = type == 2 ? true : false;

				if (searchname == null || searchname.equals("") || searchname.equals("0")) {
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
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist, boolean isrecur) {
		String result = "";
		try {
			if (recurringlist.size() > 0) {

				boolean isrecurring = isrecur ? is.true_isactive : is.false_isactive;
				for (RecurringSubscriberDTO r : recurringlist) {
					if (c.UpdateIsRecurringSubscriberAccounts(r.getSmartcard(), isrecurring)) {

						c.UpdateIsRecurringSmartcardPackage(r.getSmartcard(), isrecurring);

						c.UpdateIsRecurringAddonpackage(r.getSmartcard(), isrecurring);

						c.UpdateIsRecurringAlacarte(r.getSmartcard(), isrecurring);

						result = "Success";

						String remarks = isrecurring ? "Recuring On" : "Recuring Off";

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
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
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

			if (fromdate == null || todate == null || fromdate.equals("undefined") || todate.equals("undefined")) {
				fromdate = Dateformat.getCurrentDatetime();
				todate = Dateformat.getCurrentDatetime();
			}
			System.out.println("packageid initial:" + packageid);

			System.out.println("packageid:" + packageid);
			list = packageid == 0
					? smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatorid(fromdate, todate,
							operatorid)
					: smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridAndOrderId(fromdate,
							todate, operatorid, packageid);
			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> bulkPackageUpdationConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
			int packageid, int operatorid) {
		List<BulkPackageDTO> rl_list = new ArrayList<>();
		try {
			int days = c.getPlanDays(plantype);

			Map<String, Integer> counts = new HashMap<String, Integer>();
//			int listsize = selectedsublist.size();
//			if (packageid == 0) {
			for (SubscriberDetails str : selectedsublist) {
				if (counts.containsKey(String.valueOf(str.getPackageid()))) {
					counts.put(String.valueOf(str.getPackageid()), counts.get(String.valueOf(str.getPackageid())) + 1);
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
				System.out.println("pack_amount_lco:" + pack_amount_lco);
				double pack_amount_cus = (cus_amount_single * count);
				System.out.println("pack_amount_cus:" + pack_amount_cus);
				BulkPackageDTO rl = new BulkPackageDTO();
				rl.setPackagename(c.getPackageMasterByBase(package_id).getProductname());
				rl.setTotallcoamount(Double.valueOf(df2.format(pack_amount_lco)));
				rl.setTotalcustamount(Double.valueOf(df2.format(pack_amount_cus)));
				rl.setLcoprice(Double.valueOf(df2.format(lco_amount_single)));
				rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));
				rl.setDays(days);
				rl.setCount(count);

				System.out.println("total_lco_amount=" + pack_amount_lco);
				total_lco_price += pack_amount_lco;
				total_customerprice += pack_amount_cus;
				rl_list.add(rl);
			}

			System.out.println("total_lco_amount=" + lco_balance + "totallcoprice:" + total_lco_price);
			System.out.println("totalcustomerprice:" + total_customerprice);
			BulkPackageDTO rl = new BulkPackageDTO();
			rl.setLcobalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
			rl.setTotal_lcoamount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
			rl.setTotalcustomeramount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price
			if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
				rl.setAmountstatus(is.true_isactive);
			}

//			} 

//			else {
//				System.out.println("package_id:" + packageid);
//				rl_list = new ArrayList<>();
//				double total_lco_price = 0.0;
//				double total_customerprice = 0.0;
//				double lco_balance = c.getOperatorBalance(operatorid);
//
//				int count = listsize;
////	                System.out.println("count:" + count);
//				double lco_amount_single = c.amount_calculation(days, packageid);
////	                System.out.println("lco_amount_single:" + lco_amount_single);
//				double cus_amount_single = c.customer_amount_calculation(days, packageid);
////	                System.out.println("cus_amount_single:" + cus_amount_single);
//				double pack_amount_lco = (lco_amount_single * count);
////	                System.out.println("pack_amount_lco:" + pack_amount_lco);
//				double pack_amount_cus = (cus_amount_single * count);
////	                System.out.println("pack_amount_cus:" + pack_amount_cus);
//				BulkPackageDTO rl = new BulkPackageDTO();
//				String packagename = "";
//				PackageMaster p = c.getPackageMasterByBase(packageid);
//				if (p != null) {
//					packagename = p.getProductname();
//				}
//				rl.setPackagename(packagename);
//				rl.setTotallcoamount(Double.valueOf(df2.format(pack_amount_lco)));
//				rl.setTotalcustamount(Double.valueOf(df2.format(pack_amount_cus)));
//				rl.setLcoprice(Double.valueOf(df2.format(lco_amount_single)));
//				rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));
//				rl.setDays(days);
//				rl.setCount(count);
//
//				System.out.println("total_lco_amount=" + pack_amount_lco);
//				total_lco_price += pack_amount_lco;
//				total_customerprice += pack_amount_cus;
//				rl_list.add(rl);
//
//				rl.setLcobalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
////				rl.setTotal_lcoamount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
////				rl.setTotalcustomeramount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price
//				if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
//					rl.setAmountstatus(is.true_isactive);
//				}
//				System.out.println("total_lco_amount=" + total_lco_price + "totalcustomerprice:+total_customerprice"
//						+ total_customerprice);
//				System.out.println("totalcustomerprice:+total_customerprice" + total_customerprice);
//
//			}
//			

			if (!rl_list.isEmpty()) {
				return ResponseEntity.ok(rl_list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> bulkPackageUpdation(List<SubscriberDetails> selectedsublist, int packageid, String role,
			int opid, int plantype) {
		try {
//			List<Integer> producttype = new ArrayList<>();

			int userAgent = c.getUseragentByRole(role);
			Long before_id = c.getmaxBulkId();
			System.out.println("packageid:******" + packageid + "size:" + selectedsublist.size());
//			if (isallpack) {
//				producttype.add(pt.basetype);
//				producttype.add(pt.addontype);
//				producttype.add(pt.channeltype);
//			} else {
//				producttype.add(pt.basetype);
//			}
//			producttype.add(pt.basetype);
//			for (Integer ptype : producttype) {
			for (SubscriberDetails sp : selectedsublist) {

				SubscriberAccountsDTO sa = c.getSubscriberAccount(sp.getSmartcard());
				SubscriberMst sub = c.getSubscriberMstDetailsbySubId(sa.getSubid());
				BulkOperation bo = new BulkOperation();
				bo.setSmartcard(sp.getSmartcard());
				bo.setBoxId(sp.getBoxid());
				bo.setCasName(sp.getCasname());
				bo.setRemarks1(role);
				bo.setCusMobileNo(sp.getMobileno());
				bo.setCusAddress(sp.getAddress());
				bo.setOperatorName(c.getOperator(sub.getOperatorid()).getOperatorname());
				bo.setOperationType(pt.basetype); // package updation=1
				bo.setProductType(pt.basetype);// base package1
				bo.setCasType(sp.getCastype());
				bo.setNewExpiryDate(sp.getExpirydate());
				bo.setOperatorId(sub.getOperatorid());
				bo.setCustomerName(sp.getCustomername());
				bo.setUserAgent(userAgent);
				bo.setPlanId(plantype);

//				if (packageid == 0) {
//					bo.setNewPackageId(Integer.parseInt(sp.getPackageid()));
//				} else {
//
//					bo.setNewPackageId(packageid);
//				}

				bo.setNewPackageId(Integer.parseInt(sp.getPackageid()));
				bo.setPrePackageId(Integer.parseInt(sp.getPackageid()));
				bo.setPreExpiryDate(sp.getExpirydate());
				bo.setProductName(sp.getProductname());
				bo.setCreatedDate(Dateformat.getCurrentDatetime());
				bulkoperationRepository.save(bo);
				System.out.println("inserted:***********");

//					}

//					else if (ptype == pt.addontype) {
//						List<PackageMasterDTO> addonlist = packagemasterRepository
//								.getAddondetailsBySmartcard(sp.getSmartcard());
//
//						if (!addonlist.isEmpty()) {
//							for (PackageMasterDTO addon : addonlist) {
//								bo.setPrePackageId(addon.getPackageid());
//								bo.setPreExpiryDate(addon.getExpirydate());
//								bo.setProductName(addon.getProductname());
//								bo.setNewPackageId(addon.getPackageid());
//								bo.setCreatedDate(Dateformat.getcurrentdatetime());
//								bulkoperationRepository.save(bo);
//							}
//						}
//
//					}
//else if (ptype == pt.channeltype) {
//						List<PackageMasterDTO> alacartelist = packagemasterRepository
//								.getAlacartedetailsBySmartcard(sp.getSmartcard());
//
//						if (!alacartelist.isEmpty()) {
//							for (PackageMasterDTO a : alacartelist) {
//								bo.setPrePackageId((int) a.getPackageid());
//								bo.setPreExpiryDate(a.getExpirydate());
//								bo.setProductName(a.getProductname());
//								bo.setNewPackageId((int) a.getPackageid());
//								bulkoperationRepository.save(bo);
//							}
//						}
//					}
//					

			}

//			}

			Long after_id = c.getmaxBulkId();
			if (after_id > before_id) {

				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Bulk package updated successfully"));

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Bulk package updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAddonlistByCastype(int castype) {
		Map<String, Integer> responseMap = new LinkedHashMap<>();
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
		Map<String, Integer> responseMap = new LinkedHashMap<>();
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
	public ResponseEntity<?> uploadFileForAddonAndAlacarteActivation(MultipartFile file, List<String> addonlist,
			String role, int type, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest) {
		String result = "";
		System.out.println("addolistsize************:" + addonlist.size() + "addonlist:" + addonlist);
		if (file != null && !file.isEmpty() && type != 0 && optype != 0 && !addonlist.equals("0")) {

			String filepath = c.uploadFileCommon(file, optype);
			int userAgent = c.getUseragentByRole(role);

			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkAddonAndAlacarteData(filepath, addonlist, type, role, userAgent, iscollected, retailerid,
					optype, httprequest);

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please select castype and addonpackage"));
		}
		System.out.println("bulkalacarte or addon:***" + result);
		if (result.contains("BULK ADDON PRODUCT REMOVE STARTED")
				|| result.contains("BULK ALACARTE PRODUCT REMOVE STARTED")
				|| result.contains("BULK PRODUCT ADDON ACTIVATION STARTED")
				|| result.contains("BULK PRODUCT ALACARTE ACTIVATION STARTED")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	private String readBulkAddonAndAlacarteData(String filepath, List<String> addonlist, int type, String role,
			int userAgent, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {
			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			if (optype == bulkoperationaddontype || optype == bulkopertionalacartetype) {
				result = processRowsForBulkAddonAlacarteActivation(sheet, addonlist, type, role, userAgent, iscollected,
						retailerid, optype, httprequest);
			} else {
				result = processRowsForBulkAddonAlacarteRemove(sheet, addonlist, type, role, userAgent, iscollected,
						retailerid, optype, httprequest);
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
					System.out.println(
							"----------------------------------------------------------------------------------------------"
									+ rownum);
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

								SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
								String adding_product_ids_addon = "0";
								String addon_Product_id = "0";

								adding_product_ids_addon = (StringUtils.join(selectedlist, ","));// order id
								System.out.println("adding_product_ids_addon  :  " + adding_product_ids_addon);

								String selectedaddonidlist = packagemasterRepository
										.packageIdList(adding_product_ids_addon, sub.getCastype(), pt.addontype);// getting
																													// package
																													// master
																													// id

								System.out.println("  selectedaddonidlist:  " + selectedaddonidlist);

								String existproductlist = c.GetCardCurrentChannellist(smartcard, userAgent);// getting
																											// current
																											// channellist

								System.out.println("existproductlist   :  " + existproductlist);

//								addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard,
//										existproductlist, adding_product_ids_addon, castype);

								addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard,
										existproductlist, selectedaddonidlist, sub.getCastype());

								addon_Product_id = addon_Product_id == null ? "0" : addon_Product_id;

								System.out.println("new_addon_product_list   :    " + addon_Product_id);

								BulkServiceHistory blog = new BulkServiceHistory();

								blog.setPackageid(addon_Product_id);// existing addon id
								blog.setAddingpackageid(selectedaddonidlist);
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
								bulk_addon_active_thread.start();
								result = "BULK PRODUCT ADDON ACTIVATION STARTED,It will update on background!...";
								smartcardlist.clear();
								Thread.sleep(50);
							}

						}

						else if (optype == bulkopertionalacartetype) {

							if (!smartcard.isEmpty()) {
								smartcardlist.add(smartcard);

								String product_ids = "0";
								String adding_product_ids = "0";
								SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
								for (String productId : selectedlist) {

									int selectedid = packagemasterRepository.getpackageId(Integer.parseInt(productId),
											sub.getCastype(), pt.channeltype);// getting id value

									System.out.println("selectedid alacarte:" + selectedid);
//									adding_product_ids = "0".equals(adding_product_ids) ? productId + ","
//											: adding_product_ids + productId + ",";

									adding_product_ids = "0".equals(adding_product_ids) ? selectedid + ","
											: adding_product_ids + selectedid + ",";
									System.out.println("selectedid adding_product_ids:" + adding_product_ids);
									if (!c.checkAlacarteExpiryStatus(smartcard, selectedid)) {
										product_ids = "0".equals(product_ids) ? selectedid + ","
												: product_ids + selectedid + ",";

									}
								}

								product_ids = product_ids.equals("0") ? product_ids
										: product_ids.substring(0, product_ids.length() - 1);
								adding_product_ids = adding_product_ids.equals("0") ? adding_product_ids
										: adding_product_ids.substring(0, adding_product_ids.length() - 1);
								System.out.println("selectedid product_ids:" + product_ids);
								System.out.println("selectedid adding_product_ids:" + adding_product_ids);
								BulkServiceHistory blog = new BulkServiceHistory();
								blog.setPackageid(product_ids);
								blog.setAddingpackageid(adding_product_ids);
								blog.setRemarks(pt.bulkAlacartefilterRemarks);
								blog.setSmartcard(smartcard);
								blog.setCreateddate(Dateformat.getCurrentDatetime());
								bulkservicehistoryRepository.save(blog);

							}
							System.out.println("  listsize:  " + smartcardlist.size());
							System.out.println("  rowsize:  " + rownum % 10);
							if ((rownum % 10) == 0) {
								System.out.println("bulk alacarte start:  " + smartcardlist.size());
								try {
									BulkAlacarteActivationThread bulk_alacarte_active_thread = new BulkAlacarteActivationThread(
											"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent,
											retailerid, iscollected, type, httprequest.getRemoteAddr(),
											bulkservicehistoryRepository, pt, c, casapi);
									bulk_alacarte_active_thread.start();
									result = "BULK PRODUCT ALACARTE ACTIVATION STARTED,It will update on background!...";
									Thread.sleep(50);
								} catch (Exception e) {
									System.out.println("inner thread exception");
								}
								smartcardlist.clear();
//								
							}
						}

						z++;

					}

				}
				System.out.println("after for loop smartlistsize:" + smartcardlist.size());

				if (smartcardlist.size() > 0) {

					if (optype == bulkoperationaddontype) {

						BulkAddonActivationThread bulk_addon_active_thread = new BulkAddonActivationThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi);
						bulk_addon_active_thread.start();
						smartcardlist.clear();
						result = "BULK PRODUCT ADDON ACTIVATION STARTED,It will update on background!...";

					} else {// bulkopertionalacartetype)
						System.out.println("smartlistsize:" + smartcardlist.size());

						System.out.println("Second if condition working in bulk alacarte");

						BulkAlacarteActivationThread bulk_alacarte_active_thread = new BulkAlacarteActivationThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi);
						bulk_alacarte_active_thread.start();
						smartcardlist.clear();
						result = "BULK PRODUCT ALACARTE ACTIVATION STARTED,It will update on background!...";

					}
				}

//				else {
//					result = "Smartcard Not available or smartcard status is not Active, Please check your file";
//				}

			} else {
				result = "Please select product";

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in process rows for bulk addon activation:" + e.getMessage());
		}

		if (result.contains("BULK PRODUCT ADDON ACTIVATION STARTED")
				|| result.contains("BULK PRODUCT ALACARTE ACTIVATION STARTED")) {
			return result;
		} else {
			return "Smartcard Not available or smartcard status is not Active, Please check your file";
		}

	}

	public String processRowsForBulkAddonAlacarteRemove(Sheet sheet, List<String> selectedlist, int type, String role,
			int userAgent, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest) {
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
										"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, userAgent,
										retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi);

								System.out.println("row num === 10  " + smartcardlist.size());
								System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");

								addon_remove_thread.start();
								result = "BULK ADDON PRODUCT REMOVE STARTED, It will update on Background!....";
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
										"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, userAgent,
										retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi);
								System.out.println("row num === 10  " + smartcardlist.size());
								System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
								alacarte_remove_thread.start();
								result = "BULK ALACARTE PRODUCT REMOVE STARTED, It will update on Background!....";

								smartcardlist = new ArrayList<>();
								Thread.sleep(50);

							}

						}

						z++;

					}

				}

				if (smartcardlist.size() > 0) {
					if (optype == bulkoperationaddonremovetype) {

						BulkAddonRemoveThread addon_remove_thread = new BulkAddonRemoveThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi);
						System.out.println("row number 1 :  " + smartcardlist.size());
						addon_remove_thread.start();
						smartcardlist = new ArrayList<>();
						result = "BULK ADDON PRODUCT REMOVE STARTED, It will update on Background!....";

					} else {// (optype == bulkopertionalacarteremovetype) {

						BulkAlacarteRemoveThread alacarte_remove_thread = new BulkAlacarteRemoveThread(
								"Activethread_set :: " + (rownum / 10), smartcardlist, selectedlist, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi);
						System.out.println("row number 1 :  " + smartcardlist.size());
						alacarte_remove_thread.start();
						smartcardlist = new ArrayList<>();
						result = "BULK ALACARTE PRODUCT REMOVE STARTED, It will update on Background!....";

					}

				}

//				else {
//					result = "Smartcard is not available please check your file";
//				}

			} else {
				result = "Please select product";

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception in process rows for bulk addon remove:" + e.getMessage());
		}

		if (result.contains("BULK ADDON PRODUCT REMOVE STARTED")
				|| result.contains("BULK ALACARTE PRODUCT REMOVE STARTED")) {
			return result;
		} else {
			return "Smartcard is not available please check your file";
		}

	}

	@Override
	public ResponseEntity<?> uploadFileForSubscriptionExtend(MultipartFile file, String role, int days, int type,
			int optype, boolean iscollected, int retailerid, HttpServletRequest httprequest) {
		try {
			String result = "";
			if (file != null && !file.isEmpty() && type != 0 && days != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkSubscriptionExtendData(filepath, type, userAgent, optype, days, httprequest,
						iscollected, retailerid);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your type,days and optype value"));
			}
			if (result.contains("BULK UPDATE SUBSCRIPTION EXTEND STARTED")) {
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
						int packageid = c.getexistingpackage_id(smartcard);
						System.out.println("   expiry date  : " + expiry_date);
						Subscribtion_date_List.add(expiry_date);
						BulkServiceHistory blog = new BulkServiceHistory();
						blog.setPackageid(String.valueOf(packageid));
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
							Update_subscriptio_thread.start();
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
				Update_subscriptio_thread.start();
				smartcardlist = new ArrayList<>();
				result = "BULK UPDATE SUBSCRIPTION EXTEND STARTED,It will update on background!...";
			} else {
				result = "Smartcard is not available please check your file";
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.err.println("Exception in process rows for bulk subscriptionextend: " + e.getMessage());
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForBaseChange(MultipartFile file, String role, int packageid, int type,
			int optype, int billtype, int retailerid, double paidamount, double dueamount,
			HttpServletRequest httprequest) {
		try {

			String result = "";
			if (file != null && !file.isEmpty() && packageid != 0 && type != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				System.out.println("filepath***:" + filepath);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkBaseChangeData(filepath, type, userAgent, optype, packageid, httprequest, billtype,
						retailerid, paidamount, dueamount);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please select package"));
			}
			if (result.contains("BULK UPDATE BASE CHANGE STARTED")) {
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
			HttpServletRequest httprequest, int billtype, int retailerid, double paidamount, double dueamount) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForBulkBaseChange(sheet, type, optype, packageid, userAgent,
					httprequest.getRemoteAddr(), billtype, retailerid, paidamount, dueamount);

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
			String ip, int billtype, int retailerid, double paidamount, double dueamount) {
		String result = "";
		try {
			System.out.println("type:" + type + "optype:" + optype + "packageid:" + packageid);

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
									retailerid, billtype, ip, type, paidamount, dueamount, bulkservicehistoryRepository,
									pt, c, casapi);
							Update_base_subscription_thread.start();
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
						billtype, ip, type, paidamount, dueamount, bulkservicehistoryRepository, pt, c, casapi);
				System.out.println("row number 1 :  " + smartcardlist.size());
				Update_base_subscription_thread.start();
				smartcardlist = new ArrayList<>();
			}

			result = "BULK UPDATE BASE CHANGE STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
		}
		return result;
	}

	@Override
	public ResponseEntity<?> getBulkPackageServiceStatus() {

		BulkPackageUpdationServiceStatus bps = new BulkPackageUpdationServiceStatus();
		try {

			File f = new File(is.bulkPackagePath);
			boolean result = (f.exists() && f.isFile());
			if (result) {
				bps.setServiceStatus(is.bulkRunningStatus);
				bps.setServiceState(is.true_isactive);
			} else {
				bps.setServiceStatus(is.bulkStopStatus);
				bps.setServiceState(is.false_isactive);

			}

			return ResponseEntity.ok(bps);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> StartOrStopBulkPackageService(boolean type) {
		String result = "";
		try {
			BulkServiceStart b = new BulkServiceStart();
			result = type ? b.bulk_service_start() : b.bulk_service_stop();
			return ResponseEntity.ok(result);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getLcochangeSubscriberList(int operatorid, int areaid, int streetid) {
		List<LcoChangeDTO> list = new ArrayList<>();
		try {
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select operatorid"));
			}

			if (areaid == 0) {
				list = subscribermstRepository.getLcoChangeSubscriberListByOperatorid(operatorid);

			} else if (areaid > 0 && streetid == 0) {
				list = subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaId(operatorid, areaid);
			} else if (areaid > 0 && streetid > 0) {
				list = subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(operatorid,
						areaid, streetid);
			}

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateLcoChangeSubscriber(UpdateLcoChangeRequest lc, HttpServletRequest httprequest) {
		int res = 0;
		try {
			if (lc.getSubscriberlist().isEmpty() || lc.getSubscriberlist() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one subscriber"));
			}
			if (lc.getOperatorid() == 0 || lc.getAreaid() == 0 || lc.getStreetid() == 0 || lc.getType()==0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select operator or area or street or check type"));
			}
			MsoMaster msoMaster = c.getMsoMaster();
			if (msoMaster == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("MSO Master not found."));
			}
			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();
			String remarks = lc.getRole() + httprequest.getRemoteAddr();
			int userAgent = c.getUseragentByRole(lc.getRole());
			for (LcoChangeDTO s : lc.getSubscriberlist()) {
				String into = is.intendto;
				String smartcard = s.getSmartcard();

				SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, lc.getRole(), lc.getRetailerid(), lc.getType(),
						httprequest.getRemoteAddr(), remarks);

				String result = a.changeLco(smartcard, lc.getAreaid(), lc.getStreetid(), into, lc.getOperatorid(),
						s.getOperatorid(), s.getId(), s.getId(), userAgent, msoId, password, subinfo,
						is.false_isactive);

				if (result.contains("Success")) {
					res++;
				}

			}
			if (res > 0) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Lco Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Lco Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAreaChangeSubscriberList(int operatorid) {
		List<AreaChangeDTO> list = new ArrayList<>();
		try {

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one Operator"));
			}
			list = subscribermstRepository.getAreaChangeListByOperatorId(operatorid);
			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
			return ResponseEntity.ok(list);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> updateAreaChangeSubscriber(UpdateAreaChangeRequest ac) {
		int res = 0;
		try {
			if (ac.getSubscriberlist().isEmpty() || ac.getSubscriberlist() == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one subscriber"));
			}
			if (ac.getOperatorid() == 0 || ac.getAreaid() == 0 || ac.getStreetid() == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select operator or area or street"));
			}

			for (AreaChangeDTO a : ac.getSubscriberlist()) {
				if (subscribermstRepository.updateubscribermstOperator(ac.getOperatorid(), ac.getAreaid(),
						ac.getStreetid(), a.getId()) > 0) {
					c.insertOperatorUpdateHistory(a.getSmartcard(), ac.getOperatorid(), ac.getOperatorid(), a.getId(),
							ac.getAreaid(), ac.getStreetid(), a.getId());
					res++;
				}
			}
			if (res > 0) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Area Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Area Updation Failed"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> uploadFileForSubscriptionCancel(MultipartFile file, String role, int type, int retailerid,
			int optype, HttpServletRequest httprequest) {
		try {

			String result = "";
			if (file != null && !file.isEmpty() && type != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkCancelSubscribtionData(filepath, type, userAgent, httprequest, retailerid, role);

				if (result.contains("BULK UPDATE CANCELLATION STARTED")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.OK)
						.body(new MessageResponse("Please check your type and optype input value"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private String readBulkCancelSubscribtionData(String filepath, int type, int userAgent,
			HttpServletRequest httprequest, int retailerid, String role) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForCancelSubscribtion(sheet, type, userAgent, httprequest.getRemoteAddr(), retailerid,
					role);

			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception in read bulk cancel subscription data: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForCancelSubscribtion(Sheet sheet, int type, int userAgent, String ip, int retailerid,
			String role) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			int z = 1;
			int rownum = 0;
			String remarks = pt.bulkSubscriptionCancelRemarks;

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

							BulkSubscriptionCancelThread Update_subscription_cancel_thread = new BulkSubscriptionCancelThread(
									"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid, type,
									ip, bulkservicehistoryRepository, pt, c, casapi, pm, role, remarks);
							System.out.println("row num === 10  " + smartcardlist.size());
							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
							Update_subscription_cancel_thread.start();
							smartcardlist = new ArrayList<>();
							Thread.sleep(50);

						}
					}

					z++;

				}

			}
			if (smartcardlist.size() > 0) {

				BulkSubscriptionCancelThread Update_subscription_cancel_thread = new BulkSubscriptionCancelThread(
						"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid, type, ip,
						bulkservicehistoryRepository, pt, c, casapi, pm, role, remarks);
				Update_subscription_cancel_thread.start();
				System.out.println("row number 1 :  " + smartcardlist.size());
				smartcardlist = new ArrayList<>();
			}

			result = "BULK UPDATE CANCELLATION STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForBulkLcoTransfer(MultipartFile file, int operatorid, int areaid, int streetid,
			String role, int type, int retailerid, int optype, HttpServletRequest httprequest) {
		try {
			String result = "";
			System.out.println("file:" + file.getContentType());
			if (file != null && !file.isEmpty() && operatorid != 0 && areaid != 0 && streetid != 0 && role != null
					&& type != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				result = readBulkLcoTransferData(filepath, type, userAgent, httprequest, retailerid, role, operatorid,
						areaid, streetid);

				if (result.contains("BULK LCO CHANGE STARTED")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	private String readBulkLcoTransferData(String filepath, int type, int userAgent, HttpServletRequest httprequest,
			int retailerid, String role, int operatorid, int areaid, int streetid) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForBulkLcoTransfer(sheet, type, userAgent, httprequest.getRemoteAddr(), retailerid,
					role, operatorid, areaid, streetid);

			System.out.println("process:" + result);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception in read bulk lco transfer data: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processRowsForBulkLcoTransfer(Sheet sheet, int type, int userAgent, String ip, int retailerid,
			String role, int operatorid, int areaid, int streetid) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			int z = 1;
			int rownum = 0;
			String remarks = pt.transferremarks;
			MsoMaster msoMaster = c.getMsoMaster();

			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();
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

							BulkLcoChangeThread lcochange = new BulkLcoChangeThread(
									"Activethread_set :: " + (rownum / 10), smartcardlist, operatorid, areaid, streetid,
									userAgent, msoId, password, type, retailerid, role, ip, remarks, c, a, is,
									subscriberaccountsRepository, pm);
							lcochange.start();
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

				BulkLcoChangeThread lcochange = new BulkLcoChangeThread("Activethread_set :: " + (rownum / 10),
						smartcardlist, operatorid, areaid, streetid, userAgent, msoId, password, type, retailerid, role,
						ip, remarks, c, a, is, subscriberaccountsRepository, pm);
				lcochange.start();
				System.out.println("row number 1 :  " + smartcardlist.size());
				smartcardlist = new ArrayList<>();
			}

			result = "BULK LCO CHANGE STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
		}
		return result;
	}

	@Override
	public ResponseEntity<?> getPackageListBulkPackageUpdation(int castype) {
		Map<String, Object> packageMap = new LinkedHashMap<>();
		try {

			for (PackageMasterDTO p : packagemasterRepository.getBaselistByCastype(castype)) {

				String key = p.getProductname() + "(" + p.getId() + ")";
				packageMap.put(key, p.getId());
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		if (!packageMap.isEmpty()) {
			return ResponseEntity.ok(packageMap);
		} else {
			return ResponseEntity.noContent().build();
		}

	}

}
