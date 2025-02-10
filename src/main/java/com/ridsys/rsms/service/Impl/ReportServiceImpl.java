package com.ridsys.rsms.service.Impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.firewall.HttpStatusRequestRejectedHandler;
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
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.DTO.DashboardBlockDTO;
import com.ridsys.rsms.DTO.DashboardChannelDTO;
import com.ridsys.rsms.DTO.DashboardCustomerBoxDTO;
import com.ridsys.rsms.DTO.DashboardDTO;
import com.ridsys.rsms.DTO.DashboardLcoBoxDTO;
import com.ridsys.rsms.DTO.DashboardMsoDTO;
import com.ridsys.rsms.DTO.DashboardNewDTO;
import com.ridsys.rsms.DTO.DashboardNotExpiryDTO;
import com.ridsys.rsms.DTO.DashboardPackageDTO;
import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.DTO.LcoModelwiseActiveSubCountDTO;
import com.ridsys.rsms.DTO.MailHistoryReportDTO;
import com.ridsys.rsms.DTO.MessageHistoryReporDTO;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.DTO.PairedBoxReportDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberBillDTO;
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
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.Model;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.NetworkSmartcard;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.OperatorWalletShare;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardStatus;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.SubscriberPackageHistory;
import com.ridsys.rsms.models.SynchronizationData;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcard_allocation;
import com.ridsys.rsms.models.userlog;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPackagesRepository;
import com.ridsys.rsms.repository.FingerprintRepository;
import com.ridsys.rsms.repository.MailLogRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.ModelRepository;
import com.ridsys.rsms.repository.OperatorInvoiceRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.OperatorWalletShareRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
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
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.repository.userlogRepository;
import com.ridsys.rsms.responce.MessageResponse;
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
				String casname=casmasterRepository.getCasenameWithoutRcas();
				if (reporttype == 2 && type==1) {
					
					excelfileGenerator.getPackageModificationReportXl(msoobj, list, casname,fromdate,todate,response);

					return ResponseEntity.ok().build();
//
//					if (list.size() > 0) {
//						return ResponseEntity.ok(list);
//					} else {
//						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
//					}

				}
				if (reporttype == 2 && type==2) {

					
					int count=casmasterRepository.getCountWithoutRcas();
					excelfileGenerator.getaddonModificationReportXl(msoobj, list,casname,count,fromdate,todate, response);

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

				if (reporttype == 2) {
					Map<String, Object> responsemap = c.getComboModificationXlsReport();
					if (responsemap.isEmpty()) {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No Content"));
					}
					return ResponseEntity.ok(responsemap);
				}

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("combo modification report**********");
				List<ComboPackageModificationDTO> list = c.getComboModificationPdfReport();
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
				list = c.getProductwiseSubscriberReport(producttype, fromdate, todate);
				if (reporttype == 2) {

					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("Historical package addon alacarte report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					exporter.getProductwiseHistoricalPackAddonAndAlacarteReport(msoobj, ip, fromdate, todate,
							producttype, list, response);
					return ResponseEntity.ok().build();

				}
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check your input");
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Exception in getProductwiseHistoricalPackAddonAndAlacarteReport:" + e.getMessage());
		}

	}

	@Override
	public ResponseEntity<?> getWeeklyActiveOrDeactiveSubscriptionReport(int month, int year, int datetype,
			boolean type, int reporttype, HttpServletResponse response) {
		List<WeeklySubscriptionDTO> list = new ArrayList<>();
		try {
			if (month != 0 && year != 0 && datetype != 0 && reporttype != 0) {

				System.out.println("datetype:" + datetype + "month:" + month + "year" + year);
				String todate = c.getEnddatebyType(datetype, month, year);

				System.out.println("todate:*****" + todate);
				list = type ? packagemasterRepository.getWeeklyActiveySubscriberReport(todate)
						: packagemasterRepository.getWeeklyDeactiveySubscriberReport(todate);
				if (todate != null) {

				}
				if (reporttype == 2)// xls report
				{
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				}

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("Weekly active or deactive subscription report**********");

				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
						subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
				exporter.getWeeklyActiveOrDeactiveSubscriptionReport(msoobj, ip, todate, list, response);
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

	@Override
	public ResponseEntity<?> asOnDateBaseActiveOrDeactiveSubscriptionReport(int operatorid, String date, boolean type,
			int reporttype, String role, HttpServletResponse response) {
		List<AsonDateActiveOrDeactiveSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {

				boolean isreception = role.equals(pt.reception);
				list = c.getasondateActiveOrDeactiveSubscriptionReport(isreception, operatorid, type, date);

				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("As on date active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					String operatorname = c.getoperatorname(operatorid);
					exporter.asOnDateBaseActiveOrDeactiveSubscriptionReport(msoobj, ip, date, list, type, operatorname,
							operatorid, response);
					return ResponseEntity.ok().build();

				}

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
			int reporttype, HttpServletResponse response) {
		List<AddonPackageSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {
				list = c.getasondateAddonpackageSubscriptionReport(date, operatorid, type);
				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("As on date active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);
					String operatorname = c.getoperatorname(operatorid);
					exporter.asOnDateAddonActiveOrDeactiveSubscriptionReport(msoobj, ip, date, list, type, operatorname,
							operatorid, response);
					return ResponseEntity.ok().build();

				}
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
			int reporttype, HttpServletResponse response) {
		List<AlacarteSubscriptionDTO> list = new ArrayList<>();
		try {
			if (reporttype != 0) {

				list = c.getAsondateAlacarteReport(type, date);
				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("As on date active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);

					exporter.asOnDateAlacarteActiveOrDeactiveSubscriptionReport(msoobj, ip, date, list, type, response);
					return ResponseEntity.ok().build();
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}
	}

	public ResponseEntity<?> asOnDateAllProductActiveOrDeactiveSubscriptionReport(String date, int operatorid,
			boolean type, int reporttype, HttpServletResponse response) {
		List<AsonDateProductwiseSubscriptionDTO> allproductlist = new ArrayList<>();
		try {
			if (reporttype != 0) {

				allproductlist = c.getAsondateAllProductReport(type, date, operatorid);
				if (reporttype == 2) {
					if (allproductlist.size() > 0) {
						return ResponseEntity.ok(allproductlist);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {
					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					String operatorname = c.getoperatorname(operatorid);
					System.out.println("As on date active or deactive all product subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository, subscribermstRepository, packagemasterRepository,
							rechargelogRepository, c);

					exporter.asOnDateAllProductActiveOrDeactiveSubscriptionReport(msoobj, ip, date, allproductlist,
							type, operatorid, operatorname, response);
					return ResponseEntity.ok().build();
				}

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
		case 1:
			return isReception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
					: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);
		case 2:
			return isReception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
					: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);
		case 3:
			return isReception ? subscribermstRepository.getDashboardReceptionNewReport()
					: subscribermstRepository.getDashboardAllNewReport();
		case 4:
			return isReception ? subscribermstRepository.getDashboardReceptionNotExpiryReport()
					: subscribermstRepository.getDashboardAllNotExpiryReport();
		case 5:
			return isReception ? subscribermstRepository.getDashboardReceptionExpiryReport()
					: subscribermstRepository.getDashboardAllExpiryReport();
		case 6:
			return isReception ? subscribermstRepository.getDashboardReceptionBlockReport()
					: subscribermstRepository.getDashboardReceptionBlockReport();
		case 7:
			return isReception ? packagemasterRepository.getDashboardReceptionBaseReport()
					: packagemasterRepository.getDashboardAllBaseReport();
		case 8:
			return isReception ? packagemasterRepository.getDashboardReceptionAddonReport()
					: packagemasterRepository.getDashboardAllAddonReport();
		case 9:
			return packagemasterRepository.getDashboardPayChannelReport();
		case 10:
			return packagemasterRepository.getDashboardFTAChannelReport();
		case 11:
			return isReception ? subscribermstRepository.getDashboardReceptionMsoBoxReport()
					: subscribermstRepository.getDashboardAllMsoBoxReport();
		case 12:
			return isReception ? subscribermstRepository.getDashboardReceptionLcoBoxReport()
					: subscribermstRepository.getDashboardAllLcoBoxReport();
		case 13:
			return isReception ? subscribermstRepository.getDashboardReceptionCustomerBoxReport()
					: subscribermstRepository.getDashboardAllCustomerBoxReport();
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
			String yearmonth, String fromdate, String todate, HttpServletResponse response) {
		try {
			int month = 0;
			int year = 0;
			int useragent = c.getUseragentByRole(role);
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
						month, year, fromdate, todate, useragent, response);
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
			int useragent, HttpServletResponse response) {
		List<?> valuelist = getOpDashboardReportList(type, isReception, operatorid, month, year, fromdate, todate,
				useragent);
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
					operatorid, response);
			return ResponseEntity.ok().build();
		}
	}

	private List<?> getOpDashboardReportList(int type, boolean isreception, int operatorid, int month, int year,
			String fromdate, String todate, int useragent) {
		System.out.println("month:" + month + "year:" + year + "fromdate:" + fromdate + "todate:" + todate);
		switch (type) {
		case 1:// connection
			return c.getOperatorDashboardReport(operatorid, isreception, useragent, type);
		case 2:// not expiry
			return isreception ? operatorRepository.getOpDashboardReceptionActivePackageReport(operatorid)
					: operatorRepository.getOpDashboardAllActivePackageReport(operatorid);
		case 3:// expiry
			return isreception ? operatorRepository.getOpDashboardReceptionDeactivePackageReport(operatorid)
					: operatorRepository.getOpDashboardAllDeactivePackageReport(operatorid);
		case 4:// new
			return c.getOperatorDashboardReport(operatorid, isreception, useragent, type);
		case 5:// block
			return isreception ? operatorRepository.getOpDashboardReceptionBlockReport(operatorid)
					: operatorRepository.getOpDashboardAllBlockReport(operatorid);
		case 6:// box in hand
			return isreception ? operatorRepository.getOpDashboardReceptionBoxInHand(operatorid)
					: operatorRepository.getOpDashboardAllBoxInHand(operatorid);
		case 7:// total box
			return isreception ? operatorRepository.getOpDashboardReceptionTotalBox(operatorid)
					: operatorRepository.getOpDashboardAllTotalBox(operatorid);
		case 8:// recharge report
			return c.getopdashboardrechargereport(isreception, operatorid, month, year, type);

		case 9:// retailer report
			return retailermasterRepository.getRetailerListByOperatorId(operatorid);

		case 10:// cancel subscription
			return rechargelogRepository.getCancelsubReportByFromdateTodateOpId(fromdate, todate, operatorid);
		case 11:// productwise report
			return new ArrayList<>();
		case 12:// area wise
			return new ArrayList<>();

		default:
			throw new IllegalArgumentException("Invalid type");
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
			if (reporttype == 2) {
				if (servicelist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(servicelist);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("allservice report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getAllServiceHistoryReportPdf(msoobj, ip, servicelist, fromdate, todate, smartcard, response);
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
			if (reporttype == 2) {
				if (totalsmartlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(totalsmartlist);
			}

//			response.setContentType("application/pdf");
//			DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:HH:mm:ss"); // Use HH for 24-hour format
//			String currentDateTime = dateFormatter.format(new java.util.Date());
//			String headerKey = "Content-Disposition";
//			String headerValue = "attachment; filename=Totalsmartcard" + currentDateTime + ".pdf";
//			response.setHeader(headerKey, headerValue);

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Totalsmartcard report**********");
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
			if (reporttype == 2) {
				if (pairedlist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(pairedlist);
			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("paired report**********");
			PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository,
					subscribermstRepository, packagemasterRepository, rechargelogRepository, c);
			exporter.getPairedSmartcardReportPdf(msoobj, ip, pairedlist, response);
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
			if (reporttype == 2) {
				if (blocklist.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
				}
				return ResponseEntity.ok(blocklist);

			}

			MsoMaster msoobj = c.getMsoMaster();
			String ip = c.getmaster().getSmsIp();
			System.out.println("Blocksmartcard report**********");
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
						: subscribermstRepository.getSuspendHisReportAllFromdateTodate(fromdate, todate);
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
																													// method
																													// is
																													// used
																													// mail
																													// and
																													// finger
																													// print
																													// etc
																													// so
																													// passing
																													// type
																													// value
																													// 1
																													// for
																													// scroll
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
																													// report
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
			exporter.getHistoryReportPdf(msoobj, ip, messagelist, fromdate, todate, 4, title, response);// type 4 for
																										// message
																										// history
																										// history
																										// report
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
	public ResponseEntity<?> getChannelReport(String type, HttpServletResponse response) {
		try {
			List<ChannelDTO> chanlist = new ArrayList<>();
			if (type.equals(pt.all)) {
				chanlist = chanRepository.getallchannels();
			} else if (type.equals(pt.active)) {
				boolean typevalue = is.true_isactive;
				chanlist = chanRepository.getallchannelbyActive(typevalue);
			} else {
				boolean typevalue = is.false_isactive;
				chanlist = chanRepository.getallchannelbyActive(typevalue);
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
				System.out.println("get addonpack list" + addonPackageList);
				for (OverallReportDTO dto : addonPackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));
					dto.setMonthyear(monthStr);
				}
				for (OverallReportDTO dto : alacartePackageList) {
					dto.setCasname(c.getCasName(dto.getCastype()));
					dto.setMonthyear(monthStr);
				}

				System.out.println("alacarte list " + alacartePackageList);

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
					.body("Exception in Overall Broadcaster Report: " + e.getMessage());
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
			int type, int reporttype, int operatorid, HttpServletResponse response, int reportgentype) {

		try {
			List<RechargeLogDTO> list = new ArrayList<>();
			if (reportgentype != 0) {

				if (datetype == 1) {
					switch (reporttype) {
					case 3:
					case 4:
						list = rechargelogRepository.includingGSTDatewiseAll(fromdate, todate, operatorid, type,
								reporttype);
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
						list = rechargelogRepository.includingGSTMonthwiseAll(month, year, operatorid, type,
								reporttype);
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
				System.out.println("report list " + list + " list size   " + list.size());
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
					excelfileGenerator.getxlsDatewisePaymentCollection(msoobj, list, response); // type 0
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
					notallocatedlist = smartallocRepository.getallByisnotallocatedWithFCAS(pt.fcasname);
					break;

				case "ROLE_CUSSERVICE":
					notallocatedlist = smartallocRepository.getallByisnotallocatedWithFCAS(pt.fcasname);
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
			int sublcoid, int useragent, String smartcard, int type, String role, HttpServletResponse response) {
		try {

			List<RechargeLogHistoryDTO> list = new ArrayList<>();
			list = c.getRechargeReport(fromdate, todate, type, String.valueOf(useragent), role, operatorid, smartcard,
					useragent, smartcard);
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

				excelfileGenerator.getxlsInRechargeHistory(list, operatorid, fromdate, todate, type, smartcard,
						operator_name, response); // type 0
				return ResponseEntity.ok().build();

			} else if (reporttype == 1) { // PDF report

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();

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
			int sublcoid, String smartcard, int type, String role, HttpServletResponse response) {
		try {
			boolean isreception = role.equals(pt.reception);

			List<OnlinePaymentDTO> list = new ArrayList<>();
			list = c.onlinepaymentHistory(operatorid, sublcoid, smartcard, type, role, fromdate, todate, isreception);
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
			MsoMaster msoobj = c.getMsoMaster();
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

	public ResponseEntity<?> GetRefreshData(String transactionid, int subid, int operatorid, int type, String role,
			HttpServletResponse response) {
		try {
			String responce = "failed";
			responce = refreshHistory.call_refresh_easebuzz(transactionid, type);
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
			list = operatorwalletshareRepository.walletsharelistFromdateTodate(fromdate, todate, operatorid);
			System.out.println("list size  " + list.size());
			for (OperatorWalletShare op : list) {
				op.setFromopname(operatorRepository.findOperatorNameByOpid(op.getFromopid()).toUpperCase() + " ("
						+ op.getFromopid() + ")");
				op.setToopname(operatorRepository.findOperatorNameByOpid(op.getToopid()).toUpperCase() + " ("
						+ op.getToopid() + ")");
			}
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
	public ResponseEntity<?> getAllAddonReport(HttpServletResponse response) {
		try {
			String addonid = addonpackRepository.getAddonActiveIds();
			addonid = addonid != null ? addonid : "0";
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
			HttpServletResponse response) {
		try {
			List<LcoModelwiseActiveSubCountDTO> list = new ArrayList<>();
			int msoend = 0;
			if (batch) {
				msoend = smartcardallocationRepository.getCountMsoEndBatch();

				if (operatorid == -1 && castype == 1) {
					list = rechargelogRepository.lcowiseBandwidthRcasBatch();
				} else if (operatorid == -1 && castype == 0) {
					list = rechargelogRepository.lcowiseBandwidthAllBatch();
				} else {
					list = rechargelogRepository.lcowiseopmodellistBatch(operatorid);
				}
			} else {
				msoend = smartcardallocationRepository.getCountMsoEndAll();

				if (operatorid == -1 && castype == 1) {
					list = rechargelogRepository.lcowiseBandwidthRcas(model);
				} else if (operatorid == -1 && castype == 0) {
					list = rechargelogRepository.lcowiseBandwidthAll(model);
				} else {
					list = rechargelogRepository.lcowiseopmodellist(operatorid, model);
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

			list = rechargelogRepository.getActiveDeactiveDiffByOperatorId(month, tomonth, year, todate);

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
			if (reporttype != 0) {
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
			int reporttype, HttpServletResponse response) {
		try {
			if (reporttype == 0) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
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
				list = smartopupdateHisRepository.getLcoTrasferDetailsBySmartcard(smartcard);
				selection = 2;
			} else if (fromdate != null && todate != null) {
				list = smartopupdateHisRepository.getLcoTrasferDetailsByFromdateTodate(fromdate, todate);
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
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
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

}
