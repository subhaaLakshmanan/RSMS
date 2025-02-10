package com.ridsys.rsms.comm;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

import com.itextpdf.text.DocumentException;
import com.ridsys.rsms.DTO.ActiveExpiryCountDifferenceDTO;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.AlacarteDTO;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.LcoModelwiseActiveSubCountDTO;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorWalletShare;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.OperatorRepository;

import io.jsonwebtoken.io.IOException;

@Service
public class ExcelFileGenerator {
	public void generateBroadcasterReport(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, HttpServletResponse response, int type,
			boolean isvisible, String broadcastername) throws IOException, java.io.IOException {

		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			style1.setFont(blueFont);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 5000);
			sheet.setColumnWidth(2, 2500);
			sheet.setColumnWidth(3, 4000);
			sheet.setColumnWidth(4, 4000);
			sheet.setColumnWidth(5, 4000);
			sheet.setColumnWidth(6, 4000);
			sheet.setColumnWidth(7, 4000);

			int my = 0;
			int i = 2;
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			XSSFRow row11 = sheet.createRow(0);
			row11.setHeightInPoints(20);
			Cell cell = row11.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("Month Wise Broadcaster Report");

			XSSFRow row111 = sheet.createRow(1);
			row111.setHeightInPoints(20);
			Cell cell1 = row111.createCell(0);
			cell1.setCellValue("Month: " + displaymonth + " - " + year);

			Row row3 = sheet.createRow(i);

			Cell cell16 = row3.createCell(0);
			cell16.setCellStyle(style1);
			cell16.setCellValue("Add-On Package Report");
			Row row4 = sheet.createRow(i + 1);
			Cell cell17 = row4.createCell(0);
			cell17.setCellValue("S.No");
			cell17.setCellStyle(style);

			Cell cell18 = row4.createCell(1);
			cell18.setCellValue("Package Name");
			cell18.setCellStyle(style);

			Cell cell181 = row4.createCell(2);
			cell181.setCellValue("Castype");
			cell181.setCellStyle(style);

			Cell cell19 = row4.createCell(3);
			cell19.setCellStyle(style);

			Cell cell20 = row4.createCell(4);
			cell20.setCellStyle(style);

			Cell cell21 = row4.createCell(5);
			cell21.setCellStyle(style);

			Cell cell22 = row4.createCell(6);
			cell22.setCellStyle(style);

			switch (selectdate) {
			case 1:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 4));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 4));
				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 4));
				cell19.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 5));
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 6));
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 7));
				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));

				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				cell22.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell23 = row4.createCell(my);
			cell23.setCellValue("Subs Average");
			cell23.setCellStyle(style);
			i = i + 2;
			int k = 1;

			for (OverallReportDTO p : addonList) {
				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();
				long wAvg = 0;
				if (type == 0) {
					wAvg = p.getAvg();
				} else {
					wAvg = average(selectdate, w1, w2, w3, w4);

				}
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(k);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p.getProductname());
				Cell cell91 = row1.createCell(2);
				cell91.setCellValue(p.getCasname());

				Cell cell10 = row1.createCell(3);
				Cell cell11 = row1.createCell(4);
				Cell cell12 = row1.createCell(5);
				Cell cell13 = row1.createCell(6);

				switch (selectdate) {
				case 1:

					cell10.setCellValue(p.getW1());
					my = 4;
					break;
				case 2:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					my = 5;
					break;
				case 3:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					cell12.setCellValue(p.getW3());
					my = 6;
					break;
				case 4:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					cell12.setCellValue(p.getW3());
					cell13.setCellValue(p.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(wAvg);
				k++;
				i++;
			}

			Row row5 = sheet.createRow(i);
			Cell cell24 = row5.createCell(0);
			cell24.setCellStyle(style1);
			cell24.setCellValue("Ala-Carte Report");
			Row row6 = sheet.createRow(i + 1);
			Cell cell25 = row6.createCell(0);
			cell25.setCellValue("S.No");
			cell25.setCellStyle(style);

			Cell cell26 = row6.createCell(1);
			cell26.setCellValue("Product Name");
			cell26.setCellStyle(style);

			Cell cell261 = row6.createCell(2);
			cell261.setCellValue("Castype");
			cell261.setCellStyle(style);

			Cell cell27 = row6.createCell(3);
			cell27.setCellStyle(style);
			Cell cell28 = row6.createCell(4);
			cell28.setCellStyle(style);
			Cell cell29 = row6.createCell(5);
			cell29.setCellStyle(style);
			Cell cell30 = row6.createCell(6);
			cell30.setCellStyle(style);

			switch (selectdate) {
			case 1:

				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 4));

				cell27.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:

				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 5));

				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:

				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 6));

				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				cell29.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:

				sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));

				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				cell29.setCellValue("Subs Count as on 21th");
				cell30.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell31 = row6.createCell(my);
			cell31.setCellValue("Subs Average");
			cell31.setCellStyle(style);

			i = i + 2;
			int l = 1;
			for (OverallReportDTO p1 : alaCarteList) {
				double w1 = p1.getW1();
				double w2 = p1.getW2();
				double w3 = p1.getW3();
				double w4 = p1.getW4();
				long wAvg = 0;
				if (type == 0) {
					wAvg = p1.getAvg();
				} else {
					wAvg = average(selectdate, w1, w2, w3, w4);

				}
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(l);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p1.getProductname());
				Cell cell91 = row1.createCell(2);
				cell91.setCellValue(p1.getCasname());

				Cell cell10 = row1.createCell(3);
				Cell cell11 = row1.createCell(4);
				Cell cell12 = row1.createCell(5);
				Cell cell13 = row1.createCell(6);

				switch (selectdate) {
				case 1:
					cell10.setCellValue(p1.getW1());
					my = 4;
					break;
				case 2:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					my = 5;
					break;
				case 3:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					my = 6;
					break;
				case 4:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					cell13.setCellValue(p1.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(wAvg);
				l++;
				i++;
			}
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename" + broadcastername
					+ "Monthwise_broadcaster_report_" + displaymonth.toUpperCase() + "_" + year + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating the report.");
		}
	}

	private long average(int selectdate, double w1, double w2, double w3, double w4) {
		long avg = 0;
		try {
			switch (selectdate) {
			case 4:
				avg = Math.round((w1 + w2 + w3 + w4) / 4);
				break;
			case 3:
				avg = Math.round((w1 + w2 + w3) / 3);
				break;
			case 2:
				avg = Math.round((w1 + w2) / 2);
				break;
			case 1:
				avg = Math.round(w1);
				break;
			}

		} catch (Exception e) {
			System.out.println("average --" + e.getMessage());
		}
		return avg;
	}

	public void generateBroadcasterReportFormat2(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, HttpServletResponse response, int type,
			String broadcastername) throws IOException, java.io.IOException {

		try {

			File file = new File("/home/user/newfile1.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			style1.setFont(blueFont);

			XSSFCellStyle cstyle = workbook.createCellStyle();
			XSSFFont bFont = workbook.createFont();
			bFont.setBold(true);
			cstyle.setFont(bFont);
			cstyle.setAlignment(HorizontalAlignment.RIGHT);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 6500);
			sheet.setColumnWidth(2, 2500);
			sheet.setColumnWidth(3, 6500);
			sheet.setColumnWidth(4, 5500);
			sheet.setColumnWidth(5, 5500);
			sheet.setColumnWidth(6, 5500);
			sheet.setColumnWidth(7, 5500);
			sheet.setColumnWidth(8, 5500);
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");

			int my = 0;
			int i = 1;

			XSSFRow row11 = sheet.createRow(0);
			row11.setHeightInPoints(20);
			Cell cell = row11.createCell(0);
			cell.setCellStyle(style1);
			if (type == 2) {
				cell.setCellValue("MONTHLY BROADCASTER CHANNELWISE REPORT ");
			} else if (type == 3) {
				cell.setCellValue("Month Wise Alacarte With DPO Report");
			}

			XSSFRow row111 = sheet.createRow(1);
			row111.setHeightInPoints(20);
			Cell cell1 = row111.createCell(0);
			cell1.setCellValue("Month: " + displaymonth + " - " + year);

			Row row4 = sheet.createRow(i + 1);
			Cell cell17 = row4.createCell(0);
			cell17.setCellValue("S.No");
			cell17.setCellStyle(style);

			Cell cell18 = row4.createCell(1);
			cell18.setCellValue("Channel Name");
			cell18.setCellStyle(style);

			Cell cell192 = row4.createCell(2);
			cell192.setCellValue("Type");
			cell192.setCellStyle(style);

			Cell cell191 = row4.createCell(3);
			cell191.setCellValue("Subscription Package Name");
			cell191.setCellStyle(style);

			Cell cell19 = row4.createCell(4);
			cell19.setCellStyle(style);

			Cell cell20 = row4.createCell(5);
			cell20.setCellStyle(style);

			Cell cell21 = row4.createCell(6);

			Cell cell22 = row4.createCell(7);

			switch (selectdate) {
			case 1:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));
				cell19.setCellValue("Subs Count as on 7th");
				my = 5;
				break;
			case 2:
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				my = 6;
				break;
			case 3:
				cell21.setCellStyle(style);
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 7));
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				my = 7;
				break;
			case 4:
				cell21.setCellStyle(style);
				cell22.setCellStyle(style);
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 8));
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				cell22.setCellValue("Subs Count as on 28th");
				my = 8;
				break;
			default:
				break;
			}

			Cell cell23 = row4.createCell(my);
			cell23.setCellValue("Subs Average");
			cell23.setCellStyle(style);
			i += 2;
			int k = 1;

			for (OverallReportDTO p : alaCarteList) {
				double c1 = 0;
				double c2 = 0;
				double c3 = 0;
				double c4 = 0;
				long cAvg = 0;
				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();
				long wAvg = 0;
				wAvg = average(selectdate, w1, w2, w3, w4);

				c1 += w1;
				c2 += w2;
				c3 += w3;
				c4 += w4;
				cAvg += wAvg;
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(k);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p.getProductname());

				Cell cell91 = row1.createCell(2);
				cell91.setCellValue("Alacarte");

				Cell cell911 = row1.createCell(3);
				cell911.setCellValue("");

				Cell cell10 = row1.createCell(4);
				Cell cell11 = row1.createCell(5);
				Cell cell12 = row1.createCell(6);
				Cell cell13 = row1.createCell(7);

				switch (selectdate) {
				case 1:
					cell10.setCellValue(w1);
					my = 5;
					break;
				case 2:
					cell10.setCellValue(w1);
					cell11.setCellValue(w2);
					my = 6;
					break;
				case 3:
					cell10.setCellValue(w1);
					cell11.setCellValue(w2);
					cell12.setCellValue(w3);
					my = 7;
					break;
				case 4:
					cell10.setCellValue(w1);
					cell11.setCellValue(w2);
					cell12.setCellValue(w3);
					cell13.setCellValue(w4);
					my = 8;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(wAvg);
				k++;
				i++;

				if (null != p.getPackageDetails()) {

					for (OverallReportDTO pp : p.getPackageDetails()) {
						row1 = sheet.createRow(i);
						w1 = pp.getW1();
						w2 = pp.getW2();
						w3 = pp.getW3();
						w4 = pp.getW4();
						wAvg = 0;
						wAvg = average(selectdate, w1, w2, w3, w4);

						c1 += w1;
						c2 += w2;
						c3 += w3;
						c4 += w4;
						cAvg += wAvg;
						String ptype = pp.getType() == 1 ? "Base" : "Addon";

						Cell cell81 = row1.createCell(0);
						cell81.setCellValue("");
//	                
						sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 1));

						Cell cell91111 = row1.createCell(2);
						cell91111.setCellValue(ptype);

						Cell cell9112 = row1.createCell(3);
						cell9112.setCellValue(pp.getProductname());

						Cell cell102 = row1.createCell(4);
						Cell cell112 = row1.createCell(5);
						Cell cell122 = row1.createCell(6);
						Cell cell132 = row1.createCell(7);

						switch (selectdate) {
						case 1:
							cell102.setCellValue(w1);
							my = 5;
							break;
						case 2:
							cell102.setCellValue(w1);
							cell112.setCellValue(w2);
							my = 6;
							break;
						case 3:
							cell102.setCellValue(w1);
							cell112.setCellValue(w2);
							cell122.setCellValue(w3);
							my = 7;
							break;
						case 4:
							cell102.setCellValue(w1);
							cell112.setCellValue(w2);
							cell122.setCellValue(w3);
							cell132.setCellValue(w4);
							my = 8;
							break;
						default:
							break;
						}

						Cell cell152 = row1.createCell(my);
						cell152.setCellValue(wAvg);
						i++;
					}
					Row row12 = sheet.createRow(i);
					Cell cell152 = row12.createCell(0);
					cell152.setCellValue("TOTAL");
					cell152.setCellStyle(cstyle);
					sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 3));

					Cell cell1521 = row12.createCell(4);
					cell1521.setCellStyle(cstyle);

					Cell cell1522 = row12.createCell(5);
					cell1522.setCellStyle(cstyle);

					Cell cell1523 = row12.createCell(6);

					Cell cell1524 = row12.createCell(7);

					switch (selectdate) {
					case 1:
						cell1521.setCellValue(c1);
						break;
					case 2:
						cell1521.setCellValue(c1);
						cell1522.setCellValue(c2);
						break;
					case 3:
						cell1523.setCellStyle(cstyle);
						cell1521.setCellValue(c1);
						cell1522.setCellValue(c2);
						cell1523.setCellValue(c3);
						break;
					case 4:
						cell1523.setCellStyle(cstyle);
						cell1524.setCellStyle(cstyle);
						cell1521.setCellValue(c1);
						cell1522.setCellValue(c2);
						cell1523.setCellValue(c3);
						cell1524.setCellValue(c4);

						break;
					default:
						break;
					}
					Cell cell1525 = row12.createCell(my);
					cell1525.setCellStyle(cstyle);
					cell1525.setCellValue(cAvg);
					i++;
				} else {
					cell10.setCellStyle(cstyle);
					cell11.setCellStyle(cstyle);
					cell12.setCellStyle(cstyle);
					cell13.setCellStyle(cstyle);
					cell15.setCellStyle(cstyle);
				}

			}

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + broadcastername
					+ "Monthwise_alacarte_dpo_report_" + displaymonth.toUpperCase() + "_" + year + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating the report.");
		}
	}

	public void exportEXCELExcludingGST(MsoMaster msoobj, List<RechargeLogDTO> reportList, int datetype, int type,
			int month, int year, String fdate, String tdate, HttpServletResponse response, int operatorid)
			throws java.io.IOException {

		try {

			if (!reportList.isEmpty()) {

				File file = new File("/home/user/newfile1.xlsx");
				XSSFWorkbook workbook = new XSSFWorkbook();
				XSSFSheet sheet = workbook.createSheet("FirstSheet");

				sheet.setColumnWidth(0, 1500);
				sheet.setColumnWidth(1, 2000);
				sheet.setColumnWidth(2, 5000);
				sheet.setColumnWidth(3, 6500);
				sheet.setColumnWidth(4, 5000);
				sheet.setColumnWidth(5, 5000);
				sheet.setColumnWidth(6, 5000);
				sheet.setColumnWidth(7, 4000);
				sheet.setColumnWidth(8, 4000);

				Row row1 = sheet.createRow((short) 0);
				Cell cell1 = row1.createCell((short) 0);
				String rename = "";
				XSSFFont blueFont = (XSSFFont) workbook.createFont();
				blueFont.setColor(IndexedColors.WHITE.getIndex());

				XSSFCellStyle stylet1 = (XSSFCellStyle) workbook.createCellStyle();
				stylet1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
				stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				stylet1.setAlignment(HorizontalAlignment.CENTER);
				stylet1.setFont(blueFont);

				switch (type) {
				case 1:
					if (datetype == 1) {
						cell1.setCellValue("MONTHWISE RECHARGE REPORT - " + Dateformat.getmonth1(month).toUpperCase()
								+ " " + year);

						rename = "Monthwise_Rechagre_Report-" + Dateformat.getmonth1(month) + " " + year + "";

					} else {
						cell1.setCellValue("DATEWISE RECHARGE REPORT - " + fdate + " - " + tdate);

						rename = "Datewise_Report-" + fdate + "_" + tdate + "";

					}

					break;
				case 2:
					if (datetype == 1) {
						cell1.setCellValue("DATEWISE DETECTION REPORT - " + fdate + " - " + tdate);
						rename = "Datewise_Detection_report" + fdate + " - " + tdate;

					} else if (datetype == 2) {
						cell1.setCellValue("MONTHWISE DETECTION REPORT - " + Dateformat.getmonth1(month).toUpperCase()
								+ " " + year);
						rename = "Monthwise_Detection_report_" + Dateformat.getmonth1(month) + " " + year;

					}
					break;
				default:
					if (datetype == 1) {
						cell1.setCellValue("MONTHWISE RECHARGE AND DETECTION REPORT - "
								+ Dateformat.getmonth1(month).toUpperCase() + " " + year);
						rename = "Monthwise_Recharge_And_Detection_Report" + Dateformat.getmonth1(month) + " " + year;
					} else if (datetype == 2) {

						cell1.setCellValue("DATEWISE RECHARGE AND DETECTION REPORT - " + fdate + " - " + tdate);
						rename = "Datewise_Recharge_And_Detection_Report_" + fdate + " - " + tdate;

					}
					break;
				}
				cell1.setCellStyle(stylet1);
				String columns[] = {};
				if (operatorid == 0) {
					sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));

					columns = new String[] { "S.NO", "LCO ID", "LCO NAME", "ADDRESS", "MOBILE NUMBER",
							"TRANSACTION TYPE", "AMOUNT" };
				} else {
					sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));

					columns = new String[] { "S.NO", "LCO ID", "LCO NAME", "ADDRESS", "MOBILE NUMBER",
							"TRANSACTION TYPE", "TRANSACTION DATE", "AMOUNT" };
				}

				Row row2 = sheet.createRow((short) 1);
				for (int i = 0; i < columns.length; i++) {
					Cell cell4 = row2.createCell((short) i);
					cell4.setCellValue(columns[i]);
					cell4.setCellStyle(stylet1);
				}

				int r = 2;
				for (RechargeLogDTO s : reportList) {

					Row row = sheet.createRow((short) r);
					createCell(row, String.valueOf(r), 0);
					createCell(row, String.valueOf(s.getOperatorid()), 1);
					createCell(row, s.getOperatorname(), 2);
					createCell(row, String.valueOf(s.getAddress()), 3);
					createCell(row, String.valueOf(s.getContactnumber()), 4);
					createCell(row, s.getTransactiongroupname(), 5);
					if (operatorid == 0) {
						createCell(row, String.valueOf(s.getTotal()), 6);
					} else {
						createCell(row, s.getTransactiondate(), 6);
						createCell(row, String.valueOf(s.getTotal()), 7);
					}
//					
					System.out.println("deducttion" + s.getDetection() + " recharge " + s.getRecharge());
					r++;
				}
				System.out.println("type : " + type);
