package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.core.task.TaskExecutor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.multipart.PartHttpMessageWriter;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.ridsys.rsms.DTO.AreaChangeDTO;
import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.BulkPackageDTO;
import com.ridsys.rsms.DTO.BulkPackageResponse;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.THREAD.BulkActivationTask;
import com.ridsys.rsms.THREAD.BulkActiveThread;
import com.ridsys.rsms.THREAD.BulkAddonActivationThread;
import com.ridsys.rsms.THREAD.BulkAddonRemoveThread;
import com.ridsys.rsms.THREAD.BulkAlacarteActivationThread;
import com.ridsys.rsms.THREAD.BulkAlacarteRemoveThread;
import com.ridsys.rsms.THREAD.BulkBaseChangeThread;
import com.ridsys.rsms.THREAD.BulkDeactivationTask;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.THREAD.BulkLcoChangeThread;
import com.ridsys.rsms.THREAD.BulkServiceStart;
import com.ridsys.rsms.THREAD.BulkSmartcardRefresh;
import com.ridsys.rsms.THREAD.BulkSubscriptionCancelThread;
import com.ridsys.rsms.THREAD.BulkSubscriptionExtendThread;
import com.ridsys.rsms.THREAD.SpringContext;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.BulkOperation;
import com.ridsys.rsms.models.BulkPackageUpdationServiceStatus;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.ERole;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.Role;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.BulkOperationRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.LcoBusinessRepository;
import com.ridsys.rsms.repository.LcoGroupMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.request.UpdateAreaChangeRequest;
import com.ridsys.rsms.request.UpdateLcoChangeRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;
import com.ridsys.rsms.service.HybridClient;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Service
public class BulkServiceImpl implements BulkService {
//	private final TaskExecutor bulkActivationExecutor;
//    private final ApplicationContext context; // Needed to get prototype bean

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

	@Autowired
	private LcoBusinessRepository lcobusRepository;

	@Autowired
	private OperatorRepository opRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private LcoGroupMasterRepository lcogroupmasRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private PasswordEncoder encoder;

	@Autowired
	private UserRoleRepository userRoleRepository;

	@Autowired
	private RetailerMasterRepository retailerMasterRepository;

	@Autowired
	private SmartcardRechargeRepository smartRechargeRepository;

	@Autowired
	private HybridClient hybridClient;
	@Autowired
	private AreaMstRepository areamstRepository;

	@Autowired
	private PackagesRepository packRepository;

	DecimalFormat df2 = new DecimalFormat(".##");

	DecimalFormat df3 = new DecimalFormat(".###");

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

	private final TaskExecutor bulkActivationExecutor;
	private final TaskExecutor bulkDeactivationExecutor;
	private final TaskExecutor bulkSmartcardRefreshExecutor;
	private final ApplicationContext context;

	public BulkServiceImpl(@Qualifier("bulkActivationExecutor") TaskExecutor bulkActivationExecutor,
			@Qualifier("bulkDeactivationExecutor") TaskExecutor bulkDeactivationExecutor,
			@Qualifier("bulkSmartcardRefreshExecutor") TaskExecutor bulkSmartcardRefreshExecutor,
			ApplicationContext context) {
		this.bulkActivationExecutor = bulkActivationExecutor;
		this.context = context;
		this.bulkDeactivationExecutor = bulkDeactivationExecutor;
		this.bulkSmartcardRefreshExecutor = bulkSmartcardRefreshExecutor;
	}

