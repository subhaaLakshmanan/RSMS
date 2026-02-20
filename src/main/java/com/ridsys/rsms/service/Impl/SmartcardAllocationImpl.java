package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.persistence.Tuple;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hamcrest.core.Is;
import org.hamcrest.core.IsSame;
import org.omg.PortableInterceptor.SYSTEM_EXCEPTION;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.OperatornameDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.ICAS.ICAS_API;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.AmountCalculationByPlan;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.PairHistory;
import com.ridsys.rsms.models.RepairSmartcard;
import com.ridsys.rsms.models.ServiceLog;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.StbModel;
import com.ridsys.rsms.models.StbProblems;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.UserRole;
import com.ridsys.rsms.models.smartcard_allocation;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.RepairSmartcardRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.ServiceLogRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.StbModelRepository;
import com.ridsys.rsms.repository.StbProblemsRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.UserRoleRepository;
import com.ridsys.rsms.request.SmartcardAllocationInventoryRequest;
import com.ridsys.rsms.request.SubscriptionActivation;
import com.ridsys.rsms.responce.HybridCheckResult;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SmartcardAllocationService;
import com.ridsys.rsms.service.UsernamePassword;

import net.bytebuddy.utility.nullability.AlwaysNull;

@Service
public class SmartcardAllocationImpl implements SmartcardAllocationService {
	@Autowired
	OperatorRepository operatorRepository;
	@Autowired
	CasMasterRepository casmasterRepository;
	@Autowired
	SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	MsoMasterRepository msomasterRepository;
	@Autowired
	RSMSAPI a;
	@Autowired
	MsoMasterRepository msomaterRepository;
	@Autowired
	MasterRepository masterRepository;
	@Autowired
	private ICAS_API icas_api;
	@Autowired
	SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	SubscriberMstRepository subscribermstRepository;

	@Autowired
	private ProductTypeService pt;
	@Autowired
	PairHistoryRepository pairhistoryRepository;

	@Autowired
	private IsactiveService is;
	@Autowired
	differentcastype dc;
	@Autowired
	RepairSmartcardRepository repairsmartcardRepository;
	@Autowired
	CommonClass c;

	@Autowired
	private StreetMstRepository streetmstRepository;

	@Autowired
	private AreaMstRepository areamstRepository;

	@Autowired
	private PackageManage pm;

	@Autowired
	private CASAPI casapi;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private BulkServiceHistoryRepository bulkservicehistoryRepository;

	@Autowired
	private UserRoleRepository userroleRepository;

	@Autowired
	private UsernamePassword namecheck;

	@Autowired
	private StbProblemsRepository stbproblemRepository;

	@Autowired
	private ServiceLogRepository servicelogRepository;

	@Autowired
	private StbModelRepository stbmodelRepository;

	@Autowired
	private PackagePlanRepository packplanRepository;