//				if (type == 3) {
//
//					Row row = sheet.createRow((short) r);
//					Cell cell = row.createCell((short) 4);
//					cell.setCellValue("RECHAGRE");
//					Cell cell2 = row.createCell((short) 5);
//					cell2.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getRecharge()));
//
//					Row rowo = sheet.createRow((short) ++r);
//					Cell cell3 = rowo.createCell((short) 4);
//					cell3.setCellValue("(-) DETECTION");
//					Cell cell4 = rowo.createCell((short) 5);
//					cell4.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getDetection()));
//					Row rowt = sheet.createRow((short) ++r);
//					Cell cell5 = rowt.createCell((short) 4);
//					cell5.setCellValue("TOTAL AMOUNT");
//					Cell cell6 = rowt.createCell((short) 5);
//					cell6.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getAmount()));
//
//				} else {
//
//					Row row = sheet.createRow((short) r);
//					Cell cell = row.createCell((short) 4);
//					cell.setCellValue("TOTAL AMOUNT");
//					Cell cell2 = row.createCell((short) 5);
//					cell2.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getAmount()));
//				}

				if (type == 3) {
					//
					Row row = sheet.createRow((short) r);
					Cell cell = row.createCell((short) 5);
					cell.setCellValue("RECHAGRE");
					Cell cell2 = row.createCell((short) 6);
					cell2.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getRecharge()));

					Row rowo = sheet.createRow((short) ++r);
					Cell cell3 = rowo.createCell((short) 5);
					cell3.setCellValue("(-) DETECTION");
					Cell cell4 = rowo.createCell((short) 6);
					cell4.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getDetection()));
					Row rowt = sheet.createRow((short) ++r);
					Cell cell5 = rowt.createCell((short) 5);
					cell5.setCellValue("TOTAL AMOUNT");
					Cell cell6 = rowt.createCell((short) 6);
					cell6.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getAmount()));

				} else {

					Row row = sheet.createRow((short) r);
					Cell cell = row.createCell((short) 5);
					cell.setCellValue("TOTAL AMOUNT");
					Cell cell2 = row.createCell((short) 6);
					cell2.setCellValue(String.valueOf(reportList.get(reportList.size() - 1).getAmount()));
				}
				response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

//		                String encodedFilename = URLEncoder.encode(rename, StandardCharsets.UTF_8.toString());
//			            response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedFilename + ".xlsx\"");
				rename = rename.replace(" ", "_").replace(":", "-");

				response.setHeader("Content-Disposition", "attachment; filename=" + rename + ".xlsx");

				ServletOutputStream outputStream = response.getOutputStream();
				workbook.write(outputStream);
				workbook.close();
				outputStream.flush();
			}

		} catch (Exception e) {
			System.out.println("exception e" + e.getMessage());
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating the report.");
		}
	}

	public Cell createCell(Row row, String value, int i) {
		Cell cell = row.createCell((short) i);
		try {
			cell.setCellValue(value);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cell;
	}

	public void getxlsDatewisePaymentCollection(MsoMaster msoobj, List<RechargeLogDTO> list,
			HttpServletResponse response) {
		try {
			boolean hideCash = msoobj.isHideCashAccount();
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			XSSFFont font = workbook.createFont();
			font.setFontHeightInPoints((short) 10);

			XSSFCellStyle style = workbook.createCellStyle();
			style.setAlignment(HorizontalAlignment.CENTER);
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);

			XSSFCellStyle style4 = workbook.createCellStyle();
			style4.setAlignment(HorizontalAlignment.LEFT);

			XSSFCellStyle style5 = workbook.createCellStyle();
			style5.setAlignment(HorizontalAlignment.LEFT);
			style5.setFont(font);

			XSSFCellStyle style31 = workbook.createCellStyle();
			style31.setAlignment(HorizontalAlignment.RIGHT);
			style31.setFont(font);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle msostyle = workbook.createCellStyle();
			msostyle.setAlignment(HorizontalAlignment.CENTER);
			msostyle.setFillForegroundColor(IndexedColors.TEAL.getIndex());
			msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont msoFont = workbook.createFont();
			msoFont.setColor(IndexedColors.BLACK.getIndex());
			msostyle.setFont(msoFont);

			Row row1 = sheet.createRow(0);
			row1.setHeightInPoints(20);
			Cell cell = row1.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			Row row = sheet.createRow(1);
			row.setHeightInPoints(20);
			Cell Hcell = row.createCell(0);
			Hcell.setCellStyle(msostyle);
			Hcell.setCellValue("MONTHLY DATEWISE COLLECTION REPORT");

			if (!hideCash) {
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 7));

				sheet.setColumnWidth(0, 1500);
				sheet.setColumnWidth(1, 6800);
				sheet.setColumnWidth(2, 6000);
				sheet.setColumnWidth(3, 6000);
				sheet.setColumnWidth(4, 6000);
				sheet.setColumnWidth(5, 6000);
				sheet.setColumnWidth(6, 6000);
				sheet.setColumnWidth(7, 6000);

			} else {
				sheet.setColumnWidth(0, 1500);
				sheet.setColumnWidth(1, 6800);
				sheet.setColumnWidth(2, 6000);
				sheet.setColumnWidth(3, 6000);
				sheet.setColumnWidth(4, 6000);
				sheet.setColumnWidth(5, 6000);
				sheet.setColumnWidth(6, 6000);

				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
			}
			Row row2 = sheet.createRow(2);
			row2.setHeightInPoints(20);
			Cell cell1 = row2.createCell(0);
			cell1.setCellValue("S.No");
			cell1.setCellStyle(style);

			Cell cell20 = row2.createCell(1);
			cell20.setCellValue("DATE");
			cell20.setCellStyle(style);

			Cell cell2 = row2.createCell(2);
			cell2.setCellValue("CHEQUE");
			cell2.setCellStyle(style);

			int nextCol = 3;
			if (!hideCash) {
				Cell cell3 = row2.createCell(nextCol);
				cell3.setCellValue("CASH");
				cell3.setCellStyle(style);
				nextCol++;
			}

			Cell cell4 = row2.createCell(nextCol);
			cell4.setCellValue("ACCOUNT");
			cell4.setCellStyle(style);
			nextCol++;

			Cell cell5 = row2.createCell(nextCol);
			cell5.setCellValue("ONLINE");
			cell5.setCellStyle(style);
			nextCol++;

			Cell cell6 = row2.createCell(nextCol);
			cell6.setCellValue("DEDUCTION");
			cell6.setCellStyle(style);
			nextCol++;

			Cell cell7 = row2.createCell(nextCol);
			cell7.setCellValue("TOTAL");
			cell7.setCellStyle(style);

			int i = 3;
			int j = 1;
			double cheque = 0, cash = 0, online = 0, account = 0, total = 0, detection = 0;
			for (RechargeLogDTO p : list) {

				Row row3 = sheet.createRow(i);
				row3.setHeightInPoints(18);
				Cell cell11 = row3.createCell(0);
				cell11.setCellValue(j);
				cell11.setCellStyle(style3);

				Cell cell121 = row3.createCell(1);
				cell121.setCellValue(p.getTransaction_date());
				cell121.setCellStyle(style4);

				Cell cell12 = row3.createCell(2);
				cell12.setCellValue(p.getCheque());
				cell12.setCellStyle(style3);

				nextCol = 3;
				if (!hideCash) {

					Cell cell13 = row3.createCell(nextCol);
					cell13.setCellValue(p.getCash());
					cell13.setCellStyle(style3);
					nextCol++;
				}

				Cell cell14 = row3.createCell(nextCol);
				cell14.setCellValue(p.getAccount());
				cell14.setCellStyle(style3);
				nextCol++;

				Cell cell15 = row3.createCell(nextCol);
				cell15.setCellValue(p.getOnline());
				cell15.setCellStyle(style3);
				nextCol++;

				Cell cell16 = row3.createCell(nextCol);
				cell16.setCellValue(p.getDetection());
				cell16.setCellStyle(style3);
				nextCol++;

				Cell cell163 = row3.createCell(nextCol);
				cell163.setCellValue(p.getTotal());
				cell163.setCellStyle(style3);

				cheque += p.getCheque();
				cash += p.getCash();
				account += p.getAccount();
				online += p.getOnline();
				total += p.getTotal();
				detection += p.getDetection();

				j++;
				i++;
			}

			Row row3 = sheet.createRow(i);
			Cell cell71 = row3.createCell(1);
			cell71.setCellValue("GRAND TOTAL");
			cell71.setCellStyle(style5);

			Cell cell721 = row3.createCell(2);
			cell721.setCellValue(cheque);
			cell721.setCellStyle(style31);

			nextCol = 3;
			if (!hideCash) {
				Cell cell711 = row3.createCell(nextCol);
				cell711.setCellValue(cash);
				cell711.setCellStyle(style31);
				nextCol++;
			}
			Cell cell731 = row3.createCell(nextCol);
			cell731.setCellValue(account);
			cell731.setCellStyle(style31);
			nextCol++;

			Cell cell741 = row3.createCell(nextCol);
			cell741.setCellValue(online);
			cell741.setCellStyle(style31);
			nextCol++;

			Cell cell751 = row3.createCell(nextCol);
			cell751.setCellValue(detection);
			cell751.setCellStyle(style31);
			nextCol++;

			Cell cell7511 = row3.createCell(nextCol);
			cell7511.setCellValue(total);
			cell7511.setCellStyle(style31);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=MONTHLY_DATEWISE_COLLECTION_REPORT.xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in getxls : " + e.getMessage());
		}

	}

	public void exportXLSIncludingGST(List<RechargeLogDTO> reportList1, CommonClass c, int type, int datetype,
			int reporttype, int operatorid, int month, int year, String fdate, String tdate,
			HttpServletResponse response) throws ClassNotFoundException {
		try {

			File file = new File("/home/user/file1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("Sheet1");

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			String rename = "";
			XSSFFont blueFont = (XSSFFont) workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			XSSFCellStyle stylet1 = (XSSFCellStyle) workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.CENTER);
			stylet1.setFont(blueFont);
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 3000);
			sheet.setColumnWidth(2, 5500);
			sheet.setColumnWidth(3, 7000);
			sheet.setColumnWidth(4, 5500);
			sheet.setColumnWidth(5, 5500);
			sheet.setColumnWidth(6, 4000);
			sheet.setColumnWidth(7, 5000);
			String op_name = (operatorid == 0) ? "ALL OPERATOR" : c.getoperatorname(operatorid);
			switch (type) {
			case 1:// recharge
				if (datetype == 1) {
					cell1.setCellValue(op_name + "(" + c.getpaytemp(reporttype) + "  PAYMENT)"
							+ "DATEWISE RECHARGE REPORT - " + fdate + " - " + tdate);
					rename = "Datewise_Report-" + fdate + "_" + tdate + ".xlsx";
				} else {
					cell1.setCellValue(op_name + "MONTHWISE RECHARGE REPORT - " + "(" + c.getpaytemp(reporttype) + ")"
							+ Dateformat.getmonth1(month).toUpperCase() + " " + year);
					rename = "Monthwise_Rechagre_Report-" + Dateformat.getmonth1(month) + " " + year + ".xlsx";
				}
				break;
			case 6:// detection
				if (datetype == 1) {
					cell1.setCellValue(op_name + "(" + c.getpaytemp(reporttype) + "  PAYMENT)"
							+ "DATEWISE DETECTION REPORT - " + fdate + " - " + tdate);
					rename = "Datewise_Detection_report" + fdate + " - " + tdate + ".xlsx";

				} else if (datetype == 2) {
					cell1.setCellValue(op_name + "(" + c.getpaytemp(reporttype) + "  PAYMENT)"
							+ "MONTHWISE DETECTION REPORT - " + "(" + c.getpaytemp(reporttype) + ")"
							+ Dateformat.getmonth1(month).toUpperCase() + " " + year);
					rename = "Monthwise_Detection_report_" + Dateformat.getmonth1(month) + " " + year + ".xlsx";

				}
				break;
			default:// for all
				if (datetype == 1) {
					cell1.setCellValue(op_name + "(" + c.getpaytemp(reporttype) + "  PAYMENT)"
							+ "DATEWISE RECHARGE AND DETECTION REPORT - " + fdate + " - " + tdate);
					rename = "Datewise_Recharge_And_Detection_Report_" + fdate + " - " + tdate + ".xlsx";

				} else if (datetype == 2) {
					cell1.setCellValue(op_name + "(" + c.getpaytemp(reporttype) + "  PAYMENT)"
							+ "MONTHWISE RECHARGE AND DETECTION REPORT - " + Dateformat.getmonth1(month).toUpperCase()
							+ " " + year);
					rename = "Monthwise_Recharge_And_Detection_Report" + Dateformat.getmonth1(month) + " " + year
							+ ".xlsx";
				}
				break;
			}
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));
			cell1.setCellStyle(stylet1);
			String columns[] = { "S.NO", "LCO NAME", "LCO ID", "PAYMENT MODE", "REMARKS", "TRANSACTION TYPE",
					"TRANSACTION DATE", "AMOUNT" };
			Row row2 = sheet.createRow((short) 1);
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row2.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet1);
			}
			int r = 2;
			for (RechargeLogDTO s : reportList1) {
				Row row = sheet.createRow((short) r);
				createCell(row, String.valueOf(r), 0);
				createCell(row, s.getOperatorname(), 1);
				createCell(row, String.valueOf(s.getOperatorid()), 2);
				createCell(row, String.valueOf(s.getPackagename()), 3);
				createCell(row, String.valueOf(s.getTransactionremarks()), 4);
				createCell(row, s.getTransactiongroupname(), 5);
				createCell(row, String.valueOf(s.getTransactiondate()), 6);
				createCell(row, String.valueOf(s.getTotal()), 7);
				r++;
			}

			rename = rename.replace(" ", "_").replace(":", "-");

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename + "");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("exception in including" + e.getMessage());
		}
	}

	public void generateBroadcasterReportCasewise(MsoMaster msoobj, CommonClass c, int broadcasterid, int selectdate,
			int month, int year, Map<String, List<OverallReportDTO>> reportDTO, String displaymonth,
			HttpServletResponse response, int type, int casid) throws IOException, java.io.IOException {

		try {

			File file = new File("/home/user/newfile1.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			style1.setFont(blueFont);

			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 5000);
			sheet.setColumnWidth(2, 2500);
			sheet.setColumnWidth(3, 4000);
			sheet.setColumnWidth(4, 4000);
			sheet.setColumnWidth(5, 4000);
			sheet.setColumnWidth(6, 4000);
			sheet.setColumnWidth(7, 4000);
			sheet.setColumnWidth(8, 4000);
			int my = 0;
			int i = 2;

			XSSFRow row11 = sheet.createRow(0);
			row11.setHeightInPoints(20);
			Cell cell = row11.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("MONTHLY BROADCASTER REPORT");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));

			XSSFRow row111 = sheet.createRow(1);
			row111.setHeightInPoints(20);
			Cell cell1 = row111.createCell(0);
			cell1.setCellValue("Month: " + displaymonth + " - " + year);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 8));

			Row row3 = sheet.createRow(i);

			Cell cell16 = row3.createCell(0);
			cell16.setCellStyle(style1);
			cell16.setCellValue("Add-On Package Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 8));
			Row row4 = sheet.createRow(i + 1);
			Cell cell17 = row4.createCell(0);
			cell17.setCellValue("S.No");
			cell17.setCellStyle(style);

			Cell cell18 = row4.createCell(1);
			cell18.setCellValue("Package Name");
			cell18.setCellStyle(style);

			Cell cell183 = row4.createCell(2);
			cell183.setCellValue("Channel Name");
			cell183.setCellStyle(style);

			Cell cell181 = row4.createCell(3);
			cell181.setCellValue("Castype");
			cell181.setCellStyle(style);

			Cell cell19 = row4.createCell(4);
			cell19.setCellStyle(style);

			Cell cell20 = row4.createCell(5);
			cell20.setCellStyle(style);

			Cell cell21 = row4.createCell(6);
			cell21.setCellStyle(style);

			Cell cell22 = row4.createCell(7);
			cell22.setCellStyle(style);
			String header7 = "Number of subscribers of the channel on 7th day of the month";
			String header14 = "Number of subscribers of the channel on 14th day of the month";
			String header21 = "Number of subscribers of the channel on 21th day of the month";
			String header28 = "Number of subscribers of the channel on 28th day of the month";
			String headerAvg = "Monthly subscription of the channel/Package";
			switch (selectdate) {
			case 1:
				cell19.setCellValue(header7);
				my = 5;
				break;
			case 2:
				cell19.setCellValue(header7);
				cell20.setCellValue(header14);
				my = 6;
				break;
			case 3:
				cell19.setCellValue(header7);
				cell20.setCellValue(header14);
				cell21.setCellValue(header21);
				my = 7;
				break;
			case 4:
				cell19.setCellValue(header7);
				cell20.setCellValue(header14);
				cell21.setCellValue(header21);
				cell22.setCellValue(header28);
				my = 8;
				break;
			default:
				break;
			}

			Cell cell23 = row4.createCell(my);
			cell23.setCellValue(headerAvg);
			cell23.setCellStyle(style);
			i = i + 2;
			int k = 1;
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			for (OverallReportDTO p : addonList) {
				String channel_namee = "";
				String channel_name = "";
				String channel_name1 = "";
				String channel_name2 = "";
				int count = 0;
				System.out.println("p.getrefernce_id--" + p.getId());
				int broadcaster_id = 0;
				broadcaster_id = c.getBroadcasterId(p.getId());

				if (broadcaster_id == 0) {
					int addon_id = c.getAddonId(p.getId());
					String addonlist = c.getaddon_Channellist(addon_id, 1); // addon package_type=2 addon 1
					String[] addon_ids = addonlist.split(",");
					for (String id : addon_ids) {
						if (id.isEmpty()) {
							id = "0";
						}
						System.out.println("addon_id---" + id);
						int order_id = c.getOrderIdByBroadcasterId(Integer.parseInt(id), broadcasterid);
						System.out.println("order_id--id-" + order_id);
						if (order_id != 0) {
//		                           
							channel_namee = c.getchannellistbyAddonOrderid(order_id);//
							System.out.println("addonchannels---:" + channel_namee);
							if (!channel_namee.isEmpty()) {
								channel_name1 += channel_namee + ",";
								System.out.println("finaladdonchannels--:" + channel_name1);
							}
						}
					}

					// -------------------------------addon---End-------------------------------------
					String alacartelist = c.getaddon_Channellist(addon_id, 1);// alacarte
					String[] alacarte_id = alacartelist.split(",");
					channel_name2 = c.Channelnamefindinset(alacartelist, broadcasterid);
					// -------------------------------alacarte---End-------------------------------------
					channel_name = channel_name1 + channel_name2;
					System.out.println("channel_namesss---" + channel_name);
					String[] parts = channel_name.split(",");

					for (String part : parts) {
						if (!part.trim().isEmpty()) {
							count++;
						}
					}
				} else {
					if (casid == -1) {
						channel_name = c.getchannellistbyAddonOrderid(p.getId());//
					} else {

						if (broadcaster_id == broadcasterid) {
							channel_name = c.getchannelist_with_broadcaster(p.getId(), broadcasterid);//
							if (!channel_name.isEmpty()) {
								channel_name += channel_name;
								System.out.println("final channelnames---@:" + channel_name);

							}
						}

					}
					String[] parts = channel_name.split(",");

					for (String part : parts) {
						if (!part.trim().isEmpty()) {
							count++;
						}
					}
				}

				if (count == 0) {

				} else {
					Row row1 = sheet.createRow(i);
					Cell cell8 = row1.createCell(0);
					cell8.setCellValue(k);

					Cell cell9 = row1.createCell(1);
					cell9.setCellValue(p.getProductname());

					Cell cell92 = row1.createCell(2);
					cell92.setCellValue(String.valueOf("Channel Count :" + count + "\n\n(" + channel_name + ")"));

					Cell cell91 = row1.createCell(3);
					cell91.setCellValue(p.getCasname());

					Cell cell10 = row1.createCell(4);
					Cell cell11 = row1.createCell(5);
					Cell cell12 = row1.createCell(6);
					Cell cell13 = row1.createCell(7);

					switch (selectdate) {
					case 1:
						cell10.setCellValue(p.getW1());
						my = 5;
						break;
					case 2:
						cell10.setCellValue(p.getW1());
						cell11.setCellValue(p.getW2());
						my = 6;
						break;
					case 3:
						cell10.setCellValue(p.getW1());
						cell11.setCellValue(p.getW2());
						cell12.setCellValue(p.getW3());
						my = 7;
						break;
					case 4:
						cell10.setCellValue(p.getW1());
						cell11.setCellValue(p.getW2());
						cell12.setCellValue(p.getW3());
						cell13.setCellValue(p.getW4());
						my = 8;
						break;
					default:
						break;
					}
					Cell cell15 = row1.createCell(my);
					cell15.setCellValue(p.getAvg());
					k++;
					i++;
				}

			}
			Row row5 = sheet.createRow(i);
			Cell cell24 = row5.createCell(0);
			cell24.setCellStyle(style1);
			cell24.setCellValue("Ala-Carte Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 8));
			Row row6 = sheet.createRow(i + 1);
			Cell cell25 = row6.createCell(0);
			cell25.setCellValue("S.No");
			cell25.setCellStyle(style);

			Cell cell26 = row6.createCell(1);
			cell26.setCellValue("Product Name");
			cell26.setCellStyle(style);

			Cell cell261 = row6.createCell(2);
			cell261.setCellValue("Castype");
			cell261.setCellStyle(style);

			Cell cell27 = row6.createCell(3);
			cell27.setCellStyle(style);
			Cell cell28 = row6.createCell(4);
			cell28.setCellStyle(style);
			Cell cell29 = row6.createCell(5);
			cell29.setCellStyle(style);
			Cell cell30 = row6.createCell(6);
			cell30.setCellStyle(style);

			switch (selectdate) {
			case 1:
				cell27.setCellValue(header7);
				my = 4;
				break;
			case 2:
				cell27.setCellValue(header7);
				cell28.setCellValue(header14);
				my = 5;
				break;
			case 3:
				cell27.setCellValue(header7);
				cell28.setCellValue(header14);
				cell29.setCellValue(header21);
				my = 6;
				break;
			case 4:
				cell27.setCellValue(header7);
				cell28.setCellValue(header14);
				cell29.setCellValue(header21);
				cell30.setCellValue(header28);
				my = 7;
				break;
			default:
				break;
			}

			Cell cell31 = row6.createCell(my);
			cell31.setCellValue(headerAvg);
			cell31.setCellStyle(style);

			i = i + 2;
			int l = 1;
			for (OverallReportDTO p1 : alaCarteList) {
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(l);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p1.getProductname());

				Cell cell91 = row1.createCell(2);
				cell91.setCellValue(p1.getCasname());

				Cell cell10 = row1.createCell(3);
				Cell cell11 = row1.createCell(4);
				Cell cell12 = row1.createCell(5);
				Cell cell13 = row1.createCell(6);

				switch (selectdate) {
				case 1:
					cell10.setCellValue(p1.getW1());
					my = 4;
					break;
				case 2:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					my = 5;
					break;
				case 3:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					my = 6;
					break;
				case 4:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					cell13.setCellValue(p1.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(p1.getAvg());
				l++;
				i++;
			}
			FileOutputStream fos = new FileOutputStream(file);
			workbook.write(fos);

			String rename = "Monthly_broadcaster_report" + displaymonth;

			rename = rename.replace(" ", "_").replace(":", "-");

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();
		} catch (Exception e) {
			System.out.println("Error in getxls : " + e.getMessage());
		}
	}

	public void getxls_OVR_ALLWithoutAddAlacarte(int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, HttpServletResponse response)
			throws DocumentException, IOException {

		try {

			File file = new File("/home/user/newfile1.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			style1.setFont(blueFont);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 5000);
			sheet.setColumnWidth(2, 2500);
			sheet.setColumnWidth(3, 4000);
			sheet.setColumnWidth(4, 4000);
			sheet.setColumnWidth(5, 4000);
			sheet.setColumnWidth(6, 4000);
			sheet.setColumnWidth(7, 4000);

			int my = 0;
			int i = 2;

			XSSFRow row11 = sheet.createRow(0);
			row11.setHeightInPoints(20);
			Cell cell = row11.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("Over All Broadcaster Report");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));

			XSSFRow row111 = sheet.createRow(1);
			row111.setHeightInPoints(20);
			Cell cell1 = row111.createCell(0);
			cell1.setCellValue("Month: " + displaymonth + " - " + year);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 7));

			Row row00 = sheet.createRow(i);
