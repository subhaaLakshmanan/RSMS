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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hamcrest.core.Is;
import org.hamcrest.core.IsSame;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.ICAS.ICAS_API;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PairHistory;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.smartcard_allocation;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.RepairSmartcardRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.request.SmartcardAllocationInventoryRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SmartcardAllocationService;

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
			int smartcardcount = 0;
			boolean isemi = msomasterRepository.checkEmi();
			for (CasMaster c : casmasterRepository.getallByIsactiveWithFCAS()) {
				castype_list.put(c.getCasname(), c.getId());
			}

			for (CasMaster cas : casmasterRepository.getallByIsactiveIcas()) {
				castype_list_withoutRcas.put(cas.getCasname(), cas.getId());
			}

			switch (role) {
			case "ROLE_RECEPTION":
				smartcard_allocation_operator = smartcardallocationRepository
						.getallByisnotallocatedWithFCAS(pt.fcasname);
				System.out.println("smartcard_allocation_operator" + smartcard_allocation_operator.size());
				castype_list.put("FCAS", pt.fcastype);
				for (Operator o : operatorRepository.findByIsactive(is.issactivetrue)) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				break;
			case "ROLE_CUSSERVICE":

				for (Operator o : operatorRepository.getAll()) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				smartcard_allocation_operator = smartcardallocationRepository
						.getallByisnotallocatedWithFCAS(pt.fcasname);

				break;

			default:
				for (Operator o : operatorRepository.getAll()) {
					operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
				}
				smartcard_allocation_operator = smartcardallocationRepository.getallnotallocateddetails();

			}

			smartcardcount = smartcardallocationRepository.getCountSmartcard();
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
			for (Operator o : (isreception ? operatorRepository.findByIsactive(is.issactivetrue)
					: operatorRepository.getAll())) {
				operatorid.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}
			// Fetch all active case types
			for (CasMaster cas : casmasterRepository.getallByIsactiveIcas()) {
				castype_list.put(cas.getCasname(), cas.getId());
			}

			// Fetch allocated smartcards
			smartcard_allocation_operator = smartcardallocationRepository.getAllocatedSmartcardlist();