	@Override
	public ResponseEntity<?> getBulkOperationFilterlist(String remarks, String date, int type, String role,
			String username) {
		List<BulkServiceDTO> list = new ArrayList<>();
		try {

			date = date == null || date.equals("null") ? Dateformat.getcurrentdate_ymd() : date;
			int useragent = c.getUseragentByRole(role);
			switch (type) {
			case 1:// firsttimeactivation

			{

				if (useragent == 4) {

					list = bulkservicehistoryRepository.getFirstimeActivationFilterlistUsername(remarks, date,
							username);
				} else {
					list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);
				}

				break;
			}
			case 2:// deactivation
			{
				if (useragent == 4) {

					list = bulkservicehistoryRepository.getDeactivationFilterlistUsername(remarks, date, username);
				} else {
					list = bulkservicehistoryRepository.getDeactivationFilterlist(remarks, date);

				}
				break;
			}
			case 3:// reactivation
			case 12:// lco transfer
			case 13:// lco creation
			case 14:// subscriber import
			{
//				list = bulkservicehistoryRepository.getFirstimeActivationFilterlist(remarks, date);

				if (useragent == 4) {

					list = bulkservicehistoryRepository.getReactivateFilterlistUsername(remarks, date, username);
				} else {
					list = bulkservicehistoryRepository.getReactivateFilterlist(remarks, date);

				}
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
				if (useragent == 4) {

					list = bulkservicehistoryRepository.getBulkSubscriberExtendFilterListUsername(remarks, date,
							username);
				} else {
					list = bulkservicehistoryRepository.getBulkSubscriberExtendFilterList(remarks, date);

				}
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
			case 12:// lco transfer
			case 13:// lco creation
			case 14:// bulk subscriber import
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
			String role, String plan, int retailerid, HttpServletRequest httprequest, String username) {
		String result = "";
		System.out.println("=== Received request at " + LocalDateTime.now());

		System.out.println("file:****" + file);
		if (file != null && !file.isEmpty() && packageid != 0 && plantype != 0 && type != 0) {

			String filepath = c.uploadFileCommon(file, type);
			System.out.println("filepath:****" + filepath);
			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkActivationData(filepath, packageid, type, plantype, plan, role, retailerid, httprequest,
					username);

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
			String role, int retailerid, HttpServletRequest httprequest, String username) {
		String result = "";
		// deactivation packageid is useragent,plantype is forcestatus,plan is remarks,
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkActivation(sheet, packageid, type, plantype, plan, role, retailerid, httprequest,
					username);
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

//	private String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
//			String role, int retailerid, HttpServletRequest httprequest) {
//		String result = "";
//		try {
//			Iterator<Row> rowIterator = sheet.iterator();
//			System.out.println("Processing bulk activation with type:" + type + ", packageid:" + packageid
//					+ ", plantype:" + plantype + ", plan:" + plan);
//			int z = 1;
//			int rownum = 0;
//			List<String> smartcardlist = new ArrayList<>();
//
//			while (rowIterator.hasNext()) {
//				Row row = rowIterator.next();
//				rownum = row.getRowNum();
//
//				if (rownum > 0) { // Skip header row
//					String smartcard = "";
//					String box_id = "";
//
//					// Process smartcard and box_id
//					try {
//						smartcard = getCellValue(row.getCell(0));
//						box_id = getCellValue(row.getCell(1));
//					} catch (Exception e) {
//						System.out.println("Error processing row " + rownum + ": " + e.getMessage());
//					}
//
//					if (smartcard != null && !smartcard.isEmpty()) {
//						System.out.println("Processing smartcard: " + smartcard);
//						if (smartcard.length() == 16) {
//							smartcard = adjustSmartcard(smartcard);
//						}
//
//						if (type == 1 && c.checksmartcardnew(smartcard)) {
//							smartcardlist.add(smartcard);
//						} else if (type == 2 && c.checkSubAccountsSmartcard(smartcard)) {
//							System.out.println("deactivation***********: " + smartcard);
//							smartcardlist.add(smartcard);
//						}
//					}
//
//					// After every 10 rows, start a new thread to process bulk
//					// activation/deactivation
//					if (rownum % 10 == 0) {
//						System.out.println("thread call***********: " + smartcardlist.size());
//						System.out.println("row call***********: " + rownum);
//						result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan,
//								plantype, role, retailerid, httprequest);
////						Thread.sleep(50); // Optional sleep between batches
//						smartcardlist.clear();
//
//					}
//					z++;
//				}
//			}
//			System.out.println("smartcardlist.size:" + smartcardlist.size());
//
//			// If there are any remaining smartcards after the loop, start the final thread
//
//			if (smartcardlist.size() > 0) {
//				if (type == 1) {
//					result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan, plantype,
//							role, retailerid, httprequest);
//					smartcardlist.clear();
////					result = "BULK ACTIVATION STARTED, It will update in the background!";
//				} else {
//					result = startThreadForBulkActivationOrDeactivation(type, smartcardlist, packageid, plan, plantype,
//							role, retailerid, httprequest);
//					smartcardlist.clear();
////					result = "BULK DEACTIVATION STARTED, It will update in the background!";
//				}
//
//			}
//
////			else {
////				result = type == 1 ? "smartcard is not available please check your file"
////						: "Smartcard is not available or Not Active. Please check your file.";
////
////			}
//
////			else {
////				if (type == 1 && smartcardlist.isEmpty()) {
////					result = "Please check your file";
////				} else {
////					result = "Smartcard is not available or Not Active. Please check your file.";
////				}
////			}
//
//		} catch (Exception e) {
//			System.out.println("Exception in bulk service IMPL: " + e.getMessage());
//		}
//		if (result.contains("BULK DEACTIVATION STARTED") || result.contains("BULK ACTIVATION STARTED")) {
//			return result;
//		} else {
//			return "Smartcard is not available or Not Active. Please check your file.";
//		}
//
//	}

	private String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
			String role, int retailerid, HttpServletRequest httprequest, String username) {

		String result = "";
		List<String> smartcardlist = new ArrayList<>();
		System.out.println("processrowsforbulkactivation=== Received request at " + LocalDateTime.now());

		try {
			Iterator<Row> rowIterator = sheet.iterator();
			int rownum = 0;

			System.out.println("Processing bulk activation with type: " + type + ", packageid: " + packageid);

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();

				if (rownum == 0)
					continue; // skip header

				try {
					String smartcard = getCellValue(row.getCell(0));
					String box_id = getCellValue(row.getCell(1)); // not used, but can be logged

					if (smartcard != null && !smartcard.isEmpty()) {
						if (smartcard.length() == 16) {
							smartcard = adjustSmartcard(smartcard);
						}

						boolean isValid = (type == 1 && c.checksmartcardnew(smartcard))
								|| (type == 2 && c.checkSubAccountsSmartcard(smartcard));

						if (isValid) {
							smartcardlist.add(smartcard);

						}
					}

//					// Process in batches of 10 smartcards
//
//					if (type == 2 && smartcardlist.size() == 10) {
//						System.out.println("list 10 startThreadForBulkActivationOrDeactivation() called for cards: "
//								+ smartcardlist);
//						List<String> batch = new ArrayList<>(smartcardlist); // clone for thread safety
//						result = startThreadForBulkActivationOrDeactivation(type, batch, packageid, plan, plantype,
//								role, retailerid, httprequest);
//						smartcardlist.clear();
//					}
//					

				} catch (Exception e) {
					System.out.println("Error processing row " + rownum + ": " + e.getMessage());
				}
			}

			// Handle leftover smartcards (< 10)

			if (!smartcardlist.isEmpty()) {

				if (type == 1) {
					for (String smart : smartcardlist) {
						BulkServiceHistory log = new BulkServiceHistory(smart, String.valueOf(packageid), plan,
								is.FirstTimeActiveRemarks, Dateformat.getcurrentdatetime(), role, plantype,
								is.bulkfrstInit, username);
						bulkservicehistoryRepository.save(log);
					}

					result = "BULK ACTIVATION STARTED IT WILL BE UPDATED IN BACKGROUND";
				} else if (type == 2) {

					for (String smart : smartcardlist) {
						BulkServiceHistory log = new BulkServiceHistory(smart, String.valueOf(packageid), plan,
								is.bulkdeactivationremark, Dateformat.getcurrentdatetime(), role, plantype,
								is.bulkfrstInit, username);
						bulkservicehistoryRepository.save(log);
					}

					result = "BULK DEACTIVATION STARTED IT WILL BE UPDATED IN BACKGROUND";
//					List<String> batch = new ArrayList<>(smartcardlist);
//					System.out
//							.println("startThreadForBulkActivationOrDeactivation() called for cards: " + smartcardlist);
//
//					result = startThreadForBulkActivationOrDeactivation(type, batch, packageid, plan, plantype, role,
//							retailerid, httprequest);
//					smartcardlist.clear();
				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk processing: " + e.getMessage());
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

	private String startThreadForBulkActivationOrDeactivation(int type, List<String> smartcardlist, int packageid,
			String plan, int plantype, String role, int retailerid, HttpServletRequest httprequest) {

		if (smartcardlist == null || smartcardlist.isEmpty()) {
			return "No valid smartcards to process.";
		}

		System.out.println("Starting " + (type == 1 ? "activation" : "deactivation") + " thread for smartcards: "
				+ smartcardlist + " | Role: " + role);

		String result;

//		if (type == 1) {
//			System.out.println("bulk activationt task Received request at " + LocalDateTime.now());
//
//			BulkActivationTask acttask = context.getBean(BulkActivationTask.class);
//			acttask.init(new ArrayList<>(smartcardlist), packageid, plan, plantype, role, type,
//					is.FirstTimeActiveRemarks, httprequest.getRemoteAddr(), retailerid, is.false_isactive, 2); // billtype
//																												// =
//																												// unpaid
//			bulkActivationExecutor.execute(acttask);
//			result = "BULK ACTIVATION STARTED, It will update in the background!";
//		} 

		if (type == 2) {
			BulkDeactivationTask detask = context.getBean(BulkDeactivationTask.class);
			detask.init(new ArrayList<>(smartcardlist), role, type, plan, packageid, plantype,
					httprequest.getRemoteAddr(), is.bulkdeactivationremark);
			bulkDeactivationExecutor.execute(detask);
			result = "BULK DEACTIVATION STARTED, It will update in the background!";
		} else {
			result = "Invalid type specified.";
		}

		return result;
	}

//	// Method to start threads for bulk activation or deactivation
//	private String startThreadForBulkActivationOrDeactivation(int type, List<String> smartcardlist, int packageid,
//			String plan, int plantype, String role, int retailerid, HttpServletRequest httprequest) {
//		System.out.println("smartcardlistsize:" + smartcardlist.size());
//		String result = "";
//
//		if (type == 1) { // Bulk activation
////			BulkActiveThread bat = new BulkActiveThread("Activethread::" + System.currentTimeMillis(), smartcardlist,
////					packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks, httprequest.getRemoteAddr(), c,
////					casapi, bulkservicehistoryRepository, retailerid, pt, packagemasterRepository, pm,
////					httprequest.getSession(), entityManager,is.false_isactive,2);//2 is bill type unpaid
////
////			bat.start();
//
//			BulkActivationTask task = context.getBean(BulkActivationTask.class);
//			task.init(new ArrayList<>(smartcardlist), packageid, plan, plantype, role, type, is.FirstTimeActiveRemarks,
//					httprequest.getRemoteAddr(), retailerid, is.false_isactive, 2 // billtype = unpaid
//			);
//
//			bulkActivationExecutor.execute(task);
//
//			result = "BULK ACTIVATION STARTED, It will update in the background!";
//
//		} else if (type == 2) { // Bulk deactivation
//			System.out.println("smartcardlistsize deactivation:" + smartcardlist.size());
////			BulkDeactiveThread deact = new BulkDeactiveThread("Deactivationthread::" + System.currentTimeMillis(),
////					smartcardlist, role, type, plan, packageid, plantype, httprequest.getRemoteAddr(),
////					is.bulkdeactivationremark, casapi, bulkservicehistoryRepository, c);
////			deact.start();
////			result = "BULK DEACTIVATION STARTED, It will update in the background!";
//
//			// [deactivation packageid is useragent,plantype is forcestatus,plan is remarks]
//
//			BulkDeactivationTask detask = context.getBean(BulkDeactivationTask.class);
//			detask.init(new ArrayList<>(smartcardlist), role, type, plan, packageid, plantype,
//					httprequest.getRemoteAddr(), is.bulkdeactivationremark);
//			bulkDeactivationExecutor.execute(detask);
//
//			result = "BULK DEACTIVATION STARTED, It will update in the background!";
//
//		}
//		return result;
//
//	}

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
			int retailerid, HttpServletRequest httprequest, String username) {
		String result = "";
		if (file != null && !file.isEmpty() && type != 0) {

			String filepath = c.uploadFileCommon(file, type);
			int userAgent = c.getUseragentByRole(role);
			int force_status = is.initial_integer_value;

			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkActivationData(filepath, userAgent, type, force_status, reason, role, retailerid,
					httprequest, username);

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
	public ResponseEntity<?> getAllBulkPackageListByOperatoridAndStatus(int operatorid, int status, int type,
			String role, String username) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {

			boolean issublco = role.equalsIgnoreCase(is.sublco);

			if (issublco) {

				RetailerMaster rm = retailerMasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("Retailer Not Found"));
				}
				int opid = rm.getOperatorId();
//				String areaid = c.getOnlyAreaIdByopidAndRetailerId(rm.getRetailerId());
//				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(Integer::parseInt)
//						.collect(Collectors.toList());

				if (type == 1) {
					list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatusSublco(opid, status,
							rm.getRetailerId());
				}

				else {
					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListByOperatoridAndStatusSublco(opid, status,
								rm.getRetailerId());
					} else {
						list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatusSublco(opid, status,
								rm.getRetailerId());
					}
				}

			} else {

				if (type == 1) {// type 1 is pending list

					list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatus(operatorid, status);

				} else {// type 2 is success list

					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListByOperatoridAndStatus(operatorid, status);
					} else {
						list = bulkoperationRepository.getAllPackageBulkListByOperatoridAndStatus(operatorid, status);
//						System.out.println("listsize:" + list.size());
					}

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
			int type, String role, String username) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {

			boolean issublco = role.equalsIgnoreCase(is.sublco);
			boolean isoperator = role.equalsIgnoreCase(is.operator);

			if (issublco) {

				RetailerMaster rm = retailerMasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("Retailer Not Found"));
				}

				if (type == 1) {
					list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatusSublco(fromdate, todate,
							status, rm.getRetailerId());
				} else {
					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListByCreatedDateAndStatusSublco(fromdate, todate,
								status, rm.getRetailerId());
					} else {
						list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatusSublco(fromdate,
								todate, status, rm.getRetailerId());
					}

				}

			} else if (isoperator) {
				int useragent = c.getUseragentByRole(role);

				Operator op = opRepository.getOperatorByUserid(username);

				if (type == 1) {// type 1 is for pending

					list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatusOpid(fromdate, todate,
							status, useragent, op.getOperatorid());
				} else {

					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListByCreatedDateAndStatusOpid(fromdate, todate,
								status, useragent, op.getOperatorid());
					} else {
						list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatusOpid(fromdate, todate,
								status, useragent, op.getOperatorid());
					}
				}

			}

			else {

				int useragent = c.getUseragentByRole(role);
				if (type == 1) {// type 1 is for pending

					list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatus(fromdate, todate, status,
							useragent);
				} else {

					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListByCreatedDateAndStatus(fromdate, todate,
								status, useragent);
					} else {
						list = bulkoperationRepository.getAllPackageBulkListByCreatedDateAndStatus(fromdate, todate,
								status, useragent);
					}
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
	public ResponseEntity<?> getAllBulkPackageListBySearchnameAndStatus(String searchname, int status, int type,
			String role, String username) {
		List<BulkOperationDTO> list = new ArrayList<>();
		try {
			boolean issublco = role.equalsIgnoreCase(is.sublco);
			if (issublco) {
				RetailerMaster rm = retailerMasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("Retailer Not Found"));
				}
				if (type == 1) {
					list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatusSublco(
							"%" + searchname + "%", status, rm.getRetailerId());
				} else {
					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListBySearchnameAndStatusSublco(
								"%" + searchname + "%", status, rm.getRetailerId());
					} else {
						list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatusSublco(
								"%" + searchname + "%", status, rm.getRetailerId());
					}
				}

			} else {
				if (type == 1) {
					list = bulkoperationRepository.getAllPackageBulkListBySearchnamedAndStatus("%" + searchname + "%",
							status);
				} else {
					if (status == 0) {
						list = bulkoperationRepository.getPackageBulkListBySearchnameAndStatus("%" + searchname + "%",
								status);
					} else {
						list = bulkoperationRepository
								.getAllPackageBulkListBySearchnamedAndStatus("%" + searchname + "%", status);
					}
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
								Dateformat.getcurrentdatetime(), result, String.valueOf(s.getPackageid()));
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

			list = c.getRecurringList(operatorid, searchname, type);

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
			int packageid, int operatorid, String role, String username, int area_id, int streetid) {
		List<SubscriberDetails> list = new ArrayList<>();
		try {

			if (fromdate == null || todate == null || fromdate.equals("undefined") || todate.equals("undefined")
					|| fromdate.equals("null") || todate.equals("null")) {
				fromdate = Dateformat.getCurrentDatetime();
				todate = Dateformat.getCurrentDatetime();
			}
			System.out.println("packageid initial:" + packageid);

			System.out.println("packageid:" + packageid);

			boolean issublco = role.equalsIgnoreCase(is.sublco);
			if (issublco) {
				RetailerMaster rm = retailerMasterRepository.getRetailerByUsername(username);
				if (rm == null) {
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(new MessageResponse("Retailer Not Found"));
				}
				int opid = rm.getOperatorId();
				String areaid = c.getOnlyAreaIdByopidAndRetailerId(rm.getRetailerId());
				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(Integer::parseInt)
						.collect(Collectors.toList());

				if (packageid == 0) {

					if (area_id == 0 && streetid == 0) {
						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridSublco(fromdate,
								todate, opid, arealist);
					} else if (area_id != 0 && streetid == 0) {

						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridSublcoArea(
								fromdate, todate, opid, area_id);
					} else {

						list = smartcardpackageRepository
								.getExpirySubscriberDetailsByDatePackOperatoridSublcoAreaStreet(fromdate, todate, opid,
										area_id, streetid);
					}

				} else {

					if (area_id == 0 && streetid == 0) {

						list = smartcardpackageRepository
								.getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublco(fromdate, todate, opid,
										packageid, arealist);

					} else if (area_id != 0 && streetid == 0) {

						list = smartcardpackageRepository
								.getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublcoArea(fromdate, todate,
										opid, packageid, area_id);
					} else {

						list = smartcardpackageRepository
								.getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdSublcoAreaStreet(fromdate,
										todate, opid, packageid, area_id, streetid);
					}
				}

			} else {// operatorid

				if (packageid == 0) {

					if (area_id == 0 && streetid == 0) {
						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatorid(fromdate,
								todate, operatorid);
					}

					else if (area_id != 0 && streetid == 0) {
						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridArea(fromdate,
								todate, operatorid, area_id);
					} else {
						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridAreaStreet(
								fromdate, todate, operatorid, area_id, streetid);

					}

				} else {
					if (area_id == 0 && streetid == 0) {

						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridAndOrderId(
								fromdate, todate, operatorid, packageid);
					} else if (area_id != 0 && streetid == 0) {

						list = smartcardpackageRepository.getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdArea(
								fromdate, todate, operatorid, packageid, area_id);
					} else {

						list = smartcardpackageRepository
								.getExpirySubscriberDetailsByDatePackOperatoridAndOrderIdAreaStreetid(fromdate, todate,
										operatorid, packageid, area_id, streetid);
					}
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
	public ResponseEntity<?> bulkPackageUpdationConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
			int packageid, int operatorid, String role, int retailerid, HttpServletRequest request, String plan) {
		BulkPackageResponse response = new BulkPackageResponse();
		try {
			int useragent = c.getUseragentByRole(role);
			MsoMaster ms = c.getMsoMaster();
			System.out.println("plan:" + plan + "plantype:" + plantype + "retailerid:" + retailerid + "operatorid:"
					+ operatorid + "packageid:" + packageid + "useragent:" + useragent);

//			String remarks = role + ":::" + request.getRemoteAddr();

			double total_lco_price = 0.0;
			double total_cus_amt = 0;
//			List<BulkPackageDTO> rl_list = new ArrayList<>();

			if (selectedsublist.size() > 0) {
				for (SubscriberDetails str : selectedsublist) {

					String smartcard = str.getSmartcard();
					packageid = Integer.parseInt(str.getPackageid());

					smartcardRecharge smart_info = new smartcardRecharge();
					String productList = "";
					smart_info = c.getSmartcardInfo(smartcard, useragent);
					int base = smart_info.getNewBase();
					if (base == 0) {
						productList = c.GetCardoldChannellist(smartcard);

					} else {
						productList = c.GetCardCurrentChannellist(smartcard, useragent);

					}
					System.out.println("product list " + productList);
					String[] pac = productList.split(",");
					List<Integer> plist = new ArrayList<>();
					for (String ss : pac) {
						plist.add(Integer.parseInt(ss));
					}
					int type = 0;

					System.out.println("plist:" + plist);
					String expirydate = plantype == 3 || plantype == 2
							? smartRechargeRepository.getExpiryDateBySmartcard(smartcard)
							: "";
					AmountCalculationByPlan am = c.getAmountCalculationByPlan(plantype, productList, plan, type,
							expirydate, smartcard);

					SubscriberInfo subinfo = new SubscriberInfo();

//				if (c.checkSmartcardExpiryStatus(smartcard)) {
//					type = 10;
					if (useragent == 4) {
						System.out.println("smartcardexpiry useragen4");
//						subinfo = pm.firsttimeactivation(smartcard, is.initial_integer_value, am.getAmount(), useragent,
//								retailerid, type, am.getViewabledays(), am.getDayperview(), request.getRemoteAddr(),
//								remarks, plist, plantype, plan);// this
						subinfo = pm.getSublcoAmount(smartcard, plist, am.getAmount(), retailerid, useragent, plantype,
								plan, am.getViewabledays(), ms);
					} else {
						subinfo = pm.getMsoAmount(smartcard, plist, useragent, plantype, plan);
					}

//				} else {
//					type = 11;
//
//					if (useragent == 4) {
//						System.out.println("smartcardnotexpiry useragen4");
////						subinfo = pm.firsttimeactivation(smartcard, is.initial_integer_value, am.getAmount(), useragent,
////								retailerid, type, am.getViewabledays(), am.getDayperview(), request.getRemoteAddr(),
////								remarks, plist, plantype, plan);
//						subinfo = pm.getSublcoAmount(smartcard, plist, am.getAmount(), retailerid, useragent, plantype,
//								plan, am.getViewabledays(), ms);
//					} else {
//						subinfo = pm.getMsoAmount(smartcard, plist, useragent, plantype, plan);
//					}
//
//				}
					System.out.println("subinfo:" + subinfo);

//				BulkPackageDTO rl = new BulkPackageDTO();
					double pack_amount_lco = 0;
					if (useragent == 4) {

						System.out.println("subinfo:" + subinfo);
						double withoutbaseamt = subinfo.getWithoutBaseAmount();
						double sublco_rate = subinfo.getSublcoAmount();
						int check_sublcorate = retailerMasterRepository.checkIsSublcoDiscount(retailerid);

						double cus_amt_sublco = sublco_rate + withoutbaseamt;
						System.out.println("cus_amt_sublco:" + cus_amt_sublco + "sublco_rate:" + sublco_rate
								+ "withoubaseamt:" + withoutbaseamt);
						boolean isEmi = smartcardallocationRepository.checkEmibySmartcard(smartcard);

						if (check_sublcorate == 0) {
							total_cus_amt = subinfo.getCustomerPayAmount();
							if (isEmi) {
								double emi_amt = 0;
								String EMIAmt = df3.format(
										smartcardallocationRepository.getPerDayEMIAmt(smartcard) * subinfo.getDays());
								emi_amt = Double.valueOf(EMIAmt);
								double Olddue_amount = 0;
								Olddue_amount = smartcardallocationRepository.getDueAmount(smartcard);

								double emi_amount = 0;
								if (emi_amt <= Olddue_amount) {
									emi_amount = subinfo.getCustomerPayAmount() + emi_amt;
								} else {
									emi_amount = subinfo.getCustomerPayAmount() + Olddue_amount;
								}

								subinfo.setCustomerPayAmount(emi_amount);
								total_cus_amt = subinfo.getCustomerPayAmount();
								System.out.println(
										"total_cus_amt:" + subinfo.getCustomerPayAmount() + "emiamount:" + emi_amount);
							}

						} else {
							total_cus_amt = cus_amt_sublco;
							if (isEmi) {
								double emi_amt = 0;
								String EMIAmt = df3.format(
										smartcardallocationRepository.getPerDayEMIAmt(smartcard) * subinfo.getDays());
								emi_amt = Double.valueOf(EMIAmt);
								double Olddue_amount = 0;
								Olddue_amount = smartcardallocationRepository.getDueAmount(smartcard);
								double emi_amount = 0;
								if (emi_amt <= Olddue_amount) {
									emi_amount = cus_amt_sublco + emi_amt;
								} else {
									emi_amount = cus_amt_sublco + Olddue_amount;
								}

								total_cus_amt = emi_amount;
								System.out.println("total_cus_amt:" + total_cus_amt + "emiamount:" + emi_amount);
							}
							System.out.println("total_cus_amt:" + total_cus_amt);
						}

						DecimalFormat df = new DecimalFormat("#.00");

//					String customeramount = df.format(subinfo.getCustomerPayAmount() / 30);
						double customeramount = subinfo.getCustomerPayAmount();

						double mso_amount = total_cus_amt;
						System.out.println("days:" + am.getDays() + "customeramount:" + customeramount + "msoamount:"
								+ mso_amount);
						if (check_sublcorate == 1) {
							pack_amount_lco = mso_amount;
						} else {
							pack_amount_lco = customeramount;
						}
						System.out.println("days:" + am.getDays() + "SUINFOMSOAMOUNT;" + pack_amount_lco);
					} else {
						System.out.println("days:" + am.getDays() + "SUINFOMSOAMOUNT;" + subinfo.getMsoAmount());
						pack_amount_lco = subinfo.getMsoAmount() * am.getDays();
					}

//				rl.setPackagename(c.getPackageMasterByBase(packageid).getProductname());
//				rl.setTotallcoamount(Double.valueOf(df2.format(pack_amount_lco)));
//				rl.setTotalcustamount(Double.valueOf(df2.format(pack_amount_cus)));
//				rl.setLcoprice(Double.valueOf(df2.format(pack_amount_lco)));
//				rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));

					System.out.println("packamountlco:" + pack_amount_lco);
					total_lco_price += pack_amount_lco;
//				rl_list.add(rl);

				}

				System.out.println("totalcustomerprice:" + total_lco_price);

//			response.setPackages(rl_list);
				if (useragent == 4) {
					double sublco_balance = retailerMasterRepository.getBalance(retailerid).doubleValue();
					System.out.println("sublcobalane:" + sublco_balance);
					response.setLcoBalance(Double.valueOf(df2.format(sublco_balance))); // lco_balance
				} else {
					double lco_balance = c.getOperatorBalance(operatorid);
					response.setLcoBalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
				}

				response.setTotalLcoAmount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
//			response.setTotalCustomerAmount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price

				if (useragent == 4) {
					if (c.checkBalanceRetailer(retailerid, total_lco_price)) {
						response.setAmountStatus(is.true_isactive);
					}
				} else {
					if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
						response.setAmountStatus(is.true_isactive);
					}
				}

				return ResponseEntity.ok(response);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one smartcard"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

//	public ResponseEntity<?> bulkPackageUpdationConfirmation(List<SubscriberDetails> selectedsublist, int plantype,
//			int packageid, int operatorid) {
//		BulkPackageResponse response = new BulkPackageResponse();
//		try {
//			int days = c.getPlanDays(plantype);
//
//			Map<String, Integer> counts = new HashMap<String, Integer>();
////			int listsize = selectedsublist.size();
////			if (packageid == 0) {
//			for (SubscriberDetails str : selectedsublist) {
//				if (counts.containsKey(String.valueOf(str.getPackageid()))) {
//					counts.put(String.valueOf(str.getPackageid()), counts.get(String.valueOf(str.getPackageid())) + 1);
//				} else {
//					counts.put(String.valueOf(str.getPackageid()), 1);
//				}
//				
//				
//				
//			}
//			List<BulkPackageDTO> rl_list = new ArrayList<>();
//			double total_lco_price = 0.0;
//			double total_customerprice = 0.0;
//			double lco_balance = c.getOperatorBalance(operatorid);
//			for (Map.Entry<String, Integer> entry : counts.entrySet()) {
////                  System.out.println(entry.getKey() + " = " + entry.getValue());
//				int package_id = Integer.valueOf(entry.getKey());
//				int count = Integer.valueOf(entry.getValue());
////                  System.out.println("count:" + count);
//				double lco_amount_single = c.amount_calculation(days, package_id);
////                  System.out.println("lco_amount_single:" + lco_amount_single);
//				double cus_amount_single = c.customer_amount_calculation(days, package_id);
////                  System.out.println("cus_amount_single:" + cus_amount_single);
//				double pack_amount_lco = (lco_amount_single * count);
//				System.out.println("pack_amount_lco:" + pack_amount_lco);
//				double pack_amount_cus = (cus_amount_single * count);
//				System.out.println("pack_amount_cus:" + pack_amount_cus);
//				BulkPackageDTO rl = new BulkPackageDTO();
//				rl.setPackagename(c.getPackageMasterByBase(package_id).getProductname());
////				rl.setTotallcoamount(Double.valueOf(df2.format(pack_amount_lco)));
////				rl.setTotalcustamount(Double.valueOf(df2.format(pack_amount_cus)));
//				rl.setLcoprice(Double.valueOf(df2.format(lco_amount_single)));
//				rl.setCustomeramount(Double.valueOf(df2.format(cus_amount_single)));
//				rl.setDays(days);
//				rl.setCount(count);
//
//				System.out.println("total_lco_amount=" + pack_amount_lco + "packamountcus:" + pack_amount_cus);
//				total_lco_price += pack_amount_lco;
//				total_customerprice += pack_amount_cus;
//				rl_list.add(rl);
//			}
//
//			System.out.println("total_lco_amount=" + lco_balance + "totallcoprice:" + total_lco_price);
//			System.out.println("totalcustomerprice:" + total_customerprice);
//
//			
//			response.setPackages(rl_list);
//			response.setLcoBalance(Double.valueOf(df2.format(lco_balance))); // lco_balance
//			response.setTotalLcoAmount(Double.valueOf(df2.format(total_lco_price))); // sum of lco_price
//			response.setTotalCustomerAmount(Double.valueOf(df2.format(total_customerprice))); // sum_of_customer_ price
//			if (c.checkOperatorBalanceForUpdation(operatorid, total_lco_price)) {
//				response.setAmountStatus(is.true_isactive);
//			}
//
//			return ResponseEntity.ok(response);
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
//		}
//
//	}

	@Override
	public ResponseEntity<?> bulkPackageUpdation(List<SubscriberDetails> selectedsublist, int packageid, String role,
			int opid, int plantype, String plan, int retailerid) {
		try {
//			List<Integer> producttype = new ArrayList<>();

			if (plantype == 2) {
				if (plan == null || plan.equals("null") || plan.equals("undefined") || plan.equals("0")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please select plan date"));
				}
			}

			int userAgent = c.getUseragentByRole(role);
			Long before_id = c.getmaxBulkId();

			System.out.println("packageid:******" + packageid + "size:" + selectedsublist.size());
			System.out.println(
					"plantype:" + plantype + "plan:" + plan + "retailerid:" + retailerid + "packageid:" + packageid);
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
				SmartcardPackage stp = smartcardpackageRepository.getBySmartcard(sp.getSmartcard());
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
				if (plantype == 1) {
					bo.setPlanId(Integer.parseInt(plan));
				} else {
					bo.setPlanId(is.initial_integer_value);
				}
				int days = 0;
				String check_date = "";
				if (plantype == 3) {
					bo.setExtra1("true");// for date to date
					days = 0;
				} else {
					bo.setExtra1("false");
				}

				if (plantype == 2) {

					if (c.is_not_expired(stp.getExpirydate())) {
						check_date = Dateformat.convertdate(stp.getExpirydate()) + " 00:00:00";
						days = c.get_days(Dateformat.convertdateymdhms(plan), check_date);

					} else {
						check_date = Dateformat.getcurrentdatesnew();
						days = c.get_days(Dateformat.convertdateymdhms(plan), check_date);
						days = days + 1;
					}

				}
				System.out.println("days:" + days);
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
				bo.setPlanDate(days);
				bo.setRetailerId(retailerid);
				boolean isdelete = packagemasterRepository
						.getIsdeleteByPackageId(Integer.parseInt(sp.getPackageid())) > 0;
				if (isdelete) {
					bo.setCasResponse("Package is Deactivated");
				}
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
			String role, int type, boolean iscollected, int retailerid, int optype, double dueamount, double paidamount,
			String android_id, String device_id, int ui_type, String comments, int billtype,
			HttpServletRequest httprequest) {
		String result = "";
		System.out.println("addolistsize************:" + addonlist.size() + "addonlist:" + addonlist);
		if (file != null && !file.isEmpty() && type != 0 && optype != 0 && !addonlist.equals("0")) {

			String remarks = "";
			if (ui_type == 1) {
				remarks = role + ":::" + httprequest.getRemoteAddr();
			} else {
				remarks = android_id + ":::" + device_id;
			}

			String filepath = c.uploadFileCommon(file, optype);
			int userAgent = c.getUseragentByRole(role);

			if (filepath.contains("valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}
			result = readBulkAddonAndAlacarteData(filepath, addonlist, type, role, userAgent, iscollected, retailerid,
					optype, httprequest, dueamount, paidamount, remarks, comments, billtype);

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
			int userAgent, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest,
			double dueamount, double paidamount, String remarks, String comments, int billtype) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {
			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			if (optype == bulkoperationaddontype || optype == bulkopertionalacartetype) {
				result = processRowsForBulkAddonAlacarteActivation(sheet, addonlist, type, role, userAgent, iscollected,
						retailerid, optype, httprequest, dueamount, paidamount, remarks, comments, billtype);
			} else {
				result = processRowsForBulkAddonAlacarteRemove(sheet, addonlist, type, role, userAgent, iscollected,
						retailerid, optype, httprequest, dueamount, paidamount, remarks, comments, billtype);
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
			String role, int userAgent, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest,
			double dueamount, double paidamount, String remarks, String comments, int billtype) {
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
										"Activethread_set :: " + (rownum / 1), smartcardlist, userAgent, retailerid,
										iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository,
										pt, c, casapi, dueamount, paidamount, comments, remarks, billtype);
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
											"Activethread_set :: " + (rownum / 1), smartcardlist, userAgent, retailerid,
											iscollected, type, httprequest.getRemoteAddr(),
											bulkservicehistoryRepository, pt, c, casapi, dueamount, paidamount,
											comments, remarks, billtype);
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
								"Activethread_set :: " + (rownum / 1), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi, dueamount, paidamount, comments, remarks, billtype);
						bulk_addon_active_thread.start();
						smartcardlist.clear();
						result = "BULK PRODUCT ADDON ACTIVATION STARTED,It will update on background!...";

					} else {// bulkopertionalacartetype)
						System.out.println("smartlistsize:" + smartcardlist.size());

						System.out.println("Second if condition working in bulk alacarte");

						BulkAlacarteActivationThread bulk_alacarte_active_thread = new BulkAlacarteActivationThread(
								"Activethread_set :: " + (rownum / 1), smartcardlist, userAgent, retailerid,
								iscollected, type, httprequest.getRemoteAddr(), bulkservicehistoryRepository, pt, c,
								casapi, dueamount, paidamount, remarks, comments, billtype);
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
			int userAgent, boolean iscollected, int retailerid, int optype, HttpServletRequest httprequest,
			double dueamount, double paidamount, String remarks, String comments, int billtype) {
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
										"Activethread_set :: " + (rownum / 1), smartcardlist, selectedlist, userAgent,
										retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi, dueamount,
										paidamount, remarks, comments, billtype);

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
										"Activethread_set :: " + (rownum / 1), smartcardlist, selectedlist, userAgent,
										retailerid, iscollected, type, httprequest.getRemoteAddr(),
										packagemasterRepository, bulkservicehistoryRepository, pt, c, casapi, dueamount,
										paidamount, remarks, comments, billtype);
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
								"Activethread_set :: " + (rownum / 1), smartcardlist, selectedlist, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi, dueamount, paidamount, remarks, comments,
								billtype);
						System.out.println("row number 1 :  " + smartcardlist.size());
						addon_remove_thread.start();
						smartcardlist = new ArrayList<>();
						result = "BULK ADDON PRODUCT REMOVE STARTED, It will update on Background!....";

					} else {// (optype == bulkopertionalacarteremovetype) {

						BulkAlacarteRemoveThread alacarte_remove_thread = new BulkAlacarteRemoveThread(
								"Activethread_set :: " + (rownum / 1), smartcardlist, selectedlist, userAgent,
								retailerid, iscollected, type, httprequest.getRemoteAddr(), packagemasterRepository,
								bulkservicehistoryRepository, pt, c, casapi, dueamount, paidamount, remarks, comments,
								billtype);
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
			int optype, boolean iscollected, int retailerid, String comments, double dueamount, double paidamount,
			int bill_type, String android_id, String device_id, int ui_type, String username,
			HttpServletRequest httprequest) {
		try {
			String result = "";
			if (file != null && !file.isEmpty() && type != 0 && days != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);
				String remarks = "";
				if (ui_type == 1)// web
				{
					remarks = role + ":::" + httprequest.getRemoteAddr();
				} else {
					remarks = android_id + ":::" + device_id;
				}
				User us = userRepository.getLoginByUsername(username);
				Long userid = us.getId();

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkSubscriptionExtendData(filepath, type, userAgent, optype, days, httprequest,
						iscollected, retailerid, comments, dueamount, paidamount, bill_type, remarks, role, userid,
						username);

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
			HttpServletRequest httprequest, boolean iscollected, int retailerid, String comments, double dueamount,
			double paidamount, int bill_type, String remarks, String role, Long userid, String username) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkSubscriptionExtend(sheet, type, optype, days, userAgent,
					httprequest.getRemoteAddr(), iscollected, retailerid, comments, dueamount, paidamount, bill_type,
					remarks, role, userid, username);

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
			String ip, boolean iscollected, int retailerid, String comments, double dueamount, double paidamount,
			int bill_type, String remarks, String role, Long userid, String username) {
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

					if (smartcard != null && !smartcard.trim().isEmpty()) {

						boolean isOperator = role.equalsIgnoreCase(is.operator);

						boolean shouldAddSmartcard = false;

						if (isOperator) {
							Operator op = opRepository.getOperatorByUserid(username);
							if (op != null) {
								int check = smartcardallocationRepository.checkSmartUnderOpid(smartcard,
										op.getOperatorid());
								if (check > 0) {
									shouldAddSmartcard = true;
								}
							}
						} else {
							shouldAddSmartcard = true;
						}

						if (shouldAddSmartcard) {
							smartcardlist.add(smartcard);
						}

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
									"Activethread_set :: " + (rownum / 1), smartcardlist, days, userAgent, retailerid,
									iscollected, type, ip, bulkservicehistoryRepository, pt, c, casapi, comments,
									dueamount, paidamount, bill_type, remarks, userid, username);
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
						"Activethread_set :: " + (rownum / 1), smartcardlist, days, userAgent, retailerid, iscollected,
						type, ip, bulkservicehistoryRepository, pt, c, casapi, comments, dueamount, paidamount,
						bill_type, remarks, userid, username);
				System.out.println("row number 1 :  " + smartcardlist.size());
				Update_subscriptio_thread.start();
				smartcardlist = new ArrayList<>();
				result = "BULK UPDATE SUBSCRIPTION EXTEND STARTED,It will update on background!...";
			}

//			else {
//				result = "Smartcard is not available please check your file";
//			}

		} catch (Exception e) {
			result = e.getMessage();
			System.err.println("Exception in process rows for bulk subscriptionextend: " + e.getMessage());
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForBaseChange(MultipartFile file, String role, int packageid, int type,
			int optype, int billtype, int retailerid, double paidamount, double dueamount, String comments,
			String android_id, String device_id, int ui_type, boolean iscollected, HttpServletRequest httprequest) {
		try {

			String result = "";
			if (file != null && !file.isEmpty() && packageid != 0 && type != 0 && optype != 0) {

				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr();
				} else {
					remarks = android_id + ":::" + device_id;
				}

				String filepath = c.uploadFileCommon(file, optype);
				System.out.println("filepath***:" + filepath);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkBaseChangeData(filepath, type, userAgent, optype, packageid, httprequest, billtype,
						retailerid, paidamount, dueamount, comments, iscollected, remarks);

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
			HttpServletRequest httprequest, int billtype, int retailerid, double paidamount, double dueamount,
			String comments, boolean iscollected, String remarks) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForBulkBaseChange(sheet, type, optype, packageid, userAgent,
					httprequest.getRemoteAddr(), billtype, retailerid, paidamount, dueamount, comments, iscollected,
					remarks);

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
			String ip, int billtype, int retailerid, double paidamount, double dueamount, String comments,
			boolean iscollected, String remarks) {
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
									"Activethread_set :: " + (rownum / 1), smartcardlist, packageid, userAgent,
									retailerid, billtype, ip, type, paidamount, dueamount, bulkservicehistoryRepository,
									pt, c, casapi, comments, iscollected, remarks);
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
						"Activethread_set :: " + (rownum / 1), smartcardlist, packageid, userAgent, retailerid,
						billtype, ip, type, paidamount, dueamount, bulkservicehistoryRepository, pt, c, casapi,
						comments, iscollected, remarks);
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
	public ResponseEntity<?> getLcochangeSubscriberList(int operatorid, int areaid, int streetid, String role,
			String username, String model, List<String> cartonbox) {
		List<LcoChangeDTO> list = new ArrayList<>();

		try {
			if (role == null || username == null) {
				return ResponseEntity.badRequest().body(new MessageResponse("Missing role or username"));
			}

			if (operatorid == 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
			}

			boolean issublco = role.equalsIgnoreCase(is.sublco);
			RetailerMaster rm = null;
			if ("null".equals(model) || "undefined".equals(model) || "0".equals(model))
				model = null;
			if (cartonbox == null)
				cartonbox = Collections.emptyList();

			if (issublco) {
				rm = retailerMasterRepository.getRetailerByUsername(username);
				operatorid = rm.getOperatorId();
			}

			if (areaid == 0) {

				list = fetchByOperator(operatorid, rm, model, cartonbox, issublco);

			} else if (streetid == 0) {

				list = fetchByArea(operatorid, areaid, rm, model, cartonbox, issublco);

			} else {
				list = fetchByAreaAndStreet(operatorid, areaid, streetid, rm, model, cartonbox, issublco);

			}

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

			return ResponseEntity.ok(list);

		} catch (Exception e) {
// log the error instead of exposing

			System.out.println("Exception in lcochange subscriber list:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private List<LcoChangeDTO> fetchByOperator(int operatorid, RetailerMaster rm, String model, List<String> cartonbox,
			boolean issublco) {
		List<Integer> intoplist =issublco?null: c.getOperatorListByDistributor(operatorid);
		if (issublco) {
			if (model == null && cartonbox.isEmpty()) {
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridRetailerid(operatorid,
						rm.getRetailerId());
			} else if (model != null && cartonbox.isEmpty()) {

				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridRetaileridModel(operatorid,
						rm.getRetailerId(), model);
			} else {

				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridRetaileridModelCartonbox(
						operatorid, rm.getRetailerId(), model, cartonbox);
			}
		} else {

			if (model == null && cartonbox.isEmpty()) {
				
				return subscribermstRepository.getLcoChangeSubscriberListByOperatorid(intoplist);
			} else if (model != null && cartonbox.isEmpty()) {

				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridModel(intoplist, model);
			}
			{

				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridModelCartonbox(intoplist, model,
						cartonbox);
			}

		}
	}

	private List<LcoChangeDTO> fetchByArea(int operatorid, int areaid, RetailerMaster rm, String model,
			List<String> cartonbox, boolean issublco) {
		List<Integer> areaIdList = Collections.singletonList(areaid);
		List<Integer> intoplist =issublco?null: c.getOperatorListByDistributor(operatorid);
		if (issublco) {
			if (model == null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdRetailerid(operatorid,
						areaIdList, rm.getRetailerId());
			else if (model != null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModel(operatorid,
						areaIdList, rm.getRetailerId(), model);
			else
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdRetaileridModelCarton(
						operatorid, areaIdList, rm.getRetailerId(), model, cartonbox);
		} else {
			if (model == null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaId(intoplist, areaid);
			else if (model != null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdModel(intoplist, areaid,
						model);
			else
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdModelCarton(intoplist,
						areaid, model, cartonbox);
		}
	}

	private List<LcoChangeDTO> fetchByAreaAndStreet(int operatorid, int areaid, int streetid, RetailerMaster rm,
			String model, List<String> cartonbox, boolean issublco) {
		List<Integer> areaIdList = Collections.singletonList(areaid);
		List<Integer> intoplist =issublco?null: c.getOperatorListByDistributor(operatorid);
		if (issublco) {
			if (model == null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetailerid(
						operatorid, areaIdList, streetid, rm.getRetailerId());
			else if (model != null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModel(
						operatorid, areaIdList, streetid, rm.getRetailerId(), model);
			else
				return subscribermstRepository
						.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdRetaileridModelCarton(operatorid,
								areaIdList, streetid, rm.getRetailerId(), model, cartonbox);
		} else {
			if (model == null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(intoplist,
						areaid, streetid);
			else if (model != null && cartonbox.isEmpty())
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModel(intoplist,
						areaid, streetid, model);
			else
				return subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetIdModelCarton(
						intoplist, areaid, streetid, model, cartonbox);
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
			if (lc.getOperatorid() == 0 || lc.getAreaid() == 0 || lc.getStreetid() == 0 || lc.getType() == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select operator or area or street or check type"));
			}
			MsoMaster msoMaster = c.getMsoMaster();
			if (msoMaster == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new MessageResponse("MSO Master not found."));
			}
			String result = "";
			String msoId = msoMaster.getMsoUserid();
			String password = msoMaster.getMsoMasterPassword();
			String remarks = lc.getRole() + httprequest.getRemoteAddr();
			int userAgent = c.getUseragentByRole(lc.getRole());
			for (LcoChangeDTO s : lc.getSubscriberlist()) {
				String into = is.intendto;
				String smartcard = s.getSmartcard();
				int scount = smartcardallocationRepository.getSmartCount(smartcard);
				if (scount == 1) {

					int opid = smartcardallocationRepository.getOpid(smartcard);
					if (lc.getOperatorid() != opid) {
						SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);
						int subcount = subscriberaccountsRepository.getCountBySubid(sl.getSubid());
						if (subcount == 0) {
							SubscriberInfo subinfo = pm.getSubscriberInfo(smartcard, lc.getRole(), lc.getRetailerid(),
									lc.getType(), httprequest.getRemoteAddr(), remarks);
							Long oldophybrdid = opRepository.getHybrididByOpid(s.getOperatorid());
							Long newophybrdid = opRepository.getHybrididByOpid(lc.getOperatorid());
							System.out.println("oldopid:" + s.getOperatorid() + "oldhyrbidid:" + oldophybrdid
									+ "newhybridid:" + newophybrdid);
							List<Long> hybrduserids = new ArrayList<>();
							Long subhybrdid = subscribermstRepository.getHybridIdBySubid(s.getId());
							hybrduserids.add(subhybrdid);
							result = a.changeLco(smartcard, lc.getAreaid(), lc.getStreetid(), into, lc.getOperatorid(),
									s.getOperatorid(), s.getId(), s.getId(), userAgent, msoId, password, subinfo,
									is.false_isactive, lc.getUsername());

							if (result.contains("Success")) {

								if (msoMaster.isIshybridmso()) {
									String areaname = areamstRepository.getAreanameByid(lc.getAreaid());
									String hybrduser = hybrduserids.stream().map(String::valueOf)
											.collect(Collectors.joining(","));
									System.out.println("hybrduser:" + hybrduser);
									hybridClient.TransferLco(lc.getRole(), lc.getUsername(), newophybrdid, oldophybrdid,
											hybrduser, areaname);
								}
								res++;

							}
						} else {
							result = "Mapped more than one Subscriber";
						}

					} else {
						result = "Already  Transfered";
					}
				} else {
					result = "Smartcard Not Exists";
				}
				c.InsertBulkServiceHistory(lc.getAreaid(), lc.getStreetid(), result, smartcard, is.bulklcoremarks);
			}
			if (res > 0) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Lco Updated Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getAreaChangeSubscriberList(int operatorid, String role, String username) {
		List<AreaChangeDTO> list = new ArrayList<>();
		try {

			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select atleast one Operator"));
			}
			boolean issublco = role.equalsIgnoreCase(is.sublco);
			if (issublco) {

				RetailerMaster r = retailerMasterRepository.getRetailerByUsername(username);
				String areaid = "0";

				if (r != null && r.getAreaId() != null) {
					if (r.getAreaId().endsWith(",")) {
						areaid = r.getAreaId().substring(0, r.getAreaId().length() - 1);
					} else {
						areaid = r.getAreaId();
					}

				}

				System.out.println("arealist:" + areaid);
				List<Integer> arealist = Arrays.stream(areaid.split(",")).map(String::trim).map(Integer::parseInt)
						.collect(Collectors.toList());
				System.out.println("arealist:" + arealist);
				if (operatorid == r.getOperatorId()) {
					list = subscribermstRepository.getAreaChangeListByOperatorIdAreaid(operatorid, arealist);

				}

			} else {
				List<Integer> intoplist = c.getOperatorListByDistributor(operatorid);
				
				list = subscribermstRepository.getAreaChangeListByOperatorId(intoplist);
			}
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

			MsoMaster msoobj = c.getMsoMaster();

			for (AreaChangeDTO a : ac.getSubscriberlist()) {

				SubscriberMst s = subscribermstRepository.getSubscriberById(a.getId());
				if (subscribermstRepository.updateubscribermstOperator(ac.getOperatorid(), ac.getAreaid(),
						ac.getStreetid(), a.getId()) > 0) {

					if (msoobj.isIshybridmso()) {
						String areaname = areamstRepository.getAreanameByid(ac.getAreaid());
						System.out.println("areaname:" + areaname);
						Operator op = opRepository.getOperatorByOperatorId(ac.getOperatorid());
						boolean status = s.isIsactive();
						System.out.println("status:" + status);
						if (s.getHybridid() != 0) {
							ResponseEntity<?> response = hybridClient.EditUser(ac.getRole(), s.getUsername(),
									s.getCustomername(), s.getMobileno(), s.getPassword(), areaname, s.getHybridid(),
									status);
							System.out.println("response:" + response);
						}
					}

					c.insertOperatorUpdateHistory(a.getSmartcard(), s.getOperatorid(), ac.getOperatorid(), a.getId(),
							ac.getAreaid(), ac.getStreetid(), s.getId(), ac.getUsername(), s.getAreaid(),
							s.getStreetid());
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
			int optype, String comments, String android_id, String device_id, int ui_type,
			HttpServletRequest httprequest, String username) {
		try {

			String result = "";
			if (file != null && !file.isEmpty() && type != 0 && optype != 0) {

				String remarks = "";
				if (ui_type == 1) {
					remarks = role + ":::" + httprequest.getRemoteAddr();
				} else {
					remarks = android_id + ":" + device_id;

				}
				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkCancelSubscribtionData(filepath, type, userAgent, httprequest, retailerid, role,
						remarks, comments, username);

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
			HttpServletRequest httprequest, int retailerid, String role, String remarks, String comments,
			String username) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForCancelSubscribtion(sheet, type, userAgent, httprequest.getRemoteAddr(), retailerid,
					role, remarks, comments, username);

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
			String role, String remarks, String comments, String username) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			int z = 1;
			int rownum = 0;
			remarks = remarks + pt.bulkSubscriptionCancelRemarks;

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

						int packid = c.getexistingpackage_id(smartcard);
						System.out.println("packid" + packid);
						BulkServiceHistory log = new BulkServiceHistory(smartcard, String.valueOf(packid), "0",
								is.cancel, Dateformat.getcurrentdatetime(), role, 0, is.bulkfrstInit, username);
						bulkservicehistoryRepository.save(log);

//						smartcardlist.add(smartcard);
//						
//						if ((rownum % 1) == 0) {
//
//							BulkSubscriptionCancelThread Update_subscription_cancel_thread = new BulkSubscriptionCancelThread(
//									"Activethread_set :: " + (rownum / 1), smartcardlist, userAgent, retailerid, type,
//									ip, bulkservicehistoryRepository, pt, c, casapi, pm, role, remarks, comments);
//							System.out.println("row num === 10  " + smartcardlist.size());
//							System.out.println(z + ") CHECK MANDATORY FIELDS ARE AVAILABLE");
//							Update_subscription_cancel_thread.start();
//							smartcardlist = new ArrayList<>();
//							Thread.sleep(50);
//
//						}

					}

					z++;

				}

			}

//			if (smartcardlist.size() > 0) {
//
//				BulkSubscriptionCancelThread Update_subscription_cancel_thread = new BulkSubscriptionCancelThread(
//						"Activethread_set :: " + (rownum / 10), smartcardlist, userAgent, retailerid, type, ip,
//						bulkservicehistoryRepository, pt, c, casapi, pm, role, remarks, comments);
//				Update_subscription_cancel_thread.start();
//				System.out.println("row number 1 :  " + smartcardlist.size());
//				smartcardlist = new ArrayList<>();
//			}

			result = "BULK UPDATE CANCELLATION STARTED,It will update on background!...";

		} catch (Exception e) {
			result = e.getMessage();
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileForBulkLcoTransfer(MultipartFile file, int operatorid, int areaid, int streetid,
			String role, int type, int retailerid, int optype, String username, HttpServletRequest httprequest) {
		try {
			String result = "";
			System.out.println("file:" + file.getContentType());
			if (file != null && !file.isEmpty() && operatorid != 0 && areaid != 0 && streetid != 0 && role != null
					&& type != 0 && optype != 0) {

				String filepath = c.uploadFileCommon(file, optype);
				int userAgent = c.getUseragentByRole(role);

				result = readBulkLcoTransferData(filepath, type, userAgent, httprequest, retailerid, role, operatorid,
						areaid, streetid, username);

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
			int retailerid, String role, int operatorid, int areaid, int streetid, String username) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);

			result = processRowsForBulkLcoTransfer(sheet, type, userAgent, httprequest.getRemoteAddr(), retailerid,
					role, operatorid, areaid, streetid, username);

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
			String role, int operatorid, int areaid, int streetid, String username) {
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
									"Activethread_set :: " + (rownum / 1), smartcardlist, operatorid, areaid, streetid,
									userAgent, msoId, password, type, retailerid, role, ip, remarks, c, a, is,
									subscriberaccountsRepository, pm, subscribermstRepository, opRepository,
									hybridClient, username, areamstRepository);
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

				BulkLcoChangeThread lcochange = new BulkLcoChangeThread("Activethread_set :: " + (rownum / 1),
						smartcardlist, operatorid, areaid, streetid, userAgent, msoId, password, type, retailerid, role,
						ip, remarks, c, a, is, subscriberaccountsRepository, pm, subscribermstRepository, opRepository,
						hybridClient, username, areamstRepository);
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

	@Override
	public ResponseEntity<?> uploadFileforPackageUpdation(MultipartFile file, int type, String role, String username,
			int plantype, String plan, int retailerid, HttpServletRequest httprequest) {
		String result = "";
		try {
			if (file != null && !file.isEmpty() && type != 0 && plantype != 0) {
				String filepath = c.uploadFileCommon(file, type);
				int userAgent = c.getUseragentByRole(role);

				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkPackageUpdationData(filepath, userAgent, type, role, username, retailerid, plantype,
						plan, httprequest);
				if (result.contains("BULK PACKAGE UPDATION STARTED")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private String readBulkPackageUpdationData(String filepath, int userAgent, int type, String role, String username,
			int retailerid, int plantype, String plan, HttpServletRequest httprequest) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkPackageUpdation(sheet, type, plantype, plan, role, retailerid, httprequest,
					username);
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

	private String processRowsForBulkPackageUpdation(Sheet sheet, int type, int plantype, String plan, String role,
			int retailerid, HttpServletRequest httprequest, String username) {
		String result = "";
		try {
			int useragent = c.getUseragentByRole(role);
			boolean isoperator = role.equalsIgnoreCase(is.operator);
			boolean issublco = role.equalsIgnoreCase(is.sublco);
			boolean isadmin = role.equalsIgnoreCase(is.isadmin);
			int opid = 0;
			if (isoperator) {
				Operator op = opRepository.getOperatorByUserid(username);
				opid = op != null ? op.getOperatorid() : 0;
			} else if (issublco) {
				RetailerMaster rm = retailerMasterRepository.getRetailerByUsername(username);
				opid = rm != null ? rm.getOperatorId() : 0;
			}
			System.out.println("opid:" + opid + "role:" + role + "username:" + username);
			Iterator<Row> rowIterator = sheet.iterator();
			System.out.println("Processing bulk package upation with type:" + type + "," + " plantype:" + plantype
					+ ", plan:" + plan);
			int z = 1;
			int rownum = 0;
			Long before_id = c.getmaxBulkId();

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();

				if (rownum > 0) { // Skip header row
					String smartcard = "";

					// Process smartcard and box_id
					try {
						smartcard = getCellValue(row.getCell(0));

					} catch (Exception e) {
						System.out.println("Error processing row " + rownum + ": " + e.getMessage());
					}

					if (smartcard != null && !smartcard.isEmpty()) {
						System.out.println("Processing smartcard: " + smartcard);
						if (smartcard.length() == 16) {
							smartcard = adjustSmartcard(smartcard);
						}

						System.out.println("smartcardlist.size:" + smartcard);
						if (c.checkSubAccountsSmartcard(smartcard)) {

							SubscriberAccountsDTO sa = c.getSubscriberAccount(smartcard);
							SmartcardPackage stp = smartcardpackageRepository.getBySmartcard(smartcard);
							String packname = packagemasterRepository.getPackageNameById(stp.getPackageid());
							SubscriberMst sub = c.getSubscriberMstDetailsbySubId(sa.getSubid());
							if (isadmin) { // for admin
								opid = sub.getOperatorid();
							}

							if (sub.getOperatorid() == opid) {

								BulkOperation bo = new BulkOperation();
								bo.setSmartcard(smartcard);
								bo.setBoxId(sa.getBoxid());
								bo.setCasName(sa.getCasName());
								bo.setRemarks1(role);
								bo.setCusMobileNo(sub.getMobileno());
								bo.setCusAddress(sub.getAddress());
								bo.setOperatorName(c.getOperator(sub.getOperatorid()).getOperatorname());
								bo.setOperationType(pt.basetype); // package updation=1
								bo.setProductType(pt.basetype);// base package1
								bo.setCasType(sa.getCastype());
								bo.setNewExpiryDate(stp.getExpirydate());
								bo.setOperatorId(sub.getOperatorid());
								bo.setCustomerName(sub.getCustomername());
								bo.setUserAgent(useragent);
								if (plantype == 1) {
									bo.setPlanId(Integer.parseInt(plan));
								} else {
									bo.setPlanId(is.initial_integer_value);
								}
								int days = 0;
								String check_date = "";
								if (plantype == 3) {
									bo.setExtra1("true");// for date to date
									days = 0;
								} else {
									bo.setExtra1("false");
								}

								if (plantype == 2) {

									if (c.is_not_expired(stp.getExpirydate())) {
										check_date = Dateformat.convertdate(stp.getExpirydate()) + " 00:00:00";
										days = c.get_days(Dateformat.convertdateymdhms(plan), check_date);

									} else {
										check_date = Dateformat.getcurrentdatesnew();
										days = c.get_days(Dateformat.convertdateymdhms(plan), check_date);
										days = days + 1;
									}

								}
								System.out.println("days:" + days);

								bo.setNewPackageId(stp.getPackageid());
								bo.setPrePackageId(stp.getPackageid());
								bo.setPreExpiryDate(stp.getExpirydate());
								bo.setProductName(packname);
								bo.setCreatedDate(Dateformat.getCurrentDatetime());
								bo.setPlanDate(days);
								bo.setRetailerId(retailerid);
								boolean isdelete = packagemasterRepository
										.getIsdeleteByPackageId(stp.getPackageid()) > 0;
								if (isdelete) {
									bo.setCasResponse("Package is Deactivated");
								}
								bulkoperationRepository.save(bo);
								System.out.println("inserted:***********");

							} else {
								result = "Smartcard Operator Not Found";
							}

						} else {
							result = "Smartcard Status is Not Active";
						}

					} else {
						result = "No Data Available";
					}

					z++;
				}
			}
			Long after_id = c.getmaxBulkId();
			if (after_id > before_id) {

				result = "BULK PACKAGE UPDATION STARTED IT WILL BE UPDATED ON BACKGROUND";

			} else {
				result = result;

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk service IMPL: " + e.getMessage());
		}
		return result;
	}

	@Override
	public ResponseEntity<?> uploadFileforSmartcardRefresh(MultipartFile file, int retailerid, String role,
			int uploadtype, HttpServletRequest request) {
		String result = "";
		try {
			// type 12 is bulk smartcard refresh
			String remarks = role + ":::" + request.getRemoteAddr();
			int type = is.planwisediscount;// for refresh type is 3
			if (file != null && !file.isEmpty()) {

				String filepath = c.uploadFileCommon(file, uploadtype);
				System.out.println("filepath:****" + filepath);
				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkSmartcardRefreshData(filepath, type, retailerid, role, remarks, request);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select file, package id and plantype"));
			}
			if (result.contains("BULK SMARTCARD REFRESH STARTED")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in uploadfile for smartcard refresh: " + e.getMessage());
			return null;

		}
	}

	private String readBulkSmartcardRefreshData(String filepath, int type, int retailerid, String role, String remarks,
			HttpServletRequest httprequest) {
		String result = "";
		// deactivation packageid is useragent,plantype is forcestatus,plan is remarks,
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkSmartcardRefresh(sheet, type, retailerid, role, remarks, httprequest);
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

	private String processRowsForBulkSmartcardRefresh(Sheet sheet, int type, int retailerid, String role,
			String remarks, HttpServletRequest httprequest) {
		String result = "";
		try {
			Iterator<Row> rowIterator = sheet.iterator();
			System.out.println("Processing processRowsForBulkSmartcardRefresh:" + type);
			int z = 1;
			int rownum = 0;
			List<String> smartcardlist = new ArrayList<>();

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rownum = row.getRowNum();

				if (rownum > 0) { // Skip header row
					String smartcard = "";

					// Process smartcard and box_id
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
					if (smartcard != null && !smartcard.isEmpty()) {
						System.out.println("Processing smartcard: " + smartcard);
						if (smartcard.length() == 16) {
							smartcard = adjustSmartcard(smartcard);
						}

						if (!c.checksmartcardnew(smartcard)) {
							smartcardlist.add(smartcard);
						}
					}

					// After every 10 rows, start a new thread to process bulk
					// activation/deactivation
					if (rownum % 10 == 0) {
						System.out.println("thread call***********: " + smartcardlist.size());
						System.out.println("row call***********: " + rownum);
						result = startThreadForBulkSmartcardRefresh(type, smartcardlist, retailerid, role, remarks,
								httprequest);
//						Thread.sleep(50); // Optional sleep between batches
						smartcardlist.clear();

					}
					z++;
				}
			}
			System.out.println("smartcardlist.size:" + smartcardlist.size());

			// If there are any remaining smartcards after the loop, start the final thread

			if (smartcardlist.size() > 0) {

				result = startThreadForBulkSmartcardRefresh(type, smartcardlist, retailerid, role, remarks,
						httprequest);
				smartcardlist.clear();

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk SMARTCARD REFRESH service IMPL: " + e.getMessage());
		}
		if (result.contains("BULK SMARTCARD REFRESH STARTED")) {
			return result;
		} else {
			return "Smartcard is not available or Not Active. Please check your file.";
		}

	}

	private String startThreadForBulkSmartcardRefresh(int type, List<String> smartcardlist, int retailerid, String role,
			String remarks, HttpServletRequest httprequest) {
		System.out.println("smartcardlistsize:" + smartcardlist.size());
		String result = "";

		BulkSmartcardRefresh task = context.getBean(BulkSmartcardRefresh.class);
		task.init(new ArrayList<>(smartcardlist), role, type, remarks, httprequest.getRemoteAddr(), retailerid);

		bulkSmartcardRefreshExecutor.execute(task);

		result = "BULK SMARTCARD REFRESH STARTED, It will update in the background!";

		return result;

	}

	@Override
	public ResponseEntity<?> uploadFileBulkOperatorCreation(MultipartFile file, String role, String username,
			HttpServletRequest request) {
		String result = "";
		try {
			// type 12 is bulk smartcard refresh
			String remarks = role + ":::" + request.getRemoteAddr();

			if (file != null && !file.isEmpty()) {

				String filepath = c.uploadFileCommon(file, is.bulkopcreation);// type 13
				System.out.println("filepath:****" + filepath);
				if (filepath.contains("valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				result = readBulkOperatorCreationData(filepath, username);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select file, package id and plantype"));
			}
			if (result.contains("Success")) {
				return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
			}

		} catch (Exception e) {
			System.out.println("Exception in uploadfile for uploadFileBulkOperatorCreation: " + e.getMessage());
			return null;

		}
	}

	private String readBulkOperatorCreationData(String filepath, String username) {
		String result = "";
		// deactivation packageid is useragent,plantype is forcestatus,plan is remarks,
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkOperatorCreation(sheet, username);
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

	private String processRowsForBulkOperatorCreation(Sheet sheet, String username) {
		String result = "";

		System.out.println("Processing processRowsForBulkOperatorCreation:" + username);

		List<Operator> oplist = new ArrayList<>();

		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);

				if (row == null)
					continue;

				String mobileno = getCellStringValue(row, 1);
				if (mobileno.length() != 10)
					mobileno = "";

				String pincode = getCellStringValue(row, 6);
				String email = getCellStringValue(row, 2);
				String businessname = getCellStringValue(row, 9);
				String userid = getCellStringValue(row, 7);
				String password = getCellStringValue(row, 8);
				String address = getCellStringValue(row, 3);
				String areaname = getCellStringValue(row, 4);
				String operatorname = getCellStringValue(row, 0);
				String state = getCellStringValue(row, 5);
				int lcobusinessid = 0;

				System.out.println("operatorname:" + operatorname);
				System.out.println("email:" + email);
				System.out.println("address:" + address);
				System.out.println("areaname:" + areaname);
				System.out.println("state:" + state);
				System.out.println("userid:" + userid);
				System.out.println("password:" + password);
				System.out.println("business name:" + businessname);

				if (email == null || email.isEmpty() || email.equals("null")) {
					email = c.generateemail(operatorname, "BO", "gmail.com");
				}
				if (businessname == null || businessname.isEmpty() || businessname.equals("null")) {
					lcobusinessid = lcobusRepository.getOnelcoBusinessId();
				} else {
					lcobusinessid = lcobusRepository.getBusinessidByBusinessname(businessname);
				}
				System.out.println("operatorname1:" + operatorname);
				System.out.println("email1:" + email);
				System.out.println("address1:" + address);
				System.out.println("areaname1:" + areaname);
				System.out.println("state1:" + state);
				System.out.println("userid1:" + userid);
				System.out.println("password1:" + password);
				System.out.println("business name1:" + businessname);
				if (!operatorname.isEmpty() && !areaname.isEmpty() && !mobileno.isEmpty() && !email.isEmpty()
						&& !address.isEmpty() && !state.isEmpty() && !userid.isEmpty() && !password.isEmpty()) {
					Operator op = new Operator();
					op.setOperatorname(operatorname);
					op.setContactnumber1(mobileno);
					op.setAddress(address);
					op.setArea(areaname);
					op.setPincode(pincode);
					op.setState(state);
					op.setUserid(userid);
					op.setPassword(password);
					op.setLcobusinessid(lcobusinessid);
					op.setCreatedby(username);
					op.setMail(email);
					op.setLcogroupid(0);
					op.setContactnumber2(mobileno);
					op.setBalance(BigDecimal.ZERO);
					op.setNameheader(is.nameheader);
					op.setIsactive(is.issactivetrue);
					oplist.add(op);
				} else {
					System.out.println("Empty cell value");
				}

				System.out.println("size:" + oplist.size());
			} catch (Exception e) {
				result = e.getMessage();
				System.out.println("Exception in bulk processRowsForBulkOperatorCreation IMPL: " + e.getMessage());
			}
		}

		if (oplist.size() > 0) {

			result = insertBulkOperator(oplist);

		} else {
			result = "No Data is Available";
		}

		return result;

	}

	private String getCellStringValue(Row row, int index) {
		Cell cell = row.getCell(index);
		if (cell == null)
			return "";
		switch (cell.getCellType()) {
		case STRING:
			String val = cell.getStringCellValue();
			return (val != null && !val.trim().equalsIgnoreCase("null")) ? val.trim() : "";
		case NUMERIC:
			return String.valueOf((long) cell.getNumericCellValue());
		default:
			return "";
		}
	}

	private String insertBulkOperator(List<Operator> oplist) {
		StringBuilder resultMessages = new StringBuilder();
		try {
			int maxcount = c.getMaxOperatorId();
			Role operatorRole = roleRepository.findByName(ERole.ROLE_OPERATOR)
					.orElseThrow(() -> new RuntimeException("Error: Role is not found."));

			for (Operator op : oplist) {
				String userid = op.getUserid();
				String email = op.getMail();
				String mobile = op.getContactnumber1();

				// Ensure unique userid
				while (opRepository.existsByUserid(userid) || userRepository.existsByUsername(userid)) {
					userid = c.generateUserid(op.getOperatorname());
				}
				// Ensure unique email
				while (userRepository.existsByEmail(email)) {
					email = c.generateemail(op.getOperatorname(), "BO", "gmail.com");
				}

				if (opRepository.existsByContactnumber1(mobile)) {
//					resultMessages.append("Mobile Number Already Exists for operator: ").append(op.getOperatorname())
//							.append("\n");
					c.saveResult(op.getOperatorname(), "Mobile Number Already Exists", is.bulkLcoCreation,
							op.getOperatorid());

					continue; // Skip this operator
				}

				Operator opr = new Operator(userid, op.getPassword(), op.getOperatorname(), op.getArea(),
						op.getAddress(), op.getState(), op.getPincode(), op.getContactnumber1(), op.getContactnumber2(),
						Dateformat.getcurrentdatetime(), op.getCreatedby(), email,
						lcogroupmasRepository.getOneGroupId(), op.getBalance(), op.getNameheader(),
						op.getLcobusinessid(), op.getIsactive());

				opRepository.save(opr);

				User user = new User(userid, email, encoder.encode(op.getPassword()), Dateformat.getcurrentdatetime(),
						op.getCreatedby());
				userRepository.save(user);

				Long user_id = userRepository.finduseridbyUsername(userid);
				int roleid = roleRepository.getRoleidByRoleName(is.operator);
				UserRole rl = new UserRole(user_id, roleid);
				userRoleRepository.save(rl);
				c.saveResult(op.getOperatorname(), "Operator Created Successfully", is.bulkLcoCreation,
						op.getOperatorid());
//				resultMessages.append("Operator ").append(op.getOperatorname()).append(" created successfully.\n");
			}

			int newcount = c.getMaxOperatorId();
			if (newcount > maxcount) {
				resultMessages.append("File is Uploaded Successfully");
			} else {
				resultMessages.append("File is Upload Failed");
			}

			return resultMessages.toString();

		} catch (Exception e) {
			System.out.println("Exception in insertBulkOperator: " + e.getMessage());
			return "Exception: " + e.getMessage();
		}
	}

	@Override
	public ResponseEntity<?> bulkFirsttimeActivation(List<String> smartcardlist, int packageid, int type, int plantype,
			String role, String plan, int retailerid, HttpServletRequest httprequest, String username) {
		String result = "";
		System.out.println("=== Received request at " + LocalDateTime.now());

		System.out.println("size:****" + smartcardlist.size());
		if (!smartcardlist.isEmpty()) {

			if (type == 1)// activation
			{
				for (String smart : smartcardlist) {

					if (smart.length() == 16) {
						smart = adjustSmartcard(smart);
					}

					boolean isValid = (type == 1 && c.checksmartcardnew(smart))
							|| (type == 2 && c.checkSubAccountsSmartcard(smart));

					boolean isvalidpack = type == 1 ? c.checkPackageValid(smart, packageid) : true;

					if (isValid && isvalidpack) {

						BulkServiceHistory log = new BulkServiceHistory(smart, String.valueOf(packageid), plan,
								is.FirstTimeActiveRemarks, Dateformat.getcurrentdatetime(), role, plantype,
								is.bulkfrstInit, username);
						bulkservicehistoryRepository.save(log);
						result = "BULK ACTIVATION STARTED IT WILL BE UPDATED IN BACKGROUND";
					} else {
						if (!isValid) {
							result = "Smartcard is Not available";
						}
						if (!isvalidpack) {
							result = "Package Id is not Valid";
						}
					}
				}

			}

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please select atleast one smartcard"));
		}
		if (result.contains("BULK ACTIVATION STARTED")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	@Override
	public void getBulkQRDownload(int operatorid, int castype, int status, int retailerid,
			HttpServletResponse response) {
		try {
			if (operatorid == 0) {
				response.sendError(HttpStatus.BAD_REQUEST.value(), "Check Operator ID");
				return;
			}

			List<Map<String, Object>> responseList = new ArrayList<>();

			boolean hasCastype = castype != 0;
			boolean hasStatus = status != 0;
			boolean hasRetailer = retailerid != 0;

			List<Integer> arealist = null;
			RetailerMaster rm = null;

			if (hasRetailer) {
				rm = retailerMasterRepository.getByRetailerId(retailerid);
				arealist = c.getAreaList(retailerid);
			}

			// Now combine conditions
			if (!hasCastype && !hasStatus && !hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpid(operatorid);

			} else if (hasCastype && !hasStatus && !hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidCastype(operatorid, castype);

			} else if (hasCastype && hasStatus && !hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidCastypeStatus(operatorid, castype, status);

			} else if (hasCastype && hasStatus && hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidCastypeStatusArea(operatorid, castype, status,
						arealist);

			} else if (hasCastype && !hasStatus && hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidCastypeArea(operatorid, castype, arealist);

			} else if (!hasCastype && !hasStatus && hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidArea(operatorid, arealist);

			} else if (!hasCastype && hasStatus && hasRetailer) {
				responseList = subscribermstRepository.getSmartListByOpidStatusArea(operatorid, status, arealist);

			}

			else if (!hasCastype && hasStatus && !hasRetailer) {

				responseList = subscribermstRepository.getSmartListByOpidStatus(operatorid, status);

			} else {
				System.out.println("No matching condition found for operatorid=" + operatorid);
			}

			if (responseList.isEmpty()) {
				response.sendError(HttpStatus.NO_CONTENT.value(), "No content");
				return;
			}

			String operatorname = opRepository.getOpertornameByOpid(operatorid);

			Path tempPath = Paths.get("/home/user/bulk/QRGenerate/" + operatorname);
			if (!Files.exists(tempPath)) {
				Files.createDirectories(tempPath);
				if (Files.getFileStore(tempPath).supportsFileAttributeView(PosixFileAttributeView.class)) {
					Set<PosixFilePermission> perms = PosixFilePermissions.fromString("rwxr-xr-x");
					Files.setPosixFilePermissions(tempPath, perms);
				}
			}

			Path finalDir = Paths.get("/var/www/html/bulk/QRGenerate/" + operatorname);
			Files.createDirectories(finalDir);

			// --- Generate QR images ---
			for (Map<String, Object> map : responseList) {
				String smartcard = map.get("smartcard").toString();
				String customername = map.get("customer_name").toString();
				if (smartcard == null || smartcard.isEmpty())
					continue;

				SubscriberAccounts sub = subscriberaccountsRepository.getBySmartcard(smartcard);
				String chipid = smartcardallocationRepository.getChipid(smartcard);
				String boxid = sub.getBoxid();

				String qrText;
				if (sub.getCastype() == 1) {
					if (chipid == null || chipid.equals("0")) {
						qrText = "0 " + smartcard + " " + boxid.length() + " " + boxid;
					} else {
						qrText = chipid.length() + " " + chipid + " " + smartcard + " " + boxid.length() + " " + boxid;
					}
				} else {
					qrText = "0  " + smartcard + " 12 " + smartcard;
				}

				int width = 400, height = 400;
				Path finalPath = finalDir.resolve(customername + "_QR.png");
				String label = "";
				if (castype == 6) {
					label = smartcard;
				} else {
					label = boxid;
				}

				c.generateQRCodeImage(qrText, label, width, height, finalPath.toString());
			}

			// --- Stream ZIP directly to client ---
			response.setContentType("application/zip");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + operatorname + "_QR.zip\"");

			List<Path> filesToDelete = new ArrayList<>();

			try (ZipOutputStream zos = new ZipOutputStream(response.getOutputStream())) {
				Files.list(finalDir).filter(p -> !Files.isDirectory(p) && p.getFileName().toString().endsWith(".png"))
						.forEach(file -> {
							try (InputStream fis = Files.newInputStream(file)) {
								ZipEntry entry = new ZipEntry(file.getFileName().toString());
								zos.putNextEntry(entry);

								byte[] buffer = new byte[4096];
								int bytesRead;
								while ((bytesRead = fis.read(buffer)) != -1) {
									zos.write(buffer, 0, bytesRead);
								}

								zos.closeEntry();
								filesToDelete.add(file);
							} catch (IOException e) {
								e.printStackTrace();
							}
						});
				zos.finish();
			}

			// --- Cleanup: delete all PNG files after streaming ---

			for (Path file : filesToDelete) {
				try {
					Files.deleteIfExists(file);
				} catch (IOException e) {
					System.err.println("Failed to delete: " + file + " (" + e.getMessage() + ")");
				}
			}

			try (DirectoryStream<Path> dirStream = Files.newDirectoryStream(finalDir)) {
				if (!dirStream.iterator().hasNext()) { // directory is empty
					Files.delete(finalDir);
				}
			} catch (IOException ignored) {
			}

		} catch (Exception e) {
			e.printStackTrace();
			try {
				response.sendError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
						"Error generating or downloading ZIP: " + e.getMessage());
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Override
	public ResponseEntity<?> getCurrentProductList(String role, String username, String smartcard, int operatorid) {
		List<Map<String, Object>> productListResponse = new ArrayList<>();

		try {
			// Validate operator
			if (operatorid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your Operatorid"));
			}

			int useragent = c.getUseragentByRole(role);

			// Fetch last smartcard recharge record
			smartcardRecharge sr = smartRechargeRepository.getBySmartcardLastRecord(smartcard);
			if (sr == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard record not found"));
			}

			int baseId = sr.getNewBase() != 0 ? sr.getNewBase() : sr.getOldBase();
			int availableProducts = packagemasterRepository.checkProductAvailable(baseId, operatorid, 1);
			if (availableProducts <= 0) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

			// Fetch smartcard info
			String expiryDate = c.getSmartcardInfo(smartcard, useragent).getNewExpiryDate();
			int castype = c.getSubscriberAccountscastype(smartcard);

			String productListStr = c.checkSmartcardExpiryStatus(smartcard)
					? c.GetCardCurrentChannellist(smartcard, useragent)
					: c.GetCardCurrentChannellistRefresh(smartcard, useragent);

			productListStr = productListStr.endsWith(",") ? productListStr.substring(0, productListStr.length() - 1)
					: productListStr;

			// Fetch package information
			List<PackageInformation> listContent = packagemasterRepository.getPackageInfoSmartcard(productListStr,
					castype);
			if (listContent.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}

			int areaId = subscribermstRepository.getAreaid(sr.getSubId());

			for (PackageInformation p : listContent) {
				Map<String, Object> map = new HashMap<>();

				PackageMaster pkgMaster = packagemasterRepository.getPackageMasterById(p.getPackageid());
				int newOrderId = pkgMaster.getReferenceid();
				Packages pk = packRepository.getByOrderid(newOrderId);
				int newPackId = pk != null ? pk.getPackageid() : 0;

				double newMrp = pkgMaster.getSubmsocommission().doubleValue();// lco commission
				double discount = c.getDiscountByOpAreaPack(operatorid, newPackId, areaId, smartcard, newMrp,1);
				// new
				int addonid=c.getPackageIdByOrderidPackagetype(newOrderId,2);
				double addon_discount=c.getDiscountByOpAreaPack(operatorid, addonid, areaId, smartcard, newMrp,2);
				
				double bothdiscount=discount+addon_discount;
				
				double subPayAmount = p.getCustomeramount().doubleValue() - bothdiscount;

				map.put("product_name", p.getProductname() + "(" + subPayAmount + ")");
				map.put("expiry_date", expiryDate);
				map.put("package_id", p.getPackageid());
				map.put("cas_product_id", p.getCasproductid());
				map.put("product_type", p.getProducttype());
				map.put("product_type_name", p.getProducttypename());
				map.put("reference_id", p.getReferenceid());

				productListResponse.add(map);
				System.out.println("ADDED → " + map); // Debug
			}

			System.out.println("FINAL LIST SIZE = " + productListResponse.size() + " LIST: " + productListResponse);
			return ResponseEntity.ok(productListResponse);

		} catch (Exception e) {
			e.printStackTrace(); // Optional: log full stack trace
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

}