//		            row2.setHeightInPoints(20);
//		            row3.setRowNum(i);
			Cell cell160 = row00.createCell(0);
			cell160.setCellStyle(style1);
			cell160.setCellValue("Base Package Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));
			Row row40 = sheet.createRow(i + 1);
			Cell cell170 = row40.createCell(0);
			cell170.setCellValue("S.No");
			cell170.setCellStyle(style);

			Cell cell180 = row40.createCell(1);
			cell180.setCellValue("Package Name");
			cell180.setCellStyle(style);

			Cell cell1801 = row40.createCell(2);
			cell1801.setCellValue("Castype");
			cell1801.setCellStyle(style);

			Cell cell190 = row40.createCell(3);
			cell190.setCellStyle(style);

			Cell cell200 = row40.createCell(4);
			cell200.setCellStyle(style);

			Cell cell210 = row40.createCell(5);
			cell210.setCellStyle(style);

			Cell cell220 = row40.createCell(6);
			cell220.setCellStyle(style);

			switch (selectdate) {
			case 1:
				cell190.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				cell210.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				cell210.setCellValue("Subs Count as on 21th");
				cell220.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell230 = row40.createCell(my);
			cell230.setCellValue("Subs Average");
			cell230.setCellStyle(style);
			i = i + 2;
			int z = 1;
			List<OverallReportDTO> basePackageList = reportDTO.get("basePackageList");

			for (OverallReportDTO p : basePackageList) {

				double wAvg = 0;
				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();

				switch (selectdate) {
				case 4:
					wAvg = Math.round((w1 + w2 + w3 + w4) / 4);
					break;
				case 3:
					wAvg = Math.round((w1 + w2 + w3) / 3);
					break;
				case 2:
					wAvg = Math.round((w1 + w2) / 2);
					break;
				case 1:
					wAvg = Math.round(w1);
					break;
				}
				Row row01 = sheet.createRow(i);
				Cell cell8 = row01.createCell(0);
				cell8.setCellValue(z);

				Cell cell90 = row01.createCell(1);
				cell90.setCellValue(p.getProductname());
//		                cell9.setCellStyle(style);                
				Cell cell910 = row01.createCell(2);
				cell910.setCellValue(p.getCasname());

				Cell cell100 = row01.createCell(3);
				Cell cell110 = row01.createCell(4);
				Cell cell120 = row01.createCell(5);
				Cell cell130 = row01.createCell(6);

				switch (selectdate) {
				case 1:
					cell100.setCellValue(p.getW1());
					my = 4;
					break;
				case 2:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					my = 5;
					break;
				case 3:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					cell120.setCellValue(p.getW3());
					my = 6;
					break;
				case 4:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					cell120.setCellValue(p.getW3());
					cell130.setCellValue(p.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell155 = row01.createCell(my);
				cell155.setCellValue(wAvg);
				z++;
				i++;
			}

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition",
					"attachment; filename=OverAll_broadcaster_report" + displaymonth + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in getxls : " + e.getMessage());
		}
	}

	public void getxls_OVR_ALL(MsoMaster msoobj, CommonClass c, int broadcasterid, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, HttpServletResponse response, int type,
			int casid) throws IOException, java.io.IOException {

		try {

			File file = new File("/home/user/newfile1.xlsx");
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());
			style1.setFont(blueFont);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 5000);
			sheet.setColumnWidth(2, 2500);
			sheet.setColumnWidth(3, 4000);
			sheet.setColumnWidth(4, 4000);
			sheet.setColumnWidth(5, 4000);
			sheet.setColumnWidth(6, 4000);
			sheet.setColumnWidth(7, 4000);

			int my = 0;
			int i = 2;

			XSSFRow row11 = sheet.createRow(0);
			row11.setHeightInPoints(20);
			Cell cell = row11.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("Over All Broadcaster Report");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 7));

			XSSFRow row111 = sheet.createRow(1);
			row111.setHeightInPoints(20);
			Cell cell1 = row111.createCell(0);
			cell1.setCellValue("Month: " + displaymonth + " - " + year);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 7));

			Row row00 = sheet.createRow(i);
