package com.ridsys.rsms.service.Impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.PdfFileGeneratorPackageMod;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelUpdateHistoryRepository;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.responce.MessageResponse;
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

	@Override
	public ResponseEntity<?> getPackageModificationPdfReport(String fromdate, String todate, int castype, int type,
			int reporttype, HttpServletResponse response) {
		try {

			if (type != 0 && reporttype != 0 && castype != 0) {

				List<PackageModificationDTO> list = c.getPackageModificationReportByFromdateTodateCastype(fromdate,
						todate, castype, type);
				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}
				}

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = type == 1
						? "attachment; filename=Package_Modification_Report_" + currentDateTime + ".pdf"
						: "attachment; filename=Addon_Package_Modification_Report_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("packagemodification report**********");
				System.out.println("fromdate:" + fromdate + "todate:" + todate + "castype:" + castype);

				String from_date = Dateformat.dmy(fromdate); //// dd-mm-yyyy
				String to_date = Dateformat.dmy(todate); //// dd-mm-yyyy
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository);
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

				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=Channel_Modification_Report_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("packagemodification report**********");
				System.out.println("fromdate:" + fromdate + "todate:" + todate);

				String from_date = Dateformat.dmy(fromdate); //// dd-mm-yyyy
				String to_date = Dateformat.dmy(todate); //// dd-mm-yyyy
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository);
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
				response.setContentType("application/pdf");
				DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
				String currentDateTime = dateFormatter.format(new java.util.Date());
				String headerKey = "Content-Disposition";
				String headerValue = "attachment; filename=Combo_Modification_Report_" + currentDateTime + ".pdf";
				response.setHeader(headerKey, headerValue);

				MsoMaster msoobj = c.getMsoMaster();
				String ip = c.getmaster().getSmsIp();
				System.out.println("combo modification report**********");
				List<ComboPackageModificationDTO> list = c.getComboModificationPdfReport();
				PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(combopackupdatehistoryRepository);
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

					response.setContentType("application/pdf");
					DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
					String currentDateTime = dateFormatter.format(new java.util.Date());
					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=Subscription_History_Report_" + currentDateTime + ".pdf";
					response.setHeader(headerKey, headerValue);

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("Historical package addon alacarte report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository);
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

				} else {
					response.setContentType("application/pdf");
					DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
					String currentDateTime = dateFormatter.format(new java.util.Date());
					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=Weekly_Active_Subscription_Report_" + currentDateTime
							+ ".pdf";
					response.setHeader(headerKey, headerValue);

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("Weekly active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository);
					exporter.getWeeklyActiveOrDeactiveSubscriptionReport(msoobj, ip, todate, list, response);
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
					response.setContentType("application/pdf");
					DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
					String currentDateTime = dateFormatter.format(new java.util.Date());
					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=Base_Active_Subscription_Report_" + currentDateTime
							+ ".pdf";
					response.setHeader(headerKey, headerValue);

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("As on date active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository);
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
				list=c.getasondateAddonpackageSubscriptionReport(date, operatorid, type);
				if (reporttype == 2) {
					if (list.size() > 0) {
						return ResponseEntity.ok(list);
					} else {
						return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
					}

				} else {
					
					response.setContentType("application/pdf");
					DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
					String currentDateTime = dateFormatter.format(new java.util.Date());
					String headerKey = "Content-Disposition";
					String headerValue = "attachment; filename=Addon_Active_Subscription_Report_" + currentDateTime
							+ ".pdf";
					response.setHeader(headerKey, headerValue);

					MsoMaster msoobj = c.getMsoMaster();
					String ip = c.getmaster().getSmsIp();
					System.out.println("As on date active or deactive subscription report**********");

					PdfFileGeneratorPackageMod exporter = new PdfFileGeneratorPackageMod(
							combopackupdatehistoryRepository);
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
}
