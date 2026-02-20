package com.ridsys.rsms.service.Impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hamcrest.core.IsSame;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.ActiveExpiryCountDifferenceDTO;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AlacarteDTO;
import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
import com.ridsys.rsms.DTO.AllServiceDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.AsonDateProductwiseSubscriptionDTO;
import com.ridsys.rsms.DTO.BillDTO;
import com.ridsys.rsms.DTO.BlockReportDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.ChannelAgeingDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.DTO.DashboardLcoBoxDTO;
import com.ridsys.rsms.DTO.DashboardNewDTO;
import com.ridsys.rsms.DTO.DashboardNotExpiryDTO;
import com.ridsys.rsms.DTO.DepairDTO;
import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.LcoModelwiseActiveSubCountDTO;
import com.ridsys.rsms.DTO.MailHistoryReportDTO;
import com.ridsys.rsms.DTO.MessageHistoryReporDTO;
import com.ridsys.rsms.DTO.MonthwiseLcoActivationCountDTO;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.DTO.PairedBoxReportDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.ReconcialiationDTO;
import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberBillDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.DTO.SuspendReportDTO;
import com.ridsys.rsms.DTO.TotalReportDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.THREAD.BulkSubscriptionExtendThread;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.ExcelFileGenerator;
import com.ridsys.rsms.comm.PdfFileGeneratorPackageMod;
import com.ridsys.rsms.comm.RefreshHistory;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.DistrictMaster;
import com.ridsys.rsms.models.Model;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.NetworkSmartcard;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.OperatorWalletShare;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.Reconciliationreport;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardStatus;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberPackageHistory;
import com.ridsys.rsms.models.SynchronizationData;
import com.ridsys.rsms.models.TransactionGroupMaster;
import com.ridsys.rsms.models.User;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcard_allocation;
import com.ridsys.rsms.models.userlog;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPackagesRepository;
import com.ridsys.rsms.repository.DepairVcRepository;
import com.ridsys.rsms.repository.DistrictMasterRepository;
import com.ridsys.rsms.repository.FingerprintRepository;
import com.ridsys.rsms.repository.LogRepository;
import com.ridsys.rsms.repository.MailLogRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.ModelRepository;
import com.ridsys.rsms.repository.OperatorInvoiceRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.OperatorWalletShareRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackageMasterUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.ReconcialiationReportRepository;
import com.ridsys.rsms.repository.RepairSmartcardRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RetailerRechargeLogRepository;
import com.ridsys.rsms.repository.ScrollVersionRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardOperatorUpdateHistoryRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberPackageHistoryRepository;
import com.ridsys.rsms.repository.SubscriberRechargeLogRepository;
import com.ridsys.rsms.repository.TransactionGroupMasterRepository;
import com.ridsys.rsms.repository.UserRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.repository.userlogRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.responce.ReconciliationResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

	@Autowired
	private CommonClass c;
	@Autowired
	private ChannelUpdateHistoryRepository channelupdatehistoryRepository;

	@Autowired
	private ComboPacakgeUpdateHistoryRepository combopackupdatehistoryRepository;

	@Autowired
	private PackageMasterRepository packagemasterRepository;

	@Autowired
	private ProductTypeService pt;

	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private OperatorRepository operatorRepository;

	@Autowired
	private RechargeLogRepository rechargelogRepository;

	@Autowired
	private RetailerMasterRepository retailermasterRepository;

	@Autowired
	private ScrollVersionRepository scrollversionRepository;

	@Autowired
	private MailLogRepository maillogRepository;

	@Autowired
	private FingerprintRepository fingerprintRepository;

	@Autowired
	private MessageHistoryRepository messagehisRepository;

	@Autowired
	private SmartcardAllocationRepository smartallocRepository;

	@Autowired
	private SubscriberPackageHistoryRepository subscriberpackhisRepository;

	@Autowired
	private ChannelRepository chanRepository;

	@Autowired
	private PackagesRepository packRepository;

	@Autowired
	private ComboPackagesRepository combopackRepository;

	@Autowired
	private addonpackageRepository addonpackRepository;

	@Autowired
	private ExcelFileGenerator excelfileGenerator;

	@Autowired
	private RefreshHistory refreshHistory;

	@Autowired
	private OperatorWalletShareRepository operatorwalletshareRepository;

	@Autowired
	private SubscriberRechargeLogRepository subscriberrechargelogRepository;

	@Autowired
	private userlogRepository userlogRepository;

	@Autowired
	private ModelRepository modelrepository;

	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;

	@Autowired
	private SmartcardOperatorUpdateHistoryRepository smartopupdateHisRepository;

	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;

	@Autowired
	private RetailerRechargeLogRepository retailerrechargelogRepository;

	@Autowired
	private OperatorInvoiceRepository operatorInvoiceRepository;

	@Autowired
	private BulkServiceHistoryRepository bulkservicehisRepository;

	@Autowired
	private CasMasterRepository casmasterRepository;

	@Autowired
	private PackageMasterUpdateHistoryRepository packmasupdateHisRepository;

	@Autowired
	private DistrictMasterRepository disMasterRepository;

	@Autowired
	private RepairSmartcardRepository repairsmartRepository;

	@Autowired
	private ReconcialiationReportRepository reconreportRepository;

	@Autowired
	private TransactionGroupMasterRepository transgroupmasRepository;

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private DepairVcRepository depairvcRepository;

	@Override
	public ResponseEntity<?> getPackageModificationPdfReport(String fromdate, String todate, int castype, int type,
			int reporttype, HttpServletResponse response) {
		try {

			if (type != 0 && reporttype != 0 && castype != 0) {

				List<PackageModificationDTO> list = c.getPackageModificationReportByFromdateTodateCastype(fromdate,
						todate, castype, type);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("packagemodification report**********");
				System.out.println("fromdate:" + fromdate + "todate:" + todate + "castype:" + castype);
				String casname = casmasterRepository.getCasenameWithoutRcas();
				if (reporttype == 2 && type == 1) {

					excelfileGenerator.getPackageModificationReportXl(msoobj, list, casname, fromdate, todate,
							response);

					return ResponseEntity.ok().build();
//
//					if (list.size() > 0) {
//						return ResponseEntity.ok(list);
//					} else {
//						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
//					}

				}
				if (reporttype == 2 && type == 2) {

					int count = casmasterRepository.getCountWithoutRcas();
					excelfileGenerator.getaddonModificationReportXl(msoobj, list, casname, count, fromdate, todate,
							response);

					return ResponseEntity.ok().build();

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = type == 1
						? "attachment; filename=Package_Modification_Report_" + currentDateTime + ".pdf"
						: "attachment; filename=Addon_Package_Modification_Report_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				String from_date = Dateformat.dmy(fromdate); //// dd-mm-yyyy
				String to_date = Dateformat.dmy(todate); //// dd-mm-yyyy
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.packageModificationPdfReport(msoobj, ip, from_date, to_date, type, list, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			System.out.println("Exception in get Package modification Report service impl:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error generating report: " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getChannelModificationPdfReport(String fromdate, String todate, int reporttype,
			HttpServletResponse response) {

		try {
			if (reporttype != 0) {

				List<ChannelModificationDTO> list = channelupdatehistoryRepository
						.getChannelModificationByFromdateTodate(fromdate, todate);

				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
				}

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("packagemodification report**********");
				System.out.println("fromdate:" + fromdate + "todate:" + todate);

				String from_date = Dateformat.dmy(fromdate); //// dd-mm-yyyy
				String to_date = Dateformat.dmy(todate); //// dd-mm-yyyy
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.channelModificationPdfReport(msoobj, ip, from_date, to_date, list, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get channelmodificationpdfreport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getComboModificationPdfReport(int reporttype, HttpServletResponse response) {
		try {

			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				List<ComboPackageModificationDTO> list = c.getComboModificationPdfReport();
				System.out.println("combo modification report**********");
				if (reporttype == 2) {

//					Map<String, Object> responsemap = c.getComboModificationXlsReport();

					excelfileGenerator.getComboModificationExcel(msoobj, list, c, combopackupdatehistoryRepository,
							response);
					return ResponseEntity.ok().build();

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=COMBO PACKAGE REPORT_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getComboModificationPdfReport(msoobj, ip, list, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in combomodificationpdfreport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getProductwiseHistoricalPackAddonAndAlacarteReport(String fromdate, String todate,
			int producttype, int reporttype, HttpServletResponse response) {
		List<SubscriberPackHistoryDTO> list = new ArrayList<>();
		try {
			System.out.println("producttype:" + producttype + "reprottype:" + reporttype);
			if (producttype != 0 && reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("Historical package addon alacarte report**********");
				list = c.getProductwiseSubscriberReport(producttype, fromdate, todate);
				String title = getpacktitle(producttype);
				System.out.println("title:" + title + "producttype" + producttype);
				if (reporttype == 2) {

					excelfileGenerator.getProductwiseHistoricalPackAddonAndAlacarteExcel(msoobj, list, fromdate, todate,
							title, response);

					return ResponseEntity.ok().build();

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getProductwiseHistoricalPackAddonAndAlacarteReport(msoobj, ip, fromdate, todate, producttype,
						list, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your input");
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getProductwiseHistoricalPackAddonAndAlacarteReport:" + e.getMessage());
		}

	}

	private String getpacktitle(int producttype) {
		String title = "";
		try {
			switch (producttype) {
			case 1:
				title = "Base";
				break;
			case 2:
				title = "Addon";
				break;
			case 3:
				title = "Alacarte";
				break;
			case 4:
				title = "Base_Addon_Alacarte";
				break;
			default:
				title = "No title";
				break;
			}

		} catch (Exception e) {
			System.out.println("Exception in getpacktitle:" + e.getMessage());
		}
		return title;
	}

	@Override
	public ResponseEntity<?> getWeeklyActiveOrDeactiveSubscriptionReport(int month, int year, int datetype,
			boolean type, int reporttype, HttpServletResponse response) {
		List<WeeklySubscriptionDTO> list = new ArrayList<>();
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("Weekly active or deactive subscription report**********");

				System.out.println("datetype:" + datetype + "month:" + month + "year" + year);
				String todate = c.getEnddatebyType(datetype, month, year);

				System.out.println("todate:*****" + todate);
				list = type ? packagemasterRepository.getWeeklyActiveySubscriberReport(todate)
						: packagemasterRepository.getWeeklyDeactiveySubscriberReport(todate);
				String title = "";
				if (type) {
					title = "WEEKLY_ACTIVE_SUBSCRIPTION_REPORT";
				} else {
					title = "WEEKLY_DEACTIVE_SUBSCRIPTION_REPORT";
				}
				String heading = getweeklyheading(type);
				if (reporttype == 2)// xls report
				{

					todate = Dateformat.dmy1(todate);
					excelfileGenerator.getWeeklyActiveOrDeactiveSubscriptionExcel(msoobj, list, month, year, type,
							todate, title, heading, response, datetype, packagemasterRepository);
					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getWeeklyActiveOrDeactiveSubscriptionReport(msoobj, ip, todate, list, type, heading, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getWeeklyActiveOrDeactiveSubscriptionReport:" + e.getMessage());
		}
	}

	private String getweeklyheading(boolean type) {
		String heading = "";
		try {

			if (type) {
				heading = "WEEKLY ACTIVE SUBSCRIPTION REPORT";
			} else {
				heading = "WEEKLY DEACTIVE SUBSCRIPTION REPORT";
			}

		} catch (Exception e) {
			System.out.println("Exception in getweeklytitle" + e.getMessage());
		}
		return heading;
	}

	private String getondateheading(boolean type) {
		String heading = "";
		try {

			if (type == true) {
				heading = "As On Date Active Subscription History";
			} else {
				heading = "As On Date Deactive Subscription History";
			}

		} catch (Exception e) {
			System.out.println("Exception in getondateheading" + e.getMessage());
		}
		return heading;
	}

	private String getondatetitle(boolean type) {
		String title = "";
		try {

			if (type == true) {
				title = "As_On_Date_Active_Subscription_History";
			} else {
				title = "As_On_Date_Deactive_Subscription_History";
			}

		} catch (Exception e) {
			System.out.println("Exception in getondatetitle" + e.getMessage());
		}
		return title;
	}

	@Override
	public ResponseEntity<?> asOnDateBaseActiveOrDeactiveSubscriptionReport(int operatorid, String date, boolean type,
			int reporttype, String role, int castype, HttpServletResponse response) {
		List<AsonDateActiveOrDeactiveSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {

				boolean isreception = role.equals(pt.reception);
				list = c.getasondateActiveOrDeactiveSubscriptionReport(isreception, operatorid, type, date, castype);
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				String operatorname = c.getoperatorname(operatorid);
				System.out.println("As on date active or deactive subscription report**********");
				String heading = getondateheading(type);
				List<AddonPackageSubscriptionDTO> addonlist = new ArrayList<>();
				String title = getondatetitle(type);

				if (reporttype == 2) {

					excelfileGenerator.asOnDateBaseActiveOrDeactiveSubscriptionExcel(msoobj, date, list, addonlist,
							type, operatorname, operatorid, heading, title, response);
					return ResponseEntity.ok().build();

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);

				exporter.asOnDateBaseActiveOrDeactiveSubscriptionReport(msoobj, date, list, type, operatorname,
						operatorid, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in asOnDateBaseActiveOrDeactiveSubscriptionReport:" + e.getMessage());
		}
	}

	public ResponseEntity<?> asOnDateAddonActiveOrDeactiveSubscriptionReport(int operatorid, String date, boolean type,
			int reporttype, String role, int castype, HttpServletResponse response) {
		List<AddonPackageSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {
				boolean isreception = role.equalsIgnoreCase(is.rolereception);
				list = c.getasondateAddonpackageSubscriptionReport(date, operatorid, type, isreception, castype);
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("As on date active or deactive addon subscription report**********");
				String operatorname = c.getoperatorname(operatorid);
				List<AsonDateActiveOrDeactiveSubscriptionDTO> baselist = new ArrayList<>();
				String heading = getondateheading(type);
				String title = getondatetitle(type);
				if (reporttype == 2) {
					if (list.size() > 0) {

						excelfileGenerator.asOnDateBaseActiveOrDeactiveSubscriptionExcel(msoobj, date, baselist, list,
								type, operatorname, operatorid, heading, title, response);
						return ResponseEntity.ok().build();

					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);

				exporter.asOnDateAddonActiveOrDeactiveSubscriptionReport(msoobj, date, list, type, operatorname,
						operatorid, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in asOnDateAddonActiveOrDeactiveSubscriptionReport:" + e.getMessage());
		}
	}

	public ResponseEntity<?> asOnDateAlacarteActiveOrDeactiveSubscriptionReport(String date, boolean type,
			int reporttype, String role, int castype, HttpServletResponse response) {
		List<AlacarteSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {
				boolean isreception = role.equalsIgnoreCase(is.rolereception);
				list = c.getAsondateAlacarteReport(type, date, isreception, castype);
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("As on date active or deactive subscription report**********");
				String title = "";
				if (type) {
					title = "As_On_Date_Alacarte_Active_Subscription_History";
				} else {
					title = "As_On_Date_Alacarte_Deactive_Subscription_History";
				}
				if (reporttype == 2) {

					excelfileGenerator.asOnDateAlacarteActiveOrDeactiveSubscriptionExcel(msoobj, date, list, type,
							title, response);
					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);

				exporter.asOnDateAlacarteActiveOrDeactiveSubscriptionReport(msoobj, date, list, type, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> asOnDateAllProductActiveOrDeactiveSubscriptionReport(String date, int operatorid,
			boolean type, int reporttype, String role, HttpServletResponse response) {
		List<AsonDateProductwiseSubscriptionDTO> allproductlist = new ArrayList<>();
		try {
			if (reporttype != 0) {
				boolean isreception = role.equalsIgnoreCase(is.rolereception);
				allproductlist = c.getAsondateAllProductReport(type, date, operatorid, 0, isreception);// 0 is castype
																										// all
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				String operatorname = c.getoperatorname(operatorid);

				System.out.println("As on date active or deactive all product subscription report**********");
				String heading = "";
				if (type == true) {
					heading = "As On Date Active Subscription History";
				} else {
					heading = "As On Date Deactive Subscription History";
				}

				String title = getondatetitle(type);
				if (reporttype == 2) {

					excelfileGenerator.asOnDateAllProductActiveOrDeactiveSubscriptionExcel(msoobj, date, allproductlist,
							operatorname, operatorid, heading, title, response);
					return ResponseEntity.ok().build();

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);

				exporter.asOnDateAllProductActiveOrDeactiveSubscriptionReport(msoobj, date, allproductlist, type,
						operatorid, operatorname, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getDashboardPdfReport(int type, int reporttype, String role,
			HttpServletResponse response) {
		try {
			if (reporttype != 0 && type != 0) { // for xls report
				boolean isReception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("dashboard active subscriber report**********");

				// Switch case refactored with common method for response handling
				switch (type) {
				case 1: // active subscriber dashboard report
				case 2: // deactive
				case 3: // new subscriber
				case 4: // active subscription
				case 5: // expiry subscription
				case 6: // block
				case 7: // base
				case 8: // addon
				case 9: // pay channel
				case 10: // fta channel
				case 11: // box in mso hand
				case 12: // box in lco hand
				case 13: // box in customer hand
				case 14:// inventory total smartcard
					return handleReportGeneration(type, reporttype, isReception, msoobj, ip, response);
				default:
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Invalid report type"));
				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your reporttype and type value"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getDashboardPdfReport: " + e.getMessage());
		}
	}

	private ResponseEntity<?> handleReportGeneration(int type, int reporttype, boolean isReception, MsoMaster msoobj,
			String ip, HttpServletResponse response) {
		List<?> list = getReportList(type, isReception);
		int count = list.size();
		System.out.println("count:" + count);
		if (reporttype == 2) {
			if (list.size() > 0) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} else {
			String reportTitle = getReportTitle(type);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getDashboardPdfReport(type, msoobj, ip, reportTitle, isReception, count, response);
			return ResponseEntity.ok().build();
		}
	}

	private List<?> getReportList(int type, boolean isReception) {
		switch (type) {
		case 1:// active
			return isReception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
					: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);
		case 2:// deactive
			return isReception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
					: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);
		case 3:// new subscriber
			return isReception ? subscribermstRepository.getDashboardReceptionNewReport()
					: subscribermstRepository.getDashboardAllNewReport();
		case 4:// active subscription
			return isReception ? subscribermstRepository.getDashboardReceptionNotExpiryReport()
					: subscribermstRepository.getDashboardAllNotExpiryReport();
		case 5:// expired subscription
			return isReception ? subscribermstRepository.getDashboardReceptionExpiryReport()
					: subscribermstRepository.getDashboardAllExpiryReport();
		case 6:// block
			return isReception ? subscribermstRepository.getDashboardReceptionBlockReport()
					: subscribermstRepository.getDashboardAllBlockReport();
		case 7:// base
			return isReception ? packagemasterRepository.getDashboardReceptionBaseReport()
					: packagemasterRepository.getDashboardAllBaseReport();
		case 8:// addon
			return isReception ? packagemasterRepository.getDashboardReceptionAddonReport()
					: packagemasterRepository.getDashboardAllAddonReport();
		case 9:// pay channel
			return packagemasterRepository.getDashboardPayChannelReport();
		case 10:// fta channel
			return packagemasterRepository.getDashboardFTAChannelReport();
		case 11:// box in mso
			return isReception ? subscribermstRepository.getDashboardReceptionMsoBoxReport()
					: subscribermstRepository.getDashboardAllMsoBoxReport();
		case 12:// box in lco
			return isReception ? subscribermstRepository.getDashboardReceptionLcoBoxReport()
					: subscribermstRepository.getDashboardAllLcoBoxReport();
		case 13:// box in customer end
			return isReception ? subscribermstRepository.getDashboardReceptionCustomerBoxReport()
					: subscribermstRepository.getDashboardAllCustomerBoxReport();

		case 14:// total inventory
			return isReception ? subscribermstRepository.getDashboardReceptionInventroyReport()
					: subscribermstRepository.getDashboardAllInventroyReport();
		default:
			throw new IllegalArgumentException("Invalid report type");
		}
	}

	private String getReportTitle(int type) {
		switch (type) {
		case 1:
			return "ACTIVE STB's";
		case 2:
			return "DEACTIVE STB's";
		case 3:
			return "NEW STB's";
		case 4:
			return "ACTIVE SUBSCRIPTION";
		case 5:
			return "EXPIRED SUBSCRIPTION";
		case 6:
			return "BLOCKED SUBSCRIBER";
		case 7:
			return "BASE PACKAGES";
		case 8:
			return "ADDON PACKAGES";
		case 9:
			return "PAY CHANNELS";
		case 10:
			return "FTA CHANNELS";
		case 11:
			return "BOX IN MSO HAND";
		case 12:
			return "BOX IN LCO HAND";
		case 13:
			return "BOX IN CUSTOMER HAND";
		case 14:
			return "TOTAL BOX IN INVENTORY";
		default:
			throw new IllegalArgumentException("Invalid report type");
		}
	}

	private String getOperatorDashboardReportTitle(int type) {
		switch (type) {
		case 1:
			return "Total Smartcard Connection Report";
		case 2:
			return "Active Smartcard Connection Report";
		case 3:
			return "Expired Smartcard Connection Reports";
		case 4:
			return "New Smartcard Report";
		case 5:
			return "Block Smartcard  Report";
		case 6:
			return "Box In Hand  Report";
		case 7:
			return "Total Smartcard  Report";
		case 8:
			return "LCO RECHARGE REPORT";
		case 9:
			return "LCO WISE RETAILER REPORT";
		case 10:
			return "CANCEL SUBSCRIPTION REPORT ";
		case 11:
			return "PRODUCTWISE CURRENT COUNT";
		case 12:
			return "AREAWISE CONECTION COUNT REPORT ";
		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	public ResponseEntity<?> getOperatorDashboardPdfReport(int type, int reporttype, String role, int operatorid,
			String yearmonth, String fromdate, String todate, String username, HttpServletResponse response) {
		try {

			int month = 0;
			int year = 0;
			int useragent = c.getUseragentByRole(role);
			boolean isoperator = role.equals(is.operator);
			boolean isdistributor = c.checkDistributor(operatorid);
			if (reporttype == 0 && type == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check reporttype and type value"));
			}
			boolean isReception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			if (type == 8) {
				if (yearmonth == null || yearmonth.isEmpty()) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check month and year value"));
				}
				String[] yearm = yearmonth.split("-");
				year = Integer.valueOf(yearm[0]);
				month = Integer.valueOf(yearm[1]);
				System.out.println("year:" + year + "month:" + month);

			}
			if (type == 10) {
				if (fromdate == null || todate == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check fromdate and todate value"));
				}
			}
			if (type == 11 && reporttype == 2) {
				Map<String, Object> productresponse = c.getproductwiseSubReport(operatorid);
				if (productresponse.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));

				}
				return ResponseEntity.ok(productresponse);
			}
			if (type == 12 && reporttype == 2) {

				String opname = c.getoperatorname(operatorid);
				String title = getOperatorDashboardReportTitle(type);
//				Map<String, Object> arearesponse = c.getAreaWiseOpReport(operatorid);
//				if (arearesponse.isEmpty()) {
//					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
//
//				}
//				return ResponseEntity.ok(arearesponse);

				excelfileGenerator.getAreawiseExcelReport(msoobj, title, opname, operatorid, c, response);
				return ResponseEntity.ok().build();

			}

			System.out.println("dashboard active subscriber report**********");

			// Switch case refactored with common method for response handling
			switch (type) {
			case 1: // connection
			case 2: // not expiry
			case 3: // expiry
			case 4: // new
			case 5: // block
			case 6: // box in hand
			case 7: // total box
			case 8:// recharge report
			case 9:// retailer report
			case 10:// cancel subscription
			case 11:// product wise
			case 12:// area wise
				return handleOperatorDashboardReportGeneration(type, reporttype, isReception, msoobj, ip, operatorid,
						month, year, fromdate, todate, useragent, isoperator, username, response, isdistributor, role);
			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid report type"));
			}

		} catch (Exception e) {
			System.out.println("Exception in getoperatorDashboardPdfReport" + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Exception in getOperatorDashboardPdfReport: " + e.getMessage());
		}
	}

	private ResponseEntity<?> handleOperatorDashboardReportGeneration(int type, int reporttype, boolean isReception,
			MsoMaster msoobj, String ip, int operatorid, int month, int year, String fromdate, String todate,
			int useragent, boolean isoperator, String username, HttpServletResponse response, boolean isdistributor,
			String role) {
		List<?> valuelist = c.getOpDashboardReportList(type, isReception, operatorid, month, year, fromdate, todate,
				useragent, isoperator, username, isdistributor, role);
		int count = valuelist.size();
		System.out.println("count:" + count);
		if (reporttype == 2) {
			if (valuelist.size() > 0) {
				return ResponseEntity.ok(valuelist);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
		} else {
			String reportTitle = getOperatorDashboardReportTitle(type);
			String opname = c.getoperatorname(operatorid);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getOperatorDashboardPdfReport(type, msoobj, ip, reportTitle, isReception, count, valuelist, opname,
					operatorid, isoperator, response);
			return ResponseEntity.ok().build();
		}
	}

	public ResponseEntity<?> getAllServiceHistoryReport(String fromdate, String todate, int reporttype,
			String smartcard, HttpServletResponse response) {
		List<AllServiceDTO> servicelist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your inputs");
			}
			System.out.println("fromdate:" + fromdate + "todate:" + todate + "smartcard:" + smartcard);
			if (fromdate != null && todate != null && smartcard != null && !smartcard.equals("null")) {
				System.out.println("******" + smartcard);
				servicelist = smartcardpackageRepository.getAllServiceReportBySmartcardFromdateAndTodate(smartcard,
						fromdate, todate);
			}
			if ((smartcard == null || smartcard.equals("null")) && fromdate != null && todate != null) {
				System.out.println("first fromdate:" + fromdate + "todate:" + todate + "smartcard:" + smartcard);
				servicelist = smartcardpackageRepository.getAllServiceReportByFromdateTodate(fromdate, todate);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("allservice report**********");
			String title = "ALL_SERVICE_REPORT";
			if (reporttype == 2) {

				excelfileGenerator.getAllServiceHistoryExcel(msoobj, servicelist, fromdate, todate, smartcard, title,
						response);

				return ResponseEntity.ok().build();

			}
			if (reporttype == 3) {
				if (servicelist.isEmpty()) {

					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

				return ResponseEntity.ok(servicelist);
			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getAllServiceHistoryReportPdf(msoobj, servicelist, fromdate, todate, smartcard, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getAllServiceHistoryReport: " + e.getMessage());
		}
	}

	public ResponseEntity<?> GetTotalSmartcardReport(int reporttype, String role, HttpServletResponse response) {
		List<TotalReportDTO> totalsmartlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your inputs");
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
			totalsmartlist = isreception ? subscribermstRepository.getTotalSmartcardReportReception()
					: subscribermstRepository.getTotalSmartcardReportAll();

			String title = "Total_Smartcard";
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Totalsmartcard report**********");
			if (reporttype == 2) {

				excelfileGenerator.GetTotalSmartcardExcel(msoobj, totalsmartlist, title, response);

				return ResponseEntity.ok().build();

			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getTotalSmartcardReportPdf(msoobj, ip, totalsmartlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in GetTotalSmartcardReport: " + e.getMessage());
		}
	}

	public ResponseEntity<?> GetPairedSmartcardReport(int reporttype, HttpServletResponse response) {
		List<PairedBoxReportDTO> pairedlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your inputs");
			}
			pairedlist = subscribermstRepository.getAllPairedBoxReport();
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("paired report**********");
			String title = "PAIRED_BOX_AND_SMARTCARD_REPORT";
			if (reporttype == 3) {
				if (pairedlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

				return ResponseEntity.ok(pairedlist);
			}
			if (reporttype == 2) {

				excelfileGenerator.GetPairedSmartcardExcel(msoobj, pairedlist, title, response);

				return ResponseEntity.ok().build();

			}
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getPairedSmartcardReportPdf(msoobj, pairedlist, response);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in GetPairedSmartcardReport: " + e.getMessage());
		}
	}

	public ResponseEntity<?> GetBlockSmartcardReport(int reporttype, HttpServletResponse response) {
		List<BlockReportDTO> blocklist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your inputs");
			}
			blocklist = subscribermstRepository.getAllBlockReport();
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Blocksmartcard report**********");
			String title = "BLOCKED_LIST_REPORT";

			if (reporttype == 3) {
				if (blocklist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

				return ResponseEntity.ok(blocklist);

			}
			if (reporttype == 2) {

				excelfileGenerator.GetBlockSmartcardExcel(msoobj, blocklist, title, response);
				return ResponseEntity.ok().build();

			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getBlockSmartcardReportPdf(msoobj, ip, blocklist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in GetBlockSmartcardReport: " + e.getMessage());
		}
	}

	public ResponseEntity<?> GetAsonDateSuspendReport(int reporttype, String date, String role,
			HttpServletResponse response) {
		List<SuspendReportDTO> suspendlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
			suspendlist = isreception ? subscribermstRepository.getSuspendReportReception(date)
					: subscribermstRepository.getSuspendReportAll(date);
			if (reporttype == 2) {
				if (suspendlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(suspendlist);

			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("asondate suspend report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getAsonDateSuspendReportPdf(msoobj, ip, date, "", suspendlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetSuspendReportByDuration(int reporttype, String fromdate, String todate, String role,
			HttpServletResponse response) {
		List<SuspendReportDTO> suspendlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
			suspendlist = isreception
					? subscribermstRepository.getSuspendHisReportReceptionFromdateTodate(fromdate, todate)
					: subscribermstRepository.getSuspendHisReportAllFromdateTodate(fromdate, todate);
			System.out.println("listsize:" + suspendlist.size());
			if (reporttype == 2) {
				if (suspendlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(suspendlist);

			}
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("duration suspend report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getAsonDateSuspendReportPdf(msoobj, ip, fromdate, todate, suspendlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetSuspendHistoryReport(int reporttype, String fromdate, String todate, String smartcard,
			String role, HttpServletResponse response) {
		List<SuspendReportDTO> suspendlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
			if (smartcard != null && !smartcard.equals("null") && fromdate != null && todate != null) {
				suspendlist = isreception
						? subscribermstRepository.getSuspendHisReportReceptionSmartcardFromdateTodate(fromdate, todate,
								smartcard)
						: subscribermstRepository.getSuspendHisReportAllSmartcardFromdateTodate(fromdate, todate,
								smartcard);
			} else {
				suspendlist = isreception
						? subscribermstRepository.getSuspendHisReportReceptionFromdateTodate(fromdate, todate)
						: subscribermstRepository.getSuspendHistoryReportFrAndToDate(fromdate, todate);
			}
			if (reporttype == 2) {
				if (suspendlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(suspendlist);

			}
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("duration suspend report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getAsonDateSuspendReportPdf(msoobj, ip, fromdate, todate, suspendlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetScrollHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response) {
		List<ScrollHistoryReportDTO> scrolllist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			scrolllist = scrollversionRepository.getScrollHistoryReportByFromdateTodate(fromdate, todate);
			if (reporttype == 2) {
				if (scrolllist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(scrolllist);

			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("scroll history report**********");
			String title = getHistoryReportTitle(pt.basetype);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getHistoryReportPdf(msoobj, ip, scrolllist, fromdate, todate, pt.basetype, title, response);// this
																													// is
																													// used
																													// for
																													// mail
																													// and
																													// finger
																													// print
																													// so
																													// pass
																													// type
																													// value
																													// 1

			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetMailHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response) {
		List<MailHistoryReportDTO> mailhistory = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			mailhistory = maillogRepository.getMailHistoryByFromdateTodate(fromdate, todate);
			if (reporttype == 2) {
				if (mailhistory.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(mailhistory);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("mail history report**********");
			String title = getHistoryReportTitle(pt.addontype);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getHistoryReportPdf(msoobj, ip, mailhistory, fromdate, todate, pt.addontype, title, response);// type
																													// 2
																													// for
																													// mail
																													// history
																													// report
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetFingerPrintHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response) {
		List<FingerprintHistoryReportDTO> fphistory = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			fphistory = fingerprintRepository.getFingerprintReportByFromdateTodate(fromdate, todate);
			if (reporttype == 2) {
				if (fphistory.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(fphistory);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("fingerprint history report**********");
			String title = getHistoryReportTitle(pt.channeltype);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getHistoryReportPdf(msoobj, ip, fphistory, fromdate, todate, pt.channeltype, title, response);// type
																													// 3
																													// for
																													// finger
																													// print
																													// history

			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetMessageHistoryReport(int reporttype, String fromdate, String todate,
			HttpServletResponse response) {
		List<MessageHistoryReporDTO> messagelist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			messagelist = messagehisRepository.getMessageHistoryByFromdateTodate(fromdate, todate);
			if (reporttype == 2) {
				if (messagelist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(messagelist);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("message history report**********");
			String title = getHistoryReportTitle(4);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			// type 4 for message history report
			exporter.getHistoryReportPdf(msoobj, ip, messagelist, fromdate, todate, 4, title, response);

			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetNetworkSmartcardCountReport(int reporttype, String date, String role,
			HttpServletResponse response) {
		Map<String, Integer> responsemap = new HashMap<>();
		try {

			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;

			SmartcardStatus ss = c.getNetworkCount(is.initial_integer_value, isreception, date);
			if (ss != null) {
				responsemap.put("totalcount", ss.getAcount() + ss.getDcount());
				responsemap.put("activecount", ss.getAcount());
				responsemap.put("deactivecount", ss.getDcount());
				responsemap.put("notexpiry", ss.getNotexpirycount());
				responsemap.put("expiry", ss.getExpirycount());
				responsemap.put("block", ss.getBlockcount());

			}

			if (reporttype == 2) {
				if (responsemap.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(responsemap);
			}
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=Network" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Network count report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getNetworkCountReportPdf(msoobj, ip, date, ss, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> GetNetworkSmartcardCountOperatorwiseReport(int reporttype, String date, String role,
			HttpServletResponse response) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;

			NetworkSmartcard ns = c.getOperatorwiseNetworkcount(isreception, date);
			if (ns != null) {
				responsemap.put("totalcount", ns.getTacount() + ns.getTdcount());
				responsemap.put("activecount", ns.getTacount());
				responsemap.put("deactivecount", ns.getTdcount());
				responsemap.put("notexpiry", ns.getTnotexpirycount());
				responsemap.put("expiry", ns.getTexpirycount());
				responsemap.put("block", ns.getTblockcount());
				responsemap.put("operatorlist", ns.getSmartcardstatus());

			}

			if (reporttype == 2) {
				if (responsemap.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(responsemap);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Network oount operatoriwse report**********");

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getNetworkCountOperatorwiseReportPdf(msoobj, ip, date, ns, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> GetNetworkSmartcardStatusCountReport(int reporttype, String date,
			HttpServletResponse response) {
		Map<String, Object> responsemap = new HashMap<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			date = date + is.endtime;
			List<SmartcardAllocationDTO> active = smartallocRepository.getNetworkActivecount(date);
			List<SmartcardAllocationDTO> deactive = smartallocRepository.getNetworkDectivecount(date);
			System.out.println("activelist:" + active.size());
			System.out.println("deactive:" + deactive.size());

			responsemap.put("activecount", active);
			responsemap.put("deactivecount", deactive);
			if (reporttype == 2) {
				if (responsemap.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(responsemap);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Network status report**********");
			String title = getHistoryReportTitle(4);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getNetworkStatusCountReportPdf(msoobj, ip, date, active, deactive, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private String getHistoryReportTitle(int type) {
		switch (type) {
		case 1:
			return "SCROLL HISTORY REPORT";
		case 2:
			return "MAIL HISTORY REPORT";
		case 3:
			return "FINGER PRINT HISTORY REPORT";
		case 4:
			return "MESSAGE HISTORY REPORT";

		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	private String calculateDate(int year, int month, int day) {
		return String.format("%d-%02d-%02d", year, month, day);
	}

	private List<OverallReportDTO> fetchBasePackageList(int selectDate, String sdate, String s1date, String s2date,
			String s3date) {
		switch (selectDate) {
		case 4:
			return getLastWeekOverAllProductReport(1, sdate, s1date, s2date, s3date);
		case 3:
			return getThirdWeekOverAllProductReport(1, sdate, s1date, s2date);
		case 2:
			return getSecondWeekOverAllProductReport(1, sdate, s1date);
		default:
			return getFirstWeekOverAllProductReport(1, sdate);
		}
	}

	private List<OverallReportDTO> fetchAddonPackages(int selectDate, String sdate, String s1date, String s2date,
			String s3date) {
		List<PackageMaster> addonPackages = packagemasterRepository.getAddonpackageList(2);

		List<OverallReportDTO> reportDTOList = new ArrayList<>();

		addonPackages.forEach(packageMaster -> {
			OverallReportDTO dto = new OverallReportDTO();
			dto.setCasproductid(packageMaster.getReferenceid());
			dto.setProductname(packageMaster.getProductname());
			dto.setCasname(c.getCasName(packageMaster.getCastype()));

			// Calculate W1 and Average for the first week
			int count1 = getAddOnPackageCount(packageMaster.getId(), sdate, packageMaster.getCastype());
			dto.setW1(count1);
			dto.setAvg(count1);

			// Calculate W2 and update Average for the second week if applicable
			if (selectDate >= 2) {
				int count2 = getAddOnPackageCount(packageMaster.getId(), s1date, packageMaster.getCastype());
				dto.setW2(count2);
				dto.setAvg(Math.round((count1 + count2) / 2));
			}

			// Calculate W3 and update Average for the third week if applicable
			if (selectDate >= 3) {
				int count3 = getAddOnPackageCount(packageMaster.getId(), s2date, packageMaster.getCastype());
				dto.setW3(count3);
				dto.setAvg(Math.round((count1 + dto.getW2() + count3) / 3));
			}

			// Calculate W4 and update Average for the fourth week if applicable
			if (selectDate == 4) {
				int count4 = getAddOnPackageCount(packageMaster.getId(), s3date, packageMaster.getCastype());
				dto.setW4(count4);
				dto.setAvg(Math.round((count1 + dto.getW2() + dto.getW3() + count4) / 4));
			}

			reportDTOList.add(dto);
		});

		return reportDTOList;
	}

	private List<OverallReportDTO> fetchAlacartePackages(int selectDate, String sdate, String s1date, String s2date,
			String s3date) {
		switch (selectDate) {
		case 4:
			return getLastWeekAlacarteData(3, sdate, s1date, s2date, s3date);
		case 3:
			return getThirdWeekAlacarteData(3, sdate, s1date, s2date);
		case 2:
			return getSecondWeekAlacarteData(3, sdate, s1date);
		default:
			return getFirstWeekAlacarteData(3, sdate);
		}
	}

	private Comparator<OverallReportDTO> getComparator(int selectDate) {
		return (p1, p2) -> {
			switch (selectDate) {
			case 4:
				return Integer.compare(p2.getW4(), p1.getW4());
			case 3:
				return Integer.compare(p2.getW3(), p1.getW3());
			case 2:
				return Integer.compare(p2.getW2(), p1.getW2());
			default:
				return Integer.compare(p2.getW1(), p1.getW1());
			}
		};
	}

	public List<OverallReportDTO> getSecondWeekOverAllProductReport(int type, String date1, String date2) {
		List<Object[]> results = packagemasterRepository.findWeekOverallProductReport(type, date1);

		List<OverallReportDTO> reportList = new ArrayList<>();
		for (Object[] result : results) {
			OverallReportDTO ovb = new OverallReportDTO();
			ovb.setCasproductid((Integer) result[0]); // sph.new_package_id
			ovb.setProductname((String) result[1]); // pm.product_name
			ovb.setCasname((String) result[2]); // cm.cas_name

			int count1 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date1);
			int count2 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date2);
			ovb.setW1(count1);
			ovb.setW2(count2);
			ovb.setAvg((count1 + count2) / 2);

			reportList.add(ovb);
		}
		return reportList;
	}

	public List<OverallReportDTO> getFirstWeekOverAllProductReport(int type, String date1) {
		List<Object[]> results = packagemasterRepository.findWeekOverallProductReport(type, date1);
		System.out.println("resultfirstweek:" + results);
		List<OverallReportDTO> reportList = new ArrayList<>();
		for (Object[] result : results) {
			OverallReportDTO dto = new OverallReportDTO();
			dto.setCasproductid((Integer) result[0]); // sph.new_package_id
			dto.setProductname((String) result[1]); // pm.product_name
			dto.setCasname((String) result[2]); // cm.cas_name

			int count1 = packagemasterRepository.countByPackageIdAndDate(dto.getCasproductid(), date1);
			dto.setW1(count1);
			dto.setAvg(count1);
			reportList.add(dto);
		}

		return reportList;
	}

	public List<OverallReportDTO> getThirdWeekOverAllProductReport(int type, String date1, String date2, String date3) {
		List<Object[]> results = packagemasterRepository.findWeekOverallProductReport(type, date3);

		List<OverallReportDTO> reportList = new ArrayList<>();
		for (Object[] result : results) {
			OverallReportDTO dto = new OverallReportDTO();
			dto.setCasproductid((Integer) result[0]); // sph.new_package_id
			dto.setProductname((String) result[1]); // pm.product_name
			dto.setCasname((String) result[2]); // cm.cas_name

			int count1 = packagemasterRepository.countByPackageIdAndDate(dto.getCasproductid(), date1);
			int count2 = packagemasterRepository.countByPackageIdAndDate(dto.getCasproductid(), date2);
			int count3 = packagemasterRepository.countByPackageIdAndDate(dto.getCasproductid(), date3);

			dto.setW1(count1);
			dto.setW2(count2);
			dto.setW3(count3);
			dto.setAvg((count1 + count2 + count3) / 3);
			reportList.add(dto);
		}

		return reportList;
	}

	public List<OverallReportDTO> getLastWeekOverAllProductReport(int type, String date1, String date2, String date3,
			String date4) {
		List<Object[]> results = packagemasterRepository.findWeekOverallProductReport(type, date3);

		List<OverallReportDTO> reportList = new ArrayList<>();
		for (Object[] result : results) {
			OverallReportDTO ovb = new OverallReportDTO();
			ovb.setCasproductid((Integer) result[0]); // sph.new_package_id
			ovb.setProductname((String) result[1]); // pm.product_name
			ovb.setCasname((String) result[2]); // cm.cas_name

			int count1 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date1);
			int count2 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date2);
			int count3 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date3);
			int count4 = packagemasterRepository.countByPackageIdAndDate(ovb.getCasproductid(), date4);

			ovb.setW1(count1);
			ovb.setW2(count2);
			ovb.setW3(count3);
			ovb.setW4(count4);
			ovb.setAvg((count1 + count2 + count3 + count4) / 4);

			reportList.add(ovb);
		}
		return reportList;
	}

	public int getAddOnPackageCount(int packageId, String date, int casType) {
		try {
			return packagemasterRepository.getAddOnPackageCount(packageId, date, casType);
		} catch (Exception e) {
			System.out.println("Exception while fetching AddOnPackageCount: " + e.getMessage());
			return 0;
		}
	}

	public List<OverallReportDTO> getSecondWeekAlacarteData(int type, String wdate1, String wdate2) {

		List<OverallReportDTO> reportDTOList = new ArrayList<>();
		try {
			List<Object[]> results = packagemasterRepository.getSecondWeekAlacarteData(type, wdate1, wdate2);
			for (Object[] row : results) {
				OverallReportDTO dto = new OverallReportDTO();

				// Map query results to DTO fields
				dto.setW1((Integer) row[0]); // First week's count
				dto.setW2((Integer) row[1]); // Second week's count
				dto.setCasproductid((Integer) row[2]); // Package ID
				dto.setProductname((String) row[3]); // Product name
				dto.setCasname((String) row[4]); // CAS name

				// Calculate average for the two weeks
				int avg = (dto.getW1() + dto.getW2()) / 2;
				dto.setAvg(avg);

				reportDTOList.add(dto);
			}
		} catch (Exception e) {
			System.out.println("Exception in getSecondWeekAlacarteData" + e.getMessage());

		}
		return reportDTOList;
	}

	public List<OverallReportDTO> getThirdWeekAlacarteData(int type, String wdate1, String wdate2, String wdate3) {

		List<OverallReportDTO> reportDTOList = new ArrayList<>();
		try {

			List<Object[]> result = packagemasterRepository.getThirdWeekAlacarteData(type, wdate1, wdate2, wdate3);
			for (Object[] row : result) {
				OverallReportDTO dto = new OverallReportDTO();
				dto.setW1((Integer) row[0]); // First week's count
				dto.setW2((Integer) row[1]); // Second week's count
				dto.setW3((Integer) row[5]); // Third week's count
				dto.setCasproductid((Integer) row[2]); // Package ID
				dto.setProductname((String) row[3]); // Product name
				dto.setCasname((String) row[4]); // CAS name
				int avg = (dto.getW1() + dto.getW2() + dto.getW3()) / 3;
				dto.setAvg(avg);

				reportDTOList.add(dto);
			}
		} catch (Exception e) {
			System.out.println("Exception in getThirdWeekAlacarteData" + e.getMessage());

		}
		return reportDTOList;
	}

	public List<OverallReportDTO> getLastWeekAlacarteData(int type, String wdate1, String wdate2, String wdate3,
			String wdate4) {

		List<OverallReportDTO> reportDTOList = new ArrayList<>();

		try {
			List<Object[]> result = packagemasterRepository.getLastWeekAlacarteData(type, wdate1, wdate2, wdate3,
					wdate4);
			for (Object[] row : result) {
				OverallReportDTO dto = new OverallReportDTO();

				// Map query results to DTO fields
				dto.setW1((Integer) row[0]); // First week's count
				dto.setW2((Integer) row[1]); // Second week's count
				dto.setW3((Integer) row[5]); // Third week's count
				dto.setW4((Integer) row[6]); // Fourth week's count
				dto.setCasproductid((Integer) row[2]); // Package ID
				dto.setProductname((String) row[3]); // Product name
				dto.setCasname((String) row[4]); // CAS name

				// Calculate average for the last four weeks
				int avg = (dto.getW1() + dto.getW2() + dto.getW3() + dto.getW4()) / 4;
				dto.setAvg(avg);

				reportDTOList.add(dto);
			}
		} catch (Exception e) {
			System.out.println("Exception in getLastWeekAlacarteData" + e.getMessage());

		}
		return reportDTOList;
	}

	public List<OverallReportDTO> getFirstWeekAlacarteData(int type, String wdate1) {
		List<OverallReportDTO> reportDTOList = new ArrayList<>();

		try {
			// Fetch raw results from the repository
			List<Object[]> result = packagemasterRepository.getFirstWeekAlacarteData(type, wdate1);
			System.out.println("alacartelist:" + result);
			// Process the results into OverallReportDTO objects
			for (Object[] row : result) {
				OverallReportDTO dto = new OverallReportDTO();
//			System.out.println("start***********:"+row[0]);

				// Map query results to DTO fields
				System.out.println("testing4**********");
				dto.setW1((Integer) row[0]); // Map count to W1
				System.out.println("testing3**********");
				dto.setCasproductid((Integer) row[1]); // Map id to casproductid
				System.out.println("testing2**********");
				dto.setProductname((String) row[2]); // Map product_name to productname
				System.out.println("testing1**********");
				dto.setCasname((String) row[3]); // Map cas_name to casname
				System.out.println("testing**********");
				// Calculate average for the first week
				dto.setAvg(dto.getW1());
				System.out.println("end**********");
				reportDTOList.add(dto);

			}
		} catch (ClassCastException e) {
			System.out.println("Exception in reportDTOlisalacarte:" + e.getMessage());
		}
		System.out.println("alacartelist:" + reportDTOList);
		return reportDTOList;
	}

	public static String getmonth(int id) {
		String name = "";
		try {
			name = Dateformat.getmonth1(id);
		} catch (Exception e) {
			System.out.println("Casname : " + e.getMessage());
		}
		return name;
	}

	public List<OverallReportDTO> fetchBasePackageList(int month, int year, int selectDate, int reporttype) {
		// Implement your logic to fetch data for base packages from the database or
		// another source
		// For example, you might call a repository method or execute a query.
		List<OverallReportDTO> basePackList = new ArrayList<>();

		try {
			String sdate = "";
			String s1date = "";
			String s2date = "";
			String s3date = "";

			// Calculate dates
			sdate = calculateDate(year, month, 7);
			if (selectDate >= 2)
				s1date = calculateDate(year, month, 14);
			if (selectDate >= 3)
				s2date = calculateDate(year, month, 21);
			if (selectDate == 4)
				s3date = calculateDate(year, month, 28);

			basePackList = fetchBasePackageList(selectDate, sdate, s1date, s2date, s3date);
			basePackList.sort(getComparator(selectDate));
		} catch (Exception e)

		{
			System.out.println("Exception in fetchBasePackageList : " + e.getMessage());
		}
		return basePackList;
	}

	public List<OverallReportDTO> fetchAddonPackageList(int month, int year, int selectDate, int reporttype) {
		// Implement your logic to fetch data for base packages from the database or
		// another source
		// For example, you might call a repository method or execute a query.
		List<OverallReportDTO> addonPackageList = new ArrayList<>();

		try {
			String sdate = "";
			String s1date = "";
			String s2date = "";
			String s3date = "";

			// Calculate dates
			sdate = calculateDate(year, month, 7);
			if (selectDate >= 2)
				s1date = calculateDate(year, month, 14);
			if (selectDate >= 3)
				s2date = calculateDate(year, month, 21);
			if (selectDate == 4)
				s3date = calculateDate(year, month, 28);

			addonPackageList = fetchAddonPackages(selectDate, sdate, s1date, s2date, s3date);
			addonPackageList.sort(getComparator(selectDate));
		} catch (Exception e)

		{
			System.out.println("Exception in fetchAddonPackageList : " + e.getMessage());
		}
		return addonPackageList;
	}

	public List<OverallReportDTO> fetchAlacartePackageList(int month, int year, int selectDate, int reporttype) {
		// Implement your logic to fetch data for base packages from the database or
		// another source
		// For example, you might call a repository method or execute a query.
		List<OverallReportDTO> alacartePackageList = new ArrayList<>();
		try {

			String sdate = "";
			String s1date = "";
			String s2date = "";
			String s3date = "";

			// Calculate dates
			sdate = calculateDate(year, month, 7);
			if (selectDate >= 2)
				s1date = calculateDate(year, month, 14);
			if (selectDate >= 3)
				s2date = calculateDate(year, month, 21);
			if (selectDate == 4)
				s3date = calculateDate(year, month, 28);

			alacartePackageList = fetchAlacartePackages(selectDate, sdate, s1date, s2date, s3date);
			alacartePackageList.sort(getComparator(selectDate));
		} catch (Exception e)

		{
			System.out.println("Exception in fetchAlacartePackageList : " + e.getMessage());
		}

		return alacartePackageList;
	}

	@Override
	public ResponseEntity<?> uploadFileForSynchronizationReport(MultipartFile file, String fromdate, String todate,
			int producttype, int reporttype, HttpServletResponse response) {

		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			if (file != null && !file.isEmpty()) {

				String filepath = c.uploadFileCommon(file, 11);// 11 for file upload synchronization report

				if (filepath.contains("Please select a valid file")) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
				}
				List<SubscriberPackHistoryDTO> packagecontent = readSynchronizationData(filepath, producttype, fromdate,
						todate);
				if (reporttype == 2) {
					if (packagecontent.isEmpty()) {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
					return ResponseEntity.ok(packagecontent);
				}
				return null;

//				MsoMaster msoobj = c.getMsoMaster();
//				String ip = c.getmaster().getSmsIp();
//				System.out.println("Network status report**********");
//				String title = getHistoryReportTitle(4);
//				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
//						subscribermstRepository, packagemasterRepository);
//				exporter.getSynchronizationPdfReport(msoobj, ip, fromdate, todate, response);
//				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	private List<SubscriberPackHistoryDTO> readSynchronizationData(String filepath, int producttype, String fromdate,
			String todate) {
		List<SubscriberPackHistoryDTO> result = new ArrayList<>();
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			result = processRowsForSysnchronizationData(sheet, producttype, fromdate, todate);
			System.out.println("process:" + result);

		} catch (IOException e) {

			System.err.println("IOException: " + e.getMessage());
		} catch (Exception e) {

			System.err.println("Exception: " + e.getMessage());
		}

		return result;
	}

	private List<SubscriberPackHistoryDTO> processRowsForSysnchronizationData(Sheet sheet, int producttype,
			String fromdate, String todate) {

		List<SynchronizationData> data = new ArrayList<>();
		List<SubscriberPackHistoryDTO> list_syn = new ArrayList<>();
		List<SubscriberPackHistoryDTO> totalmismatch = new ArrayList<>();
		try {

//			int rownum = 0;
			String smcard, actDate, exDate, activity, sts, type = "";
			int packId = 0;

			SynchronizationData synen;
			for (int j = 5; j < sheet.getPhysicalNumberOfRows(); j++) {// start form 5 th row
				System.out.println("11111111");
				Row row = sheet.getRow(j);
				smcard = row.getCell(1).getStringCellValue().trim();
				System.out.println("smartcard:" + smcard);
				Cell cell = row.getCell(2);
//				packId = Integer.parseInt(row.getCell(2).getStringCellValue().trim());
				String pack = "";

				if (cell.getCellType() == CellType.STRING) {
					pack = cell.getStringCellValue().trim(); // It's a string, no conversion needed
				} else if (cell.getCellType() == CellType.NUMERIC) {
					pack = String.valueOf(cell.getNumericCellValue()).trim(); // Convert numeric to string

					double numericValue = cell.getNumericCellValue();

					// Check if the value is effectively an integer (no fractional part)
					if (numericValue == (int) numericValue) {
						// If it's a whole number, convert it to an integer
						pack = String.valueOf((int) numericValue); // Cast to int to remove decimals
					} else {
						// If it's not a whole number, handle it as a floating point
						pack = String.valueOf(numericValue);
					}
				}

				System.out.println("cell type:" + cell.getNumericCellValue());
				System.out.println("packId:" + pack + "cellvalue:" + String.valueOf(cell.getNumericCellValue()).trim());
				packId = Integer.parseInt(pack);
				System.out.println("packId:" + packId);
				actDate = row.getCell(5).getStringCellValue().trim().substring(0, 10);
				System.out.println("actDate:" + actDate);
				exDate = row.getCell(6).getStringCellValue().trim();
				System.out.println("exDate:" + exDate);
				activity = row.getCell(7).getStringCellValue().trim();
				System.out.println("activity:" + activity);
				sts = row.getCell(8).getStringCellValue().trim();
				System.out.println("sts:" + sts);
				type = "CAS";
				synen = new SynchronizationData(smcard, packId, actDate, exDate, activity, sts, type);
//				System.out.println("222222222222");

				SubscriberPackHistoryDTO sph = new SubscriberPackHistoryDTO();

				sph.setSmartcard(smcard);
				sph.setLogdate(actDate);
				sph.setExpirydate(exDate);
				sph.setOrderid(packId);
				sph.setActivity(activity);
				sph.setStatus(sts);
				sph.setType(type);
				System.out.println("333333");
				data.add(synen);
				System.out.println("44444444444");
				list_syn.add(sph);
				System.out.println("55555555555");

				System.out.println("smcard is ==" + smcard);
				System.out.println("pack id is ==" + packId);
				System.out.println("act date is ==" + actDate);
				System.out.println("ex date is ==" + exDate);
				System.out.println("activity is ==" + activity);
				System.out.println("sts is ==" + sts);

			}

			List<SubscriberPackHistoryDTO> listcontent = new ArrayList<>();

			if (producttype == 1) {
				listcontent = subscriberpackhisRepository.getSubscriberPackHistoryByFromDateTodate(fromdate, todate);
			} else if (producttype == 2) {
				listcontent = subscriberpackhisRepository.getSubscriberAddonPackHistoryByFromDateTodate(fromdate,
						todate);
			} else if (producttype == 3) {
				listcontent = subscriberpackhisRepository.getSubscriberAlacarteHistoryByFromDateTodate(fromdate,
						todate);
			} else {
				listcontent = subscriberpackhisRepository.getSubscriberAllPackHistoryByFromDateTodate(fromdate, todate);
			}

			List<Integer> firstlist = new ArrayList();
			List<Integer> secondlist = new ArrayList();
			List<SubscriberPackHistoryDTO> resultequal = new ArrayList<>();

			String activateDate = "";

			System.out.println("1-------------------------" + list_syn.size());
			System.out.println("2-------------------------" + listcontent.size());

			for (int i = 0; i < list_syn.size(); i++) {
//				System.out.println("list size sms " + list_syn.size());

				SubscriberPackHistoryDTO one = list_syn.get(i);
				boolean status = false;
//                System.out.println("1---" + one.getSmartcard());
				for (int j = 0; j < listcontent.size(); j++) {
//					System.out.println("list size sms " + listcontent.size());
					SubscriberPackHistoryDTO two = listcontent.get(j);

					activateDate = two.getLogdate().substring(0, 10);
//					System.out.println("activate date is  " + activateDate);
//
//					System.out.println("enter into 111" + one.getSmartcard() + "    " + two.getSmartcard());
//					System.out.println("enter into 11" + one.getOrderid() + "    " + two.getOrderid());
//					System.out.println("enter into 11" + one.getLogdate() + "    " + activateDate);
//
//					System.out.println("enter into 11" + one.getExpirydate() + "    " + two.getExpirydate());
//					System.out.println("enter into 111 " + one.getActivity() + "    " + two.getActivity());

					if (one.getSmartcard().equals(two.getSmartcard()) && (one.getOrderid() == two.getOrderid())
							&& one.getLogdate().equals(activateDate) && one.getExpirydate().equals(two.getExpirydate())
							&& one.getActivity().equals(two.getActivity()) && one.getStatus().equals(two.getStatus())) {

						status = true;

//						System.out.println("enter into 222" + one.getSmartcard() + "    " + two.getSmartcard());
//						System.out.println("enter into 222" + one.getOrderid() + "    " + two.getOrderid());
//						System.out.println("enter into 22" + one.getLogdate() + "    " + activateDate);
//
//						System.out.println("enter into 222" + one.getExpirydate() + "    " + two.getExpirydate());
//						System.out.println("enter into 222" + one.getActivity() + "    " + two.getActivity());
						secondlist.add(j);
						System.out.println("equal content list sms-------------" + listcontent.get(j));
						resultequal.add(listcontent.get(j)); // equal sms content

					}

				}
				System.out.println("status---" + status);
				if (!status) {
					firstlist.add(i);
					resultequal.add(list_syn.get(i)); // not equal cas content
				}

			}

			for (SubscriberPackHistoryDTO one : resultequal) {
				listcontent.remove(one); // sms content la cas and sms equal ahh erukura list ahh remove
			}

			for (SubscriberPackHistoryDTO two : resultequal) {
				totalmismatch.add(two); // not equal cas
			}
			System.out.println("total mismatch cas  ----" + totalmismatch.size());
			for (SubscriberPackHistoryDTO one : listcontent) {
				totalmismatch.add(one); // not equal sms
			}
			System.out.println("total mismatch total  ----" + totalmismatch.size());

//			System.out.println("firstlist cas --" + firstlist.size());
//			System.out.println("secondlist sms --" + secondlist.size());
//
//			System.out.println("result sms lc is ther =========" + resultequal.size());
//			System.out.println("result ls not equal cas is ther =========" + resultequal.size());
//
//			System.out.println("after removing cas----------1-------------" + list_syn.size());
//			System.out.println("after removing sms----------2-------------" + listcontent.size());

		} catch (Exception e) {

			System.err.println("Exception in process rows for  synchronization report: " + e.getMessage());
		}
		return totalmismatch;
	}

//print bill
	@Override
	public ResponseEntity<?> getPrintBillReport(int id, HttpServletResponse response) {

		try {

			if (id != 0) {

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

				BillDTO bill = rechargelogRepository.getBillReport(id);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getPrintBillPdf(msoobj, ip, bill, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getRechargeLogReport(String fromdate, String todate, int operatorid,
			HttpServletResponse response) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			fromdate = fromdate == null || fromdate.equals("undefined") || fromdate.equals("null")
					? Dateformat.getcurrentdate_ymd()
					: fromdate;
			todate = todate == null || todate.equals("undefined") || todate.equals("null")
					? Dateformat.getcurrentdate_ymd()
					: todate;
			System.out.println("fromdate:" + fromdate + "todate:" + todate + "operatorid:" + operatorid);
			if (operatorid == 0) {
				list = rechargelogRepository.getRechargeListByFromdateTodate(fromdate, todate);
			} else {
				list = rechargelogRepository.getRechargeListByFromdateTodateOpid(fromdate, todate, operatorid);
			}
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getRechargeLogPdf(msoobj, ip, list, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getRechargeLogFilterWiseReport(String date, int month, int year, int type,
			HttpServletResponse response) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			double totalamount = 0.00;
			if (type == 1)// date wise
			{
				list = rechargelogRepository.getRechargeDetaislByTransactionDateAndTransactionGroupType(date,
						pt.rechargetransactiontype);

				double totalAmount = rechargelogRepository
						.getTotalRechargeAmountByTransactionDateAndTransactionGroupType(date,
								pt.rechargetransactiontype);
				System.out.println("totalAmount:" + totalAmount);
				double deductionAmount = rechargelogRepository
						.getTotalDeductAmountByTransactionDateAndTransactionGroupType(date,
								pt.deductiontransactiontype);
				totalamount = totalAmount - deductionAmount;
			} else if (type == 2)// monthwise
			{
				list = rechargelogRepository.getRechargeDetailsByYearMonthAndTransactionGroupType(month, year,
						pt.rechargetransactiontype);
				double totalAmount = rechargelogRepository.getTotalRechargeAmountByMonthYearTransactionGrouptype(month,
						year, pt.rechargetransactiontype);
				double deductionAmount = rechargelogRepository.getTotalDeductAmountByMonthYearAndTransactionGroupType(
						month, year, pt.deductiontransactiontype);
				totalamount = totalAmount - deductionAmount;
			} else // yearwise
			{
				list = rechargelogRepository.getRechargeDetailsByYearAndTransactionGroupType(year,
						pt.rechargetransactiontype);
				double totalAmount = rechargelogRepository.getTotalRechargeAmountByYearAndTransactionGroupType(year,
						pt.rechargetransactiontype);
				double deductionAmount = rechargelogRepository.getTotalDeductAmountByYearAndTransactionGroupType(year,
						pt.deductiontransactiontype);
				totalamount = totalAmount - deductionAmount;

			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getLcoRechargePdf(msoobj, ip, list, type, date, month, year, totalamount, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getChannelReport(String type, String role, String username, HttpServletResponse response) {
		try {
			List<ChannelDTO> chanlist = new ArrayList<>();
			boolean isoperator = role.equals(is.operator);
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				int operatorid = op != null ? op.getOperatorid() : 0;
				String chalist = c.getAvailableproductByCastypeOperatorId(operatorid, pt.channeltype);
				chanlist = chanRepository.getallChannelsForOperator(chalist);
			} else {

				if (type.equals(pt.all)) {
					chanlist = chanRepository.getallchannels();
				} else if (type.equals(pt.active)) {
					boolean typevalue = is.true_isactive;
					chanlist = chanRepository.getallchannelbyActive(typevalue);
				} else {
					boolean typevalue = is.false_isactive;
					chanlist = chanRepository.getallchannelbyActive(typevalue);
				}
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getChannelPdf(msoobj, ip, chanlist, type, response);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> GetOnlineOrOfflinePaymentReport(int reporttype, String fromdate, String todate,
			int operatorid, int sublcoid, int subid, boolean isonline, int type, HttpServletResponse response) {

		try {
			return null;

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	// new reports
	@Override
	public ResponseEntity<?> getOverallUniversalReport(int month, int year, int datetype, int reporttype,
			HttpServletResponse response) {
		List<OverallReportDTO> list = new ArrayList<>();
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				list = packagemasterRepository.getBaseData(month, year);

				String monthStr = getmonth(month).toUpperCase(); // Assuming getMonth() method returns the month as
																	// string
				if (reporttype == 2) { // XLS report
					for (OverallReportDTO dto : list) {
						dto.setMonthyear(monthStr);
					}
					return ResponseEntity.ok(list);
				} else {
					System.out.println("datetype:" + datetype + "month:" + month + "year" + year + "get month "
							+ monthStr + "list here " + list.size());
					String todate = c.getEnddatebyType(datetype, month, year);
					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("Weekly active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.overallBroadcasterBaseReport(msoobj, ip, datetype, month, year, list, monthStr, response);
					;
					return ResponseEntity.ok().build();

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getWeeklyActiveOrDeactiveSubscriptionReport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getOverallReportBase(int month, int year, int datetype, int reporttype,
			HttpServletResponse response) {
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				System.out.println("datetype:" + datetype + " month:" + month + " year:" + year);
				Map<String, List<OverallReportDTO>> simplifiedResponse = new HashMap<>();
				int withoutbase = 0;

				List<OverallReportDTO> basePackageList = fetchBasePackageList(month, year, datetype, withoutbase);
				String monthStr = getmonth(month).toUpperCase(); // Assuming getMonth() method returns the month as
																	// string
				for (OverallReportDTO dto : basePackageList) {
					dto.setMonthyear(monthStr);
				}

				simplifiedResponse.put("basePackageList", basePackageList);
				String rename = "OverAll_broadcaster_report" + monthStr + ".pdf";

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);

				if (reporttype == 2) { // XLS report
					excelfileGenerator.getxls_OVR_ALLWithoutAddAlacarte(datetype, month, year, simplifiedResponse,
							monthStr, response); // type 0
					return ResponseEntity.ok().build();
				} else if (reporttype == 1) { // PDF report
					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.overallBroadcasterReportWithoutAddonAlacarte(msoobj, ip, datetype, month, year,
							simplifiedResponse, response);
					return ResponseEntity.ok().build();
				} else {
					return ResponseEntity.ok(simplifiedResponse);

				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in Overall Broadcaster Report:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getBroadcasterReport(int month, int year, int datetype, int reporttype, int broadcasterid,
			int type, HttpServletResponse response) {
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				System.out.println("datetype:" + datetype + " month:" + month + " year:" + year + " broadcasterid:"
						+ broadcasterid);
				boolean isVisible = false;
				int count = packagemasterRepository.countByMonthAndYear(month, year);
				if (count > 0) {
					isVisible = true;
				}
				Map<String, List<OverallReportDTO>> simplifiedResponse = new HashMap<>();
				List<OverallReportDTO> addonPackageList = c.getbroadcasterReport(month, year, datetype, broadcasterid,
						2, type, isVisible);
				List<OverallReportDTO> alacartePackageList = c.getbroadcasterReport(month, year, datetype,
						broadcasterid, 3, type, isVisible);

				String monthStr = getmonth(month).toUpperCase(); // Assuming getMonth() method returns the month as
																	// string
				System.out.println(
						"get addonpack list:" + addonPackageList.size() + "addonpackaeList:" + addonPackageList);
				for (OverallReportDTO dto : addonPackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));
					dto.setMonthyear(monthStr);
				}
				for (OverallReportDTO dto : alacartePackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));
					dto.setMonthyear(monthStr);
				}

				System.out
						.println("alacarte list:" + alacartePackageList.size() + "alacartelsit:" + alacartePackageList);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

				simplifiedResponse.put("addonPackageList", addonPackageList);
				simplifiedResponse.put("alacartePackageList", alacartePackageList);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				String broadcastername = c.getBroadcasterName(broadcasterid);

				String rename = broadcastername.toUpperCase() + "_Monthly_broadcaster_report" + monthStr.toUpperCase()
						+ "-" + year + ".pdf";

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				switch (type) {
				case 0:
					if (isVisible) {
						if (reporttype == 2) { // XLS report
							excelfileGenerator.generateBroadcasterReport(msoobj, ip, datetype, month, year,
									simplifiedResponse, monthStr, response, type, isVisible, broadcastername); // type 0
							return ResponseEntity.ok().build();
						} else { // PDF report
							exporter.BroadcasterReportPDFFormat0(msoobj, ip, datetype, month, year, simplifiedResponse,
									monthStr, broadcasterid, response);
							return ResponseEntity.ok().build();
						}
					} else {
						if (reporttype == 2) { // XLS report
							excelfileGenerator.generateBroadcasterReport(msoobj, ip, datetype, month, year,
									simplifiedResponse, monthStr, response, type, isVisible, broadcastername); // type 0
							return ResponseEntity.ok().build();
						} else { // PDF report
							exporter.BroadcasterReportInvisible(msoobj, ip, datetype, month, year, simplifiedResponse,
									monthStr, broadcasterid, response);
							return ResponseEntity.ok().build();
						}
					}
				case 1:
					if (reporttype == 2) { // XLS report
						excelfileGenerator.generateBroadcasterReport(msoobj, ip, datetype, month, year,
								simplifiedResponse, monthStr, response, type, isVisible, broadcastername); // type 0
						return ResponseEntity.ok().build();
					} else { // PDF report
						exporter.BroadcasterReportPDFFormat1(msoobj, ip, datetype, month, year, simplifiedResponse,
								monthStr, broadcasterid, response);
						return ResponseEntity.ok().build();
					}
				case 2:
				case 3: // Combine case 2 and case 3
					if (reporttype == 2) { // XLS report
						excelfileGenerator.generateBroadcasterReportFormat2(msoobj, ip, datetype, month, year,
								simplifiedResponse, monthStr, response, type, broadcastername);
						return ResponseEntity.ok().build();
					} else { // PDF report
						exporter.BroadcasterReportPDFFormat2(msoobj, ip, datetype, month, year, simplifiedResponse,
								monthStr, broadcasterid, response, type);
						return ResponseEntity.ok().build();
					}
				case 4:
					if (reporttype == 2) { // XLS report
						return ResponseEntity.ok().build();
					} else { // PDF report
						exporter.BroadcasterReportPDFFormat4(msoobj, ip, datetype, month, year, simplifiedResponse,
								monthStr, broadcasterid, response);
						return ResponseEntity.ok().build();
					}
				default:
					break;
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in Overall Broadcaster Report: " + e.getMessage());
		}
		return null;
	}

	@Override
	public ResponseEntity<?> getBroadcasterReportCasewise(int month, int year, int datetype, int reporttype,
			int broadcasterid, int type, int castype, HttpServletResponse response) {
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				System.out.println("datetype:" + datetype + " month:" + month + " year:" + year + " broadcasterid:"
						+ broadcasterid);

				Map<String, List<OverallReportDTO>> simplifiedResponse = new HashMap<>();
				List<OverallReportDTO> addonPackageList = c.getbroadcasterReportCasewise(month, year, datetype,
						broadcasterid, 2, type, castype);
				List<OverallReportDTO> alacartePackageList = c.getbroadcasterReportCasewise(month, year, datetype,
						broadcasterid, 3, type, castype);
				if (addonPackageList == null) {
					addonPackageList = new ArrayList<>();
				}
				if (alacartePackageList == null) {
					alacartePackageList = new ArrayList<>();
				}

				String monthStr = getmonth(month).toUpperCase(); // Assuming getMonth() method returns the month as
																	// string

				for (OverallReportDTO dto : addonPackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));
					dto.setMonthyear(monthStr);
				}
				for (OverallReportDTO dto : alacartePackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));

					dto.setMonthyear(monthStr);
				}

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

				simplifiedResponse.put("addonPackageList", addonPackageList);
				simplifiedResponse.put("alacartePackageList", alacartePackageList);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				String broadcastername = c.getBroadcasterName(broadcasterid);

				String rename = broadcastername.toUpperCase() + "_Monthly_broadcaster_report" + monthStr.toUpperCase()
						+ "-" + year + ".pdf";

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);

				System.out.println("addonpack list  " + addonPackageList);
				switch (type) {
				case 0:

					if (reporttype == 2) { // XLS report
						excelfileGenerator.generateBroadcasterReport(msoobj, ip, datetype, month, year,
								simplifiedResponse, monthStr, response, type, true, broadcastername); // type 0
						return ResponseEntity.ok().build();
					} else { // PDF report
						exporter.BroadcasterReportPDFFormat0(msoobj, ip, datetype, month, year, simplifiedResponse,
								monthStr, broadcasterid, response);
						return ResponseEntity.ok().build();
					}

				case 1:
					if (reporttype == 2) { // XLS report
						excelfileGenerator.generateBroadcasterReportCasewise(msoobj, c, broadcasterid, datetype, month,
								year, simplifiedResponse, monthStr, response, type, castype); // type 0
						return ResponseEntity.ok().build();
					} else { // PDF report
						exporter.generateBroadcasterReportCasewisePDF(msoobj, broadcasterid, datetype, month, year,
								simplifiedResponse, monthStr, response, type, castype);
						return ResponseEntity.ok().build();
					}
				default:
					break;
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getBroadcasterReportCasewise: " + e.getMessage());
		}
		return null;
	}

	@Override
	public ResponseEntity<?> getExcludingReport(String fromdate, String todate, int month, int year, int datetype,
			int type, int reporttype, int operatorid, int reportgentype, HttpServletResponse response) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			if (reportgentype != 0) {
				if (datetype == 1) {
					if (operatorid == 0) {
						list = rechargelogRepository.excludingGSTMonthwiseWithoutOP(month, year, type, reporttype);

					} else {
						list = rechargelogRepository.excludingGSTMonthwiseOP(month, year, operatorid, type, reporttype);
					}

				} else {
					if (operatorid == 0) {
						list = rechargelogRepository.excludingGSTDatewiseWithoutOP(fromdate, todate, type, reporttype);

					} else {
						list = rechargelogRepository.excludingGSTDatewiseOP(fromdate, todate, operatorid, type,
								reporttype);

					}
				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=EXcluding_Recharge_And_Refund.pdf";
				response.setHeader(headerKey, headerValue);

				System.out.println("calculate ------------------------");
				list = c.CalculateGST(list, type);
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				if (reportgentype == 2) {
					if (list.size() > 0) {
						excelfileGenerator.exportEXCELExcludingGST(msoobj, list, datetype, type, month, year, fromdate,
								todate, response, operatorid); // type 0

						return ResponseEntity.ok().build();

					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
				} else if (reportgentype == 1) {
					exporter.exportPDFExcludingGST(msoobj, ip, list, type, response, operatorid);
					return ResponseEntity.ok().build();
				} else {
					return ResponseEntity.ok(list);

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get channelmodificationpdfreport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getIncludingReport(String fromdate, String todate, int month, int year, int datetype,
			int type, int reporttype, int operatorid, HttpServletResponse response, int reportgentype, String role) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			boolean isspecial = role.equals(pt.special);
			System.out.println("isspecial" + isspecial);
			if (reportgentype != 0) {

				if (datetype == 1) {
					switch (reporttype) {
					//
					case 3:
					case 4:
						if (isspecial) {
							list = rechargelogRepository.includingGSTDatewiseAllSpecial(fromdate, todate, operatorid,
									type, reporttype);
						} else {
							list = rechargelogRepository.includingGSTDatewiseAll(fromdate, todate, operatorid, type,
									reporttype);
						}
						break;
					case 0:
					case 1:
					case 2:
						list = rechargelogRepository.includingGSTDatewiseOffline(fromdate, todate, operatorid, type,
								reporttype);
						break;
					}

				} else {

					switch (reporttype) {
					case 3:
					case 4:
						if (isspecial) {
							list = rechargelogRepository.includingGSTDatewiseAllSpecial(fromdate, todate, operatorid,
									type, reporttype);
						} else {
							list = rechargelogRepository.includingGSTMonthwiseAll(month, year, operatorid, type,
									reporttype);
						}
						break;
					case 0:
					case 1:
					case 2:
						list = rechargelogRepository.includingGSTMonthwiseOffline(month, year, operatorid, type,
								reporttype);
						break;
					}

				}

				String rename = "";
				String fdate = "";
				String tdate = "";
				if (datetype == 1) {
					fdate = fromdate.substring(1, 10);
					tdate = todate.substring(1, 10);
				}
				switch (type) {
				case 1:// recharge
					if (datetype == 1) {
						rename = "Datewise_Report-" + fdate + "_" + tdate + "";
					} else {
						rename = "Monthwise_Rechagre_Report-" + Dateformat.getmonth1(month) + " " + year + "";
					}
					break;
				case 6:// detection
					if (datetype == 1) {
						rename = "Datewise_Detection_report" + fdate + " - " + tdate + "";

					} else if (datetype == 2) {
						rename = "Monthwise_Detection_report_" + Dateformat.getmonth1(month) + " " + year + "";

					}
					break;
				default:// for all
					if (datetype == 1) {
						rename = "Datewise_Recharge_And_Detection_Report_" + fdate + " - " + tdate + "";

					} else if (datetype == 2) {
						rename = "Monthwise_Recharge_And_Detection_Report" + Dateformat.getmonth1(month) + " " + year
								+ "";
					}
					break;
				}
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename + ".pdf";
				response.setHeader(headerKey, headerValue);
				list = c.CalculateGST(list, type);
//				System.out.println("report list " + list + " list size   " + list.size());
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				if (reportgentype == 2) {
					if (list.size() > 0) {
						excelfileGenerator.exportXLSIncludingGST(list, c, type, datetype, reporttype, operatorid, month,
								year, fromdate, todate, response); // type 0
						return ResponseEntity.ok().build();

					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
				} else if (reportgentype == 1) {
					exporter.exportPDFIncludingGST(msoobj, list, type, datetype, reporttype, operatorid, month, year,
							fromdate, todate, response);
					return ResponseEntity.ok().build();
				} else {
					return ResponseEntity.ok(list);

				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get channelmodificationpdfreport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getMonthwisePaymentCollection(int month, int year, HttpServletResponse response,
			int reportgentype) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			if (reportgentype != 0) {
				boolean ismvclient = c.getMsoMaster().getMsoName().contains("AJK");

				if (ismvclient) {
					list = rechargelogRepository.PaymentdetailsAJK(month, year);
				} else {
					list = rechargelogRepository.Paymentdetails(month, year);

				}
				String rename = "MONTHLY_DATEWISE_COLLECTION_REPORT";
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

				if (reportgentype == 2) { // XLS report
					excelfileGenerator.getxlsDatewisePaymentCollection(msoobj, list, response, 1); // type 0
					return ResponseEntity.ok().build();
				} else { // PDF report
					return ResponseEntity.ok(list);
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get channelmodificationpdfreport:" + e.getMessage());
		}
	}

	@Override

	public ResponseEntity<?> getVisible(int month, int year, HttpServletResponse response) {
		try {
			boolean isVisible = false;
			int count = packagemasterRepository.countByMonthAndYear(month, year);
			if (count > 0) {
				isVisible = true;
			}
			Map<String, Boolean> responseMap = new HashMap<>();
			responseMap.put("isVisible", isVisible);
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro to Visible Data :" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getOverallReport(int month, int year, int datetype, int reporttype,
			HttpServletResponse response) {
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {
				System.out.println("datetype:" + datetype + " month:" + month + " year:" + year);

				// Initialize response map to hold basePackageList and alacartePackageList
				Map<String, List<OverallReportDTO>> simplifiedResponse = new HashMap<>();
				int withoutbase = 1;
				// Fetch the data (base and alacarte packages)
				List<OverallReportDTO> basePackageList = fetchBasePackageList(month, year, datetype, withoutbase);
				List<OverallReportDTO> alacartePackageList = fetchAlacartePackageList(month, year, datetype,
						reporttype);
				List<OverallReportDTO> addonPackageList = fetchAddonPackageList(month, year, datetype, reporttype);

				// Update the monthyear field in each DTO
				String monthStr = getmonth(month).toUpperCase(); // Assuming getMonth() method returns the month as
																	// string
				for (OverallReportDTO dto : basePackageList) {
					dto.setMonthyear(monthStr);
				}
				for (OverallReportDTO dto : addonPackageList) {
					dto.setMonthyear(monthStr);
				}
				for (OverallReportDTO dto : alacartePackageList) {
					dto.setMonthyear(monthStr);
				}

				// Add the lists to the response map
				simplifiedResponse.put("basePackageList", basePackageList);
				simplifiedResponse.put("addonPackageList", addonPackageList);
				simplifiedResponse.put("alacartePackageList", alacartePackageList);
				String rename = "OverAll_broadcaster_report" + monthStr + ".pdf";

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);

				if (reporttype == 2) { // XLS report
					excelfileGenerator.getxls_OVR_ALLWithoutAddAlacarte(datetype, month, year, simplifiedResponse,
							monthStr, response); // type 0
					// Return the response based on report type (XLS or PDF)
					return ResponseEntity.ok().build();

				} else if (reporttype == 1) { // PDF report

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.overallBroadcasterReport(msoobj, ip, datetype, month, year, simplifiedResponse, response);
					return ResponseEntity.ok().build();
				} else {
					return ResponseEntity.ok(simplifiedResponse);

				}

//				return ResponseEntity.ok(basePackageList);

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Exception in Overall Broadcaster Report:" + e.getMessage());
		}
	}

	public ResponseEntity<?> getNotAllocatedReport(int reporttype, String role, HttpServletResponse response) {
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check report type"));
			} else {

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String headerKey = "Content-Disposition";
				String rename = "Not_Allocated_Smartcard_Report.pdf";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);

				List<SmartcardAllocation> notallocatedlist = new ArrayList<>();
				switch (role) {
				case "ROLE_RECEPTION":
					notallocatedlist = smartallocRepository.getallByisnotallocatedReception();
					break;

				case "ROLE_CUSSERVICE":
					notallocatedlist = smartallocRepository.getallByisnotallocatedReception();
					break;
				default:
					notallocatedlist = smartallocRepository.getallnotallocateddetails();
					break;

				}

				if (reporttype == 2) {
					if (notallocatedlist.size() > 0) {
						excelfileGenerator.exportNotAllocated(msoobj, notallocatedlist, response);
						return ResponseEntity.ok().build();
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
				} else {

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.pdfexporterNotAllocated(msoobj, ip, notallocatedlist, response);
					return ResponseEntity.ok().build();

				}

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in Overall Broadcaster Report:" + e.getMessage());
		}

	}

	@Override
	public ResponseEntity<?> getPackageReport(int packageid, HttpServletResponse response) {
		try {
			PackagesDTO packobj = c.getPackageDetais(packageid);

			String addonid = combopackRepository.getByPackIdType(packageid, pt.basetype, pt.basetype);// product type 1
																										// and package
																										// type 1

			addonid = addonid != null ? addonid : "0";
			List<AddonPackDTO> addpack = new ArrayList<>();

			if (addonid.length() > 0) {
				addonid = addonid.endsWith(",") ? addonid.substring(0, addonid.length() - 1) : addonid;
			}
			addpack = c.getAddonDetais(addonid);// addonpackage
			System.out.println("addonpack:" + addpack.size());
			List<channel> ftachannels = chanRepository
					.getAllFtaChannels(packobj.getChannellist() != null ? packobj.getChannellist() : "0");// ftachannels
			List<channel> allchannels = new ArrayList<>();// allchannels
			String alacarteid = combopackRepository.getByPackIdType(packageid, pt.addontype, pt.basetype);// product
																											// type 2
																											// and
																											// package
																											// type 1
			alacarteid = alacarteid != null ? alacarteid : "0";
			System.out.println("alacarteid:" + alacarteid);

			if (alacarteid != null) {
				String alacarteParam = alacarteid.endsWith(",") ? alacarteid.substring(0, alacarteid.length() - 1)
						: alacarteid;
				allchannels = chanRepository.getAllChannels(alacarteParam);
			}
			System.out.println("allchannelssize:" + allchannels.size());
			System.out.println("ftachannels:" + ftachannels.size());
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "Not_Allocated_Smartcard_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterPackageReport(msoobj, ip, packobj, addpack, ftachannels, allchannels, response);
			return ResponseEntity.ok().build();

//			return ResponseEntity.ok(addpack);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getPackageMasterReport(int castype, int reporttype, HttpServletResponse response) {

		try {
			List<AddonPackDTO> addlist = c.getAddonlistByCastype(castype);
			List<AlacarteDTO> alalist = chanRepository.getAlacartelistByCastype(castype);
			List<PackagesDTO> baselist = c.getBaselistByCastype(castype);

			if (reporttype != 0 && castype != 0) {

				MsoMaster msoobj = c.getMsoMaster();
				String casname = c.getCasName(castype);
				System.out.println("castype:" + castype + "casname:" + casname);

				System.out.println("baselist************:" + baselist + "addonlsit:" + addlist + "alacarte:" + alalist);
				if (reporttype == 2) {
					excelfileGenerator.exportPackageMaster(msoobj, baselist, addlist, alalist, casname, response);
					return ResponseEntity.ok().build();
				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String headerKey = "Content-Disposition";
				String rename = "Casewise_Product_Report.pdf";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.exporterPackageMasterReport(msoobj, baselist, addlist, alalist, casname, response);
				return ResponseEntity.ok().build();

//				return ResponseEntity.ok(addlist);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check Your castype and reporttype"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getAllocatedSmartcardReport(String searchname, int opid, int reporttype, String role,
			HttpServletResponse response) {
		try {
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
			List<SmartcardAllocation> list = new ArrayList<>();

			System.out.println("searchname:" + searchname + "opid:" + opid);
			if (opid > 0 && (searchname.length() > 0 && !searchname.contains("null"))) {
				if (isreception) {
					System.out.println("listsize1");

					list = smartallocRepository.getsearchdetailsReception("%" + searchname + "%", opid, pt.fcastype);
				} else {
					System.out.println("listsize2" + "searchname:" + searchname + "opid:" + opid);

					list = smartallocRepository.getsearchdetailsAll("%" + searchname + "%", opid);
				}
				System.out.println("listsize" + list.size());

			} else {
				if (isreception) {
					if (opid > 0) {
						list = smartallocRepository.getAllocatedListReceptionByOpid(opid);
					} else {
						list = smartallocRepository.getAllocatedListReceptionBySearchname("%" + searchname + "%");
					}

				} else {
					System.out.println("else*******");

					if (opid > 0) {
						list = smartallocRepository.getAllocatedListAllByOpid(opid);
					} else {
						list = smartallocRepository.getAllocatedListAllBySearchname("%" + searchname + "%");
					}

				}

			}
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) {
				excelfileGenerator.exportAllocatedSmartcard(msoobj, list, response);
				return ResponseEntity.ok().build();
			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "Smartcard_Allocation_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterAllocatedSmartcardReport(msoobj, list, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getDallocatedSmartcardReport(int reporttype, String role, HttpServletResponse response) {
		try {
			List<SmartcardAllocation> list = new ArrayList<>();
			boolean isreception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;

			if (isreception) {
				list = smartallocRepository.getDeAllocatedSmartcardlistReception(pt.fcastype);
			} else {
				list = smartallocRepository.getDeAllocatedSmartcardlistAll();
			}
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) {
				excelfileGenerator.exportDeallocatedSmartcard(msoobj, list, response);
				return ResponseEntity.ok().build();
			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "Smartcard_Deallocation_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterDellocatedSmartcardReport(msoobj, list, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> getReallocatedSmartcardReport(int reporttype, HttpServletResponse response) {
		try {
			List<SmartcardAllocation> realloclist = smartallocRepository.getReallocationsmartcardlist();
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) {
				excelfileGenerator.exportReallocatedSmartcard(msoobj, realloclist, response);
				return ResponseEntity.ok().build();
			}

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "Smartcard_Reallocation_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterReallocatedSmartcardReport(msoobj, realloclist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> GetRechargeHistoryReport(int reporttype, String fromdate, String todate, int operatorid,
			int sublcoid, int useragent, String smartcard, int type, String role, int subid,
			HttpServletResponse response, int groupid) {
		try {

			List<RechargeLogHistoryDTO> list = new ArrayList<>();
			list = c.getRechargeReport(fromdate, todate, type, String.valueOf(useragent), role, operatorid, smartcard,
					sublcoid, smartcard, subid, groupid);
			response.setContentType("application/pdf");
			String rename = "";

			String operator_name = "";
			if (operatorid == 0) {
				operator_name = "ALL OPERATOR";

			} else {
				operator_name = c.getoperatorname(operatorid);

			}
			if (type == 2) {
				rename = smartcard + "- (" + Dateformat.converttodateymd(fromdate) + ")-Report.pdf";
			} else {
				rename = operator_name + "- (" + Dateformat.converttodateymd(fromdate) + ")-Report.pdf";
			}
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			if (reporttype == 2) { // XLS report

				boolean res = excelfileGenerator.getxlsInRechargeHistory(list, operatorid, fromdate, todate, type,
						smartcard, operator_name, response); // type 0

				return ResponseEntity.ok().build();

			} else if (reporttype == 1) { // PDF report

				MsoMaster msoobj = c.getMsoMaster();

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.exportPDFInRechargeHistory(msoobj, list, operatorid, fromdate, todate, type, smartcard,
						response, c);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.ok(list);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("GetRechargeHistoryReport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> GetOnlinePaymentHistory(int reporttype, String fromdate, String todate, int operatorid,
			int sublcoid, String smartcard, int type, String role, boolean special, String username, int subid,
			HttpServletResponse response) {
		try {
			boolean isreception = role.equals(pt.reception);
			boolean isspecial = role.equals(pt.special);
			boolean isoperator = role.equals(is.operator);
			MsoMaster msoobj = c.getMsoMaster();
			if (isspecial && special) {// differentiate login for special login need to show gateway 4 and 5 so using
										// that
										// field special
				isspecial = is.false_isactive;
			}

			List<OnlinePaymentDTO> list = new ArrayList<>();
			list = c.onlinepaymentHistory(operatorid, sublcoid, smartcard, type, role, fromdate, todate, isreception,
					isspecial, isoperator, username, subid, msoobj);
			response.setContentType("application/pdf");
			String rename = "";
			if (type == 1) {
				rename = "lco_online_payment_history_" + fromdate + "_" + todate + ".pdf";
			} else if (type == 2) {
				rename = "Sublco_online_payment_history_" + fromdate + "_" + todate + ".pdf";
			} else if (type == 3) {
				rename = "Subscriber_online_payment_history_" + fromdate + "_" + todate + ".pdf";
			}
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSOnlineRecharge(msoobj, list, operatorid, fromdate, todate, type, response); // type
																														// 0
				return ResponseEntity.ok().build();
			} else if (reporttype == 1) { // PDF report
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.pdfreportOnlineRecharge(msoobj, list, operatorid, fromdate, todate, type, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.ok(list);

			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("GetRechargeHistoryReport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> GetRefreshData(String transactionid, int subid, int operatorid, int type, String role,
			HttpServletResponse response, HttpServletRequest request, String username) {
		try {
			User us = userRepository.getLoginByUsername(username);
			Long userid = us.getId();
			String responce = "failed";
			responce = refreshHistory.call_refresh_easebuzz(transactionid, type, request, userid, username);
			Map<String, String> responseMap = new HashMap<>();
			responseMap.put("responce", responce);
			return ResponseEntity.ok(responseMap);
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro to Visible Data :" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getSubscriberBill(int month, int year, String searchname, int reporttype,
			HttpServletResponse response, String role) {
		SubscriberBillDTO list = new SubscriberBillDTO();
		try {
			if (month != 0 && year != 0 && reporttype != 0) {
				boolean isReception = role.equals(pt.reception) ? is.true_isactive : is.false_isactive;
				String formatmonth = String.format("%02d", month);

				System.out.println("formatmonth***:" + formatmonth + "year:" + year);
				list = c.generateReport(searchname, formatmonth, year, isReception);
//				List<RechargeLogDTO> rlist=c.rechargeList( searchname,  year,  month,  isReception);

				if (reporttype == 2) { // XLS report

					return ResponseEntity.ok(list);
				} else {
					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.SubscriberBillreport(msoobj, ip, isReception, month, year, list, response, c);
					return ResponseEntity.ok().build();
				}

//				return ResponseEntity.ok(rlist);
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("getSubscriberBill:" + e.getMessage());
		}
	}

	public ResponseEntity<?> WalletShareReport(String fromdate, String todate, String role, int operatorid,
			int reporttype, HttpServletResponse response) {
		try {
			List<OperatorWalletShare> list = new ArrayList<>();
			list = c.walletsharelistFromdateTodate(fromdate, todate, operatorid);
			System.out.println("list size  " + list.size());
			response.setContentType("application/pdf");
			String rename = "";
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSXWalletShare(msoobj, list, fromdate, todate, response); // type 0
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.ok(list);

			}
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro to Visible Data :" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getAddonReport(int addonid, HttpServletResponse response) {
		try {
			List<AddonPackDTO> addonlist = c.getAddonDetais(String.valueOf(addonid));

			System.out.println("addonpack:" + addonlist.size());

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "Addon_Package_Channels_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterAddonReport(msoobj, addonlist, response);
			return ResponseEntity.ok().build();

//		return ResponseEntity.ok(addonlist);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAllAddonReport(String role, String username, HttpServletResponse response) {
		try {

			String addonid = "";
			boolean isoperator = role.equals(is.operator);
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				int operatorid = op != null ? op.getOperatorid() : 0;
				String addonlist = c.getAvailableproductByCastypeOperatorId(operatorid, pt.addontype);
				addonid = packagemasterRepository.getAllAddonIdByCastypeTypeAndProductList(pt.rcastype, pt.addontype,
						addonlist);
				addonid = addonid != null ? addonid : "0";
			} else {
				addonid = addonpackRepository.getAddonActiveIds();

				addonid = addonid != null ? addonid : "0";

			}
			List<AddonPackDTO> addonlist = c.getAddonDetais(addonid);

			System.out.println("addonpack:" + addonlist.size());

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String headerKey = "Content-Disposition";
			String rename = "All_Addon_Package_Channels_Report.pdf";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.exporterAddonReport(msoobj, addonlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> UserRechargeHistory(String fromdate, String todate, String role, int userid,
			int reporttype, HttpServletResponse response) {
		try {
			List<SubscriberRechargeLogDTO> list = new ArrayList<>();

			boolean isreception = role.equals(pt.reception);
			if (isreception) {
				list = subscriberrechargelogRepository.getUserRechargeRecep(fromdate, todate, String.valueOf(userid),
						String.valueOf(10));// default
				// useragent
				// 10 set
			} else {
				list = subscriberrechargelogRepository.getUserRecharge(fromdate, todate, String.valueOf(userid),
						String.valueOf(10));

			}

			response.setContentType("application/pdf");
			String rename = "";
			rename = "user_recharge_history_" + fromdate + "_" + todate + ".pdf";

			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSUserRecharge(msoobj, list, fromdate, todate, response);
				return ResponseEntity.ok().build();
			} else if (reporttype == 1) {
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.exportPDFUserRecharge(msoobj, list, fromdate, todate, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.ok(list);
			}
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro to Visible Data :" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getUserDetails(String role, int userid) {
		try {
			List<userlog> list = new ArrayList<>();

			list = userlogRepository.getUserlistId(userid);

			if (!list.isEmpty()) {
				return ResponseEntity.ok(list);
			} else {
				return ResponseEntity.noContent().build();
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

//	@Override
//	public ResponseEntity<?> getModelDetails() {
//		try {
//			List<Model> list = modelrepository.getModelList();
//
//			if (list.isEmpty()) {
//				return ResponseEntity.noContent().build();
//			}
//
//			List<Map<String, Integer>> map = new ArrayList<>();
//			Map<String, Integer> responsemap = new HashMap<>();
//			responsemap.put("All", 0); // only once
//
//			for (Model m : list) {
//				Map<String, Object> responseMap = new HashMap<>();
//
//				// If modelname is numeric, parse; otherwise return as string
//				responseMap.put("modelname", m.getModelname());
//
//				responseMap.put("id", m.getId());
//				map.add(responsemap);
//			}
//
//			return ResponseEntity.ok(map);
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
//		}
//	}

	@Override
	public ResponseEntity<?> getModelDetails() {
		List<Map<String, Integer>> map = new ArrayList<>();
		try {

			List<Model> list = modelrepository.getModelList();

			if (!list.isEmpty()) {
				for (Model m : list) {
					Map<String, Integer> responsemap = new HashMap<>();
					responsemap.put("modelname", Integer.parseInt(m.getModelname()));
					responsemap.put("id", m.getId());
					map.add(responsemap);
				}
				return ResponseEntity.ok(map);
			} else {
				return ResponseEntity.noContent().build();
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> lcoactivesubcount(String model, int operatorid, int castype, int reporttype, boolean batch,
			String areaname, HttpServletResponse response) {
		try {
			System.out.println("model:" + model + "operatorid:" + operatorid + "castype:" + castype + "batch:" + batch
					+ "areaname:" + areaname);
			List<LcoModelwiseActiveSubCountDTO> list = new ArrayList<>();
			int msoend = 0;
			if (batch) {
				msoend = smartcardallocationRepository.getCountMsoEndBatch();

				if (operatorid == 0) {
					list = rechargelogRepository.lcowiseAllOperatorModelwiseCount();// all model
				} else if (operatorid == -1 && castype == 1) {// operator id -1 is bandwidth operator
					list = rechargelogRepository.lcowiseBatchwiseCount("%" + areaname + "%");
				} else if (operatorid == -1 && castype == 0) {
					list = rechargelogRepository.lcowiseBatchwiseAllcaswiseCount("%" + areaname + "%");
				} else {
					list = rechargelogRepository.lcowiseBatchOperatorwiseCount(operatorid);
				}

			} else {
				msoend = smartcardallocationRepository.getCountMsoEndAll();

				if (model.equals("0")) {

					if (operatorid == 0 || areaname.equals("0") || areaname.equalsIgnoreCase("null")) {
						list = rechargelogRepository.lcowiseAllOperatorAllModelCount();
					} else if (operatorid == -1 && castype == 1) {
						list = rechargelogRepository.lcowiseAllOperatorAllModelAreawiseCount("%" + areaname + "%");
					} else if (operatorid == -1 && castype == 0) {
						list = rechargelogRepository
								.lcowiseAllOperatorAllModelAllCaseAreawiseCount("%" + areaname + "%");
					} else if (operatorid == 0 && !areaname.equals("0") && !areaname.equalsIgnoreCase("null")) {

						list = rechargelogRepository.lcoAllmodelAreawise("%" + areaname + "%");
					} else {
						list = rechargelogRepository.lcowiseAllModelOperatorwiseCount(operatorid, "%" + areaname + "%");
					}

				} else {

					if (operatorid == 0 || areaname.equals("0") || areaname.equalsIgnoreCase("null")) {
						list = rechargelogRepository.lcowiseModelwiseAllOperatorCount(model);
					} else if (operatorid == -1 && castype == 1) {
						list = rechargelogRepository.lcowiseModeleAreawiseCount(model, "%" + areaname + "%");
					} else if (operatorid == -1 && castype == 0) {
						list = rechargelogRepository.lcowiseModeleAreaAllcasewiseCount(model, "%" + areaname + "%");
					}

					else {
						list = rechargelogRepository.lcowiseModelOperatorwiseCount(model, operatorid,
								"%" + areaname + "%");
					}

				}
			}

			response.setContentType("application/pdf");
			String rename = "";
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSLco(msoobj, list, msoend, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> lcowiseactiveexpirycount(String month, String year, String todate, int reporttype,
			HttpServletResponse response) {
		try {
			List<ActiveExpiryCountDifferenceDTO> list = new ArrayList<>();

			LocalDate date = LocalDate.parse(todate);
			String tomonth = String.format("%02d", date.getMonthValue());
			String toyear = String.valueOf(date.getYear());

			list = rechargelogRepository.getActiveDeactiveDiffByOperatorId(month, tomonth, year, todate, toyear);

			response.setContentType("application/pdf");
			String rename = "";
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSExpiryDiff(msoobj, list, month, tomonth, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.ok(list);
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> GetTotalOperatorReport(int reporttype, String role, HttpServletResponse response) {

		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			MsoMaster msoobj = c.getMsoMaster();
			System.out.println("total operator report**********");
			List<Map<String, Object>> list = operatorRepository.getAllOperatorListReport();
			switch (reporttype) {

			case 2:
				excelfileGenerator.getTotalOperatorExcel(msoobj, list, response);
				return ResponseEntity.ok().build();

			case 3:

				if (list.size() > 0) {
					return ResponseEntity.ok(list);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			default:
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getTotalOperatorPdf(msoobj, list, response);
				return ResponseEntity.ok().build();

			}

		} catch (Exception e)

		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getLcoTransferReport(String smartcard, int operatorid, String fromdate, String todate,
			int reporttype, HttpServletResponse response, String role, String username) {
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			boolean isoperator = is.operator.equalsIgnoreCase(role);
			if (isoperator) {
				Operator op = operatorRepository.getOperatorByUserid(username);
				if (op == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Given username is not found"));
				}
				operatorid = op.getOperatorid();
			}
			MsoMaster msoobj = c.getMsoMaster();
			System.out.println("total operator report**********");
			List<Map<String, Object>> list = new ArrayList<>();
			String operatorname = "";

			int selection = 0;
			if (operatorid != 0) {
				operatorname = c.getoperatorname(operatorid);
				selection = 1;
				list = smartopupdateHisRepository.getLcoTrasferDetailsByOpid(operatorid);
			} else if ((smartcard != null) && (!smartcard.equals("")) && (!smartcard.equals("0"))
					&& (fromdate.equals("0")) && (todate.equals("0"))) {

				if (isoperator) {
					list = smartopupdateHisRepository.getLcoTrasferDetailsBySmartcardOpid(smartcard, operatorid);
				} else {
					list = smartopupdateHisRepository.getLcoTrasferDetailsBySmartcard(smartcard);
				}

				selection = 2;
			} else if (fromdate != null && todate != null) {

				if (isoperator) {

					list = smartopupdateHisRepository.getLcoTrasferDetailsByFromdateTodateOpid(fromdate, todate,
							operatorid);
				} else {
					list = smartopupdateHisRepository.getLcoTrasferDetailsByFromdateTodate(fromdate, todate);
				}
				selection = 3;
			}

			switch (reporttype) {
			case 2:

				excelfileGenerator.getLcoTransferExcel(msoobj, smartcard, operatorid, fromdate, todate, operatorname,
						list, selection, response);
				return ResponseEntity.ok().build();

			case 3:
				if (list.size() > 0) {
					return ResponseEntity.ok(list);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			default:

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getLcoTransferPdf(msoobj, smartcard, operatorid, fromdate, todate, operatorname, list,
						selection, response);
				return ResponseEntity.ok().build();

			}

		} catch (Exception e)

		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> offlinepaymentsublco(String fromdate, String todate, int operatorid, int retailerid,
			int reporttype, HttpServletResponse response) {
		try {
			List<OfflinePaymentSublcoDTO> list = new ArrayList<>();
			list = retailerrechargelogRepository.sublcoofflinepayment(fromdate, todate, operatorid, retailerid);
			System.out.println("list size  " + list.size());

			response.setContentType("application/pdf");
			String rename = "sublco_offline_payment_history_" + fromdate + "_" + todate + ".pdf";

			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			MsoMaster msoobj = c.getMsoMaster();
			if (reporttype == 2) { // XLS report

				excelfileGenerator.exportXLSOfflineSublco(msoobj, list, fromdate, todate, response); // type 0
				return ResponseEntity.ok().build();
			}
			if (reporttype == 1) { // PDF report

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.PDFOfflineRecharge(msoobj, list, fromdate, todate, response);
				return ResponseEntity.ok().build();
			} else {
				return ResponseEntity.ok(list);

			}
		} catch (Exception e) {
			System.out.println("visible " + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Erro to Sublco Offline Recharge :" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getLcoInvoice(int operatorid, int month, int year, int reporttype,
			HttpServletResponse response) {
		try {
			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String mon = String.format("%02d", month);

				List<Map<String, Object>> list = new ArrayList<>();

				Operator op = c.getOperator(operatorid);

				String todate = Dateformat.GetDateUsingMonthNumberByEndDate(year, month);
				String fromdate = Dateformat.GetDateUsingMonthNumberByStartingDate1(year, month);
				System.out.println("fromdate:" + fromdate + "todate:" + todate + "mon:" + mon + "month" + month);
				if (operatorid != 0) {
					if (!c.checkOperatorInvoice(month, year, operatorid)) {
						return ResponseEntity.status(HttpStatus.NOT_FOUND)
								.body(new MessageResponse("Invoice Not Generated!"));
					}
				}
				if (reporttype == 2 && operatorid == 0)// xls report
				{
					list = operatorInvoiceRepository.getOperatorInvoiceByOpidMonthAndYear(month, year);
					System.out.println("listsize:" + list.size());
					excelfileGenerator.getLcoInvoiceExcel(msoobj, month, year, list, operatorRepository, response);
					return ResponseEntity.ok().build();

				}

				OperatorInvoice opin = operatorInvoiceRepository.getOpInvoiceByOpidMonthAndYear(operatorid, month,
						year);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getLcoInvoicePdf(msoobj, operatorid, month, year, opin, op, fromdate, todate, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));

			}

		} catch (Exception e)

		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getBulkFirstActivationReport(int reporttype, String date, String remarks, int type,
			HttpServletResponse response) {
		try {
			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();

				List<BulkServiceDTO> list = new ArrayList<>();
				if (date == null || date.equals("") || date.equals("0")) {
					if (remarks != null && !remarks.equals("undefined")) {
						if (type == 1) {
							list = bulkservicehisRepository.getFirstTimeActivationRefresh(remarks);
						} else {
							list = bulkservicehisRepository.getBulkSubscriberExtendRefreshList(remarks);
						}
					}
				} else if (remarks != null && date != null) {
					if (type == 1) {
						list = bulkservicehisRepository.getFirstimeActivationFilterlist(remarks, date);
					} else {
						list = bulkservicehisRepository.getBulkSubscriberExtendFilterList(remarks, date);
					}

				}

				String title = getBulkOperationsReportTitle(type);
				if (reporttype == 2)// xls report
				{
					excelfileGenerator.getBulkFirstTimeActivationExcel(msoobj, list, title, type, response);

					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				String rename = title + ".pdf";

				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getBulkFirstTimeActivationPDF(msoobj, list, title, type, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your reprot type"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	private String getBulkOperationsReportTitle(int type) {
		switch (type) {
		case 1:
			return "BULK FIRST TIME ACTIVATION REPORT";
		case 2:
			return "BULK DEACTIVATION REPORT";
		case 3:
			return "BULK REACTIVATION REPORT";
		case 4:
			return "BULK ADDON ACTIVATION REPORT";
		case 5:
			return "BULK ALACARTE ACTIVATION REPORT";
		case 6:
			return "BULK ADDON REMOVE REPORT";
		case 7:
			return "BULK ALACARTE REMOVE REPORT";
		case 8:
			return "BULK SUBSCRIPTION EXTEND REPORT";
		case 9:
			return "BULK BASE CHANGE REPORT";
		case 10:
			return "";
		case 11:
			return "BULK CANCEL SUBSCRIPTION REPORT";
		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	@Override
	public ResponseEntity<?> getServiceLogReport(String fromdate, String todate, String smartcard, int operatorid,
			int reporttype, HttpServletResponse response) {
		try {

			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();

				List<Map<String, Object>> list = c.getServiceHistory(smartcard, fromdate, todate, operatorid);
				fromdate = fromdate == null || fromdate.equals("null") ? "-" : fromdate;
				todate = todate == null || todate.equals("null") ? "-" : todate;
				if (reporttype == 2)// xls report
				{
					excelfileGenerator.getServiceLogExcel(msoobj, list, fromdate, todate, response);

					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				String rename = "Service_history_" + fromdate + "_" + todate + ".pdf";

				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getServiceLogPDF(msoobj, list, fromdate, todate, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your reprot type"));
			}

		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getExpiryPackagePdf(String fromdate, String todate, int operatorid, String role,
			HttpServletResponse response) {
		try {
			List<SubscriberDetails> list = new ArrayList<>();
			boolean isreception = role.equals(pt.reception);
			if (isreception) {
				list = smartcardpackageRepository.getExpirySubscriberListByOperatorReception(fromdate, todate,
						operatorid);
			} else {
				list = smartcardpackageRepository.getExpirySubscriberListByOperatorAll(fromdate, todate, operatorid);
			}
			MsoMaster msoobj = c.getMsoMaster();
			response.setContentType("application/pdf");
			String rename = "Service_history_" + fromdate + "_" + todate + ".pdf";

			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getExpiryPackagePdf(msoobj, list, fromdate, todate, response);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

//	@Override
//	public ResponseEntity<?> getSearchData(String searchname, String role) {
//
//		if (searchname == null || searchname.trim().isEmpty()) {
//			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//					.body(new MessageResponse("Invalid input: searchname is required"));
//		}
//
//		List<SubscriberAccountsDTO> list;
//		boolean isReception = role.equals(pt.reception);
//
//		try {
//
//			System.out.println("searchname:" + searchname);
//			if (isReception) {
//				list = subscriberaccountsRepository.getSearchDetailsForAll1("%" + searchname + "%");
//			} else {
//				list = subscriberaccountsRepository.getSearchDetailsForReception1("%" + searchname + "%");
//			}
//
//			if (list.isEmpty()) {
//
//				if (isReception) {
//					list = subscriberaccountsRepository.getSearchDetailsForReception("%" + searchname + "%");// showing
//																												// all
//																												// data
//																												// and
//																												// fcas
//																												// data
//				} else {
//
//					list = subscriberaccountsRepository.getSearchDetailsForAll("%" + searchname + "%");// not showing
//																										// fcas
//																										// data
//				}
//
//			}
//			if (list.isEmpty()) {
//				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content found"));
//			}
//
//			Map<String, String> responseMap = new HashMap<>();
//			for (SubscriberAccountsDTO sub : list) {
//			
//				responseMap.put("smartcard", sub.getSmartcard());
//			}
//
//			return ResponseEntity.ok(responseMap);
//
//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
//		}
//
//	}

	@Override
	public ResponseEntity<?> getOpLoginReportByOpid(int operatorid, int type, int reporttype, String role,
			String username, HttpServletResponse response) {
		try {

			if (operatorid != 0 && type != 0 && reporttype != 0) {
				boolean issublco = role.equals(is.sublco);
				MsoMaster msoobj = c.getMsoMaster();
				switch (type) {
				case 1: // Suspend Report
				case 2: // Active Report
				case 3: // Deactive Report
				case 4: // today recharge
				case 5: // YesterDay Recharge Report
				case 6: // Today Expiry Report
				case 7: // Tomorrow Expiry Report
				case 8:// Yesterday Expiry Report
				case 9:// Area Change
				case 10:// New Subscribe
				case 11:// active subscription
				case 12:// deactive subscription
				case 13:// connection report
				case 14:// frist timeactivation for mobile app

					return handleReportGeneration(type, reporttype, msoobj, operatorid, role, username, response,
							issublco);
				default:
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Invalid report type"));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	private String getOpLoginReportTitle(int type) {
		switch (type) {
		case 1:
			return "Suspend_Report";
		case 2:
			return "Active_Report";
		case 3:
			return "Deactive_Report";
		case 4:
			return "Today_Recharge_Report";
		case 5:
			return "YesterDay_Recharge_Report";
		case 6:
			return "Today_Expiry_Report";
		case 7:
			return "Tomorrow_Expiry_Report";
		case 8:
			return "Yesterday_Expiry_Report";
		case 9:
			return "Area_Change";
		case 10:
			return "New_Subscriber";
		case 11:
			return "Active_Subscription_Report";
		case 12:
			return "Dective_Subscription_Report";
		case 13:
			return "Total_Connection_Report";
		case 14:// first time activation for mobile app
			return "First_Time_Activation_Report";

		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	private ResponseEntity<?> handleReportGeneration(int type, int reporttype, MsoMaster msoobj, int operatorid,
			String role, String username, HttpServletResponse response, boolean issublco) {
		String fromdate = "";
		String todate = "";
		int useragent = c.getUseragentByRole(role);
		if (type == 4) {
			fromdate = Dateformat.getcurrentdate_ymd();
//			fromdate = "2025-02-01";
			todate = Dateformat.getcurrentdate_ymd();
		} else {
			// type ==5

			fromdate = Dateformat.getyesterdayYmd();
//			fromdate = "2025-02-01";
			todate = Dateformat.getyesterdayYmd();

		}
		List<?> valuelist = c.getOpLoginReportList(type, operatorid, role, fromdate, todate, username, issublco);
		String reportTitle = getOpLoginReportTitle(type);
		String title = getOpLoginTitle(type);
		String opname = "";
		if (issublco) {
			opname = c.getretailername(operatorid);
		} else {
			opname = c.getoperatorname(operatorid);
		}

		if (reporttype == 3) {

			if (valuelist.size() > 0) {
				return ResponseEntity.ok(valuelist);
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

		}

		else if (reporttype == 2) {
			System.out.println("valuelist:" + valuelist.size());
			excelfileGenerator.getOpLoginExcelReport(type, msoobj, title, valuelist, opname, operatorid, reportTitle,
					response, useragent);
			return ResponseEntity.ok().build();

		} else {
			response.setContentType("application/pdf");
			String rename = reportTitle + "_" + fromdate + "_" + todate + ".pdf";

			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + rename;
			response.setHeader(headerKey, headerValue);

//			return ResponseEntity.ok(valuelist);		
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getOpLoginPdfReport(type, msoobj, title, valuelist, opname, operatorid, response, issublco,
					useragent);
			return ResponseEntity.ok().build();

		}
	}

	private String getOpLoginTitle(int type) {
		switch (type) {
		case 1:
			return "SUSPEND REPORT";
		case 2:
			return "ACTIVE REPORT";
		case 3:
			return "DEACTIVE REPORT";
		case 4:
			return "TODAY RECHARGE REPORT";
		case 5:
			return "YESTERDAY RECHARGE REPORT";
		case 6:
			return "TODAY EXPIRY REPORT";
		case 7:
			return "TOMORROW EXPIRY REPORT";
		case 8:
			return "YESTERDAY EXPIRY REPORT";
		case 9:
			return "AREA CHANGE REPORT";
		case 10:
			return "NEW SUBSCRIBER REPORT";
		case 11:
			return "ACTIVE SUBSCRIPTION REPORT";
		case 12:
			return "DEACTIVE SUBSCRIPTION REPORT";
		case 13:
			return "TOTAL CONNECTION REPORT";

		default:
			throw new IllegalArgumentException("Invalid type");
		}
	}

	@Override
	public ResponseEntity<?> getBillCollectionReport(int operatorid, int bill_type, int useragent, String fromdate,
			String todate, String searchname, int reporttype, String username, String role,
			HttpServletResponse response) {
		try {

			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String opname = "";
				if (useragent == 4) {
					RetailerMaster rm = retailermasterRepository.getByRetailerId(operatorid);
					opname = rm.getRetailerName();
				} else {
					opname = c.getoperatorname(operatorid);
				}

				List<Map<String, Object>> list = c.getBillcollectionReport(operatorid, bill_type, useragent, fromdate,
						todate, searchname);

				System.out.println("list:" + list);
				fromdate = fromdate == null || fromdate.equals("null") ? "-" : fromdate;
				todate = todate == null || todate.equals("null") ? "-" : todate;

				if (reporttype == 2)// xls report
				{
					excelfileGenerator.getbillcollectionexcel(msoobj, list, opname, operatorid, fromdate, todate,
							response, is.initial_integer_value);// type 0 for report differentiate

					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				String rename = "Bill_Collection_Report" + fromdate + "_" + todate + ".pdf";

				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getbillcollectionpdf(msoobj, list, opname, operatorid, fromdate, todate, useragent, response,
						is.initial_integer_value);// type 0 for report modification
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your report type"));
			}

		} catch (Exception e) {
			System.out.println("Exception in common class getBillCollectionSmartcardReport:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getBillCollectionSmartcardReport(int operatorid, String smartcard, String fromdate,
			String todate, int reporttype, HttpServletResponse response) {
		try {
			if (reporttype != 0 && operatorid != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String opname = c.getoperatorname(operatorid);

				List<Map<String, Object>> list = c.getBillcollectionReportBySmartcard(operatorid, fromdate, todate,
						smartcard);

				fromdate = fromdate == null || fromdate.equals("null") ? "-" : fromdate;
				todate = todate == null || todate.equals("null") ? "-" : todate;
				if (reporttype == 2)// xls report
				{
					excelfileGenerator.getbillcollectionexcel(msoobj, list, opname, operatorid, fromdate, todate,
							response, is.msoid);// type 1 for report differentiate

					return ResponseEntity.ok().build();

				} else if (reporttype == 3) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					}
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				}

				response.setContentType("application/pdf");
				String rename = "Bill_Collection_Smartcard_Report" + fromdate + "_" + todate + ".pdf";

				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getbillcollectionpdf(msoobj, list, opname, operatorid, fromdate, todate, 2, response,
						is.msoid);// type
									// 1
									// for
									// report
									// differentiation
				return ResponseEntity.ok().build();

//				return ResponseEntity.ok(list);

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new MessageResponse("Please check your report type"));

		} catch (Exception e) {
			System.out.println("Exception in common class getBillCollectionSmartcardReport:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getlcoMonthwiseActivationReport(int operatorid, String fromdate, String todate,
			int reporttype, HttpServletResponse response) {
		try {

			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String opname = c.getoperatorname(operatorid);

				List<Map<String, Object>> list = subscribermstRepository.getMonthiWiseActiveCount(operatorid, fromdate,
						todate);

				fromdate = fromdate == null || fromdate.equals("null") ? "-" : fromdate;
				todate = todate == null || todate.equals("null") ? "-" : todate;

				if (reporttype == 3) {

					if (list.isEmpty()) {
						ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

					}
					return ResponseEntity.ok(list);

				}
				if (reporttype == 2)// xls report
				{
					excelfileGenerator.OperatormonthwiseActiveReport(msoobj, list, opname, operatorid, fromdate, todate,
							response);

					return ResponseEntity.ok().build();

				}
				response.setContentType("application/pdf");
				String rename = "Service_history_" + fromdate + "_" + todate + ".pdf";

				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename;
				response.setHeader(headerKey, headerValue);
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.OperatormonthwiseActiveReport(msoobj, list, opname, operatorid, fromdate, todate, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your report type"));
			}

		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new MessageResponse(e.getMessage()));
		}

	}

	public ResponseEntity<?> getcomboPackageUpdateHistoryReport(String fromdate, String todate, int packageid,
			String role, int reporttype, int packagetype, HttpServletResponse response) {
		try {
			if (reporttype != 0) {
				MsoMaster msoobj = c.getMsoMaster();
				String packagename = "";
				String title = "";
				if (packagetype == 1)// base
				{
					packagename = packRepository.getPackagenameByPackid(packageid);
					title = "BASE PACK";
				} else if (packagetype == 2)// addon
				{
					packagename = addonpackRepository.getAddonpacknameByAddonid(packageid);
					title = "ADDON PACK";
				} else {
					packagename = "All";
					title = "ALL";
				}

				fromdate = (fromdate == null || "undefined".equals(fromdate) || fromdate.isEmpty())
						? Dateformat.getcurrentdate_ymd()
						: fromdate;
				todate = (todate == null || "undefined".equals(todate) || todate.isEmpty())
						? Dateformat.getcurrentdate_ymd()
						: todate;

				List<Map<String, Object>> combolist = new ArrayList<>();

				if ((packagetype == 1 || packagetype == 2) && packageid != 0) {
					combolist = combopackupdatehistoryRepository.getComboUpdateHistoryByFromdateTodatePackid(fromdate,
							todate, packageid);
				} else {
					combolist = combopackupdatehistoryRepository.getComboUpdateHistoryByFromdateTodate(fromdate,
							todate);

				}
				if (reporttype == 3) {
					if (!combolist.isEmpty()) {
						return ResponseEntity.status(HttpStatus.OK).body(combolist);

					}
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

				} else if (reporttype == 1) {
					response.setContentType("application/pdf");
					String rename = "Combopackage_Update_history" + fromdate + "_" + todate + ".pdf";

					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=" + rename;
					response.setHeader(headerKey, headerValue);
					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.combopackageUpdateHistoryPdf(msoobj, combolist, fromdate, todate, packagename, title,
							response);
					return ResponseEntity.ok().build();

				} else {
					excelfileGenerator.combopackageUpdateHistoryExcel(msoobj, combolist, fromdate, todate, packagename,
							title, response);

					return ResponseEntity.ok().build();

				}

			}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getPackageReferenceReport(String fromdate, String todate, String role, int reporttype,
			int packagetype, HttpServletResponse response) {

		try {
			if (reporttype != 0 && packagetype != 0) {
				MsoMaster msoobj = c.getMsoMaster();

				String title = "";
				if (packagetype == 1)// base
				{

					title = "ALL";
				} else if (packagetype == 2)// addon
				{

					title = "BASE PACKAGE";
				} else if (packagetype == 3) {

					title = "ADDON PACKAGE";
				} else {
					title = "ALACARTE";
				}
				fromdate = (fromdate == null || "undefined".equals(fromdate) || fromdate.isEmpty())
						? Dateformat.getcurrentdate_ymd()
						: fromdate;
				todate = (todate == null || "undefined".equals(todate) || todate.isEmpty())
						? Dateformat.getcurrentdate_ymd()
						: todate;

				List<Map<String, Object>> packRefereList = new ArrayList<>();

				if (packagetype == 1) {
					packRefereList = packmasupdateHisRepository.getPackageReferenceDetailsByFrAndToDate(fromdate,
							todate);
				} else {
					packRefereList = packmasupdateHisRepository.getPackageReferenceDetaislByFrTodateAndType(fromdate,
							todate, packagetype);
				}

				if (reporttype == 1) {
					response.setContentType("application/pdf");
					String rename = "Package_Reference_master_report" + fromdate + "_" + todate + ".pdf";

					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=" + rename;
					response.setHeader(headerKey, headerValue);
					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.packageReferecneHistoryPdf(msoobj, packRefereList, fromdate, todate, title, response);
					return ResponseEntity.ok().build();

				} else if (reporttype == 2) {
					excelfileGenerator.packageReferecneHistoryExcel(msoobj, packRefereList, fromdate, todate, title,
							response);

					return ResponseEntity.ok().build();

				} else {
					if (!packRefereList.isEmpty()) {
						return ResponseEntity.status(HttpStatus.OK).body(packRefereList);

					}
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
				}

			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getCaswiseFirsttimeActivationReport(String date, int month, int year, int type,
			int operatorid, String role, int reporttype, int castype, HttpServletResponse response) {
		List<Map<String, Object>> responselist = new ArrayList<>();
		try {
			if (reporttype != 0 && type != 0 && castype != 0) {
				MsoMaster msoobj = c.getMsoMaster();

				String heading = getFirsttimeactivationheading(type, date, month, year);
				String title = getFirsttimeactivationtitle(type);
				boolean isreception = pt.reception.equals(role);
				String monthname = "";
				String operator_name = "";
				if (operatorid > 0) {
					operator_name = c.getoperatorname(operatorid);
				} else {
					operator_name = "ALL";
				}

				if (type == 1) {
					if (date != null && !"undefined".equals(date) && !date.isEmpty()) {
						month = 0;
						year = 0;

						responselist = c.getFirstTimeActivationReportList(date, month, year, type, operatorid, castype,
								reporttype, isreception);
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check date"));
					}
				} else if (type == 2) {
					if (month != 0 && year != 0) {
						date = null;
						monthname = Dateformat.getmonth1(month);
						responselist = c.getFirstTimeActivationReportList(date, month, year, type, operatorid, castype,
								reporttype, isreception);
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please select month and year"));
					}
				} else {
					if (year != 0) {
						date = null;
						month = 0;
						responselist = c.getFirstTimeActivationReportList(date, month, year, type, operatorid, castype,
								reporttype, isreception);
					} else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please select  year"));
					}
				}

				if (reporttype == 1) {
					response.setContentType("application/pdf");
					String rename = "Caswise_Firsttime_activation_Report_" + heading + ".pdf";

					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=" + rename;
					response.setHeader(headerKey, headerValue);
					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.getCaswiseFirsttimeActivationReportPdf(msoobj, responselist, date, month, year, heading,
							title, response, type, monthname);
					return ResponseEntity.ok().build();

				} else if (reporttype == 2) {

					excelfileGenerator.getCaswiseFirsttimeActivationReportExcel(msoobj, responselist, date, month, year,
							heading, title, response, type, monthname, operatorid, operator_name);

					return ResponseEntity.ok().build();

				} else {
					if (!responselist.isEmpty()) {
						return ResponseEntity.status(HttpStatus.OK).body(responselist);

					}
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
				}

			}

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Please check your input"));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new MessageResponse(e.getMessage()));
		}

	}

	private String getFirsttimeactivationheading(int type, String date, int month, int year) {
		String name = "";
		try {
			if (type == 1) {
				name = date;
			} else if (type == 2) {
				String monthname = Dateformat.getmonth1(month);
				name = monthname + "_" + year;

			} else {
				name = String.valueOf(year);
			}

		} catch (Exception e) {
			System.out.println("Exception in getFirsttimeactivationtitle:" + e.getMessage());
		}
		return name;
	}

	private String getFirsttimeactivationtitle(int type) {
		String title = "";
		try {
			if (type == 1) {
				title = "Date_Wise_Firsttime_Activation_Report";
			} else if (type == 2) {
				title = "Month_Wise_Firsttime_Activation_Report";

			} else {
				title = "Year_Wise_Firsttime_Activation_Report";
			}

		} catch (Exception e) {
			System.out.println("Exception in getFirsttimeactivationtitle:" + e.getMessage());
		}
		return title;
	}

	@Override
	public ResponseEntity<?> getpackageListforReport(String role, String username) {
		List<Map<String, String>> responselist = new ArrayList<>();
		try {

			List<Packages> list = packRepository.getActivePackList();
			if (list.size() > 0) {
				for (Packages p : list) {
					Map<String, String> responsemap = new LinkedHashMap<>();
					responsemap.put("packagename", p.getPackagename() + "(" + p.getPackageid() + ")");
					responsemap.put("packageid", String.valueOf(p.getPackageid()));
					responselist.add(responsemap);

				}
			}

			if (responselist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responselist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getaddonpackageListforReport(String role, String username) {
		List<Map<String, String>> responselist = new ArrayList<>();
		try {
			List<AddonPackage> list = addonpackRepository.getAddonActiveList();

			for (AddonPackage p : list) {
				Map<String, String> responsemap = new LinkedHashMap<>();
//				responsemap.put(p.getAddon_package_name().trim() + "(" + p.getId() + ")", p.getId());

				responsemap.put("packagename", p.getAddon_package_name().trim() + "(" + p.getId() + ")");
				responsemap.put("packageid", String.valueOf(p.getId()));
				responselist.add(responsemap);
			}
			if (responselist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responselist);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> asOnDateCasewiseAllProductActiveOrDeactiveSubscriptionReport(String date, int operatorid,
			boolean type, int reporttype, int castype, int optype, String role, HttpServletResponse response) {
		List<AsonDateProductwiseSubscriptionDTO> allproductlist = new ArrayList<>();
		try {
			if (reporttype != 0 && date != null && !"undefined".equals(date)) {
				boolean isreception = role.equalsIgnoreCase(is.rolereception);
				allproductlist = c.getAsondateAllProductReport(type, date, operatorid, castype, isreception);
				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				String operatorname = c.getoperatorname(operatorid);

				System.out.println("As on date active or deactive all product subscription report**********");
				String heading = "";
				if (type == true) {
					heading = "As On Date Active Subscription History";
				} else {
					heading = "As On Date Deactive Subscription History";
				}

				String title = getondatetitle(type);
				if (reporttype == 2) {
					if (allproductlist.size() > 0) {

						excelfileGenerator.asOnDateAllProductActiveOrDeactiveSubscriptionExcel(msoobj, date,
								allproductlist, operatorname, operatorid, heading, title, response);
						return ResponseEntity.ok().build();

					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);

				exporter.asOnDateAllProductActiveOrDeactiveSubscriptionReport(msoobj, date, allproductlist, type,
						operatorid, operatorname, response);
				return ResponseEntity.ok().build();

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getYearlyPaymentCollection(int year, int reportgentype, HttpServletResponse response) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			if (reportgentype != 0) {
				boolean ismvclient = c.getMsoMaster().getMsoName().contains("AJK");

				if (ismvclient) {
					list = rechargelogRepository.PaymentdetailsYearlyAJK(year);
					System.out.println("listajk:" + list);
				} else {
					list = rechargelogRepository.PaymentdetailsYearly(year);
					System.out.println("list:" + list);
				}
				System.out.println("result:" + list.size());
				String rename = "YEARLY_MONTHWISE_COLLECTION_REPORT";
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

				if (reportgentype == 2) { // XLS report
					excelfileGenerator.getxlsDatewisePaymentCollection(msoobj, list, response, 2); // type 0 2 for
																									// yearly report
					return ResponseEntity.ok().build();
				} else { // data
					return ResponseEntity.ok(list);
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get getYearlyPaymentCollection:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getPaymentCollectionReport(int month, int year, HttpServletResponse response,
			int reportgentype) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			String rename = "";
			String title = "";
			if (reportgentype != 0) {

				boolean ismvclient = c.getMsoMaster().getMsoName().contains("AJK");
				if (month != 0 && year != 0) {
					if (ismvclient) {
						list = rechargelogRepository.AJKPaymentDetails(month, year);
					}
					rename = "MONTHLY_DATEWISE_COLLECTION_REPORT";
					title = "MONTHLY DATEWISE COLLECTION REPORT";
				} else if (year != 0) {
					if (ismvclient) {
						list = rechargelogRepository.YearlyAJKPaymentDetails(year);
					}
					rename = "YEARLY_COLLECTION_REPORT";
					title = "YEARLY MONTHWISE COLLECTION REPORT";
				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=" + rename + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();

				if (reportgentype == 2) { // XLS report
					excelfileGenerator.getxlsPaymentCollection(msoobj, list, response, title, rename); // type 0
					return ResponseEntity.ok().build();
				} else { // PDF report
					return ResponseEntity.ok(list);
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in get getPaymentCollectionReport:" + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<?> getDistrictList(String role, String username) {
		List<Map<String, String>> responselist = new ArrayList<>();
		try {

			List<DistrictMaster> list = disMasterRepository.getDistrictList();
			if (list.size() > 0) {
				for (DistrictMaster d : list) {
					Map<String, String> responsemap = new LinkedHashMap<>();
					responsemap.put("districtname", d.getDistrictName() + "(" + d.getId() + ")");
					responsemap.put("districtid", d.getDistrictName());
					responselist.add(responsemap);

				}
			}

			if (responselist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
			return ResponseEntity.ok(responselist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> getReparidSmartcardList(String role, String username, int reporttype,
			HttpServletResponse response) {

		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			MsoMaster msoobj = c.getMsoMaster();
			System.out.println("repair smartcard report**********");

			List<Map<String, Object>> list = repairsmartRepository.getAllRepairsmartcardList();
			switch (reporttype) {

			case 2:
				excelfileGenerator.getsmartcardRepairdExcel(msoobj, list, response);
				return ResponseEntity.ok().build();

			case 3:

				if (list.size() > 0) {
					return ResponseEntity.ok(list);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			case 1:
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getSmartcardRepairPdf(msoobj, list, response);
				return ResponseEntity.ok().build();

			default:
				return null;
			}

		} catch (Exception e)

		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getAreaAndStreetWiseReport(String role, String username, int operatorid, int areaid,
			int streetid, int reporttype, HttpServletResponse response) {

		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			MsoMaster msoobj = c.getMsoMaster();
			System.out.println("areawise  report**********");

			if (operatorid == 0 || areaid == 0 || streetid == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please select operatorid"));
			}
			List<LcoChangeDTO> list = new ArrayList<>();
//			if (areaid == 0) {
//				list = subscribermstRepository.getLcoChangeSubscriberListByOperatorid(operatorid);
//
//			} else if (areaid > 0 && streetid == 0) {
//				list = subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaId(operatorid, areaid);
//			} else if (areaid > 0 && streetid > 0) {
//				list = subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(operatorid,
//						areaid, streetid);
//			}
			List<Integer> intoplist = c.getOperatorListByDistributor(operatorid);

			list = subscribermstRepository.getLcoChangeSubscriberListByOperatoridAreaIdAndStreetId(intoplist, areaid,
					streetid);

			switch (reporttype) {

			case 2:
				excelfileGenerator.getAreawiseStreetExcel(msoobj, list, response);
				return ResponseEntity.ok().build();

			case 3:

				if (list.size() > 0) {
					return ResponseEntity.ok(list);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			case 1:
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getArewiseStreetPdf(msoobj, list, response);
				return ResponseEntity.ok().build();

			default:
				return null;
			}

		} catch (Exception e)

		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> getChannelOrPackageAgeingReport(int reporttype, int type, HttpServletResponse response) {
		try {
			// type 1 is channel ageing,2 is package ageing
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}
			MsoMaster msoobj = c.getMsoMaster();
			List<ChannelAgeingDTO> list = new ArrayList<>();
			String filename = "";
			String title = "";
			if (type == 1) {

				list = c.getChannelAgeing();
				filename = "Channel_Ageing_Report";
				title = "CHANNEL WISE AGEING REPORT";
			} else {
				list = c.getPackageAgeing();
				filename = "Package_Ageing_Report";
				title = "PACKAGE WISE AGEING REPORT";
			}

			switch (reporttype) {

			case 2:
				excelfileGenerator.getChannelAgeingExcel(msoobj, list, response, filename, title);// 1 for channelageing
																									// 2 is
																									// packageageing

				return ResponseEntity.ok().build();

			case 3:

				if (list.size() > 0) {
					return ResponseEntity.ok(list);
				}
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			case 1:
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.channelAgeingPdf(msoobj, list, response, title);// 1 for channelageing and 2 is package ageing
				return ResponseEntity.ok().build();

			default:
				return null;
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<?> uploadFileReconcialiationReport(MultipartFile file, String fromdate, String todate,
			int reporttype, boolean isupload, HttpServletResponse response) {
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			if (file == null || file.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

			String filepath = c.uploadFileCommon(file, 14); // 14 for file upload reconcialiation report

			if (filepath.contains("Please select a valid file")) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(filepath));
			}

			ReconciliationResponse packagecontent = readReconcialiationData(filepath, fromdate, todate, isupload);
			System.out.println("packagecontent:" + packagecontent);
			if (reporttype == 3) {
				if (packagecontent == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Package content is null"));
				}

				if (packagecontent.getMessage() != null) {
					if (packagecontent.getMessage().contains("Success")) {
						return ResponseEntity.ok(new MessageResponse(packagecontent.getMessage()));
					} else {
						return ResponseEntity.badRequest().body(new MessageResponse(packagecontent.getMessage()));

					}

				} else if (packagecontent.getData() == null || packagecontent.getData().isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				} else {
					return ResponseEntity.ok(packagecontent);
				}
			}

			return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
					.body(new MessageResponse("Report type not supported yet"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new MessageResponse("Error: " + e.getMessage()));
		}
	}

	private ReconciliationResponse readReconcialiationData(String filepath, String fromdate, String todate,
			boolean isupload) {
//		List<ReconcialiationDTO> result = new ArrayList<>();
		try (InputStream inputStream = new FileInputStream(filepath);
				Workbook workbook = WorkbookFactory.create(inputStream)) {

			Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath" + filepath);
			System.out.println("process:");
			ReconciliationResponse res = new ReconciliationResponse();
			res = processRowsForReconcialiationData(sheet, fromdate, todate, isupload);
			return res;

		} catch (IOException e) {

			System.err.println("IOException: " + e.getMessage());
			return new ReconciliationResponse(e.getMessage());
		} catch (Exception e) {

			System.err.println("Exception: " + e.getMessage());
			return new ReconciliationResponse(e.getMessage());
		}

	}

//	private List<SubscriberPackHistoryDTO> processRowsForReconcialiationData(Sheet sheet, String fromdate,
//			String todate) {
//
//		List<ReconcialiationDTO> data = new ArrayList<>();
//		List<SubscriberPackHistoryDTO> list_syn = new ArrayList<>();
//		List<SubscriberPackHistoryDTO> totalmismatch = new ArrayList<>();
//		try {
//
////			int rownum = 0;
//			String productname, status, channelname = "";
//			int packId, cproctid = 0;
//			double crate = 0;
//
//			for (int j = 5; j < sheet.getPhysicalNumberOfRows(); j++) {// start form 5 th row
//				System.out.println("11111111");
//				Row row = sheet.getRow(j);
////				smcard = row.getCell(1).getStringCellValue().trim();
////				System.out.println("smartcard:" + smcard);
////				
//				Cell cell = row.getCell(1);
////				packId = Integer.parseInt(row.getCell(2).getStringCellValue().trim());
//				String product = "";
//
//				if (cell.getCellType() == CellType.STRING) {
//					product = cell.getStringCellValue().trim(); // It's a string, no conversion needed
//				} else if (cell.getCellType() == CellType.NUMERIC) {
//					product = String.valueOf(cell.getNumericCellValue()).trim(); // Convert numeric to string
//
//					double numericValue = cell.getNumericCellValue();
//
//					// Check if the value is effectively an integer (no fractional part)
//					if (numericValue == (int) numericValue) {
//						// If it's a whole number, convert it to an integer
//						product = String.valueOf((int) numericValue); // Cast to int to remove decimals
//					} else {
//						// If it's not a whole number, handle it as a floating point
//						product = String.valueOf(numericValue);
//					}
//				}
//
//				System.out.println("cell type:" + cell.getNumericCellValue());
//				System.out.println(
//						"packId:" + product + "cellvalue:" + String.valueOf(cell.getNumericCellValue()).trim());
//				packId = Integer.parseInt(product);
//				System.out.println("packId:" + packId);
//
//				productname = row.getCell(2).getStringCellValue().trim();
//				System.out.println("productname:" + productname);
//
//				status = row.getCell(3).getStringCellValue().trim();
//				System.out.println("status" + status);
//
//				channelname = row.getCell(4).getStringCellValue().trim();
//				System.out.println("channelname" + channelname);
//
//				Cell cell1 = row.getCell(5);
////				packId = Integer.parseInt(row.getCell(2).getStringCellValue().trim());
//				String cproductid = "";
//
//				if (cell1.getCellType() == CellType.STRING) {
//					cproductid = cell1.getStringCellValue().trim(); // It's a string, no conversion needed
//				} else if (cell1.getCellType() == CellType.NUMERIC) {
//					cproductid = String.valueOf(cell1.getNumericCellValue()).trim(); // Convert numeric to string
//
//					double numericValue = cell1.getNumericCellValue();
//
//					// Check if the value is effectively an integer (no fractional part)
//					if (numericValue == (int) numericValue) {
//						// If it's a whole number, convert it to an integer
//						cproductid = String.valueOf((int) numericValue); // Cast to int to remove decimals
//					} else {
//						// If it's not a whole number, handle it as a floating point
//						cproductid = String.valueOf(numericValue);
//					}
//				}
//
//				cproctid = Integer.parseInt(cproductid);
//
//				Cell cell2 = row.getCell(6);
////				packId = Integer.parseInt(row.getCell(2).getStringCellValue().trim());
//				String rate = "";
//
//				if (cell2.getCellType() == CellType.STRING) {
//					rate = cell2.getStringCellValue().trim(); // It's a string, no conversion needed
//				} else if (cell2.getCellType() == CellType.NUMERIC) {
//					rate = String.valueOf(cell2.getNumericCellValue()).trim(); // Convert numeric to string
//
//					double numericValue = cell2.getNumericCellValue();
//
//					// Check if the value is effectively an integer (no fractional part)
//					if (numericValue == (int) numericValue) {
//						// If it's a whole number, convert it to an integer
//						rate = String.valueOf((int) numericValue); // Cast to int to remove decimals
//					} else {
//						// If it's not a whole number, handle it as a floating point
//						rate = String.valueOf(numericValue);
//					}
//				}
//
//				crate = Double.parseDouble(rate);
//
//				String[] channellist = {};
//
//				ReconcialiationDTO recon = new ReconcialiationDTO();
//
//				recon.setCasproductname(productname);
//				recon.setCasproductid(packId);
//				recon.setCaschannelname(channelname);
//				recon.setStatus(status);
//				recon.setChancasprodictid(cproctid);
//				recon.setRate(crate);
//
//				data.add(recon);
//
//				System.out.println("pack id is ==" + packId);
//				System.out.println("productname is ==" + productname);
//				System.out.println("channelname is ==" + channelname);
//				System.out.println("status" + status);
//				System.out.println("crate ==" + crate);
//
//			}
//
//			dataReconciliation(data);
//
//		} catch (Exception e) {
//
//			System.err.println("Exception in process rows for  synchronization report: " + e.getMessage());
//		}
//		return totalmismatch;
//	}

	public ReconciliationResponse processRowsForReconcialiationData(Sheet sheet, String fromdate, String todate,
			boolean isupload) {
//		List<ReconcialiationDTO> list = new ArrayList<>();
		try {
			// Step 1: detect section header row indices
			int baseStart = -1, alacarteStart = -1, addonStart = -1;

			for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
				Row r = sheet.getRow(i);
				if (r == null || r.getCell(0) == null)
					continue;
				String val = r.getCell(0).getCellType() == CellType.STRING
						? r.getCell(0).getStringCellValue().trim().toLowerCase()
						: "";
				if (val.equalsIgnoreCase("base package"))
					baseStart = i + 2;
				else if (val.equalsIgnoreCase("alacarte"))
					alacarteStart = i + 2;
				else if (val.equalsIgnoreCase("addon"))
					addonStart = i + 2;
			}

			int totalRows = sheet.getPhysicalNumberOfRows();
			System.out.println("totalrows:" + totalRows);
			int baseEnd = alacarteStart > 0 ? alacarteStart - 2 : (addonStart > 0 ? addonStart - 2 : totalRows);
			int alacarteEnd = addonStart > 0 ? addonStart - 2 : totalRows;

			System.out.println("totalrows:" + totalRows + "baseend:" + baseEnd + "alacarteend:" + alacarteEnd);

			List<ReconcialiationDTO> allData = new ArrayList<>();
			if (baseStart > 0)
				allData.addAll(parseSection(sheet, baseStart, baseEnd, 1));
			if (alacarteStart > 0)
				allData.addAll(parseSection(sheet, alacarteStart, alacarteEnd, 2));
			if (addonStart > 0)
				allData.addAll(parseSection(sheet, addonStart, totalRows, 3));

			// Now perform reconciliation
			System.out.println("alldata:" + allData);
			ReconciliationResponse res = new ReconciliationResponse();
			res = dataReconciliation(allData, fromdate, todate, isupload);
			System.out.println("res:" + res);
			return res;
		} catch (Exception e) {
			System.out.println("Reconciliation process exception:" + e.getMessage());
			return new ReconciliationResponse(e.getMessage());
		}

	}

	private List<ReconcialiationDTO> parseSection(Sheet sheet, int startRow, int endRow, int type) {
		// Use a map to group by CAS Product ID
		Map<Integer, ReconcialiationDTO> dtoMap = new LinkedHashMap<>();

		System.out.println("startroe:" + startRow + "endRow:" + endRow);
		for (int i = startRow; i < endRow; i++) {
			Row row = sheet.getRow(i);
			if (row == null)
				continue;

			try {
				int casProductId = getIntCell(row.getCell(1));
				String productName = getStringCell(row.getCell(2));
				String status = getStringCell(row.getCell(3));
				String channelName = getStringCell(row.getCell(4));
				int channelProductId = getIntCell(row.getCell(5));
				double rate = getDoubleCell(row.getCell(6));

				System.out.println("casproductid:" + casProductId + "productname:" + productName + "status:" + status
						+ "channelName:" + channelName + "channelproductid:" + channelProductId);

				// Fetch existing DTO or create a new one
				ReconcialiationDTO dto = dtoMap.getOrDefault(casProductId, new ReconcialiationDTO());

				// Set only once if new
				if (!dtoMap.containsKey(casProductId)) {
					dto.setCasproductid(casProductId);
					dto.setCasproductname(productName);
					dto.setStatus(status);
					dto.setRate(rate); // assuming same rate applies for whole product
				}

				// Append channel details
				String existingChanList = dto.getCaschanproduct() != null ? dto.getCaschanproduct() : "";
				String existingChanNames = dto.getCaschannelname() != null ? dto.getCaschannelname() : "";

				dto.setCaschanproduct(existingChanList + channelProductId + ",");
				dto.setCaschannelname(existingChanNames + channelName + " -(" + channelProductId + "),");
				dto.setType(type);
				System.err.println("existingChanList:" + existingChanList + "existingChanNames:" + existingChanNames);

				dtoMap.put(casProductId, dto);

			} catch (Exception e) {
				System.err.println("Error parsing row " + i + ": " + e.getMessage());
			}
		}

		List<ReconcialiationDTO> list = new ArrayList<>(dtoMap.values());
		System.out.println("list reconciliation xl data: " + list);
		return list;
	}

//	private List<ReconcialiationDTO> parseSection(Sheet sheet, int startRow, int endRow) {
//		List<ReconcialiationDTO> list = new ArrayList<>();
//
//		for (int i = startRow; i < endRow; i++) {
//			Row row = sheet.getRow(i);
//			if (row == null)
//				continue;
//			try {
//				int casProductId = getIntCell(row.getCell(1));
//				String productName = getStringCell(row.getCell(2));
//				String status = getStringCell(row.getCell(3));
//				String channelName = getStringCell(row.getCell(4));
//				int channelProductId = getIntCell(row.getCell(5));
//				double rate = getDoubleCell(row.getCell(6));
//
//				System.out.println("casproductid:" + casProductId + "productname:" + productName + "status:" + status
//						+ "channelName:" + channelName + "channelproductid:" + channelProductId);
//
//				String rcasChanlist = "";
//				String rcaschannelname = "";
//				ReconcialiationDTO dto = new ReconcialiationDTO();
//				if (casProductId == dto.getCasproductid()) {
//					rcasChanlist = rcasChanlist + channelProductId + ",";
//					rcaschannelname = rcaschannelname + channelName + "-(" + channelProductId + "),";
//				}
//
//				dto.setCasproductid(casProductId);
//				dto.setCasproductname(productName);
//				dto.setStatus(status);
//				dto.setCaschannelname(rcaschannelname);
//				dto.setCaschanproduct(rcasChanlist);
//				dto.setRate(rate);
//
//				list.add(dto);
//			} catch (Exception e) {
//				System.err.println("Error parsing row " + i + ": " + e.getMessage());
//			}
//		}
//		System.out.println("list reconcilation xl data:" + list);
//		return list;
//	}

	private String getStringCell(Cell cell) {
		if (cell == null)
			return "";
		if (cell.getCellType() == CellType.STRING)
			return cell.getStringCellValue().trim();
		if (cell.getCellType() == CellType.NUMERIC) {
			double d = cell.getNumericCellValue();
			if (d == (int) d)
				return String.valueOf((int) d);
			else
				return String.valueOf(d);
		}
		return "";
	}

	private int getIntCell(Cell cell) {
		String s = getStringCell(cell);
		try {
			return Integer.parseInt(s);
		} catch (Exception e) {
			return 0;
		}
	}

	private double getDoubleCell(Cell cell) {
		String s = getStringCell(cell);
		try {
			return Double.parseDouble(s);
		} catch (Exception e) {
			return 0.0;
		}
	}

//	private List<SubscriberPackHistoryDTO> processRowsForReconcialiationData(Sheet sheet, String fromDate,
//			String toDate) {
//		List<ReconcialiationDTO> data = new ArrayList<>();
//		List<SubscriberPackHistoryDTO> totalMismatch = new ArrayList<>();
//
//		try {
//			for (int rowIndex = 5; rowIndex < sheet.getPhysicalNumberOfRows(); rowIndex++) { // Start from 6th row
//				Row row = sheet.getRow(rowIndex);
//				if (row == null)
//					continue;
//
//				int packId = getIntValue(row.getCell(1));
//				String productName = getStringValue(row.getCell(2));
//				String status = getStringValue(row.getCell(3));
//				String channelName = getStringValue(row.getCell(4));
//				int channelProductId = getIntValue(row.getCell(5));
//				double rate = getDoubleValue(row.getCell(6));
//
//				ReconcialiationDTO recon = new ReconcialiationDTO();
//				recon.setCasproductid(packId);
//				recon.setCasproductname(productName);
//				recon.setStatus(status);
//				recon.setCaschannelname(channelName);
//				recon.setChancasprodictid(channelProductId);
//				recon.setRate(rate);
//
//				data.add(recon);
//
//				// Debugging logs
//				System.out.printf("Processed Row %d: packId=%d, productName=%s, channelName=%s, rate=%.2f%n", rowIndex,
//						packId, productName, channelName, rate);
//			}
//
//			// Run reconciliation
//			dataReconciliation(data);
//
//		} catch (Exception e) {
//			System.err.println("Exception in processing rows for reconciliation report: " + e.getMessage());
//			e.printStackTrace();
//		}
//
//		return totalMismatch;
//	}

//	private String getStringValue(Cell cell) {
//		String value = "";
//		switch (cell.getCellType()) { // In Java 8 use getCellTypeEnum()
//		case STRING:
//			value = cell.getStringCellValue().trim();
//			break;
//		case NUMERIC:
//			double val = cell.getNumericCellValue();
//			if (val == (int) val) {
//				value = String.valueOf((int) val); // no decimal if integer
//			} else {
//				value = String.valueOf(val);
//			}
//			break;
//		default:
//			value = "";
//		}
//		return value;
//	}
//
//	private int getIntValue(Cell cell) {
//		String value = getStringValue(cell);
//		try {
//			return Integer.parseInt(value);
//		} catch (NumberFormatException e) {
//			return 0;
//		}
//	}
//
//	private double getDoubleValue(Cell cell) {
//		String value = getStringValue(cell);
//		try {
//			return Double.parseDouble(value);
//		} catch (NumberFormatException e) {
//			return 0.0;
//		}
//	}

//	private void dataReconciliation(List<ReconcialiationDTO> list) {
//		try {
//			if (list == null || list.isEmpty())
//				return;
//
//			// Group input list by casproductid for quick access
//			Map<Integer, List<ReconcialiationDTO>> dtoMap = list.stream()
//					.collect(Collectors.groupingBy(ReconcialiationDTO::getCasproductid));
//
//			System.out.println("dtomap:" + dtoMap);
//			List<PackageMaster> packages = packagemasterRepository.getallActivePackages();
//			if (packages == null || packages.isEmpty())
//				return;
//
//			for (PackageMaster pk : packages) {
//				int casProductId = pk.getCasproductid();
//				List<ReconcialiationDTO> matchedDTOs = dtoMap.get(casProductId);
//				if (matchedDTOs == null || matchedDTOs.isEmpty())
//					continue;
//
//				System.out.println("matcheddtso:" + matchedDTOs);
//				StringBuilder channelListBuilder = new StringBuilder();
//				StringBuilder casChanIdListBuilder = new StringBuilder();
//
//				for (ReconcialiationDTO dto : matchedDTOs) {
//					if (dto.getCaschannelname() != null && dto.getCaschannelname().contains("-")) {
//						String[] channelParts = dto.getCaschannelname().split("-");
//						System.out.println("channelparts:" + channelParts);
//						channelListBuilder.append(channelParts[0]).append("-(").append(dto.getChancasprodictid())
//								.append("),");
//					}
//					casChanIdListBuilder.append(dto.getChancasprodictid()).append(",");
//				}
//
//				System.out.println("casChaidlistbuilder:" + casChanIdListBuilder);
//				String rcasChanList = removeTrailingComma(casChanIdListBuilder.toString());
//				String channelList = removeTrailingComma(channelListBuilder.toString());
//
//				System.out.println("rcaschanlist:" + rcasChanList + "channellsit:" + channelList);
//
//				// Get RSMS channel data
//				String rsmsChanRawList = "";
//				String rsmsChannelNames = "";
//				String smsPackageName = "";
//				int smsProductId = 0;
//
//				if (pk.getType() == 1) {
//					Packages pkg = packRepository.getPackageActiveByOrderid(casProductId);
//					if (pkg != null) {
//						rsmsChanRawList = pkg.getChannellist();
//						smsPackageName = pkg.getPackagename();
//						smsProductId = pkg.getOrderid();
//					}
//				} else if (pk.getType() == 2) {
//					AddonPackage addon = addonpackRepository.getAddonActiveByorderId(casProductId);
//					if (addon != null) {
//						rsmsChanRawList = addon.getAddon_channel_list();
//						smsPackageName = addon.getAddon_package_name();
//						smsProductId = addon.getOrder_id();
//					}
//				} else {
//					channel ch = chanRepository.getChannelActiveByProductid(casProductId);
//					if (ch != null) {
//						rsmsChanRawList = String.valueOf(ch.getChannelid());
//						smsPackageName = ch.getChannelname();
//						smsProductId = ch.getProduct_id();
//					}
//				}
//
//				String rsmsChanList = "0";
//				if (rsmsChanRawList != null && !rsmsChanRawList.equals("0")) {
//					List<Integer> rsmsChanIds = Arrays.stream(rsmsChanRawList.split(",")).map(String::trim)
//							.filter(s -> !s.isEmpty()).map(Integer::parseInt).collect(Collectors.toList());
//					rsmsChanList = chanRepository.getProductListByChannelid(rsmsChanIds);
//					rsmsChannelNames = chanRepository.getChannelNameByProductid(rsmsChanIds);
//				}
//
//				System.out.println("rsmschanrawlist:" + rsmsChanRawList + "rsmschanlist:" + rsmsChanList
//						+ "rsmschannelname:" + rsmsChannelNames);
//				// Reconciliation logic
//				String missingInRcas = removeCommonChannels(rsmsChanList, rcasChanList);
//				String missingInRsms = removeCommonChannels(rcasChanList, rsmsChanList);
//
//				System.out.println("missinginrcas:" + missingInRcas + "missininrsms:" + missingInRsms);
//
//				boolean isMismatch = !isEmptyChannelList(missingInRcas) || !isEmptyChannelList(missingInRsms);
//
//				// Use the first matched DTO for static fields
//				ReconcialiationDTO base = matchedDTOs.get(0);
//
//				Reconciliationreport report = new Reconciliationreport();
//				report.setCasproductname(base.getCasproductname());
//				report.setCasproductid(casProductId);
//				report.setCasproductlist(channelList);
//				report.setSmsproductname(smsPackageName);
//				report.setSmsproductid(smsProductId);
//				report.setSmsproductlist(rsmsChannelNames);
//				report.setMismatchcas(missingInRcas);
//				report.setMismatchsms(missingInRsms);
//				report.setProducttype(pk.getType());
//				report.setIsmismatch(isMismatch);
//				report.setSyncdate(Dateformat.getcurrentdatetime());
//
//				reconreportRepository.save(report);
//
//				System.out.println("Processed casProductId: " + casProductId + ", Mismatch: " + isMismatch);
//			}
//
//		} catch (Exception e) {
//			System.err.println("Exception in dataReconciliation report: " + e.getMessage());
//			e.printStackTrace();
//		}
//	}

//	private void dataReconciliation(List<ReconcialiationDTO> list) {
//	    try {
//	        if (list == null || list.isEmpty()) return;
//
//	        List<PackageMaster> packageList = packagemasterRepository.getallActivePackages();
//	        if (packageList.isEmpty()) return;
//
//	        for (PackageMaster pkg : packageList) {
//	            List<ReconcialiationDTO> matchedDTOs = list.stream()
//	                    .filter(p -> p.getCasproductid() == pkg.getCasproductid())
//	                    .collect(Collectors.toList());
//
//	            if (matchedDTOs.isEmpty()) continue;
//	            System.out.println("matchedDTOs:" + matchedDTOs);
//	            // Aggregate values
//	            StringBuilder rcasChanIdList = new StringBuilder();
//	            StringBuilder channelList = new StringBuilder();
//	            for (ReconcialiationDTO dto : matchedDTOs) {
//	                String[] chSplit = dto.getCaschannelname().split("-");
//	                if (chSplit.length > 0) {
//	                    channelList.append(chSplit[0])
//	                               .append("-(")
//	                               .append(dto.getChancasprodictid())
//	                               .append("),");
//	                }
//	                rcasChanIdList.append(dto.getChancasprodictid()).append(",");
//	            }
//	            
//	            System.out.println("rcasChanIdList:" + rcasChanIdList + "rcasChanIdList:" + rcasChanIdList);
//
//	            String rcasChannels = rcasChanIdList.toString().replaceAll(",$", "0");
//	            String formattedChannelNames = channelList.toString().replaceAll(",$", "0");
//
//	            System.out.println("rcasChannels:" + rcasChannels + "formattedChannelNames:" + formattedChannelNames);
//	            
//	            
//	            // Get SMS data (package/channel info)
//	            String smsChanList = "";
//	            String packageName = "";
//	            int smsProductId = 0;
//
//	            switch (pkg.getType()) {
//	                case 1: {
//	                    Packages pak = packRepository.getPackageActiveByOrderid(pkg.getCasproductid());
//	                    if (pak != null) {
//	                        smsChanList = pak.getChannellist();
//	                        packageName = pak.getPackagename();
//	                        smsProductId = pak.getOrderid();
//	                    }
//	                    break;
//	                }
//	                case 2: {
//	                    AddonPackage addon = addonpackRepository.getAddonActiveByorderId(pkg.getCasproductid());
//	                    if (addon != null) {
//	                        smsChanList = addon.getAddon_channel_list();
//	                        packageName = addon.getAddon_package_name();
//	                        smsProductId = addon.getOrder_id();
//	                    }
//	                    break;
//	                }
//	                default: {
//	                    channel ch = chanRepository.getChannelActiveByProductid(pkg.getCasproductid());
//	                    if (ch != null) {
//	                        smsChanList = String.valueOf(ch.getChannelid());
//	                        packageName = ch.getChannelname();
//	                        smsProductId = ch.getProduct_id();
//	                    }
//	                    break;
//	                }
//	            }
//
//	            String smsChannelName = "0";
//	            if (smsChanList != null && !smsChanList.equals("0")) {
//	                List<Integer> channelIds = Arrays.stream(smsChanList.split(","))
//	                        .filter(s -> !s.trim().isEmpty())
//	                        .map(String::trim)
//	                        .map(Integer::parseInt)
//	                        .collect(Collectors.toList());
//
//	                smsChanList = chanRepository.getProductListByChannelid(channelIds);
//	                smsChannelName = chanRepository.getChannelNameByProductid(channelIds);
//	            }
//	            System.out.println("smsChannelName:" + smsChannelName + "smsChanList:" + smsChanList);
//	            
//	            // Compare mismatches
//	            String mismatchedCAS = removeCommonChannels(smsChanList, rcasChannels);
//	            String mismatchedSMS = removeCommonChannels(rcasChannels, smsChanList);
//	            System.out.println("mismatchedCAS:" + mismatchedCAS + "mismatchedSMS:" + mismatchedSMS);
//
//	            
//	            boolean isMismatch = !(isEmptyOrZero(mismatchedCAS) && isEmptyOrZero(mismatchedSMS));
//
//	            // Build and save reconciliation report
//	            Reconciliationreport report = new Reconciliationreport();
//	            report.setCasproductname(pkg.getProductname());
//	            report.setCasproductid(pkg.getCasproductid());
//	            report.setCasproductlist(formattedChannelNames);
//	            report.setSmsproductname(packageName);
//	            report.setSmsproductid(smsProductId);
//	            report.setSmsproductlist(smsChannelName);
//	            report.setMismatchcas(mismatchedCAS);
//	            report.setMismatchsms(mismatchedSMS);
//	            report.setProducttype(pkg.getType());
//	            report.setIsmismatch(isMismatch);
//	            report.setSyncdate(Dateformat.getcurrentdatetime());
//	            System.out.println("Processed casProductId: " + pkg.getCasproductid() + ", Mismatch: " + isMismatch);
//	            reconreportRepository.save(report);
//	        }
//
//	    } catch (Exception e) {
//	        System.err.println("Exception in dataReconciliation: " + e.getMessage());
//	        e.printStackTrace();
//	    }
//	}
	private ReconciliationResponse dataReconciliation(List<ReconcialiationDTO> dataList, String fromdate, String todate,
			boolean isupload) {
		List<ReconcialiationDTO> response = new ArrayList<>();

		try

		{

			if (dataList == null || dataList.isEmpty())
				return new ReconciliationResponse("No Data available");
			// Step 1: Ensure only one entry per casProductId
			Map<Integer, ReconcialiationDTO> uniqueMap = new LinkedHashMap<>();
			for (ReconcialiationDTO dto : dataList) {
				uniqueMap.put(dto.getCasproductid(), dto); // Overwrites if duplicate
			}

			// Step 2: Process only unique casProductIds
			for (ReconcialiationDTO r : uniqueMap.values()) {

				int casId = r.getCasproductid();
				int type = r.getType();

				// Clean up trailing commas
				String rcaschnid = removeTrailingComma(r.getCaschanproduct());
				String rcaschannelname = removeTrailingComma(r.getCaschannelname());

				String smsRaw = "";
				String smsName = "";
				int smsProductId = 0;

				// Step 3: Fetch corresponding SMS data based on type
				if (type == 1) {
					Packages p = packRepository.getPackageActiveByOrderid(casId);
					if (p != null) {
						smsRaw = p.getChannellist();
						smsName = p.getPackagename();
						smsProductId = p.getOrderid();
					}
				} else if (type == 2) {
					AddonPackage a = addonpackRepository.getAddonActiveByorderId(casId);
					if (a != null) {
						smsRaw = a.getAddon_channel_list();
						smsName = a.getAddon_package_name();
						smsProductId = a.getOrder_id();
					}
				} else {
					channel ch = chanRepository.getChannelActiveByProductid(casId);
					if (ch != null) {
						smsRaw = String.valueOf(ch.getChannelid());
						smsName = ch.getChannelname();
						smsProductId = ch.getProduct_id();
					}
				}

				System.out.println("smsName: " + smsName + " | smsProductId: " + smsProductId + " | smsRaw: " + smsRaw);

				// Step 4: Build sets for comparison
				Set<String> casSet = Arrays.stream(Optional.ofNullable(rcaschnid).orElse("").split(","))
						.map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());

				Set<String> smsSet = Arrays.stream(Optional.ofNullable(smsRaw).orElse("").split(",")).map(String::trim)
						.filter(s -> !s.isEmpty()).collect(Collectors.toSet());

				// Step 5: Determine mismatches
				Set<String> missingInSms = new HashSet<>(casSet);
				missingInSms.removeAll(smsSet);

				Set<String> missingInCas = new HashSet<>(smsSet);
				missingInCas.removeAll(casSet);

				boolean isMismatch = !(missingInSms.isEmpty() && missingInCas.isEmpty());
				System.out.println("missingInSms: " + missingInSms + " | missingInCas: " + missingInCas
						+ " | mismatch: " + isMismatch);

				// Step 6: Build and save reconciliation report
				Reconciliationreport rep = new Reconciliationreport();
				rep.setCasproductid(casId);
				rep.setCasproductname(r.getCasproductname());
				rep.setCasproductlist(rcaschannelname);
				rep.setSmsproductid(smsProductId);
				rep.setSmsproductname(smsName);

				// Convert SMS product ID list to readable channel names
				List<Integer> smsIds = smsSet.stream().filter(s -> s.matches("\\d+")).map(Integer::parseInt)
						.collect(Collectors.toList());

				String smsChannelNames = chanRepository.getChannelNameByProductid(smsIds);
				rep.setSmsproductlist(smsChannelNames);

				rep.setMismatchcas(String.join(", ", missingInCas));
				rep.setMismatchsms(String.join(", ", missingInSms));
				rep.setProducttype(type);
				rep.setIsmismatch(isMismatch);
				rep.setSyncdate(Dateformat.getcurrentdatetime());

				reconreportRepository.save(rep);
				System.out.println("Saved reconciliation for CAS ID: " + casId);
			}
			if (isupload) {
				String result = "File Uploaded Successfully";
				return new ReconciliationResponse(result);
			} else {

				if (fromdate != null && todate != null && !fromdate.equals("undefined") && !todate.equals("undefined")
						&& !fromdate.equals("0") && !todate.equals("0")) {
					response = reconreportRepository.getReconciliationreportByFromdateTodate(fromdate, todate);

					return new ReconciliationResponse(response);
				}

			}

		} catch (Exception e) {
			System.out.println("Exception in datareconciliation:" + e.getMessage());
			return new ReconciliationResponse(e.getMessage());
		}
		return null;

	}

//	private void dataReconciliation(List<ReconcialiationDTO> dataList) {
//		if (dataList == null || dataList.isEmpty())
//			return;
//
//		for (ReconcialiationDTO r : dataList) {
//
//			int casId = r.getCasproductid();
//			int type = r.getType();
//			String rcaschnid = r.getCaschanproduct();
//			String rcaschannelname = r.getCaschannelname();
//			rcaschannelname = removeTrailingComma(rcaschannelname);
//			rcaschnid = removeTrailingComma(rcaschnid);
//
//			String smsRaw = "";
//			String smsName = "";
//			int smsProductId = 0;
//
//			if (type == 1) {
//				Packages p = packRepository.getPackageActiveByOrderid(casId);
//				if (p != null) {
//					smsRaw = p.getChannellist();
//					smsName = p.getPackagename();
//					smsProductId = p.getOrderid();
//				}
//			} else if (type == 2) {
//				AddonPackage a = addonpackRepository.getAddonActiveByorderId(casId);
//				if (a != null) {
//					smsRaw = a.getAddon_channel_list();
//					smsName = a.getAddon_package_name();
//					smsProductId = a.getOrder_id();
//				}
//			} else {
//				channel ch = chanRepository.getChannelActiveByProductid(casId);
//				if (ch != null) {
//					smsRaw = String.valueOf(ch.getChannelid());
//					smsName = ch.getChannelname();
//					smsProductId = ch.getProduct_id();
//				}
//			}
//			System.out.println("smsName:" + smsName + "smsProductId" + smsProductId + "smsRaw:" + smsRaw);
//
//			Set<String> casSet = Arrays.stream(Optional.ofNullable(rcaschnid).orElse("").split(",")).map(String::trim)
//					.filter(s -> !s.isEmpty()).collect(Collectors.toSet());
//
//			Set<String> smsSet = Arrays.stream(Optional.ofNullable(smsRaw).orElse("").split(",")).map(String::trim)
//					.filter(s -> !s.isEmpty()).collect(Collectors.toSet());
//
//			// Determine mismatches
//			Set<String> missingInSms = new HashSet<>(casSet);
//			missingInSms.removeAll(smsSet);
//
//			Set<String> missingInCas = new HashSet<>(smsSet);
//			missingInCas.removeAll(casSet);
//
//			boolean isMismatch = !(missingInSms.isEmpty() && missingInCas.isEmpty());
//			System.out
//					.println("missingInSms:" + missingInSms + "missingInCas" + missingInCas + "mismatch:" + isMismatch);
//
//			Reconciliationreport rep = new Reconciliationreport();
//			rep.setCasproductid(casId);
//			rep.setCasproductname(r.getCasproductname());
//			rep.setCasproductlist(rcaschannelname);
//			rep.setSmsproductid(smsProductId);
//			rep.setSmsproductname(smsName);
//			List<Integer> smsIds = smsSet.stream().map(Integer::parseInt).collect(Collectors.toList());
//			String smsChannelNames = chanRepository.getChannelNameByProductid(smsIds);
//			rep.setSmsproductlist(smsChannelNames);
//			rep.setMismatchcas(String.join(", ", missingInCas));
//			rep.setMismatchsms(String.join(", ", missingInSms));
//			rep.setProducttype(type);
//			rep.setIsmismatch(isMismatch);
//			rep.setSyncdate(Dateformat.getcurrentdatetime());
//
//			reconreportRepository.save(rep);
//			System.out.println("Saved reconciliation for CAS ID: " + casId);
//
//		}
//
//	}

//	private void dataReconciliation(List<ReconcialiationDTO> dataList) {
//		if (dataList == null || dataList.isEmpty())
//			return;
//
//		// Group CAS data by product ID
//		Map<Integer, List<ReconcialiationDTO>> grouped = dataList.stream()
//				.collect(Collectors.groupingBy(ReconcialiationDTO::getCasproductid));
//
//		for (Map.Entry<Integer, List<ReconcialiationDTO>> entry : grouped.entrySet()) {
//			int casId = entry.getKey();
//			List<ReconcialiationDTO> casRecords = entry.getValue();
//			System.out.println("casRecords:" + casRecords);
//			// Retrieve SMS package(s) for this CAS ID
//			List<PackageMaster> pkgList = packagemasterRepository.getPackageListByCasproductid(casId);
//			if (pkgList == null || pkgList.isEmpty())
//				continue;
//			System.out.println("pkglist:" + pkgList);
//
//			// Use a Set to track which packages were already processed (to avoid
//			// duplicates)
//			Set<Integer> processedPkgIds = new HashSet<>();
//
//			for (PackageMaster pkg : pkgList) {
//				if (!processedPkgIds.add(pkg.getId())) {
//					// already processed this PackageMaster entry
//					continue;
//				}
//
//				int type = pkg.getType();
//
//				// CAS-side channel product IDs
//				Set<String> casSet = casRecords.stream().map(dto -> String.valueOf(dto.getChancasprodictid()))
//						.collect(Collectors.toSet());
//
//				// Fetch SMS-side package/channel data
//				String smsRaw = "";
//				String smsName = "";
//				int smsProductId = 0;
//
//				if (type == 1) {
//					Packages p = packRepository.getPackageActiveByOrderid(casId);
//					if (p != null) {
//						smsRaw = p.getChannellist();
//						smsName = p.getPackagename();
//						smsProductId = p.getOrderid();
//					}
//				} else if (type == 2) {
//					AddonPackage a = addonpackRepository.getAddonActiveByorderId(casId);
//					if (a != null) {
//						smsRaw = a.getAddon_channel_list();
//						smsName = a.getAddon_package_name();
//						smsProductId = a.getOrder_id();
//					}
//				} else {
//					channel ch = chanRepository.getChannelActiveByProductid(casId);
//					if (ch != null) {
//						smsRaw = String.valueOf(ch.getChannelid());
//						smsName = ch.getChannelname();
//						smsProductId = ch.getProduct_id();
//					}
//				}
//				System.out.println("smsName:" + smsName + "smsProductId" + smsProductId + "smsRaw:" + smsRaw);
//				// SMS-side channel IDs
//				Set<String> smsSet = Arrays.stream(Optional.ofNullable(smsRaw).orElse("").split(",")).map(String::trim)
//						.filter(s -> !s.isEmpty()).collect(Collectors.toSet());
//
//				// Determine mismatches
//				Set<String> missingInSms = new HashSet<>(casSet);
//				missingInSms.removeAll(smsSet);
//
//				Set<String> missingInCas = new HashSet<>(smsSet);
//				missingInCas.removeAll(casSet);
//
//				boolean isMismatch = !(missingInSms.isEmpty() && missingInCas.isEmpty());
//				System.out.println(
//						"missingInSms:" + missingInSms + "missingInCas" + missingInCas + "mismatch:" + isMismatch);
//				// Build the reconciliation report
//				ReconcialiationDTO sample = casRecords.get(0);
//
//				Reconciliationreport rep = new Reconciliationreport();
//				rep.setCasproductid(casId);
//				rep.setCasproductname(sample.getCasproductname());
//				rep.setCasproductlist(casRecords.stream().map(d -> {
//					String[] parts = d.getCaschannelname().split("-");
//					return parts[0].trim() + " (" + d.getChancasprodictid() + ")";
//				}).collect(Collectors.joining(", ")));
//				rep.setSmsproductid(smsProductId);
//				rep.setSmsproductname(smsName);
//
//				List<Integer> smsIds = smsSet.stream().map(Integer::parseInt).collect(Collectors.toList());
//				String smsChannelNames = chanRepository.getChannelNameByProductid(smsIds);
//				rep.setSmsproductlist(smsChannelNames);
//
//				rep.setMismatchcas(String.join(", ", missingInCas));
//				rep.setMismatchsms(String.join(", ", missingInSms));
//				rep.setProducttype(type);
//				rep.setIsmismatch(isMismatch);
//				rep.setSyncdate(Dateformat.getcurrentdatetime());
//
//				reconreportRepository.save(rep);
//				System.out.println("Saved reconciliation for CAS ID: " + casId);
//			}
//		}
//	}

	private boolean isEmptyOrZero(String str) {
		return str == null || str.trim().isEmpty() || str.trim().equals("0");
	}

	private boolean isEmptyChannelList(String input) {
		return input == null || input.trim().isEmpty() || input.trim().equals("0");
	}

	private String removeTrailingComma(String input) {
		if (input == null || input.isEmpty())
			return "0";
		return input.endsWith(",") ? input.substring(0, input.length() - 1) : input;
	}

	private static String removeCommonChannels(String smscasProductlist, String rcasChanlist) {
		if (smscasProductlist == null || rcasChanlist == null)
			return "";

		Set<String> smscasSet = Arrays.stream(smscasProductlist.split(",")).map(String::trim).filter(s -> !s.isEmpty())
				.collect(Collectors.toSet());

		Set<String> rcasSet = Arrays.stream(rcasChanlist.split(",")).map(String::trim).filter(s -> !s.isEmpty())
				.collect(Collectors.toSet());

		smscasSet.removeAll(rcasSet);

		return String.join(", ", smscasSet);
	}

	@Override
	public ResponseEntity<?> GetTransactionGroupList() {
		Map<String, Integer> transactionlist = new HashMap<>();
		try {

			List<TransactionGroupMaster> translist = transgroupmasRepository.getAllActiveTransctionGroupList();
			if (translist.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));

			}
			for (TransactionGroupMaster t : translist) {
				transactionlist.put(t.getTransactionGroup(), t.getId());
			}

			return ResponseEntity.status(HttpStatus.OK).body(transactionlist);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));

		}
	}

	@Override
	public ResponseEntity<?> getLcowiseMonthwiseActiveCountReport(String role, String username, int month, int year,
			int operatorid, int reporttype, HttpServletResponse httpresponse) {
		try {
			if (month <= 0 || month > 12) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please check month"));
			}

			if (year <= 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please check year"));
			}

			if (operatorid <= 0) {
				return ResponseEntity.badRequest().body(new MessageResponse("Please check operator id"));
			}

			String fdate = Dateformat.GetDateUsingMonthNumberByStartingDate1(year, month);
			String tdate = Dateformat.GetDateUsingMonthNumberByEndDate(year, month);

			boolean isReception = "ROLE_RECEPTION".equalsIgnoreCase(role);
			String monthname = Dateformat.getmonth1(month);
			monthname = monthname + "-" + year;
			MonthwiseLcoActivationCountDTO response = isReception
					? subscribermstRepository.getAllLcowiseMonthwiseActiveCount(fdate, tdate, operatorid, monthname)
					: subscribermstRepository.getLcowiseMonthwiseActiveCount(fdate, tdate, operatorid, monthname);

			if (response == null) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No data found"));
			}

			System.out.println("fromdate:" + fdate + "todate:" + tdate + "monthanme:" + monthname);

			MsoMaster msoobj = c.getMsoMaster();
			switch (reporttype) {

			case 1:
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getLcowiseMonthwiseActivepdfreport(msoobj, response, monthname, httpresponse);
				return ResponseEntity.ok().build();

			case 2:
				excelfileGenerator.getLcowiseMonthwiseActiveExcel(msoobj, response, monthname, httpresponse);
				return ResponseEntity.ok().build();

			case 3:
				return ResponseEntity.ok(response);

			default:
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse("Invalid report type"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
	public ResponseEntity<?> GetDepairReport(int reporttype, HttpServletResponse response) {
		List<DepairDTO> depairlist = new ArrayList<>();
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your inputs");
			}
			depairlist = depairvcRepository.getDepairReport();
			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			String title = "De-Paired Smartcard Report";
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			if (reporttype == 3) {
				if (depairlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}

				return ResponseEntity.ok(depairlist);

			}
			else if (reporttype == 2) {

				excelfileGenerator.Depair_Xls(msoobj, depairlist, title, response);
				return ResponseEntity.ok().build();

			}
			
			

			response.setContentType("application/pdf");
			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
			String currentDateTime = dateFormatter.format(new java.util.Date());
			String headerKey = "Content-Disposition";
			String headerValue = "attachment; filename=" + title + "_" + currentDateTime + ".pdf";
			response.setHeader(headerKey, headerValue);
			exporter.depair_print_report(msoobj, depairlist, response);
			return ResponseEntity.ok().build();

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in GetBlockSmartcardReport: " + e.getMessage());
		}
	}

}