//		            row2.setHeightInPoints(20);
//		            row3.setRowNum(i);
			Cell cell160 = row00.createCell(0);
			cell160.setCellStyle(style1);
			cell160.setCellValue("Base Package Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));
//		            sheet.addMergedRegion(new CellRangeAddress(i, 0, 0, 6));
			Row row40 = sheet.createRow(i + 1);
			Cell cell170 = row40.createCell(0);
			cell170.setCellValue("S.No");
			cell170.setCellStyle(style);

			Cell cell180 = row40.createCell(1);
			cell180.setCellValue("Package Name");
			cell180.setCellStyle(style);

			Cell cell1801 = row40.createCell(2);
			cell1801.setCellValue("Castype");
			cell1801.setCellStyle(style);

			Cell cell190 = row40.createCell(3);
			cell190.setCellStyle(style);

			Cell cell200 = row40.createCell(4);
			cell200.setCellStyle(style);

			Cell cell210 = row40.createCell(5);
			cell210.setCellStyle(style);

			Cell cell220 = row40.createCell(6);
			cell220.setCellStyle(style);

			switch (selectdate) {
			case 1:
				cell190.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				cell210.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:
				cell190.setCellValue("Subs Count as on 7th");
				cell200.setCellValue("Subs Count as on 14th");
				cell210.setCellValue("Subs Count as on 21th");
				cell220.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell230 = row40.createCell(my);
			cell230.setCellValue("Subs Average");
			cell230.setCellStyle(style);
			i = i + 2;
			int z = 1;
			List<OverallReportDTO> basePackageList = reportDTO.get("basePackageList");
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alaCartePackageList");

			for (OverallReportDTO p : basePackageList) {

				double wAvg = 0;
				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();

				switch (selectdate) {
				case 4:
					wAvg = Math.round((w1 + w2 + w3 + w4) / 4);
					break;
				case 3:
					wAvg = Math.round((w1 + w2 + w3) / 3);
					break;
				case 2:
					wAvg = Math.round((w1 + w2) / 2);
					break;
				case 1:
					wAvg = Math.round(w1);
					break;
				}
				Row row01 = sheet.createRow(i);
				Cell cell8 = row01.createCell(0);
				cell8.setCellValue(z);

				Cell cell90 = row01.createCell(1);
				cell90.setCellValue(p.getProductname());
//		                cell9.setCellStyle(style);                
				Cell cell910 = row01.createCell(2);
				cell910.setCellValue(p.getCasname());

				Cell cell100 = row01.createCell(3);
				Cell cell110 = row01.createCell(4);
				Cell cell120 = row01.createCell(5);
				Cell cell130 = row01.createCell(6);

				switch (selectdate) {
				case 1:
					cell100.setCellValue(p.getW1());
					my = 4;
					break;
				case 2:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					my = 5;
					break;
				case 3:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					cell120.setCellValue(p.getW3());
					my = 6;
					break;
				case 4:
					cell100.setCellValue(p.getW1());
					cell110.setCellValue(p.getW2());
					cell120.setCellValue(p.getW3());
					cell130.setCellValue(p.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell155 = row01.createCell(my);
				cell155.setCellValue(wAvg);
				z++;
				i++;
			}

//		          *************************************************************************************  base end
			Row row3 = sheet.createRow(i);
//		            row2.setHeightInPoints(20);
//		            row3.setRowNum(i);
			Cell cell16 = row3.createCell(0);
			cell16.setCellStyle(style1);
			cell16.setCellValue("Add-On Package Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));
//		            sheet.addMergedRegion(new CellRangeAddress(i, 0, 0, 6));
			Row row4 = sheet.createRow(i + 1);
			Cell cell17 = row4.createCell(0);
			cell17.setCellValue("S.No");
			cell17.setCellStyle(style);

			Cell cell18 = row4.createCell(1);
			cell18.setCellValue("Package Name");
			cell18.setCellStyle(style);

			Cell cell181 = row4.createCell(2);
			cell181.setCellValue("Castype");
			cell181.setCellStyle(style);

			Cell cell19 = row4.createCell(3);
			cell19.setCellStyle(style);

			Cell cell20 = row4.createCell(4);
			cell20.setCellStyle(style);

			Cell cell21 = row4.createCell(5);
			cell21.setCellStyle(style);

			Cell cell22 = row4.createCell(6);
			cell22.setCellStyle(style);

			switch (selectdate) {
			case 1:
				cell19.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:
				cell19.setCellValue("Subs Count as on 7th");
				cell20.setCellValue("Subs Count as on 14th");
				cell21.setCellValue("Subs Count as on 21th");
				cell22.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell23 = row4.createCell(my);
			cell23.setCellValue("Subs Average");
			cell23.setCellStyle(style);
			i = i + 2;
			int k = 1;

			for (OverallReportDTO p : addonList) {
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(k);
//		                cell8.setCellStyle(style);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p.getProductname());
//		                cell9.setCellStyle(style);                
				Cell cell91 = row1.createCell(2);
				cell91.setCellValue(p.getCasname());

				Cell cell10 = row1.createCell(3);
				Cell cell11 = row1.createCell(4);
				Cell cell12 = row1.createCell(5);
				Cell cell13 = row1.createCell(6);

				switch (selectdate) {
				case 1:
					cell10.setCellValue(p.getW1());
					my = 4;
					break;
				case 2:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					my = 5;
					break;
				case 3:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					cell12.setCellValue(p.getW3());
					my = 6;
					break;
				case 4:
					cell10.setCellValue(p.getW1());
					cell11.setCellValue(p.getW2());
					cell12.setCellValue(p.getW3());
					cell13.setCellValue(p.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(p.getAvg());
				k++;
				i++;
			}
			Row row5 = sheet.createRow(i);
//		            row2.setHeightInPoints(20);
//		            row3.setRowNum(i);
			Cell cell24 = row5.createCell(0);
			cell24.setCellStyle(style1);
			cell24.setCellValue("Ala-Carte Report");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 7));
//		            sheet.addMergedRegion(new CellRangeAddress(i, 0, 0, 6));
			Row row6 = sheet.createRow(i + 1);
			Cell cell25 = row6.createCell(0);
			cell25.setCellValue("S.No");
			cell25.setCellStyle(style);

			Cell cell26 = row6.createCell(1);
			cell26.setCellValue("Product Name");
			cell26.setCellStyle(style);

			Cell cell261 = row6.createCell(2);
			cell261.setCellValue("Castype");
			cell261.setCellStyle(style);

			Cell cell27 = row6.createCell(3);
			cell27.setCellStyle(style);
			Cell cell28 = row6.createCell(4);
			cell28.setCellStyle(style);
			Cell cell29 = row6.createCell(5);
			cell29.setCellStyle(style);
			Cell cell30 = row6.createCell(6);
			cell30.setCellStyle(style);

			switch (selectdate) {
			case 1:
				cell27.setCellValue("Subs Count as on 7th");
				my = 4;
				break;
			case 2:
				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				my = 5;
				break;
			case 3:
				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				cell29.setCellValue("Subs Count as on 21th");
				my = 6;
				break;
			case 4:
				cell27.setCellValue("Subs Count as on 7th");
				cell28.setCellValue("Subs Count as on 14th");
				cell29.setCellValue("Subs Count as on 21th");
				cell30.setCellValue("Subs Count as on 28th");
				my = 7;
				break;
			default:
				break;
			}

			Cell cell31 = row6.createCell(my);
			cell31.setCellValue("Subs Average");
			cell31.setCellStyle(style);

			i = i + 2;
			int l = 1;
			for (OverallReportDTO p1 : alaCarteList) {
				Row row1 = sheet.createRow(i);
				Cell cell8 = row1.createCell(0);
				cell8.setCellValue(l);
//		                cell8.setCellStyle(style);

				Cell cell9 = row1.createCell(1);
				cell9.setCellValue(p1.getProductname());
//		                cell9.setCellStyle(style);
//		                String casname = getcasname(p1.getCas_type());

				Cell cell91 = row1.createCell(2);
				cell91.setCellValue(p1.getCasname());

				Cell cell10 = row1.createCell(3);
				Cell cell11 = row1.createCell(4);
				Cell cell12 = row1.createCell(5);
				Cell cell13 = row1.createCell(6);

				switch (selectdate) {
				case 1:
					cell10.setCellValue(p1.getW1());
					my = 4;
					break;
				case 2:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					my = 5;
					break;
				case 3:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					my = 6;
					break;
				case 4:
					cell10.setCellValue(p1.getW1());
					cell11.setCellValue(p1.getW2());
					cell12.setCellValue(p1.getW3());
					cell13.setCellValue(p1.getW4());
					my = 7;
					break;
				default:
					break;
				}

				Cell cell15 = row1.createCell(my);
				cell15.setCellValue(p1.getAvg());
				l++;
				i++;
			}
			FileOutputStream fos = new FileOutputStream(file);
			workbook.write(fos);
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition",
					"attachment; filename=OverAll_broadcaster_report" + displaymonth + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in getxls : " + e.getMessage());
		}
	}

	public void exportNotAllocated(MsoMaster msoobj, List<SmartcardAllocation> notallocatedlist,
			HttpServletResponse response) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			XSSFCellStyle style = workbook.createCellStyle();
			style.setAlignment(HorizontalAlignment.CENTER);
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle msostyle = workbook.createCellStyle();
			msostyle.setAlignment(HorizontalAlignment.CENTER);
			msostyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont msoFont = workbook.createFont();
			msoFont.setColor(IndexedColors.WHITE.getIndex());
			msostyle.setFont(msoFont);

			XSSFCellStyle dateStyle = workbook.createCellStyle();
			dateStyle.setAlignment(HorizontalAlignment.LEFT);
			dateStyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			dateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.WHITE.getIndex());
			dateStyle.setFont(datefont);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 3000);
			sheet.setColumnWidth(2, 3000);
			sheet.setColumnWidth(3, 5000);
			sheet.setColumnWidth(4, 5000);
			sheet.setColumnWidth(5, 5000);
//	            sheet.setColumnWidth(6, 6500);
			sheet.setColumnWidth(6, 3500);
			sheet.setColumnWidth(7, 3500);
			sheet.setColumnWidth(8, 3500);
			sheet.setColumnWidth(9, 3500);
			sheet.setColumnWidth(10, 3500);

			Row row = sheet.createRow(0);
			row.setHeightInPoints(20);
			Cell Hcell = row.createCell(0);
			Hcell.setCellStyle(msostyle);
			Hcell.setCellValue("NOT ALLOCATED SMARTCARD");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 10));

			Row row2 = sheet.createRow(1);
			row2.setHeightInPoints(30);

			Cell cell1 = row2.createCell(0);
			cell1.setCellValue("SMARTCARD");
			cell1.setCellStyle(style);
			Cell cell2 = row2.createCell(1);
			cell2.setCellValue("BOX ID");
			cell2.setCellStyle(style);

			Cell cell3 = row2.createCell(2);
			cell3.setCellValue("CAS TYPE");

			Cell cell4 = row2.createCell(3);
			cell4.setCellValue("LOG DATE");

			Cell cell5 = row2.createCell(4);
			cell5.setCellValue("CARTON BOX");

			cell3.setCellStyle(style);

			int i = 2;
			int j = 1;
			for (SmartcardAllocation sa : notallocatedlist) {
				Row row1 = sheet.createRow(i);
				Cell cell11 = row1.createCell(0);
				cell11.setCellValue(sa.getSmartcard());

				Cell cell12 = row1.createCell(1);
				cell12.setCellValue(sa.getBoxid());

				Cell cell13 = row1.createCell(2);
				cell13.setCellValue(sa.getCasname());

				Cell cell14 = row1.createCell(3);
				cell14.setCellValue(sa.getCreatedate());

				Cell cell15 = row1.createCell(4);
				cell15.setCellValue(sa.getCottonbox());

				i++;
				j++;
			}
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Not_Allocated_Smartcard.xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in exportNotAllocated : " + e.getMessage());
		}
	}

	public void exportPackageMaster(MsoMaster msoobj, List<PackagesDTO> base_content, List<AddonPackDTO> addon_content,
			List<AlacarteDTO> alacarte_content, String casname, HttpServletResponse response) {
		try {
			System.out.println("packagemaster report start");

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			XSSFCellStyle style = workbook.createCellStyle();
			style.setAlignment(HorizontalAlignment.CENTER);
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle msostyle = workbook.createCellStyle();
			msostyle.setAlignment(HorizontalAlignment.CENTER);
			msostyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont msoFont = workbook.createFont();
			msoFont.setColor(IndexedColors.WHITE.getIndex());
			msostyle.setFont(msoFont);

			XSSFCellStyle dateStyle = workbook.createCellStyle();
			dateStyle.setAlignment(HorizontalAlignment.LEFT);
			dateStyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			dateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.WHITE.getIndex());
			dateStyle.setFont(datefont);

			XSSFCellStyle column = workbook.createCellStyle();
//	            column.setBorderLeft(IndexedColors.BROWN.getIndex());

			XSSFCellStyle rcolumn = workbook.createCellStyle();
			rcolumn.setAlignment(HorizontalAlignment.RIGHT);
//	            rcolumn.setBorderRight(IndexedColors.BROWN.getIndex());

			XSSFCellStyle titleStyle = workbook.createCellStyle();
			titleStyle.setAlignment(HorizontalAlignment.CENTER);
			titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// sheet1
			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 5000);
			sheet.setColumnWidth(2, 9000);
			sheet.setColumnWidth(3, 2000);
			sheet.setColumnWidth(4, 6500);
			sheet.setColumnWidth(5, 2800);

			Row row1 = sheet.createRow(0);
			row1.setHeightInPoints(20);
			Cell cell = row1.createCell(0);
			cell.setCellStyle(style1);

			cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Row drow = sheet.createRow(1);
			Cell dcell = drow.createCell(0);
			dcell.setCellStyle(dateStyle);
			dcell.setCellValue("CAS: " + casname
					+ "                                                                                         "
					+ "Generated on : " + cd);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));

			Row row = sheet.createRow(2);
			Cell Hcell = row.createCell(0);
			Hcell.setCellStyle(msostyle);
			Hcell.setCellValue("CASWISE PRODUCT REPORT");
			sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 5));

			Row title = sheet.createRow(3);
			title.setHeightInPoints(25);
			Cell cell5 = title.createCell(0);
			cell5.setCellStyle(titleStyle);
			cell5.setCellValue("BASE PACKAGE");
			sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 5));

			Row row2 = sheet.createRow(4);
			row2.setHeightInPoints(20);
			Cell cell1 = row2.createCell(0);
			cell1.setCellValue("S.NO");
			cell1.setCellStyle(style);

			Cell cell2 = row2.createCell(1);
			cell2.setCellValue("PRODUCT ID");
			cell2.setCellStyle(style);

			Cell cell3 = row2.createCell(2);
			cell3.setCellValue("PRODUCT NAME");
			cell3.setCellStyle(style);

			Cell cell311 = row2.createCell(3);
			cell311.setCellValue("PRODUCT STATUS");
			cell311.setCellStyle(style);

			Cell cell4 = row2.createCell(4);
			cell4.setCellValue("PROGRAMS");
			cell4.setCellStyle(style);
			sheet.addMergedRegion(new CellRangeAddress(4, 4, 4, 5));

			int i = 5;
			int j = 1;
			if (!base_content.isEmpty()) {
				for (PackagesDTO p : base_content) {
					System.out.println(
							"packagemaster base start" + p.getChannellist() + "chanelname" + p.getChannellistname());

					if (!p.getChannellist().isEmpty()) {
						for (ChannelDTO ch : p.getChannellistname()) {
							System.out.println("packagemaster channels start");
							Row row4 = sheet.createRow(i);
							row4.setHeightInPoints(18);
							Cell cell8 = row4.createCell(0);
							cell8.setCellStyle(column);
							cell8.setCellValue(j);

							Cell cell9 = row4.createCell(1);
							cell9.setCellStyle(column);
							cell9.setCellValue(p.getCasproductid());

							Cell cell91 = row4.createCell(2);
							cell91.setCellStyle(column);
							cell91.setCellValue(p.getPackagename());

							Cell cell911 = row4.createCell(3);
							cell911.setCellStyle(column);
							cell911.setCellValue(p.isIsactive() ? "Active" : "Deactive");

							Cell cell10 = row4.createCell(4);
							cell10.setCellStyle(column);
							cell10.setCellValue(ch.getChannel_name() + "-(" + ch.getService_id() + ")");

							Cell cell11 = row4.createCell(5);
							cell11.setCellStyle(rcolumn);
							cell11.setCellValue(String.format("%.2f", ch.getInr_amt()));

							j++;
							i++;
						}
					}
				}
			}
			Row title2 = sheet.createRow(i);
			title2.setHeightInPoints(25);
			Cell cell12 = title2.createCell(0);
			cell12.setCellStyle(titleStyle);
			cell12.setCellValue("ADDON PACKAGE");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 5));

			i++;
			Row row4 = sheet.createRow(i);
			row4.setHeightInPoints(20);
			Cell cell13 = row4.createCell(0);
			cell13.setCellValue("S.NO");
			cell13.setCellStyle(style);

			Cell cell21 = row4.createCell(1);
			cell21.setCellValue("PRODUCT ID");
			cell21.setCellStyle(style);

			Cell cell31 = row4.createCell(2);
			cell31.setCellValue("PRODUCT NAME");
			cell31.setCellStyle(style);

			Cell cell3111 = row4.createCell(3);
			cell3111.setCellValue("PRODUCT STATUS");
			cell3111.setCellStyle(style);

			Cell cell41 = row4.createCell(4);
			cell41.setCellValue("PROGRAMS");
			cell41.setCellStyle(style);
			sheet.addMergedRegion(new CellRangeAddress(i, i, 4, 5));

			i++;
			j = 1;
			if (!addon_content.isEmpty()) {

				for (AddonPackDTO p : addon_content) {
					System.out.println("packagemaster addon start" + p.getChannellist());
					if (!p.getChannellist().isEmpty()) {

						for (ChannelDTO ch : p.getChannellist()) {
							System.out.println("packagemaster addon channel start" + p.getChannellist());
							Row row41 = sheet.createRow(i);
							row41.setHeightInPoints(18);
							Cell cell8 = row41.createCell(0);
							cell8.setCellStyle(column);
							cell8.setCellValue(j);

							Cell cell9 = row41.createCell(1);
							cell9.setCellStyle(column);
							cell9.setCellValue(p.getCasproductid());

							Cell cell91 = row41.createCell(2);
							cell91.setCellStyle(column);
							cell91.setCellValue(p.getAddonpackagename());

							Cell cell911 = row41.createCell(3);
							cell911.setCellStyle(column);
							cell911.setCellValue(p.isIsactive() ? "Active" : "Deactive");

							Cell cell10 = row41.createCell(4);
							cell10.setCellStyle(column);
							cell10.setCellValue(ch.getChannel_name() + "-(" + ch.getService_id() + ")");

							Cell cell11 = row41.createCell(5);
							cell11.setCellStyle(rcolumn);
							cell11.setCellValue(String.format("%.2f", ch.getInr_amt()));

							j++;
							i++;
						}
					}
				}
			}

			Row title3 = sheet.createRow(i);
			title3.setHeightInPoints(25);
			Cell cell14 = title3.createCell(0);
			cell14.setCellStyle(titleStyle);
			cell14.setCellValue("ALACARTE");
			sheet.addMergedRegion(new CellRangeAddress(i, i, 0, 5));

			i++;
			Row row41 = sheet.createRow(i);
			row41.setHeightInPoints(20);
			Cell cell18 = row41.createCell(0);
			cell18.setCellValue("S.NO");
			cell18.setCellStyle(style);

			Cell cell22 = row41.createCell(1);
			cell22.setCellValue("PRODUCT ID");
			cell22.setCellStyle(style);

			Cell cell32 = row41.createCell(2);
			cell32.setCellValue("PRODUCT NAME");
			cell32.setCellStyle(style);

			Cell cell321 = row41.createCell(3);
			cell321.setCellValue("PRODUCT STATUS");
			cell321.setCellStyle(style);

			Cell cell42 = row41.createCell(4);
			cell42.setCellValue("PROGRAMS");
			cell42.setCellStyle(style);
			sheet.addMergedRegion(new CellRangeAddress(i, i, 4, 5));

			i++;
			j = 1;
			if (!alacarte_content.isEmpty()) {
				for (AlacarteDTO p : alacarte_content) {
					System.out.println("packagemaster alacarte start");
					Row row42 = sheet.createRow(i);
					row42.setHeightInPoints(18);
					Cell cell8 = row42.createCell(0);
					cell8.setCellStyle(column);
					cell8.setCellValue(j);

					Cell cell9 = row42.createCell(1);
					cell9.setCellStyle(column);
					cell9.setCellValue(p.getCasproductid());

					Cell cell91 = row42.createCell(2);
					cell91.setCellStyle(column);
					cell91.setCellValue(p.getProductname());

					Cell cell911 = row42.createCell(3);
					cell911.setCellStyle(column);
					cell911.setCellValue(p.isIsactive() ? "Active" : "Deactive");

					Cell cell10 = row42.createCell(4);
					cell10.setCellStyle(column);
					cell10.setCellValue(p.getChannelname() + "-(" + p.getServiceid() + ")");

					Cell cell11 = row42.createCell(5);
					cell11.setCellStyle(rcolumn);
					cell11.setCellValue(String.format("%.2f", p.getRate()));

					j++;
					i++;
				}
			}
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Casewise_Product_Report.xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in exportPackageMaster : " + e.getMessage());
		}

	}

	public void exportAllocatedSmartcard(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			// File path (Unnecessary for your use case as you're exporting to the response)
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			// Create styles for header and content
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setFillForegroundColor(IndexedColors.INDIGO.getIndex());
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			headerStyle.setFont(blueFont);

			XSSFCellStyle contentStyle = workbook.createCellStyle();
			contentStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			contentStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// Set column widths
			sheet.setColumnWidth(0, 7000);
			sheet.setColumnWidth(1, 6000);
			sheet.setColumnWidth(2, 6000);
			sheet.setColumnWidth(3, 6000);
			sheet.setColumnWidth(4, 6000);
			sheet.setColumnWidth(5, 6000);

			// Add Heading Row
			XSSFRow headingRow = sheet.createRow(0);
			headingRow.setHeightInPoints(40); // Set height of the heading row

			// Create heading cell that spans across the columns
			Cell headingCell = headingRow.createCell(0);
			headingCell.setCellValue("Smartcard Allocation Report");
			headingCell.setCellStyle(headerStyle);

			// Merge cells for heading
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2));

			// Create second row for column headers (SMARTCARD, BOX ID, LCO NAME)
			XSSFRow headerRow = sheet.createRow(1);
			headerRow.setHeightInPoints(30); // Set height of the header row
			Cell cell1 = headerRow.createCell(0);
			cell1.setCellValue("SMARTCARD");
			cell1.setCellStyle(contentStyle);

			Cell cell2 = headerRow.createCell(1);
			cell2.setCellValue("BOX ID");
			cell2.setCellStyle(contentStyle);

			Cell cell3 = headerRow.createCell(2);
			cell3.setCellValue("LCO NAME");
			cell3.setCellStyle(contentStyle);

			Cell cell4 = headerRow.createCell(3);
			cell4.setCellValue("CAS NAME");
			cell4.setCellStyle(contentStyle);

			Cell cell5 = headerRow.createCell(4);
			cell5.setCellValue("EMI");
			cell5.setCellStyle(contentStyle);

			Cell cell6 = headerRow.createCell(5);
			cell6.setCellValue("CARTON BOX");
			cell6.setCellStyle(contentStyle);

			// Fill in data rows
			int i = 2;
			for (SmartcardAllocation sa : list) {
				Row dataRow = sheet.createRow(i);
				Cell cell11 = dataRow.createCell(0);
				cell11.setCellValue(sa.getSmartcard());

				Cell cell12 = dataRow.createCell(1);
				cell12.setCellValue(sa.getBoxid());

				Cell cell13 = dataRow.createCell(2);
				cell13.setCellValue(sa.getOperatorname());

				Cell cell14 = dataRow.createCell(3);
				cell14.setCellValue(sa.getCasname());

				Cell cell15 = dataRow.createCell(4);
				cell15.setCellValue(sa.getEmidisplay());

				Cell cell16 = dataRow.createCell(5);
				cell16.setCellValue(sa.getCottonbox());

				i++;
			}

			// Set response headers for Excel file download
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Smartcard_Allocation_Report.xlsx");

			// Write to response output stream
			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in exportAllocatedSmartcard : " + e.getMessage());
		}
	}

	public void exportDeallocatedSmartcard(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			// File path (Unnecessary for your use case as you're exporting to the response)
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			// Create styles for header and content
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setFillForegroundColor(IndexedColors.INDIGO.getIndex());
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			headerStyle.setFont(blueFont);

			XSSFCellStyle contentStyle = workbook.createCellStyle();
			contentStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			contentStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// Set column widths
			sheet.setColumnWidth(0, 7000);
			sheet.setColumnWidth(1, 6000);
			sheet.setColumnWidth(2, 6000);

			// Add Heading Row
			XSSFRow headingRow = sheet.createRow(0);
			headingRow.setHeightInPoints(40); // Set height of the heading row

			// Create heading cell that spans across the columns
			Cell headingCell = headingRow.createCell(0);
			headingCell.setCellValue("Smartcard Deallocation Report");
			headingCell.setCellStyle(headerStyle);

			// Merge cells for heading
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2));

			// Create second row for column headers (SMARTCARD, BOX ID, LCO NAME)
			XSSFRow headerRow = sheet.createRow(1);
			headerRow.setHeightInPoints(30); // Set height of the header row
			Cell cell1 = headerRow.createCell(0);
			cell1.setCellValue("SMARTCARD");
			cell1.setCellStyle(contentStyle);

			Cell cell2 = headerRow.createCell(1);
			cell2.setCellValue("BOX ID");
			cell2.setCellStyle(contentStyle);

			Cell cell3 = headerRow.createCell(2);
			cell3.setCellValue("LCO NAME");
			cell3.setCellStyle(contentStyle);

			// Fill in data rows
			int i = 2;
			for (SmartcardAllocation sa : list) {
				Row dataRow = sheet.createRow(i);
				Cell cell11 = dataRow.createCell(0);
				cell11.setCellValue(sa.getSmartcard());

				Cell cell12 = dataRow.createCell(1);
				cell12.setCellValue(sa.getBoxid());

				Cell cell13 = dataRow.createCell(2);
				cell13.setCellValue(sa.getOperatorname());

				i++;
			}

			// Set response headers for Excel file download
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Smartcard_DeAllocation_Report.xlsx");

			// Write to response output stream
			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in exportDeallocatedSmartcard : " + e.getMessage());
		}

	}

	public void exportReallocatedSmartcard(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			// File path (Unnecessary for your use case as you're exporting to the response)
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			// Create styles for header and content
			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setFillForegroundColor(IndexedColors.INDIGO.getIndex());
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			headerStyle.setFont(blueFont);

			XSSFCellStyle contentStyle = workbook.createCellStyle();
			contentStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			contentStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// Set column widths
			sheet.setColumnWidth(0, 7000);
			sheet.setColumnWidth(1, 6000);
			sheet.setColumnWidth(2, 6000);

			// Add Heading Row
			XSSFRow headingRow = sheet.createRow(0);
			headingRow.setHeightInPoints(40); // Set height of the heading row

			// Create heading cell that spans across the columns
			Cell headingCell = headingRow.createCell(0);
			headingCell.setCellValue("Smartcard Reallocation Report");
			headingCell.setCellStyle(headerStyle);

			// Merge cells for heading
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2));

			// Create second row for column headers (SMARTCARD, BOX ID, LCO NAME)
			XSSFRow headerRow = sheet.createRow(1);
			headerRow.setHeightInPoints(30); // Set height of the header row
			Cell cell1 = headerRow.createCell(0);
			cell1.setCellValue("SMARTCARD");
			cell1.setCellStyle(contentStyle);

			Cell cell2 = headerRow.createCell(1);
			cell2.setCellValue("BOX ID");
			cell2.setCellStyle(contentStyle);

			Cell cell3 = headerRow.createCell(2);
			cell3.setCellValue("LCO NAME");
			cell3.setCellStyle(contentStyle);

			// Fill in data rows
			int i = 2;
			for (SmartcardAllocation sa : list) {
				Row dataRow = sheet.createRow(i);
				Cell cell11 = dataRow.createCell(0);
				cell11.setCellValue(sa.getSmartcard());

				Cell cell12 = dataRow.createCell(1);
				cell12.setCellValue(sa.getBoxid());

				Cell cell13 = dataRow.createCell(2);
				cell13.setCellValue(sa.getOperatorname());

				i++;
			}

			// Set response headers for Excel file download
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Smartcard_ReAllocation_Report.xlsx");

			// Write to response output stream
			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Error in exportReallocatedSmartcard : " + e.getMessage());
		}

	}

	public void getxlsInRechargeHistory(List<RechargeLogHistoryDTO> list_content, int operatorid, String fromdate,
			String todate, int type, String smartcard, String operator_name, HttpServletResponse response)
			throws IOException, java.io.IOException {
		try {
			boolean checkdummyareacusno = false;
			if (list_content.size() > 0) {
				System.out.println("operatorid " + operatorid + "from date " + fromdate);
				File file = new File("/home/user/newfile1.xlsx");
				FileOutputStream fileOutputStream = new FileOutputStream(file);
				XSSFWorkbook workbook = new XSSFWorkbook();
				XSSFSheet sheet = workbook.createSheet("Sheet1");

				XSSFFont blueFont = (XSSFFont) workbook.createFont();
				blueFont.setColor(IndexedColors.WHITE.getIndex());

				XSSFCellStyle stylet3 = (XSSFCellStyle) workbook.createCellStyle();
				stylet3.setAlignment(HorizontalAlignment.CENTER);
				Row row1 = sheet.createRow((short) 0);
				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellValue("RECHARGE HISTORY REPORT ( FROM DATE : " + fromdate + " ) " + " - " + " ( "
						+ "TO DATE : " + todate + " )");
				cell1.setCellStyle(stylet3);

				XSSFCellStyle stylet1 = (XSSFCellStyle) workbook.createCellStyle();
				stylet1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
				stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				stylet1.setAlignment(HorizontalAlignment.CENTER);
				stylet1.setFont(blueFont);

				XSSFCellStyle stylet2 = (XSSFCellStyle) workbook.createCellStyle();
//	                stylet2.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
				stylet2.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				stylet2.setAlignment(HorizontalAlignment.CENTER);
				stylet2.setFont(blueFont);
				List<String> columns = new ArrayList<>();
				columns.add("S.NO");
				columns.add("CUSTOMER NAME");
				columns.add("SMARTCARD");
				columns.add("PACKAGE NAME");
				columns.add("ACTION");
				columns.add("TRANSACTION TYPE");
				columns.add("DAYS");
				columns.add("OLD_BALANCE");
				columns.add("LCO AMOUNT");
				columns.add("CURRENT BALANCE");
				columns.add("TRANSACTION DATE");
				columns.add("EXPIRY DATE");
				columns.add("USER AGENT");

				float recharge_total = 0;
				float detection_total = 0;
				XSSFCellStyle stylet = (XSSFCellStyle) workbook.createCellStyle();
				stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
				stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
				stylet.setFont(blueFont);

				Row row4 = sheet.createRow((short) 3);
				if (type == 3) {
					columns.add("Distributor OldBalance");
					columns.add("Distributor Amount");
					columns.add("Distributor CurrentBalance");
					columns.add("Sublco OldBalance");
					columns.add("Sublco Amount");
					columns.add("Sublco CurrentBalance");
					columns.add("OPERATOR");
					columns.add("ADDRESS");
					columns.add("AREA_NAME");
					columns.add("COMMENT");
					sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 22));
					sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 22));
					sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 22));
					for (int i = 0; i < columns.size(); i++) {
						Cell cell4 = row4.createCell((short) i);
						cell4.setCellValue(columns.get(i));
						cell4.setCellStyle(stylet);
					}
					int r = 4;
					int i = 1;

					for (RechargeLogHistoryDTO sa : list_content) {
						XSSFRow row = sheet.createRow((short) r);

						createCell(row, String.valueOf(i), 0);

						createCell(row, sa.getCustomername(), 1);
						createCell(row, sa.getReferenceid(), 2);
						createCell(row, sa.getProductname(), 3);
						createCell(row, sa.getRemarks2(), 4);
						createCell(row, sa.getTransactiongroup(), 5);
						createCell(row, String.valueOf(sa.getDays()), 6);
						createCell(row, String.valueOf(sa.getOldbalance()), 7);
						createCell(row, String.valueOf(sa.getLcoamount()), 8);

						createCell(row, String.valueOf(sa.getCurrentbalance()), 9);
						createCell(row, sa.getTransactiondate(), 10);
						createCell(row, sa.getExpirydate(), 11);
						createCell(row, sa.getUseragent() + "(" + sa.getRemarks1() + ")", 12);
						createCell(row, String.valueOf(sa.getDisoldbalance()), 13);
						createCell(row, String.valueOf(sa.getDisamount()), 14);
						createCell(row, String.valueOf(sa.getDisnewbalance()), 15);
						createCell(row, String.valueOf(sa.getSublcooldbalance()), 16);
						createCell(row, String.valueOf(sa.getSublcoamount()), 17);
						createCell(row, String.valueOf(sa.getSublconewbalance()), 18);
						createCell(row, sa.getOperatorname() + "(" + sa.getOperatorid() + ")", 19);
						createCell(row, String.valueOf(sa.getAreaname()), 20);
						createCell(row, String.valueOf(sa.getAddress()), 21);
						createCell(row, String.valueOf(sa.getComment()), 22);

						if (sa.getTransactiontype() == 3) {
							detection_total += sa.getLcoamount().doubleValue();
						} else {
							recharge_total += sa.getLcoamount().doubleValue();
						}
						r++;
						i++;

					}

				} else {
					if (checkdummyareacusno) {
						if (operatorid != 0) {
							columns.add("OPERATOR");
							columns.add("AREA ID");
							columns.add("CUS NO");
							columns.add("ADDRESS");
							columns.add("AREA NAME");
							columns.add("COMMENT");

							sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 16));
							sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 16));
							sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 15));

						} else {
							columns.add("AREA ID");
							columns.add("CUS NO");
							columns.add("ADDRESS");
							columns.add("AREA NAME");
							columns.add("COMMENT");
							sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 15));
							sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 15));
							sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 15));

						}
					} else if (operatorid != 0) {
						columns.add("OPERATOR");
						columns.add("ADDRESS");
						columns.add("AREA_NAME");
						columns.add("COMMENT");
						sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 14));
						sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 14));
						sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 14));

					} else {
						sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 13));
						sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 13));
						sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 13));
						sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 13));

					}
					for (int i = 0; i < columns.size(); i++) {
						Cell cell4 = row4.createCell((short) i);
						cell4.setCellValue(columns.get(i));
						cell4.setCellStyle(stylet);
					}
					int r = 4;
					int i = 1;

					for (RechargeLogHistoryDTO sa : list_content) {
						XSSFRow row = sheet.createRow((short) r);

						createCell(row, String.valueOf(i), 0);
						createCell(row, sa.getCustomername(), 1);
						createCell(row, sa.getReferenceid(), 2);
						createCell(row, sa.getProductname(), 3);
						createCell(row, sa.getRemarks2(), 4);
						createCell(row, sa.getTransactiongroup(), 5);
						createCell(row, String.valueOf(sa.getDays()), 6);
						createCell(row, String.valueOf(sa.getOldbalance()), 7);
						createCell(row, String.valueOf(sa.getLcoamount()), 8);
						createCell(row, String.valueOf(sa.getCurrentbalance()), 9);
						createCell(row, sa.getTransactiondate(), 10);
						createCell(row, sa.getExpirydate(), 11);
						createCell(row, sa.getUseragent() + "(" + sa.getRemarks1() + ")", 12);

						if (checkdummyareacusno) {
							if (operatorid != 0) {
								createCell(row, sa.getOperatorname() + "(" + sa.getOperatorid() + ")", 13);
								createCell(row, String.valueOf(sa.getDummyarea()), 14);
								createCell(row, String.valueOf(sa.getCustomerno()), 15);
								createCell(row, String.valueOf(sa.getAreaname()), 16);
								createCell(row, String.valueOf(sa.getAddress()), 17);
								createCell(row, String.valueOf(sa.getComment()), 18);

							} else {
								createCell(row, String.valueOf(sa.getDummyarea()), 13);
								createCell(row, String.valueOf(sa.getCustomerno()), 14);
								createCell(row, String.valueOf(sa.getAreaname()), 15);
								createCell(row, String.valueOf(sa.getAddress()), 16);
								createCell(row, String.valueOf(sa.getComment()), 17);
							}
						} else if (operatorid != 0) {
							createCell(row, sa.getOperatorname() + "(" + sa.getOperatorid() + ")", 13);
							createCell(row, String.valueOf(sa.getAreaname()), 14);
							createCell(row, String.valueOf(sa.getAddress()), 15);
							createCell(row, String.valueOf(sa.getComment()), 16);
						}

						if (sa.getTransactiontype() == 3) {
							detection_total += sa.getLcoamount().doubleValue();
						} else {
							recharge_total += sa.getLcoamount().doubleValue();
						}
						r++;
						i++;

					}

				}

				XSSFRow row2 = sheet.createRow((short) 1);
				Cell cell2 = row2.createCell((short) 0);
				cell2.setCellValue("LCO RECHARGE AMOUNT TOTAL : " + String.format("%.02f", recharge_total));
				cell2.setCellStyle(stylet1);

				XSSFRow row5 = sheet.createRow((short) 2);
				Cell cell5 = row5.createCell((short) 0);
				cell5.setCellValue("LCO REFUND AMOUNT TOTAL  : " + String.format("%.02f", detection_total));
				cell5.setCellStyle(stylet2);

				workbook.write(fileOutputStream);
				fileOutputStream.close();
				String rename = "";

				if (type == 2) {
					rename = smartcard + "-(" + fromdate + ")-Report";
				} else {

					rename = operator_name + "-(" + fromdate + ")-Report";
				}
				System.out.println("rename " + rename);
				rename = rename.replace(" ", "_").replace(":", "-");

				file.renameTo(new File(rename));
				FileOutputStream fos = new FileOutputStream(file);
				workbook.write(fos);
				response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
				response.setHeader("Content-Disposition", "attachment; filename=" + rename + ".xlsx");

				ServletOutputStream outputStream = response.getOutputStream();
				workbook.write(outputStream);
				workbook.close();
				outputStream.flush();
			} else {
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "No Data Available in this report.");
			}
		} catch (Exception e) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error generating the report.");

			System.out.println("Error In recharge log getxls Method : " + e.getMessage());
		}
	}

	public void exportXLSOnlineRecharge(MsoMaster msoobj, List<OnlinePaymentDTO> list_content, int operatorid,
			String fromdate, String todate, int type, HttpServletResponse response) {
		try {

			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle stylet = workbook.createCellStyle();
			stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style1.setFont(blueFont);

			XSSFCellStyle ds = workbook.createCellStyle();
			ds.setAlignment(HorizontalAlignment.LEFT);
			ds.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			ds.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.BLACK.getIndex());
			ds.setFont(datefont);

			XSSFCellStyle style2 = workbook.createCellStyle();
			style2.setAlignment(HorizontalAlignment.LEFT);

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("LCO ONLINE PAYMENT HISTORY");
			cell1.setCellStyle(stylet);
			String rename = "";
			String columns[] = {};
			if (type == 1) {
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 5));
				sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 5));

				columns = new String[] { "OPERATOR NAME", "CONTACT NO", "MERCHANT TRANSACTION ID", "AMOUNT", "STATUS",
						"TRANSACTION DATE" };
				rename = "lco_online_payment_history_" + fromdate + "_" + todate;

			} else if (type == 2) {
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 6));
				columns = new String[] { "OPERATOR NAME", "SUBLCO NAME", "CONTACT NO", "MERCHANT TRANSACTION ID",
						"AMOUNT", "STATUS", "TRANSACTION DATE" };
				rename = "Sublco_online_payment_history_" + fromdate + "_" + todate;

			} else if (type == 3) {
				sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 6));
				sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 6));
				columns = new String[] { "OPERATOR NAME", "CUSTOMERNAME NAME", "CONTACT NO", "MERCHANT TRANSACTION ID",
						"AMOUNT", "STATUS", "TRANSACTION DATE" };
				rename = "Subscriber_online_payment_history_" + fromdate + "_" + todate;

			}
			Row row2 = sheet.createRow((short) 1);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			cell2.setCellStyle(stylet);

			Row row5 = sheet.createRow(2);
			Cell FD = row5.createCell(0);
			FD.setCellValue("FROM DATE: " + fromdate);
			FD.setCellStyle(ds);

			Row row6 = sheet.createRow(3);
			Cell TD = row6.createCell(0);
			TD.setCellValue("TO DATE: " + todate);
			TD.setCellStyle(ds);

			Row row3 = sheet.createRow(4);
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}

			int r = 5;

			DecimalFormat df2 = new DecimalFormat(".##");
			for (OnlinePaymentDTO ac : list_content) {

				Row row = sheet.createRow((short) r);
				Cell celln = row.createCell(0);
				celln.setCellValue(ac.getOperatorname().toUpperCase());
				celln.setCellStyle(style2);

				if (type == 2) {
					Cell celln0 = row.createCell(1);
					celln0.setCellValue(String.valueOf(ac.getRetailername()));
					celln0.setCellStyle(style2);
				} else if (type == 3) {
					Cell celln0 = row.createCell(1);
					celln0.setCellValue(String.valueOf(ac.getCustomername()));
					celln0.setCellStyle(style2);
				}
				Cell celln1 = row.createCell(1);
				celln1.setCellValue(String.valueOf(ac.getMobileno()));
				celln1.setCellStyle(style2);

				Cell celln2 = row.createCell(2);
				celln2.setCellValue(ac.getOrderid());
				celln2.setCellStyle(style3);

				Cell celln3 = row.createCell(3);
				celln3.setCellValue(String.valueOf(Double.valueOf(df2.format(ac.getAmount()))));
				celln3.setCellStyle(style3);

				Cell celln4 = row.createCell(4);
				celln4.setCellValue(ac.getResponse());
				celln4.setCellStyle(style2);

				Cell celln5 = row.createCell(5);
				celln5.setCellValue(ac.getStarttime());
				celln5.setCellStyle(style3);

				r++;
			}

			rename = rename.replace(" ", "_").replace(":", "-");

			file.renameTo(new File(rename));
			FileOutputStream fos = new FileOutputStream(file);
			workbook.write(fos);
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename + ".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void exportXLSXWalletShare(MsoMaster msoobj, List<OperatorWalletShare> content, String fromdate,
			String todate, HttpServletResponse response) {
		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			XSSFCellStyle style = workbook.createCellStyle();
			style.setAlignment(HorizontalAlignment.CENTER);
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle msostyle = workbook.createCellStyle();
			msostyle.setAlignment(HorizontalAlignment.CENTER);
			msostyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont msoFont = workbook.createFont();
			msoFont.setColor(IndexedColors.WHITE.getIndex());
			msostyle.setFont(msoFont);

			XSSFCellStyle dateStyle = workbook.createCellStyle();
			dateStyle.setAlignment(HorizontalAlignment.LEFT);
			dateStyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
			dateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.WHITE.getIndex());
			dateStyle.setFont(datefont);

			// sheet1
			sheet.setColumnWidth(1, 6000);
			sheet.setColumnWidth(2, 6000);
			sheet.setColumnWidth(3, 7000);
			sheet.setColumnWidth(4, 7000);

			XSSFRow row1 = sheet.createRow(0);
			row1.setHeightInPoints(20);
			Cell cell = row1.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());

			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 4));

			Row drow = sheet.createRow(1);
			Cell dcell = drow.createCell(0);
			dcell.setCellStyle(dateStyle);
			dcell.setCellValue("From Date: " + fromdate + " | To Date: " + todate);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 4));

			Row row = sheet.createRow(2);
			row.setHeightInPoints(20);
			Cell Hcell = row.createCell(0);
			Hcell.setCellStyle(msostyle);
			Hcell.setCellValue("WALLET SHARE REPORT");
			sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));

			Row row2 = sheet.createRow(3);
			row2.setHeightInPoints(20);
			Cell cell1 = row2.createCell(0);
			cell1.setCellValue("S.No");
			cell1.setCellStyle(style);

			Cell cell2 = row2.createCell(1);
			cell2.setCellValue("DATE");
			cell2.setCellStyle(style);

			Cell cell3 = row2.createCell(2);
			cell3.setCellValue("SHARED AMOUNT");
			cell3.setCellStyle(style);

			Cell cell4 = row2.createCell(3);
			cell4.setCellValue("FROM OPERATOR");
			cell4.setCellStyle(style);

			Cell cell5 = row2.createCell(4);
			cell5.setCellValue("TO OPERATOR");
			cell5.setCellStyle(style);

			int i = 4;
			int j = 1;

			for (OperatorWalletShare p : content) {

				Row row3 = sheet.createRow(i);
				row3.setHeightInPoints(40);
				Cell cell8 = row3.createCell(0);
				cell8.setCellValue(j);

				Cell cell9 = row3.createCell(1);
				cell9.setCellValue(p.getLogdate());

				Cell cell91 = row3.createCell(2);
				cell91.setCellValue(p.getAmount().doubleValue());

				Cell cell10 = row3.createCell(3);
				cell10.setCellValue(p.getFromopname() + "\n" + "Old Balance: Rs." + p.getFromopoldbalance() + "\n"
						+ "New Balance: Rs. " + p.getFromopnewbalance());

				Cell cell11 = row3.createCell(4);
				cell11.setCellValue(p.getToopname() + "\n" + "Old Balance: Rs. " + p.getToopoldbalance() + "\n"
						+ "New Balance: Rs. " + p.getToopnewbalance());

				j++;
				i++;
			}
			String rename = "wallet_share_report.xlsx";
			file.renameTo(new File(rename));
			workbook.write(fos);
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename);

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void exportXLSUserRecharge(MsoMaster msoobj, List<SubscriberRechargeLogDTO> list_content, String fromdate,
			String todate, HttpServletResponse response) {
		try {

			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle stylet = workbook.createCellStyle();
			stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style1.setFont(blueFont);

			XSSFCellStyle ds = workbook.createCellStyle();
			ds.setAlignment(HorizontalAlignment.LEFT);
			ds.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			ds.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.BLACK.getIndex());
			ds.setFont(datefont);

			XSSFCellStyle style2 = workbook.createCellStyle();
			style2.setAlignment(HorizontalAlignment.LEFT);

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("USER RECHARGE HISTORY");
			cell1.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 12));
			Row row2 = sheet.createRow((short) 1);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			cell2.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 12));
			String columns[] = { "CUSTOMER NAME", "OPERATOR NAME", "MOBILE NO", "SMARTCARD", "PACKAGE NAME", "ACTION",
					"DAYS", "CUSTOMER AMOUNT", "LCO AMOUNT", "MSO AMOUNT", "TRANSACTION DATE", "EXPIRY DATE", "MODE" };

			Row row5 = sheet.createRow(2);
			Cell FD = row5.createCell(0);
			FD.setCellValue("FROM DATE: " + fromdate);
			FD.setCellStyle(ds);
			sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 12));

			Row row6 = sheet.createRow(3);
			Cell TD = row6.createCell(0);
			TD.setCellValue("TO DATE: " + todate);
			TD.setCellStyle(ds);
			sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 12));

			Row row3 = sheet.createRow(4);
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}

			int r = 5;

			DecimalFormat df2 = new DecimalFormat(".##");
			for (SubscriberRechargeLogDTO ac : list_content) {

				Row row = sheet.createRow((short) r);
				Cell celln = row.createCell(0);
				celln.setCellValue(ac.getCustomername());
				celln.setCellStyle(style2);

				Cell celln1 = row.createCell(1);
				celln1.setCellValue(ac.getOperatorname() + " (" + ac.getOperatorid() + " )");
				celln1.setCellStyle(style2);

				Cell celln2 = row.createCell(2);
				celln2.setCellValue(ac.getMobileno());
				celln2.setCellStyle(style3);

				Cell celln3 = row.createCell(3);
				celln3.setCellValue(ac.getSmartcard());
				celln3.setCellStyle(style3);

				Cell celln4 = row.createCell(4);
				celln4.setCellValue(ac.getPackagename());
				celln4.setCellStyle(style2);

				Cell celln5 = row.createCell(5);
				celln5.setCellValue(ac.getAction());
				celln5.setCellStyle(style3);

				Cell celln6 = row.createCell(6);
				celln6.setCellValue(ac.getDays());
				celln6.setCellStyle(style2);

				Cell celln7 = row.createCell(7);
				celln7.setCellValue(ac.getCustomeramount().doubleValue());
				celln7.setCellStyle(style2);

				Cell celln8 = row.createCell(8);
				celln8.setCellValue(ac.getLcocommission().doubleValue());
				celln8.setCellStyle(style2);

				Cell celln9 = row.createCell(9);
				celln9.setCellValue(ac.getMsoamount().doubleValue());
				celln9.setCellStyle(style2);

				Cell celln10 = row.createCell(10);
				celln10.setCellValue(ac.getLogdate());
				celln10.setCellStyle(style2);

				Cell celln11 = row.createCell(11);
				celln11.setCellValue(ac.getExpirydate());
				celln11.setCellStyle(style2);

				Cell celln12 = row.createCell(12);
				celln12.setCellValue(ac.getMode());
				celln12.setCellStyle(style2);

				r++;
			}
			FileOutputStream fos = new FileOutputStream(file);

			String rename = "user_recharge_history_" + fromdate + "_" + todate + ".xlsx";
			file.renameTo(new File(rename));
			workbook.write(fos);

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void exportXLSExpiryDiff(MsoMaster msoobj, List<ActiveExpiryCountDifferenceDTO> list_content,
			String frommonth, String tomonth, HttpServletResponse response) {
		try {

			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle stylet = workbook.createCellStyle();
			stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style1.setFont(blueFont);

			XSSFCellStyle ds = workbook.createCellStyle();
			ds.setAlignment(HorizontalAlignment.LEFT);
			ds.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			ds.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.BLACK.getIndex());
			ds.setFont(datefont);

			XSSFCellStyle style2 = workbook.createCellStyle();
			style2.setAlignment(HorizontalAlignment.LEFT);
			;

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);
			;

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("LCOWISE EXPIRY COUNT DIFFERENCE REPORT");
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8));

			cell1.setCellStyle(stylet);

			Row row2 = sheet.createRow(1);
			row2.setHeightInPoints(20);
			Cell cell = row2.createCell(0);
			cell.setCellStyle(style1);
			cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 8));
			cell.setCellStyle(stylet);

			sheet.setColumnWidth(0, 3000);
			sheet.setColumnWidth(1, 4500);
			sheet.setColumnWidth(2, 4500);
			sheet.setColumnWidth(3, 4500);
			sheet.setColumnWidth(4, 6000);
			sheet.setColumnWidth(5, 6000);
			sheet.setColumnWidth(6, 4500);
			sheet.setColumnWidth(7, 4500);
			sheet.setColumnWidth(8, 4500);

			Row row3 = sheet.createRow(2);

			String columns[] = { "OPERATOR ID", "OPERATOR NAME", "CONTACT NO", "AREA NAME", "ACTIVE COUNT",
					"EXPIRY COUNT", "EXPIRY COUNT " + frommonth, "EXPIRY COUNT " + tomonth, "DIFFERENCE" };
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}

			int r = 3;
			System.out.println("r--" + r);

			DecimalFormat df2 = new DecimalFormat(".##");
			for (ActiveExpiryCountDifferenceDTO ac : list_content) {

				Row row = sheet.createRow((short) r);
				Cell celln = row.createCell(0);
				celln.setCellValue(ac.getOperator_id());
				celln.setCellStyle(style3);

				Cell celln1 = row.createCell(1);
				celln1.setCellValue(ac.getName());
				celln1.setCellStyle(style3);

				Cell celln2 = row.createCell(2);
				celln2.setCellValue(ac.getMobileno());
				celln2.setCellStyle(style3);

				Cell celln3 = row.createCell(3);
				celln3.setCellValue(ac.getArea());
				celln3.setCellStyle(style3);
				Cell celln4 = row.createCell(4);
				celln4.setCellValue(ac.getActive());
				celln4.setCellStyle(style3);

				Cell celln90 = row.createCell(5);
				celln90.setCellValue(ac.getDeactive());
				celln90.setCellStyle(style3);

				Cell celln91 = row.createCell(6);
				celln91.setCellValue(ac.getExpiryfrom());
				celln91.setCellStyle(style3);

				Cell celln92 = row.createCell(7);
				celln92.setCellValue(ac.getExpiryto());
				celln92.setCellStyle(style3);

				Cell celln99 = row.createCell(7);
				celln99.setCellValue(ac.getDifference());
				celln99.setCellStyle(style3);

				r++;
			}

			FileOutputStream fos = new FileOutputStream(file);

			String rename = "lcowiseexpirydiffcountreport.xlsx";
			file.renameTo(new File(rename));
			workbook.write(fos);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename);

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void exportXLSLco(MsoMaster msoobj, List<LcoModelwiseActiveSubCountDTO> list_content, int msoend,
			HttpServletResponse response) {
		try {
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle stylet = workbook.createCellStyle();
			stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style1.setFont(blueFont);

			XSSFCellStyle ds = workbook.createCellStyle();
			ds.setAlignment(HorizontalAlignment.LEFT);
			ds.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			ds.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.BLACK.getIndex());
			ds.setFont(datefont);

			XSSFCellStyle style2 = workbook.createCellStyle();
			style2.setAlignment(HorizontalAlignment.LEFT);
			;

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);
			;
			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("LCOWISE ACTIVE SUBSCRIPTION REPORT");
			cell1.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 10));
			Row row2 = sheet.createRow((short) 1);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());

			cell2.setCellStyle(stylet);

			sheet.setColumnWidth(0, 3000);
			sheet.setColumnWidth(1, 4500);
			sheet.setColumnWidth(2, 4500);
			sheet.setColumnWidth(3, 4500);
			sheet.setColumnWidth(4, 4500);
			sheet.setColumnWidth(5, 4500);
			sheet.setColumnWidth(6, 4500);
			sheet.setColumnWidth(7, 4500);
			sheet.setColumnWidth(8, 4500);
			sheet.setColumnWidth(9, 4500);
			sheet.setColumnWidth(10, 4500);

			Row row7 = sheet.createRow(2);
			Cell celln9 = row7.createCell(0);
			celln9.setCellValue("MSO END : " + msoend);
			celln9.setCellStyle(ds);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 10));

			Row row3 = sheet.createRow(3);

			sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 10));
			String columns[] = { "OPERATOR ID", "OPERATOR NAME", "MOBILE NUMBER", "AREA NAME", "LCO INVENTORY",
					"SUBSCRIBER INVENTORY", "ACTIVE", "EXPIRY", "TOTAL" };
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}

			int r = 4;
			System.out.println("r--" + r);
			System.out.println("testing");
			DecimalFormat df2 = new DecimalFormat(".##");
			for (LcoModelwiseActiveSubCountDTO ac : list_content) {
				String operatorId = (ac.getOperatorid() != 0) ? String.valueOf(ac.getOperatorid()) : "N/A";
				String operatorName = (ac.getOperatorname() != null) ? ac.getOperatorname() : "N/A";
				String mobileNo = (ac.getMobileno() != null) ? String.valueOf(ac.getMobileno()) : "N/A";
				String areaName = (ac.getAreaname() != null) ? ac.getAreaname() : "N/A";
				System.out.println("testing");
				Row row = sheet.createRow((short) r);
				Cell celln = row.createCell(0);
				celln.setCellValue(operatorId);
				celln.setCellStyle(style2);

				Cell celln1 = row.createCell(1);
				celln1.setCellValue(operatorName);
				celln1.setCellStyle(style2);

				Cell celln90 = row.createCell(2);
				celln90.setCellValue(mobileNo);
				celln90.setCellStyle(style3);

				Cell celln99 = row.createCell(3);
				celln99.setCellValue(areaName);
				celln99.setCellStyle(style3);

				Cell celln4 = row.createCell(4);
				celln4.setCellValue(ac.getLcoend());
				celln4.setCellStyle(style3);

				Cell celln5 = row.createCell(5);
				celln5.setCellValue(ac.getSubscriberend());
				celln5.setCellStyle(style3);

				Cell celln6 = row.createCell(6);
				celln6.setCellValue(ac.getActive());
				celln6.setCellStyle(style3);

				Cell celln7 = row.createCell(7);
				celln7.setCellValue(ac.getExpiry());
				celln7.setCellStyle(style3);

				Cell celln8 = row.createCell(8);
				celln8.setCellValue(ac.getTotal());
				celln8.setCellStyle(style3);
				System.out.println("testing 8****");
//	                }
				r++;
			}
			FileOutputStream fos = new FileOutputStream(file);

			String rename = "lcowiseActiveSubscriptionreport.xlsx";
			file.renameTo(new File(rename));
			workbook.write(fos);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename);

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exception in  exportXLSLco " + e.getMessage());
		}

	}

	public void getAreawiseExcelReport(MsoMaster msoobj, String f1, String operatorname, int operatorid,
			CommonClass common, HttpServletResponse response) throws java.io.IOException {

		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Operator Dashboard");

		// Create cell styles for header and MSO details
		CellStyle headerStyle = workbook.createCellStyle();
		Font headerFont = workbook.createFont();
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(IndexedColors.BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		// Create cell style for MSO details (light background)
		CellStyle msoDetailStyle = workbook.createCellStyle();
		msoDetailStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
		msoDetailStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		// Create cell style for normal data
		CellStyle dataStyle = workbook.createCellStyle();
		dataStyle.setAlignment(HorizontalAlignment.CENTER);
		dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		// Create cell style for left-aligned data (used for "Area-wise Total Count")
		CellStyle leftAlignedStyle = workbook.createCellStyle();
		leftAlignedStyle.setAlignment(HorizontalAlignment.LEFT);
		leftAlignedStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		// Header Row
		Row headerRow = sheet.createRow(0);
		Cell headerCell1 = headerRow.createCell(0);
		headerCell1.setCellValue("Lco Name");
		headerCell1.setCellStyle(headerStyle);
		Cell headerCell2 = headerRow.createCell(1);
		headerCell2.setCellValue(operatorname);
		headerCell2.setCellStyle(headerStyle);
//		    Cell headerCell3 = headerRow.createCell(2);
//		    headerCell3.setCellValue("MSO Address");
//		    headerCell3.setCellStyle(headerStyle);

		// MSO Details
		Row msoDetailsRow = sheet.createRow(1);
		msoDetailsRow.createCell(0).setCellValue("MSO Address");
		msoDetailsRow.getCell(0).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(1).setCellValue(msoobj.getMsoName());
		msoDetailsRow.getCell(1).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(2).setCellValue(msoobj.getMsoStreet());
		msoDetailsRow.getCell(2).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(3).setCellValue(msoobj.getMsoArea());
		msoDetailsRow.getCell(3).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(4).setCellValue(msoobj.getMsoState() + "-" + msoobj.getMsoPincode());
		msoDetailsRow.getCell(4).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(5).setCellValue(msoobj.getMsoContact());
		msoDetailsRow.getCell(5).setCellStyle(msoDetailStyle);
		msoDetailsRow.createCell(6).setCellValue(msoobj.getMsoEmail());
		msoDetailsRow.getCell(6).setCellStyle(msoDetailStyle);

		// Adding a separator
		int rowNum = 2;
		Row separatorRow = sheet.createRow(rowNum);
		separatorRow.createCell(0).setCellValue(
				"__________________________________________________________________________________________________");
		rowNum++;

		// Title for the report
		Row titleRow = sheet.createRow(rowNum++);
		titleRow.createCell(0).setCellValue(f1.toUpperCase());

		// Area-wise data
		List<AreaMstDTO> Arealist = common.getArealistByOpid(operatorid);
		for (AreaMstDTO area : Arealist) {
			int areaRowNum = rowNum++;
			Row areaHeaderRow = sheet.createRow(areaRowNum);
			areaHeaderRow.createCell(0).setCellValue("Area Name");
			areaHeaderRow.createCell(1).setCellValue(area.getName());

			// Add table headers with header style
			Row tableHeaderRow = sheet.createRow(rowNum++);
			tableHeaderRow.createCell(0).setCellValue("S.N0");
			tableHeaderRow.getCell(0).setCellStyle(headerStyle);
			tableHeaderRow.createCell(1).setCellValue("Street Name");
			tableHeaderRow.getCell(1).setCellStyle(headerStyle);
			tableHeaderRow.createCell(2).setCellValue("Active Count");
			tableHeaderRow.getCell(2).setCellStyle(headerStyle);
			tableHeaderRow.createCell(3).setCellValue("Deactive Count");
			tableHeaderRow.getCell(3).setCellStyle(headerStyle);
			tableHeaderRow.createCell(4).setCellValue("Total Count");
			tableHeaderRow.getCell(4).setCellStyle(headerStyle);

			// Data for each street in the area
			int serialNo = 1;
			for (StreetDTO street : common.getStreetListByOpidAreaid(operatorid, area.getId())) {
				Row streetRow = sheet.createRow(rowNum++);
				streetRow.createCell(0).setCellValue(serialNo++);
				streetRow.createCell(1).setCellValue(street.getName());

				int activeCount = common.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, area.getId(),
						street.getId(), 1);
				int deactiveCount = common.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, area.getId(),
						street.getId(), 2);
				streetRow.createCell(2).setCellValue(activeCount);
				streetRow.createCell(3).setCellValue(deactiveCount);
				streetRow.createCell(4).setCellValue(activeCount + deactiveCount);

				// Apply data style
				for (int i = 0; i < 5; i++) {
					streetRow.getCell(i).setCellStyle(dataStyle);
				}
			}

			// Add area-wise total count with left-alignment for the label
			int areaActiveCount = common.getTotalActiveOrDeactiveCountByAreadOpid(operatorid, area.getId(), 1);
			int areaDeactiveCount = common.getTotalActiveOrDeactiveCountByAreadOpid(operatorid, area.getId(), 2);
			Row areaTotalRow = sheet.createRow(rowNum++);

			// Merge cells for "Areawise Total Count"
			sheet.addMergedRegion(new CellRangeAddress(rowNum - 1, rowNum - 1, 0, 1));

			areaTotalRow.createCell(0).setCellValue("Areawise Total Count");
			areaTotalRow.getCell(0).setCellStyle(leftAlignedStyle); // Left align the label

			// Fill in the total counts in the remaining columns
			areaTotalRow.createCell(2).setCellValue(areaActiveCount);
			areaTotalRow.createCell(3).setCellValue(areaDeactiveCount);
			areaTotalRow.createCell(4).setCellValue(areaActiveCount + areaDeactiveCount);

			// Apply data style to total row cells
			for (int i = 2; i < 5; i++) {
				areaTotalRow.getCell(i).setCellStyle(dataStyle);
			}
		}

		// Set content type and headers for Excel file download
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		response.setHeader("Content-Disposition", "attachment; filename=OperatorDashboardReport.xlsx");

		// Write the workbook to the output stream
		try {
			workbook.write(response.getOutputStream());
			workbook.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void getTotalOperatorExcel(MsoMaster msoobj, List<Map<String, Object>> list, HttpServletResponse response)
			throws java.io.IOException {
		try {
			// Create a new workbook and sheet
			XSSFWorkbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("Total LCO Report");

			// Set default column width
			sheet.setDefaultColumnWidth(20);

			// Create header row
			Row headerRow = sheet.createRow(0);
			Cell headerCell = headerRow.createCell(0);
			headerCell.setCellValue("TOTAL LCO REPORT");

			// Apply style for header row
			CellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setFont(createFont(workbook, true, 14, Color.MAGENTA));
			headerCell.setCellStyle(headerStyle);

			// Add MSO Address Section
			int rowIndex = 2;
			Row addressRow = sheet.createRow(rowIndex++);
			addressRow.createCell(0).setCellValue("MSO ADDRESS");

			Row msoRow1 = sheet.createRow(rowIndex++);
			msoRow1.createCell(0).setCellValue(msoobj.getMsoName());
			Row msoRow2 = sheet.createRow(rowIndex++);
			msoRow2.createCell(0).setCellValue(msoobj.getMsoStreet());
			Row msoRow3 = sheet.createRow(rowIndex++);
			msoRow3.createCell(0).setCellValue(msoobj.getMsoArea());
			Row msoRow4 = sheet.createRow(rowIndex++);
			msoRow4.createCell(0).setCellValue(msoobj.getMsoState() + " " + msoobj.getMsoPincode());
			Row msoRow5 = sheet.createRow(rowIndex++);
			msoRow5.createCell(0).setCellValue(msoobj.getMsoContact());
			Row msoRow6 = sheet.createRow(rowIndex++);
			msoRow6.createCell(0).setCellValue(msoobj.getMsoEmail());

			// Create a table for the data
			rowIndex += 2;
			Row tableHeaderRow = sheet.createRow(rowIndex++);
			tableHeaderRow.createCell(0).setCellValue("S.NO");
			tableHeaderRow.createCell(1).setCellValue("Lco Name");
			tableHeaderRow.createCell(2).setCellValue("Lco ID");
			tableHeaderRow.createCell(3).setCellValue("Area");
			tableHeaderRow.createCell(4).setCellValue("Address");
			tableHeaderRow.createCell(5).setCellValue("Pincode");
			tableHeaderRow.createCell(6).setCellValue("Mobile");
			tableHeaderRow.createCell(7).setCellValue("User ID");

			// Apply styles to the table header
			CellStyle tableHeaderStyle = workbook.createCellStyle();
			tableHeaderStyle.setAlignment(HorizontalAlignment.CENTER);
			tableHeaderStyle.setFont(createFont(workbook, true, 12, Color.BLUE));
			for (int i = 0; i < 8; i++) {
				tableHeaderRow.getCell(i).setCellStyle(tableHeaderStyle);
			}

			// Add data to the table
			int serialNo = 1;
			for (Map<String, Object> map : list) {
				Row row = sheet.createRow(rowIndex++);
				row.createCell(0).setCellValue(serialNo++);
				row.createCell(1).setCellValue(map.get("Operator_Name").toString());
				row.createCell(2).setCellValue(map.get("Operator_ID").toString());
				row.createCell(3).setCellValue(map.get("Area").toString());
				row.createCell(4).setCellValue(map.get("address").toString());
				row.createCell(5).setCellValue(map.get("pincode").toString());
				row.createCell(6).setCellValue(map.get("Contact_Number1").toString());
				row.createCell(7).setCellValue(map.get("user_id").toString());
			}

			// Set Response Headers for Excel File Download
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=\"total_lco_report.xlsx\"");

			// Write the workbook to the response output stream
			workbook.write(response.getOutputStream());
			workbook.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private Font createFont(XSSFWorkbook workbook, boolean bold, int fontSize, Color color) {
		XSSFFont font = (XSSFFont) workbook.createFont(); // Use XSSFFont for .xlsx
		font.setBold(bold);
		font.setFontHeightInPoints((short) fontSize);
		XSSFColor xssfColor = new XSSFColor(
				new byte[] { (byte) color.getRed(), (byte) color.getGreen(), (byte) color.getBlue() });
		font.setColor(xssfColor);
		return font;
	}

	public void getLcoTransferExcel(MsoMaster msoobj, String smartcard, int operatorid, String fromdate, String todate,
			String operatorname, List<Map<String, Object>> list, int selection, HttpServletResponse response)
			throws java.io.IOException {
		Workbook workbook = new XSSFWorkbook(); // or new HSSFWorkbook() for .xls format
		Sheet sheet = workbook.createSheet("LCO Transfer Details Report");

// Create styles for cells
		CellStyle headerStyle = workbook.createCellStyle();
		Font headerFont = workbook.createFont();
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);

		CellStyle textStyle = workbook.createCellStyle();
		textStyle.setAlignment(HorizontalAlignment.LEFT);

// Row 0 - Title
		Row titleRow = sheet.createRow(0);
		titleRow.createCell(0).setCellValue(msoobj.getMsoName() + " LCO Transfer Report");
		titleRow.getCell(0).setCellStyle(headerStyle);
		sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5));