System.out.println("operatorsize:"+operatorid.size());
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
			// handle case when both count zero
			if (bcount == 0 && scount == 0) {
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
			
			System.out.println("isemi " + isemi + "       total_amt " + total_amount);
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
	public ResponseEntity<?> uploadsmartcardallocation(int opid, int castype, boolean isupload, MultipartFile file,boolean type) {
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
				// validate file type
				if (file.getContentType().endsWith("ms-excel")) {
					if (castype != 0) {
						System.out.println("file.getFileName(): " + file.getName() + ", cast_id: " + castype
								+ ", opid: " + opid + ", upload: " + isupload);
						// save file to desired path
						result = upload(file, castype, opid, isupload,type);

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

	public String upload(MultipartFile file, int casid, int opid, boolean upload,boolean type) {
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
			throw new IOException("Could not save image file: " + fileName, ioe);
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
			result = processRows(sheet, castype, opid, isupload, icasApi, is, msoid, password, dc);

			// Check count for file data insertion
			int newcount = smartcardallocationRepository.getMaxCount();
			result = newcount > maxcount ? "File is Uploaded Successfully" : "File Uploaded Failed data is already Inserted";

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
		result = newcount > maxcount ? "File is Uploaded Successfully" : "File Uploaded Failed data is already Inserted";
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
				DataFormatter dataFormatter = new DataFormatter();
				String smartcard = dataFormatter.formatCellValue(row.getCell(0));
				String boxId = dataFormatter.formatCellValue(row.getCell(1));
				String chipId = dataFormatter.formatCellValue(row.getCell(2));
				String model = dataFormatter.formatCellValue(row.getCell(3));

				smartcard = normalizeSmartcard(smartcard);
				boxId = normalizeBoxId(boxId);

				if (castype == dc.icas) {
					boxId = icasApi.enableStb(smartcard);
				}

				if (castype == dc.ensurity) {
					smartcard = c.validateSmartcardLength(smartcard);
				}

				List<String> smartcardList = new ArrayList<>();
				smartcardList.add(smartcard);

				if (validateAndSaveSmartcard(smartcard, boxId, chipId, model, castype, isactiveService)) {
					if (opid > 0 && !isupload) {
						a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								isactiveService.true_isactive, isactiveService.false_isactive);
					}
//					result="success";
				} else if (validateSmartcard(smartcard, boxId, castype, opid)) {
					if (opid > 0 && !isupload) {
						a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								isactiveService.true_isactive, isactiveService.false_isactive);
					}
//					result="success";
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
		int smartLength = masterRepository.findByCastype(castype).getSmartcardLength();
		int boxLength = masterRepository.findByCastype(castype).getBoxLength();
		int scount = smartcardallocationRepository.getSmartCount(smartcard);
		int bcount = smartcardallocationRepository.getBoxCount(boxId);

		if (scount == 0 && bcount == 0 && smartLength == smartcard.length() && boxLength == boxId.length()) {

			if (!model.isEmpty() && (model.startsWith("c") || model.startsWith("C"))) {
				model = model.substring(1);
			}

			SmartcardAllocation sa = new SmartcardAllocation(smartcard, boxId, 0, castype, Integer.parseInt(model),
					chipId, Dateformat.getcurrentdatetime(), isactiveService.true_isactive,
					isactiveService.false_isactive);
			smartcardallocationRepository.save(sa);

			return sa != null;
		}
		return false;
	}

	public boolean validateSmartcard(String smartcard, String boxId, int castype, int opid) {

		int smartLength = masterRepository.findByCastype(castype).getSmartcardLength();
		int boxLength = masterRepository.findByCastype(castype).getBoxLength();
		int scount = smartcardallocationRepository.getSmartCount(smartcard);
		int bcount = smartcardallocationRepository.getBoxCount(boxId);
		int opcount = operatorRepository.getOpCount(boxId);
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
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Smartcard and Box Id already exists"));
				
			}
			if (bcount == 0 && scount == 1) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Smartcard already exists"));
				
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
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Kindly check smartcard and Box Id length"));
			
			}

			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			// Process allocation if no existing entries and valid card status
			if (scount == 0 && bcount == 0 && !cardStatus) {
				System.out.println("operatorid:"+operatorid);
				String result = a.smartcardallocation(castype, smartcard, BOX_ID, operatorid, msoid, password,
						is.true_isactive, is.true_isactive, is.false_isactive);

				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
							
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
					
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Kindly check smartcard and Box Id"));
				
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
				return ResponseEntity.badRequest().body(new MessageResponse("Please enter a valid Key"));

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
						list = smartcardallocationRepository.getsearchdetailsAllReception("%" + searchname + "%", opid,
								pt.fcastype);

					} else {
						list = smartcardallocationRepository.getsearchdetailsAlls("%" + searchname + "%", opid);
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
			SmartcardAllocation sm = smartcardallocationRepository.getbyId(id);

			int bcount = subscriberaccountsRepository.getcountByBoxid(sm.getBoxid());
			int scount = subscriberaccountsRepository.getcountBySmartcard(sm.getSmartcard());

			if (scount > 0 || bcount > 0) {

				return ResponseEntity.badRequest()
						.body(new MessageResponse("Smartcard and Box Id already Allocated to subscriber"));

			}
			// Fetch MSO details
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			result = a.smartcard_allocation_delete(sm.getSmartcard(), sm.getBoxid(), sm.getCastype(), msoid, password);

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

			Map<String, Integer> operatorid = new HashMap<>();
			Map<String, Integer> castype_list = new HashMap<>();
			Map<String, Object> map = new HashMap<>();
			List<SmartcardAllocation> smartcard_reallocation_operator = new ArrayList<>();

			// Determine if the current role is reception or customer service
			if (role.equals(pt.reception) || role.equals(pt.cusservice)) {
				isreception = true;
			}
			// Fetch operators based on role
			for (Operator o : (isreception ? operatorRepository.findByIsactive(pt.active)
					: operatorRepository.getAll())) {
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

	public ResponseEntity<?> smartcardReallocation(List<String> smartcard, int operatorid) {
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
						is.false_isactive);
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
			Map<String, Integer> operatorid = new HashMap<>();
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

				SubscriberAccounts sct = subscriberaccountsRepository.getBySmartcard(sall.getSmartcard());

				if (sct != null) {
					SubscriberMst scts = subscribermstRepository.getSubById(sct.getSubid());

					System.out.println("call api replacement");

					result = a.replace_defective_smartcard(smartcard, boxid, oldsmartcard, oldboxid, operatorid,
							is.true_isallocated, is.false_deallocated, msoid, password, scts, is.pin, is.isblock,
							is.true_isactive, is.true_isrecurring);
					if (result.contains("Success")) {
						System.out.println("result success");
						if (smartcardallocationRepository.updateIsAllocation(oldsmartcard, oldboxid, id,
								is.true_isactive, is.false_isdefective) > 0) {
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
			ResponseEntity<?> responseEntity = uploadsmartcardallocation(opid, castype, optype, file,is.false_isactive);//this method is used for anther so used as type value as boolean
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
}
