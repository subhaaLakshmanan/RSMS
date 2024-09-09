package com.ridsys.rsms.service.Impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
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

import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.THREAD.BulkActiveThread;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.BulkService;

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

	public ResponseEntity<?> uploadFirsttimeActivation(MultipartFile file, int packageid, int plantype, int type,
			String role, String plan) {
		String result = "";
		if (file != null && !file.isEmpty()) {

			String filepath = c.uploadFileCommon(file, type);
			result = readBulkActivationData(filepath, packageid, type, plantype, plan, role);

		}
		if (result.contains("Success")) {
			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
		}

	}

	public String readBulkActivationData(String filepath, int packageid, int type, int plantype, String plan,
			String role) {
		String result = "";
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForBulkActivation(sheet, packageid, type, plantype, plan, role);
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

	public String processRowsForBulkActivation(Sheet sheet, int packageid, int type, int plantype, String plan,
			String role) {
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
						;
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
									smartcardlist, packageid, plan, plantype, role, type);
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
									smartcardlist, packageid, plan, plantype, role, type);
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
							packageid, plan, plantype, role, type);
					smartcardlist = new ArrayList<>();

				}
				result = "BULK ACTIVATION STARTED,It will update on background!...";

			} else if (type == 2) {
				if (smartcardlist.size() > 0) {

					BulkDeactiveThread bdt = new BulkDeactiveThread("Deactivationthread_set::" + (rownum / 10),
							smartcardlist, packageid, plan, plantype, role, type);
					smartcardlist = new ArrayList<>();

					result = "BULK DEACTIVATION STARTED,It will update on background!...";

				}
			}

		} catch (Exception e) {
			System.out.println("Exception in bulk service IMPL:" + e.getMessage());
		}
		return result;

	}

}