// Row 1 - Sub-title based on selection
		Row subTitleRow = sheet.createRow(1);
		String subtitle = "";
		if (selection == 1) {
			subtitle = "LCO TRANSFER DETAILS BY LCOWISE";
		} else if (selection == 2) {
			subtitle = "LCO TRANSFER DETAILS BY SMARTCARD";
		} else if (selection == 3) {
			subtitle = "LCO TRANSFER DETAILS BY DATE";
		}
		subTitleRow.createCell(0).setCellValue(subtitle);
		subTitleRow.getCell(0).setCellStyle(headerStyle);
		sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 5));

// Row 2 - Column Headers
		Row headerRow = sheet.createRow(2);
		headerRow.createCell(0).setCellValue("S.NO");
		headerRow.createCell(1).setCellValue("OLD OPERATOR NAME");
		headerRow.createCell(2).setCellValue("NEW OPERATOR NAME");
		headerRow.createCell(3).setCellValue("OLD OPERATOR ID");
		headerRow.createCell(4).setCellValue("NEW OPERATOR ID");
		headerRow.createCell(5).setCellValue("LOG DATE");

		for (int i = 0; i < 6; i++) {
			headerRow.getCell(i).setCellStyle(headerStyle);
		}

// Add data rows
		int rowNum = 3; // Start from row 3
		int index = 1;
		for (Map<String, Object> op : list) {
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(index++);
			row.createCell(1).setCellValue(op.get("oldoperatorname").toString());
			row.createCell(2).setCellValue(op.get("newoperatorname").toString());
			row.createCell(3).setCellValue(op.get("old_operator_id").toString());
			row.createCell(4).setCellValue(op.get("new_operator_id").toString());
			row.createCell(5).setCellValue(op.get("logdate").toString());

// Apply textStyle for cell data
			for (int i = 0; i < 6; i++) {
				row.getCell(i).setCellStyle(textStyle);
			}
		}