	public ResponseEntity<?> getnotallocatedsmartcardlist(String role) {
		List<SmartcardAllocation> smartcard_allocation_operator = new ArrayList<>();
		ProductTypeService pt = new ProductTypeService();
		IsactiveService is = new IsactiveService();
		Map<String, Integer> castype_list = new HashMap<>();
		Map<String, Integer> castype_list_withoutRcas = new HashMap<>();
		Map<String, Integer> operatorid = new HashMap<>();

		List<Map<String, Object>> list = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();
		try

		{
//			int smartcardcount = 0;
			boolean isemi = msomasterRepository.checkEmi();
//			for (CasMaster c : casmasterRepository.getallByIsactiveWithFCAS()) {
//				castype_list.put(c.getCasname(), c.getId());
//			}

			for (CasMaster cas : casmasterRepository.findallisactive()) {
				castype_list_withoutRcas.put(cas.getCasname(), cas.getId());
			}

			switch (role) {
			case "ROLE_RECEPTION":
				smartcard_allocation_operator = smartcardallocationRepository.getallByisnotallocatedReception();
				System.out.println("smartcard_allocation_operator" + smartcard_allocation_operator.size());
				castype_list_withoutRcas.put("FCAS", pt.fcastype);
				for (OperatornameDTO o : operatorRepository.findByIsactive(is.issactivetrue)) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				break;
			case "ROLE_CUSSERVICE":

				for (OperatornameDTO o : operatorRepository.findByIsactive(is.issactivetrue)) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				smartcard_allocation_operator = smartcardallocationRepository.getallByisnotallocatedReception();

				break;

			default:
				for (CasMaster cas : casmasterRepository.getallByIsactiveIcas()) {
					castype_list_withoutRcas.put(cas.getCasname(), cas.getId());
				}

				for (OperatornameDTO o : operatorRepository.findByIsactive(is.issactivetrue)) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				smartcard_allocation_operator = smartcardallocationRepository.getallnotallocateddetails();

			}

//			smartcardcount = smartcardallocationRepository.getCountSmartcard();
			map.put("isemi", isemi);
			map.put("operatorid", operatorid);
			map.put("castype", castype_list_withoutRcas);
			map.put("notallocatedsmartcard", smartcard_allocation_operator);
			list.add(map);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));

		}

		return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
	}

	public ResponseEntity<?> getallocatedsmartcardlist(String role) {
		List<Map<String, Object>> list = new ArrayList<>();

		try {
			boolean isreception = false;

			Map<String, Integer> operatorid = new HashMap<>();
			Map<String, Integer> castype_list = new HashMap<>();
			Map<String, Object> map = new HashMap<>();
			List<SmartcardAllocation> smartcard_allocation_operator = new ArrayList<>();

			// Determine if the current role is reception or customer service
			if (role.equals(pt.reception) || role.equals(pt.cusservice)) {
				isreception = true;
			}
			// Fetch operators based on role
			for (OperatornameDTO o : (isreception ? operatorRepository.findByIsactive(is.issactivetrue)
					: operatorRepository.getAllOpListByIsactive())) {
				operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}
			// Fetch all active case types
			for (CasMaster cas : casmasterRepository.getallByIsactiveIcas()) {
				castype_list.put(cas.getCasname(), cas.getId());
			}

			// Fetch allocated smartcards
			smartcard_allocation_operator = smartcardallocationRepository.getAllocatedSmartcardlist();
			System.out.println("operatorsize:" + operatorid.size());
			map.put("isreception", isreception);
			map.put("castype", castype_list);
			map.put("operatorid", operatorid);
			map.put("allocatedsmartcard", smartcard_allocation_operator);
			list.add(map);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.NO_CONTENT);

		}

	}

	public ResponseEntity<?> getNotallocatedsmartcarddetails(int id) {
		SmartcardAllocation smart = new SmartcardAllocation();
		try {
			if (id != 0) {
				smart = smartcardallocationRepository.getbyId(id);

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (smart != null) {
			return new ResponseEntity<SmartcardAllocation>(smart, HttpStatus.OK);
		} else {
			return new ResponseEntity<SmartcardAllocation>(smart, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> updateNotAllocatedSmartcard(int id, String smartcard, String boxid) {
		String result = "";
		try {
			// fetch count from smartcard allocation

			int bcount = smartcardallocationRepository.getCountBox(boxid, id);
			int scount = smartcardallocationRepository.getSmartcardCount(smartcard, id);
			SmartcardAllocation selectedsmartcard = smartcardallocationRepository.getbyId(id);
			// Determine the response based on counts
			if (bcount == 0 && scount == 1) {
				return ResponseEntity.badRequest().body(new MessageResponse("Smartcard Already Exists"));
			}
			if (scount == 0 && bcount == 1) {
				return ResponseEntity.badRequest().body(new MessageResponse("Box Id Already Exists"));
			}
			if (scount == 1 && bcount == 1) {
				return ResponseEntity.badRequest().body(new MessageResponse("Smartcard and Box Id Already Exists"));
			}
			boolean slength = c.validateAllcasSmartcardLength(smartcard, selectedsmartcard.getCastype());
			boolean blength = c.validateAllcasBoxLength(boxid, selectedsmartcard.getCastype());

			// handle case when both count zero

			if (bcount == 0 && scount == 0) {
				if (slength && blength) {
					// determine value for smartcard and boxid
					smartcard = (smartcard != null) ? smartcard : selectedsmartcard.getSmartcard();
					boxid = (boxid != null) ? boxid : selectedsmartcard.getBoxid();
					// fetch mso master details
					MsoMaster mm = msomasterRepository.getMsoMasterDetails();
					String msoid = mm.getMsoUserid();
					String password = mm.getMsoMasterPassword();

					// perform smartcard edit operation
					result = a.smartcard_allocation_edit(smartcard, boxid, selectedsmartcard.getSmartcard(),
							selectedsmartcard.getBoxid(), msoid, password, id);

				} else {
					return ResponseEntity.badRequest().body(new MessageResponse("Smartcard OR Box Id length mismatch"));
				}
			}

		} catch (Exception e) {
			result = e.getMessage();
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> allocatesmartcard(List<String> smartcardlist, boolean isemi, double total_amount,
			int operatorid) {
		String result = "";
		try {

			System.out.println("isemi " + isemi + "       total_amt " + total_amount + "smartcardlist size******:"
					+ smartcardlist.size());
			// fetch mso details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			// fetch opertorname
			String operatorname = operatorRepository.findOperatorNameByOpid(operatorid);
			// perform smartcard allocation operation
			result = a.operatorSmartcardAllocation(smartcardlist, operatorid, isemi, total_amount, msoid, password,
					operatorname, is.true_isactive, is.false_isactive);

		} catch (Exception e) {
			result = e.getMessage();
			System.out.print(e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

//	public ResponseEntity<?> uploadsmartcardallocation(SmartcardAllocationInventoryRequest sq) {
	@Override
	public ResponseEntity<?> uploadsmartcardallocation(int opid, int castype, boolean isupload, MultipartFile file,
			boolean type) {
		String result = "";
		try {
			System.out.println("sq");
//			        MultipartFile file=sq.getFile();
//					boolean isupload=sq.isIsupload();
//					int castype=sq.getCastype();
//					int opid=sq.getOperatorid();
			String path = "";
			if (file != null) {
				if (type) {
					path = "/var/www/html/smartcard_allocation";
				} else {
					path = "/var/www/html/pair_smartcard_details";
				}
				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				System.out.println("contenttype:*************" + file.getContentType());
				System.out.println("contenttype:*************" + file.getOriginalFilename());
				// validate file type
				if (file.getOriginalFilename().endsWith(".xlsx") || file.getOriginalFilename().endsWith(".xls")
						|| file.getOriginalFilename().endsWith(".csv")) {
					if (castype != 0) {
						System.out.println("file.getFileName(): " + file.getName() + ", cast_id: " + castype
								+ ", opid: " + opid + ", upload: " + isupload);
						// save file to desired path
						result = upload(file, castype, opid, isupload, type);

					} else {
						return ResponseEntity.badRequest().body(new MessageResponse("Please select cas type"));
					}
				} else {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));

				}

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	public String upload(MultipartFile file, int casid, int opid, boolean upload, boolean type) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";
			if (type) {
				uploadDir = "/var/www/html/smartcard_allocation";
			} else {
				uploadDir = "/var/www/html/pair_smartcard_details";
			}
			String filepath = uploadDir + "/" + fileName;
			saveFile(uploadDir, fileName, file);
			if (type) {
				result = readSmartcardAllocation(filepath, casid, opid, upload);
			} else {
				result = readunpairSmartcard(filepath, casid, upload);
			}
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public static void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path:" + uploadPath);

		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

			try {
				// must be 9 digit
				String perm = "rwxrwxrwx";// in octal = 777
				Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(perm);

				File filedir = new File(uploadDir);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);

				filedir = new File(uploadDir + "/" + fileName);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
			}

		} catch (IOException ioe) {
			throw new IOException("Could not save file: " + fileName, ioe);
		}
	}

	public String readSmartcardAllocation(String filepath, int castype, int opid, boolean isupload) {
		String result;

		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			ICAS_API icasApi = new ICAS_API();

			// Fetch master details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			// Fetch max count
			int maxcount = smartcardallocationRepository.getMaxCount();
			System.out.println("maxcount:" + maxcount);

			result = processRows(sheet, castype, opid, isupload, icasApi, is, msoid, password, dc);

			// Check count for file data insertion
			int newcount = smartcardallocationRepository.getMaxCount();
			result = newcount > maxcount ? "File is Uploaded Successfully"
					: "File Uploaded Failed data is already Inserted";

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	public String readunpairSmartcard(String filepath, int castype, boolean optype) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsforUnpair(sheet, castype, optype);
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

	private String processRowsforUnpair(Sheet sheet, int castype, boolean optype) {
		String result = "";
		List<String> smartcardList = new ArrayList<>();
		int type = optype ? pt.unpairsmartcard : pt.unpairboxid;
		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);
				DataFormatter dataFormatter = new DataFormatter();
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

				int length = optype ? 0 : getBoxLengthForCasType(castype);// box length
				int smartlength = optype ? getSmartcardLengthForCasType(castype) : 0;// smartcard length

				if (optype && castype == pt.enscurity) {
					smartcard = c.validateSmartcardLength(smartcard);
				}

				if (!smartcard.isEmpty()) {

					if (pairhistoryRepository.getcountByIntendId(smartcard, type) == 0) {

						if (!optype && smartcard.length() == length)// checking for boxid
						{

							smartcardList.add(smartcard);
						}

						else {
							if (smartcard.length() == smartlength) {
								smartcardList.add(smartcard);
							}
						}
					}

				}
				System.out.println("samrtsize:" + smartcardList.size());

			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}
		if (smartcardList.size() > 0) {
			result = insertunpairsmartcard(smartcardList, type);

		} else {
			result = "Already data is inserted";
		}

		System.out.println("procressunpai" + result);
		return result;

	}

	public String insertunpairsmartcard(List<String> smartcardlist, int type) {
		String result = "";
		// fetch max count
		int maxcount = getMaxPairHistoryId();
		for (String s : smartcardlist) {
			PairHistory ph = new PairHistory(s, type, Dateformat.getcurrentdatetime(), is.true_isactive);
			pairhistoryRepository.save(ph);
		}
		// check count for file data insertion
		int newcount = getMaxPairHistoryId();
		result = newcount > maxcount ? "File is Uploaded Successfully"
				: "File Uploaded Failed data is already Inserted";
		System.out.println("insert" + result);
		return result;
	}

	public int getMaxPairHistoryId() {
		Integer maxId = pairhistoryRepository.getMaxId(); // Might return null
		return (maxId != null) ? maxId : 0; // Return 0 or another default value if null
	}

	private String processRows(Sheet sheet, int castype, int opid, boolean isupload, ICAS_API icasApi,
			IsactiveService isactiveService, String msoid, String password, differentcastype dc) {
		String result = "";

		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);

				String smartcard = "";
				String boxId = "";
				String chipId = "";
				String model = "";

				Cell cell = row.getCell(0);
				Cell cell1 = row.getCell(1);
				Cell cell2 = row.getCell(2);
				Cell cell3 = row.getCell(3);
				try {
					if (cell != null) {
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

				try {
					if (cell1 != null) {
						switch (row.getCell(1).getCellType()) {
						case STRING:
							boxId = row.getCell(1).getStringCellValue().trim();
							break;
						case NUMERIC:
							boxId = String.valueOf((long) row.getCell(1).getNumericCellValue());
							break;
						default:
							boxId = "";
							break;
						}
					}

				} catch (Exception e) {
					System.out.println("Exception in read xls data:" + e.getMessage());
				} finally {
				}
				try {
					if (cell2 != null) {
						switch (row.getCell(2).getCellType()) {
						case STRING:
							chipId = row.getCell(2).getStringCellValue().trim();
							break;
						case NUMERIC:
							chipId = String.valueOf((long) row.getCell(2).getNumericCellValue());
							break;
						default:
							chipId = "";
							break;
						}
					}

				} catch (Exception e) {
					System.out.println("Exception in read xls data:" + e.getMessage());
				} finally {
				}

				try {
					if (cell3 != null) {
						switch (row.getCell(3).getCellType()) {
						case STRING:
							model = row.getCell(3).getStringCellValue().trim();
							break;
						case NUMERIC:
							model = String.valueOf((long) row.getCell(3).getNumericCellValue());
							break;
						default:
							model = "";
							break;
						}
					}

				} catch (Exception e) {
					System.out.println("Exception in read xls data:" + e.getMessage());
				} finally {
				}

//				try {
//					chipId = dataFormatter.formatCellValue(row.getCell(2));
//					model = dataFormatter.formatCellValue(row.getCell(3));
//				} catch (Exception e) {
//
//				}
//				

				smartcard = normalizeSmartcard(smartcard);
				boxId = normalizeBoxId(boxId);

				System.out.println("smartcard processrows********:" + smartcard + "boxid**********:" + boxId);
				if (castype == dc.icas) {
					boxId = icasApi.enableStb(smartcard);
				}

				if (castype == dc.ensurity) {
					smartcard = c.validateSmartcardLength(smartcard);
				}

				List<String> smartcardList = new ArrayList<>();
				smartcardList.add(smartcard);

				System.out.println("smartcardlist size:" + smartcardList.size());
				if (validateAndSaveSmartcard(smartcard.trim(), boxId.trim(), chipId.trim(), model.trim(), castype,
						isactiveService)) {
					result = "Success";
					System.out.println("validatesmartcard*********");
					if (opid > 0 && !isupload) {
						result = a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								isactiveService.true_isactive, isactiveService.false_isactive, is.false_isactive,
								is.initial_double_value);
					}

				} else if (validateSmartcard(smartcard, boxId, castype, opid)) {
					System.out.println("eslevalidatesmartcared*********");
					if (opid > 0 && !isupload) {
						result = a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								isactiveService.true_isactive, isactiveService.false_isactive, is.false_isactive,
								is.initial_double_value);
					}

				}

				else {
					result = "Scount or Bcount validation failed for Smartcard";
					System.out.println("Scount or Bcount validation failed for Smartcard: " + smartcard);
				}
			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}

		return result;
	}

	private String normalizeSmartcard(String smartcard) {
		return smartcard.startsWith("0x") || smartcard.startsWith("0X") ? smartcard.substring(2) : smartcard;
	}

	private String normalizeBoxId(String boxId) {
		return boxId != null ? boxId : "";
	}

	private boolean validateAndSaveSmartcard(String smartcard, String boxId, String chipId, String model, int castype,
			IsactiveService isactiveService) {
		System.out.println("validate and save smartcard**********:" + smartcard + "boxid:" + boxId);
		int smartLength = masterRepository.findByCastype(castype).getSmartcardLength();
		int boxLength = masterRepository.findByCastype(castype).getBoxLength();
		int scount = smartcardallocationRepository.getSmartCount(smartcard);
		int bcount = smartcardallocationRepository.getBoxCount(boxId);
		System.out.println("smartcard**********:" + smartcard + "boxid:" + boxId);
		System.out.println("bcount**********:" + bcount + "scount:" + scount + "smartLength:" + smartLength
				+ "boxIdlenghth:" + boxLength);
		System.out.println("smartcardlength:" + smartcard.trim().length() + "boxidlength:" + boxId.length());
		if (scount == 0 && bcount == 0 && smartLength == smartcard.length()) {

			if (!model.isEmpty() && (model.startsWith("c") || model.startsWith("C"))) {
				model = model.substring(1, model.length());
			}
			System.out.println("before insert****************:");
			SmartcardAllocation sa = new SmartcardAllocation(smartcard, boxId, 0, castype, Integer.parseInt(model),
					chipId, Dateformat.getcurrentdatetime(), isactiveService.true_isactive,
					isactiveService.false_isactive, 0L); // retailerid 0
			smartcardallocationRepository.save(sa);

			return sa != null;
		}
		return false;
	}

	public boolean validateSmartcard(String smartcard, String boxId, int castype, int opid) {
		System.out.println("validate smartcard:" + smartcard + "boxId:" + boxId);
		int smartLength = masterRepository.findByCastype(castype).getSmartcardLength();
		int boxLength = masterRepository.findByCastype(castype).getBoxLength();
		int scount = smartcardallocationRepository.getSmartCount(smartcard);
		int bcount = smartcardallocationRepository.getBoxCount(boxId);
		int opcount = operatorRepository.getOpCount(boxId);
		System.out.println("bcount:" + bcount + "opcount:" + opcount);
		if (scount > 0 && bcount > 0 && opcount == 0 && smartLength == smartcard.length()
				&& boxLength == boxId.length()) {
			return true;
		}
		return false;
	}

	public ResponseEntity<?> createnewsmartcardallocation(int castype, int operatorid, String smartcard, String boxid) {
		try {
			int bcount = 0;
			String BOX_ID = "";

			// Determine BOX_ID and bcount based on castype
			if (castype == pt.icastype) {
				BOX_ID = icas_api.enableStb(smartcard);
				if (BOX_ID == null) {
					icas_api.disableStb(smartcard);
					BOX_ID = icas_api.enableStb(smartcard);
				}
				if (BOX_ID != null) {
					if (BOX_ID.contains("All STB failed to enable!")) {
						bcount = -1;
					} else {
						bcount = smartcardallocationRepository.getBoxCount(BOX_ID);
					}
				}
			} else {
				BOX_ID = boxid;
				bcount = smartcardallocationRepository.getBoxCount(BOX_ID);
			}

			int scount = smartcardallocationRepository.getSmartCount(smartcard);

			// Handle existing smartcard and boxid scenarios
			if (bcount == 1 && scount == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard and Box Id already exists"));

			}
			if (bcount == 0 && scount == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard already exists"));

			}
			if (bcount == 1 && scount == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Box Id already exists"));

			}
			if (bcount == -1) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred");
			}

			boolean cardStatus = castype != pt.enscurity
					&& !GetStatusBySmartcardBoxIdCastype(smartcard, BOX_ID, castype);

			if (cardStatus) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Kindly check smartcard and Box Id length"));

			}

			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			// Process allocation if no existing entries and valid card status
			if (scount == 0 && bcount == 0 && !cardStatus) {
				System.out.println("operatorid:" + operatorid);
				String result = a.smartcardallocation(castype, smartcard, BOX_ID, operatorid, msoid, password,
						is.true_isactive, is.true_isactive, is.false_isactive);

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));

				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Kindly check smartcard and Box Id"));

			}
		} catch (Exception e) {
			// Log the exception for further diagnosis
			e.printStackTrace(); // Ideally use a logging framework
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("An unexpected error occurred: " + e.getMessage());
		}
	}

	public boolean GetStatusBySmartcardBoxIdCastype(String smartcard, String boxid, int castype) {
		boolean flag = false;
		try {
			System.out.println("smartcard: " + smartcard + " boxid: " + boxid + " castype: " + castype);
			differentcastype dc = new differentcastype();
			if (smartcard.length() == 20 && boxid.length() == 12 && castype == dc.rcas) {
				flag = true;
			} else if (smartcard.length() == 16 && boxid.length() == 14 && castype == dc.abvcas) {
				flag = true;
			} else if (castype == dc.gocas) {
				flag = true;
			} else if (castype == dc.telecas) {
				flag = true;
			} else if (castype == dc.abvcas) {
				flag = true;
			} else if (castype == dc.kvcas) {
				flag = true;
			} else if (castype == dc.icas && smartcard.length() == 14) {
				flag = true;
			} else if (castype == dc.ensurity && smartcard.length() == 8 && boxid.length() == 16) {
				flag = true;
			} else if (castype == dc.fcas && smartcard.length() == 20 && boxid.length() == 12) {
				flag = true;
			}

		} catch (Exception e) {
			flag = false;
			System.out.println("Exception in smartcard allocation impl:" + e.getMessage());
		}
		return flag;
	}

	public ResponseEntity<?> getallocatedSmartcardSearchDetails(String searchid, int opid, String role) {
		List<SmartcardAllocation> list = new ArrayList<>();
		try {
			boolean isreception = false;
			// Determine if the current role is reception or customer service
			if (role.equals(pt.reception) || role.equals(pt.cusservice)) {
				isreception = true;
			}
			// check condition based on search value
			if (searchid.length() <= 0 && opid <= 0) {
				return ResponseEntity.badRequest()
						.body(new MessageResponse("Please enter Smartcard or Select Operator"));

			} else {
				String searchname = "";
				if (searchid.length() <= 0) {
					searchname = "null";
				} else {
					searchname = searchid;
				}
				// perform operation based on condition
				if (opid > 0 && (searchname.length() > 0 && !searchname.contains("null"))) {
					if (isreception) {
						System.out.println("listsize1");
						list = smartcardallocationRepository.getsearchdetailsReception("%" + searchname + "%", opid,
								pt.fcastype);
					} else {
						System.out.println("listsize2" + "searchname:" + searchname + "opid:" + opid);

						list = smartcardallocationRepository.getsearchdetailsAll("%" + searchname + "%", opid);
					}
					System.out.println("listsize" + list.size());

				} else {
					if (isreception) {

						if (opid > 0) {
							list = smartcardallocationRepository.getAllocatedListReceptionByOpid(opid);
						} else {
							list = smartcardallocationRepository
									.getAllocatedListReceptionBySearchname("%" + searchname + "%");
						}

//						list = smartcardallocationRepository.getsearchdetailsAllReception("%" + searchname + "%", opid,
//								pt.fcastype);

					} else {

						if (opid > 0) {
							list = smartcardallocationRepository.getAllocatedListAllByOpid(opid);
						} else {
							list = smartcardallocationRepository
									.getAllocatedListAllBySearchname("%" + searchname + "%");
						}
//						list = smartcardallocationRepository.getsearchdetailsAlls("%" + searchname + "%", opid);
					}

				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.NO_CONTENT);
		}

	}

	public ResponseEntity<?> getDeallocatedSmartcardList(String role) {
		List<SmartcardAllocation> list = new ArrayList<>();
		try {
			boolean isreception = false;
			// Determine if the current role is reception
			if (role.equalsIgnoreCase(pt.reception)) {
				isreception = true;
			}
			// perform operation based on role
			if (isreception) {
				list = smartcardallocationRepository.getDeAllocatedSmartcardlistReception(pt.fcastype);
			} else {
				list = smartcardallocationRepository.getDeAllocatedSmartcardlistAll();
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.NO_CONTENT);
		}

	}

	public ResponseEntity<?> deleteDeallocatedSmartcard(int id) {
		String result = "";
		try {
			System.out.println("id:" + id);

			SmartcardAllocation sm = smartcardallocationRepository.getbyId(id);
			if (sm == null) {

				return ResponseEntity.badRequest().body(new MessageResponse("Given Smartcard is not available"));

			}
			int bcount = subscriberaccountsRepository.getcountByBoxid(sm.getBoxid());
			int scount = subscriberaccountsRepository.getcountBySmartcard(sm.getSmartcard());
			System.out.println("bcount:" + bcount + "scount:" + scount);
			if (scount > 0 || bcount > 0) {

				return ResponseEntity.badRequest()
						.body(new MessageResponse("Smartcard and Box Id already Allocated to subscriber"));

			}
			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			result = a.smartcard_allocation_delete(sm.getSmartcard(), sm.getBoxid(), sm.getCastype(), msoid, password);
			System.out.println("result:" + result);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));

		}
	}

	public ResponseEntity<?> smartcarddeallocation(List<Integer> id) {
		List<MessageResponse> responses = new ArrayList<>();
		boolean allSuccess = true;
		try {

			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			if (!id.isEmpty()) {

				for (int i = 0; i < id.size(); i++) {
					SmartcardAllocation sm = smartcardallocationRepository.getbyId(id.get(i));
					if (sm != null) {
						String result = a.smartcard_deallocation(sm.getSmartcard(), sm.getBoxid(), sm.getCastype(),
								msoid, password);
						if (result.contains("Success")) {
							responses.add(new MessageResponse("Smartcard ID " + id + " deallocated successfully."));
						} else {
							responses.add(
									new MessageResponse("Smartcard ID " + id + " failed to deallocate: " + result));
							allSuccess = false;
						}

					} else {
						responses.add(new MessageResponse("Smartcard ID " + id + " is not available."));
						allSuccess = false;
					}
				}

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select atleas one smartcard"));
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));

		}
		if (allSuccess) {
			return ResponseEntity.ok(responses);
		} else {
			return ResponseEntity.badRequest().body(responses);
		}

	}

	public ResponseEntity<?> getsmartcardreallocationlist(String role) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {

			boolean isreception = false;
			IsactiveService is = new IsactiveService();
			ProductTypeService pt = new ProductTypeService();
			boolean isemi = msomasterRepository.checkEmi();
			Map<String, Integer> operatorid = new HashMap<>();
			Map<String, Integer> castype_list = new HashMap<>();
			Map<String, Object> map = new HashMap<>();
			List<SmartcardAllocation> smartcard_reallocation_operator = new ArrayList<>();

			// Determine if the current role is reception or customer service
			if (role.equals(pt.reception) || role.equals(pt.cusservice)) {
				isreception = true;
			}
			// Fetch operators based on role
			for (OperatornameDTO o : (isreception ? operatorRepository.findByIsactive(pt.active)
					: operatorRepository.getAllOpListByIsactive())) {
				operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}
			// Fetch all active case types
			for (CasMaster cas : casmasterRepository.getallByIsactiveIcas()) {
				castype_list.put(cas.getCasname(), cas.getId());
			}

			smartcard_reallocation_operator = smartcardallocationRepository.getReallocationsmartcardlist();
			map.put("isreception", isreception);
			map.put("castype", castype_list);
			map.put("operatorid", operatorid);
			map.put("reallocatedsmartcard", smartcard_reallocation_operator);
			map.put("count", smartcard_reallocation_operator.size());
			map.put("isemi", isemi);
			list.add(map);
		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));

		}
		if (list.size() > 0) {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> smartcardReallocation(List<String> smartcard, int operatorid, boolean isemi,
			double totalamount) {
		String result = "";
		try {

			List<String> smartcardlist = new ArrayList<>();

			System.out.println("soperator:id:" + operatorid);
			if (!smartcard.isEmpty()) {
				for (String s : smartcard) {
					smartcardlist.add(s);
				}
				// Fetch MSO details
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();
				result = a.operatorSmartcardAllocation(smartcardlist, operatorid, msoid, password, is.true_isactive,
						is.false_isactive, isemi, totalamount);
			} else {
				return ResponseEntity.badRequest().body("Please select atlease one smartcard for Reallocation");
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));

		}
		if (result.contains("Success")) {

			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getsmartcardallocsubscriberlist() {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			Map<String, Integer> operatorid = new LinkedHashMap<>();
			List<SmartcardAllocation> sublist = new ArrayList<>();
			Map<String, Object> map = new HashMap<>();
			for (Operator o : operatorRepository.getAll()) {
				operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}

			map.put("operatorid", operatorid);
			map.put("sublist", sublist);
			map.put("count", sublist.size());
			list.add(map);

		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getOperatorwiseSublist(int opid) {
		List<SmartcardAllocation> list = new ArrayList<>();
		try {
			if (opid != 0) {
				list = smartcardallocationRepository.getOperatorwiseSublist(opid);
			}

		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getsubscriberlist(int opid) {

		List<Map<String, Integer>> list = new ArrayList<>();
		try {
			Map<String, Integer> subid = new HashMap<>();

			for (SubscriberMst s : subscribermstRepository.getSublistByOperatorid(opid)) {
				subid.put(s.getCustomername(), s.getId());
			}

			list.add(subid);

		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<Map<String, Integer>>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<Map<String, Integer>>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> allocateSmartcardtoSubcriber(int subid, List<Integer> id, int opid) {
		String result = "";
		try {

			if (!id.isEmpty() && subid != 0 && opid != 0) {
				// Fetch MSO details
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();

				for (int i = 0; i < id.size(); i++) {
					SmartcardAllocation sm = smartcardallocationRepository.getbyId(id.get(i));
					SubscriberMst subscriber = subscribermstRepository.getSubById(subid);
					result = a.insert_smartcard(sm.getSmartcard(), sm.getBoxid(), opid, subid, is.true_isactive,
							is.false_isactive, msoid, password, subscriber, is.pin, is.false_isactive);

				}

			} else {
				return ResponseEntity.badRequest().body("Please select atlease one smartcard");
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getAllsmartcardForSetDefectivesmartcard() {
		List<SmartcardAllocation> list = new ArrayList<>();
		try {
			list = smartcardallocationRepository.getAllSmartcardList();

		} catch (Exception e) {
			System.out.print(e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Internal server error: " + e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<SmartcardAllocation>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> setdefectivesmartcard(List<Integer> id, String remarks) {
		String result = "";
		try {
			if (!id.isEmpty()) {
				// Fetch MSO details
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();

				for (int i = 0; i < id.size(); i++) {

					SmartcardAllocation sm = smartcardallocationRepository.getbyId(id.get(i));
					Master m = masterRepository.findByCastype(sm.getCastype());
					result = a.updatesmartcard_defective(sm.getSmartcard(), sm.getBoxid(), remarks, m.getGroupId(),
							msoid, password, is.true_isactive, is.false_isactive, is.true_isactive, sm.getOperatorid());
					System.out.println("result****" + result);
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check you input"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(result));
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> replacesmartcard(int id, String smartcard, String boxid) {
		String result = "";
		try {

			SmartcardAllocation sall = smartcardallocationRepository.getbyId(id);// getting old smartcard and box id
																					// details

			String oldsmartcard = sall.getSmartcard();
			String oldboxid = sall.getBoxid();
			int operatorid = sall.getOperatorid();

			int scount = smartcardallocationRepository.getcountbysmartcard_boxid_operatorid_isallocated(smartcard,
					boxid, operatorid);

			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			if (scount == 1) {

				SubscriberAccounts sct = subscriberaccountsRepository.getBySmartcard(oldsmartcard);

				if (sct != null) {
					SubscriberMst scts = subscribermstRepository.getSubById(sct.getSubid());

					System.out.println("call api replacement");

					result = a.replace_defective_smartcard(smartcard, boxid, oldsmartcard, oldboxid, operatorid,
							is.true_isallocated, is.false_deallocated, msoid, password, scts, is.pin, is.isblock,
							is.true_isactive, is.true_isrecurring);
					if (result.contains("Success")) {
						System.out.println("result success");
						if (smartcardallocationRepository.updateIsAllocation(smartcard, boxid, sct.getSubid(),
								is.true_isactive, is.false_isdefective) > 0) {
							smartcardallocationRepository.updateSmartAllocDefectiveStatus(oldsmartcard, oldboxid, 0);

							repairsmartcardRepository.update_defective_smartcard(smartcard, boxid, oldsmartcard,
									oldboxid);

						}

					}
				} else {
					// need to write code
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard and Box id Not allocated to Operator"));
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(result));
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> uploadUnpairSmartCard(MultipartFile file, boolean optype, int castype) {
		String result = "";
		try {
			int opid = is.initial_integer_value;
			ResponseEntity<?> responseEntity = uploadsmartcardallocation(opid, castype, optype, file,
					is.false_isactive);// this method is used for anther so used as type value as boolean
			ResponseEntity<MessageResponse> specificResponse = (ResponseEntity<MessageResponse>) responseEntity; // convert
																													// message
																													// response<?>
																													// to
																													// specific
																													// type
			// System.out.println("specificResponse"+specificResponse);
//			HttpStatusCode statusCode = specificResponse.getStatusCode();
//			MessageResponse body = specificResponse.getBody();
			HttpStatus statusCode = specificResponse.getStatusCode(); // Use HttpStatus here
			MessageResponse body = specificResponse.getBody();
			System.out.println("mesage" + body.getMessage());
			if (statusCode.is2xxSuccessful()) {

				return ResponseEntity.ok(new MessageResponse("file uploaded Successfully"));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body.getMessage());
			}
		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(result));
		}

	}

	public ResponseEntity<?> unpairSmartCard(String smartcard, int castype) {
		try {
			// Validate input parameters
			if (smartcard == null || smartcard.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard number is required"));
			}

			// Determine the expected length of the smartcard based on castype
			int smartcardLength = getSmartcardLengthForCasType(castype);
			if (smartcardLength == -1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid castype provided"));
			}

			// Check if the length of the provided smartcard matches the expected length
			if (smartcard.length() == smartcardLength) {
				// Adjust the smartcard number for specific casetype if needed
				smartcard = adjustSmartcardForCasType(smartcard, castype);

				// Check if the smartcard exists in the history
				if (pairhistoryRepository.getcountByIntendId(smartcard, pt.unpairsmartcard) == 0) {
					// Save the smartcard as unpaired
					PairHistory ph = new PairHistory(smartcard, pt.unpairsmartcard, Dateformat.getcurrentdatetime(),
							is.true_isactive);
					pairhistoryRepository.save(ph);
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Smartcard added successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Smartcard already exists"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Smartcard length is incorrect"));
			}
		} catch (Exception e) {
			// Log and return the exception message
			System.err.println("Exception: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	// Helper method to get the expected smartcard length for a given castype
	private int getSmartcardLengthForCasType(int castype) {
		if (castype == dc.abvcas || castype == dc.gocas) {
			return c.getmaster(castype).getSmartcardLength();
		}
		return -1; // Invalid castype
	}

	// Helper method to adjust the smartcard number based on its type
	private String adjustSmartcardForCasType(String smartcard, int castype) {
		if (castype == dc.ensurity && smartcard.length() == 16) {
			String WithoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
			System.out.println("last digit  " + WithoutLastDigit);
			smartcard = WithoutLastDigit.substring(7, WithoutLastDigit.length());// Adjust based on specific rules
			return smartcard;
		}
		return smartcard;
	}

	public ResponseEntity<?> unpairBoxId(String box_id, int castype) {
		try {
			// Validate input parameters
			if (box_id == null || box_id.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Box ID is required"));
			}

			// Determine the expected length of the box ID based on the castype
			int expectedLength = getBoxLengthForCasType(castype);
			if (expectedLength == -1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Invalid castype provided"));
			}

			// Check if the length of the provided box ID matches the expected length
			if (box_id.length() == expectedLength) {
				// Check if the box ID exists in the history
				if (pairhistoryRepository.getcountByIntendId(box_id, pt.unpairboxid) == 0) {
					// Save the box ID as unpaired
					PairHistory ph = new PairHistory(box_id, pt.unpairboxid, Dateformat.getCurrentDatetime(),
							is.true_isactive);
					pairhistoryRepository.save(ph);
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Box ID Added successfully"));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Box ID already exists"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Box ID length is incorrect"));
			}
		} catch (Exception e) {
			// Log and return the exception message
			System.err.println("Exception: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
	}

	// Helper method to get the expected box ID length for a given castype
	private int getBoxLengthForCasType(int castype) {
		if (castype == dc.abvcas || castype == dc.gocas || castype == dc.ensurity) {
			return c.getmaster(castype).getBoxLength();
		}
		return -1; // Invalid castype
	}

	public ResponseEntity<?> getcasListforUnpair() {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			Map<String, Integer> castype_list = new HashMap<>();
			Map<String, Object> map = new HashMap<>();

			for (CasMaster cas : casmasterRepository.getallCasForUnpair()) {
				castype_list.put(cas.getCasname(), cas.getId());
			}
			map.put("castype", castype_list);
			list.add(map);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getAllocationMsoSmartcardListByCastype(int castype) {
		List<String> smartcardlist = new ArrayList<>();
		try {
			smartcardlist = smartcardallocationRepository.getAllocationSmartcardByCastype(castype);

			if (smartcardlist.size() > 0) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(smartcardlist);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("An error occurred: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> cartonBoxUpload(MultipartFile file) {
		String result = "";
		try {
			System.out.println("sq");

			String path = "";
			if (file != null) {

				path = "/var/www/html/cottonbox_allocate";

				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				System.out.println("contenttype:*************" + file.getContentType());
				System.out.println("contenttype:*************" + file.getOriginalFilename());
				// validate file type
				if (file.getOriginalFilename().endsWith(".xlsx") || file.getOriginalFilename().endsWith(".xls")
						|| file.getOriginalFilename().endsWith(".csv")) {

					System.out.println("file.getFileName(): " + file.getName());
					// save file to desired path

					result = uploadCartonBox(file);// upload method is used for another
													// operation so pass opid is 0 and
													// upload false

				} else {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));

				}

			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	public String uploadCartonBox(MultipartFile file) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";

			uploadDir = "/var/www/html/cottonbox_allocate";

			String filepath = uploadDir + "/" + fileName;
			saveFile(uploadDir, fileName, file);

			result = readCartonBox(filepath);

			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public String readCartonBox(String filepath) {
		String result;

		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			ICAS_API icasApi = new ICAS_API();

			// Fetch master details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			// Fetch max count
			int maxcount = smartcardallocationRepository.getMaxCount();
			System.out.println("maxcount:" + maxcount);

			result = processCartonBoxRows(sheet, icasApi, is, msoid, password, dc);

		} catch (IOException e) {
			result = "IO Exception: " + e.getMessage();
			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {
			result = "Exception: " + e.getMessage();
			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private String processCartonBoxRows(Sheet sheet, ICAS_API icasApi, IsactiveService isactiveService, String msoid,
			String password, differentcastype dc) {
		String result = "";
		List<String> smartcardList = new ArrayList<>();
		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);

				String cartonbox = "";
				String box_id = "";
				try {
					Cell cell = row.getCell(0);
					if (cell != null) {
						switch (row.getCell(0).getCellType()) {
						case STRING:
							box_id = row.getCell(0).getStringCellValue().trim();
							break;
						case NUMERIC:
							box_id = String.valueOf((long) row.getCell(0).getNumericCellValue());
							break;
						default:
							box_id = "";
							break;
						}
					}

					Cell cell1 = row.getCell(1);
					if (cell1 != null) {
						switch (row.getCell(1).getCellType()) {
						case STRING:
							cartonbox = row.getCell(1).getStringCellValue().trim();
							break;
						case NUMERIC:
							cartonbox = String.valueOf((long) row.getCell(1).getNumericCellValue());
							break;
						default:
							cartonbox = "";
							break;
						}
					}
				} catch (Exception e) {
					System.out.println("Exception e" + e.getMessage());
				}

				System.out.println("boxid:" + box_id + "cottonbox:" + cartonbox);
				String smartcard = smartcardallocationRepository.getSmartcardByBoxid(box_id);
				smartcardList.add(smartcard);

				int count = smartcardallocationRepository.getCountByCottonBox(smartcard);
				System.out.println("count:" + count);
				if (count == 1) {
					if (smartcardallocationRepository.updateCottonbox(smartcard, cartonbox) > 0) {
						result = "Cartonbox Uploaded Successfully";
					}

				} else {
					result = "Cartonbox Already updated";

				}

				System.out.println("smartcardlist size:" + smartcardList.size());

			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}

		return result;
	}

	@Override
	public ResponseEntity<?> getCottonBoxList(String model, String role, String username) {
		List<Map<String, String>> responsemap = new ArrayList<>();
		try {
			boolean isoperator = role.equals(is.operator);
			int opid = 0;
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op != null) {
					opid = op.getOperatorid();
				}
			}
			List<String> cartonlist = new ArrayList<>();
			if (model.equalsIgnoreCase("0") && opid != 0) {

				cartonlist = smartcardallocationRepository.getCottonbox(opid);// operatorid 0 inventory
			} else {
				cartonlist = smartcardallocationRepository.getCottonbox(model, opid);// operatorid 0 inventory
			}

			if (cartonlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			for (String s : cartonlist) {
				Map<String, String> map = new LinkedHashMap<>();
				map.put("cartonbox", s);
				responsemap.add(map);
			}
			return ResponseEntity.ok(responsemap);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));

		}

	}

//	public ResponseEntity<?> getCartonBoxDetails(String model, List<String> cartonbox, String role, String username) {
//		List<SmartcardAllocation> cartonlist = new ArrayList<>();
//		try {
//			String value = "";
//			boolean isoperator = role.equals(is.operator);
//			if (!cartonbox.isEmpty() && !cartonbox.equals("undefined")) {
//				for (String s : cartonbox) {
//					value += s + ",";
//				}
//				value = value.endsWith(",") ? value.substring(0, value.length() - 1) : value;
//
//				value = value != null ? value : "0";
//			}
//			if (isoperator) {
//				Operator op = operatorRepository.getOperatorByUserid(username);
//				int operatorid = op != null ? op.getOperatorid() : 0;
//
//				if ((cartonbox.isEmpty() || cartonbox.equals("undefined")) && model.equals("0")) {
//					cartonlist = smartcardallocationRepository.getOperatorCartonBoxDetails(operatorid);
//				} else if ((cartonbox.isEmpty() || cartonbox.equals("undefined")) && !model.equals("0")) {
//
//					cartonlist = smartcardallocationRepository.getCartonBoxDetailsByModel(model,operatorid);
//
//				} else if(!cartonbox.isEmpty() && !cartonbox.equals("undefined") && !model.equals("0")) {
//
//					cartonlist = smartcardallocationRepository.getOpCartonBoxDetails(model, value, operatorid);
//				}
//
//			} else {
//				cartonlist = smartcardallocationRepository.getCartonBoxDetails(model, value);
//			}
//			if (cartonlist.isEmpty()) {
//				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
//			}
//			return ResponseEntity.ok(cartonlist);
//
//		} catch (Exception e) {
//			System.out.println("Exception:" + e.getMessage());
//			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
//		}
//	}
	@Override
	public ResponseEntity<?> getCartonBoxDetails(String model, List<String> cartonbox, String role, String username) {
		List<SmartcardAllocation> cartonlist = new ArrayList<>();

		try {
			System.out.println("model***************:" + model + "cartonbox:" + cartonbox);
			boolean isOperator = is.operator.equalsIgnoreCase(role);

			String value = (cartonbox != null && !cartonbox.isEmpty() && !cartonbox.contains("undefined"))
					? String.join(",", cartonbox)
					: "0";

			if (isOperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.badRequest().body(new MessageResponse("Invalid operator username"));
				}

				int operatorId = op.getOperatorid();

				boolean hasValidCartonBox = value != null && !value.equals("0");
				boolean hasValidModel = model != null && !model.equals("0");
				System.out.println("havalidcartonbox:" + hasValidCartonBox + "hasvalidmodel:" + hasValidModel);

				if (!hasValidCartonBox && !hasValidModel) {
					List<Integer> oplist=c.getOperatorListByDistributor(operatorId);
					cartonlist = smartcardallocationRepository.getOperatorCartonBoxDetails(oplist);
				} else if (!hasValidCartonBox && hasValidModel) {
					cartonlist = smartcardallocationRepository.getCartonBoxDetailsByModel(model, operatorId);
					System.out.println("cartonlist.size:" + cartonlist.size());
				} else if (hasValidCartonBox && hasValidModel) {
					cartonlist = smartcardallocationRepository.getOpCartonBoxDetails(model, value, operatorId);
					System.out.println("cartonlist.size:" + cartonlist.size());
				}

			} else {
				cartonlist = smartcardallocationRepository.getCartonBoxDetails(model, value);
			}
			System.out.println("cartonlist.size:" + cartonlist.size());
			if (cartonlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}

			return ResponseEntity.ok(cartonlist);

		} catch (Exception e) {
			// log.error("Error getting carton box details", e);
			return ResponseEntity.badRequest().body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> UploadCartonBox(boolean isEmi, double dueamount, int operatorid, int type,
			String subscribername, int areaid, int streetid, int packageid, int days, List<String> smartcardlist,
			String role, String username, int plantype, String plan, HttpServletRequest httprequest) {
		String result = "";
		try {

			boolean isinventory = role.equals(pt.inventory);
			boolean isoperator = role.equalsIgnoreCase(is.operator);
			boolean isdistributor = false;
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Operator Not Found"));
				}
				isdistributor = op.isIsdistributor();
			}
			List<SubscriberMst> subcriber_list = new ArrayList<>();
			int street_id = 0;
			if (smartcardlist.isEmpty()) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please select atleast one smartcard"));
			}
			if (type == 1 && isinventory) {
				if (operatorid == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
				}
			}

			if ((type == 2 && isinventory) || (type == 2 && !isinventory)) {
				if (operatorid == 0 || areaid == 0 || streetid == 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Please select operatorid,area and street"));
				}
			}
			if (type == 3 && isinventory) {
				if (operatorid == 0 || areaid == 0 || streetid == 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Please select operatorid,area and street"));
				}
				if (packageid == 0 || days == 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Please select package and Enter value for days"));
				}
			}

			if (type == 3 && !isinventory) {
				if (operatorid == 0 || areaid == 0 || streetid == 0) {
					return ResponseEntity.badRequest()
							.body(new MessageResponse("Please select operatorid,area and street"));
				}
				if (packageid == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select package"));
				}

				if (plantype == 0) {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select plantype"));
				}
				if (plan == null || plan.equals("undefined")) {
					return ResponseEntity.badRequest().body(new MessageResponse("Please select plan"));
				}

			}

			int useragent = c.getUseragentByRole(role);
			String opname = c.getoperatorname(operatorid);
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String pswd = mm.getMsoMasterPassword();

			for (String s : smartcardlist) {
				String smartcard = s;
				List<String> slist = new ArrayList<>();
				slist.add(smartcard);
				SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);
				int subscriberid = sl != null ? sl.getSubid() : 0;
				//
				if (type == 1 && isdistributor) {

					if (isdistributor) {

						if (operatorid == sl.getOperatorid()) {
							result = "Success";
						} else {

							result = a.smartcard_deallocation(smartcard, sl.getBoxid(), sl.getCastype(), msoid, pswd);
							if (result.contains("Success")) {
								System.out.println("reallocation");
								List<String> smartlist = new ArrayList<>();
								smartlist.add(smartcard);
								result = a.operatorSmartcardAllocation(smartlist, operatorid, isEmi, dueamount, msoid,
										pswd, opname, is.true_isactive, is.false_isactive);

								SubscriberMst sub = subscribermstRepository.getSubscriberById(subscriberid);

								int aid = sub != null ? sub.getAreaid() : 0;
								int sid = sub != null ? sub.getStreetid() : 0;
								int subid = sub != null ? sub.getId() : 0;

								c.insertOperatorUpdateHistory(smartcard, sl.getOperatorid(), operatorid, subscriberid,
										areaid, streetid, subid, username, aid, sid);

							}
						}
					}

				}

				//

				if (type == 1 || type == 2 || type == 3) {
					System.out.println("testing:" + smartcardlist.size());
					result = a.operatorSmartcardAllocation(slist, operatorid, isEmi, dueamount, msoid, pswd, opname,
							is.true_isactive, is.false_isactive);

				}

				if (result.contains("Success")) {

					if (type == 2 || type == 3) {

						if (street_id == 0) {
							street_id = streetmstRepository.getStreetIdByAreaid(areaid);

						}

						String areaname = areamstRepository.getAreaById(areaid).getName();

						String streetname = streetmstRepository.getStreetById(street_id).getName();

						String casformid = c.generateCasformid();
						String l_name = "";
						String Father_name = "";
						String date_of_birth = "1998-03-09";
						String address_proof_no = "";
						String mobileno = c.generateMobileNo();
//					String mailid = "nomail@gmail.com";
						String mailid = c.generateemail(subscribername, is.lastname, "gmail.com");
						int address_proof_type = 0;
						try {

							if (address_proof_no.length() == 12) {
								address_proof_type = 5;
							} else {
								address_proof_type = 2;
								address_proof_no = "0";
							}
						} catch (Exception e) {
							address_proof_type = 2;
							address_proof_no = "0";
						} finally {

						}
						SubscriberMst object = new SubscriberMst();
						String box_id = smartcardallocationRepository.getSmartcardAllocation(smartcard).getBoxid();

						object.setCasformid(casformid);
						object.setCustomername(subscribername);
						object.setCustomernamelast(l_name);
						object.setFathername(Father_name);
						object.setDateofbirth(date_of_birth);
						object.setAreaid(areaid);
						object.setStreetid(street_id);
						object.setOperatorid(operatorid);
						object.setAddress(areaname);
						object.setMobileno(mobileno);
						object.setIdprooftypeid(6);
						object.setIdproof(is.initial_value);
						object.setAddressprooftypeid(address_proof_type);
						object.setAddressproof(address_proof_no);
						object.setInstalladdress(areaname);
						object.setLandlineno(mobileno);
						object.setEmail(mailid);
						object.setAreaname(areaname);
						object.setStreetname(streetname);
						object.setIslock(is.true_isactive);

						object.setSmartcard(smartcard);
						object.setBoxid(box_id);
						object.setFormsubmissiondate(Dateformat.getcurrentdatetime());
						object.setEmployeeid(is.initial_integer_value);

						int subsid = subscribermstRepository.getMaxSubId() + 1;
						System.out.println("subid:" + subsid);
						String userid = String.valueOf(operatorid).concat(String.valueOf(subsid));
						String password = generatePassword();
						object.setUsername(userid);
						object.setPassword(password);
						subcriber_list.add(object);

						//
						if (isdistributor) {
							if (operatorid == sl.getOperatorid()) {
								result = "Success";
							} else {
								String into = "cardonly";

								result = a.smartcard_deallocation(smartcard, sl.getBoxid(), sl.getCastype(), msoid,
										pswd);
								if (result.contains("Success")) {
									System.out.println("reallocation");
									List<String> smartlist = new ArrayList<>();
									smartlist.add(smartcard);
									result = a.operatorSmartcardAllocation(smartlist, operatorid, isEmi, dueamount,
											msoid, pswd, opname, is.true_isactive, is.false_isactive);

									SubscriberMst sub = subscribermstRepository.getSubscriberById(subscriberid);
									int aid = sub != null ? sub.getAreaid() : 0;
									int sid = sub != null ? sub.getStreetid() : 0;
									int subid = sub != null ? sub.getId() : 0;

									c.insertOperatorUpdateHistory(smartcard, sl.getOperatorid(), operatorid, subid,
											areaid, streetid, subscriberid, username, aid, sid);

								}
							}
						} else {
							result = "Success";
						}

						//

						System.out.println("subscriberlist are ---------" + subcriber_list.size());

//					for (SubscriberMst sub : subcriber_list) {
						if (result.contains("Success")) {
							System.out.println("testtype2:");

							HybridCheckResult rt = c.checkhybridConfirmation(object.getUsername(), object.getMobileno(),
									mm, role, 0l,false);

							boolean hybridcheck = false;

							if (rt.hasError()) {
								// Handle error response
								ResponseEntity<?> error = rt.getErrorResponse();
								System.out.println("Hybrid check failed with status: " + error.getStatusCode());
								System.out.println("Error body: " + error.getBody());
								// You can return this error if in a controller, or log/report it
							} else {
								// Handle success (true/false)
								if (rt.getSuccess()) {
									hybridcheck = true;
									System.out.println("Hybrid check passed");
								} else {
									System.out.println("Hybrid check failed (but not due to HTTP error)");
								}
							}

							System.out.println("hybridcheck:" + hybridcheck);
							if (hybridcheck) {
								if (subscribermstRepository.save(object) != null) {// <-------- SUBSCRIBER INSERT

									if (mm.isIshybridmso()) {
										SubscriberMst sub = c.getSubscriberMstDetailsbySubId(subsid);
										Long hybridid = c.createhybriduserAndUpdatehybridid(sub, role, username);
										System.out.println("hybridid:" + hybridid);
										subscribermstRepository.updatSubHybridid(hybridid, sub.getId());
									}

									subscribermstRepository.updateUsernamePassword(userid, password, subsid);
									// insert into user table
									User u = new User();
									u.setUsername(userid);
									u.setPassword(passwordEncoder.encode(password));
									u.setEmail(mailid);
									u.setCreateddate(Dateformat.getcurrentdatetime());
									u.setIsactive(is.true_isactive);
									u.setCreatedby(username);
									userRepository.save(u);

									Long maxid = userRepository.getMaxUserId();
									int roleid = roleRepository.getRoleidByRoleName(namecheck.rolename5);

									UserRole ur = new UserRole();
									ur.setUser_id(maxid);
									ur.setRole_id(roleid);
									userroleRepository.save(ur);

									if (c.checkisallocatedtosub(smartcard, operatorid)) {
										result = a.insert_smartcardwithRetId(smartcard, box_id, operatorid, subsid,
												is.initial_integer_value, is.true_isactive, is.false_isactive, msoid,
												pswd);
										System.out.println(smartcard + " - Smartcard inserted ::: " + result);
									}

								}

							}

						}

						subcriber_list = new ArrayList<>();
					}

					String remarks = "";
					if (isinventory) {
						remarks = "Firsttime Activation @Inventory";
					} else if (isdistributor) {
						remarks = "Firsttime Activation @Distributor";
					} else {
						remarks = "Firsttime Activation@op";
					}

					if (result.contains("Success")) {
						if (type == 3) {
							String bulremarks = "";
							int castype = c.getSubscriberAccount(smartcard).getCastype();
							System.out.println("packageid:" + packageid + "smartcard");
							int new_package_id = c.getpackagemasterByCastypeTypeOrderId(packageid, castype, pt.basetype)
									.getId();
							System.out.println("new_package_id:" + new_package_id);

							if (c.checkSmartcardStatus(smartcard)) {
								double amount = 0;
								SubscriberInfo subinfo = new SubscriberInfo();

								int retailerid = is.initial_integer_value;
								if (isinventory) {
									amount = c.getPerDayCustomerAmountByDays(String.valueOf(new_package_id), days);
									plantype = is.repeatfor;// 5 is planttype for inventory
									plan = String.valueOf(days);
									subinfo = pm.getSubscriberInfoFirsttimeActivation(smartcard, role, retailerid,
											is.reportformat, httprequest.getRemoteAddr(), remarks, is.repeatfor,
											String.valueOf(days), new_package_id);// type 1 for
																					// activation(is.reportformat),is.repeatfor
																					// 5 is for plantype for amount
																					// calculation
									bulremarks = is.invremarks;
								} else {
									System.out.println("plantype:" + plantype);

									System.out.println("plan");
									AmountCalculationByPlan amounc = c.getAmountCalculationByPlan(plantype,
											String.valueOf(new_package_id), plan, is.msoid, "", smartcard);// type is
																											// not used
																											// so put 1

									amount = amounc.getAmount();

									subinfo = pm.firsttimeactivation(smartcard, new_package_id, amounc.getAmount(),
											useragent, retailerid, is.msoid, amounc.getViewabledays(),
											amounc.getDayperview(), httprequest.getRemoteAddr(), remarks,
											new ArrayList<>(), plantype, plan);// packlist is empty because first time
																				// activation based on packageid//type
																				// is 1
																				// is.msoid
									bulremarks = is.opremarks;
								}
								System.out.println("first time activation amount ==" + amount);

								System.out.println("subinfo:" + subinfo);
								boolean checkbal = c.checkUseragentBalance(useragent, smartcard,
										String.valueOf(new_package_id), retailerid, subinfo);
								System.out.println("checkbal" + checkbal);
								SubscriptionActivation sub = new SubscriptionActivation();

								sub.setBilltype(is.reportformat);// bill type 1 fully paid
								sub.setPaidamt(dueamount);
								sub.setDueamt(dueamount);
								sub.setPackageid(new_package_id);
								sub.setPlan(plan);
								sub.setPlantype(plantype);
								sub.setSmartcard(smartcard);
								sub.setRole(role);
								sub.setUsername(username);
								sub.setType(is.reportformat);// type 1 for activation
								sub.setUseragentremarks(remarks);
								sub.setRetailerid(retailerid);
								sub.setIscollected(is.true_isactive);
								sub.setComments(is.comment);

								List<SubscriptionActivation> list = Collections.singletonList(sub);

								Map<String, String> resultMap = checkbal
										? casapi.FirsttimeActivation(list, httprequest.getRemoteAddr())
										: Collections.singletonMap(smartcard, "Please Recharge");
								String finalResult = resultMap.getOrDefault(smartcard, "UNKNOWN ERROR");
								System.out.println("Activation: " + result + "finalresult:" + finalResult);
								if (finalResult.contains("Success")) {
									result = "BOX IS ACTIVATED SUCCESSFULLY";
								} else {
									result = finalResult;
								}
							} else {
								result = " BOX IS ALREDY ACTIVATED ";
								System.out.println(smartcard + " BOX IS ALREDY ACTIVATED");
							}

							BulkServiceHistory blog = new BulkServiceHistory(smartcard, result, bulremarks,
									Dateformat.getcurrentdatetime(), new_package_id);
							bulkservicehistoryRepository.save(blog);

						}

					} else {
						return ResponseEntity.badRequest().body(new MessageResponse(result));
					}

				} else {
					return ResponseEntity.badRequest().body(new MessageResponse(result));
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in UploadCartonBox:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (result.contains("SUCCESS") || result.contains("Success")) {
			return ResponseEntity.ok().body(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	private String generatePassword() {

		String number = "0123456789abcdefABCDEF";
		int length = 6;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = number.charAt(random.nextInt(number.length()));
		}
		return String.valueOf(ch);

	}

	@Override
	public ResponseEntity<?> getAllCartonBoxList() {
		List<SmartcardAllocation> cartonlist = new ArrayList<>();
		try {

			cartonlist = smartcardallocationRepository.getCartonboxList();
			if (cartonlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(cartonlist);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getEmiDetails() {
		Map<String, String> resMap = new HashMap<>();
		try {
			boolean isemi = msomasterRepository.checkEmi();
			resMap.put("isemi", String.valueOf(isemi));
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return ResponseEntity.ok(resMap);
	}

	@Override
	public ResponseEntity<?> getStbProblemList() {
		List<Map<String, Object>> resMap = new ArrayList<>();
		try {
			resMap = stbproblemRepository.getAllStbProblemList();

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (resMap.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}
		return ResponseEntity.ok(resMap);
	}

	@Override
	public ResponseEntity<?> getHardwardEmployeeList(String role) {
		List<Map<String, Object>> resMap = new ArrayList<>();
		try {
			int roleid = roleRepository.getRoleidByRoleName(role);

			String userid = userroleRepository.getAllUserByRole(roleid);
			userid = userid != null ? userid : "0";
			userid = userid.endsWith(",") ? userid.substring(0, userid.length() - 1) : userid;
			System.out.println("userid:" + userid);
			resMap = userRepository.getAllUserByUserId(userid);
			System.out.println("userlist.size" + resMap.size());

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (resMap.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
		}
		return ResponseEntity.ok(resMap);
	}

	@Override
	public ResponseEntity<?> getSmartcardSearch(String searchname) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {
			if (searchname != null) {
				List<SmartcardAllocation> content = smartcardallocationRepository
						.getSearchSmartcard("%" + searchname + "%");
				for (SmartcardAllocation s : content) {
					Map<String, Object> map = new HashMap<>();
					map.put("smartcard", s.getSmartcard());
					response.add(map);
				}
				if (response.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				}
				return ResponseEntity.ok(response);
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSmartcardDetails(String searchname) {
		try {
			if (searchname != null) {

//				String[] smartc = searchname.split("-");
//				String smartcard = smartc[0];
//				
				String smartcard = searchname;
				ServiceLog sl = servicelogRepository.getServiceLogById(smartcard);
				Long id = sl != null ? sl.getId() : 0l;
				Map<String, Object> smartcarddetails = c.getSmartcardDetails(smartcard, is.initial_long_value,
						is.initial_integer_value);// fot
				// type
				// 0
				// initial
				// data
				// fetching
				System.out.println("smartcarddetails:" + smartcarddetails);

				return ResponseEntity.ok(smartcarddetails);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getNoSmartcardDetails(boolean nosmartcard) {
		try {
			Map<String, Object> smartcarddetails = c.getSubscriberDetails("No smartcard", is.initial_long_value,
					is.initial_integer_value);// type
			// 1
			// for
			// initial
			// data
			// fetching

			smartcarddetails = new HashMap<>(smartcarddetails);
			String reference_number = "";
//			String curdate = Dateformat.getcurrentdate_ymd();
			int curmonth = Dateformat.getCurrentMonth();
			String curmon = String.format("%02d", curmonth);
//			boolean outputtext = false;
//			String lastgenerateddate = servicelogRepository.getUpdatedDate(curdate);
			String lastgeneratedmonth = servicelogRepository.getUpdatedMonth(curmon);

			System.out.println("curmonth:" + curmon + "lastgenerateddate:" + lastgeneratedmonth);
			lastgeneratedmonth = (lastgeneratedmonth == null || lastgeneratedmonth.trim().equals("NULL")) ? "-"
					: lastgeneratedmonth;

			if ((curmon.equals(lastgeneratedmonth))) {
				String reference = servicelogRepository.getReferenceNo();

				int number = Integer.parseInt(reference);
				number++;
				reference_number = String.valueOf(number);
				Long checktoken = servicelogRepository.checkTokenExists(reference_number);

				if (checktoken == 1) {
					number = Integer.parseInt(reference_number);
					number++;
					reference_number = String.valueOf(number);
				}
//				outputtext = true;
			} else {
				System.out.println("else:************" + smartcarddetails);
//				outputtext = false;
				if (smartcarddetails != null && !smartcarddetails.isEmpty()) {
					reference_number = smartcarddetails.get("referencenumber").toString();
				}
			}
			System.out.println("after************");

			// Modify the mutable copy of the map
			smartcarddetails.put("referencenumber", reference_number);
			smartcarddetails.put("smartcard", "no smartcard");
			smartcarddetails.put("boxid", "no boxid");
			smartcarddetails.put("dispatch", "");
			smartcarddetails.put("attendername", "");
			smartcarddetails.put("mobileno", "");
			smartcarddetails.put("msoid", 0);
			smartcarddetails.put("castype", 0);
			smartcarddetails.put("dispatchdate", "");
			smartcarddetails.put("xml", "0");
			smartcarddetails.put("street", "");
			smartcarddetails.put("logdate", "");
			smartcarddetails.put("action", "");
			smartcarddetails.put("id", 0);
			smartcarddetails.put("serviceid", "");
			smartcarddetails.put("customername", "");
			smartcarddetails.put("operatorid", 0);
			smartcarddetails.put("dispatcher", "");
			smartcarddetails.put("remarks", "");
			smartcarddetails.put("remarks", "");
			smartcarddetails.put("operatorname", "");

			System.out.println("after!!!!!!!!!!!************");

//			if (smartcarddetails.isEmpty()) {
//				System.out.println("nocontendt:****");
//				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
//			}
			System.out.println("smartcarddetails:" + smartcarddetails);
			return ResponseEntity.ok(smartcarddetails);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getServiceHistoryDetails(int lcoid, String smart, String fromdate, String todate) {
		List<Map<String, Object>> content = new ArrayList<>();
		try {
			content = c.getServiceHistory(smart, fromdate, todate, lcoid);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (content.size() > 0) {
			return ResponseEntity.ok(content);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

		}
	}

	@Override
	public ResponseEntity<?> getReplaceSmartcardList(String smartcard) {
		List<Map<String, Object>> responseMap = new ArrayList<>();
		try {
			smartcard = smartcard == null || smartcard.equals("null") ? "0" : smartcard;
			SmartcardAllocation sal = smartcardallocationRepository.getBySmartcard(smartcard);

			int castype = 0;
			String ctype = "";
			if (sal != null) {

				castype = sal.getCastype();

			}
			if (castype == 1) {
				ctype = "1,8";
			} else {
				ctype = "0";
			}
			List<String> slist = smartcardallocationRepository.getAllSmartcardByCastypeIsNotAllocated(ctype);
			for (String s : slist) {
				Map<String, Object> response = new HashMap<>();
				response.put("smartcard", s);
				responseMap.add(response);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		if (responseMap.size() > 0) {
			return ResponseEntity.ok(responseMap);
		}
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

	}

	@Override
	public ResponseEntity<?> updateServiceEntry(String smartcard, int problemid, String remarks, String tokenno,
			boolean replace, int attenderid, int boxtype, String replacesmartcard, double amount, Long id, String role,
			String username) {
		String result = "";
		try {

			long userid = userRepository.finduseridbyUsername(username);
			System.out.println("userid:" + userid);
			System.out.println("remarks" + remarks + "tokenno" + tokenno + "replace" + replace + "attenderid"
					+ attenderid + "boxtype:" + boxtype + "replacesmartcard:" + replacesmartcard + "amount:" + amount
					+ "smartcard:" + smartcard);
			// box type resuse 1,failure 2
			String curdate = Dateformat.getCurrentDatetime();
			ServiceLog sl = new ServiceLog();
			Map<String, Object> subobj = null;
			int curmonth = Dateformat.getCurrentMonth();
			String curmon = String.format("%02d", curmonth);
			if (id == 0) {
				subobj = c.getSmartcardDetails(smartcard, is.initial_long_value, is.initial_integer_value);// type 0 for
																											// initial
			} else {
				ServiceLog sll = servicelogRepository.getServiceLogById(id);
				subobj = c.getSmartcardDetails(sll.getIntendTo(), id, is.targetlevel);// type 1
			}
			System.out.println("subobj:" + subobj + "msoid:");
			if (subobj.isEmpty() || subobj == null) {
				subobj.put("msoid", 0);
				subobj.put("operatorid", 0);
			}

			System.out.println("smartcarddetails:" + subobj);
			if (subobj.get("msoid").toString().equals("0")) {
//				Long checktoken = servicelogRepository.checkTokenExists(subobj.get("referencenumber").toString());
				Long checktoken = servicelogRepository.checkTokenExists(tokenno);
				if (checktoken == 1) {
					result = "Token number Already Exist";
				} else {
					sl.setIntendTo(smartcard);
					sl.setLogDate(curdate);
					sl.setMsoId(is.msoid);
					sl.setServiceType(is.addressproofdefault);// service type 2
					int pothid = stbproblemRepository.getIdByProblem(is.problemOthers);

					if (pothid == problemid) {

						int checkproblemexists = stbproblemRepository.CheckProblemExists(remarks);
						if (checkproblemexists == 0) {
							StbProblems sp = new StbProblems(remarks, Dateformat.getCurrentDatetime(),
									is.true_isactive);
							stbproblemRepository.save(sp);
						}

						int getproblemid = stbproblemRepository.getIdByProblem(remarks);
						sl.setServiceId(String.valueOf(getproblemid));
						System.out.println("Entry Comment: " + remarks);
					} else {
						sl.setServiceId(String.valueOf(problemid));
						System.out.println("Selected entry: " + tokenno);
					}
					if (replace) {
						result = Replace(smartcard, replacesmartcard, subobj);
						sl.setAction(replacesmartcard);
					} else {
						result = "Success";
						sl.setAction("NA");
					}

					sl.setReferenceNumber(tokenno);

				}
//				sl.setCasType(attenderid);

				sl.setCasType(Integer.parseInt(String.valueOf(userid)));
				sl.setOperatorId(Integer.parseInt(subobj.get("operatorid").toString()));
				if (result.contains("Success")) {
					servicelogRepository.save(sl);
					result = sl != null ? "Success" : "Failed";
				}
			} else if (subobj.get("msoid").toString().equals("1")) {
				System.out.println("check******");
				if (boxtype == 1) {// reuse
					if (smartcardallocationRepository.UpdateSmartcardIsNotallocated(0, smartcard) > 0) {
						result = "Success";
					} else {
						result = "Failed";
					}

				} else if (boxtype == 2) { // failure

					if (smartcardallocationRepository.UpdateSmartcardIsAllocated(1, smartcard) > 0) // 1 means
																									// ajk
																									// operator

					{
						result = "Success";
					} else {
						result = "Failed";
					}
					subscriberaccountsRepository.updateSubscriberDeactive(smartcard);

				} else {
					result = "Success";
				}
//				sl.setCasType(attenderid);
				sl.setCasType(Integer.parseInt(String.valueOf(userid)));
				System.out.println("result:" + result);
				if (result.contains("Success")) {
					System.out.println("updateservicelog");
					System.out.println("dispatch**************" + id);
					SmartcardAllocation s = smartcardallocationRepository.getBySmartcard(smartcard);
					servicelogRepository.updateSmartcard(smartcard, id, s.getOperatorid());

					if (servicelogRepository.updateServiceHistory(smartcard, remarks, curdate, String.valueOf(amount),
							Integer.parseInt(String.valueOf(userid))) > 0) {
						result = "Success";
					}

				}
				System.out.println("result in msoid 1**************:" + result);

			} else if (subobj.get("msoid").toString().equals("2")) {

				if (servicelogRepository.updateServiceDispath(remarks, curdate,
						Integer.parseInt(String.valueOf(userid)), smartcard) > 0) {
					result = "Success";
				}

			}
			System.out.println("result:" + result);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
		System.out.println("result:" + result);
		if (result.contains("Success")) {
			return ResponseEntity.ok().body(new MessageResponse("Faulty box Updated Successfully"));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Faulty box Updation Failed " + result));
		}

	}

	// bulk dispatch
	public ResponseEntity<?> serviceBulkDispath(List<Integer> id, String remarks, String username) {
		try {
			if (!id.isEmpty()) {
				Long userid = userRepository.finduseridbyUsername(username);
				if (userid == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("User not found"));
				}
				if (servicelogRepository.updateBulkServiceDispath(remarks, Dateformat.getCurrentDatetime(),
						Integer.parseInt(String.valueOf(userid)), id) != null) {
					return ResponseEntity.ok().body(new MessageResponse("Bulk Dispatch Updated Successfully"));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please select atleast one smartcard"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	private String Replace(String smartcard, String replacesmartcard, Map<String, Object> subobj) {
		String result = "Failed";
		try {

//			Map<String, Object> subobj = c.getSmartcardDetails(smartcard, is.initial_long_value,is.initial_integer_value);// for type 0 for

			MsoMaster m = c.getMsoMaster();
			String mso_id = m.getMsoUserid();
			String pswd = m.getMsoMasterPassword();
			String oldsmartcard = "";
			String oldboxid = "";
			int operatorid = 0;
			if (!subobj.isEmpty()) {
				oldsmartcard = subobj.get("smartcard").toString();
				oldboxid = subobj.get("boxid").toString();
				operatorid = Integer.parseInt(subobj.get("operatorid").toString());
			}

			SmartcardAllocation sall = smartcardallocationRepository.getBySmartcard(oldsmartcard);
			SmartcardAllocation sal = smartcardallocationRepository.getBySmartcard(replacesmartcard);
			String boxid = sal.getBoxid();
			System.out.println("oldsmartcard:" + oldsmartcard + "oldboxid:" + oldboxid + "operatorid:" + operatorid
					+ "boxid:" + boxid + "smartcard:" + replacesmartcard);
			int scount = smartcardallocationRepository.getCountBySmartcardBoxoidOpid(replacesmartcard, boxid);
			System.out.println("scount:" + scount);
			if (scount == 1) {
				SubscriberAccounts sct = subscriberaccountsRepository.getBySmartcard(oldsmartcard);
				boolean isrecurring = sct != null ? sct.getIsrecurring() : is.false_isactive;
				boolean isactive = sct != null ? sct.getIsactive() : is.false_isactive;
				int subid = sct != null ? sct.getSubid() : is.initial_integer_value;
				sal.setBoxid(boxid);
				sal.setIsallocated(is.true_isactive);
				sal.setSubid(subid);
//	            	sal.setOperatorid(sall.getOperatorid());
				sal.setUpdateddate(Dateformat.getcurrentdatetime());
				sal.setAllocationdate(Dateformat.getcurrentdatetime());
				sal.setSmartcard(replacesmartcard);

				int checkopcount = smartcardallocationRepository.getCountBySmartcard(replacesmartcard);
				if (checkopcount == 1) {
					List<String> smartcardlist = new ArrayList<>();
					smartcardlist.add(replacesmartcard);

					result = a.operatorSmartcardAllocation(smartcardlist, operatorid, mso_id, pswd, is.true_isactive,
							is.false_isactive, sal.isIsemi(), sal.getTotalamount());

				}

				result = a.replace_defective_smartcard(replacesmartcard, boxid, oldsmartcard, oldboxid, operatorid,
						is.true_isactive, is.false_isactive, mso_id, pswd, null, is.pin, is.false_isactive, isactive,
						isrecurring);
				if (result.contains("Success")) {
					System.out.println("result success");
					if (smartcardallocationRepository.save(sal) != null) {

						sall.setSmartcard(oldsmartcard);
						sall.setBoxid(oldboxid);
						sall.setIsdefective(is.false_isactive);
						sall.setAllocationdate(Dateformat.getCurrentDatetime());
						sall.setSubid(is.initial_integer_value);
						smartcardallocationRepository.save(sall);

					}

					if (repairsmartcardRepository.update_defective_smartcard(replacesmartcard, boxid, oldsmartcard,
							oldboxid) > 0) {
						result = "Success";
					}

				}

			} else {
				result = "Smartcard and Box Id is Allocated to Another Operator";
			}

		} catch (Exception e) {
			System.out.println("Exception in smartcardallocation replace:" + e.getMessage());
		}
		System.out.println("result************:" + result);
		return result;
	}

	@Override
	public ResponseEntity<?> updateServiceLog(Long id, int problemid, String dispatchremarks, String deliveryremarks,
			double amount) {
		try {
			int operatorid = 0;
			if (id == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			ServiceLog sl = servicelogRepository.getServiceLogById(id);

//			  if(sl.getIntendTo().equalsIgnoreCase(sl.getIntendTo())){
//				  operator_id=0;
//			  }
//			  else
//			  {
			SmartcardAllocation sal = smartcardallocationRepository.getBySmartcard(sl.getIntendTo());
			operatorid = sal.getOperatorid();
//			  }

			if (c.updateServiceLog(id, problemid, operatorid, dispatchremarks, deliveryremarks, amount)) {
				return ResponseEntity.ok().body(new MessageResponse("Faulty Box Updated Successfully"));
			} else {
				return ResponseEntity.badRequest().body(new MessageResponse("Faulty Box Updation Failed"));
			}

		} catch (Exception e) {
			System.out.println("Exception in UpdateServiceLog:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getSmartcardList() {
		List<Map<String, Object>> response = new ArrayList<>();
		try {

			List<SmartcardAllocation> content = smartcardallocationRepository.getSmartcardList();

			for (SmartcardAllocation s : content) {
				Map<String, Object> map = new HashMap<>();
				map.put("smartcard", s.getSmartcard());
				response.add(map);
			}
			if (response.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			}
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getServiceLogDetails(Long id, int type) {
		Map<String, Object> smartcarddetails = null;
		try {
			ServiceLog sl = servicelogRepository.getServiceLogById(id);

			if (sl.getIntendTo().equalsIgnoreCase("no smartcard")) {
//				smartcarddetails = c.getSmartcardDetails("no smartcard", sl.getId(), type);// for type 2
				smartcarddetails = c.getSubscriberDetails("no smartcard", sl.getId(), type);
				System.out.println("smartcarddetails:" + smartcarddetails);
			} else {
				System.out.println("SMARTCARD:" + sl.getIntendTo());
//				smartcarddetails = c.getSmartcardDetails(sl.getIntendTo(), id, type);
				smartcarddetails = c.getSubscriberDetails(sl.getIntendTo(), id, type);
				System.out.println("smartcarddetails:" + smartcarddetails);
			}

		} catch (Exception e) {
			System.out.println("Exception in smartcardallocation getDetailsOfSmartcard" + e.getMessage());

		}
		return ResponseEntity.ok(smartcarddetails);

	}

	@Override
	public ResponseEntity<?> modelSearch(String searchname) {
		List<String> smartcardlist = new ArrayList<>();
		try {
			if (searchname != null) {
				smartcardlist = smartcardallocationRepository.getSmartcardBoxList("%" + searchname + "%");
				if (smartcardlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				}
				return ResponseEntity.ok(smartcardlist);
			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));

		} catch (Exception e) {
			System.out.println("Exception in smartcardallocation modelSearch:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getModelSearchDetails(String searchname) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			if (searchname != null && !searchname.equals("null") && !searchname.equals("undefined")) {
				String[] smarts = searchname.split("-");
				String smartcard = smarts[0];
				System.out.println("smartcard:" + smartcard);
				responsemap = smartcardallocationRepository.getSearchDetails(smartcard);
				if (responsemap.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				}
				return ResponseEntity.ok(responsemap);
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> chipidUpdate(String smartcard, String chipid, int model) {
		try {
			if (smartcard != null && chipid != null) {

				if (smartcard.contains("-")) {
					smartcard = smartcard.replace("-", "");
				}
				System.out.println("smartcard:" + smartcard);
				int chipcount = smartcardallocationRepository.checkChipid(smartcard, chipid);
				SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);
				if (sl == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Smartcard is not Available"));
				}
				if (model == 0) {

					model = smartcardallocationRepository.getModelBysmartcard(smartcard);
				} 
				chipid=model==844?"0":chipid;

				if (chipcount == 0) {
					int castype = sl.getCastype();

					if (sl.getBoxid().length() > 0 && smartcard.length() > 0 && String.valueOf(model).length() == 3) {

						MsoMaster mm = msomasterRepository.getMsoMasterDetails();
						String msoid = mm.getMsoUserid();
						String password = mm.getMsoMasterPassword();

						String result = a.chipidmodel_replace(castype, sl.getBoxid(), sl.getBoxid(), smartcard, chipid,
								model, msoid, password);
						if (result.contains("Succes")) {
							return ResponseEntity.status(HttpStatus.OK)
									.body(new MessageResponse("Chipid and model updated successfully"));

						} else {
							return ResponseEntity.status(HttpStatus.BAD_REQUEST)
									.body(new MessageResponse("Chipid and model updated failed"));

						}
					}
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check model length"));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Chipid Already Exists!"));

			}
			return null;
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getStbModlelList() {
		List<Map<String, Object>> modellist = new ArrayList<>();
		try {
			modellist = stbmodelRepository.getAllStbModel();
			if (modellist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			}
			return ResponseEntity.ok(modellist);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> createModel(String modelname, Integer model, Double mrp) {

		try {
			if (modelname != null && model != 0 && mrp != null) {
				int modelnocount = stbmodelRepository.checkModel(model);
				if (modelnocount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Model No Already Exist"));
				}
				StbModel sm = new StbModel(modelname, model, mrp, is.true_isactive, Dateformat.getcurrentdatetime());
				if (stbmodelRepository.save(sm) != null) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Model Created Successfully"));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Model Creation Failed"));

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateModel(String modelname, Integer model, boolean status, int id) {
		try {

			if (modelname != null && model != 0 && id != 0) {

				int modelcount = stbmodelRepository.checkModelByIdModelno(model, id);
				if (modelcount > 0) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Model No Already Exist"));
				}
				StbModel stm = stbmodelRepository.getStbModelById(id);
				stm.setModel(modelname);
				stm.setModelNo(model);
				stm.setIsActive(status);
				stm.setUpdatedDate(Dateformat.getCurrentDatetime());
				if (stbmodelRepository.save(stm) != null) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Model Updated Successfully"));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Model Updation Failed"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getOperatorWiseModelList(int operatorid) {
		Map<String, Object> response = new HashMap<>();
		try {

			String modellist = operatorRepository.getModelListByOpid(operatorid);
			modellist = modellist != null ? modellist : "0";
			List<Integer> model = Arrays.stream(modellist.split(",")).map(Integer::parseInt)
					.collect(Collectors.toList());
			List<Map<String, Object>> availablemodel = smartcardallocationRepository
					.getAvailableModelListByOpid(operatorid, model);
			List<Map<String, Object>> allocatedmodel = smartcardallocationRepository.getAllocatedModelListByOpid(model);
			response.put("available", availablemodel);
			response.put("allocatedmodel", allocatedmodel);
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateModelForOperator(int operatorid, String modellist)

	{

		try {
			if (operatorid != 0) {
				Operator op = operatorRepository.getOperatorByOperatorId(operatorid);
				op.setModellist(modellist);
				if (operatorRepository.save(op) != null) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Model Allocated to Operator Success"));
				}
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Model Allocated to Operator Failed"));
			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getOperatorWiseChipidForceList(int operatorid) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			responselist = c.getchipidForceOpList(operatorid);
			if (responselist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			}
			return ResponseEntity.ok(responselist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateChipidForce(int operatorid, boolean forcestatus) {
		try {
			if (operatorid != 0) {
				Operator op = operatorRepository.getOperatorByOperatorId(operatorid);
				op.setChipupdateForce(forcestatus);
				if (operatorRepository.save(op) != null) {
					if (forcestatus) {
						return ResponseEntity.status(HttpStatus.OK)
								.body(new MessageResponse("Force Enable Successfully"));
					}
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Force Disabled Successfully"));

				} else {
					if (forcestatus) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Force Enable Failed"));
					}
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Force Disabled Failed"));
				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> updateChipidForceDate(int operatorid, String date) {
		try {
			if (operatorid != 0 && date != null && !date.equals("null") && !date.equals("undefined")) {
				Operator op = operatorRepository.getOperatorByOperatorId(operatorid);
				op.setChipidSkipDate(date);
				if (operatorRepository.save(op) != null) {
					return ResponseEntity.status(HttpStatus.OK)
							.body(new MessageResponse("Force Date Updation Success"));
				}

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Force Date Updation Failed"));

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

//	@Override
//	public ResponseEntity<?> getCartonListByOpidModel(String model, int operatorid) {
//		List<Map<String, String>> responsemap = new ArrayList<>();
//		try {
//
//			if(operatorid!=0 && model!=null)
//			{
//			List<String> cartonlist = smartcardallocationRepository.getCottonbox(model, operatorid);// operatorid 0
//																									// inventory
//
//			if (cartonlist.isEmpty()) {
//				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
//			}
//			for (String s : cartonlist) {
//				Map<String, String> map = new LinkedHashMap<>();
//				map.put("cartonbox", s);
//				responsemap.add(map);
//			}
//			return ResponseEntity.ok(responsemap);
//			}
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
//
//		} catch (Exception e) {
//			System.out.println("Exception:" + e.getMessage());
//			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
//
//		}
//
//	}

	@Override
	public ResponseEntity<?> getOperatorModelCottonWiseSubscriber(int operatorid, String model, List<Integer> cartonid,
			String role, String username) {

		List<LcoChangeDTO> responselist = new ArrayList<>();
		try {

			System.out.println("username:" + username + "operatorid:" + operatorid + "model:" + model + "cartonid:"
					+ cartonid + "role:" + role);
			List<Integer> intoplist = new ArrayList<>();
			Operator op = new Operator();

			if (operatorid == 0) {
				op = operatorRepository.getOperatorByUserid(username.trim());
			} else {
				op = operatorRepository.getOperatorByOperatorId(operatorid);
			}
			System.out.println("op:" + op);
			if (op == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Operator not found"));
			}

			intoplist = getOperatorIdList(op);
			System.out.println("intoplist:" + intoplist);

// Determine which repo method to call
			if (operatorid == 0) {
				responselist = subscribermstRepository.getSubscriberListByOpid(intoplist);
			} else if (model != null && !"null".equalsIgnoreCase(model)) {

				if (model.equals("0") && cartonid.size() == 0) {
					responselist = subscribermstRepository.getSubscriberListByOpid(intoplist);
				}

				else if (!model.equals("0") && cartonid.size() > 0) {
					responselist = subscribermstRepository.getSubscriberListByOpidModelCotton(intoplist, model,
							cartonid);
				} else {
					responselist = subscribermstRepository.getSubscriberListByOpidModel(intoplist, model);
				}
			} else {
				responselist = subscribermstRepository.getSubscriberListByOpid(intoplist);
			}

			if (responselist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			} else {
				return ResponseEntity.ok(responselist);
			}

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new MessageResponse(e.getMessage()));
		}
	}

	private List<Integer> getOperatorIdList(Operator op) {
		if (op == null)
			return Collections.emptyList();

		if (op.isIsdistributor()) {
			String oplist = op.getLcolist() != null ? op.getLcolist() : "0";
			System.out.println("oplist:" + oplist);
			if (oplist.endsWith(",")) {
				oplist = oplist.substring(0, oplist.length() - 1);
			}
			oplist = oplist + "," + op.getOperatorid();
			System.out.println("addedoplist:" + oplist);
			return Arrays.stream(oplist.split(",")).map(String::trim).filter(s -> !s.isEmpty()).map(Integer::parseInt)
					.collect(Collectors.toList());
		} else {
			return Collections.singletonList(op.getOperatorid());
		}
	}

//	@Override
//	public ResponseEntity<?> getOperatorCartonBoxDetails(String model, List<String> cartonbox, int operatorid) {
//		List<SmartcardAllocation> cartonboxlist = new ArrayList<>();
//		try {
//			if (operatorid != 0) {
//				String value = "";
//				if (!cartonbox.isEmpty()) {
//					for (String s : cartonbox) {
//						value += s + ",";
//					}
//					value = value.endsWith(",") ? value.substring(0, value.length() - 1) : value;
//
//					value = value != null ? value : "0";
//				}
//				cartonboxlist = smartcardallocationRepository.getOpCartonBoxDetails(model, value, operatorid);
//				if (cartonboxlist.isEmpty()) {
//					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
//				}
//				return ResponseEntity.ok(cartonboxlist);
//			}
//
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
//		}
//
//	}

//	@Override
//	public ResponseEntity<?> getSmartcardDetails(String searchname) {
//		try {
//			if (searchname != null) {
//
//				String[] smartc = searchname.split("-");
//				String smartcard = smartc[0];
//				Map<String, Object> smartcarddetails = c.getSubscriberDetails(smartcard);
//				

//				String reference_number = "";
//				String curdate = Dateformat.getcurrentdate_ymd();
//				boolean outputtext = false;
//				String lastgenerateddate = servicelogRepository.getUpdatedDate(curdate);
//				
//				System.out.println("lastgenerateddate:" + lastgenerateddate);
//				lastgenerateddate = (lastgenerateddate == null || lastgenerateddate.trim().equals("NULL")) ? "-" : lastgenerateddate;
//
//				if ((curdate.equals(lastgenerateddate))) {
//					String reference = servicelogRepository.getReferenceNo();
//
//					int number = Integer.parseInt(reference);
//					number++;
//					reference_number = String.valueOf(number);
//					Long checktoken = servicelogRepository.checkTokenExists(reference_number);
//
//					if (checktoken == 1) {
//						number = Integer.parseInt(reference_number);
//						number++;
//						reference_number = String.valueOf(number);
//
//					}
//					outputtext = true;
//				} else {
//					System.out.println("else:************"+smartcarddetails.get("referencenumber").toString());
//					outputtext = false;
//					reference_number = smartcarddetails.get("referencenumber").toString();
//				}
//				System.out.println("after************");
//				smartcarddetails.put("referencenumber", reference_number);
//				System.out.println("after!!!!!!!!!!!************");
//				if (smartcarddetails.isEmpty()) {
//					System.out.println("nocontendt:****");
//					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
//
//				}
//				System.out.println("smartcarddetails:"+smartcarddetails);
//				return ResponseEntity.ok(smartcarddetails);
//			}
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
//		}
//	}
}
