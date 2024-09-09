package com.ridsys.rsms.service.Impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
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
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.SmartcardDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.AddressProofTypeMst;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.IdProofTypeMst;
import com.ridsys.rsms.models.MessageLog;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageDate;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.PackagePlan;
import com.ridsys.rsms.models.PairHistory;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.AddressProofTypeMstRepository;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.IdProofTypeMstRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.PairHistoryRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.request.SubscriberCreateRequest;
import com.ridsys.rsms.request.SubscriberEditRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.SubscriberService;

@Service
public class SubscriberServiceImpl implements SubscriberService {
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackaeRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private CommonClass c;
	@Autowired
	private RSMSAPI a;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private IsactiveService is;
	@Autowired
	private SmartcardAllocationRepository smartcardalloctionRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private StreetMstRepository streetmstRepository;
	@Autowired
	private IdProofTypeMstRepository idprooftypemstRepository;
	@Autowired
	private AddressProofTypeMstRepository addressprooftypemstRepository;
	@Autowired
	private PackagePlanRepository packageplanRepository;
	@Autowired
	private CasMasterRepository casmasterRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private PairHistoryRepository pairhistoryRepository;
	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private PackageManage pm;

	public ResponseEntity<?> createSubscriber(SubscriberCreateRequest subscriber) {
		Boolean result = false;
		try {
			if (subscriber.getCustomername() == null || subscriber.getCustomername().isEmpty()
					|| subscriber.getCustomernamelast().isEmpty() || subscriber.getCustomernamelast() == null
					|| subscriber.getFathername() == null || subscriber.getFathername().isEmpty()
					|| subscriber.getDateofbirth() == null || subscriber.getDateofbirth().equals("")
					|| subscriber.getEmail() == null || subscriber.getEmail().isEmpty()
					|| subscriber.getAddress() == null || subscriber.getAddress().isEmpty()
					|| subscriber.getInstalladdress() == null || subscriber.getInstalladdress().isEmpty()
					|| subscriber.getMobileno() == null || subscriber.getMobileno().isEmpty()
					|| subscriber.getLandlineno() == null || subscriber.getLandlineno().isEmpty()
					|| subscriber.getIdproof() == null || subscriber.getIdproof().isEmpty()
					|| subscriber.getIdprooftypeid() == 0 || subscriber.getAddressprooftypeid() == 0
					|| subscriber.getAddressproof() == null || subscriber.getAddressproof().isEmpty()
					|| subscriber.getCasformid() == null || subscriber.getCasformid().isEmpty()
					|| subscriber.getAreaid() == 0 || subscriber.getOperatorid() == 0 || subscriber.getStreetid() == 0
					|| subscriber.getFormsubmissiondate() == null || subscriber.getFormsubmissiondate().equals("")) {

				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			} else {

				IsactiveService is = new IsactiveService();

				int ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				if (subscriber.getEmail() == null || subscriber.getEmail().equals("null")) {
					ecount = 0;
				}
				int mcount = subscribermstRepository.getCountByMobile(subscriber.getMobileno());
				int addressproof = subscribermstRepository.getCountByAddressProof(subscriber.getAddressproof());
				int idproof = subscribermstRepository.getCountByIdProof(subscriber.getIdproof());
				if (subscriber.getCasformid().equals("null") || subscriber.getCasformid().isEmpty()) {

					subscriber.setCasformid(String.valueOf(subscribermstRepository.getMaxSubId() + 1));
				}

				int casformcount = subscribermstRepository.getCountByCasform(subscriber.getCasformid());
				ecount = subscribermstRepository.getCountByEmail(subscriber.getEmail());
				System.out.println("ecount:" + ecount + "mcount:" + mcount + "addproof" + addressproof + "idproof"
						+ idproof + "casformcount" + casformcount);

				checkConditions(mcount, ecount, addressproof, idproof, casformcount);

				if (ecount != 1 && mcount != 1 && addressproof != 1 && idproof != 1 && casformcount != 1) {

					String dob = Dateformat.formatdatetoymd(subscriber.getDateofbirth());

					SubscriberMst sub = new SubscriberMst(subscriber.getCasformid(), subscriber.getCustomername(),
							subscriber.getCustomernamelast(), subscriber.getFathername(), dob, subscriber.getAreaid(),
							subscriber.getStreetid(), subscriber.getAddress(), subscriber.getMobileno(),
							subscriber.getIdproof(), subscriber.getIdprooftypeid(), subscriber.getAddressprooftypeid(),
							Dateformat.getcurrentdatetime(), is.initial_double_value, is.initial_integer_value,
							is.false_isdelete, is.true_isactive, subscriber.getAddressproof(),
							subscriber.getInstalladdress(), subscriber.getLandlineno(), subscriber.getEmail(),
							subscriber.getOperatorid(), subscriber.getFormsubmissiondate(), is.initial_double_value);
					subscribermstRepository.save(sub);

					if (subscriber != null) {
						int subid = subscribermstRepository.getMaxSubId();
						String userid = String.valueOf(subscriber.getOperatorid()).concat(String.valueOf(subid));
						String password = generatePassword();
						subscribermstRepository.updateUsernamePassword(userid, password, subid);
						result = true;

					} else {

						result = false;
					}
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your input"));
				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (result) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse("Subscriber Created Successfully"));

		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Subscriber Creation Failed"));

		}
	}

	private static String generatePassword() {

		String number = "0123456789abcdefABCDEF";
		int length = 6;
		Random random = new Random();
		char[] ch = new char[length];
		for (int i = 0; i < length; i++) {
			ch[i] = number.charAt(random.nextInt(number.length()));
		}
		return String.valueOf(ch);

	}

	public ResponseEntity<MessageResponse> checkConditions(int mcount, int ecount, int addressproof, int idproof,
			int casformcount) {
		Map<Integer, String> conditions = new HashMap<>();
		conditions.put(mcount, "Mobile Number Already Exists");
		conditions.put(ecount, "Email Id Already Exists");
		conditions.put(addressproof, "Address Proof Number Already Exists");
		conditions.put(idproof, "Id Proof Number Already Exists");
		conditions.put(casformcount, "Cas form Number Already Exists");

		for (Map.Entry<Integer, String> entry : conditions.entrySet()) {
			if (entry.getKey() == 1) {
				throw new ResourceAlreadyExistsException(entry.getValue());
			}
		}

		return ResponseEntity.ok(new MessageResponse("All checks passed"));
	}

	public class ResourceAlreadyExistsException extends RuntimeException {
		public ResourceAlreadyExistsException(String message) {
			super(message);
		}
	}

	public ResponseEntity<?> getsubscriberlist(String role, int status) {
		List<SubscriberMst> list = new ArrayList<>();
		try {
			ProductTypeService pt = new ProductTypeService();
			boolean isreception = role.equals(pt.reception);

			switch (status) {
			case 0:
				if (isreception) {
					list = subscribermstRepository.getNewSubscriberListReception();
				} else {
					System.out.println("role:" + role + "status:" + status);
					list = subscribermstRepository.getNewSubscriberListAll();
					System.out.println("list:" + list.size());
				}
				break;
			case 1:
				if (isreception) {
					list = subscribermstRepository.getActiveSubscriberListReception();

				} else {
					list = subscribermstRepository.getActiveSubscriberListAll();
				}
				break;
			case 2:
				if (isreception) {
					list = subscribermstRepository.getDeactiveSubscriberListReception();

				} else {
					list = subscribermstRepository.getDeactiveSubscriberListAll();
				}
				break;
			case 3:
				if (isreception) {
					list = subscribermstRepository.getSuspendSubscriberListReception();

				} else {
					list = subscribermstRepository.getSuspendSubscriberListAll();
				}
				break;
			case 4:
				if (isreception) {
					list = subscribermstRepository.getBlockSubscriberListReception();

				} else {
					list = subscribermstRepository.getBlockSubscriebrListAll();
				}
				break;

			default:
				System.out.println("Default block");
				break;

			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception:" + e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SubscriberMst>>(list, HttpStatus.OK);
		} else {
			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberMst>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getexpirysubscriberlist(int operatorid, String fromdate, String todate, int format,
			String role) {

		List<SubscriberDetails> list = new ArrayList<>();
		try {

			boolean isreception = role.equals(pt.reception);
			if (format == is.reportformat) {
				if (operatorid == 0) {
					if (isreception) {
						list = smartcardpackaeRepository.getExpirySubscriberListReception(fromdate, todate);
					} else {
						list = smartcardpackaeRepository.getExpirySubscriberListAll(fromdate, todate);
					}
				} else {
					if (isreception) {
						list = smartcardpackaeRepository.getExpirySubscriberListByOperatorReception(fromdate, todate,
								operatorid);
					} else {
						list = smartcardpackaeRepository.getExpirySubscriberListByOperatorAll(fromdate, todate,
								operatorid);
					}

				}

			} else {
				if (operatorid == 0) {
					if (isreception) {
						list = smartcardpackaeRepository.getExpirySubscriberListReceptions(fromdate, todate);

					} else {
						list = smartcardpackaeRepository.getExpirySubscriberListAlls(fromdate, todate);
					}

				} else {
					if (isreception) {
						list = smartcardpackaeRepository.getExpirySubscriberListByOperatorReceptions(fromdate, todate,
								operatorid);

					} else {

						list = smartcardpackaeRepository.getExpirySubscriberListByOperatorAlls(fromdate, todate,
								operatorid);
					}
				}

			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<SubscriberDetails>>(list, HttpStatus.OK);
		} else {
			System.out.println("list:" + list.size());
			return new ResponseEntity<List<SubscriberDetails>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getoperatorlist(String role) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			boolean isreception = false;
			if (role.equals("ROLE_RECEPTION")) {
				isreception = true;
			}
			Map<String, Integer> map = new HashMap<>();
			for (Operator o : isreception ? operatorRepository.getAllFcas() : operatorRepository.getAll()) {
				map.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}
			responsemap.put("operatorid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}
	}

	public ResponseEntity<?> getarealistbyOperatorid(int operatorid) {

		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new HashMap<>();
			for (AreaMst o : areamstRepository.getAllByOperatorid(operatorid)) {
				map.put(o.getName() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("areaid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getstreetlistbyAreaid(int areaid) {

		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new HashMap<>();
			for (StreetMst o : streetmstRepository.getallByAreaid(areaid)) {
				map.put(o.getName() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("streetid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getIdprooflist() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new HashMap<>();
			for (IdProofTypeMst o : idprooftypemstRepository.getAllActiveIdProof()) {
				map.put(o.getProofname() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("idprooftypeid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> getAddressprooflist() {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			Map<String, Integer> map = new HashMap<>();
			for (AddressProofTypeMst o : addressprooftypemstRepository.getAllActiveAddressProof()) {
				map.put(o.getAddressname() + "(" + o.getId() + ")", o.getId());
			}
			responsemap.put("addressprooftypeid", map);

			return ResponseEntity.ok(responsemap);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("An error occurred while fetching operator details: " + e.getMessage()));
		}

	}

	public ResponseEntity<?> BulkSubscriberInsert(MultipartFile file, int operatorid, boolean isinsert) {
		try {
			if (file.isEmpty() || file == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please choose valid file"));
			} else {
				return uploadBulkSubscriber(operatorid, isinsert, file);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new MessageResponse("An error occurred while fetching bulk subscriber insert: " + e.getMessage()));
		}
	}

	public ResponseEntity<?> uploadBulkSubscriber(int opid, boolean isinsert, MultipartFile file) {
		String result = "";
		try {

			String path = "";
			if (file != null) {
				path = "/var/www/html/subscriber_import";
				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				// validate file type
				if (file.getContentType().endsWith("ms-excel")) {
					if (opid != 0) {
						System.out.println("file.getFileName(): " + file.getName() + ", opid: " + opid + ", opid: "
								+ opid + ", upload: " + isinsert);
						// save file to desired path
						result = upload(file, opid, isinsert);

					} else {
						return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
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

	public String upload(MultipartFile file, int opid, boolean isinsert) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";
			uploadDir = "/var/www/html/subscriber_import";
			String filepath = uploadDir + "/" + fileName;
			saveFile(uploadDir, fileName, file);
			result = readBulkSubscriberData(filepath, opid, isinsert);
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
			throw new IOException("Could not save  file: " + fileName, ioe);
		}
	}

	public String readBulkSubscriberData(String filepath, int opid, boolean isinsert) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkSubscriber(sheet, opid, isinsert);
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

	private String processRowsForBulkSubscriber(Sheet sheet, int opid, boolean isinsert) {
		String result = "";
		List<String> smartcardList = new ArrayList<>();
		List<SubscriberMst> subscriber_list = new ArrayList<>();
		// Fetch MSO details
		MsoMaster mm = msomasterRepository.getMsoMasterDetails();
		String msoid = mm.getMsoUserid();
		String password = mm.getMsoMasterPassword();
		for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {
			try {
				Row row = sheet.getRow(j);
				DataFormatter dataFormatter = new DataFormatter();
				String casformid = "";
				String f_name = "";
				String l_name = "";
				String Father_name = "";
				String date_of_birth = "1998-03-09";// row.getCell(4).getStringCellValue().trim();
				String area_name = "";
				String street_name = "";
				String address = "";
				String address_proof_no = "";
				String mobileno = "";
				String mailid = "nomail@gmail.com";
				String smartcard = "";
				String box_id = "";

				// MANDATORY
				try {

					switch (row.getCell(0).getCellType()) {
					case STRING:
						casformid = row.getCell(0).getStringCellValue().trim();
						break;
					case NUMERIC:
						casformid = String.valueOf((long) row.getCell(0).getNumericCellValue());
						break;
					default:
						break;
					}

					switch (row.getCell(9).getCellType()) {
					case STRING:
						mobileno = row.getCell(9).getStringCellValue().trim();
						break;
					case NUMERIC:
						mobileno = String.valueOf((long) row.getCell(9).getNumericCellValue());
						break;
					default:
						break;
					}
					if (mobileno.length() != 10) {
						mobileno = "";
					}
					f_name = row.getCell(1).getStringCellValue().trim();
					address = row.getCell(7).getStringCellValue().trim();
				} catch (Exception e) {
					System.out.println(e.getMessage());
				} finally {
				}
				// NON_MANDATORY
				try {
					l_name = row.getCell(2).getStringCellValue().trim();
				} catch (Exception e) {
				} finally {
				}
				try {
					Father_name = row.getCell(3).getStringCellValue().trim();
				} catch (Exception e) {
				} finally {
				}
				try {
					area_name = row.getCell(5).getStringCellValue().trim();
					street_name = row.getCell(6).getStringCellValue().trim();
				} catch (Exception e) {
				} finally {
				}
				int address_proof_type = 0;
				try {
					address_proof_no = String.valueOf((long) row.getCell(8).getNumericCellValue());
					if (address_proof_no.length() == 12) {
						address_proof_type = is.addressproofno;// 5
					} else {
						address_proof_type = is.addressproofdefault;// 2
						address_proof_no = is.initial_value;// 0
					}
				} catch (Exception e) {
					address_proof_type = is.addressproofdefault;// 2
					address_proof_no = is.initial_value;// 0
				} finally {

				}
				if (isinsert) {
					try {

						switch (row.getCell(12).getCellType()) {
						case STRING:
							smartcard = row.getCell(12).getStringCellValue().trim();
							break;
						case NUMERIC:
							smartcard = String.valueOf((long) row.getCell(12).getNumericCellValue());
							break;
						default:
							break;
						}

						switch (row.getCell(13).getCellType()) {
						case STRING:
							box_id = row.getCell(13).getStringCellValue().trim();
							break;
						case NUMERIC:
							box_id = String.valueOf((long) row.getCell(13).getNumericCellValue());
							break;
						default:
							break;
						}

					} catch (Exception e) {
					} finally {
					}

					int smartcardlength = smartcard.length();
					System.out.println("smartcard length==:" + smartcardlength);

					smartcard = c.validateSmartcardLength(smartcard);

					System.out.println("smartcard is ----" + smartcard);

					smartcardList.add(smartcard);

					int checkopCount = c.checkisallocatedtoOperator(smartcard);

					if (checkopCount == 1) {
						result = a.operatorSmartcardAllocation(smartcardList, opid, msoid, password,
								is.true_isallocated, is.false_deallocated);
					}
					smartcardList = new ArrayList<>();

				}

				System.out.println("samrtsize:" + smartcardList.size());

				int areaid = 0;
				int streetid = 0;
//				int checkmobileno = c.checkMobileno(mobileno);
				System.out.println("CHECK MOBILE NUMBER IS NOT EXIST ");
				System.out.println("CHECK MANDATORY FIELDS ARE AVAILABLE ");
				// CHECK MANDATORY FIELDS ARE AVAILABLE
				System.out.println("casformid " + casformid + "address" + address + "   " + mobileno + "     "
						+ smartcard + "      " + box_id);
				if (!casformid.isEmpty() && !f_name.isEmpty() && !address.isEmpty() && !mobileno.isEmpty()
						&& (isinsert ? (!smartcard.isEmpty() && !box_id.isEmpty()) : true)) {

					SubscriberMst object = new SubscriberMst();
					object.setCasformid(casformid);
					object.setCustomername(f_name);
					object.setCustomernamelast(l_name);
					object.setFathername(Father_name);
					object.setDateofbirth(date_of_birth);
					object.setAreaid(areaid);
					object.setStreetid(streetid);
					object.setOperatorid(opid);
					object.setAddress(address);
					object.setMobileno(mobileno);
					object.setIdprooftypeid(6);
					object.setIdproof(is.initial_value);// 0
					object.setAddressprooftypeid(address_proof_type);
					object.setAddressproof(address_proof_no);
					object.setInstalladdress(address);
					object.setLandlineno(mobileno);
					object.setEmail(mailid);
					object.setAreaname(area_name);
					object.setStreetname(street_name);
					object.setIslock(isinsert);// isinert value set islock column
					object.setSmartcard(smartcard);
					object.setBoxid(box_id);
					object.setFormsubmissiondate(Dateformat.getcurrentdatetime());
					subscriber_list.add(object);

				} else {
					System.out.println("Empty");
				}

			} catch (Exception e) {
				result = e.getMessage();
				System.err.println("Exception in row processing: " + e.getMessage());
			}
		}

		if (subscriber_list.size() > 0) {
			result = insertBulkSubscriber(subscriber_list, opid, msoid, password);

		} else {
			result = "Already data is inserted";
		}

		System.out.println("bulk subscriber insert:" + result);
		return result;

	}

	public String insertBulkSubscriber(List<SubscriberMst> subscriberlist, int opid, String msoid, String pswd) {
		String result = "";
		// fetch max count
		int maxcount = c.getMaxSubId();
		for (SubscriberMst s : subscriberlist) {
			int areaid, streetid;
			String smartcard = s.getSmartcard();
			String box_id = s.getBoxid();
			if (!s.getAreaname().isEmpty() || !s.getStreetname().isEmpty()) {

				areaid = c.getAreaIdByareanameopid(s.getAreaname(), opid);
				System.out.println("areaid not empty ===" + areaid);
				streetid = c.getStreetIdByStreetnameAreaid(s.getStreetname(), areaid);
				System.out.println("street id not empty ===" + streetid);

			} else {
				StreetMst as = c.getOneStreetbyoperatorid(opid);
				areaid = as.getAreaid();
				streetid = as.getId();

			}
			System.out.println("areaid ---" + areaid);
			System.out.println("streetid ---" + streetid);
			s.setAreaid(areaid);
			s.setStreetid(streetid);
			String mobileno = s.getMobileno();
			boolean withininsert = s.isIslock();// this field for with insert true or false

			SubscriberMst sub = new SubscriberMst(s.getCasformid(), s.getCustomername(), s.getCustomernamelast(),
					s.getFathername(), s.getDateofbirth(), s.getAreaid(), s.getStreetid(), s.getAddress(),
					s.getMobileno(), s.getIdproof(), s.getIdprooftypeid(), s.getAddressprooftypeid(),
					Dateformat.getCurrentDatetime(), is.initial_double_value, is.initial_integer_value,
					is.false_isdelete, is.true_isactive, s.getAddressproof(), s.getInstalladdress(), s.getLandlineno(),
					s.getEmail(), s.getOperatorid(), s.getFormsubmissiondate(), is.initial_double_value);

			subscribermstRepository.save(sub);// SUBSCRIBER INSERT
			if (sub != null) {
				int subid = c.getMaxSubId();
				String userid = String.valueOf(s.getOperatorid()).concat(String.valueOf(subid));
				String password = generatePassword();
				subscribermstRepository.updateUsernamePassword(userid, password, subid);

				if (withininsert) {

					int checkopCount = c.checkisallocatedtoOperator(smartcard);

					if (checkopCount == 1) {
						result = a.operatorSmartcardAllocationViasub(smartcard, box_id, opid, msoid, pswd,
								is.true_isallocated, is.false_deallocated);
					}
					int sub_id = c.getSubIdByMobileno(mobileno);

					if (c.checkisallocatedtosub(smartcard, opid)) {
						SubscriberMst subscriber = subscribermstRepository.getSubById(sub_id);

						result = a.insert_smartcard(smartcard, box_id, opid, sub_id, is.true_isallocated,
								is.false_deallocated, msoid, pswd, subscriber, is.pin, is.isblock);
						System.out.println(smartcard + " - Smartcard inserted ::: " + result);
					}
				}
			}

		}
		// check count for file data insertion
		int newcount = c.getMaxSubId();
		result = newcount > maxcount ? "File is Uploaded Successfully" : "File Uploaded Failed";
		System.out.println("Bulk insert" + result);
		return result;
	}

	public ResponseEntity<?> getPackagePlanList() {
		Map<String, Integer> responMap = new HashMap<>();
		try {
			List<PackagePlan> list = packageplanRepository.getActivePackagePlanList();
			if (list.size() > 0) {
				for (PackagePlan p : list) {
					responMap.put(p.getPlanname() + "(" + p.getId() + ")", p.getId());
				}

				return ResponseEntity.ok(responMap);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getActiveCasList() {
		Map<String, Integer> responseMap = new HashMap<>();
		try {
			List<CasMaster> list = casmasterRepository.findallisactive();
			if (list.size() > 0) {
				for (CasMaster c : list) {
					responseMap.put(c.getCasname() + "(" + c.getId() + ")", c.getId());
				}

				return ResponseEntity.ok(responseMap);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getSubDetailsBySubId(int subid) {
		SubscriberDTO subdetails = new SubscriberDTO();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));
			}

			subdetails = subscribermstRepository.getSubDetailsBySubId(subid);
			if (subdetails == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber details not available"));
			}
			return ResponseEntity.ok(subdetails);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getSmartcardListBySubId(int subid) {
		List<SmartcardDTO> list = new ArrayList<>();
		try {
			if (subid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Given subscriber is not found"));

			}
			list = subscriberaccountsRepository.getSmartcardListBySubId(subid);
			List<String> smartcardlist = pairhistoryRepository.getSmartcardList();
			List<String> boxidlist = pairhistoryRepository.getBoxidList();
			if (list.isEmpty() || smartcardlist.isEmpty() || boxidlist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
			}
			return ResponseEntity.ok(boxidlist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getSearchDetails(String searchname, String role) {

		if (searchname == null || searchname.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Invalid input: searchname is required"));
		}

		List<SubscriberAccountsDTO> list;
		boolean isReception = role.equals(pt.reception);

		try {
			if (isReception) {
				list = subscriberaccountsRepository.getSearchDetailsForReception("%" + searchname + "%");// showing all
																											// data and
																											// fcas data
			} else {
				// Call the appropriate repository method based on the role
				// Assuming there's a different method for non-reception roles
				list = subscriberaccountsRepository.getSearchDetailsForAll("%" + searchname + "%");// not showing fcas
																									// data
			}

			if (list.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content found"));
			}

			Map<String, String> responseMap = new HashMap<>();
			for (SubscriberAccountsDTO sub : list) {
				String key = String.format("%s**%s**%s**%s**%s", sub.getSmartcard(), sub.getBoxid(), sub.getCusname(),
						sub.getMobile(), sub.getCasformid());
				String value = String.format("%s**%s", sub.getSmartcard(), sub.getSubid());
				responseMap.put(key, value);
			}

			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getQuickOperationDetails(String searchname, String role) {
		try {
			String[] searchdetail = searchname.split("**");
			String smartcard = searchdetail[0];
			int subid = Integer.parseInt(searchdetail[1]);
			boolean isreception = role.equals(pt.reception);

			SubscriberAccounts sub_accounts = new SubscriberAccounts();
			MessageLog msg = new MessageLog();
			SubscriberMst subscriber = new SubscriberMst();
			List<SmartcardPackage> selected_cancel_product = new ArrayList<>();
			PackageDate packdateobj = new PackageDate();
			List<SmartcardDTO> smartcard_list = new ArrayList<>();
			List<SmartcardPackage> selected_manpack_exp = new ArrayList<>();
			List<SmartcardPackage> selected_manpack_notexp = new ArrayList<>();
			List<SmartcardPackage> select_manpack_list = new ArrayList<>();
			List<RechargeLog> rechargelist = new ArrayList<>();
			SubscriberInfo calc_6_0 = new SubscriberInfo();
			PackageMaster pack_obj = new PackageMaster();
			smartcardRecharge smart_info = new smartcardRecharge();

			SubscriberDTO sub_det = subscribermstRepository.getSubDetailsBySubId(subid);
			smartcard_list = subscriberaccountsRepository.getSmartcardListBySubId(subid);
			// check smartcard block status
			if (subscriberaccountsRepository.checkIsblockSmartcard(smartcard)) {
//				blockSmartcarddetails(smartcard);

			} else {
//				showSmartcardDetails(smartcard);
				smart_info = pm.getSmartcardInfo(smartcard, role);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
		return null;
	}

	public ResponseEntity<?> UdateSubscriber(SubscriberEditRequest subreq) {
		try {
			SubscriberMst sub = subscribermstRepository.getSubscriberDetails(subreq.getId());

			int mobilecount = subscribermstRepository.getCountByMobileAndId(subreq.getMobileno(), subreq.getId());
			if (mobilecount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Mobile number is already exists"));
			}
			int casformcount = subscribermstRepository.getCountByCasformId(subreq.getCasformid(), subreq.getId());

			if (casformcount > 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Casformid is already exists"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));

		}
		return null;
	}
}