// Adjust column widths
		for (int i = 0; i < 6; i++) {
			sheet.autoSizeColumn(i);
		}

// Set response headers for download
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		response.setHeader("Content-Disposition", "attachment; filename=LcoTransferReport.xlsx");

		try {
			workbook.write(response.getOutputStream());
			workbook.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void exportXLSOfflineSublco(MsoMaster msoobj, List<OfflinePaymentSublcoDTO> list_content, String fromdate,
			String todate, HttpServletResponse response) {
		try {

			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setColor(IndexedColors.WHITE.getIndex());

			XSSFCellStyle stylet = workbook.createCellStyle();
			stylet.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();
			stylet1.setFillForegroundColor(IndexedColors.ROYAL_BLUE.getIndex());
			stylet1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			style1.setFont(blueFont);

			XSSFCellStyle ds = workbook.createCellStyle();
			ds.setAlignment(HorizontalAlignment.LEFT);
			ds.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.getIndex());
			ds.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont datefont = workbook.createFont();
			datefont.setColor(IndexedColors.BLACK.getIndex());
			ds.setFont(datefont);

			XSSFCellStyle style2 = workbook.createCellStyle();
			style2.setAlignment(HorizontalAlignment.LEFT);

			XSSFCellStyle style3 = workbook.createCellStyle();
			style3.setAlignment(HorizontalAlignment.RIGHT);

			sheet.setColumnWidth(0, 2000);
			sheet.setColumnWidth(1, 3000);
			sheet.setColumnWidth(2, 2000);
			sheet.setColumnWidth(3, 5000);
			sheet.setColumnWidth(4, 5000);
			sheet.setColumnWidth(5, 7000);
			sheet.setColumnWidth(6, 7000);

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("SUBLCO OFFLINE PAYMENT HISTORY");
			cell1.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
			Row row2 = sheet.createRow((short) 1);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			cell2.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 6));

			String columns[] = { "RETAILER_ID", "RETAILER NAME", "AMOUNT", "OPERATOR NAME", "TRANSACTION DATE",
					"CONTACT", "REMARKS" };

			Row row5 = sheet.createRow(2);
			Cell FD = row5.createCell(0);
			FD.setCellValue("FROM DATE: " + fromdate);
			FD.setCellStyle(ds);
			sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 6));

			Row row6 = sheet.createRow(3);
			Cell TD = row6.createCell(0);
			TD.setCellValue("TO DATE: " + todate);
			TD.setCellStyle(ds);
			sheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 6));

			Row row3 = sheet.createRow(4);
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}

			int r = 5;

			DecimalFormat df2 = new DecimalFormat(".##");
			for (OfflinePaymentSublcoDTO ac : list_content) {

				Row row = sheet.createRow((short) r);
				Cell celln = row.createCell(0);
				celln.setCellValue(ac.getRetailerid());
				celln.setCellStyle(style2);

				Cell celln1 = row.createCell(1);
				celln1.setCellValue(ac.getRetailername());
				celln1.setCellStyle(style2);

				Cell celln2 = row.createCell(2);
				celln2.setCellValue(String.valueOf(Double.valueOf(df2.format(ac.getLcoamount()))));
				celln2.setCellStyle(style3);

				Cell celln3 = row.createCell(3);
				celln3.setCellValue(ac.getOperatorname() + " ( " + ac.getOperatorid() + " ) ");
				celln3.setCellStyle(style3);

				Cell celln4 = row.createCell(4);
				celln4.setCellValue(ac.getTransactiondate());
				celln4.setCellStyle(style2);

				Cell celln5 = row.createCell(5);
				celln5.setCellValue(ac.getContact());
				celln5.setCellStyle(style3);

				Cell celln6 = row.createCell(6);
				celln6.setCellValue(ac.getTransactionremarks());
				celln6.setCellStyle(style3);

				r++;
			}

			FileOutputStream fos = new FileOutputStream(file);
			String rename = "sublco_offline_payment_history_" + fromdate + "_" + todate + ".xlsx";
			file.renameTo(new File(rename));
			workbook.write(fos);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=" + rename);

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void getBulkFirstTimeActivationExcel(MsoMaster msoobj, List<BulkServiceDTO> list, String title, int type,
			HttpServletResponse response) throws java.io.IOException {
		try {
			Workbook workbook = new XSSFWorkbook();
			Sheet sheet = workbook.createSheet("FirstSheet");

			// Header Row
			Row headerRow = sheet.createRow(0);
			headerRow.setHeightInPoints(30);

			CellStyle headerStyle = workbook.createCellStyle();
			Font headerFont = workbook.createFont();
			headerFont.setBold(true);
			headerStyle.setFont(headerFont);
			headerStyle.setAlignment(HorizontalAlignment.CENTER);

			// Set column widths
			sheet.setColumnWidth(0, 5000); // Smartcard
			sheet.setColumnWidth(1, 5000); // Lco Name (for type == 1)
			sheet.setColumnWidth(2, 5000); // Remarks
			sheet.setColumnWidth(3, 5000); // Package Name (for type == 1)
			sheet.setColumnWidth(4, 5000); // No of Days
			sheet.setColumnWidth(5, 5000); // Status
			sheet.setColumnWidth(6, 5000); // Created Date
			sheet.setColumnWidth(7, 5000); // End Date or Updated Date based on type
			sheet.setColumnWidth(8, 5000); // Extended Date (for type == 2)

			// Add title to the header
			Row titleRow = sheet.createRow(0);
			titleRow.createCell(0).setCellValue(title);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 8)); // Merge title across all columns
			titleRow.getCell(0).setCellStyle(headerStyle);

			// Add header cells based on the report type
			Row header = sheet.createRow(1);

			if (type == 1) {

				header.createCell(0).setCellValue("Smartcard");
				header.getCell(0).setCellStyle(headerStyle);

				header.createCell(1).setCellValue("Lco Name");
				header.getCell(1).setCellStyle(headerStyle);

				header.createCell(2).setCellValue("Remarks");
				header.getCell(2).setCellStyle(headerStyle);

				header.createCell(3).setCellValue("Package Name");
				header.getCell(3).setCellStyle(headerStyle);

				header.createCell(4).setCellValue("No of Days");
				header.getCell(4).setCellStyle(headerStyle);

				header.createCell(5).setCellValue("Status");
				header.getCell(5).setCellStyle(headerStyle);

				header.createCell(6).setCellValue("Created Date");
				header.getCell(6).setCellStyle(headerStyle);

				header.createCell(7).setCellValue("End Date");
				header.getCell(7).setCellStyle(headerStyle);

			} else {
				header.createCell(0).setCellValue("Smartcard");
				header.getCell(0).setCellStyle(headerStyle);

				header.createCell(1).setCellValue("Remarks");
				header.getCell(1).setCellStyle(headerStyle);

				header.createCell(2).setCellValue("No of Days");
				header.getCell(2).setCellStyle(headerStyle);

				header.createCell(3).setCellValue("Status");
				header.getCell(3).setCellStyle(headerStyle);

				header.createCell(4).setCellValue("Created Date");
				header.getCell(4).setCellStyle(headerStyle);

				header.createCell(5).setCellValue("Updated Date");
				header.getCell(5).setCellStyle(headerStyle);

				header.createCell(6).setCellValue("Extended Date");
				header.getCell(6).setCellStyle(headerStyle);

			}

			// Populating the data rows
			int rowNum = 2; // Data starts at row 2
			for (BulkServiceDTO dto : list) {
				Row row = sheet.createRow(rowNum++);

				if (type == 1) {
					row.createCell(0).setCellValue(dto.getSmartcard());
					row.createCell(1).setCellValue(dto.getOperatorname());
					row.createCell(2).setCellValue(dto.getRemarks());
					row.createCell(3).setCellValue(dto.getPackagename());
					row.createCell(4).setCellValue(dto.getDays());
					row.createCell(5).setCellValue(dto.getStatus());
					row.createCell(6).setCellValue(dto.getCreateddate());
					row.createCell(7).setCellValue(dto.getExpirydate());
					row.createCell(8).setCellValue(dto.getExtenddate());
				} else {

					row.createCell(0).setCellValue(dto.getSmartcard());
					row.createCell(1).setCellValue(dto.getRemarks());
					row.createCell(2).setCellValue(dto.getDays());
					row.createCell(3).setCellValue(dto.getStatus());
					row.createCell(4).setCellValue(dto.getCreateddate());
					row.createCell(5).setCellValue(dto.getUpdateddate());
					row.createCell(6).setCellValue(dto.getExtenddate());
				}

			}

			// Write the output to the response output stream
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + title + ".xlsx\"");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (

		IOException e) {
			e.printStackTrace();
			System.out.println("Error in generating getBulkFirstTimeActivationExcel report: " + e.getMessage());
		}
	}

	public void getLcoInvoiceExcel(MsoMaster msoobj, int month, int year, List<Map<String, Object>> list,
			OperatorRepository opRepository, HttpServletResponse response) {

		try {

			System.out.println("test***********");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");

			XSSFCellStyle style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFFont blueFont = workbook.createFont();
			blueFont.setBold(true);

			XSSFCellStyle stylet = workbook.createCellStyle();

			stylet.setAlignment(HorizontalAlignment.CENTER);
			stylet.setFont(blueFont);

			XSSFCellStyle stylet1 = workbook.createCellStyle();

			stylet1.setAlignment(HorizontalAlignment.RIGHT);
			stylet1.setFont(blueFont);

			Row row1 = sheet.createRow((short) 0);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellValue("OPERATORWISE  GST FILE REPORT ");
			cell1.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 13));

			Row row2 = sheet.createRow((short) 1);
			Cell cell2 = row2.createCell((short) 0);
			cell2.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + "," + msoobj.getMsoStreet() + ","
					+ msoobj.getMsoArea() + "," + msoobj.getMsoState() + "," + msoobj.getMsoPincode() + ".");
			cell2.setCellStyle(stylet);
			sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 13));
			String columnshd[] = { "FTA PRODUCT", "PAY PRODUCT", "GST" };
			Row rowhd = sheet.createRow((short) 4);
			int j = 6;
			for (int i = 0; i < columnshd.length; i++) {
				Cell cell4 = rowhd.createCell((short) j);
				cell4.setCellValue(columnshd[i]);
				cell4.setCellStyle(stylet);
				switch (i) {
				case 0:
					j = 8;
					sheet.addMergedRegion(new CellRangeAddress(4, 4, 6, 7));
					break;
				case 1:
					j = 11;
					sheet.addMergedRegion(new CellRangeAddress(4, 4, 8, 10));
					break;
				default:
					sheet.addMergedRegion(new CellRangeAddress(4, 4, 11, 12));
					break;
				}
			}
			String columns[] = { "S.NO", "BILL_NO", "LCO NAME ", "LCO ID", "ADDRESS", "CONTACT NO", "FTA BASE",
					"FTA GST(18%)", "BASE", "ADDON", "ALACARTE", "CGST(9%)", "SGST(9%)", "TOTAL" };
			Row row3 = sheet.createRow((short) 5);
			for (int i = 0; i < columns.length; i++) {
				Cell cell4 = row3.createCell((short) i);
				cell4.setCellValue(columns[i]);
				cell4.setCellStyle(stylet);
			}
			System.out.println("test1***********");
			int r = 6;
			int jk = 1;
			double gt_fta_base = 0.0;
			double gt_fta_gst = 0.0;
			double gt_base = 0.0;
			double gt_addon = 0.0;
			double gt_alacarte = 0.0;
			double gt_cgst = 0.0;
			double gt_sgst = 0.0;
			double gt_total = 0.0;
			DecimalFormat df2 = new DecimalFormat(".##");

			for (Map<String, Object> op_data : list) {
				double tot_amt = 0.0;
				double lco_commission = 0.0;
				double mso_net = 0.0;
				////////////////////////////
				double fta_base = 0.0;
				double fta_gst = 0.0;
				double base = 0.0;
				double addon = 0.0;
				double alacarte = 0.0;
				double cgst = 0.0;
				double sgst = 0.0;
				double total = 0.0;
				////////////////////////////
				////// FTA BASE

				mso_net = Double.parseDouble(op_data.get("fta_base_amount").toString());
				tot_amt = (mso_net / 98) * 100;
				lco_commission = (mso_net / 98) * 20;
				fta_base = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
				fta_gst = Double.parseDouble(String.format("%.2f", (fta_base * .18)));
				////// BASE

				mso_net = Double.parseDouble(op_data.get("base_amount").toString());
				tot_amt = (mso_net / 98) * 100;
				lco_commission = (mso_net / 98) * 20;
				base = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
				cgst += Double.parseDouble(String.format("%.2f", (base * .09)));
				sgst += Double.parseDouble(String.format("%.2f", (base * .09)));
				////// ADDON

				mso_net = Double.parseDouble(op_data.get("addon_base").toString());
				tot_amt = (mso_net / 98) * 100;
				lco_commission = (mso_net / 98) * 20;
				addon = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
				cgst += Double.parseDouble(String.format("%.2f", (addon * .09)));
				sgst += Double.parseDouble(String.format("%.2f", (addon * .09)));
				////// ALACARTE

				mso_net = Double.parseDouble(op_data.get("alacarte_base").toString());
				tot_amt = (mso_net / 98) * 100;
				lco_commission = (mso_net / 98) * 20;
				alacarte = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
				cgst += Double.parseDouble(String.format("%.2f", (alacarte * .09)));
				sgst += Double.parseDouble(String.format("%.2f", (alacarte * .09)));
				////// TOTAL
				cgst = Double.parseDouble(String.format("%.2f", cgst));
				sgst = Double.parseDouble(String.format("%.2f", sgst));
				total = base + addon + alacarte + cgst + sgst;

				//////////////////// GT ///////////////////////////
				gt_fta_base += fta_base;
				gt_fta_gst += fta_gst;
				gt_base += base;
				gt_addon += addon;
				gt_alacarte += alacarte;
				gt_cgst += cgst;
				gt_sgst += sgst;
				gt_total += total;
				///////////////////////////////////////////////////
				Operator op = opRepository.getByOperatorid(Integer.parseInt(op_data.get("operator_id").toString()));

				Row row = sheet.createRow((short) r);

				Cell celln = row.createCell(0);
				celln.setCellValue(jk);
				System.out.println("test3***********");
				Cell celln1 = row.createCell(1);

				celln1.setCellValue(op_data.get("invoice_no").toString());
				System.out.println("test4***********");
				Cell celln2 = row.createCell(2);
				op_data.get("invoice_no").toString();
				celln2.setCellValue(op.getOperatorname());
				System.out.println("test5***********");
				Cell celln13 = row.createCell(3);
				celln13.setCellValue(op.getOperatorid());
				System.out.println("test6***********");
				Cell celln24 = row.createCell(4);
				celln24.setCellValue(op.getAddress());

				Cell celln3 = row.createCell(5);
				celln3.setCellValue(String.valueOf(op.getContactnumber1()));

				Cell celln411 = row.createCell(6);
				celln411.setCellValue(fta_base);

				Cell celln4111 = row.createCell(7);
				celln4111.setCellValue(fta_gst);

				Cell celln4 = row.createCell(8);
				celln4.setCellValue(base);

				Cell celln41 = row.createCell(9);
				celln41.setCellValue(addon);

				Cell celln42 = row.createCell(10);
				celln42.setCellValue(alacarte);

				Cell celln43 = row.createCell(11);
				celln43.setCellValue(cgst);

				Cell celln44 = row.createCell(12);
				celln44.setCellValue(sgst);

				Cell celln5 = row.createCell(13);
				celln5.setCellValue(total);

				r++;
				jk++;
			}
			Row row = sheet.createRow((short) r);
			Cell cell811 = row.createCell((short) 8);
			cell811.setCellValue(Double.valueOf(df2.format(gt_fta_base)));
			cell811.setCellStyle(stylet1);
			Cell cell91 = row.createCell((short) 9);
			cell91.setCellValue(Double.valueOf(df2.format(gt_fta_gst)));
			cell91.setCellStyle(stylet1);
			Cell cell8111 = row.createCell((short) 8);
			cell8111.setCellValue(Double.valueOf(df2.format(gt_base)));
			cell811.setCellStyle(stylet1);
			Cell cell9 = row.createCell((short) 9);
			cell9.setCellValue(Double.valueOf(df2.format(gt_addon)));
			cell9.setCellStyle(stylet1);
			Cell cell10 = row.createCell((short) 10);
			cell10.setCellValue(Double.valueOf(df2.format(gt_alacarte)));
			cell10.setCellStyle(stylet1);
			Cell cell12 = row.createCell((short) 11);
			cell12.setCellValue(Double.valueOf(df2.format(gt_cgst)));
			cell12.setCellStyle(stylet1);
			Cell cell121 = row.createCell((short) 12);
			cell121.setCellValue(Double.valueOf(df2.format(gt_sgst)));
			cell121.setCellStyle(stylet1);
			Cell cell1211 = row.createCell((short) 13);
			cell1211.setCellValue(Double.valueOf(df2.format(gt_total)));
			cell1211.setCellStyle(stylet1);

			workbook.write(fos);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Operatorwise_Invoice_bill.xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Exception in excelopinvoice" + e.getMessage());
		}

	}

	public void getaddonModificationReportXl(MsoMaster msoobj, List<PackageModificationDTO> list, 
			String cas_name, int count,String fromdate,String todate, HttpServletResponse response) {

		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("FirstSheet");
			File file = new File("/home/user/new1.xlsx");
			FileOutputStream fos = new FileOutputStream(file);

			sheet.setColumnWidth(0, 1500);
			sheet.setColumnWidth(1, 7500);
			sheet.setColumnWidth(2, 3800);
			sheet.setColumnWidth(3, 6500);
			sheet.setColumnWidth(4, 6500);
			sheet.setColumnWidth(5, 3000);
			sheet.setColumnWidth(6, 3000);
			sheet.setColumnWidth(7, 4500);
			sheet.setColumnWidth(8, 3000);
			sheet.setColumnWidth(9, 3000);
			sheet.setColumnWidth(10, 3000);

			XSSFCellStyle style = workbook.createCellStyle();
			style.setAlignment(HorizontalAlignment.CENTER);
			style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle style1 = workbook.createCellStyle();
			style1.setAlignment(HorizontalAlignment.CENTER);
			style1.setFillForegroundColor(IndexedColors.GOLD.getIndex());
			style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			XSSFCellStyle msostyle = workbook.createCellStyle();
			msostyle.setAlignment(HorizontalAlignment.CENTER);
			msostyle.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			XSSFFont msoFont = workbook.createFont();
			msoFont.setColor(IndexedColors.BLACK.getIndex());
			msostyle.setFont(msoFont);
//
//			  XSSFCellStyle dateStyle = workbook.createCellStyle();
//              dateStyle.setAlignment(HorizontalAlignment.CENTER);
//              dateStyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
//              dateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//              XSSFFont datefont = workbook.createFont();
//              datefont.setColor(IndexedColors.WHITE.getIndex());
//              dateStyle.setFont(msoFont);
			
			Row row1 = sheet.createRow(0);
			row1.setHeightInPoints(20);
			Cell cell = row1.createCell(0);
			cell.setCellStyle(style1);

			cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " "
					+ msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " "
					+ msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 11));

			Row row = sheet.createRow(1);
			row.setHeightInPoints(20);
			Cell Hcell = row.createCell(0);
			Hcell.setCellStyle(msostyle);
			Hcell.setCellValue("ADDON PACKAGE MODIFICATION REPORT");
			sheet.addMergedRegion(new CellRangeAddress(1, 2, 0, 11));

