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

import com.ridsys.rsms.DTO.BulkOperationDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.RecurringSubscriberDTO;
import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.THREAD.BulkActiveThread;
import com.ridsys.rsms.THREAD.BulkDeactiveThread;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.PackageMaster;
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
			
			//type 1 is total ,type 2 is isrecurring ture and type 3 is isrecurring false

			if (type == 1) {
				if (searchname == null || searchname.equals("")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatorid(operatorid);
				} else {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndSearchname(operatorid,
							"%"+searchname+"%");
				}
			} else {

				boolean isrecurring = type == 2 ? true : false;

				if (searchname == null || searchname.equals("")) {
					list = subscribermstRepository.getRecurringSubscriberListByOperatoridAndIsrecuring(operatorid,
							isrecurring);
				}
				else {
					list = subscribermstRepository
							.getRecurringSubscriberListByOperatoridSearchnameAndIsrecuring(operatorid, "%"+searchname+"%",isrecurring);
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
	public ResponseEntity<?>BulkIsRecurring(List<RecurringSubscriberDTO> recurringlist)
	{
		String result="";
		try
		{
			if(recurringlist.size()>0)
			{
				for(RecurringSubscriberDTO r:recurringlist)
				{
					if(c.UpdateIsRecurringSubscriberAccounts(r.getSmartcard(),r.isIsrecurring()))
							{
						
						
						c.UpdateIsRecurringSmartcardPackage(r.getSmartcard(), r.isIsrecurring());
						
						
						c.UpdateIsRecurringAddonpackage(r.getSmartcard() , r.isIsrecurring());
						
						c.UpdateIsRecurringAlacarte(r.getSmartcard(), r.isIsrecurring());
						
						result="Success";
						
						String remarks=r.isIsrecurring()?"Recuring On":"Recuring Off";
						
						BulkServiceHistory bsh = new BulkServiceHistory(r.getSmartcard(),
								String.valueOf(r.getPackageid()), remarks,
								Dateformat.getcurrentdatetime(), result);
						bulkservicehistoryRepository.save(bsh);
						
							}
					else
					{
						result="Failed";
					}
					
				}
				if (result.contains("Success")) {
					return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
				} else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(result));
				}
				
			}
			else
			{
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("No content"));
			}
			
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
}