//			 Row drow = sheet.createRow(2);
//             Cell dcell = drow.createCell(0);
//             dcell.setCellStyle(dateStyle);
//             dcell.setCellValue("From Date: " + Dateformat.dmy(fromdate) + "To Date: " + Dateformat.dmy(todate));
//             sheet.addMergedRegion(new CellRangeAddress(1, 3, 0, 11));
			
			if (count == 1) {
				Row row2 = sheet.createRow(3);
				row2.setHeightInPoints(20);
				Cell cell1 = row2.createCell(0);
				cell1.setCellValue("S.No");
				cell1.setCellStyle(style);

				Cell cell20 = row2.createCell(1);
				cell20.setCellValue("PACKAGE NAME PRE");
				cell20.setCellStyle(style);

				Cell cell2 = row2.createCell(2);
				cell2.setCellValue("PACKAGE NAME CUR");
				cell2.setCellStyle(style);

				Cell cell3 = row2.createCell(3);
				cell3.setCellValue("PACKAGE ID");
				cell3.setCellStyle(style);

				Cell cell4 = row2.createCell(4);
				cell4.setCellValue("Rcas Product_id");
				cell4.setCellStyle(style);

				Cell cell5 = row2.createCell(5);
				cell5.setCellValue(cas_name + " Product_id");
				cell5.setCellStyle(style);

				Cell cell6 = row2.createCell(6);
				cell6.setCellValue("old channel list");
				cell6.setCellStyle(style);

				Cell cell61 = row2.createCell(7);
				cell61.setCellValue("new channel list");
				cell61.setCellStyle(style);

				Cell cell62 = row2.createCell(8);
				cell62.setCellValue("Adedd");
				cell62.setCellStyle(style);

				Cell cell63 = row2.createCell(9);
				cell63.setCellValue("Removed");
				cell63.setCellStyle(style);

				Cell cell64 = row2.createCell(10);
				cell64.setCellValue("Updated date");
				cell64.setCellStyle(style);

				Cell cell65 = row2.createCell(11);
				cell65.setCellValue("Count");
				cell65.setCellStyle(style);

				int i = 4;
				int j = 1;
				for (PackageModificationDTO p : list) {

					Row row3 = sheet.createRow(i);
					row3.setHeightInPoints(18);
					Cell cell11 = row3.createCell(0);
					cell11.setCellValue(j);

					Cell cell121 = row3.createCell(1);
					cell121.setCellValue(p.getPackagenamepre());

					Cell cell12 = row3.createCell(2);
					cell12.setCellValue(p.getPackagenamecur());

					Cell cell13 = row3.createCell(3);
					cell13.setCellValue(p.getOrderid());

					Cell cell14 = row3.createCell(4);
					cell14.setCellValue(p.getRcasproductid());

					Cell cell15 = row3.createCell(5);
					cell15.setCellValue(p.getCasproductid());

					Cell cell16 = row3.createCell(6);
					cell16.setCellValue(p.getChannelnamepre());

					Cell cell17 = row3.createCell(7);
					cell17.setCellValue(p.getChanenlnamecur());

					Cell cell18 = row3.createCell(8);
					cell18.setCellValue(p.getRemovedchannels());

					Cell cell19 = row3.createCell(9);
					cell19.setCellValue(p.getAddedchannels());

					Cell cell21 = row3.createCell(10);
					cell21.setCellValue(p.getUpdateddate());

					Cell cell22 = row3.createCell(11);
					cell22.setCellValue(p.getCount());

					j++;
					i++;
				}
			} else {

				Row row2 = sheet.createRow(3);
				row2.setHeightInPoints(20);
				Cell cell1 = row2.createCell(0);
				cell1.setCellValue("S.No");
				cell1.setCellStyle(style);

				Cell cell20 = row2.createCell(1);
				cell20.setCellValue("PACKAGE NAME PRE");
				cell20.setCellStyle(style);

				Cell cell2 = row2.createCell(2);
				cell2.setCellValue("PACKAGE NAME CUR");
				cell2.setCellStyle(style);

				Cell cell3 = row2.createCell(3);
				cell3.setCellValue("PACKAGE ID");
				cell3.setCellStyle(style);

				Cell cell4 = row2.createCell(4);
				cell4.setCellValue(" Product_id");
				cell4.setCellStyle(style);

				Cell cell6 = row2.createCell(5);
				cell6.setCellValue("old channel list");
				cell6.setCellStyle(style);

				Cell cell61 = row2.createCell(6);
				cell61.setCellValue("new channel list");
				cell61.setCellStyle(style);

				Cell cell62 = row2.createCell(7);
				cell62.setCellValue("Adedd");
				cell62.setCellStyle(style);

				Cell cell63 = row2.createCell(8);
				cell63.setCellValue("Removed");
				cell63.setCellStyle(style);

				Cell cell64 = row2.createCell(9);
				cell64.setCellValue("Updated date");
				cell64.setCellStyle(style);

				Cell cell65 = row2.createCell(10);
				cell65.setCellValue("Count");
				cell65.setCellStyle(style);

				int i = 4;
				int j = 1;
				for (PackageModificationDTO p : list) {

					Row row3 = sheet.createRow(i);
					row3.setHeightInPoints(18);
					Cell cell11 = row3.createCell(0);
					cell11.setCellValue(j);

					Cell cell121 = row3.createCell(1);
					cell121.setCellValue(p.getPackagenamepre());

					Cell cell12 = row3.createCell(2);
					cell12.setCellValue(p.getPackagenamecur());

					Cell cell13 = row3.createCell(3);
					cell13.setCellValue(p.getOrderid());

					Cell cell14 = row3.createCell(4);
					cell14.setCellValue(p.getRcasproductid());

					Cell cell16 = row3.createCell(5);
					cell16.setCellValue(p.getChannelnamepre());

					Cell cell17 = row3.createCell(6);
					cell17.setCellValue(p.getChanenlnamecur());

					Cell cell18 = row3.createCell(7);
					cell18.setCellValue(p.getRemovedchannels());

					Cell cell19 = row3.createCell(8);
					cell19.setCellValue(p.getAddedchannels());

					Cell cell21 = row3.createCell(9);
					cell21.setCellValue(p.getUpdateddate());

					Cell cell22 = row3.createCell(10);
					cell22.setCellValue(p.getCount());

					j++;
					i++;
				}
			}
			workbook.write(fos);

			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
			response.setHeader("Content-Disposition", "attachment; filename=Addon_Package_Modification_Report_"+fromdate+"_"+todate+".xlsx");

			ServletOutputStream outputStream = response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
			outputStream.flush();

		} catch (Exception e) {
			System.out.println("Exception in getaddonModificationReportXl" + e.getMessage());
		}

	}
	
	public void getPackageModificationReportXl(MsoMaster msoobj,List<PackageModificationDTO> list,String cas_name,String fromdate,String todate,HttpServletResponse response)
	{
		try
		
		{				 

	                XSSFWorkbook workbook = new XSSFWorkbook();
	                XSSFSheet sheet = workbook.createSheet("FirstSheet");
	                File file = new File("/home/user/new1.xlsx");
	                FileOutputStream fos = new FileOutputStream(file);

	                sheet.setColumnWidth(0, 1500);
	                sheet.setColumnWidth(1, 6800);
	                sheet.setColumnWidth(2, 5800);
	                sheet.setColumnWidth(3, 7400);
	                sheet.setColumnWidth(4, 4300);
	                sheet.setColumnWidth(5, 7000);

	                XSSFCellStyle style = workbook.createCellStyle();
	                style.setAlignment(HorizontalAlignment.CENTER);
	                style.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
	                style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	                XSSFCellStyle style1 = workbook.createCellStyle();
	                style1.setAlignment(HorizontalAlignment.CENTER);
	                style1.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
	                style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	                XSSFCellStyle msostyle = workbook.createCellStyle();
	                msostyle.setAlignment(HorizontalAlignment.CENTER);
	                msostyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
	                msostyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	                XSSFFont msoFont = workbook.createFont();
	                msoFont.setColor(IndexedColors.WHITE.getIndex());
	                msostyle.setFont(msoFont);

	                XSSFCellStyle dateStyle = workbook.createCellStyle();
	                dateStyle.setAlignment(HorizontalAlignment.CENTER);
	                dateStyle.setFillForegroundColor(IndexedColors.AUTOMATIC.getIndex());
	                dateStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	                XSSFFont datefont = workbook.createFont();
	                datefont.setColor(IndexedColors.WHITE.getIndex());
	                dateStyle.setFont(msoFont);
	                
	             
	                Row row1 = sheet.createRow(0);
	                row1.setHeightInPoints(20);
	                Cell cell = row1.createCell(0);
	                cell.setCellStyle(style1);
	              
	                cell.setCellValue("MSO ADDRESS: " + msoobj.getMsoName() + " " + msoobj.getMsoStreet() + " " + msoobj.getMsoArea() + " " + msoobj.getMsoState() + "-" + msoobj.getMsoPincode() + " " + msoobj.getMsoContact() + " " + msoobj.getMsoEmail());
	                sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 11));

	                Row drow = sheet.createRow(1);
	                Cell dcell = drow.createCell(0);
	                dcell.setCellStyle(dateStyle);
	                dcell.setCellValue("From Date: " + Dateformat.dmy(fromdate) + "To Date: " + Dateformat.dmy(todate));
	                sheet.addMergedRegion(new CellRangeAddress(1, 1, 0, 11));

	                Row row = sheet.createRow(2);
	                row.setHeightInPoints(20);
	                Cell Hcell = row.createCell(0);
	                Hcell.setCellStyle(msostyle);
	                String heading = "Package Modification Report";

	                Hcell.setCellValue(heading);
	                sheet.addMergedRegion(new CellRangeAddress(2, 2, 0, 11));

	                Row row2 = sheet.createRow(3);
	                row2.setHeightInPoints(20);
	                Cell cell1 = row2.createCell(0);
	                cell1.setCellValue("S.No");
	                cell1.setCellStyle(style);

	                Cell cell2 = row2.createCell(1);
	                cell2.setCellValue("Package Name Pre");
	                cell2.setCellStyle(style);

	                Cell cell21 = row2.createCell(2);
	                cell21.setCellValue("Package Name Cur");
	                cell21.setCellStyle(style);

	                Cell cell3 = row2.createCell(3);
	                cell3.setCellValue("Packageid");
	                cell3.setCellStyle(style);
	                
	                 Cell cell4 = row2.createCell(4);
	                cell4.setCellValue("Rcas Product_id");
	                cell4.setCellStyle(style);

	                Cell cell5 = row2.createCell(5);
	                cell5.setCellValue(cas_name+" Product_id");
	                cell5.setCellStyle(style);

	                Cell cell6 = row2.createCell(6);
	                cell6.setCellValue("old channel list");
	                cell6.setCellStyle(style);

	                Cell cell61 = row2.createCell(7);
	                cell61.setCellValue("new channel list");
	                cell61.setCellStyle(style);

	                Cell cell62 = row2.createCell(8);
	                cell62.setCellValue("Adedd");
	                cell62.setCellStyle(style);

	                Cell cell63 = row2.createCell(9);
	                cell63.setCellValue("Removed");
	                cell63.setCellStyle(style);
	                
	                Cell cell64 = row2.createCell(10);
	                cell64.setCellValue("Updated date");
	                cell64.setCellStyle(style);

	                Cell cell65 = row2.createCell(11);
	                cell65.setCellValue("Count");
	                cell65.setCellStyle(style);

	                int i = 4;
	                int j = 1;

	                for (PackageModificationDTO p : list) {

	                    Row row3 = sheet.createRow(i);
	                    row3.setHeightInPoints(18);
	                    Cell cell8 = row3.createCell(0);
	                    cell8.setCellValue(j);

	                    Cell cell911 = row3.createCell(1);
	                    cell911.setCellValue(p.getPackagenamepre());

	                    Cell cell9 = row3.createCell(2);
	                    cell9.setCellValue(p.getPackagenamecur());

	                    Cell cell91 = row3.createCell(3);
	                    cell91.setCellValue(p.getOrderid());
	                    
	                    Cell cell10 = row3.createCell(4);
	                    cell10.setCellValue(p.getRcasproductid());

	                    Cell cell11 = row3.createCell(5);
	                    cell11.setCellValue(p.getCasproductid());

	                    Cell cell12 = row3.createCell(6);
	                    cell12.setCellValue(p.getChannelnamepre());

	                    Cell cell13 = row3.createCell(7);
	                    cell13.setCellValue(p.getChanenlnamecur());

	                    Cell cell14 = row3.createCell(8);
	                    cell14.setCellValue(p.getAddedchannels());

	                    Cell cell15 = row3.createCell(9);
	                    cell15.setCellValue(p.getRemovedchannels());

	                    Cell cell16 = row3.createCell(10);
	                    cell16.setCellValue(p.getCreateddate());
	                    
	                    Cell cell17 = row3.createCell(11);
	                    cell17.setCellValue(p.getCount());

	                    j++;
	                    i++;
	                }
	                workbook.write(fos);

	            	response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	    			response.setHeader("Content-Disposition", "attachment; filename=Package_Modification_Report.xlsx");

	    			ServletOutputStream outputStream = response.getOutputStream();
	    			workbook.write(outputStream);
	    			workbook.close();
	    			outputStream.flush();
	          			
		}
		catch(Exception e)
		{
			System.out.println("Exception in getPackageModificationReportXl" + e.getMessage());
		}
	}

//	public void exportAllocatedSmartcard(MsoMaster msoobj,List<SmartcardAllocation> list,HttpServletResponse response)
//	{
//		try
//		{
//			  
//	        XSSFWorkbook workbook = new XSSFWorkbook();
//	        XSSFSheet sheet = workbook.createSheet("FirstSheet");
//	        File file = new File("/home/user/new1.xlsx");
//
//	        FileOutputStream fos = new FileOutputStream(file);
//
//	        XSSFRow row0 = sheet.createRow(0);
//
//	        XSSFFont blueFont = workbook.createFont();
//	        blueFont.setColor(IndexedColors.WHITE.getIndex());
//
//	        XSSFCellStyle style1 = workbook.createCellStyle();
//	        style1.setAlignment(HorizontalAlignment.LEFT);
//	        style1.setFillForegroundColor(IndexedColors.INDIGO.getIndex());
//	        style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//	        style1.setFont(blueFont);
//
//	        XSSFCellStyle style2 = workbook.createCellStyle();
//	        style2.setAlignment(HorizontalAlignment.CENTER);
//	        style2.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
//	        style2.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//	        style2.setFont(blueFont);
//
//
//	        XSSFCellStyle style = workbook.createCellStyle();
//	        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//	        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//	        XSSFCellStyle style3 = workbook.createCellStyle();
//	        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//	        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//	        sheet.setColumnWidth(0, 7000);
//	        sheet.setColumnWidth(1, 6000);
//	        sheet.setColumnWidth(2, 6000);
//
//	        Row row2 = sheet.createRow(0);
//	        row2.setHeightInPoints(30);
//	        Cell cell1 = row2.createCell(0);
//	        cell1.setCellValue("SMARTCARD");
//	        cell1.setCellStyle(style);
//	        Cell cell2 = row2.createCell(1);
//	        cell2.setCellValue("BOX ID");
//	        cell2.setCellStyle(style);
//
//	        Cell cell3 = row2.createCell(2);
//	        cell3.setCellValue("LCO NAME");
//	        cell3.setCellStyle(style);
//
//	        int i = 1;
//	        
//
//	        for (SmartcardAllocation sa : list) {
//	            Row row1 = sheet.createRow(i);
//	            Cell cell11 = row1.createCell(0);
//	            cell11.setCellValue(sa.getSmartcard());
//	            System.out.println("index  "+ i);
//	            System.out.println("smartcard  :   "+ sa.getSmartcard());
//
//	            Cell cell12 = row1.createCell(1);
//	            cell12.setCellValue(sa.getBoxid());
//	            System.out.println("box_id    :"+ sa.getBoxid());
//
//	            Cell cell13 = row1.createCell(2);
//	            cell13.setCellValue(sa.getOperatorname());
//	            System.out.println("lco  : "+ sa.getOperatorname());
//
//	            i++;
//	        
//
//	        }
//	        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//			response.setHeader("Content-Disposition", "attachment; filename=Smartcard_Allocation_Report.xlsx");
//
//			ServletOutputStream outputStream = response.getOutputStream();
//			workbook.write(outputStream);
//			workbook.close();
//			outputStream.flush();
//			
//			
//		}
//		catch(Exception e)
//		{
//			System.out.println("Error in exportAllocatedSmartcard : " + e.getMessage());
//		}
//	}

}
