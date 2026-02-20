package com.ridsys.rsms.comm;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.ColumnResult;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfDocument;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfCell;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.draw.VerticalPositionMark;
import com.ridsys.rsms.DTO.AddonPackDTO;
import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AlacarteDTO;
import com.ridsys.rsms.DTO.AlacarteSubscriptionDTO;
import com.ridsys.rsms.DTO.AllServiceDTO;
import com.ridsys.rsms.DTO.AmountListDTO;
import com.ridsys.rsms.DTO.AreaMstDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.AsonDateProductwiseSubscriptionDTO;
import com.ridsys.rsms.DTO.BillDTO;
import com.ridsys.rsms.DTO.BlockReportDTO;
import com.ridsys.rsms.DTO.BulkServiceDTO;
import com.ridsys.rsms.DTO.ChannelAgeingDTO;
import com.ridsys.rsms.DTO.ChannelComboDTO;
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
import com.ridsys.rsms.DTO.DepairDTO;
import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.DTO.LcoChangeDTO;
import com.ridsys.rsms.DTO.MailHistoryReportDTO;
import com.ridsys.rsms.DTO.MessageHistoryReporDTO;
import com.ridsys.rsms.DTO.MonthwiseLcoActivationCountDTO;
import com.ridsys.rsms.DTO.OfflinePaymentSublcoDTO;
import com.ridsys.rsms.DTO.OnlinePaymentDTO;
import com.ridsys.rsms.DTO.OpDashboardCancelSubDTO;
import com.ridsys.rsms.DTO.OpDashboardProductWiseDTO;
import com.ridsys.rsms.DTO.OpDashboardRetailerDTO;
import com.ridsys.rsms.DTO.OperatorDashboardActiveDTO;
import com.ridsys.rsms.DTO.OperatorDashboardBoxDTO;
import com.ridsys.rsms.DTO.OperatorDashboardRechargeDTO;
import com.ridsys.rsms.DTO.OperatorDashboardTotalDTO;
import com.ridsys.rsms.DTO.OverallReportDTO;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.PackagesDTO;
import com.ridsys.rsms.DTO.PairedBoxReportDTO;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.RechargeLogHistoryDTO;
import com.ridsys.rsms.DTO.ScrollHistoryReportDTO;
import com.ridsys.rsms.DTO.SmartcardAllocationDTO;
import com.ridsys.rsms.DTO.SmartcardPackageDTO;
import com.ridsys.rsms.DTO.StreetDTO;
import com.ridsys.rsms.DTO.SubBillDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;
import com.ridsys.rsms.DTO.SubscriberBillDTO;
import com.ridsys.rsms.DTO.SubscriberCurrentPackDTO;
import com.ridsys.rsms.DTO.SubscriberDetails;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.DTO.SubscriberRechargeLogDTO;
import com.ridsys.rsms.DTO.SuspendReportDTO;
import com.ridsys.rsms.DTO.TotalReportDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.NetworkSmartcard;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.OperatorInvoice;
import com.ridsys.rsms.models.OverallBroadcasterReport;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardStatus;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.responce.MessageResponse;

import io.jsonwebtoken.io.IOException;

@Service
public class PdfFileGeneratorPackageMod {

	private final ComboPacakgeUpdateHistoryRepository combopackupdatehisRepository;
	private final SubscriberMstRepository subscribermstRepository;
	private final PackageMasterRepository packagemasterRepository;
	private final RechargeLogRepository rechargelogRepository;
	private final CommonClass common;
	NumberFormat formatter = new DecimalFormat("##.##");

	public PdfFileGeneratorPackageMod(ComboPacakgeUpdateHistoryRepository combopackupdatehisRepository,
			SubscriberMstRepository subscribermstRepository, PackageMasterRepository packagemasterRepository,
			RechargeLogRepository rechargelogRepository, CommonClass common)

	{
		this.combopackupdatehisRepository = combopackupdatehisRepository;
		this.subscribermstRepository = subscribermstRepository;
		this.packagemasterRepository = packagemasterRepository;
		this.rechargelogRepository = rechargelogRepository;
		this.common = common;
	}

	public void packageModificationPdfReport(MsoMaster msoobj, String ip, String fromdate, String todate, int type,
			List<PackageModificationDTO> list, HttpServletResponse response) {
		try {

			System.out.println("packagemodificationreportstart*********************");

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			String htitle = type == 1 ? "PACKAGE MODIFICATION REPORT" : "ADD-ON PACKAGE MODIFICATION REPORT";
			ph.add(htitle);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);

			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);

			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();

			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();

			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);

			address.add(g);
			Font af = new Font();

			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
//        System.out.println("dddddddddddd1");
			af.setSize(10f);
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
//        System.out.println("dddddddddddd1");
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//        pdf.add(table2);

			PdfPTable table = new PdfPTable(3);

			table.setHorizontalAlignment(Element.ALIGN_CENTER);

			table.setWidthPercentage(80);
//        System.out.println("dddddddddddd1");
			Font font14 = new Font();
			font14.setSize(9.5f);
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);

			pdf.add(p4);

			Font f = new Font();

			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);

			String title = type == 1 ? "Package Modification Report" : "Addon Package Modification Report";
			Paragraph pa1 = new Paragraph(new Phrase(title, af));

			pa1.setAlignment(Element.ALIGN_CENTER);

			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 2, 1, 2, 1, 1, 1, 1, 1 });

			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Package Name ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Packageid ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("old channel list ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("new channel list ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Adedd ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Removed ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Updated date ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Count ", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);
			int i = 1;

			for (PackageModificationDTO sa : list) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table3.addCell(getCell(sa.getPackagenamecur(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(String.valueOf(sa.getOrderid()), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(sa.getChannelnamepre(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(sa.getChanenlnamecur(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(sa.getAddedchannels(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(sa.getRemovedchannels(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(sa.getCreateddate(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(String.valueOf(sa.getCount()), PdfPCell.ALIGN_LEFT));
				i++;
			}
			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in packagemodificationpdf report:" + e.getMessage());
		}

	}

	public void channelModificationPdfReport(MsoMaster msoobj, String ip, String fromdate, String todate,
			List<ChannelModificationDTO> list, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("CHANNEL UPDATE HISTORY");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
//            System.out.println("dddddddddddd1");
			af.setSize(10f);
			address.add(g);
			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d1("Fromdate ", fromdate, "Todate ", todate));
			table2.addCell(cell);
			table2.addCell(cell);
//            System.out.println("dddddddddddd1");
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//            pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
//            System.out.println("dddddddddddd1");
			Font font14 = new Font();
			font14.setColor(Color.decode("#009999"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("CHANNEL UPDATE HISTORY LOG", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, .5f, .5f, .5f, .5f, .5f, .5f, 1 });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));

			table3.addCell(getCell1("CHANNEL NAME PRE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CHANNEL NAME NEW", PdfPCell.ALIGN_CENTER));

			table3.addCell(getCell1("BROADCASTERNAME PRE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BROADCASTERNAME NEW", PdfPCell.ALIGN_CENTER));

			table3.addCell(getCell1("SERVICE ID PRE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SERVICE ID NEW", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("OLD PRODUCT ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("NEW PRODUCT ID", PdfPCell.ALIGN_CENTER));

			table3.addCell(getCell1("MRP PRE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("MRP NEW", PdfPCell.ALIGN_CENTER));

			table3.addCell(getCell1("LOG DATE", PdfPCell.ALIGN_CENTER));

			table3.setHeaderRows(1);

			int i = 1;
			System.out.println("size:" + list.size());
			for (ChannelModificationDTO ac : list) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table3.addCell(getCell(ac.getChannelnamepre(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getChannelnamecur().toUpperCase(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(String.valueOf(ac.getBroadcasternamepre()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getBroadcasternamecur()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getServiceidpre()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getServiceidcur()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getOldproductid()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getNewproductid()), PdfPCell.ALIGN_RIGHT, i));

				table3.addCell(getCell(String.valueOf(ac.getAmountpre()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(String.valueOf(ac.getAmountcur()), PdfPCell.ALIGN_RIGHT, i));
				table3.addCell(getCell(ac.getCreateddate(), PdfPCell.ALIGN_LEFT, i));
				i++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in channel modificationpdf report:" + e.getMessage());
		}
	}

	public void getComboModificationPdfReport(MsoMaster msoobj, String ip, List<ComboPackageModificationDTO> list,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("COMBO PACKAGE REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();
			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));// 0098B0
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			List<AddonPackageDTO> combopacklist2 = new ArrayList<>();
			List<ChannelComboDTO> combopacklist3 = new ArrayList<>();
			System.out.println("Size :  " + list.size());
			for (ComboPackageModificationDTO cp : list) {
				combopacklist2 = combopackupdatehisRepository.getAddonpackageByPackageidProductype(cp.getPackageid(),
						cp.getProducttype());

				combopacklist3 = combopackupdatehisRepository.getChannelsByPackageidProducttype(cp.getPackageid(),
						cp.getProducttype());

				if (!combopacklist2.isEmpty() || !combopacklist3.isEmpty()) {
					PdfPTable table1 = new PdfPTable(new float[] { .5f, 1f, .5f, 2f });
					table1.setWidthPercentage(100);
					table1.setSpacingBefore(20);

//	                    System.out.println("Package Name : " + cp.getPackage_name());
//	                    System.out.println("ADDON SIZE:" + combopacklist2.size() + "     ALACARTE SIZE:" + combopacklist3.size());
					table1.addCell(designCell4(
							cp.getPackagename() + " (" + (cp.getProducttype() == 1 ? "BASE" : "ADDON") + ")", 4, 1,
							PdfPCell.BOX));

					if (!combopacklist2.isEmpty()) {

						table1.addCell(designCell4("ADD ON PACKAGE", 4, 1, PdfPCell.BOX));

						table1.addCell(getCell1("S.No", PdfPCell.ALIGN_CENTER));
						table1.addCell(getCell1("Addon Name", PdfPCell.ALIGN_CENTER));
						table1.addCell(getCell1("Rate", PdfPCell.ALIGN_CENTER));
						table1.addCell(getCell1("Channels", PdfPCell.ALIGN_CENTER));
						int i = 1;

						for (AddonPackageDTO ac : combopacklist2) {
							table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
							table1.addCell(getCell(ac.getAddonpackagename(), PdfPCell.ALIGN_LEFT, i));
							table1.addCell(getCell(String.valueOf(ac.getAddonpackagerate()), PdfPCell.ALIGN_RIGHT, i));
							table1.addCell(getCell(ac.getAddonchannelname(), PdfPCell.ALIGN_LEFT, i));
							i++;

						}

					}
					pdf.add(table1);
				}

				if (!combopacklist3.isEmpty()) {
					PdfPTable table12 = new PdfPTable(new float[] { .5f, .7f, 1.5f, .7f });
					table12.setWidthPercentage(100);
					table12.setSpacingAfter(5);

					table12.addCell(designCell4("ALACARTE", 4, 1, PdfPCell.BOX));
					table12.addCell(getCell1("S.No", PdfPCell.ALIGN_CENTER));
					table12.addCell(getCell1("Channel ID", PdfPCell.ALIGN_CENTER));
					table12.addCell(getCell1("Channel Name", PdfPCell.ALIGN_CENTER));
					table12.addCell(getCell1("Rate", PdfPCell.ALIGN_CENTER));
					int j = 1;

					for (ChannelComboDTO ac : combopacklist3) {
						table12.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER, j));
						table12.addCell(getCell(String.valueOf(ac.getChannelid()), PdfPCell.ALIGN_CENTER, j));
						table12.addCell(getCell(String.valueOf(ac.getChannelname()), PdfPCell.ALIGN_LEFT, j));
						table12.addCell(getCell(String.valueOf(ac.getInramt()), PdfPCell.ALIGN_RIGHT, j));
						j++;
					}
					pdf.add(table12);

				}

			}

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in combo modification report pdf:" + e.getMessage());
		}

	}

	public void getProductwiseHistoricalPackAddonAndAlacarteReport(MsoMaster msoobj, String ip, String fromdate,
			String todate, int package_type, List<SubscriberPackHistoryDTO> list, HttpServletResponse response) {
		try {

			System.out.println("list size:" + list.size());
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("SUBSCRIPTION HISTORY REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
//	            System.out.println("dddddddddddd1");
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
//	            System.out.println("dddddddddddd1");
			af.setSize(10f);
			address.add(g);
			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("Fromdate ", fromdate, "Todate ", todate));
			table2.addCell(cell);
			table2.addCell(cell);
//	            System.out.println("dddddddddddd1");
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#009999"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			PdfPTable table1 = new PdfPTable(10);
			float[] columnWidths = { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 };

			table1.setWidths(columnWidths);

			table1.setWidthPercentage(100);

			String type = "";
			if (package_type == 1) {
				type = "BASE";
			} else if (package_type == 2) {
				type = "ADDON";
			} else if (package_type == 3) {
				type = "ALACARTE";
			} else {
				type = "BASE/ADDON/ALACARTE";
			}

			Paragraph pa = new Paragraph(new Phrase("HISTORICAL " + type + " REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			if (list.size() > 0) {
				table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));

				table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("PRODUCT ID", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("PRODUCT NAME", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("LOG DATE", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("ACTIVATION DATE", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("EXPIRY DATE", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("ACTIVITY", PdfCell.ALIGN_CENTER));
				table1.addCell(getCell1("STATUS", PdfCell.ALIGN_CENTER));
				table1.setHeaderRows(1);

				int i = 1;
				for (SubscriberPackHistoryDTO ac : list) {
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(String.valueOf(ac.getOrderid()), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getPackagename(), PdfCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getLogdate(), PdfCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getLogdate(), PdfCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getExpirydate(), PdfCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getActivity(), PdfCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getStatus(), PdfCell.ALIGN_LEFT));
					i++;
				}
			}
			pdf.add(table1);

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getHistoricalPackageAddonAlacarteModificationReportpdf" + e.getMessage());
		}
	}

	public void getWeeklyActiveOrDeactiveSubscriptionReport(MsoMaster msoobj, String ip, String todate,
			List<WeeklySubscriptionDTO> list, boolean type, String heading, HttpServletResponse response) {
		try {

			System.out.println("list size:" + list.size());
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add(heading);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");

			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();
			table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(todate)));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setSize(8.5f);
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading, af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, .9f, 1, 1.3f, 1.2f, .9f, .9f, 1, .9f, 1, 1 });
			table1.setWidthPercentage(100);
			table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Sub ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Cas", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Type", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Package", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("ProductID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription Start Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription End Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;

			for (WeeklySubscriptionDTO ac : list) {
				table1.addCell(pdl.getCellA(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getCasname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getType(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
				i++;

			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getWeeklyActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
	}

	public void asOnDateBaseActiveOrDeactiveSubscriptionReport(MsoMaster msoobj, String date,
			List<AsonDateActiveOrDeactiveSubscriptionDTO> list, boolean type, String operatorname, int opid,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			String heading = "";
			if (type == true) {
				heading = "As On Date Active Subscription History";
			} else {
				heading = "As On Date Deactive Subscription History";
			}

			ph.add(heading.toUpperCase());
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();

			PdfPTable table1;
			if (opid != 0) {
				table1 = new PdfPTable(new float[] { .5f, .5f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d1(" Date", Dateformat.dmy(date), " Operator ID",
						operatorname + " (" + opid + ")"));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
			} else {
				table1 = new PdfPTable(new float[] { .5f, .5f, 1.2f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Op_ID", PdfPCell.ALIGN_CENTER));
			}
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			table1.addCell(pdl.getCell1A("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Package", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription Start Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription End Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			System.out.println(" list size:" + list.size());

			for (AsonDateActiveOrDeactiveSubscriptionDTO ac : list) {
				table1.addCell(pdl.getCellA(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
				if (opid == 0) {
					table1.addCell(pdl.getCellA(String.valueOf(ac.getOperatorid()), PdfPCell.ALIGN_LEFT));
				}
				table1.addCell(pdl.getCellA(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getOrderid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
				i++;
//	                System.out.println("Count :" + i);
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in asOnDateBaseActiveOrDeactiveBaseSubscriptionReport" + e.getMessage());
		}

	}

	public void asOnDateAddonActiveOrDeactiveSubscriptionReport(MsoMaster msoobj, String date,
			List<AddonPackageSubscriptionDTO> list, boolean type, String operatorname, int opid,
			HttpServletResponse response) {

		try {

			System.out.println("startaddonpdfreport***************");
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			String heading = (type) ? "As On Date Addon Active Subscription History"
					: "As On Date Addon Deactive Subscription History";

			ph.add(heading.toUpperCase());
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();

			PdfPTable table1;
			if (opid != 0) {
				table1 = new PdfPTable(new float[] { .5f, .5f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d1(" Date", Dateformat.dmy(date), " Operator ID",
						operatorname + " (" + opid + ")"));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
			} else {
				table1 = new PdfPTable(new float[] { .5f, .5f, 1.2f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Op_Name", PdfPCell.ALIGN_CENTER));
			}

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			table1.addCell(pdl.getCell1A("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Package", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription Start Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription End Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			System.out.println(" list size:" + list.size());

			if (list.size() > 0) {
				for (AddonPackageSubscriptionDTO ac : list) {
					table1.addCell(pdl.getCellA(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(pdl.getCellA(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
					if (opid == 0) {
						table1.addCell(pdl.getCellA(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
					}
					table1.addCell(pdl.getCellA(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table1.addCell(pdl.getCellA(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(pdl.getCellA(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(pdl.getCellA(ac.getProductname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(pdl.getCellA(String.valueOf(ac.getOrderid()), PdfPCell.ALIGN_CENTER));
					table1.addCell(pdl.getCellA(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
					table1.addCell(pdl.getCellA(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					i++;
//	                System.out.println("Count :" + i);
				}
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in asOnDateAddonActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
	}

	public void asOnDateAlacarteActiveOrDeactiveSubscriptionReport(MsoMaster msoobj, String date,
			List<AlacarteSubscriptionDTO> list, boolean type, HttpServletResponse response) {

		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			String heading = "";
			if (type == true) {
				heading = "As On Date Ala-carte Active Subscription History";
			} else {
				heading = "As On Date Ala-carte Deactive Subscription History";
			}

			ph.add(heading.toUpperCase());
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();

			table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.5f, 1.5f, .7f, 1.5f, 1, 1.5f, 1.5f });
			table1.setWidthPercentage(100);
			table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Cas Product Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Activation Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Expiry Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;

			for (AlacarteSubscriptionDTO ac : list) {
				table1.addCell(pdl.getCellA(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getProductid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
				i++;
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in asOnDateAlacarteActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
	}

	public void asOnDateAllProductActiveOrDeactiveSubscriptionReport(MsoMaster msoobj, String date,
			List<AsonDateProductwiseSubscriptionDTO> allproductlist, boolean type, int opid, String operatorname,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			String heading = "";
			if (type == true) {
				heading = "As On Date Active Subscription History";
			} else {
				heading = "As On Date Deactive Subscription History";
			}

			ph.add(heading.toUpperCase());
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			writer.setPageEvent(new PdfWatermark());
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();

			PdfPTable table1;
			if (opid != 0) {
				table1 = new PdfPTable(new float[] { .5f, .5f, 1, 1.2f, 0.8f, 0.5f, 0.8f, 0.5f, 0.8f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d1(" Date", Dateformat.dmy(date), " Operator ID",
						operatorname + " (" + opid + ")"));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
			} else {
				table1 = new PdfPTable(
						new float[] { .5f, .5f, 1, 1.2f, 1.2f, 0.8f, 0.5f, 0.8f, 0.5f, 0.8f, 0.8f, 0.8f });
				table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
				table1.setWidthPercentage(100);
				table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCell1A("Op_Name", PdfPCell.ALIGN_CENTER));
			}
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			table1.addCell(pdl.getCell1A("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("CAS", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Package", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Product Type", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription Start Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(pdl.getCell1A("Subscription End Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			System.out.println(" list size:" + allproductlist.size());
			for (AsonDateProductwiseSubscriptionDTO ac : allproductlist) {
				table1.addCell(pdl.getCellA(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
				if (opid == 0) {
					table1.addCell(pdl.getCellA(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
				}
				table1.addCell(pdl.getCellA(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getCasname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(pdl.getCellA(ac.getType(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(pdl.getCellA(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
				i++;
//				System.out.println("Count :" + i);
			}

			pdf.add(table1);
			pdf.close();
		} catch (Exception e) {
			System.out.println("Exception in asOnDateAllProductActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}

	}

	public void getDashboardPdfReport(int type, MsoMaster msoobj, String ip, String f1, boolean isreception, int count,
			HttpServletResponse response) {
		try {
			String h = String.valueOf(count);
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);

			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add(f1);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);

			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font af = new Font();
			System.out.println("test5");
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(p_obj.getCell6d(f1, h));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(p_obj.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(),
					msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			System.out.println("test7");
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"_____________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();

			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(f1, af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			switch (type) {
			case 1:// active

				List<DashboardDTO> activelist = new ArrayList<>();
				activelist = isreception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
						: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);// active
				PdfPTable table1 = new PdfPTable(
						new float[] { .8f, 1, 1.25f, 1.25f, 2.5f, 1.8f, 1, 1.8f, 1, 1.45f, 1 });
				table1.setWidthPercentage(100);
				table1.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));

				table1.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("PRODUCT NAME", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("ACTIVATION DATE", PdfPCell.ALIGN_CENTER));
				table1.addCell(p_obj.getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

				table1.setHeaderRows(1);

				int i = 1;

				for (DashboardDTO ac : activelist) {
					table1.addCell(p_obj.getCell(String.valueOf(i), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(String.valueOf(ac.getOperatorname()), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(String.valueOf(ac.getCustomername()), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(String.valueOf(ac.getPackageid()), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table1.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));

					i++;

				}
				pdf.add(table1);
				break;

			case 2:// deactive
				List<DashboardDTO> deactivelist = new ArrayList<>();
				deactivelist = isreception ? subscribermstRepository.getDashboardReceptionActiveOrDeactiveReport(type)
						: subscribermstRepository.getDashboardAllActiveOrDeactiveReport(type);// deactive
				PdfPTable table_2 = new PdfPTable(
						new float[] { .8f, 1, 1.25f, 1.25f, 2.5f, 1.8f, 1, 1.8f, 1, 1.45f, 1.45f });
				table_2.setWidthPercentage(100);
				table_2.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("PRODUCT NAME", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("ACTIVATION DATE", PdfPCell.ALIGN_CENTER));
				table_2.addCell(p_obj.getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

				table_2.setHeaderRows(1);

				int j = 1;
				for (DashboardDTO ac : deactivelist) {
					table_2.addCell(p_obj.getCell(String.valueOf(j), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(String.valueOf(ac.getOperatorname()), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(String.valueOf(ac.getCustomername()), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(String.valueOf(ac.getPackageid()), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table_2.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));

					j++;

				}
				pdf.add(table_2);
				break;

			case 3:// new
				List<DashboardNewDTO> newlist = new ArrayList<>();
				newlist = isreception ? subscribermstRepository.getDashboardReceptionNewReport()
						: subscribermstRepository.getDashboardAllNewReport();// new box

				PdfPTable table_3 = new PdfPTable(new float[] { .8f, 1, 1.25f, 1.25f, 2.5f, 1.8f, 1, 1.8f });
				table_3.setWidthPercentage(100);
				table_3.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));

				table_3.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table_3.addCell(p_obj.getCell1("CREATION DATE", PdfPCell.ALIGN_CENTER));

				table_3.setHeaderRows(1);

				int l = 1;

				for (DashboardNewDTO ac : newlist) {
					table_3.addCell(p_obj.getCell(String.valueOf(l), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(String.valueOf(ac.getOperatorname()), PdfPCell.ALIGN_LEFT));

					table_3.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(String.valueOf(ac.getCasname()), PdfPCell.ALIGN_CENTER));
					table_3.addCell(p_obj.getCell(ac.getCreateddate(), PdfPCell.ALIGN_CENTER));
					l++;

				}
				pdf.add(table_3);
				break;

			case 4:// active subcription report

				List<DashboardNotExpiryDTO> activesublist = new ArrayList<>();
				activesublist = isreception ? subscribermstRepository.getDashboardReceptionNotExpiryReport()
						: subscribermstRepository.getDashboardAllNotExpiryReport();

				PdfPTable table8 = new PdfPTable(
						new float[] { .5f, .7f, 2.2f, 2.2f, 2.2f, 1.4f, 1.25f, .7f, .8f, 1.25f, 1.25f, 1.25f });
				table8.setWidthPercentage(100);
				table8.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("PRODUCT NAME", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("CAS NAME", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("CREATED DATE", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("ACTIVATION DATE", PdfPCell.ALIGN_CENTER));
				table8.addCell(p_obj.getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

				table8.setHeaderRows(1);

				int q = 1;

				for (DashboardNotExpiryDTO ac : activesublist) {
					table8.addCell(p_obj.getCell(String.valueOf(q), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(String.valueOf(ac.getProductname()), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getUpdateddate(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table8.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));

					q++;

				}
				pdf.add(table8);
				break;

			case 5:// expiry subscription
				List<DashboardNotExpiryDTO> expirylist = new ArrayList<>();
				expirylist = isreception ? subscribermstRepository.getDashboardReceptionExpiryReport()
						: subscribermstRepository.getDashboardAllExpiryReport();

				PdfPTable table9 = new PdfPTable(
						new float[] { .5f, .7f, 2.2f, 2.2f, 2.2f, 1.4f, 1.25f, .7f, .8f, 1.25f, 1.25f, 1.25F });
				table9.setWidthPercentage(100);
				table9.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));

				table9.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("PRODUCT NAME", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("CAS NAME", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("CREATED DATE", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("ACTIVATION DATE", PdfPCell.ALIGN_CENTER));
				table9.addCell(p_obj.getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
				table9.setHeaderRows(1);

				int r = 1;
				for (DashboardNotExpiryDTO ac : expirylist) {
					table9.addCell(p_obj.getCell(String.valueOf(r), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(String.valueOf(ac.getProductname()), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getUpdateddate(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table9.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					r++;

				}
				pdf.add(table9);
				break;

			case 6:// block

				List<DashboardBlockDTO> blocklist = new ArrayList<>();
				blocklist = isreception ? subscribermstRepository.getDashboardReceptionBlockReport()
						: subscribermstRepository.getDashboardReceptionBlockReport();
				PdfPTable table10 = new PdfPTable(
						new float[] { .5f, 0.7f, 1.25f, 1.25f, 1.4f, 2.4f, 1.6f, 1, 1.3f, 1.25f, 1.3f, 1.25f });
				table10.setWidthPercentage(100);
				table10.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("SUB ID", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));

				table10.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("MOBILE NO", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("CAS NAME", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("BLOCKED DATE", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("PACKAGE ", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("SUBSCRIPTION ACTIVATION DATE ", PdfPCell.ALIGN_CENTER));
				table10.addCell(p_obj.getCell1("SUBSCRIPTION END DATE", PdfPCell.ALIGN_CENTER));

				table10.setHeaderRows(1);
				int s = 1;

				for (DashboardBlockDTO ac : blocklist) {

					table10.addCell(p_obj.getCell(String.valueOf(s), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getBlockeddate(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table10.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));

					s++;

				}
				pdf.add(table10);
				break;

			case 7:
				List<DashboardPackageDTO> baselist = new ArrayList<>();
				baselist = isreception ? packagemasterRepository.getDashboardReceptionBaseReport()
						: packagemasterRepository.getDashboardAllBaseReport();
				// base package

				PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
				table4.setWidthPercentage(100);
				table4.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table4.addCell(p_obj.getCell1("PACKAGE ID", PdfPCell.ALIGN_CENTER));
				table4.addCell(p_obj.getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
				table4.addCell(p_obj.getCell1("PACKAGE RATE", PdfPCell.ALIGN_CENTER));
				table4.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table4.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));

				table4.setHeaderRows(1);

				int m = 1;

				for (DashboardPackageDTO ac : baselist) {
					table4.addCell(p_obj.getCell(String.valueOf(m), PdfPCell.ALIGN_CENTER));
					table4.addCell(p_obj.getCell(String.valueOf(ac.getPackageid()), PdfPCell.ALIGN_CENTER));
					table4.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_CENTER));
					table4.addCell(p_obj.getCell(String.valueOf(ac.getRate()), PdfPCell.ALIGN_CENTER));
					table4.addCell(p_obj.getCell(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_CENTER));
					table4.addCell(p_obj.getCell(String.valueOf(ac.getCasname()), PdfPCell.ALIGN_CENTER));

					m++;

				}
				pdf.add(table4);
				break;

			case 8:
				List<DashboardPackageDTO> addonlist = new ArrayList<>();
				addonlist = isreception ? packagemasterRepository.getDashboardReceptionAddonReport()
						: packagemasterRepository.getDashboardAllAddonReport();

				PdfPTable table5 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1.25f });
				table5.setWidthPercentage(100);

				table5.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table5.addCell(p_obj.getCell1("PACKAGE ID", PdfPCell.ALIGN_CENTER));
				table5.addCell(p_obj.getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
				table5.addCell(p_obj.getCell1("PACKAGE RATE", PdfPCell.ALIGN_CENTER));
				table5.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table5.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));

				table5.setHeaderRows(1);

				int n = 1;

				for (DashboardPackageDTO ac : addonlist) {
					table5.addCell(p_obj.getCell(String.valueOf(n), PdfPCell.ALIGN_CENTER));
					table5.addCell(p_obj.getCell(String.valueOf(ac.getPackageid()), PdfPCell.ALIGN_CENTER));
					table5.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_CENTER));
					table5.addCell(p_obj.getCell(String.valueOf(ac.getRate()), PdfPCell.ALIGN_CENTER));
					table5.addCell(p_obj.getCell(String.valueOf(ac.getCasproductid()), PdfPCell.ALIGN_CENTER));
					table5.addCell(p_obj.getCell(String.valueOf(ac.getCasname()), PdfPCell.ALIGN_CENTER));
					n++;

				}
				pdf.add(table5);
				break;
			case 9:
				List<DashboardChannelDTO> channellist = new ArrayList<>();
				channellist = packagemasterRepository.getDashboardPayChannelReport();// pay channels

				PdfPTable table6 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1.25f });
				table6.setWidthPercentage(100);
				table6.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table6.addCell(p_obj.getCell1("CHANNEL NAME", PdfPCell.ALIGN_CENTER));
				table6.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
				table6.addCell(p_obj.getCell1("SERVICE ID", PdfPCell.ALIGN_CENTER));
				table6.addCell(p_obj.getCell1("CHANNEL RATE", PdfPCell.ALIGN_CENTER));
				table6.addCell(p_obj.getCell1("CREATED DATE", PdfPCell.ALIGN_CENTER));

				table6.setHeaderRows(1);

				int o = 1;

				for (DashboardChannelDTO ac : channellist) {
					table6.addCell(p_obj.getCell(String.valueOf(o), PdfPCell.ALIGN_CENTER));
					table6.addCell(p_obj.getCell(ac.getChannelname(), PdfPCell.ALIGN_CENTER));
					table6.addCell(p_obj.getCell(String.valueOf(ac.getProductid()), PdfPCell.ALIGN_CENTER));
					table6.addCell(p_obj.getCell(String.valueOf(ac.getServiceid()), PdfPCell.ALIGN_CENTER));
					table6.addCell(p_obj.getCell(String.valueOf(ac.getRate()), PdfPCell.ALIGN_CENTER));
					table6.addCell(p_obj.getCell(ac.getCreateddate(), PdfPCell.ALIGN_CENTER));
					o++;

				}
				pdf.add(table6);
				break;

			case 10:
				List<DashboardChannelDTO> ftalist = new ArrayList<>();
				ftalist = packagemasterRepository.getDashboardFTAChannelReport();// fta report
				if (ftalist.size() > 0) {

					PdfPTable table7 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1.25f });
					table7.setWidthPercentage(100);
					table7.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
					table7.addCell(p_obj.getCell1("CHANNEL NAME", PdfPCell.ALIGN_CENTER));
					table7.addCell(p_obj.getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
					table7.addCell(p_obj.getCell1("SERVICE ID", PdfPCell.ALIGN_CENTER));
					table7.addCell(p_obj.getCell1("CHANNEL RATE", PdfPCell.ALIGN_CENTER));
					table7.addCell(p_obj.getCell1("CREATED DATE", PdfPCell.ALIGN_CENTER));

					table7.setHeaderRows(1);

					int p = 1;
					for (DashboardChannelDTO ac : ftalist) {
						table7.addCell(p_obj.getCell(String.valueOf(p), PdfPCell.ALIGN_CENTER));
						table7.addCell(p_obj.getCell(ac.getChannelname(), PdfPCell.ALIGN_CENTER));
						table7.addCell(p_obj.getCell(String.valueOf(ac.getProductid()), PdfPCell.ALIGN_CENTER));
						table7.addCell(p_obj.getCell(String.valueOf(ac.getServiceid()), PdfPCell.ALIGN_CENTER));
						table7.addCell(p_obj.getCell(String.valueOf(ac.getRate()), PdfPCell.ALIGN_CENTER));
						table7.addCell(p_obj.getCell(ac.getCreateddate(), PdfPCell.ALIGN_CENTER));

						p++;
					}
					pdf.add(table7);
				} else {
					showMessage();
				}
				break;

			case 11:// mso hand box
				List<DashboardMsoDTO> msolist = new ArrayList<>();
				msolist = isreception ? subscribermstRepository.getDashboardReceptionMsoBoxReport()
						: subscribermstRepository.getDashboardAllMsoBoxReport();

				PdfPTable table11 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1, 1.25f });
				table11.setWidthPercentage(100);
				table11.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("CORTAN BOX", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("BOXID", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("CARTON BOX", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("ISALLOCATED", PdfPCell.ALIGN_CENTER));
				table11.addCell(p_obj.getCell1("STATUS", PdfPCell.ALIGN_CENTER));
				table11.setHeaderRows(1);

				int ms = 1;

				for (DashboardMsoDTO ac : msolist) {
					table11.addCell(p_obj.getCell(String.valueOf(ms), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(ac.getCottonboxdisplay(), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(String.valueOf(ac.getSmartcard()), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(String.valueOf(ac.getBoxid()), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(String.valueOf(ac.getCottonbox()), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(String.valueOf(ac.isIsallocated()), PdfPCell.ALIGN_CENTER));
					table11.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_CENTER));
					ms++;

				}
				pdf.add(table11);
				break;

			case 12:// box in lco hand
				List<DashboardLcoBoxDTO> lcolist = new ArrayList<>();
				lcolist = isreception ? subscribermstRepository.getDashboardReceptionLcoBoxReport()
						: subscribermstRepository.getDashboardAllLcoBoxReport();

				PdfPTable table12 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1, 1.25f, 1 });
				table12.setWidthPercentage(100);
				table12.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("CORTAN BOX", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("BOXID", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("ISALLOCATED", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("STATUS", PdfPCell.ALIGN_CENTER));
				table12.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
				table12.setHeaderRows(1);

				int lc = 1;

				for (DashboardLcoBoxDTO ac : lcolist) {
					table12.addCell(p_obj.getCell(String.valueOf(lc), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(ac.getCottonboxdisplay(), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(String.valueOf(ac.getSmartcard()), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(String.valueOf(ac.getBoxid()), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(String.valueOf(ac.isIsallocated()), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_CENTER));
					table12.addCell(p_obj.getCell(ac.getOperatorname(), PdfPCell.ALIGN_CENTER));
					lc++;

				}
				pdf.add(table12);
				break;

			case 13:// box in customer end

				List<DashboardCustomerBoxDTO> cuslist = new ArrayList<>();
				cuslist = isreception ? subscribermstRepository.getDashboardReceptionCustomerBoxReport()
						: subscribermstRepository.getDashboardAllCustomerBoxReport();

				PdfPTable table13 = new PdfPTable(new float[] { .5f, 1.25f, 1.25f, 1, 1, 1, 1.25f, 1, 1 });
				table13.setWidthPercentage(100);
				table13.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("BOXID", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("ISALLOCATED", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("STATUS", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
				table13.addCell(p_obj.getCell1("SUBSCRIBER MOBILE NO", PdfPCell.ALIGN_CENTER));
				table13.setHeaderRows(1);

				int cc = 1;

				for (DashboardCustomerBoxDTO ac : cuslist) {
					table13.addCell(p_obj.getCell(String.valueOf(cc), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(String.valueOf(ac.getSmartcard()), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(String.valueOf(ac.getBoxid()), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(String.valueOf(ac.isIsallocated()), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(ac.getOperatorname(), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_CENTER));
					table13.addCell(p_obj.getCell(String.valueOf(ac.getMobilno()), PdfPCell.ALIGN_CENTER));
					cc++;

				}
				pdf.add(table13);
				break;

			}

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getDashboardPdfReport" + e.getMessage());
		}

	}

	private PdfPTable generateTable(List<?> valuelist, String[] headers, Class<?> dtoClass, int type,
			boolean isoperator) {
		PdfPTable table = new PdfPTable(headers.length);
		PdfAlignment p_obj = new PdfAlignment();
		table.setWidthPercentage(100);

		// Add headers
		for (String header : headers) {
			table.addCell(p_obj.getCell1(header, PdfPCell.ALIGN_CENTER));
		}

		table.setHeaderRows(1);

		// Add data rows
		int i = 0;
		int lastEntry = valuelist.size() - 1;
		if (valuelist.size() > 0) {
			for (Object dto : valuelist) {
//				int listsize = valuelist.size();
				if (dto instanceof OperatorDashboardTotalDTO) {// total

					OperatorDashboardTotalDTO ac = (OperatorDashboardTotalDTO) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getAreaname(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT));
					if (type == 1) {
						table.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
						table.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					}
					table.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT));

				}
//					else if (dto instanceof OperatorDashboardTotalDTO) {// new
//					OperatorDashboardTotalDTO ac = (OperatorDashboardTotalDTO) dto;
//
//					table.addCell(p_obj.getCell(String.valueOf(i), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getAreaname(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT));
//				}

				else if (dto instanceof OperatorDashboardActiveDTO) {
					OperatorDashboardActiveDTO ac = (OperatorDashboardActiveDTO) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getActivationdate(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT));

				}

//				else if (dto instanceof OperatorDashboardActiveDTO) {// active expiry
//					OperatorDashboardActiveDTO ac = (OperatorDashboardActiveDTO) dto;
//
//					table.addCell(p_obj.getCell(String.valueOf(i), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getProductname(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
//					table.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT));
//				}
				else if (dto instanceof SmartcardAllocation) {
					SmartcardAllocation ac = (SmartcardAllocation) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(String.valueOf(ac.getModel()), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getChipid(), PdfPCell.ALIGN_LEFT));
				} else if (dto instanceof OperatorDashboardBoxDTO) {// box in hand
					OperatorDashboardBoxDTO ac = (OperatorDashboardBoxDTO) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getAllocationdate(), PdfPCell.ALIGN_LEFT));
				}

				else if (dto instanceof OperatorDashboardRechargeDTO) {// recharge

					OperatorDashboardRechargeDTO ac = (OperatorDashboardRechargeDTO) dto;

//					OperatorDashboardRechargeDTO ac = (OperatorDashboardRechargeDTO) valuelist.get(i);

					System.out.println("ivalue:" + i);
					table.addCell(p_obj.records(String.valueOf(i + 1), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.records(String.valueOf(ac.getOperatorid()), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.records(ac.getOperatorname(), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.records(String.valueOf(ac.getMobileno()), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.records(ac.getRemarks(), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.records(ac.getTransactiondate(), 1, 1, PdfCell.BOX, i));
					table.addCell(p_obj.rightAlign(String.valueOf(ac.getTotal()), 1, 1, PdfCell.BOX, i));
					System.out.println("valuelistsize:********" + valuelist.size());
					System.out.println("lastentry:********" + lastEntry);
					if (valuelist != null && !valuelist.isEmpty()) {
						if (i == lastEntry) {
							System.out.println("value**************:" + i);
//					  table.addCell(p_obj.rightAlign("", 7, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign("RECHAGRE", 6, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign(String.valueOf(valuelist.get(valuelist.size() - 1).getrecharge()), 1, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign("(-) DETECTION", 6, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign(String.valueOf(valuelist.get(valuelist.size() - 1).getdetection()), 1, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign("TOTAL AMOUNT", 6, 1, PdfCell.NO_BORDER, 1));
//		              table.addCell(p_obj.rightAlign(String.valueOf(valuelist.get(valuelist.size() - 1).getTotal()), 1, 1, PdfCell.NO_BORDER, 0));

							table.addCell(p_obj.rightAlign("", 7, 1, PdfCell.NO_BORDER, 1));
							table.addCell(p_obj.rightAlign("RECHAGRE", 6, 1, PdfCell.NO_BORDER, 1));
							table.addCell(
									p_obj.rightAlign(String.valueOf(ac.getRecharge()), 1, 1, PdfCell.NO_BORDER, 1));
							table.addCell(p_obj.rightAlign("(-) DETECTION", 6, 1, PdfCell.NO_BORDER, 1));
							table.addCell(
									p_obj.rightAlign(String.valueOf(ac.getDetection()), 1, 1, PdfCell.NO_BORDER, 1));
							table.addCell(p_obj.rightAlign("TOTAL AMOUNT", 6, 1, PdfCell.NO_BORDER, 1));
							table.addCell(
									p_obj.rightAlign(String.valueOf(ac.getTotalamount()), 1, 1, PdfCell.NO_BORDER, 0));

						}

					}

				} else if (dto instanceof OpDashboardRetailerDTO) {

					OpDashboardRetailerDTO ac = (OpDashboardRetailerDTO) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_CENTER, i));
					table.addCell(p_obj.getCell(ac.getRetailername().toUpperCase(), PdfPCell.ALIGN_LEFT, i));
					table.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT, i));
					table.addCell(p_obj.getCell(ac.getAreaname(), PdfPCell.ALIGN_LEFT, i));
					table.addCell(p_obj.getCell(ac.getUsername(), PdfPCell.ALIGN_LEFT, i));
					table.addCell(p_obj.getCell(String.valueOf(ac.getBalance()), PdfPCell.ALIGN_RIGHT, i));
					table.addCell(p_obj.getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT, i));
				} else if (dto instanceof OpDashboardCancelSubDTO) {
					OpDashboardCancelSubDTO ac = (OpDashboardCancelSubDTO) dto;

					table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_CENTER));
					table.addCell(p_obj.getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(String.valueOf(ac.getReferenceid()), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getProductname().toUpperCase(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					table.addCell(p_obj.getCell(String.valueOf(ac.getDays()), PdfPCell.ALIGN_CENTER));
					table.addCell(p_obj.getCell(String.valueOf(ac.getLcoamount()), PdfPCell.ALIGN_LEFT));
				}

				i++;
			}

		} else {
			table.addCell(new PdfPCell(new Phrase("No data available")));
		}

		return table;

	}

	public void getOperatorDashboardPdfReport(int type, MsoMaster msoobj, String ip, String f1, boolean isreception,
			int count, List<?> valuelist, String operatorname, int operatorid, boolean isoperator,
			HttpServletResponse response) {
		try {
			System.out.println("ip:" + ip);
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);

			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add(f1);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font af = new Font();
			System.out.println("test5");
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(p_obj.getCell6d("Lco Name", operatorname));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(p_obj.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(),
					msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			System.out.println("test7");
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();

			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(f1.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			switch (type) {
			case 1:// total connection
			case 4:// new card
				String[] headers1;
				if (type == 1) {
					headers1 = new String[] { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Area Name",
							"Mobile No", "Smartcard", "Box ID", "Carton Box", "Activation Date", "Expiry Date",
							"Package Status" };
				} else {
					headers1 = new String[] { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Area Name",
							"Mobile No", "Smartcard", "Box ID", "Carton Box", "Status" };
				}
				PdfPTable table1 = generateTable(valuelist, headers1, OperatorDashboardTotalDTO.class, type,
						isoperator);
				pdf.add(table1);

				break;

//			case 4:// new card
//
//				String[] headerss = { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Area Name", "Mobile No",
//						"Smartcard", "Box ID", " Status" };
//				PdfPTable table11 = generateTable(valuelist, headerss, OperatorDashboardTotalDTO.class);
//				pdf.add(table11);
//
//				break;

//			case 2:// not expiry
//
//				String[] headersnotexp = { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Mobile No",
//						"Smartcard", "Box ID", "Package Name", "Activation Date", "Expiry Date", "Status" };
//				PdfPTable table_2nexp = generateTable(valuelist, headersnotexp, OperatorDashboardActiveDTO.class);
//				pdf.add(table_2nexp);
//
//				break;
			case 2:// not expiry
			case 3:// expiry
			case 5:// block

				String[] headers2 = { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Mobile No", "Smartcard",
						"Box ID", "Carton Box", "Package Name", "Activation Date", "Expiry Date", "Status" };
				PdfPTable table_2 = generateTable(valuelist, headers2, OperatorDashboardActiveDTO.class, type,
						isoperator);
				pdf.add(table_2);

				break;

			case 6:// box in hand
			case 7:// total box

				String[] headers3 = null;
				if (isoperator) {
					headers3 = new String[] { "S.No", "Smartcard", "Box ID", "Carton Box", "Model", "Chip Id" };
				} else {
					headers3 = new String[] { "S.No", "Smartcard", "Box ID", "Carton Box", "CAS", "Allocation Date" };
				}
				PdfPTable table_3 = generateTable(valuelist, headers3, OperatorDashboardBoxDTO.class, type, isoperator);
				pdf.add(table_3);
				break;
			case 8:// recharge

				String[] headers4 = { "S.No", "LCO ID", "LCO NAME", "MOBILE", "TYPE", "TRANSACTION DATE", "AMOUNT" };
				PdfPTable table_4 = generateTable(valuelist, headers4, OperatorDashboardRechargeDTO.class, type,
						isoperator);
				pdf.add(table_4);
				break;

			case 9:// retailer report
				String[] headers5 = { "S.No", "RETAILER NAME", "MOBILE", "AREA", "RETAILER USERNAME", "BALANCE",
						"STATUS" };
				PdfPTable table_5 = generateTable(valuelist, headers5, OpDashboardRetailerDTO.class, type, isoperator);
				pdf.add(table_5);
				break;
			case 10:// cancel subscription

				String[] headers6 = { "S.No", "SUBSCRIBER", "SMARTCARD", "PACKAGE NAME", "CANCEL DATE", "NO.OF DAYS",
						"REFUND AMOUNT" };
				PdfPTable table_6 = generateTable(valuelist, headers6, OpDashboardCancelSubDTO.class, type, isoperator);
				pdf.add(table_6);
				break;

			case 11:// productwise

				System.out.println("productwise pdf start*************");
				List<SubscriberCurrentPackDTO> subscriber_content = new ArrayList<>();
				List<OpDashboardProductWiseDTO> base_package_count = subscribermstRepository
						.getBaseProductwiseSubscriberByOperatorid(operatorid);

				List<OpDashboardProductWiseDTO> addon_package_count = subscribermstRepository
						.getAddonProductwiseSubscriberByOperatorid(operatorid);

				List<OpDashboardProductWiseDTO> alacarte_count = subscribermstRepository
						.getAlacarteProductwiseSubscriberByOperatorid(operatorid);
				for (OpDashboardProductWiseDTO sc : base_package_count) {

					subscriber_content = subscribermstRepository.getCurrentPackByOpidPackid(operatorid,
							sc.getPackageid());

					PdfPTable table_11 = new PdfPTable(new float[] { .5f, 1.4f, 1.2f, 1.4f, 1.1f, 1f });
					table_11.setWidthPercentage(100);
					table_11.addCell(designCell4("PACKAGE :" + sc.getProductname() + "  COST : " + sc.getRate()
							+ "   SUBSCRIBER COUNT : " + subscriber_content.size(), 6, 1, PdfPCell.BOX));
					table_11.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
					table_11.addCell(p_obj.getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
					table_11.addCell(p_obj.getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
					table_11.addCell(p_obj.getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
					table_11.addCell(p_obj.getCell1("Box ID", PdfPCell.ALIGN_CENTER));
					table_11.addCell(p_obj.getCell1("Expiry Date", PdfPCell.ALIGN_CENTER));
					table_11.setHeaderRows(2);
					int r = 1;

					for (SubscriberCurrentPackDTO ac : subscriber_content) {
						table_11.addCell(p_obj.getCell(String.valueOf(r), PdfPCell.ALIGN_CENTER, r));
						table_11.addCell(p_obj.getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT, r));
						table_11.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT, r));

						String smart = ac.getSmartcard().substring(0, 4) + "-"
								+ ac.getSmartcard().substring(4, ac.getSmartcard().length());
						String box = ac.getBoxid().substring(0, 4) + "-"
								+ ac.getBoxid().substring(4, ac.getBoxid().length());
						table_11.addCell(p_obj.getCell(smart.toUpperCase(), PdfPCell.ALIGN_LEFT, r));
						table_11.addCell(p_obj.getCell(box, PdfPCell.ALIGN_LEFT, r));
						table_11.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, r));

						r++;
					}

					pdf.add(Chunk.NEWLINE);
					pdf.add(table_11);
				}

				Paragraph pa1 = new Paragraph(new Phrase("ADD ON PACKAGE ", af));
				pa1.setAlignment(Element.ALIGN_CENTER);
				pdf.add(pa1);
				pdf.add(Chunk.NEWLINE);

				for (OpDashboardProductWiseDTO sc : addon_package_count) {

					List<SubscriberCurrentPackDTO> subscriber_content1 = subscribermstRepository
							.getCurrentAddonPackByOpidPackid(operatorid, sc.getPackageid());

					PdfPTable table_12 = new PdfPTable(new float[] { .5f, 1.4f, 1.2f, 1.4f, 1.1f, 1f });
					table_12.setWidthPercentage(100);
					table_12.addCell(designCell4("ADD ON :" + sc.getProductname() + "  COST : " + sc.getRate()
							+ "   SUBSCRIBER COUNT : " + subscriber_content1.size(), 6, 1, PdfPCell.BOX));
					table_12.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
					table_12.addCell(p_obj.getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
					table_12.addCell(p_obj.getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
					table_12.addCell(p_obj.getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
					table_12.addCell(p_obj.getCell1("Box ID", PdfPCell.ALIGN_CENTER));
					table_12.addCell(p_obj.getCell1("Expiry Date", PdfPCell.ALIGN_CENTER));
					table_12.setHeaderRows(2);
					int t = 1;

					for (SubscriberCurrentPackDTO ac : subscriber_content1) {
						table_12.addCell(p_obj.getCell(String.valueOf(t), PdfPCell.ALIGN_CENTER, t));
						table_12.addCell(p_obj.getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT, t));

						String smart = ac.getSmartcard().substring(0, 4) + "-"
								+ ac.getSmartcard().substring(4, ac.getSmartcard().length());
						String box = ac.getBoxid().substring(0, 4) + "-"
								+ ac.getBoxid().substring(4, ac.getBoxid().length());

						table_12.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT, t));
						table_12.addCell(p_obj.getCell(smart.toUpperCase(), PdfPCell.ALIGN_LEFT, t));
						table_12.addCell(p_obj.getCell(box, PdfPCell.ALIGN_LEFT, t));
						table_12.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, t));

						t++;
					}

					pdf.add(Chunk.NEWLINE);
					pdf.add(table_12);
				}

				Paragraph pa2 = new Paragraph(new Phrase("ALACARTE  ", af));
				pa2.setAlignment(Element.ALIGN_CENTER);
				pdf.add(pa2);
				pdf.add(Chunk.NEWLINE);
				for (OpDashboardProductWiseDTO sc : alacarte_count) {

					List<SubscriberCurrentPackDTO> subscriber_content2 = subscribermstRepository
							.getCurrentAlacartePackByOpidPackid(operatorid, sc.getPackageid());

					PdfPTable table_13 = new PdfPTable(new float[] { .5f, 1.4f, 1.2f, 1.4f, 1.1f, 1f });
					table_13.setWidthPercentage(100);
					table_13.addCell(designCell4("PACKAGE NAME :" + sc.getProductname() + "  COST : " + sc.getRate()
							+ "   SUBSCRIBER COUNT : " + subscriber_content2.size(), 6, 1, PdfPCell.BOX));
					table_13.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
					table_13.addCell(p_obj.getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
					table_13.addCell(p_obj.getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
					table_13.addCell(p_obj.getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
					table_13.addCell(p_obj.getCell1("Box ID", PdfPCell.ALIGN_CENTER));
					table_13.addCell(p_obj.getCell1("Expiry Date", PdfPCell.ALIGN_CENTER));
					table_13.setHeaderRows(2);
					int r2 = 1;

					for (SubscriberCurrentPackDTO ac : subscriber_content2) {
						table_13.addCell(p_obj.getCell(String.valueOf(r2), PdfPCell.ALIGN_CENTER, r2));
						table_13.addCell(p_obj.getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT, r2));
						table_13.addCell(p_obj.getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT, r2));
						String smart = ac.getSmartcard().substring(0, 4) + "-"
								+ ac.getSmartcard().substring(4, ac.getSmartcard().length());
						String box = ac.getBoxid().substring(0, 4) + "-"
								+ ac.getBoxid().substring(4, ac.getBoxid().length());

						table_13.addCell(p_obj.getCell(smart.toUpperCase(), PdfPCell.ALIGN_LEFT, r2));
						table_13.addCell(p_obj.getCell(box, PdfPCell.ALIGN_LEFT, r2));
						table_13.addCell(p_obj.getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, r2));

						r2++;
					}

					pdf.add(Chunk.NEWLINE);
					pdf.add(table_13);

				}
				break;

			case 12:// areawise report
				List<AreaMstDTO> Arealist = common.getArealistByOpid(operatorid);
				PdfPTable table_1 = new PdfPTable(new float[] { .5f, 1, 1.25f, 1.25f, 1 });
				table_1.setWidthPercentage(100);
				table_1.addCell(p_obj.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
				table_1.addCell(p_obj.getCell1("Street Name", PdfPCell.ALIGN_CENTER));
				table_1.addCell(p_obj.getCell1("Active Count", PdfPCell.ALIGN_CENTER));
				table_1.addCell(p_obj.getCell1("Deactive Count", PdfPCell.ALIGN_CENTER));
				table_1.addCell(p_obj.getCell1("Total Count", PdfPCell.ALIGN_CENTER));
				table_1.setHeaderRows(1);
				int r1 = 0;
				System.out.println("area list size:" + Arealist.size());

				for (AreaMstDTO s : Arealist) {

					int allcount = common.getTotalCountByAreadOpid(operatorid, s.getId());

					if (allcount != 0) {
//                           String area_name = s.getName();
						table_1.addCell(getCell12A(s.getName().toUpperCase(), PdfPCell.ALIGN_CENTER));

						int a = 1;

						for (StreetDTO ac : common.getStreetListByOpidAreaid(operatorid, s.getId())) {
							table_1.addCell(p_obj.getCell(String.valueOf(a), PdfPCell.ALIGN_CENTER));
							table_1.addCell(p_obj.getCell(ac.getName(), PdfPCell.ALIGN_CENTER));
							table_1.addCell(p_obj.getCell(String.valueOf(common
									.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(), 1)),
									PdfPCell.ALIGN_CENTER));
							table_1.addCell(p_obj.getCell(String.valueOf(common
									.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(), 2)),
									PdfPCell.ALIGN_CENTER));
							table_1.addCell(p_obj.getCell(String.valueOf(common
									.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(), 1)
									+ common.getActiveOrDeactiveCountByOpidAreaStreet(operatorid, s.getId(), ac.getId(),
											2)),
									PdfPCell.ALIGN_CENTER));
							a++;
						}
						System.out.println("asdsdad");

						int all_active_count = common.getTotalActiveOrDeactiveCountByAreadOpid(operatorid, s.getId(),
								1);// 1 for active

						int all_deactive_count = common.getTotalActiveOrDeactiveCountByAreadOpid(operatorid, s.getId(),
								2);// 2 for deactive
						table_1.addCell(getCell12B("Areawise Total Count", PdfPCell.ALIGN_LEFT));
						table_1.addCell(p_obj.getCell(String.valueOf(all_active_count), PdfPCell.ALIGN_CENTER));
						table_1.addCell(p_obj.getCell(String.valueOf(all_deactive_count), PdfPCell.ALIGN_CENTER));
						table_1.addCell(p_obj.getCell(String.valueOf(allcount), PdfPCell.ALIGN_CENTER));

					}
					r1++;
				}
				pdf.add(table_1);
				break;

			}
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getOperatorDashboardPdfReport" + e.getMessage());
		}
	}

	public void getAllServiceHistoryReportPdf(MsoMaster msoobj, List<AllServiceDTO> servicelist, String fromdate,
			String todate, String smartcard, HttpServletResponse response) {
		try {

			String from_date = Dateformat.dmy(fromdate);
			String to_date = Dateformat.dmy(todate);

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("ALL SERVICE REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");

			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();

			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add("Smartcard" + smartcard);
			address.add("From Date" + from_date);
			address.add("To Date" + to_date);
			address.add(g);
			address.add(msoobj.getMsoEmail());
			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			if ((smartcard == null || smartcard.equals("null")) && fromdate != null && todate != null) {
				table2.addCell(getCell6d2("From Date ", from_date, "To Date", to_date));
			}
//	            if (smartcard != null && fromdate == null && todate == null) {
//	                table2.addCell(getCell6d1("SmartCard", smartcard));
//	            }
			if (smartcard != null && !smartcard.equals("null") && fromdate != null && todate != null) {
				table2.addCell(getCell6d("SmartCard", smartcard, "From Date ", from_date, "To Date", to_date));
			}

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("ALL SERVICE REPORT ", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.5f, 1, 1, 1 });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Log Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Action", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Remarks", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			for (AllServiceDTO ac : servicelist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getLogdate(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getActivity(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getRemarks(), PdfPCell.ALIGN_CENTER));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getAllServiceHistoryReportPdf" + e.getMessage());
		}

	}

	public void getTotalSmartcardReportPdf(MsoMaster msoobj, String ip, List<TotalReportDTO> totallist,
			HttpServletResponse response) {
		try {

			System.out.println("ip:" + ip);
			Document pdf = new Document(PageSize.A4.rotate());
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("TOTAL SMARTCARD REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoArea(), msoobj.getMsoStreet(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(16);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("TOTAL SMARTCARD REPORT ", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { 1, 1.5f, 1, 1.5f, 1.5f, 1.5f, 1.5f, 1.7f, 1.3f, 1.5f, 1.3f,
					1, 1.3f, 1.3f, 1.3f, 1.3f, 1.2f, 1.5f, 1.5f,1.5f });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS Form ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Install Address", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Email", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Landline No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Chip ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Status", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Created Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("User Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Password", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lock Status", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Packagename", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Operator Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Cas Name", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
//	            save();
			int i = 1;
			for (TotalReportDTO ac : totallist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(ac.getCasformid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getInstalladdress(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getEmail(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getLandline(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getChipid(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getStatus(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getCreateddate(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getUsername(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getPassword(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getLockstatus(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getProductname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getOperatorname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getCasname(), PdfPCell.ALIGN_CENTER));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getTotalSmartcardReportPdf" + e.getMessage());
		}
	}

	public void getPairedSmartcardReportPdf(MsoMaster msoobj, List<PairedBoxReportDTO> pairlist,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("PAIRED BOX AND SMARTCARD REPORT ");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("PAIRED BOX AND SMARTCARD REPORT - (" + pairlist.size() + ")", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, .8f, 1, 1.25f, 1.25f, 1, 1 });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Installed Date", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);

			int i = 1;
			for (PairedBoxReportDTO ac : pairlist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getCreateddate(), PdfPCell.ALIGN_LEFT));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getPairedSmartcardReportPdf" + e.getMessage());
		}
	}

	public void getBlockSmartcardReportPdf(MsoMaster msoobj, String ip, List<BlockReportDTO> blocklist,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("BLOCKEDLIST REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("BLOCKED LIST REPORT - (" + blocklist.size() + ")\n", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, .5f, 1, 1, 1, 1 });
			table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));

			table1.addCell(getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SUBSCRIBER ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("MOBILE NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("BLOCKED DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SUBSCRIPTION END DATE", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			table1.setWidthPercentage(100);
			int i = 1;
			for (BlockReportDTO sa : blocklist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(sa.getCustomername().toUpperCase()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getSubid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getMobileno()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getSmartcard()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getBoxid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getCasname().toUpperCase(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getBlockeddate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getProductname().toUpperCase()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getExpirydate()), PdfPCell.ALIGN_LEFT));
				i++;
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getBlockSmartcardReportPdf" + e.getMessage());
		}
	}

	public void getHistoryReportPdf(MsoMaster msoobj, String ip, List<?> historylist, String fromdate, String todate,
			int type, String heading, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(heading);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add("From Date" + fromdate);
			address.add("To Date" + todate);
			address.add(g);
			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", Dateformat.dmy(fromdate), "To Date", Dateformat.dmy(todate)));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(heading, af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			System.out.println("list size:" + historylist.size());

			switch (type) {

			case 1:// scroll history

				String[] headers1 = { "S.N0", "Intend ID", "Intend To", "Message", "Font Color", "Background Color",
						"Font Size", "Position", "Repeat For", "Created Date" };
				PdfPTable table1 = generateTable1(historylist, headers1, ScrollHistoryReportDTO.class);
				pdf.add(table1);
				break;

			case 2:// mail history

				String[] headers2 = { "S.N0", "Intend ID", "Intend To", "Title", "Sender", "Message", "Sent Date",
						"Expiry Date", "CAS" };
				PdfPTable table_2 = generateTable1(historylist, headers2, MailHistoryReportDTO.class);
				pdf.add(table_2);
				break;

			case 3:// finger print history

				String[] headers3 = { "S.N0", "ID", "Message", "Position", "Font Color", "Background Color",
						"Font Size", "Date" };
				PdfPTable table_3 = generateTable1(historylist, headers3, FingerprintHistoryReportDTO.class);
				pdf.add(table_3);
				break;

			case 4:// message history
				String[] headers4 = { "S.N0", "intend ID", "Intend To", "Message", "Font Color", "Background Color",
						"Repeat For", "CAS", "Send Date" };
				PdfPTable table_4 = generateTable1(historylist, headers4, FingerprintHistoryReportDTO.class);
				pdf.add(table_4);
				break;

			}
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getHistoryReportPdf" + e.getMessage());
		}

	}

	private PdfPTable generateTable1(List<?> valuelist, String[] headers, Class<?> dtoClass) {
		PdfPTable table1 = new PdfPTable(headers.length);
		PdfAlignment p_obj = new PdfAlignment();
		table1.setWidthPercentage(100);

		// Add headers
		for (String header : headers) {
			table1.addCell(p_obj.getCell1(header, PdfPCell.ALIGN_CENTER));
		}

		table1.setHeaderRows(1);

		// Add data rows
		int i = 1;
		if (valuelist.size() > 0) {
			for (Object dto : valuelist) {

				if (dto instanceof ScrollHistoryReportDTO) {

					ScrollHistoryReportDTO ac = (ScrollHistoryReportDTO) dto;

					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getIntendid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getIntendto(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getScrollmessage().toUpperCase(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getScrollcolordisplay(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getScrollbgcolordisplay(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getFontsize(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getScrollposition(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getRepeatfor(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getCreateddate(), PdfPCell.ALIGN_CENTER));

				} else if (dto instanceof MailHistoryReportDTO) {

					MailHistoryReportDTO ac = (MailHistoryReportDTO) dto;
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getIntendid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getIntendto(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getMailtitle(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getSender(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getMessage(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getSentdate(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));

				} else if (dto instanceof FingerprintHistoryReportDTO) {
					FingerprintHistoryReportDTO ac = (FingerprintHistoryReportDTO) dto;

					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getIntendid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getMessage(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getPosition(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getFontcolordisplay(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getBgcolordisplay(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getFontsize(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getDate(), PdfPCell.ALIGN_LEFT));
				} else if (dto instanceof MessageHistoryReporDTO) {

					MessageHistoryReporDTO ac = (MessageHistoryReporDTO) dto;
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getIntendid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getIntendto(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getMessagecontent(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getFontcolordisplay(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getBgcolordisplay(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getRepeatfor(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getSentdate(), PdfPCell.ALIGN_LEFT));

				}
				i++;
			}

		} else {
			table1.addCell(new PdfPCell(new Phrase("No data available")));
		}

		return table1;

	}

	public void getNetworkCountReportPdf(MsoMaster msoobj, String ip, String date, SmartcardStatus ss,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(" NETWORK SMARTCARD REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);

			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("NETWORK SMARTCARD REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(2);

			table1.setWidthPercentage(50);
			table1.addCell(getCell1("Total Count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getAcount() + ss.getDcount()), PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Active count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getAcount()), PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Deactive Count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getDcount()), PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Active Subscription Count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getNotexpirycount()), PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Deactive Subscription Count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getExpirycount()), PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Block Count", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell(String.valueOf(ss.getBlockcount()), PdfPCell.ALIGN_CENTER));
			pdf.add(table1);
			pdf.close();

		} catch (Exception e)

		{
			System.out.println("Exception in getNetworkCountReportPdf" + e.getMessage());
		}
	}

	public void getNetworkCountOperatorwiseReportPdf(MsoMaster msoobj, String ip, String date, NetworkSmartcard ns,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			PdfAlignment pdl = new PdfAlignment();
			table2.addCell(pdl.getCell6d("DATE ", Dateformat.dmy(date)));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			Paragraph pa = new Paragraph(new Phrase("AS ON DATE OPERATOR WISE SMARTCARD STATUS COUNT REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 2, 1.2f, 1.2f, 1, 1, 0.8f });
			table1.setWidthPercentage(100);

			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Operator Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Active STBs", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Deactice STBs", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Active Subsriptions", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Deactive Subsriptions", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Block", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;

			for (SmartcardStatus ac : ns.getSmartcardstatus()) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getAcount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getDcount()).toUpperCase(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getNotexpirycount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getExpirycount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getBlockcount()), PdfPCell.ALIGN_LEFT));
				i++;
			}
			table1.addCell(getCell("", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell("TOTAL", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.valueOf(ns.getTacount()), PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.valueOf(ns.getTdcount()).toUpperCase(), PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.valueOf(ns.getTnotexpirycount()), PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.valueOf(ns.getTexpirycount()), PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.valueOf(ns.getTblockcount()), PdfPCell.ALIGN_LEFT));
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getNetworkCountOperatorwiseReportPdf" + e.getMessage());
		}

	}

	public void getNetworkStatusCountReportPdf(MsoMaster msoobj, String ip, String date,
			List<SmartcardAllocationDTO> active, List<SmartcardAllocationDTO> deactive, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(" NETWORK SMARTCARD REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("Network Smartcard Status Count Report", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { 1, 1 });
			//

			table1.setWidthPercentage(100);
			table1.addCell(getCell12("Count as " + date, PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell12("Count of VC/STB ", PdfPCell.ALIGN_CENTER));
			table1.addCell(designCell4("ACTIVE COUNT", 2, 1, PdfPCell.BOX));

			int i = 1;
			for (SmartcardAllocationDTO p : active) {

				table1.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(p.getTotalcount()), PdfPCell.ALIGN_LEFT));
				i++;
			}

			int j = 1;
			table1.addCell(designCell4("DEACTIVE COUNT", 2, 1, PdfPCell.BOX));
			for (SmartcardAllocationDTO p : deactive) {

				table1.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(p.getTotalcount()), PdfPCell.ALIGN_LEFT));
				j++;
			}

			pdf.add(table1);

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getNetworkStatusCountReportPdf" + e.getMessage());
		}

	}

	public void getAsonDateSuspendReportPdf(MsoMaster msoobj, String ip, String date, String todate,
			List<SuspendReportDTO> suspendlist, HttpServletResponse response) {
		try {

			System.out.println("todate:" + todate);

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("DATE WISE SMARTCARD SUSPEND REPORT ");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add("Date " + date);
			address.add("To Date" + todate);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			if (todate != null && !todate.equals("")) {
				table2.addCell(getCell6d("From Date", Dateformat.dmy(date), "To Date", Dateformat.dmy(todate)));
			} else {
				table2.addCell(getCell6d("Date", Dateformat.dmy(date)));
			}

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("DATE WISE SMARTCARD SUSPEND REPORT ", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .8f, 1.5f, 1, 1.5f, 1, 1, 1.5f, 1.5f });
			table1.setWidthPercentage(100);
			// table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("S.No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Cas", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Package", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscription End Date", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			for (SuspendReportDTO ss : suspendlist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(ss.getCustomername()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ss.getMobileno()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ss.getSmartcard()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ss.getBoxid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ss.getCasname().toUpperCase(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ss.getProductname()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ss.getCreateddate()), PdfPCell.ALIGN_LEFT));
				i++;
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getAsonDateSuspendReportPdf" + e.getMessage());
		}
	}

	public void getPrintBillPdf(MsoMaster msoobj, String ip, BillDTO rlo, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/logo.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);

			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(10);

			Font af = new Font();
			af.setColor(Color.BLACK);
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			int i = 1;
			DecimalFormat df2 = new DecimalFormat(".##");

			NumberToWord numtoword = new NumberToWord();
			int type = 2;
			int j = 1;

			Paragraph p1 = new Paragraph(new Phrase(msoobj.getMsoName(), af));
			p1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(p1);
			Paragraph p2 = new Paragraph(new Phrase(msoobj.getMsoStreet() + "," + msoobj.getMsoArea() + ","
					+ msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()), af));
			p2.setAlignment(Element.ALIGN_CENTER);
			pdf.add(p2);
			Paragraph p3 = new Paragraph(new Phrase(
					"GST NO : " + msoobj.getGstNo().toUpperCase() + " PAN NO : " + msoobj.getPanNo().toUpperCase(),
					af));
			p3.setAlignment(Element.ALIGN_CENTER);
			pdf.add(p3);
			Font font14 = new Font();
			font14.setColor(Color.BLACK);
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table2 = new PdfPTable(6);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);

			Font f = new Font();
			f.setColor(Color.BLACK);
			Paragraph paa = new Paragraph(new Phrase("BILL RECEIPT ", af));
			paa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(paa);
			pdf.add(Chunk.NEWLINE);

			table2.setWidthPercentage(100);
			table2.addCell(getCell1bC(" BILL NO", PdfPCell.ALIGN_LEFT));
			table2.addCell(getCell1b2C(" " + String.valueOf(rlo.getBillno()), PdfPCell.ALIGN_LEFT));

//	            table2.addCell(cell);
			table2.addCell(getCell1bC(" BILL DATE", PdfPCell.ALIGN_LEFT));
			table2.addCell(getCell1b(" " + rlo.getTransactiondate(), PdfPCell.ALIGN_LEFT));
			table2.addCell(getCell1bC(" LCO ID", PdfPCell.ALIGN_LEFT));
			table2.addCell(getCell1b2C(" " + String.valueOf(rlo.getOperatorid()), PdfPCell.ALIGN_LEFT));
			table2.addCell(getCell1bC(" LCO NAME ", PdfPCell.ALIGN_LEFT));
			table2.addCell(getCellb(
					" " + rlo.getNameheader() + "." + rlo.getOperatorname() + " - " + "(" + rlo.getAddress() + ")",
					PdfPCell.ALIGN_LEFT));
			table2.addCell(cell);

			pdf.add(table2);
			pdf.add(Chunk.NEWLINE);

//	            String.format("%.2f", 
			double rcamount = rlo.getLcoamount().doubleValue();

			PdfPTable table1 = new PdfPTable(new float[] { 1, .5f });
			table1.setWidthPercentage(100);

			table1.addCell(getCell1bA("Description", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell1bA("Amount", PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCell1b2("Subscription Charges", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell1b2(String.format("%.2f", rcamount * .82), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCell1b2("CGST(9%)", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell1b2(String.format("%.2f", rcamount * .09), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCell1b2("SGST(9%)", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell1b2(String.format("%.2f", rcamount * .09), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCell1b2("TOTAL", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell1b2(String.format("%.2f", rcamount), PdfPCell.ALIGN_RIGHT));
//	            table1.addCell(getCell1b2("Previous Balance", PdfPCell.ALIGN_LEFT));
//	            table1.addCell(getCell1b2(String.format("%.2f", rlo.getOld_balance()), PdfPCell.ALIGN_RIGHT));
//	            table1.addCell(getCell1b2("Paid Amount", PdfPCell.ALIGN_LEFT));
//	            table1.addCell(getCell1b2(String.format("%.2f", rcamount), PdfPCell.ALIGN_RIGHT));
//	            table1.addCell(getCell1b2("Current Balance", PdfPCell.ALIGN_LEFT));
//	            table1.addCell(getCell1b2(String.format("%.2f", rlo.getCurrent_balance()), PdfPCell.ALIGN_RIGHT));

			pdf.add(table1);
			pdf.add(Chunk.NEWLINE);
			int total_in_num = (int) Math.round(rcamount);
			Paragraph pa0 = new Paragraph(
					new Phrase("Rupees... " + numtoword.convertNumberToWords(total_in_num) + " Only") + "", af);
			pa0.setAlignment(Element.ALIGN_RIGHT);
			pdf.add(pa0);
			Font af1 = new Font();
			af1.setColor(Color.black);
//	            af1.setStyle(Font.BOLD);
			af1.setSize(12f);
			Paragraph pa6 = new Paragraph(new Phrase("Terms & Conditions :\n", af1));
			pdf.add(pa6);
			af1.setSize(11f);
			Paragraph pa1 = new Paragraph(
					new Phrase("1 . We accepted payment only in the form of demand draft pay order cheque .\n"
							+ "2 . Please check your billing address and mobile number before you are leaving cash counter. \n"
							+ "3 . This is computer generated invoice hence not required any signature.\n", af1));
			pa1.setAlignment(Element.ALIGN_LEFT);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			pdf.add(Chunk.NEWLINE);
			pdf.add(Chunk.NEWLINE);
			Paragraph ph2 = new Paragraph(new Phrase(msoobj.getMsoName().toUpperCase(), af1));
			ph2.setAlignment(Element.ALIGN_RIGHT);
			pdf.add(ph2);
			pdf.add(Chunk.NEWLINE);
			Paragraph ph3 = new Paragraph(new Phrase("Authorised Signatory", af1));
			ph3.setAlignment(Element.ALIGN_RIGHT);

			pdf.add(ph3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getPrintBillPdf" + e.getMessage());
		}

	}

	public PdfPCell getCellb(String text, int alignment) {
		Font f = new Font();
		f.setSize(10f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setColspan(4);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCellbb(String text, int alignment) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setLeading(1f, 1.5f);
		cell.setColspan(1);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell1b(String text, int align) {
		Font f = new Font();
		f.setSize(10f);
		f.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setColspan(3);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell1bb(String text, int align) {
		Font f = new Font();
		f.setSize(8f);
		f.setColor(Color.BLACK);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(1);
		cell.setLeading(1f, 1.5f);
		cell.setBackgroundColor(Color.WHITE);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell1b2C(String text, int align) {
		Font f = new Font();
		f.setSize(10f);
		f.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setColspan(1);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell1bC(String text, int align) {
		Font f = new Font();
		f.setSize(10f);
		f.setColor(Color.BLACK);
		f.setStyle(Font.BOLD);

		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		cell.setPaddingRight(2f);
		cell.setPaddingLeft(2f);

		return cell;
	}

	public PdfPCell getCell1b2(String text, int align) {
		Font f = new Font();
		f.setSize(10f);
		f.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setColspan(1);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.NO_BORDER);
		return cell;
	}

	public PdfPCell getCell1bA(String text, int align) {
		Font f = new Font();
		f.setSize(10f);
		f.setColor(Color.BLACK);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(1);
		cell.setColspan(1);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.NO_BORDER);
		return cell;
	}

	public PdfPCell getCell6d(String d1, String da1) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_CENTER));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	public PdfPCell getCell12(String text, int align) {
		Font f = new Font();
		f.setSize(9f);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#EA5C86"));
		cell.setHorizontalAlignment(align);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public ResponseEntity<?> showMessage() {
		System.out.println("==== break;");
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
	}

	private PdfPCell getCell6d2(String d1, String da1, String d2, String da2) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(4);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	private PdfPCell getCell6d(String s1, String s2, String d1, String da1, String d2, String da2) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(4);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(s1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(s2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	private PdfPCell getCell6d1(String d1, String da1) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	public static PdfPCell designCell4(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.black);
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public static PdfPCell getcell11d(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		ff.setStyle(Font.BOLD);
		ff.setColor(Color.decode("#29388e"));
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(4);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.NO_BORDER);
		return cell;
	}

	public static PdfPCell getCell(String text, int alignment) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getCell8d(String t1, String t2, String t3, String t4, String t5, String t6, String t7) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(125);
		tt.addCell(getcell11d(t1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t3, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t4, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t5, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t6, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t7, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(4);
		// cell.setPaddingLeft(50);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	private PdfPCell getCell6d1(String d1, String da1, String d2, String da2) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(4);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));

		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_CENTER));

		tt.addCell(getcell10d(d2, PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell7d(da2, PdfPCell.ALIGN_CENTER));
		cell.addElement(tt);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setColspan(2);
		cell.setPadding(4);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	private static PdfPCell getCell6d(String d1, String da1, String d2, String da2) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(4);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	public PdfPCell getCell(String text, int alignment, int i) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(9);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		if (i % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#E7F2FF"));
		}
		return cell;
	}

	public static PdfPCell getCell1(String text, int align) {
		Font f = new Font();
		f.setSize(9f);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(5);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getcell7d(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getcell9d(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(4);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.NO_BORDER);
		return cell;
	}

	public static PdfPCell getcell10d(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		ff.setColor(Color.white);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		return cell;
	}

	public void overallBroadcasterReport(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, HttpServletResponse response)
			throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("OVER ALL PRODUCT REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));

			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("BASE PACKAGE WISE REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:

				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			List<OverallReportDTO> basePackageList = reportDTO.get("basePackageList");
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");

			pdf.add(Chunk.NEWLINE);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE ID ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));

			switch (selectdate) {
			case 1:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 2:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 3:

				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 4:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 28th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			default:
				break;
			}
			table1.addCell(getCell1("Month & Year", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);

			int i = 1;

			for (OverallReportDTO p : basePackageList) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_LEFT));

				table1.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));
				System.out.println("Package Id:" + p.getCasproductid() + "castype:" + p.getCastype() + "productname:"
						+ p.getProductname() + "avg:" + p.getAvg() + "casname:" + p.getCasname());
				System.out.println("week1:" + p.getW1() + "w2:" + p.getW2() + "w3:" + p.getW3() + "week4:" + p.getW4());
				switch (selectdate) {
				case 1:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW1() / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf((p.getW1() + p.getW2()) / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:

					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(
							getCell(String.valueOf((p.getW1() + p.getW2() + p.getW3()) / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf((p.getW1() + p.getW2() + p.getW3() + p.getW4()) / 4),
							PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}

				String display_month = p.getMonthyear();
				table1.addCell(
						getCell(String.valueOf(display_month.toUpperCase() + "-" + year), PdfPCell.ALIGN_CENTER));
				i++;
			}
			pdf.add(table1);
			Paragraph pa1 = new Paragraph(new Phrase("ADDONPACKAGE WISE REPORT", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:

				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("PACKAGE ID ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("PACKAGE NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table3.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 2:
				table3.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 3:

				table3.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 4:
				table3.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("AS on 28th", PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			default:
				break;
			}
			table3.addCell(getCell1("Month & Year", PdfPCell.ALIGN_RIGHT));
			table3.setHeaderRows(1);

			int j = 1;
			System.out.println("addonlist:" + addonList.size());

			if (addonList.size() > 0) {
				for (OverallReportDTO p : addonList) {
					String display_month = p.getMonthyear();
					System.out.println("addonlist:" + p.getCasproductid());
					table3.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table3.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));
					String casname = p.getCasname();
					table3.addCell(getCell(String.valueOf(p.getProductname().toUpperCase()), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(String.valueOf(casname.toUpperCase()), PdfPCell.ALIGN_CENTER));
					switch (selectdate) {
					case 1:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}

					table3.addCell(
							getCell(String.valueOf(display_month.toUpperCase() + "-" + year), PdfPCell.ALIGN_CENTER));
					j++;
				}

			}
			System.out.println("alacarte**************");
			pdf.add(table3);
			Paragraph pa3 = new Paragraph(new Phrase("ALACARTE  REPORT", af));
			pa3.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa3);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			table4.setWidthPercentage(100);
			table4.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("ALACARTE ID ", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("ALACARTE NAME ", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 2:
				table4.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 3:

				table4.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			case 4:
				table4.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("AS on 28th", PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1("Average", PdfPCell.ALIGN_RIGHT));
				break;
			default:
				break;

			}
			table4.addCell(getCell1("Month & Year", PdfPCell.ALIGN_CENTER));
			table4.setHeaderRows(1);
			System.out.println("al**************");
			int k = 1;
			System.out.println("alacartelist:" + alaCarteList.size());
			for (OverallReportDTO p : alaCarteList) {
				String display_month = p.getMonthyear();
				System.out.println("alacarte:" + p.getCasproductid());
				table4.addCell(getCell(String.valueOf(k), PdfPCell.ALIGN_CENTER));
				table4.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table4.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));
				System.out.println("Package Id:" + p.getCasproductid());

				switch (selectdate) {
				case 1:
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:

					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}

				table4.addCell(
						getCell(String.valueOf(display_month.toUpperCase() + "-" + year), PdfPCell.ALIGN_CENTER));
				k++;
			}

			pdf.add(table4);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in overallBroadcasterReport " + e.getMessage());
		}
	}

	public void overallBroadcasterBaseReport(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			List<OverallReportDTO> reportlist, String monthstr, HttpServletResponse response)
			throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("OVER ALL PRODUCT REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));

			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("BASE PACKAGE WISE REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:

				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			pdf.add(Chunk.NEWLINE);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE ID ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));

			switch (selectdate) {
			case 1:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 2:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 3:

				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 4:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 28th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			default:
				break;
			}
			table1.addCell(getCell1("Month & Year", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
//	            getreport();
			int i = 1;
			int w1_total = 0;
			int w2_total = 0;
			int w3_total = 0;
			int w4_total = 0;
			int avg_total = 0;
			for (OverallReportDTO p : reportlist) {

				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();
				long wAvg = 0;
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

				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_LEFT));

				String casname = common.getCasName(p.getCastype());

				table1.addCell(getCell(casname, PdfPCell.ALIGN_CENTER));

				switch (selectdate) {
				case 1:
					w1_total += Math.round(w1);
					avg_total += wAvg;
					table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:

					w1_total += Math.round(w1);
					w2_total += Math.round(w2);
					avg_total += wAvg;
					table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:
					w1_total += Math.round(w1);
					w2_total += Math.round(w2);
					w3_total += Math.round(w3);
					avg_total += wAvg;
					table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					w1_total += Math.round(w1);
					w2_total += Math.round(w2);
					w3_total += Math.round(w3);
					w4_total += Math.round(w4);
					avg_total += wAvg;
					table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}
				table1.addCell(getCell(String.valueOf(monthstr + "-" + year), PdfPCell.ALIGN_CENTER));
				i++;
			}
			switch (selectdate) {
			case 1:
				table1.addCell(addTotalSingle("TOTAL", 4, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w1_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(avg_total), 1, 1, PdfPCell.BOX));
				table1.addCell(empty("", 1, 1, PdfPCell.BOX));
				break;
			case 2:

				table1.addCell(addTotalSingle("TOTAL", 4, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w1_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w2_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(avg_total), 1, 1, PdfPCell.BOX));
				table1.addCell(empty("", 1, 1, PdfPCell.BOX));
				break;
			case 3:

				table1.addCell(addTotalSingle("TOTAL", 4, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w1_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w2_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w3_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(avg_total), 1, 1, PdfPCell.BOX));
				table1.addCell(empty("", 1, 1, PdfPCell.BOX));
				break;
			case 4:
				table1.addCell(addTotalSingle("TOTAL", 4, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w1_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w2_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w3_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(w4_total), 1, 1, PdfPCell.BOX));
				table1.addCell(addTotalSingle(String.valueOf(avg_total), 1, 1, PdfPCell.BOX));
				table1.addCell(empty("", 1, 1, PdfPCell.BOX));
				break;
			default:
				break;
			}

			pdf.add(table1);

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in overallBroadcasterBaseReport" + e.getMessage());
		}
	}

	public static PdfPCell addTotalSingle(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(11f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(5f);
		cell.setBackgroundColor(Color.decode("#ffffff"));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	public static PdfPCell empty(String content, int colspan, int rowspan, int border) { /// added by vj nov15 2021
		Font font = new Font();
		font.setSize(11f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setPadding(5f);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setBorder(0);
		return cell;
	}

	public static PdfPCell getCellp(String text, int alignment) {
		Font f = new Font();
		f.setSize(7);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#FEFFF9"));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public void getRechargeLogPdf(MsoMaster msoobj, String ip, List<RechargeLogDTO> rechargelog,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/logo.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("RECHARGE LOG REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//		            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("RECHARGE LOG LIST REPORT - (" + rechargelog.size() + ")\n", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
			table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION GROUP NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("LCO AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OLD BALANCE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CURRENT BALANCE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION MODE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION REMARKS", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);
			table1.setWidthPercentage(100);
			int i = 1;
			for (RechargeLogDTO sa : rechargelog) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(sa.getOperatorname().toUpperCase()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getTransactiongroupname()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getLcoamount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getOldbalance()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCurrentbalance()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getTransactiondate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getMode(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getTransactionremarks(), PdfPCell.ALIGN_LEFT));

				i++;
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getRechargeLogPdf" + e.getMessage());
		}
	}

	public void getLcoRechargePdf(MsoMaster msoobj, String ip, List<RechargeLogDTO> rechargelist, int type,
			String fdate, int month, int year, double totalamount, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/logo.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());

			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("LCO RECHARGE  REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : ");
			ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(g);
			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);

			table2.setWidthPercentage(100);
			System.out.println("date:" + fdate);
			if (type == 1) {
				table2.addCell(getCell6d("Date", Dateformat.dmy(fdate)));
			} else if (type == 2) {
				table2.addCell(getCell6d("Month", Dateformat.getmonth1(month)));
			} else {
				table2.addCell(getCell6d("Year", String.valueOf(year)));

			}
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa;
			if (type == 1) {
				pa = new Paragraph(new Phrase("DATEWISE LCO RECHARGE  REPORT ", af));
			} else if (type == 2) {
				pa = new Paragraph(new Phrase("MONTHLY LCO RECHARGE  REPORT ", af));
			} else {
				pa = new Paragraph(new Phrase("YEARLY LCO RECHARGE  REPORT ", af));
			}
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1;
			if (type == 1) {
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1.5f, 1.5f, 1 });
			} else {
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1.5f, 1.5f, 1 });
			}

			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Operator Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Contact Number", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Amount", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Detection Amount", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Total", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			List<AmountListDTO> amounlist = new ArrayList<>();
			List<AmountListDTO> refund_amountlist = new ArrayList<>();
			int i = 1;
			for (RechargeLogDTO ac : rechargelist) {
				System.out.println("list:" + ac.getBalance());
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getOperatorname() + "-(" + ac.getOperatorid() + ")", PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getContactnumber()), PdfPCell.ALIGN_LEFT));
				double refund_amount = 0.0;

				if (type == 1) {

					amounlist = rechargelogRepository.getAmountListByDateOpid(fdate, ac.getOperatorid());

					refund_amountlist = rechargelogRepository.getRefundListByDateOpid(fdate, ac.getOperatorid());

					refund_amount = rechargelogRepository.getRefundAmountByDateOpid(fdate, ac.getOperatorid())
							.doubleValue();

					table1.addCell(getCell21(amounlist));
					table1.addCell(getCell21refund(refund_amountlist));
				} else if (type == 2) {
					amounlist = rechargelogRepository.getAmountListByMonthYearOpid(month, year, ac.getOperatorid());

					refund_amountlist = rechargelogRepository.getRefundListByMonthYearOpid(month, year,
							ac.getOperatorid());

					refund_amount = rechargelogRepository
							.getRefundAmountByMonthYearOpid(month, year, ac.getOperatorid()).doubleValue();

					table1.addCell(getCell21(amounlist));
					table1.addCell(getCell21(refund_amountlist));
				} else {
					System.out.println("size type 3:" + amounlist);
					amounlist = rechargelogRepository.getAmountListByYearOpid(year, ac.getOperatorid());
					System.out.println("size:" + amounlist);
					refund_amountlist = rechargelogRepository.getRefundListByYearOpid(year, ac.getOperatorid());
					System.out.println("size:" + refund_amountlist);
					refund_amount = rechargelogRepository.getRefundAmountByYearOpid(year, ac.getOperatorid())
							.doubleValue();
					System.out.println("size:" + refund_amount);
					table1.addCell(getCell21(amounlist));
					table1.addCell(getCell21refund(refund_amountlist));
				}

				table1.addCell(getCell(String.format("%.2f", (ac.getAmount().doubleValue() - refund_amount)),
						PdfPCell.ALIGN_RIGHT));
				i++;
			}
			table1.addCell(getcell9d1("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
			table1.addCell(getcell10d1(String.format("%.2f", totalamount), PdfPCell.ALIGN_RIGHT));

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getLcoRechargePdf" + e.getMessage());
		}

	}

	public void getChannelPdf(MsoMaster msoobj, String ip, List<ChannelDTO> chanlist, String status,
			HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/logo.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();

			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("CHANNEL LIST");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("STATUS ", status));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(12);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("CHANNEL DETAILS ", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { 1, 1.5f, 2.5f, 1.5f, 1, 1.3f, 1.5f, 1.5f, 1.5f, 2, 1.2f });
			table1.setWidthPercentage(100);
//			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TS ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("FREQUENCY", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SERVICE NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SERVICE ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("INR AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CATEGORY NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("BROADCASTER NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CHANNEL TYPE NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISTRIBUTOR NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CHANNEL STATUS", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			for (ChannelDTO ac : chanlist) { // filtered_channel_content changed by channel_content by vj 02:12:2021
//				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(ac.getT_id()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getChannel_freq()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getChannel_name(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getService_id()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getProduct_id()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getInr_amt()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getCategoryname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getBroadcastername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getChanneltypename(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getDistributorname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getStatusdisplay(), PdfPCell.ALIGN_LEFT));
				i++;
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getChannelPdf" + e.getMessage());
		}

	}

	public PdfPCell getCell21(List<AmountListDTO> amountlist) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase());

		PdfPTable wrapperTable = new PdfPTable(new float[] { 1.2f, 1.5f, 1 });
		wrapperTable.addCell(getCell1a1("Amount", PdfPCell.ALIGN_CENTER));
		wrapperTable.addCell(getCell1a1("T_Date", PdfPCell.ALIGN_CENTER));
		wrapperTable.addCell(getCell1a1("Remarks", PdfPCell.ALIGN_CENTER));
		cell.addElement(wrapperTable);

		PdfPTable table10 = new PdfPTable(new float[] { 1.2f, 1.5f, 1 });
		table10.setWidthPercentage(100);
//	        System.out.println("amounlist: " + amounlist.size());
		for (AmountListDTO s : amountlist) {
			table10.addCell(getCell1a(String.format("%.2f", s.getLcoamount()), PdfPCell.ALIGN_CENTER));
			table10.addCell(getCell1a(Dateformat.dmy(s.getTransactiondate()), PdfPCell.ALIGN_CENTER));
			table10.addCell(getCell1a(s.getRemarks(), PdfPCell.ALIGN_LEFT));
		}
		cell.addElement(table10);

		return cell;
	}

	public PdfPCell getCell21refund(List<AmountListDTO> refundlist) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase());

		PdfPTable wrapperTable = new PdfPTable(new float[] { 1.2f, 1.5f, 1 });
		wrapperTable.addCell(getCell1a1("Amount", PdfPCell.ALIGN_CENTER));
		wrapperTable.addCell(getCell1a1("T_Date", PdfPCell.ALIGN_CENTER));
		wrapperTable.addCell(getCell1a1("Remarks", PdfPCell.ALIGN_CENTER));
		cell.addElement(wrapperTable);

		PdfPTable table10 = new PdfPTable(new float[] { 1.2f, 1.5f, 1 });
		table10.setWidthPercentage(100);
		for (AmountListDTO s : refundlist) {
			table10.addCell(getCell1a(String.format("%.2f", s.getLcoamount()), PdfPCell.ALIGN_CENTER));
			table10.addCell(getCell1a(Dateformat.dmy(s.getTransactiondate()), PdfPCell.ALIGN_CENTER));
			table10.addCell(getCell1a(s.getRefundremarks(), PdfPCell.ALIGN_LEFT));
		}
		cell.addElement(table10);

		return cell;
	}

	public PdfPCell getcell9d1(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		ff.setColor(Color.white);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(5);
		cell.setBorder(Rectangle.BOX);
		cell.setHorizontalAlignment(align);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		return cell;
	}

	public PdfPCell getCell1a(String text, int alignment) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBorder(0);
		cell.setHorizontalAlignment(alignment);
		return cell;
	}

	public PdfPCell getcell10d1(String txt, int align) {
		Font ff = new Font();
		ff.setSize(9);
		ff.setColor(Color.white);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		return cell;
	}

	public PdfPCell getCell1a1(String text, int alignment) {
		Font f = new Font();
		f.setSize(6f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setBorder(0);
		cell.setHorizontalAlignment(alignment);
		return cell;
	}

	public PdfPCell getCell12A(String text, int align) {
		Font f = new Font();
		f.setSize(9f);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(5);
		cell.setColspan(5);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell12B(String text, int align) {
		Font f = new Font();
		f.setSize(9f);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(5);
		cell.setColspan(2);
		cell.setBackgroundColor(Color.decode("#a03b8a"));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public void overallBroadcasterReportWithoutAddonAlacarte(MsoMaster msoobj, String ip, int selectdate, int month,
			int year, Map<String, List<OverallReportDTO>> reportDTO, HttpServletResponse response)
			throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("OVER ALL PRODUCT REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//			            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("BASE PACKAGE WISE REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:

				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			List<OverallReportDTO> basePackageList = reportDTO.get("basePackageList");
			pdf.add(Chunk.NEWLINE);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE ID ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));

			switch (selectdate) {
			case 1:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 2:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 3:

				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			case 4:
				table1.addCell(getCell1("AS on 07th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 14th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 21th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("AS on 28th", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
				break;
			default:
				break;
			}
			table1.addCell(getCell1("Month & Year", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
//			            getreport();
			int i = 1;

			for (OverallReportDTO p : basePackageList) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));
				System.out.println("Package Id:" + p.getCasproductid());

				switch (selectdate) {
				case 1:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW1() / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf((p.getW1() + p.getW2()) / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:

					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(
							getCell(String.valueOf((p.getW1() + p.getW2() + p.getW3()) / 4), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					table1.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(String.valueOf((p.getW1() + p.getW2() + p.getW3() + p.getW4()) / 4),
							PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}

				String display_month = p.getMonthyear();
				table1.addCell(
						getCell(String.valueOf(display_month.toUpperCase() + "-" + year), PdfPCell.ALIGN_CENTER));
				i++;
			}
			pdf.add(table1);
			pdf.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	//
	public void BroadcasterReportPDFFormat0(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, int broadcasterid,
			HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("MONTHLY BROADCASTER REPORT");
			ph.add(new Chunk(gg));
			ph.add("          ");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : MRRidsys Tech Pvt Ltd");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			String broadcastername = common.getBroadcasterName(broadcasterid);
			System.out.println("broadcastername --" + broadcastername);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("BROADCASTER", broadcastername, "MONTH", displaymonth.toUpperCase() + "-" + year));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#055EA4"));
			font14.setSize(11);
			Paragraph p4 = new Paragraph(
					"____________________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);

			// %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% ADDON WISE REPORT
			// %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%//
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1 });
				break;
			case 3:
				table1 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table1.setWidthPercentage(100);

			String header71 = "Number of subscribers of the bouquet on 7th day of the month";
			String header141 = "Number of subscribers of the bouquet on 14th day of the month";
			String header211 = "Number of subscribers of the bouquet on 21th day of the month";
			String header281 = "Number of subscribers of the bouquet on 28th day of the month";
			String headerAvg1 = "Monthly subscription of the bouquet";
			String headerAvg2 = "Monthly subscription of the channel";
			table1.addCell(getCellH("ADDON WISE REPORT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("Package name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("CAS", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int j = 1;
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			if (!addonList.isEmpty()) {
				for (OverallReportDTO p : addonList) {
					double w1 = p.getW1();
					double w2 = p.getW2();
					double w3 = p.getW3();
					double w4 = p.getW4();
					long wAvg = 0;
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

					table1.addCell(getCellp(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCellp(p.getProductname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCellp(common.getCasName(p.getCastype()), PdfPCell.ALIGN_LEFT));

					switch (selectdate) {
					case 1:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					j++;
				}
			}
			pdf.add(table1);
			pdf.add(Chunk.NEWLINE);
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% ALACART WISE REPORT %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%//
			PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table4.setWidthPercentage(100);
			table4.addCell(getCellH("ALACART WISE REPORT", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Channel name", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("CAS", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int k = 1;
			if (!alaCarteList.isEmpty()) {
				for (OverallReportDTO p : alaCarteList) {
					double w1 = p.getW1();
					double w2 = p.getW2();
					double w3 = p.getW3();
					double w4 = p.getW4();
					long wAvg = 0;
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

					table4.addCell(getCellp(String.valueOf(k), PdfPCell.ALIGN_CENTER));
					table4.addCell(getCellp(p.getProductname(), PdfPCell.ALIGN_LEFT));
					table4.addCell(getCellp(p.getCasname(), PdfPCell.ALIGN_LEFT));
					switch (selectdate) {
					case 1:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					k++;
				}
			}
			pdf.add(table4);
			pdf.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static PdfPCell getCellH(String text, int align) {
		Font f = new Font();
		f.setSize(10);
		f.setColor(Color.decode("#055EA4"));
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(5);
		cell.setBackgroundColor(Color.decode("#FFE676"));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#FFE676"));
		cell.setColspan(9);
		return cell;
	}

	public static PdfPCell getCell11(String text, int align) {
		Font f = new Font();
		f.setSize(8);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(5);
		cell.setBackgroundColor(Color.decode("#055EA4"));
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public void BroadcasterReportInvisible(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, int broadcasterid,
			HttpServletResponse response) throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("BROADCASTER REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			System.out.println("111111111111111111111111");
			String broadcastername = common.getBroadcasterName(broadcasterid);
			System.out.println("broadcastername--" + broadcastername);
			table2.addCell(getCell6d2("BROADCASTER", broadcastername.toUpperCase()));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#055EA4"));
			font14.setSize(8);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("BOUQUET REPORT", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = null;
			if (selectdate == 4) {
				table3 = new PdfPTable(new float[] { .5f, .5f, 1.5f, 1, 1, 1, 1, 1, 1, 1 });
			} else if (selectdate == 3) {
				table3 = new PdfPTable(new float[] { .5f, .5f, 2, 2, 1, 1, 1, 1, 1 });
			} else if (selectdate == 2) {
				table3 = new PdfPTable(new float[] { .5f, .5f, 2, 2, 1, 1, 1, 1 });
			} else if (selectdate == 1) {
				table3 = new PdfPTable(new float[] { .5f, .5f, 2, 2, 1, 1, 1 });
			}
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("ID ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Subs Count on 07th", PdfPCell.ALIGN_CENTER));
			if (selectdate == 2 || selectdate == 3 || selectdate == 4) {
				table3.addCell(getCell1("Subs Count on 14th", PdfPCell.ALIGN_CENTER));
			}
			if (selectdate == 3 || selectdate == 4) {
				table3.addCell(getCell1("Subs Count on 21th", PdfPCell.ALIGN_CENTER));
			}
			if (selectdate == 4) {
				table3.addCell(getCell1("Subs Count on 28th", PdfPCell.ALIGN_CENTER));
			}
			table3.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Month & Year", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);
			int j = 1;
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			if (!addonList.isEmpty()) {
				for (OverallReportDTO p : addonList) {
					table3.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table3.addCell(getCell(String.valueOf(p.getCasproductid()), PdfPCell.ALIGN_CENTER));

					table3.addCell(getCell(String.valueOf(p.getProductname().toUpperCase()), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_LEFT));
					if (selectdate == 2 || selectdate == 3 || selectdate == 4) {
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_LEFT));
					}
					if (selectdate == 3 || selectdate == 4) {
						table3.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_LEFT));
					}
					if (selectdate == 4) {
						table3.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_LEFT));
					}
					table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_LEFT));
					table3.addCell(
							getCell(String.valueOf(displaymonth.toUpperCase() + "-" + year), PdfPCell.ALIGN_CENTER));
					j++;
				}
			}

			pdf.add(table3);
			pdf.add(Chunk.NEXTPAGE);
			Paragraph pa3 = new Paragraph(new Phrase("ALACARTE  REPORT", af));
			pa3.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa3);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table4 = null;
			if (selectdate == 4) {
				table4 = new PdfPTable(new float[] { .5f, .5f, 1.5f, 1, 1, 1, 1, 1, 1, 1 });

			} else if (selectdate == 3) {
				table4 = new PdfPTable(new float[] { .5f, 2, 2, 1, 1, 1, 1, 1, 1 });
			} else if (selectdate == 2) {
				table4 = new PdfPTable(new float[] { .5f, 2, 2, 1, 1, 1, 1, 1 });
			} else if (selectdate == 1) {
				table4 = new PdfPTable(new float[] { .5f, 2, 2, 1, 1, 1, 1 });
			}
			table4.setWidthPercentage(100);
			table4.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("ID ", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("NAME ", PdfPCell.ALIGN_LEFT));
			table4.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("Subs Count on 07th", PdfPCell.ALIGN_LEFT));
			if (selectdate == 2 || selectdate == 3 || selectdate == 4) {
				table4.addCell(getCell1("Subs Count on 14th", PdfPCell.ALIGN_CENTER));
			}
			if (selectdate == 3 || selectdate == 4) {
				table4.addCell(getCell1("Subs Count on 21th", PdfPCell.ALIGN_CENTER));
			}
			if (selectdate == 4) {
				table4.addCell(getCell1("Subs Count on 28th", PdfPCell.ALIGN_CENTER));
			}
			table4.addCell(getCell1("Average", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("Month & Year", PdfPCell.ALIGN_LEFT));
			table4.setHeaderRows(1);
			int k = 1;
			if (!alaCarteList.isEmpty()) {
				for (OverallReportDTO p1 : alaCarteList) {
					table4.addCell(getCell(String.valueOf(k), PdfPCell.ALIGN_CENTER));
					table4.addCell(getCell(String.valueOf(p1.getCasproductid()), PdfPCell.ALIGN_CENTER));

					table4.addCell(getCell(String.valueOf(p1.getProductname()), PdfPCell.ALIGN_LEFT));
					table4.addCell(getCell(p1.getCasname(), PdfPCell.ALIGN_LEFT));
					table4.addCell(getCell(String.valueOf(p1.getW1()), PdfPCell.ALIGN_LEFT));
					if (selectdate == 2 || selectdate == 3 || selectdate == 4) {
						table4.addCell(getCell(String.valueOf(p1.getW2()), PdfPCell.ALIGN_LEFT));
					}
					if (selectdate == 3 || selectdate == 4) {
						table4.addCell(getCell(String.valueOf(p1.getW3()), PdfPCell.ALIGN_LEFT));
					}
					if (selectdate == 4) {
						table4.addCell(getCell(String.valueOf(p1.getW4()), PdfPCell.ALIGN_LEFT));
					}
					table4.addCell(getCell(String.valueOf(p1.getAvg()), PdfPCell.ALIGN_LEFT));
					table4.addCell(
							getCell(String.valueOf(displaymonth.toUpperCase() + "-" + year), PdfPCell.ALIGN_LEFT));
					k++;
				}
			}

			pdf.add(table4);
			pdf.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private PdfPCell getCell6d2(String d1, String da1) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(100);
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_CENTER));
		cell.addElement(tt);
		cell.setColspan(2);
		cell.setPadding(3);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	public void BroadcasterReportPDFFormat1(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, int broadcasterid,
			HttpServletResponse response) throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("MONTHLY BROADCASTER REPORT");
			ph.add(new Chunk(gg));
			ph.add("          ");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : MRRidsys Tech Pvt Ltd");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.setWidthPercentage(100);
			String header71 = "Number of subscribers of the bouquet on 7th day of the month";
			String header141 = "Number of subscribers of the bouquet on 14th day of the month";
			String header211 = "Number of subscribers of the bouquet on 21th day of the month";
			String header281 = "Number of subscribers of the bouquet on 28th day of the month";
			String headerAvg1 = "Monthly subscription of the bouquet";
			String headerAvg2 = "Monthly subscription of the channel";
			String broadcastername = common.getBroadcasterName(broadcasterid);

			table2.addCell(getCell6d("BROADCASTER", broadcastername, "MONTH", displaymonth.toUpperCase() + "-" + year));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#055EA4"));
			font14.setSize(9.6f);
			Paragraph p4 = new Paragraph(
					"________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1 });
				break;
			case 3:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table1.setWidthPercentage(100);

			table1.addCell(getCellH("ADDON WISE REPORT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("Package name", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int j = 1;
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			if (!addonList.isEmpty()) {
				for (OverallReportDTO p : addonList) {
					double w1 = p.getW1();
					double w2 = p.getW2();
					double w3 = p.getW3();
					double w4 = p.getW4();
					long wAvg = 0;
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

					table1.addCell(getCellp(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCellp(p.getProductname(), PdfPCell.ALIGN_LEFT));
					switch (selectdate) {
					case 1:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					j++;
				}
			}
			pdf.add(table1);
			pdf.add(Chunk.NEWLINE);
			// %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% ALACART WISE REPORT
			// %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%//
			PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table4.setWidthPercentage(100);
			table4.addCell(getCellH("ALACART WISE REPORT", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Channel name", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int k = 1;
			if (!alaCarteList.isEmpty()) {
				for (OverallReportDTO p : alaCarteList) {
					double w1 = p.getW1();
					double w2 = p.getW2();
					double w3 = p.getW3();
					double w4 = p.getW4();
					long wAvg = 0;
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

					table4.addCell(getCellp(String.valueOf(k), PdfPCell.ALIGN_CENTER));
					table4.addCell(getCellp(p.getProductname(), PdfPCell.ALIGN_LEFT));
					switch (selectdate) {
					case 1:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					k++;
				}
			}
			pdf.add(table4);
			pdf.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void BroadcasterReportPDFFormat2(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, int broadcasterid,
			HttpServletResponse response, int format) throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			if (format == 2) {
				ph.add("MONTHLY BROADCASTER REPORT");
			} else if (format == 3) {
				ph.add("Month Wise Alacarte With DPO Report");
			}
			ph.add(new Chunk(gg));
			ph.add("          ");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : MRRidsys Tech Pvt Ltd");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			String broadcastername = common.getBroadcasterName(broadcasterid);

			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("BROADCASTER", broadcastername, "MONTH", displaymonth.toUpperCase() + "-" + year));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setSize(8.1f);
			font14.setColor(Color.decode("#055EA4"));
			Paragraph p4 = new Paragraph(
					"___________________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			PdfPTable table4 = new PdfPTable(new float[] { .3f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .3f, 1, .5f, 1.3f, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .3f, 1, .5f, 1.3f, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .3f, 1, .5f, 1.3f, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .3f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			String header7 = "Number of subscribers of the bouquet on 7th day of the month";
			String header14 = "Number of subscribers of the bouquet on 14th day of the month";
			String header21 = "Number of subscribers of the bouquet on 21th day of the month";
			String header28 = "Number of subscribers of the bouquet on 28th day of the month";
			String headerAvg = "Monthly subscription of the bouquet";
			String headerAvg1 = "Monthly subscription of the channel";
			table4.setWidthPercentage(100);
			table4.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Channel name", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Type", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Subscription Package Name", PdfPCell.ALIGN_LEFT));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell11(header7, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table4.addCell(getCell11(header7, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header14, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table4.addCell(getCell11(header7, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header14, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header21, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table4.addCell(getCell11(header7, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header14, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header21, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header28, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int k = 1;

			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
			if (!alaCarteList.isEmpty()) {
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
					c1 += w1;
					c2 += w2;
					c3 += w3;
					c4 += w4;
					cAvg += wAvg;

					table4.addCell(getCella(String.valueOf(k), PdfPCell.ALIGN_CENTER));
					table4.addCell(getCella(p.getProductname(), PdfPCell.ALIGN_LEFT));
//  table4.addCell(getCella(String.valueOf(p.getPackage_id()), PdfPCell.ALIGN_CENTER));
					table4.addCell(getCella("Alacarte", PdfPCell.ALIGN_LEFT));
					table4.addCell(getCella("", PdfPCell.ALIGN_LEFT));
					switch (selectdate) {
					case 1:
						table4.addCell(getCella(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table4.addCell(getCella(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table4.addCell(getCella(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table4.addCell(getCella(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCella(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					
					if (null != p.getPackageDetails()) {
						System.out.println("packagelist   " + p.getPackageDetails().size());
						for (OverallReportDTO pp : p.getPackageDetails()) {

							w1 = pp.getW1();
							w2 = pp.getW2();
							w3 = pp.getW3();
							w4 = pp.getW4();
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
							c1 += w1;
							c2 += w2;
							c3 += w3;
							c4 += w4;
							cAvg += wAvg;

							table4.addCell(getCellp1("", 2, 1, PdfPCell.ALIGN_CENTER));
							String type = pp.getType() == 1 ? "Base" : "Addon";
							table4.addCell(getCellp(type, PdfPCell.ALIGN_LEFT));
							table4.addCell(getCellp(pp.getProductname(), PdfPCell.ALIGN_LEFT));

							switch (selectdate) {
							case 1:
								table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
								break;
							case 2:
								table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
								break;
							case 3:
								table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
								break;
							case 4:
								table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
								table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
								break;
							default:
								break;
							}
						}

					}
					table4.addCell(getCellp1("TOTAL", 4, 1, PdfPCell.ALIGN_RIGHT));

					switch (selectdate) {
					case 1:
						table4.addCell(getCellp2(String.valueOf(Math.round(c1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp4(String.valueOf(cAvg), 1, 1, PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table4.addCell(getCellp2(String.valueOf(Math.round(c1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp4(String.valueOf(cAvg), 1, 1, PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table4.addCell(getCellp2(String.valueOf(Math.round(c1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp4(String.valueOf(cAvg), 1, 1, PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table4.addCell(getCellp2(String.valueOf(Math.round(c1)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c2)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c3)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp2(String.valueOf(Math.round(c4)), PdfPCell.ALIGN_RIGHT));
						table4.addCell(getCellp4(String.valueOf(cAvg), 1, 1, PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
					k++;
				}
			}
			pdf.add(table4);
			pdf.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public static PdfPCell getCellp2(String text, int alignment) {
		Font f = new Font();
		f.setSize(7);
		f.setColor(Color.BLACK);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#FEFFF9"));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getCellp4(String text, int colspan, int rowspan, int alignment) {
		Font f = new Font();
		f.setSize(7);
		f.setColor(Color.decode("#008F54"));
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBackgroundColor(Color.decode("#FEFFF9"));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getCella(String text, int alignment) {
		Font f = new Font();
		f.setSize(7);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#E8FDFF"));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public static PdfPCell getCellp1(String text, int colspan, int rowspan, int alignment) {
		Font f = new Font();
		f.setSize(7);
		f.setColor(Color.decode("#055EA4"));
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBackgroundColor(Color.decode("#FEFFF9"));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public void BroadcasterReportPDFFormat4(MsoMaster msoobj, String ip, int selectdate, int month, int year,
			Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, int broadcasterid,
			HttpServletResponse response) throws DocumentException, IOException {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("MONTHLY BROADCASTER REPORT");
			ph.add(new Chunk(gg));
			ph.add("          ");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : MRRidsys Tech Pvt Ltd");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			String broadcastername = common.getBroadcasterName(broadcasterid);

			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("BROADCASTER", broadcastername, "MONTH", displaymonth.toUpperCase() + "-" + year));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#055EA4"));
			font14.setSize(8.3f);
			Paragraph p4 = new Paragraph(
					"_______________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, .5f, .5f });
			switch (selectdate) {
			case 1:
				table1 = new PdfPTable(new float[] { .5f, 1, 1.3f, .7f, 1, 1 });
				break;
			case 2:
				table1 = new PdfPTable(new float[] { .5f, 1, 1.3f, .7f, 1, 1, 1 });
				break;
			case 3:
				table1 = new PdfPTable(new float[] { .5f, 1, 1.3f, .7f, 1, 1, 1, 1 });
				break;
			case 4:
				table1 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table1.setWidthPercentage(100);

			String header71 = "Number of subscribers of the bouquet on 7th day of the month";
			String header141 = "Number of subscribers of the bouquet on 14th day of the month";
			String header211 = "Number of subscribers of the bouquet on 21th day of the month";
			String header281 = "Number of subscribers of the bouquet on 28th day of the month";
			String headerAvg1 = "Monthly subscription of the bouquet";
			String headerAvg2 = "Monthly subscription of the channel";

			table1.addCell(getCellH("ADDON WISE REPORT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("Package name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("Channel name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell11("CAS", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table1.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell11(headerAvg1, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}

			List<String> answers = new ArrayList<String>();
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");

			if(!alaCarteList.isEmpty())
			{
			for (OverallReportDTO p : alaCarteList) {
				if (null != p.getPackageDetails()) {
					int i = 1;
					for (OverallReportDTO pp : p.getPackageDetails()) {

						answers.add(pp.getProductname());
					}
				}
			}
		}
			List<String> UniqueNumbers = answers.stream().distinct().collect(Collectors.toList());

			System.out.println("  answers  " + answers);
			String all_channel = "";
			String all_addon_channel = "";

			System.out.println("  UniqueNumbers   " + UniqueNumbers);

			OverallBroadcasterReport object = new OverallBroadcasterReport();
			object.setWeek(String.valueOf(selectdate));
			object.setMonth(month);
			object.setYear(year);
			object.setBroadcasterId(broadcasterid);
			String d7 = "";
			String d14 = "";
			String d21 = "";
			String edate = "";

			if (month < 10) {
				d7 = year + "-0" + month + "-" + "07";
				d14 = year + "-0" + month + "-" + 14;
				d21 = year + "-0" + month + "-" + 21;
				edate = year + "-0" + month + "-" + 28;
			} else {
				d7 = year + "-" + month + "-" + "07";
				d14 = year + "-" + month + "-" + 14;
				d21 = year + "-" + month + "-" + 21;
				edate = year + "-" + month + "-" + 28;
			}

			switch (selectdate) {
			case 1:
				edate = d7;
				break;
			case 2:
				edate = d14;
				break;
			case 3:
				edate = d21;
				break;
			default:
				break;
			}

			String channellist2 = common.getChannellistByBroadcasterId(broadcasterid);

			String strArray[] = {};
			if (channellist2 != null) {

				strArray = channellist2.split(",");
			}
			for (int i = 0; i < strArray.length; i++) {
				System.out.print(strArray[i] + ", ");
			}
			System.out.println("channellist2 :   " + channellist2);
			String reference_id = common.getChannellistwiseReference_id(channellist2);
			String channel_name = common.getChannelNameByRefId(reference_id);

			System.out.println("all_channel :   " + all_channel + "referenceid:" + reference_id);
			int a[] = new int[5];
			int j = 1;
			if(!UniqueNumbers.isEmpty())
			{
			for (String addon_loop : UniqueNumbers) {
				object.setWeek(String.valueOf(selectdate));
				object.setMonth(month);
				object.setYear(year);
				object.setCreatedDate(addon_loop);// addon name
				List<OverallReportDTO> addonwise_report_sky_vision = new ArrayList<>();

				addonwise_report_sky_vision = packagemasterRepository.getAddonpackageSkyvision(month, year, addon_loop,
						2);// <--------------1

				String channellist1 = "";
				System.out.println("addobnloop:" + addon_loop);
				channellist1 = common.getAddonchannellist(addon_loop);
				System.out.println("channellist1:" + channellist1);
				String strArray1[] = {};
				if (channellist1 != null) {
					strArray1 = channellist1.split(",");
				}

				for (int i = 0; i < strArray1.length; i++) {
					System.out.print(strArray1[i] + ", ");
				}

				String common_value = common.FindCommonElements(strArray, strArray1);
				System.out.println("common_value+" + common_value);
				if (common_value.isEmpty()) {
					common_value = channellist1;
				} else {
				}
				System.out.println("common_value*****" + common_value);
				all_channel = common.getChannelNameByRefId(String.valueOf(common_value));

				if (common_value.equals("")) {
					all_channel = channel_name;
				} else {
					all_channel = all_channel;
				}

				if (addonwise_report_sky_vision.size() == 1) {
					double w1 = addonwise_report_sky_vision.get(0).getW1();
					double w2 = addonwise_report_sky_vision.get(0).getW2();
					double w3 = addonwise_report_sky_vision.get(0).getW3();
					double w4 = addonwise_report_sky_vision.get(0).getW4();
					long wAvg = 0;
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
					table1.addCell(getCellp(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCellp(addonwise_report_sky_vision.get(0).getProductname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCellp(all_channel, PdfPCell.ALIGN_LEFT));
					table1.addCell(getCellp(common.getCasName(addonwise_report_sky_vision.get(0).getCastype()),
							PdfPCell.ALIGN_LEFT));

					switch (selectdate) {
					case 1:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table1.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
						table1.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
				}
				j++;
			}
		}
			pdf.add(table1);
			pdf.add(Chunk.NEWLINE);
//%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% ALACART WISE REPORT %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%//
			PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, .5f, 1.3f, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .5f, 1, .7f, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			table4.setWidthPercentage(100);
			table4.addCell(getCellH("ALACART WISE REPORT", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("Package name", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell11("CAS", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 2:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 3:

				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			case 4:
				table4.addCell(getCell11(header71, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header141, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header211, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(header281, PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell11(headerAvg2, PdfPCell.ALIGN_LEFT));
				break;
			default:
				break;

			}
			int k = 1;
			if(!alaCarteList.isEmpty())
			{
			for (OverallReportDTO p : alaCarteList) {
				double w1 = p.getW1();
				double w2 = p.getW2();
				double w3 = p.getW3();
				double w4 = p.getW4();
				long wAvg = 0;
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

				table4.addCell(getCellp(String.valueOf(k), PdfPCell.ALIGN_CENTER));
				table4.addCell(getCellp(p.getProductname(), PdfPCell.ALIGN_LEFT));
				table4.addCell(getCellp(common.getCasName(p.getCastype()), PdfPCell.ALIGN_LEFT));
				switch (selectdate) {
				case 1:
					table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:
					table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:
					table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					table4.addCell(getCellp(String.valueOf(Math.round(w1)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w2)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w3)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(Math.round(w4)), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCellp(String.valueOf(wAvg), PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}
				k++;
			}
		}
			pdf.add(table4);
			pdf.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void generateBroadcasterReportCasewisePDF(MsoMaster msoobj, int broadcasterid, int selectdate, int month,
			int year, Map<String, List<OverallReportDTO>> reportDTO, String displaymonth, HttpServletResponse response,
			int type, int casid) throws IOException, java.io.IOException {

		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("MONTHLY BROADCASTER REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			String broadcastername = common.getBroadcasterName(broadcasterid);
			table2.setWidthPercentage(100);
			System.out.println("broadcastername " + broadcastername);
			table2.addCell(getCell6d("BROADCASTER", broadcastername, "MONTH", displaymonth.toUpperCase() + "-" + year));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			Paragraph pa1 = new Paragraph(new Phrase("ADDONPACKAGE WISE REPORT", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
				break;
			case 2:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 3:

				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}
			String header7 = "Number of subscribers of the channel on 7th day of the month";
			String header14 = "Number of subscribers of the channel on 14th day of the month";
			String header21 = "Number of subscribers of the channel on 21th day of the month";
			String header28 = "Number of subscribers of the channel on 28th day of the month";
			String headerAvg = "Monthly subscription of the channel/Package";
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("PACKAGE NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CHANNEL NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table3.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 2:
				table3.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 3:

				table3.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header21, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 4:
				table3.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header21, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(header28, PdfPCell.ALIGN_RIGHT));
				table3.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			default:
				break;
			}
			table3.setHeaderRows(1);
			int j = 1;
			System.out.println("start ------------");
			List<OverallReportDTO> addonList = reportDTO.get("addonPackageList");
			List<OverallReportDTO> alaCarteList = reportDTO.get("alacartePackageList");
if(!addonList.isEmpty())
{
			for (OverallReportDTO p : addonList) {
				String channel_name = "";
				String channel_name1 = "";
				String channel_name2 = "";
				String channel_namee = "";
				int count = 0;
				int broadcaster_id = 0;
				System.out.println("order id " + p.getId() + " packagename  " + p.getProductname());
				broadcaster_id = common.getBroadcasterId(p.getId());

				if (broadcaster_id == 0) {
					int addon_id = common.getAddonId(p.getId());
					String addonlist = common.getaddon_Channellist(addon_id, 1); // addon package_type=2 addon 1
//					addonlist = addonlist != null ? addonlist : "0";
					String[] addon_ids = {};
					if (!addonlist.equals("0")) {
						addon_ids = addonlist.split(",");
					}
					if (addon_ids.length > 0) {
						for (String id : addon_ids) {
							if (id.isEmpty()) {
								id = "0";
							}
							System.out.println("addon_id---" + id);
							int order_id = common.getOrderIdByBroadcasterId(Integer.parseInt(id), broadcasterid);
							System.out.println("order_id--id-" + order_id);
							if (order_id != 0) {
//                        
								channel_namee = common.getchannellistbyAddonOrderid(order_id);//
								System.out.println("addonchannels---:" + channel_namee);
								if (!channel_namee.isEmpty()) {
									channel_name1 += channel_namee + ",";
									System.out.println("finaladdonchannels--:" + channel_name1);
								}
							}
						}
					}
					String alacartelist = common.getaddon_Channellist(addon_id, 1);// alacarte
					String[] alacarte_id = {};
					if (!alacartelist.equals("0")) {
						alacarte_id = alacartelist.split(",");
					}
					channel_name2 = common.Channelnamefindinset(alacartelist, broadcasterid);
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
						channel_name = common.getchannellistbyAddonOrderid(p.getId());//
					} else {
				        if (broadcaster_id == broadcasterid) {
				            String temp = common.getchannelist_with_broadcaster(p.getId(), broadcasterid);
				            if (!temp.isEmpty()) {
				                if (channel_name == null || channel_name.isEmpty()) {
				                    channel_name = temp;
				                } else {
				                    channel_name += "," + temp;
				                }

				                // Remove duplicates
				                Set<String> unique = new LinkedHashSet<>();
				                for (String part : channel_name.split(",")) {
				                    if (!part.trim().isEmpty()) {
				                        unique.add(part.trim());
				                    }
				                }
				                channel_name = String.join(",", unique);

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
					table3.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER));
					table3.addCell(getCell(String.valueOf(p.getProductname().toUpperCase()), PdfPCell.ALIGN_CENTER));
					table3.addCell(getCell(String.valueOf("Channel Count :" + count + "\n\n(" + channel_name + ")"),
							PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(String.valueOf(p.getCasname().toUpperCase()), PdfPCell.ALIGN_CENTER));
					switch (selectdate) {
					case 1:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 2:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 3:
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					case 4:
						table3.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
						table3.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
						break;
					default:
						break;
					}
				}

				j++;
			}
		}

			pdf.add(table3);
			Paragraph pa3 = new Paragraph(new Phrase("ALACARTE  REPORT", af));
			pa3.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa3);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
			switch (selectdate) {
			case 1:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1 });
				break;
			case 2:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
				break;
			case 3:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
				break;
			case 4:
				table4 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1 });
				break;
			default:
				break;
			}

			table4.setWidthPercentage(100);
			table4.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("ALACARTE NAME ", PdfPCell.ALIGN_CENTER));
			table4.addCell(getCell1("CAS ", PdfPCell.ALIGN_CENTER));
			switch (selectdate) {
			case 1:
				table4.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 2:
				table4.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 3:

				table4.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header21, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			case 4:
				table4.addCell(getCell1(header7, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header14, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header21, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(header28, PdfPCell.ALIGN_RIGHT));
				table4.addCell(getCell1(headerAvg, PdfPCell.ALIGN_RIGHT));
				break;
			default:
				break;

			}
			int k = 1;
if(!alaCarteList.isEmpty())
{
			for (OverallReportDTO p : alaCarteList) {
				table4.addCell(getCell(String.valueOf(k), PdfPCell.ALIGN_CENTER));
				table4.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_LEFT));
				table4.addCell(getCell(p.getCasname(), PdfPCell.ALIGN_CENTER));

				switch (selectdate) {
				case 1:
					System.out.println("p.getcount---" + p.getW1());
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 2:
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 3:

					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				case 4:
					table4.addCell(getCell(String.valueOf(p.getW1()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW2()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW3()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getW4()), PdfPCell.ALIGN_RIGHT));
					table4.addCell(getCell(String.valueOf(p.getAvg()), PdfPCell.ALIGN_RIGHT));
					break;
				default:
					break;
				}

				k++;
			}
		}
			pdf.add(table4);
			pdf.close();
			String rename;
			rename = "Monthly_Broadcaster_report" + displaymonth + "_" + year + ".pdf";

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void exportPDFExcludingGST(MsoMaster msoobj, String ip, List<RechargeLogDTO> list, int type,
			HttpServletResponse response, int operatorid) {
		try {

			Document document = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(document, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(57);
			im1.scaleAbsoluteWidth(97);

			Font font = new Font();
			font.setSize(15f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#00ace6"));

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk mc = new Chunk(im1, 0, -20);
			Chunk title = new Chunk(msoobj.getMsoName(), font);
			Font fo = new Font();
			fo.setSize(9f);

			fo.setStyle(Font.BOLD);
			fo.setColor(Color.BLACK);// decode("#A53E6D")); Font fo = new Font();
			fo.setSize(9f);

			fo.setStyle(Font.BOLD);
			fo.setColor(Color.BLACK);// decode("#A53E6D"));
			Paragraph paragraph = new Paragraph();
			paragraph.add(mc);
			paragraph.add(g);
			paragraph.add(title);
			paragraph.add(g);
			paragraph.add("\n");
			paragraph.add(g);
			Chunk title2 = new Chunk(msoobj.getMsoStreet() + "," + msoobj.getMsoArea() + "," + msoobj.getMsoState()
					+ ".-" + msoobj.getMsoPincode() + " . Email :" + msoobj.getMsoEmail() + ".  GST NO :"
					+ msoobj.getGstNo(), fo);
			paragraph.add(title2);
			paragraph.add(g);

			String rename = "";

			HeaderFooter header = new HeaderFooter(new Phrase(paragraph), false);
			header.setBorder(Rectangle.BOTTOM);
			header.setAlignment(Element.ALIGN_CENTER);
			document.setHeader(header);

			Date date = new Date();
			String currDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(date);
			Font f = new Font();
			f.setSize(8f);
			f.setColor(Color.decode("#555555"));
			Paragraph ph1 = new Paragraph("", f);
			ph1.add("Generated on : " + currDate);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			document.setFooter(footer);

			document.open();

			float one[] = {};
			float two[] = {};
			if (operatorid == 0) {
				one = new float[] { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 1.5f };
				two = new float[] { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f };

			} else {
				one = new float[] { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 1.5f, 1.5f };
				two = new float[] { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 1.5f };

			}
			float column[] = type == 3 ? one : two;

			PdfPTable table = new PdfPTable(column);
			table.setWidthPercentage(100);
			table.setHeaderRows(1);
			table.addCell(header("S.No", 1, 1, PdfCell.BOX));
			table.addCell(header("LCO ID", 1, 1, PdfCell.BOX));
			table.addCell(header("LCO NAME", 1, 1, PdfCell.BOX));
			table.addCell(header("MOBILE", 1, 1, PdfCell.BOX));
			table.addCell(header("TYPE", 1, 1, PdfCell.BOX));
			if (operatorid != 0) {
				table.addCell(header("Transactiondate", 1, 1, PdfCell.BOX));
			}
			if (type == 3) {
				table.addCell(header("REMARKS", 1, 1, PdfCell.BOX));
			}
			table.addCell(header("AMOUNT", 1, 1, PdfCell.BOX));
			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			if(!list.isEmpty())
			{
			for (RechargeLogDTO s : list) {

				table.addCell(records(String.valueOf(i), 1, 1, PdfCell.BOX, i, type));
				table.addCell(records(String.valueOf(s.getOperatorid()), 1, 1, PdfCell.BOX, i, type));
				table.addCell(records(s.getOperatorname(), 1, 1, PdfCell.BOX, i, type));
				table.addCell(records(String.valueOf(s.getContactnumber()), 1, 1, PdfCell.BOX, i, type));
				table.addCell(records(s.getTransactiongroupname(), 1, 1, PdfCell.BOX, i, type));
				if (operatorid != 0) {
					table.addCell(records(s.getTransactiondate(), 1, 1, PdfCell.BOX, i, type));
				}
				if (type == 3) {
					String remarks = s.getTransactionid() == null ? "Cash Recharge" : "Online Recharge";
					table.addCell(records(remarks, 1, 1, PdfCell.BOX, i, type));
				}
				table.addCell(rightAlign1(String.valueOf(df2.format(s.getTotal())), 1, 1, PdfCell.BOX, i));
				i++;
			}
		}

			document.add(table);
			document.add(new Paragraph("\n"));

			double tot_100 = Double.valueOf(df2.format(list.get(list.size() - 1).getAmount()));
			double tot_9 = Double.valueOf(df2.format(tot_100 * 9 / 100));
			double tot_82 = Double.valueOf(df2.format(tot_100 * 100 / 118));
			double tot_09 = Double.valueOf(df2.format(tot_82 * 9 / 100));
			PdfPTable rc = new PdfPTable(2);
			rc.setWidthPercentage(100);
			rc.addCell(common("RECHARGE", 2, 1, PdfCell.NO_BORDER, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			rc.addCell(common("   ONLINE", 1, 1, PdfCell.NO_BORDER, 3f, PdfPCell.ALIGN_LEFT, 9, Font.BOLD, "#5F5F5F"));
			rc.addCell(common(String.valueOf(df2.format(list.get(list.size() - 1).getOnline())), 1, 1,
					PdfCell.NO_BORDER, 3f, PdfPCell.ALIGN_LEFT, 9, Font.BOLD, "#5F5F5F"));
			rc.addCell(common("   CASH", 1, 1, PdfCell.NO_BORDER, 3f, PdfPCell.ALIGN_LEFT, 9, Font.BOLD, "#5F5F5F"));
			rc.addCell(common(String.valueOf(df2.format(list.get(list.size() - 1).getCash())), 1, 1, PdfCell.NO_BORDER,
					3f, PdfPCell.ALIGN_LEFT, 9, Font.BOLD, "#5F5F5F"));

			PdfPTable pt = new PdfPTable(2);
			pt.setWidthPercentage(40);
			pt.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if (type != 2) {
				pt.addCell(removeBorder(rc, PdfCell.BOX));
				pt.addCell(String.valueOf(df2.format(list.get(list.size() - 1).getRecharge())));
			}
			if (type != 1) {
				String t = (type == 2) ? "DETECTION" : "DETECTION (-)";
				pt.addCell(common(t, 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
				pt.addCell(String.valueOf(df2.format(list.get(list.size() - 1).getDetection())));
			}

			pt.addCell(common("CGST(9%)", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));

			pt.addCell(common(String.valueOf(df2.format(tot_09)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));
			pt.addCell(common("SGST(9%)", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_09)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));
			pt.addCell(common("MSO NET", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_82)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));

			pt.addCell(common("TOTAL", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_82 + tot_09 + tot_09)), 1, 1, PdfCell.BOX, 6f,
					PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			document.add(new Paragraph("\n"));
			document.add(pt);
			document.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static PdfPCell header(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#ffffff"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setBackgroundColor(Color.decode("#e70074"));
		cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		return cell;
	}

	public void exportPDFIncludingGST(MsoMaster msoobj, List<RechargeLogDTO> reportList, int type, int datetype,
			int reporttype, int operatorid, int month, int year, String fdate, String tdate,
			HttpServletResponse response) {

		try {
			System.out.println("operator id " + operatorid);
			Document document = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(document, response.getOutputStream());
			Image image = Image.getInstance(msoobj.getMsoLogo());

			image.scaleAbsoluteHeight(37);
			image.scaleAbsoluteWidth(77);

			Font font = new Font();
			font.setSize(13f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#008080"));
			Font fo = new Font();
			fo.setSize(11f);
			fo.setStyle(Font.BOLD);
			fo.setColor(Color.decode("#A53E6D"));
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk mc = new Chunk(image, 0, -20);
			Chunk title = null;
			String rename = "";
			switch (type) {
			case 1:
				if (datetype == 1) {
					title = new Chunk("DATEWISE RECHARGE REPORT", font);
					rename = "Datewise_Rechagre_Report-" + fdate + " - " + tdate + ".pdf";

				} else if (datetype == 2) {
					title = new Chunk("MONTHWISE RECHARGE REPORT", font);
					rename = "Monthwise_Rechagre_Report-" + Dateformat.getmonth1(month) + " " + year + ".pdf";

				}
				break;
			case 2:
				if (datetype == 1) {
					title = new Chunk("MONTHWISE DETECTION REPORT", font);
					rename = "Datewise_Detection_report" + fdate + " - " + tdate + ".pdf";

				} else if (datetype == 2) {
					title = new Chunk("MONTHWISE DETECTION REPORT", font);
					rename = "Monthwise_Detection_report" + Dateformat.getmonth1(month) + " " + year + ".pdf";

				}
				break;
			default:
				if (datetype == 1) {
					title = new Chunk("MONTHWISE RECHARGE AND DETECTION REPORT", font);
					rename = "Datewise_Recharge_And_Detection_Report" + fdate + " - " + tdate + ".pdf";

				} else if (datetype == 2) {
					title = new Chunk("MONTHWISE RECHARGE AND DETECTION REPORT", font);
					rename = "Monthwise_Recharge_And_Detection_Report" + Dateformat.getmonth1(month) + " " + year
							+ ".pdf";

				}
				break;
			}

			Paragraph paragraph = new Paragraph();
			paragraph.add(mc);
			paragraph.add(g);
			paragraph.add(title);
			paragraph.add(g);
			paragraph.add("\n");

			PdfPTable lcoDetails = new PdfPTable(1);
			lcoDetails.addCell(noBorder("", 1, 1, PdfCell.NO_BORDER));

			switch (type) {
			case 1:
				if (datetype == 1) {
					lcoDetails.addCell(noBorder("FROM : " + fdate, 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("TO : " + tdate, 1, 1, PdfCell.NO_BORDER));
				} else if (datetype == 2) {
					lcoDetails.addCell(
							noBorder("MONTH : " + Dateformat.getmonth1(month).toUpperCase(), 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("YEAR : " + year, 1, 1, PdfCell.NO_BORDER));
				}

				lcoDetails.addCell(noBorder("TYPE : " + "RECHARGE", 1, 1, PdfCell.NO_BORDER));
				break;
			case 2:
				if (datetype == 1) {
					lcoDetails.addCell(noBorder("FROM : " + fdate, 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("TO : " + tdate, 1, 1, PdfCell.NO_BORDER));
				} else if (datetype == 2) {

					lcoDetails.addCell(
							noBorder("MONTH : " + Dateformat.getmonth1(month).toUpperCase(), 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("YEAR : " + year, 1, 1, PdfCell.NO_BORDER));
				}
				lcoDetails.addCell(noBorder("TYPE : " + "DETECTION", 1, 1, PdfCell.NO_BORDER));
				break;
			default:
				if (datetype == 1) {
					lcoDetails.addCell(noBorder("FROM : " + fdate, 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("TO : " + tdate, 1, 1, PdfCell.NO_BORDER));
				} else if (datetype == 2) {

					lcoDetails.addCell(
							noBorder("MONTH : " + Dateformat.getmonth1(month).toUpperCase(), 1, 1, PdfCell.NO_BORDER));
					lcoDetails.addCell(noBorder("YEAR : " + year, 1, 1, PdfCell.NO_BORDER));
				}
				lcoDetails.addCell(noBorder("TYPE : " + "RECHARGE & DETECTION", 1, 1, PdfCell.NO_BORDER));
				break;
			}
			if (operatorid != 0) {
				lcoDetails.addCell(noBorder("LCO : " + common.getoperatorname(operatorid), 1, 1, PdfCell.NO_BORDER));
			} else {
				lcoDetails.addCell(noBorder("LCO : " + "ALL LCO", 1, 1, PdfCell.NO_BORDER));
			}
			PdfPTable msoDetails = new PdfPTable(1);
			msoDetails.setWidthPercentage(100);
			msoDetails.addCell(noBorder("MSO DETAILS", 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoName(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoStreet(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoArea(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoState(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(Integer.toString(msoobj.getMsoPincode()), 1, 1, PdfCell.NO_BORDER));

			float width[] = { 2.6f, 1.4f };
			PdfPTable mergeTable = new PdfPTable(width);
			mergeTable.setWidthPercentage(100);
			mergeTable.addCell(removeBorder(lcoDetails, PdfPCell.NO_BORDER));
			mergeTable.addCell(removeBorder(msoDetails, PdfPCell.NO_BORDER));
			paragraph.add("\n");

			HeaderFooter header = new HeaderFooter(new Phrase(paragraph), false);
			header.setBorder(Rectangle.BOTTOM);
			header.setAlignment(Element.ALIGN_CENTER);
			document.setHeader(header);

			Image ridsys = Image.getInstance(msoobj.getMsoLogo());
			ridsys.scaleAbsoluteHeight(17);
			ridsys.scaleAbsoluteWidth(57);
			Chunk chunk = new Chunk(ridsys, 0, -10);

			Date date = new Date();
			String currDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(date);
			Font f = new Font();
			f.setSize(8f);
			f.setColor(Color.decode("#555555"));
			Paragraph ph1 = new Paragraph("", f);
			ph1.add("Generated on : " + currDate);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			document.setFooter(footer);
			document.open();

			document.add(mergeTable);
			Paragraph p = new Paragraph(
					"______________________________________________________________________________\n");
			p.add("\n");

			document.add(p);

			Paragraph p1 = new Paragraph();
			String sub_title = "";
			if (reporttype == 0) {
				sub_title = "CHEQUE RECHARGE REPORT";
			} else if (reporttype == 1) {
				sub_title = "CASH RECHARGE REPORT";
			} else if (reporttype == 2) {
				sub_title = "ACCOUNT TRANSFER RECHARGE REPORT";
			} else if (reporttype == 3) {
				sub_title = "ONLINE RECHARGE REPORT";
			} else if (reporttype == 4) {
				sub_title = "ALL MODE RECHARGE REPORT";
			}
			System.out.println("sub_title :::" + sub_title);

			// p1.add(mc);
			p1.add(g);
			p1.add(sub_title);
			p1.add(g);
			p1.add("\n");
			p1.add("\n");
			p1.add("\n");

			document.add(p1);
			System.out.println("check array index before ");
//			float one[] = { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 2f, 1f };
//			float two[] = { 0.8f, 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 2f, 1f };
			float one[] = { 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 2f, 1f };
			float two[] = { 0.8f, 2.4f, 1.2f, 1.2f, 1.5f, 2f, 1f };
			float column[] = type == 3 ? one : two;
			System.out.println("check array index after ");

			PdfPTable table = new PdfPTable(column);
			table.setWidthPercentage(100);
			table.setHeaderRows(1);
			table.addCell(header("S.No", 1, 1, PdfCell.BOX));
//			table.addCell(header("LCO ID", 1, 1, PdfCell.BOX));
			table.addCell(header("LCO NAME", 1, 1, PdfCell.BOX));
			table.addCell(header("REMARKS", 1, 1, PdfCell.BOX));
			table.addCell(header("MODE", 1, 1, PdfCell.BOX));
			table.addCell(header("TYPE", 1, 1, PdfCell.BOX));
			table.addCell(header("TRANSACTION DATE", 1, 1, PdfCell.BOX));
			table.addCell(header("AMOUNT", 1, 1, PdfCell.BOX));
			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;

			if (reportList.size() > 0) {
				for (RechargeLogDTO s : reportList) {
					System.out.println("1111111111111" + reportList.size());
					if (operatorid == 0) {
						System.out.println("yes op");

						table.addCell(records(String.valueOf(i), 1, 1, PdfCell.BOX, i, type));
//						table.addCell(records(String.valueOf(s.getOperatorid()), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getOperatorname(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getTransactionremarks(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getPackagename(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getTransactiongroupname(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getTransactiondate(), 1, 1, PdfCell.BOX, i, type));

						table.addCell(rightAlign1(String.valueOf(s.getTotal()), 1, 1, PdfCell.BOX, i));
						i++;
					} else {

						int y = reportList.size();
						if (i == 1) {
							table.addCell(records(String.valueOf(i), 1, y, PdfCell.BOX, i, type));
//							table.addCell(records(String.valueOf(s.getOperatorid()), 1, y, PdfCell.BOX, i, type));
							table.addCell(records(s.getOperatorname(), 1, y, PdfCell.BOX, i, type));
							table.addCell(records(String.valueOf(s.getAddress()), 1, y, PdfCell.BOX, i, type));
						}

						table.addCell(records(s.getPackagename(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getTransactiongroupname(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(records(s.getTransactiondate(), 1, 1, PdfCell.BOX, i, type));
						table.addCell(rightAlign1(String.valueOf(s.getTotal()), 1, 1, PdfCell.BOX, i));
						i++;

					}
				}

			}
			document.add(table);

			double tot_100 = Double.valueOf(df2.format(reportList.get(reportList.size() - 1).getTotal()));
			double tot_82 = Double.valueOf(df2.format(tot_100 * 82 / 100));
			double tot_9 = Double.valueOf(df2.format(tot_100 * 9 / 100));

			PdfPTable rc = new PdfPTable(2);
			rc.setWidthPercentage(100);
			rc.addCell(common("RECHARGE", 2, 1, PdfCell.NO_BORDER, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			PdfPTable pt = new PdfPTable(2);
			pt.setWidthPercentage(40);
			pt.setHorizontalAlignment(Element.ALIGN_RIGHT);
			if (type != 2) {
				pt.addCell(removeBorder(rc, PdfCell.BOX));
				pt.addCell(String.valueOf(reportList.get(reportList.size() - 1).getRecharge()));
			}
			if (type != 1) {
				String t = (type == 2) ? "DETECTION" : "DETECTION (-)";
				pt.addCell(common(t, 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
				pt.addCell(String.valueOf(reportList.get(reportList.size() - 1).getDetection()));
			}

			pt.addCell(common("CGST(9%)", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));

			pt.addCell(common(String.valueOf(df2.format(tot_9)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));
			pt.addCell(common("SGST(9%)", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_9)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));
			pt.addCell(common("MSO NET", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_100 - (tot_9 + tot_9))), 1, 1, PdfCell.BOX, 6f,
					PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));

			pt.addCell(common("TOTAL", 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10, Font.BOLD, "#000000"));
			pt.addCell(common(String.valueOf(df2.format(tot_100)), 1, 1, PdfCell.BOX, 6f, PdfPCell.ALIGN_LEFT, 10,
					Font.BOLD, "#000000"));
			document.add(new Paragraph("\n"));
			document.add(pt);
			document.close();

		} catch (Exception e) {
			System.out.println("exception in excluding" + e.getMessage());
		}
	}

	public static PdfPCell noBorder(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#525252"));
		if (content.startsWith("LCO1")) {
			font.setColor(Color.decode("#032683"));
			font.setStyle(Font.BOLD);
			font.setSize(11f);
		} else if (content.startsWith("MSO")) {
			font.setColor(Color.decode("#DA3800"));
			font.setStyle(Font.BOLD);
			font.setSize(11f);
		}
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	public static PdfPCell common(String content, int colspan, int rowspan, int border, float padding, int align,
			float fsize, int fstyle, String color) {
		Font font = new Font();
		font.setSize(fsize);
		font.setStyle(fstyle);
		font.setColor(Color.decode(color));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(padding);
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
//	        cell.setBackgroundColor(Color.decode("#e70074"));
		cell.setHorizontalAlignment(align);
		return cell;
	}

	public static PdfPCell removeBorder(PdfPTable table, int border) {
		PdfPCell cell = new PdfPCell(table);
		cell.setBorder(border);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	public PdfPCell records(String content, int colspan, int rowspan, int border, int index, int type) {
		Font font = new Font();
		font.setSize(9f);
		font.setColor(Color.decode("#000000"));
		if (content.equals("DETECTION") && type == 3) {
			font.setColor(Color.RED);
		}
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		if (index % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#F2F2F2"));
		}
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public static PdfPCell rightAlign1(String content, int colspan, int rowspan, int border, int index) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#000000"));
		if (index == 0) {
			font.setSize(11f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#0A9305"));
		}
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		if (index % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#F2F2F2"));
		}
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public void pdfexporterNotAllocated(MsoMaster msoobj, String ip, List<SmartcardAllocation> notallocatedlist,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

//			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("NOT ALLOCATED SMARTCARD");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();
			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));// 0098B0
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("NOT ALLOCATED SMARTCARD", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1 });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CAS TYPE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LOG DATE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CARTON BOX", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);

			int i = 1;
			System.out.println("size:" + notallocatedlist.size());
			for (SmartcardAllocation ac : notallocatedlist) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table3.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(String.valueOf(ac.getCasname()), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getCreatedate(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(String.valueOf(ac.getCottonbox()), PdfPCell.ALIGN_LEFT, i));
				i++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in pdfexporterNotAllocated" + e.getMessage());

		}
	}

	public void exporterPackageReport(MsoMaster mso, String ip, PackagesDTO packageObject,
			List<AddonPackDTO> addonDetailsList, List<channel> ftaChannelList, List<channel> alacarteChannelList,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image image = Image.getInstance(mso.getMsoLogo());
			image.scaleAbsoluteHeight(37);
			image.scaleAbsoluteWidth(77);

			Font font = new Font();
			font.setSize(13f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#008080"));
			Font fo = new Font();
			fo.setSize(11f);
			fo.setStyle(Font.BOLD);
			fo.setColor(Color.decode("#A53E6D"));
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk mc = new Chunk(image, 0, -20);
			Chunk title = new Chunk("PACKAGE DETAILS REPORT", font);

			Paragraph paragraph = new Paragraph();
			paragraph.add(mc);
			paragraph.add(g);
			paragraph.add(title);
			paragraph.add(g);
			paragraph.add("\n");

			PdfPTable lcoDetails = new PdfPTable(1);
			lcoDetails.addCell(noBorder("", 1, 1, PdfCell.NO_BORDER));
			lcoDetails.addCell(noBorder("BY PACKAGE  :   " + packageObject.getPackagename(), 1, 1, PdfCell.NO_BORDER));

			PdfPTable msoDetails = new PdfPTable(1);
			msoDetails.setWidthPercentage(100);
			msoDetails.addCell(noBorder("MSO DETAILS", 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoName(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoStreet(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoArea(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(
					noBorder(mso.getMsoState() + " - " + String.valueOf(mso.getMsoPincode()), 1, 1, PdfCell.NO_BORDER));

			float width[] = { 2.8f, 1.2f };
			PdfPTable mergeTable = new PdfPTable(width);
			mergeTable.setWidthPercentage(100);
			mergeTable.addCell(removeBorder(lcoDetails, PdfPCell.NO_BORDER));
			mergeTable.addCell(removeBorder(msoDetails, PdfPCell.NO_BORDER));
			paragraph.add("\n");

			HeaderFooter header = new HeaderFooter(new Phrase(paragraph), false);
			header.setBorder(Rectangle.BOTTOM);
			header.setAlignment(Element.ALIGN_CENTER);
			pdf.setHeader(header);

			Date date = new Date();
			String currDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(date);
			Font f = new Font();
			f.setSize(9f);
			f.setColor(Color.decode("#555555"));
			Paragraph ph1 = new Paragraph("", f);
			ph1.add("Generated on : " + currDate);
			ph1.add(g);
			ph1.add("Powered by : ");
			ph1.add("Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();

			pdf.add(mergeTable);

			Paragraph p = new Paragraph(
					"_____________________________________________________________________________\n");

			p.add("\n");
			pdf.add(p);

			PdfPTable packageTable = new PdfPTable(new float[] { 1.4f, 2f, 1.4f, 2f });
			packageTable.setWidthPercentage(100);
			packageTable.addCell(packOddColumn("PACKAGE NAME", 1, 1));
			packageTable.addCell(packEvenColumn(packageObject.getPackagename(), 1, 1));
			packageTable.addCell(packOddColumn("PACKAGE ID", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getPackageid()), 1, 1));
			packageTable.addCell(packOddColumn("NO.OF ADDON", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCount1()), 1, 1));
			packageTable.addCell(packOddColumn("NO.OF ALACARTE", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCount2()), 1, 1));
			packageTable.addCell(packOddColumn("NO.OF FTA CHANNELS", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCount3()), 1, 1));
			packageTable.addCell(packOddColumn("TOTAL CHANNELS", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCount4()), 1, 1));
			packageTable.addCell(packOddColumn("MRP", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getMrp()), 1, 1));
			packageTable.addCell(packOddColumn("TAX", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getTax()), 1, 1));
			packageTable.addCell(packOddColumn("CAS TYPE", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCasname()), 1, 1));
			packageTable.addCell(packOddColumn("PACKAGE RATE", 1, 1));
			packageTable.addCell(packEvenColumn(String.valueOf(packageObject.getCustomeramount()), 1, 1));
			packageTable.addCell(packEvenColumn("", 4, 1));
			packageTable.addCell(packEvenColumn("", 4, 1));
			pdf.add(packageTable);

			if (!alacarteChannelList.isEmpty()) {

				PdfPTable alacarteTable = new PdfPTable(new float[] { 0.8f, 2f, 1f, 3.2f, 1f, 1f });
				alacarteTable.setWidthPercentage(100);
				alacarteTable.addCell(headerAlacarte("A-LA-CARTE", 6, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("SL.NO", 1, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("CHANNEL NAME", 1, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("PRODUCT ID", 1, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("BROADCASTER NAME", 1, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("SERVICE ID", 1, 1, PdfPCell.BOX));
				alacarteTable.addCell(headerAlacarte("RATE", 1, 1, PdfPCell.BOX));

				int i = 1;
				for (channel al : alacarteChannelList) {

					alacarteTable.addCell(recordsAlacarte(String.valueOf(i), 1, 1, PdfPCell.BOX, i));
					alacarteTable.addCell(recordsAlacarte(al.getChannelname(), 1, 1, PdfPCell.BOX, i));
					alacarteTable.addCell(recordsAlacarte(String.valueOf(al.getProduct_id()), 1, 1, PdfPCell.BOX, i));
					alacarteTable.addCell(recordsAlacarte(al.getBroadcastername(), 1, 1, PdfPCell.BOX, i));
					alacarteTable.addCell(recordsAlacarte(String.valueOf(al.getServiceid()), 1, 1, PdfPCell.BOX, i));
					alacarteTable.addCell(recordsAlacarte(String.valueOf(al.getInramount()), 1, 1, PdfPCell.BOX, i));
					i++;

				}

				alacarteTable.addCell(packEvenColumn("", 6, 1));
				alacarteTable.addCell(packEvenColumn("", 6, 1));
				pdf.add(alacarteTable);
			}

			if (addonDetailsList.size() > 0) {

				PdfPTable table = new PdfPTable(new float[] { 0.7f, 2.5f, 2.5f, 1.2f, 1f });
				table.setWidthPercentage(100);
				table.setHeaderRows(2);
				table.addCell(header("ADDON PACKAGE", 5, 1, PdfCell.BOX));
				table.addCell(header("SL.NO", 1, 1, PdfCell.BOX));
				table.addCell(header("ADDON PACKAGE NAME", 1, 1, PdfCell.BOX));
				table.addCell(header("BROADCASTER NAME", 1, 1, PdfCell.BOX));
				table.addCell(header("NO.OF CHANNELS", 1, 1, PdfCell.BOX));
				table.addCell(header("ADDON RATE", 1, 1, PdfCell.BOX));
				System.out.println("pdfpacakgereportstart&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
				int k = 1;
				for (AddonPackDTO s : addonDetailsList) {
					System.out.println("pdfpacakgereportstart&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&+addonchan"
							+ s.getAddonpackagename() + "count:" + s.getCount());
					table.addCell(records2(String.valueOf(k), 1, 1, PdfCell.BOX, k));
					table.addCell(records(s.getAddonpackagename(), 1, 1, PdfCell.BOX, k));
					table.addCell(records2(s.getBroadcastername(), 1, 1, PdfCell.BOX, k));
					table.addCell(rightCenter(String.valueOf(s.getCount()), 1, 1, PdfCell.BOX));

					Paragraph bp = new Paragraph("BP = " + s.getRate(),
							new Font(Font.HELVETICA, 8, Font.ITALIC, Color.gray));
					Paragraph tax = new Paragraph("Tax = " + s.getTax(),
							new Font(Font.HELVETICA, 8, Font.ITALIC, Color.gray));
					Paragraph ca = new Paragraph(String.valueOf(s.getCustomeramount()),
							new Font(Font.HELVETICA, 11, Font.BOLD, Color.decode("#17AB00")));
					Paragraph mg = new Paragraph();
					mg.add(bp);
					mg.add(tax);
					mg.add("\n");
					mg.add(ca);
					table.addCell(amount(mg, 1, 2, PdfCell.BOX));

					PdfPTable inner = new PdfPTable(new float[] { 0.5f, 2.4f, 0.6f });
					inner.addCell(header1("PRODUCT ID", 1, 1, PdfCell.BOX));
					inner.addCell(header1("CHANNEL NAME", 1, 1, PdfCell.BOX));
					inner.addCell(header1("RATE", 1, 1, PdfCell.BOX));
					System.out.println("pdfpacakgereportstart&" + s.getAddonchannellist().length());
					if (s.getAddonchannelname() != null && !s.getAddonchannelname().isEmpty()) {

						for (channel ch : s.getAddonchannelname()) {
							System.out.println("size:" + s.getAddonchannelname().size());
							System.out.println("chnane:" + ch.getChannelname() + "prodid" + ch.getProduct_id()
									+ "inamount:" + ch.getInramount());
							inner.addCell(records1(String.valueOf(ch.getChannelid()), 1, 1, PdfCell.BOX));
							inner.addCell(records1(ch.getChannelname(), 1, 1, PdfCell.BOX));
							inner.addCell(rightAlign(String.valueOf(ch.getInramount()), 1, 1, PdfCell.BOX));
							System.out.println("check");
						}
						System.out.println("check");
					}
					System.out.println("check");
					table.addCell(records("", 1, 1, PdfCell.BOX, k));
					table.addCell(removeBorder1(inner, 3, 1, PdfCell.BOX));
					k++;

					System.out.println("check");
				}
				table.addCell(packEvenColumn("", 5, 1));
				table.addCell(packEvenColumn("", 5, 1));
				pdf.add(table);
				System.out.println("check2");
			}
			System.out.println("pdfpacakgereportstart ftachannells");
			if (ftaChannelList.size() > 0) {

				PdfPTable ftaTable = new PdfPTable(new float[] { 0.8f, 2f, 1f, 3.2f, 1f });
				ftaTable.setWidthPercentage(100);
				ftaTable.setHeaderRows(2);
				ftaTable.addCell(headerFTA("FTA CHANNELS", 5, 1, PdfPCell.BOX));
				ftaTable.addCell(headerFTA("SL.NO", 1, 1, PdfPCell.BOX));
				ftaTable.addCell(headerFTA("CHANNEL NAME", 1, 1, PdfPCell.BOX));
				ftaTable.addCell(headerFTA("PRODUCT ID", 1, 1, PdfPCell.BOX));
				ftaTable.addCell(headerFTA("BROADCASTER NAME", 1, 1, PdfPCell.BOX));
				ftaTable.addCell(headerFTA("SERVICE ID", 1, 1, PdfPCell.BOX));

				int j = 1;
				for (channel fta : ftaChannelList) {

					ftaTable.addCell(recordsFTA(String.valueOf(j), 1, 1, PdfPCell.BOX, j));
					ftaTable.addCell(recordsFTA(fta.getChannelname(), 1, 1, PdfPCell.BOX, j));
					ftaTable.addCell(recordsFTA(String.valueOf(fta.getProduct_id()), 1, 1, PdfPCell.BOX, j));
					ftaTable.addCell(recordsFTA(fta.getBroadcastername(), 1, 1, PdfPCell.BOX, j));
					ftaTable.addCell(recordsFTA(String.valueOf(fta.getServiceid()), 1, 1, PdfPCell.BOX, j));
					j++;

				}
				ftaTable.addCell(packEvenColumn("", 5, 1));
				ftaTable.addCell(packEvenColumn("", 5, 1));
				pdf.add(ftaTable);
			}
			System.out.println("pdfpacakgereportstart*******************************");
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in exporterPackageReport:" + e.getMessage());
		}

	}

	public static PdfPCell recordsFTA(String content, int colspan, int rowspan, int border, int index) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#1C1C1C"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(5f);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		if (index % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#F7EDF9"));
		}
		return cell;
	}

	public static PdfPCell removeBorder1(PdfPTable table, int colspan, int rowspan, int border) {
		PdfPCell cell = new PdfPCell(table);
		cell.setBorder(border);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setPadding(8f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	public static PdfPCell rightAlign(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(8f);
		font.setColor(Color.decode("#000000"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(4f);
		cell.setBorderColor(Color.decode("#D4D4D4"));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public static PdfPCell records1(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(8f);
		font.setColor(Color.decode("#000000"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(4f);
		cell.setBorderColor(Color.decode("#D4D4D4"));
		return cell;
	}

	public static PdfPCell header1(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(8f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#282827"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(4f);
		cell.setBorderColor(Color.decode("#D4D4D4"));
		return cell;
	}

	public static PdfPCell amount(Paragraph content, int colspan, int rowspan, int border) {
		PdfPCell cell = new PdfPCell(content);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		return cell;
	}

	public static PdfPCell rightCenter(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#000000"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	public static PdfPCell records(String content, int colspan, int rowspan, int border, int index) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#4747FF"));
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(8f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		return cell;
	}

	public static PdfPCell packOddColumn(String content, int colspan, int rowspan) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#FFFFFF"));
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setBorder(PdfPCell.BOX);
		cell.setPadding(5f);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		cell.setBackgroundColor(Color.decode("#5C6BC0"));
		return cell;
	}

	public static PdfPCell packEvenColumn(String content, int colspan, int rowspan) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#252525"));
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		if (colspan > 1) {
			cell.setBorder(PdfPCell.NO_BORDER);
		} else {
			cell.setBorder(PdfPCell.BOX);
		}
		cell.setPadding(5f);
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		cell.setBackgroundColor(Color.decode("#FFFFFF"));
		return cell;
	}

	public static PdfPCell headerAlacarte(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#ffffff"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		cell.setBackgroundColor(Color.decode("#EF5350"));
		cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		return cell;
	}

	public static PdfPCell recordsAlacarte(String content, int colspan, int rowspan, int border, int index) {
		Font font = new Font();
		font.setSize(10f);
		font.setColor(Color.decode("#1C1C1C"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(5f);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		if (index % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#FFEBEE"));
		}
		return cell;
	}

	public static PdfPCell headerFTA(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#ffffff"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B6B6B6"));
		cell.setBackgroundColor(Color.decode("#AB47BC"));
		cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		return cell;
	}

	public static PdfPCell records2(String content, int colspan, int rowspan, int border, int index) {
		Font font = new Font();
		font.setSize(9f);
		font.setColor(Color.decode("#000000"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		return cell;
	}

	public void exporterPackageMasterReport(MsoMaster msoobj, List<PackagesDTO> base_content,
			List<AddonPackDTO> addon_content, List<AlacarteDTO> alacarte_content, String casname,
			HttpServletResponse response) {

		try {

			System.out.println("startpdfreport******************");
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image image = Image.getInstance(msoobj.getMsoLogo());
			image.scaleAbsoluteHeight(37);
			image.scaleAbsoluteWidth(77);
			Font font = new Font();
			font.setSize(13f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#008080"));

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk mc = new Chunk(image, 0, -20);
			Chunk title = new Chunk("CASWISE PRODUCT REPORT", font);
			Paragraph paragraph = new Paragraph();
			paragraph.add(mc);
			paragraph.add(g);
			paragraph.add(title);
			paragraph.add(g);
			paragraph.add("\n");

			float inrcl[] = { 2f, 2f };
			PdfPTable cas = new PdfPTable(inrcl);
			cas.setWidthPercentage(20);
			cas.addCell(cas("CAS", 1, 1, PdfCell.BOX));
			cas.addCell(records2(casname, 1, 1, PdfCell.BOX, 1));

			PdfPTable space1 = new PdfPTable(1);
			space1.setWidthPercentage(100);
			space1.addCell(noBorder(" ", 1, 1, PdfCell.NO_BORDER));

			PdfPTable space = new PdfPTable(1);
			space.setWidthPercentage(100);
			space.addCell(noBorder(" ", 1, 1, PdfCell.NO_BORDER));

			PdfPTable msoDetails = new PdfPTable(1);
			msoDetails.setWidthPercentage(100);
			msoDetails.addCell(noBorder("MSO DETAILS", 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoName(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoStreet(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoArea(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(msoobj.getMsoState() + " - " + String.valueOf(msoobj.getMsoPincode()), 1, 1,
					PdfCell.NO_BORDER));

			float width1[] = { 2f, 8f };
			PdfPTable mergeTable1 = new PdfPTable(width1);
			mergeTable1.setWidthPercentage(100);
			mergeTable1.addCell(removeBorder(cas, PdfPCell.NO_BORDER));
			mergeTable1.addCell(removeBorder(space1, PdfPCell.NO_BORDER));

			float width[] = { 6f, 5f };
			PdfPTable mergeTable = new PdfPTable(width);
			mergeTable.setWidthPercentage(100);
			mergeTable.addCell(removeBorder(space, PdfPCell.NO_BORDER));
			mergeTable.addCell(removeBorder(msoDetails, PdfPCell.NO_BORDER));

			paragraph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(paragraph), false);
			header.setBorder(Rectangle.BOTTOM);
			header.setAlignment(Element.ALIGN_CENTER);
			pdf.setHeader(header);

			Date date = new Date();
			String currDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(date);
			Font f = new Font();
			f.setSize(9f);
			f.setColor(Color.decode("#555555"));
			Paragraph ph1 = new Paragraph("", f);
			ph1.add("Generated on : " + currDate);
			ph1.add(g);
			ph1.add("Powered by : ");
			ph1.add("Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();

			pdf.add(mergeTable1);
			pdf.add(mergeTable);
			Paragraph paragraphs = new Paragraph(
					"______________________________________________________________________________\n\n");
			pdf.add(paragraphs);

			Font fon = new Font();
			fon.setSize(13f);
			fon.setStyle(Font.BOLD);
			fon.setColor(Color.decode("#D3068C"));

			Chunk name1 = new Chunk("BASE PACKAGE", fon);
			Paragraph package1 = new Paragraph();
			package1.add(g);
			package1.add(name1);
			package1.add(g);

			Chunk name2 = new Chunk("ADDON PACKAGE", fon);
			Paragraph package2 = new Paragraph();
			package2.add(g);
			package2.add(name2);
			package2.add(g);

			Chunk name3 = new Chunk("ALACARTE", fon);
			Paragraph package3 = new Paragraph();
			package3.add(g);
			package3.add(name3);
			package3.add(g);

			Paragraph line = new Paragraph("\n");
			float column[] = { 0.8f, 1.4f, 3f, 3f,3f };
			PdfPTable table = new PdfPTable(column);
			table.setWidthPercentage(100);
			table.setHeaderRows(1);
			System.out.println("base size:" + base_content.size());

			table.addCell(header("SL.NO", 1, 1, PdfCell.BOX));
			table.addCell(header("PRODUCT ID", 1, 1, PdfCell.BOX));
			table.addCell(header("PRODUCT NAME (Status)", 1, 1, PdfCell.BOX));
			table.addCell(header("BROADCASTER NAME", 1, 1, PdfCell.BOX));
			table.addCell(header("PROGRAMS", 1, 1, PdfCell.BOX));

			int i = 1;

			if (!base_content.isEmpty()) {
				System.out.println("base start************");
				for (PackagesDTO s : base_content) {

					table.addCell(records2(String.valueOf(i), 1, 1, PdfCell.BOX, i));
					table.addCell(records2(String.valueOf(s.getCasproductid()), 1, 1, PdfCell.BOX, i));
					table.addCell(records2(s.getPackagename() + " (" + (s.isIsactive() ? "Active" : "Deactive") + ")",
							1, 1, PdfCell.BOX, i));
					table.addCell(records2("No Broadcaster", 1, 1, PdfCell.BOX, i));
					float inrclm[] = { 2.2f, 0.6f };
					PdfPTable inner = new PdfPTable(inrclm);

					if (!s.getChannellist().isEmpty()) {
						for (ChannelDTO ch : s.getChannellistname()) {
							System.out.println("base channellistname************" + s.getChannellistname());
							inner.addCell(records1(ch.getChannel_name() + " (" + ch.getService_id() + ")", 1, 1,
									PdfCell.BOX));
							inner.addCell(records3(String.valueOf(String.format("%.2f", ch.getInr_amt())), 1, 1,
									PdfCell.BOX));
						}

					}
					System.out.println("base **********************" + s.getChannellist());
					System.out.println("base start************" + s.getPackagename());
					table.addCell(inner);
					i++;

				}
//				System.out.println("base &&&&&&&&&&&&&&&&&&&&&&&&&");
			}

//			System.out.println("addon start************");
			PdfPTable table2 = new PdfPTable(column);
			table2.setWidthPercentage(100);
			table2.setHeaderRows(1);
			System.out.println("addon_content size:" + addon_content.size());

			table2.addCell(header("SL.NO", 1, 1, PdfCell.BOX));
			table2.addCell(header("PRODUCT ID", 1, 1, PdfCell.BOX));
			table2.addCell(header("PRODUCT NAME (Status)", 1, 1, PdfCell.BOX));
			table2.addCell(header("BROADCASTER NAME", 1, 1, PdfCell.BOX));
			table2.addCell(header("PROGRAMS", 1, 1, PdfCell.BOX));

			int j = 1;
			if (!addon_content.isEmpty()) {
				for (AddonPackDTO s : addon_content) {
//					System.out.println("addon:" + s.getAddonchannellist());
					table2.addCell(records2(String.valueOf(j), 1, 1, PdfCell.BOX, j));
					table2.addCell(records2(String.valueOf(s.getCasproductid()), 1, 1, PdfCell.BOX, j));
					table2.addCell(
							records2(s.getAddonpackagename() + " (" + (s.isIsactive() ? "Active" : "Deactive") + ")", 1,
									1, PdfCell.BOX, j));
					table2.addCell(records2(s.getBroadcastername(), 1, 1, PdfCell.BOX, j));
					float inrclm[] = { 2.2f, 0.6f };
					PdfPTable inner = new PdfPTable(inrclm);

					if (!s.getChannellist().isEmpty() && s.getChannellist() != null
							&& !"null".equals(s.getChannellist())) {
						System.out.println("addon:" + s.getAddonchannellist() + "channellsit:" + s.getChannellist());
						for (ChannelDTO ch : s.getChannellist()) {
							System.out.println("channellsit***********:" + s.getChannellist());
							inner.addCell(records1(ch.getChannel_name() + " (" + ch.getService_id() + ")", 1, 1,
									PdfCell.BOX));
							inner.addCell(records3(String.valueOf(String.format("%.2f", ch.getInr_amt())), 1, 1,
									PdfCell.BOX));
						}
					}

					table2.addCell(inner);
					j++;
				}
			}

			PdfPTable table3 = new PdfPTable(column);
			table3.setWidthPercentage(100);
			table3.setHeaderRows(1);
			System.out.println("alacartecontent size:" + alacarte_content.size());

			table3.addCell(header("SL.NO", 1, 1, PdfCell.BOX));
			table3.addCell(header("PRODUCT ID", 1, 1, PdfCell.BOX));
			table3.addCell(header("PRODUCT NAME (Status)", 1, 1, PdfCell.BOX));
			table3.addCell(header("BROADCASTER NAME", 1, 1, PdfCell.BOX));
			table3.addCell(header("PROGRAMS", 1, 1, PdfCell.BOX));

			int k = 1;
			if (!alacarte_content.isEmpty()) {
				for (AlacarteDTO s : alacarte_content) {

					table3.addCell(records2(String.valueOf(k), 1, 1, PdfCell.BOX, k));
					table3.addCell(records2(String.valueOf(s.getCasproductid()), 1, 1, PdfCell.BOX, k));
					table3.addCell(records2(s.getProductname() + " (" + (s.isIsactive() ? "Active" : "Deactive") + ")",
							1, 1, PdfCell.BOX, k));
					table3.addCell(records2(s.getBroadcastername(), 1, 1, PdfCell.BOX, k));
					float inrclm[] = { 2.2f, 0.6f };
					PdfPTable inner = new PdfPTable(inrclm);
					inner.addCell(records1(s.getChannelname() + " (" + s.getServiceid() + ")", 1, 1, PdfCell.BOX));
					inner.addCell(records3(String.valueOf(String.format("%.2f", s.getRate())), 1, 1, PdfCell.BOX));
					table3.addCell(inner);
					k++;
				}
			}

			pdf.add(package1);
			pdf.add(line);
			pdf.add(table);
			pdf.add(line);
			pdf.add(package2);
			pdf.add(line);
			pdf.add(table2);
			pdf.add(line);
			pdf.add(package3);
			pdf.add(line);
			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in exporterPackageMasterReport:" + e.getMessage());

		}
	}

	public static PdfPCell records3(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(8f);
		font.setColor(Color.decode("#000000"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(4f);
		cell.setBorderColor(Color.decode("#D4D4D4"));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public static PdfPCell cas(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(10f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#ffffff"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6f);
		cell.setBorderColor(Color.decode("#B9B6B6"));
		cell.setBackgroundColor(Color.decode("#e70074"));
		cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		return cell;
	}

	public void exporterAllocatedSmartcardReport(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("ALLOCATED SMARTCARD");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();
			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));// 0098B0
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("ALLOCATED SMARTCARD", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1 });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LCO NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CAS NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("EMI", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CARTON BOX", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);

			int i = 1;
			System.out.println("size:" + list.size());
			for (SmartcardAllocation ac : list) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table3.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getCasname(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getEmidisplay(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT, i));
				i++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Error in exporterAllocatedSmartcardReport : " + e.getMessage());
		}
	}

	public void exporterDellocatedSmartcardReport(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("DE-ALLOCATED SMARTCARD");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();
			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));// 0098B0
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("DE-ALLOCATED SMARTCARD", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1 });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LCO NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CARTON BOX", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);

			int i = 1;
			System.out.println("size:" + list.size());
			for (SmartcardAllocation ac : list) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table3.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT, i));
				i++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Error in exporterDellocatedSmartcardReport : " + e.getMessage());
		}
	}

	public void exporterReallocatedSmartcardReport(MsoMaster msoobj, List<SmartcardAllocation> list,
			HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("RE-ALLOCATED SMARTCARD");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();
			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);
			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));// 0098B0
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("RE-ALLOCATED SMARTCARD", af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1 });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LCO NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CARTON BOX", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);

			int i = 1;
			System.out.println("size:" + list.size());
			for (SmartcardAllocation ac : list) {
				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table3.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getOperatorname(), PdfPCell.ALIGN_LEFT, i));
				table3.addCell(getCell(ac.getCottonbox(), PdfPCell.ALIGN_LEFT, i));
				i++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Error in exporterReallocatedSmartcardReport : " + e.getMessage());
		}
	}

	public void pdfreportOnlineRecharge(MsoMaster msoobj, List<OnlinePaymentDTO> list_content, int operatorid,
			String fromdate, String todate, int type, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("LCO ONLINE PAYMENT HISTORY");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph();
			PdfPTable table1 = null;
			if (type == 1) {
				pa = new Paragraph(new Phrase("LCO ONLINE PAYMENT HISTORY", af));
				table1 = new PdfPTable(new float[] { .5f, 1.2f, .8f, .8f, .7f, 1, .8f, .8f });

			} else if (type == 2) {
				pa = new Paragraph(new Phrase("SUBLCO ONLINE PAYMENT HISTORY", af));
				table1 = new PdfPTable(new float[] { .5f, 1.2f, .8f, .8f, .7f, 1, .8f, .8f });

			} else if (type == 3) {
				pa = new Paragraph(new Phrase("SUSCRIBER ONLINE PAYMENT HISTORY", af));
				table1 = new PdfPTable(new float[] { .5f, 1f, .8f, .8f, .7f, 1, .8f, .8f });
			}
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
			if (type == 2) {
				table1.addCell(getCell1("SUBLCO NAME", PdfPCell.ALIGN_CENTER));
			} else if (type == 3) {
				table1.addCell(getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
			}
			table1.addCell(getCell1("CONTACT NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("MERCHANT TRANSACTION ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("STATUS", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION DATE", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			for (OnlinePaymentDTO ac : list_content) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getOperatorname().toUpperCase(), PdfPCell.ALIGN_LEFT));
				if (type == 2) {
					table1.addCell(getCell(ac.getRetailername().toUpperCase(), PdfPCell.ALIGN_LEFT));
				} else if (type == 3) {
					table1.addCell(getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT));
				}
				table1.addCell(getCell(String.valueOf(ac.getMobileno()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getOrderid(), PdfPCell.ALIGN_LEFT));
				table1.addCell(
						getCell(String.valueOf(Double.valueOf(df2.format(ac.getAmount()))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(getCell(ac.getResponse(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getStarttime(), PdfPCell.ALIGN_LEFT));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("LCO ONLINE PAYMENT HISTORY PDF Exception:" + e.getMessage());
		}
	}

	public void exportPDFInRechargeHistory(MsoMaster msoobj, List<RechargeLogHistoryDTO> list_content, int operatorid,
			String fromdate, String todate, int type, String smartcard, HttpServletResponse response, CommonClass c) {
		try {

			Document pdf = new Document(PageSize.A4.rotate());
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("Recharge History Report");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(getCell6d("From Date", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#1F3B5D"));
			font14.setSize(10.5f);
			Paragraph p4 = new Paragraph(
					"___________________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = null;
			pa1 = new Paragraph(new Chunk("RECHARGE HISTORY REPORT -" + Dateformat.converttodateymd(fromdate) + " - "
					+ Dateformat.converttodateymd(todate), af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(
					new float[] { .4f, .8f, .7f, .7f, .7f, 1, .7f, .6f, .6f, .6f, 1, 1, .7f, 1, 1, 1.5f, 1.5f });
			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S. N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CUSTOMER NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("ACTION", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("TRANSACTION TYPE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("DAYS", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("OLD BALANCE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LCO AMOUNT", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CURRENT BALANCE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("TRANSACTIN DATE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("USER AGENT", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("ADDRESS", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("AREA NAME", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("CASFORM ID", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);
			int j = 1;
			if (!list_content.isEmpty()) {
				for (RechargeLogHistoryDTO sa : list_content) {
					table3.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER, j));
					table3.addCell(getCell(String.valueOf(sa.getCustomername().toUpperCase()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getReferenceid()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(sa.getProductname(), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(sa.getRemarks2(), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getTransactiongroup()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getDays()), PdfPCell.ALIGN_RIGHT, j));
					table3.addCell(getCell(String.valueOf(sa.getOldbalance()), PdfPCell.ALIGN_RIGHT, j));
					table3.addCell(getCell(String.valueOf(sa.getLcoamount()), PdfPCell.ALIGN_RIGHT, j));
					table3.addCell(getCell(String.valueOf(sa.getCurrentbalance()), PdfPCell.ALIGN_RIGHT, j));
					table3.addCell(getCell(String.valueOf(sa.getTransactiondate()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(sa.getExpirydate(), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getUseragent()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getAddress()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getAreaname()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getBoxid()), PdfPCell.ALIGN_LEFT, j));
					table3.addCell(getCell(String.valueOf(sa.getCasformid()), PdfPCell.ALIGN_LEFT, j));
					j++;
				}
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Error In Recharge History GETPDFREPORT Method : " + e.getMessage());
		}
	}

	public void SubscriberBillreport(MsoMaster msoobj, String ip, boolean isReception, int mon, int yr,
			SubscriberBillDTO reportlist, HttpServletResponse response, CommonClass c)
			throws ClassNotFoundException, DocumentException, IOException {
		try {
			System.out.println("subscriberbill start**************");
			Document pdf = new Document(PageSize.A4);
			pdf.setPageSize(PageSize.A4.rotate());
			String month = String.valueOf(mon);
			String year = String.valueOf(yr);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(" MONTHWISE SUBSCRIBER BILL");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");

			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Paragraph ps = new Paragraph();
			Operator operatorObject = reportlist.getOperator() != null ? reportlist.getOperator() : new Operator();

			SubscriberMst subscriberObject = reportlist.getSubscriber() != null ? reportlist.getSubscriber()
					: new SubscriberMst();
			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			System.out.println("subscriberbill start1**************");
			table2.addCell(getCell8dup("OPERATOR DETAILS", operatorObject.getOperatorname(),
					String.valueOf(operatorObject.getOperatorid()), operatorObject.getArea(),
					operatorObject.getState() + "-" + String.valueOf(operatorObject.getPincode()),
					String.valueOf(operatorObject.getContactnumber1()), operatorObject.getMail()));
			table2.addCell(cell);
			System.out.println("subscriberbill start2**************");
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(12.8f);
			Paragraph p4 = new Paragraph(
					"____________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			String date = Dateformat.curdate();
			pdf.add(Chunk.NEWLINE);
			{
				PdfPTable table10 = new PdfPTable(new float[] { 1.5f, 0.5f, 1.5f });
				table10.setWidthPercentage(100);
				table10.addCell(getCell1("SUBSCRIBER DETAILS", PdfPCell.ALIGN_CENTER));
				table10.addCell(getCellB("", PdfPCell.NO_BORDER));
				table10.addCell(getCell1("BILL INFORMATION", PdfPCell.ALIGN_CENTER));
				table10.setHeaderRows(1);
				PdfPTable tabledup = new PdfPTable(new float[] { 0.5f, 0.5f });
				tabledup.addCell(headDateTable("SUBSCRIBER ID:", 1, 1, PdfPCell.NO_BORDER));
				tabledup.addCell(headDateTable2(String.valueOf(subscriberObject.getId()), 1, 1, PdfPCell.NO_BORDER));
				tabledup.addCell(headDateTable("NAME:", 1, 1, PdfPCell.NO_BORDER));
				System.out.println("subscriberbill star88888**************");
				tabledup.addCell(
						headDateTable2(subscriberObject.getCustomername().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
				tabledup.addCell(headDateTable("ADDRESS: ", 1, 1, PdfPCell.NO_BORDER));
				tabledup.addCell(headDateTable2(subscriberObject.getAddress().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
				tabledup.addCell(headDateTable("CONTACT:", 1, 1, PdfPCell.NO_BORDER));
				System.out.println("subscriberbill start3**************");
				tabledup.addCell(
						headDateTable2(String.valueOf(subscriberObject.getMobileno()), 1, 1, PdfPCell.NO_BORDER));
				System.out.println("subscriberbill start3**************");
				PdfPTable tabledup2 = new PdfPTable(new float[] { 0.5f, 0.5f });
				tabledup2.addCell(headDateTable("BILL NO:", 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable2(reportlist.getBillNo(), 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable("DATE: ", 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable2(date, 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable("GST NO: ", 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable2(msoobj.getGstNo(), 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable("PAN NO: ", 1, 1, PdfPCell.NO_BORDER));
				tabledup2.addCell(headDateTable2(msoobj.getPanNo(), 1, 1, PdfPCell.NO_BORDER));
				table10.addCell(tabledup);
				table10.addCell(getCellB("", PdfPCell.NO_BORDER));
				table10.addCell(tabledup2);

				pdf.add(table10);
			}

			pdf.add(Chunk.NEWLINE);
			List<SubBillDTO> billlist = new ArrayList<>();

			List<RechargeLogDTO> rlist = new ArrayList<>();
			if (!reportlist.getSmartcards().isEmpty()) {
				for (String s : reportlist.getSmartcards()) {
					double totmrp = 0.0;
					double tottax = 0.0;
					double tot = 0.0;
					double basepackamt = 0.0;
					double addonamt = 0.0;
					double alacarteamt = 0.0;
					rlist.addAll(c.rechargeList(s, month, yr, isReception));

					SubBillDTO sb = new SubBillDTO();

					PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.5f, 1f, 1f, .7f, 1f, 1, 1, 1 });
					table1.setWidthPercentage(100);
					table1.setHeaderRows(3);
					table1.addCell(designCell4("RECHARGE DETAILS ", 9, 1, PdfPCell.BOX));
					table1.addCell(designCell4smart("SMARTCARD : " + s.toUpperCase(), 9, 1, PdfPCell.BOX));
					table1.addCell(getCell1("#", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("DATE", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("PACKAGE", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("PACKAGE TYPE", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("SUBSCRITION DAYS", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("PRICE", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("TAX", PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell1("TOTAL COST", PdfPCell.ALIGN_CENTER));

					int i = 1;
					String productlist = "";
					for (RechargeLogDTO ac : rlist) {
						productlist += String.valueOf(ac.getPackageid()) + ",";
						table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
						table1.addCell(getCell(ac.getTransaction_date(), PdfPCell.ALIGN_LEFT, i));
						table1.addCell(getCell(ac.getPackagename(), PdfPCell.ALIGN_LEFT, i));
						table1.addCell(getCell(ac.getTransactiongroupname(), PdfPCell.ALIGN_LEFT, i));
						table1.addCell(getCell(String.valueOf(ac.getDays()), PdfPCell.ALIGN_LEFT, i));
						if (ac.getExpirydate() == null) {
							table1.addCell(getCell("NA", PdfPCell.ALIGN_LEFT, i));
						} else {
							table1.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, i));
						}
						table1.addCell(getCell(String.valueOf(ac.getMrp()), PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(getCell(String.valueOf(ac.getTax()), PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(getCell(String.valueOf(ac.getCustomeramount()), PdfPCell.ALIGN_RIGHT, i));

						switch (ac.getTransactiongrouptype()) {
						case 2:
							basepackamt += ac.getCustomeramount().doubleValue();
							break;
						case 3:
							addonamt += ac.getCustomeramount().doubleValue();
							break;
						case 4:
							alacarteamt += ac.getCustomeramount().doubleValue();
							break;
						default:
							break;
						}
						totmrp += ac.getMrp().doubleValue();
						tottax += ac.getTax().doubleValue();
						tot += ac.getCustomeramount().doubleValue();
						i++;
					}

					table1.addCell(getCell5("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(totmrp))),
							PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(tottax))),
							PdfPCell.ALIGN_RIGHT));
					table1.addCell(
							getCellT(String.valueOf(Double.parseDouble(formatter.format(tot))), PdfPCell.ALIGN_RIGHT));
					sb.setSmartcard(s);
					sb.setBasic_price(totmrp);
					sb.setTax(tottax);
					sb.setCustomer_amount(tot);
					sb.setBase(basepackamt);
					sb.setAddon(addonamt);
					sb.setAlacarte(alacarteamt);

					billlist.add(sb);

					pdf.add(table1);

					productlist = productlist.endsWith(",") ? productlist.substring(0, productlist.length() - 1)
							: productlist;
					if (!productlist.isEmpty()) {
						List<SmartcardPackageDTO> list = common.getCurrentPackage(productlist);
						int base_count = 0;
						int addon = 0;
						int alacarte = 0;

						List<String> blist = new ArrayList<>();
						List<String> alist = new ArrayList<>();
						List<String> alaracte_list = new ArrayList<>();
						String basename = "";
						String Addonname = "";
						try {

							for (SmartcardPackageDTO object : list) {
								if (object.getType() == 1) {
									basename = object.getProductname();

									String base_channel = common.channgellist(object.getProductname());
									String base_[] = base_channel.split(",");
									for (String ss : base_) {
										base_count++;
										blist.add(common.getchannel(Integer.parseInt(ss)).getChannelname());
									}
								} else if (object.getType() == 2) {
									Addonname += object.getProductname() + ",";
									String addon_channel = common
											.getChannellistByAddonPackageName(object.getProductname());
									addon_channel = addon_channel.endsWith(",")
											? addon_channel.substring(0, addon_channel.length() - 1)
											: addon_channel;
									if (!addon_channel.isEmpty()) {
										String addon_[] = addon_channel.split(",");
										for (String sss : addon_) {
											System.out.println("ADDON boy---" + sss);
											alist.add(common.getchannel(Integer.parseInt(sss)).getChannelname());
											addon++;
										}
									} else {
										System.out.println("ADDON EMPTY---");
									}
								} else if (object.getType() == 3) {

									String cc = common.getchannel(object.getPackageid()).getChannelname();

									System.out.println("vvv---" + cc);

									alaracte_list.add(cc);
									alacarte++;
								}

							}

						} catch (Exception e) {
							System.out.println("EXCEPTION--:" + e.getMessage());
						}
						PdfPTable tableb = new PdfPTable(new float[] { 2.5f, 2.5f, 2.5f, 2.5f });
						tableb.setWidthPercentage(100);
						tableb.addCell(designCell4(basename + " " + "CHANNEL COUNT -" + addon, 4, 1, PdfPCell.BOX));
						int count = 4 - (blist.size() % 4);
						if (count < 4) {
							for (int n = 1; n <= count; n++) {
								blist.add("");
							}
						}
						int k = 1;
						for (String sbv : blist) {
							tableb.addCell(getCell(sbv, PdfPCell.ALIGN_LEFT, 1));
							k++;
						}
						pdf.add(tableb);
						if (alist.size() != 0) {
							PdfPTable tableA = new PdfPTable(new float[] { 2.5f, 2.5f, 2.5f, 2.5f });
							tableA.setWidthPercentage(100);
							Addonname = Addonname.endsWith(",") ? Addonname.substring(0, Addonname.length() - 1)
									: Addonname;
							tableA.addCell(
									designCell4(Addonname + " " + "CHANNEL COUNT -" + addon, 4, 1, PdfPCell.BOX));
							int countA = 4 - (alist.size() % 4);
							if (countA < 4) {
								for (int n = 1; n <= countA; n++) {
									alist.add(" ");
								}
							}
							int kA = 1;
							for (String sa : alist) {
								tableA.addCell(getCell(sa, PdfPCell.ALIGN_LEFT, 1));
								kA++;
							}
							tableA.setSpacingAfter(15f);
							pdf.add(tableA);
						}
						if (alaracte_list.size() != 0) {
							PdfPTable tableE = new PdfPTable(new float[] { 2.5f, 2.5f, 2.5f, 2.5f });
							tableE.setWidthPercentage(100);
							tableE.addCell(designCell4("ALCARTE CHANNEL COUNT - " + alacarte, 4, 1, PdfPCell.BOX));
							int countE = 4 - (alaracte_list.size() % 4);
							if (countE < 4) {
								for (int n = 1; n <= countE; n++) {
									alaracte_list.add("");
								}
							}
							int kv = 1;
							for (String sts : alaracte_list) {
								tableE.addCell(getCell(sts, PdfPCell.ALIGN_LEFT, 1));
								kv++;
							}
							tableE.setSpacingAfter(15f);
							pdf.add(tableE);
						}
					}
					pdf.add(Chunk.NEWLINE);
				}
			}
			System.out.println("subscriberbill start2**************");
			{
				pdf.add(Chunk.NEWLINE);

				double g_totbas = 0.0;
				double g_tottax = 0.0;
				double g_tot = 0.0;
				double g_bas = 0.0;
				double g_ad = 0.0;
				double g_al = 0.0;

				PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.5f, 0.8f, 0.8f, 0.8f, 1, 1, 1 });
				table1.setWidthPercentage(100);
				table1.setHeaderRows(2);
				table1.addCell(designCell4("SMARTCARD TOTAL RECHARGE AMOUNTS ", 8, 1, PdfPCell.BOX));
				table1.addCell(getCell1("#", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("BASE", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("ADD ON", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("ALACARTE", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("PRICE", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("TAX", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("TOTAL COST", PdfPCell.ALIGN_CENTER));

				int i = 1;
				if (!billlist.isEmpty()) {
					for (SubBillDTO ac : billlist) {
						table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
						table1.addCell(getCell(ac.getSmartcard().toUpperCase(), PdfPCell.ALIGN_LEFT, i));

						table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getBase()))),
								PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getAddon()))),
								PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getAlacarte()))),
								PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(
								getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getBasic_price()))),
										PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getTax()))),
								PdfPCell.ALIGN_RIGHT, i));
						table1.addCell(
								getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getCustomer_amount()))),
										PdfPCell.ALIGN_RIGHT, i));

						g_bas += ac.getBase();
						g_ad += ac.getAddon();
						g_al += ac.getAlacarte();
						g_totbas += ac.getBasic_price();
						g_tottax += ac.getTax();
						g_tot += ac.getCustomer_amount();
						i++;
					}
				}
				table1.addCell(getCell5g("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_bas))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_ad))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_al))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_totbas))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_tottax))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(g_tot))), PdfPCell.ALIGN_RIGHT));

				pdf.add(table1);

				pdf.add(Chunk.NEWLINE);

				PdfPTable table11 = new PdfPTable(new float[] { 1.5f, 0.5f, 1.5f, 0.5f, 1.5f, 0.5f, 1.5f });
				table11.setWidthPercentage(100);
				table11.addCell(getCell1("Total Base Package Amount", PdfPCell.ALIGN_CENTER));
				table11.addCell(getCellB("+", PdfPCell.NO_BORDER));
				table11.addCell(getCell1("Total Add On Amount", PdfPCell.ALIGN_CENTER));
				table11.addCell(getCellB("+", PdfPCell.NO_BORDER));
				table11.addCell(getCell1("Total Alacarte Amount", PdfPCell.ALIGN_CENTER));
				table11.addCell(getCellB("=", PdfPCell.NO_BORDER));
				table11.addCell(getCell1("Grand Total Amount", PdfPCell.ALIGN_CENTER));

				table11.setHeaderRows(1);
				double total = 0.0;
				total = g_bas + g_ad + g_al;
				table11.addCell(getCellnew(String.valueOf(Double.parseDouble(formatter.format(g_bas))),
						PdfPCell.ALIGN_CENTER, "#171515"));
				table11.addCell(getCellB("", PdfPCell.NO_BORDER));
				table11.addCell(getCellnew(String.valueOf(Double.parseDouble(formatter.format(g_ad))),
						PdfPCell.ALIGN_CENTER, "#171515"));
				table11.addCell(getCellB("", PdfPCell.NO_BORDER));
				table11.addCell(getCellnew(String.valueOf(Double.parseDouble(formatter.format(g_al))),
						PdfPCell.ALIGN_CENTER, "#171515"));
				table11.addCell(getCellB("", PdfPCell.NO_BORDER));
				table11.addCell(getCellnew("RS. " + String.valueOf(Double.parseDouble(formatter.format(total))),
						PdfPCell.ALIGN_CENTER, "#E82D2D"));

				pdf.add(table11);
			}

			pdf.add(Chunk.NEWLINE);
			PdfPTable table10 = new PdfPTable(new float[] { 0.5f, 2.5f, 2.5f, 0.5f });
			table10.setWidthPercentage(100);
			table10.addCell(getCellB("", PdfPCell.NO_BORDER));
			table10.addCell(getCell1("Particulars", PdfPCell.ALIGN_CENTER));
			table10.addCell(getCell1("Monthly Rental Scheme with Security Deposit", PdfPCell.ALIGN_CENTER));
			table10.addCell(getCellB("", PdfPCell.NO_BORDER));

			table10.setHeaderRows(1);
			PdfPTable tabledup = new PdfPTable(new float[] { 1f, 0.1f });
			tabledup.addCell(headDateTable("1) Rent Per Month Per Set Top Box", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(""), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("2)Security Deposit (Refundable)", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("3)Installation Charges ", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("4)Activation charges", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(""), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("5)Smart Card/Viewing Card Charges ", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(""), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("6)Repair and Maintenance Cost", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(""), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(
					headDateTable("7)Deduction from Refundable Security\n" + "Deposit ", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(""), 1, 1, PdfPCell.NO_BORDER));
			PdfPTable tabledup2 = new PdfPTable(new float[] { 0.5f, 0.5f });
			tabledup2.addCell(headDateTable("Rs.45/- *", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable("Rs.250/- per Set Top Box ", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable("Nil", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable("Nil", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable("Nil", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable("Nil", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable(
					"The multi system operator or cable operator shall be entitled to make deductions from the refundable security deposit at the rate of three rupees (Rs.3) for every month or part of the month for which the subscriber has used a set top box taken on rent or lease, while refunding such refundable security deposit to the subscriber upon return of the set top box at any time up to a period of five years from the date of hiring or leasing of the set top box. This refund would be made where the STB has not been tampered with as provided in clause 6.3 of the Standards of Quality of Service (Broadcasting and Cable Services) (Cable Television – CAS Areas) Regulation, 2006 (8 of 2006) dated 23rd August, 2006 issued by the Authority",
					1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2("", 1, 1, PdfPCell.NO_BORDER));
			table10.addCell(getCellB("", PdfPCell.NO_BORDER));
			table10.addCell(tabledup);
			table10.addCell(tabledup2);
			table10.addCell(getCellB("", PdfPCell.NO_BORDER));

			pdf.add(table10);
			pdf.close();

//			String rename;
//			rename = "Subscriber_Recharge_Details" + reportlist.getFromDate() + "_" + reportlist.getToDate() + ".pdf";

		} catch (Exception e) {
			System.out.println(" Exception in SUBSCRIBER BILL: " + e.getMessage());
		}
	}

	public PdfPCell getCell8dup(String t1, String t2, String t3, String t4, String t5, String t6, String t7) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(125);
		tt.addCell(getcell11d(t1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t3, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t4, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t5, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t6, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t7, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(4);
		cell.setPaddingLeft(50);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	public static PdfPCell headDateTable(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(9f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#29388e"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setBorder(border);
		cell.setPadding(5);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		return cell;
	}

	public static PdfPCell headDateTable2(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(9f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#2E3D42"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setBorder(border);
		cell.setPadding(5);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		return cell;
	}

	public PdfPCell getCellB(String text, int alignment) {
		Font f = new Font();
		f.setSize(20f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		cell.setBorder(alignment);
		return cell;
	}

	public void exporterAddonReport(MsoMaster mso, List<AddonPackDTO> list, HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image image = Image.getInstance(mso.getMsoLogo());
			image.scaleAbsoluteHeight(37);
			image.scaleAbsoluteWidth(77);

			Font font = new Font();
			font.setSize(13f);
			font.setStyle(Font.BOLD);
			font.setColor(Color.decode("#008080"));
			Font fo = new Font();
			fo.setSize(11f);
			fo.setStyle(Font.BOLD);
			fo.setColor(Color.decode("#A53E6D"));
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk mc = new Chunk(image, 0, -20);
			Chunk title = new Chunk("ADDON PACKAGE CHANNELS REPORT", font);

			Paragraph paragraph = new Paragraph();
			paragraph.add(mc);
			paragraph.add(g);
			paragraph.add(title);
			paragraph.add(g);
			paragraph.add("\n");

			PdfPTable lcoDetails = new PdfPTable(1);
			lcoDetails.addCell(noBorder("", 1, 1, PdfCell.NO_BORDER));

			PdfPTable msoDetails = new PdfPTable(1);
			msoDetails.setWidthPercentage(100);
			msoDetails.addCell(noBorder("MSO DETAILS", 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoName(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoStreet(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(noBorder(mso.getMsoArea(), 1, 1, PdfCell.NO_BORDER));
			msoDetails.addCell(
					noBorder(mso.getMsoState() + " - " + String.valueOf(mso.getMsoPincode()), 1, 1, PdfCell.NO_BORDER));

			float width[] = { 2.2f, 1.8f };
			PdfPTable mergeTable = new PdfPTable(width);
			mergeTable.setWidthPercentage(100);
			mergeTable.addCell(removeBorder(lcoDetails, PdfPCell.NO_BORDER));
			mergeTable.addCell(removeBorder(msoDetails, PdfPCell.NO_BORDER));

			paragraph.add("\n");

			HeaderFooter header = new HeaderFooter(new Phrase(paragraph), false);
			header.setBorder(Rectangle.BOTTOM);
			header.setAlignment(Element.ALIGN_CENTER);
			pdf.setHeader(header);

			Date date = new Date();
			String currDate = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(date);
			Font f = new Font();
			f.setSize(9f);
			f.setColor(Color.decode("#555555"));
			Paragraph ph1 = new Paragraph("", f);
			ph1.add("Generated on : " + currDate);
			ph1.add(g);
			ph1.add("Powered by : ");
			ph1.add("Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(mergeTable);
			Paragraph p = new Paragraph(
					"______________________________________________________________________________\n");
			p.add("\n");

			pdf.add(p);

			float column[] = { 0.7f, 2.5f, 2.5f, 1.2f, 1f };
			PdfPTable table = new PdfPTable(column);
			table.setWidthPercentage(100);
			table.setHeaderRows(1);
			table.addCell(header("SL.NO", 1, 1, PdfCell.BOX));
			table.addCell(header("ADDON PACKAGE NAME", 1, 1, PdfCell.BOX));
			table.addCell(header("BROADCASTER NAME", 1, 1, PdfCell.BOX));
			table.addCell(header("NO.OF CHANNELS", 1, 1, PdfCell.BOX));
			table.addCell(header("ADDON RATE", 1, 1, PdfCell.BOX));

			int i = 1;
			if (!list.isEmpty()) {
				for (AddonPackDTO s : list) {

					table.addCell(records2(String.valueOf(i), 1, 1, PdfCell.BOX, i));
					table.addCell(records(s.getAddonpackagename(), 1, 1, PdfCell.BOX, i));
					table.addCell(records2(s.getBroadcastername(), 1, 1, PdfCell.BOX, i));
					table.addCell(rightCenter(String.valueOf(s.getCount()), 1, 1, PdfCell.BOX));

					Paragraph bp = new Paragraph("BP = " + s.getRate(),
							new Font(Font.HELVETICA, 8, Font.ITALIC, Color.gray));
					Paragraph tax = new Paragraph("Tax = " + s.getTax(),
							new Font(Font.HELVETICA, 8, Font.ITALIC, Color.gray));
					Paragraph ca = new Paragraph(String.valueOf(s.getCustomeramount()),
							new Font(Font.HELVETICA, 11, Font.BOLD, Color.decode("#17AB00")));
					Paragraph mg = new Paragraph();
					mg.add(bp);
					mg.add(tax);
					mg.add("\n");
					mg.add(ca);
					table.addCell(amount(mg, 1, 2, PdfCell.BOX));

					PdfPTable inner = new PdfPTable(new float[] { 0.5f, 2.4f, 2.4f, 0.6f });
					inner.addCell(header1("ID", 1, 1, PdfCell.BOX));
					inner.addCell(header1("CHANNEL NAME", 1, 1, PdfCell.BOX));
					inner.addCell(header1("BROADCASTER NAME", 1, 1, PdfCell.BOX));
					inner.addCell(header1("RATE", 1, 1, PdfCell.BOX));
					List<channel> channelDetailsList = s.getAddonchannelname();
					for (channel ch : channelDetailsList) {

						inner.addCell(records1(String.valueOf(ch.getChannelid()), 1, 1, PdfCell.BOX));
						inner.addCell(records1(ch.getChannelname(), 1, 1, PdfCell.BOX));
						inner.addCell(records1(ch.getBroadcastername(), 1, 1, PdfCell.BOX));
						inner.addCell(rightAlign(String.valueOf(ch.getInramount()), 1, 1, PdfCell.BOX));
					}
//                  Collections.sort(channelDetailsList);
					table.addCell(records("", 1, 1, PdfCell.BOX, i));
					table.addCell(removeBorder1(inner, 3, 1, PdfCell.BOX));
//                  table.addCell(records1("", 5, 1, PdfCell.NO_BORDER));
					i++;
				}
			}
			pdf.add(table);

			pdf.close();

		} catch (Exception e) {
			System.out.println(" Exception in exporpdf addon report:" + e.getMessage());
		}
	}

	public static PdfPCell designCell4smart(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(9f);
		font.setColor(Color.WHITE);
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#484848"));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCellT(String text, int align) {
		Font f = new Font();
		f.setSize(11f);
		f.setColor(Color.decode("#2BB513"));
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCell5g(String text, int alignment) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(2);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCellnew(String text, int alignment, String color) {
		Font f = new Font();
		f.setSize(12f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(20);
		f.setColor(Color.decode(color));
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCell5(String text, int alignment) {
		Font f = new Font();
		f.setSize(8f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(6);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public void exportPDFUserRecharge(MsoMaster msoobj, List<SubscriberRechargeLogDTO> list_content, String fromdate,
			String todate, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("USER RECHARGE HISTORY");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("USER RECHARGE HISTORY", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(
					new float[] { .5f, 1.2f, .8f, .8f, .7f, 1, .8f, .8f, .8f, .8f, .8f, .8f, .8f, .8f });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CUSTOMER NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CONTACT NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("ACTION", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DAYS ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CUSTOMER AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("LCO AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("MSO AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("MODE", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			for (SubscriberRechargeLogDTO ac : list_content) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(ac.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getOperatorname().toUpperCase() + "( " + ac.getOperatorid() + " )",
						PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getMobileno(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getPackagename(), PdfPCell.ALIGN_RIGHT));
				table1.addCell(getCell(ac.getAction(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getDays()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getCustomeramount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getLcocommission()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(ac.getMsoamount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getMode(), PdfPCell.ALIGN_LEFT));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("LCO ONLINE PAYMENT HISTORY PDF Exception:" + e.getMessage());
		}
	}

	public void getTotalOperatorPdf(MsoMaster msoobj, List<Map<String, Object>> list, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("TOTAL LCO REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoArea(), msoobj.getMsoStreet(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("TOTAL LCO REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(10);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lco Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lco ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Area", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Pincode", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Mobile", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("User ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Password", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lco Group Name", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);
//	            operator_content = new operatorDB().getall();
			int i = 1;

			for (Map<String, Object> map : list) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("Operator_Name").toString(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(map.get("Operator_ID").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("Area").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("address").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("pincode").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("Contact_Number1").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("user_id").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("password").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("groupname").toString(), PdfPCell.ALIGN_CENTER));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getTotalOperatorPdf:" + e.getMessage());
		}
	}

	public void getLcoTransferPdf(MsoMaster msoobj, String smartcard, int operatorid, String fromdate, String todate,
			String operatorname, List<Map<String, Object>> list, int selection, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			if (selection == 1) {
				String opname = operatorname;
				ph.add("LCO TRANSFER DETAILS BY LCOWISE");
			} else if (selection == 2) {
				ph.add("LCO TRANSFER DETAILS BY SMARTCARD");
			} else if (selection == 3) {
				ph.add("LCO TRANSFER DETAILS BY DATE");
			}
			ph.add(new Chunk(gg));

//	            ph.add("\n");
//	            ph.add("\n");
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);
			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);
			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();

			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();

			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);

			address.add(g);
			Font af = new Font();

			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);

			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			String opname = "";
			if (selection == 1) {
				opname = operatorname;
				table2.addCell(getCell6d1("OPERATOR", opname + " - (" + operatorid + ")"));
			} else if (selection == 2) {
				table2.addCell(getCell6d1("SMARTCARD", smartcard));
			} else if (selection == 3) {
				table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			}

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//	            pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph();
			if (selection == 1) {
				pa.add("LCO TRANSFER DETAILS BY LCOWISE");
			} else if (selection == 2) {
				pa.add("LCO TRANSFER DETAILS BY SMARTCARD");
			} else if (selection == 3) {
				pa.add("LCO TRANSFER DETAILS BY DATE");
			}
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table3 = new PdfPTable(new float[] { .5f, 2, 2, 1f, 1f, 1.5f });

			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("OLD OPERATOR NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("NEW OPERATOR NAME ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("OLD OPERATOR ID ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("NEW OPERATOR ID ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("LOG DATE", PdfPCell.ALIGN_CENTER));

			int j = 1;
			for (Map<String, Object> op : list) {
				table3.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER));
				table3.addCell(getCell(op.get("oldoperatorname").toString(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(op.get("newoperatorname").toString(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(op.get("old_operator_id").toString(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(op.get("new_operator_id").toString(), PdfPCell.ALIGN_LEFT));
				table3.addCell(getCell(op.get("logdate").toString(), PdfPCell.ALIGN_LEFT));

				j++;
			}

			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getLcoTransferPdf:" + e.getMessage());
		}
	}

	public void PDFOfflineRecharge(MsoMaster msoobj, List<OfflinePaymentSublcoDTO> list_content, String fromdate,
			String todate, HttpServletResponse response) {

		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("SUBLCO OFFLINE PAYMENT HISTORY");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsgUserName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("SUBLCO OFFLINE PAYMENT HISTORY", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.2f, .8f, .8f, .7f, 1, .8f, .8f });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("RETAILER ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("RETAILER NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TRANSACTION DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CONTACT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("REMARKS", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			for (OfflinePaymentSublcoDTO ac : list_content) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(ac.getRetailerid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getRetailername(), PdfPCell.ALIGN_LEFT));
				table1.addCell(
						getCell(String.valueOf(Double.valueOf(df2.format(ac.getLcoamount()))), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getOperatorname() + " ( " + ac.getOperatorid() + " )", PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getTransactiondate(), PdfPCell.ALIGN_RIGHT));
				table1.addCell(getCell(ac.getContact(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(ac.getTransactionremarks(), PdfPCell.ALIGN_LEFT));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Sublco Offline PAYMENT HISTORY PDF Exception:" + e.getMessage());
		}
	}

	public void getBulkFirstTimeActivationPDF(MsoMaster msoobj, List<BulkServiceDTO> list, String title, int type,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(title);
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoArea(), msoobj.getMsoStreet(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(title, af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1;
			if (type == 1) {
				table1 = new PdfPTable(9);
			} else {
				table1 = new PdfPTable(8);
			}
			table1.setWidthPercentage(100);

			if (type == 1) {
				table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Lco Name", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Remarks", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Packagename", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("No of Days", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Status", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Created Date", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("End Date", PdfPCell.ALIGN_CENTER));
			} else {
				table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Remarks", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("No of Days", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Status", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Created Date", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Updated Date", PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1("Extended Date", PdfPCell.ALIGN_CENTER));

			}

			table1.setHeaderRows(1);

			int i = 1;

			for (BulkServiceDTO map : list) {

				if (type == 1) {
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(map.getOperatorname(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getRemarks(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getPackagename(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(String.valueOf(map.getDays()), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getStatus(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getCreateddate(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getExpirydate(), PdfPCell.ALIGN_CENTER));

				} else {
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(map.getRemarks(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(String.valueOf(map.getDays()), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getStatus(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getCreateddate(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getUpdateddate(), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(map.getExtenddate(), PdfPCell.ALIGN_CENTER));

				}
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getBulkFirstTimeActivationPDF:" + e.getMessage());
		}
	}

	public void getLcoInvoicePdf(MsoMaster msoobj, int operatorid, int month, int year, OperatorInvoice op_data,
			Operator op, String fromdate, String todate, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);

			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk g = new Chunk(new VerticalPositionMark());

			Font ff2 = new Font();
			ff2.setSize(10f);

			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff2);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);

			pdf.setFooter(footer);
			pdf.open();

			Font af2 = new Font();
			af2.setColor(Color.BLACK);
			af2.setStyle(Font.BOLD);
			af2.setSize(12);
			Paragraph paa = new Paragraph(new Phrase("TAX INVOICE ", af2));
			paa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(paa);
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff1 = new Font();
			ff1.setSize(10f);
			ff1.setStyle(Font.BOLD);

			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			pdf.add(ph);
			pdf.add(Chunk.NEWLINE);
			Paragraph ph3 = new Paragraph("", ff1);
			ph3.add(msoobj.getMsoName().toUpperCase());
			pdf.add(ph3);

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.BLACK);
			af.setSize(10f);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			NumberToWord numtoword = new NumberToWord();

			double total = 0.0;
			double total_cgst = 0.0;
			double total_sgst = 0.0;
			double total_mso_net = 0.0;

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(1);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(cell);
			table2.addCell(getCell8d_new1(msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail(),
					"GST NO : " + msoobj.getGstNo().toUpperCase() + "",
					"PAN NO : " + msoobj.getPanNo().toUpperCase() + ""));
			table2.addCell(cell);
			table2.addCell(cell);
			// globalvision
//	            table2.addCell(getCell6d_1("BILL NO", " ", "BILL DATE", dateformat.dateformatclass.dmy(op_data.getInvoice_date()), "LCO NAME", op.getOperator_Name(), "LCO ID", String.valueOf(op.getOperator_ID()), "ADDRESS", op.getAddress() + ",\n" + op.getContact_Number1()));

			// for all
			table2.addCell(getCell6d_1("BILL NO", String.valueOf(op_data.getInvoiceNo()), "BILL DATE",
					Dateformat.dmy(op_data.getInvoiceDate()), "LCO NAME", op.getOperatorname(), "LCO ID",
					String.valueOf(op.getOperatorid()), "ADDRESS", op.getAddress() + ",\n" + op.getContactnumber1()));

			pdf.add(table2);

			Font font14 = new Font();
			font14.setColor(Color.BLACK);

			Font f = new Font();
			f.setColor(Color.BLACK);

			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________\n\n", font14);

			pdf.add(p4);

			Paragraph paa1 = new Paragraph(
					new Phrase("PERIOD : " + Dateformat.dmy(fromdate) + " TO " + Dateformat.dmy(todate) + "\n\n", af));
			paa1.setAlignment(Element.ALIGN_CENTER);

			pdf.add(paa1);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1.5f, 1.2f, 1, 1, 1 });
			table1.setWidthPercentage(100);

			table1.addCell(getCell1bb("S.No.", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("PRODUCT TYPE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("BASE AMOUNT", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("CGST(9%)", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("SGST(9%) ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("TOTAL ", PdfPCell.ALIGN_CENTER));

			double mso_net = 0.0;
			double tot_amt = 0.0;
			double cgst = 0.0;
			double sgst = 0.0;
			double lco_commission = 0.0;
			double tota_80 = 0.0;
			double mso_net_new = 0.0;
			// int total_80 = 0;
			// globalvision subscription
//	            mso_net=op_data.getAddon_base() + op_data.getAlacarte_base();
			mso_net = op_data.getBaseAmount().doubleValue();

			tot_amt = (mso_net / 98) * 100;
			lco_commission = (mso_net / 98) * 20;

			tota_80 = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
			cgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));
			sgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));

			mso_net_new = tota_80 + cgst + sgst;
			total_mso_net += mso_net_new;
			total += tota_80;
			total_cgst += cgst;
			total_sgst += sgst;
			table1.addCell(getCellbb("1", PdfPCell.ALIGN_CENTER));

			table1.addCell(getCell("Subscription", PdfPCell.ALIGN_LEFT));

			table1.addCell(getCell(String.format("%.2f", tota_80), PdfPCell.ALIGN_RIGHT)); // total amount 100%
			table1.addCell(getCell(String.format("%.2f", cgst), PdfPCell.ALIGN_RIGHT)); // lco gst 9%CGST
			table1.addCell(getCell(String.format("%.2f", sgst), PdfPCell.ALIGN_RIGHT)); // SGST 9%
			table1.addCell(getCell(String.format("%.2f", mso_net_new), PdfPCell.ALIGN_RIGHT)); // mso gst

			mso_net = 0.0;
			tot_amt = 0.0;
			cgst = 0.0;
			sgst = 0.0;
			lco_commission = 0.0;
			tota_80 = 0.0;
			mso_net_new = 0.0;
			mso_net = op_data.getAddonBase().doubleValue();

			tot_amt = (mso_net / 98) * 100;
			lco_commission = (mso_net / 98) * 20;

			tota_80 = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
			cgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));
			sgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));

			mso_net_new = tota_80 + cgst + sgst;
			total_mso_net += mso_net_new;
			total += tota_80;
			total_cgst += cgst;
			total_sgst += sgst;
			table1.addCell(getCellbb("2", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell("ADDON", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.format("%.2f", tota_80), PdfPCell.ALIGN_RIGHT)); // total amount 100%
			table1.addCell(getCell(String.format("%.2f", cgst), PdfPCell.ALIGN_RIGHT)); // lco gst 9%CGST
			table1.addCell(getCell(String.format("%.2f", sgst), PdfPCell.ALIGN_RIGHT)); // SGST 9%
			table1.addCell(getCell(String.format("%.2f", mso_net_new), PdfPCell.ALIGN_RIGHT)); // mso gst

			mso_net = 0.0;
			tot_amt = 0.0;
			cgst = 0.0;
			sgst = 0.0;
			lco_commission = 0.0;
			tota_80 = 0.0;
			mso_net_new = 0.0;
			mso_net = op_data.getAlacarteBase().doubleValue();
			tot_amt = (mso_net / 98) * 100;
			lco_commission = (mso_net / 98) * 20;

			tota_80 = Double.parseDouble(String.format("%.2f", tot_amt - lco_commission)); // 80 percent of value
			cgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));
			sgst = Double.parseDouble(String.format("%.2f", (tota_80 * .09)));

			mso_net_new = tota_80 + cgst + sgst;
			total_mso_net += mso_net_new;
			total += tota_80;
			total_cgst += cgst;
			total_sgst += sgst;
			table1.addCell(getCellbb("3", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell("ALACARTE", PdfPCell.ALIGN_LEFT));
			table1.addCell(getCell(String.format("%.2f", tota_80), PdfPCell.ALIGN_RIGHT)); // total amount 100%
			table1.addCell(getCell(String.format("%.2f", cgst), PdfPCell.ALIGN_RIGHT)); // lco gst 9%CGST
			table1.addCell(getCell(String.format("%.2f", sgst), PdfPCell.ALIGN_RIGHT)); // SGST 9%
			table1.addCell(getCell(String.format("%.2f", mso_net_new), PdfPCell.ALIGN_RIGHT)); // mso gst

			table1.addCell(getCell1bb("", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1bb("TOTAL", PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCell1bb(String.format("%.2f", total), PdfPCell.ALIGN_RIGHT)); // sum lco commission
			table1.addCell(getCell1bb(String.format("%.2f", total_cgst), PdfPCell.ALIGN_RIGHT)); // sum of lco gst
			table1.addCell(getCell1bb(String.format("%.2f", total_sgst), PdfPCell.ALIGN_RIGHT)); // sum of ;lco net
																									// profit
			table1.addCell(getCell1bb(String.format("%.2f", total_mso_net), PdfPCell.ALIGN_RIGHT)); // sum of mso gst

			pdf.add(table1);
			pdf.add(Chunk.NEWLINE);

			int total_in_num = (int) Math.round(total_mso_net);
			Paragraph pa0 = new Paragraph(
					new Phrase("Rupees " + numtoword.convertNumberToWords(total_in_num) + " Only") + "", af);
			pa0.setAlignment(Element.ALIGN_RIGHT);

			pdf.add(pa0);
			pdf.add(new Phrase(Chunk.NEWLINE));

			Font af1 = new Font();
			af1.setColor(Color.black);
			af1.setSize(12f);
			Paragraph pa6 = new Paragraph(new Phrase("Terms & Conditions :\n", af1));

			pdf.add(pa6);

			af1.setSize(11f);
			Paragraph pa1 = new Paragraph(new Phrase(
					"1 . Please make the payment by account payee Cheque/ D.D./ Pay order drawn on any national bank.\n"
							+ "2 . Check your billing address and mobile number before you leave the cash counter.\n"
							+ "3 . This is a computer generated invoice hence signature is not required.\n",
					af1));
			pa1.setAlignment(Element.ALIGN_LEFT);

			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);

			Paragraph ph2 = new Paragraph(new Phrase("for " + msoobj.getMsoName().toUpperCase(), af1));
			ph2.setAlignment(Element.ALIGN_RIGHT);

			pdf.add(ph2);
			pdf.add(Chunk.NEWLINE);
			pdf.add(Chunk.NEWLINE);
			pdf.add(Chunk.NEWLINE);

			Paragraph ph4 = new Paragraph(new Phrase("Authorised Signatory", af1));
			ph4.setAlignment(Element.ALIGN_RIGHT);

			pdf.add(ph4);

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getLcoInvoicePdf:" + e.getMessage());
		}

	}

	public PdfPCell getCell8d_new1(String t2, String t3, String t4, String t5, String t6, String t7, String t8) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(1);
		tt.setWidthPercentage(325);
		tt.addCell(getcell9d(t2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t3, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t4, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t5, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t6, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t7, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t8, PdfPCell.ALIGN_LEFT));
		cell.addElement(tt);
		cell.setColspan(1);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);

		return cell;
	}

	private PdfPCell getCell6d_1(String d1, String da1, String d2, String da2, String d3, String da3, String d4,
			String da4, String d5, String da5) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(new float[] { .9f, .9f, 1.8f, 1.8f });
		tt.setWidthPercentage(100);
		tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d3, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da3, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d4, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da4, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell10d(d5, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell7d(da5, PdfPCell.ALIGN_LEFT));

		cell.addElement(tt);
		cell.setColspan(6);
		cell.setPaddingLeft(10);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;

	}

	public void getServiceLogPDF(MsoMaster msoobj, List<Map<String, Object>> list, String fromdate, String todate,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4.rotate());

			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("SERVICE HISTORY");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			if ((fromdate.length() > 0) && (todate.length() > 0)) {
				fromdate = fromdate;
				todate = todate;

			} else {
				fromdate = Dateformat.getcurrentdate_ymd();
				todate = Dateformat.getcurrentdate_ymd();
			}

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(17.6f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);

			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("SERVICE HISTORY", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 2, 1.8f, 2, 1.5f, 1, 1.5f, 1.5f, 1.5f, 1.5f, 1f,
					1.5f, 1.5f, 1.5f, 1.5f, 1.5F });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("MODEL", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("ENTRY NUMBER", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OPERATOR NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CONTACT NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("BOXID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("STATUS", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("ENTRY", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("ENTRY DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISPATCH", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISPATCH DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("FEES", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("REPLACE SMARTCARD", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISPATCH", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISPATCHER", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("DISPATCH DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("ATTENDER NAME", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);

			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			System.out.println("size:" + list.size());
			if (list.size() > 0) {
				for (Map<String, Object> ac : list) {
					String xmlValue = ac.get("xml") != null ? ac.get("xml").toString() : "N/A";

//					System.out.println("size1:" + list.size());
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.get("model").toString(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.get("referencenumber").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("operatorname").toString().toUpperCase(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("mobileno").toString(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.get("intendto").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("boxid").toString(), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(ac.get("status").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("serviceid").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("logdate").toString(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.get("remarks").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("expirydate").toString(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(xmlValue, PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.get("action").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("dispatch").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("dispatcher").toString(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.get("dispatchdate").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("attendername").toString(), PdfPCell.ALIGN_LEFT));

					i++;
				}
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getServiceLogPDF:" + e.getMessage());
		}

	}

	public void getExpiryPackagePdf(MsoMaster msoobj, List<SubscriberDetails> list, String fromdate, String todate,
			HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4.rotate());

			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("PACKAGE EXPIRY REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			if ((fromdate.length() > 0) && (todate.length() > 0)) {
				fromdate = fromdate;
				todate = todate;

			} else {
				fromdate = Dateformat.getcurrentdate_ymd();
				todate = Dateformat.getcurrentdate_ymd();
			}

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(17.6f);
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);

			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("PACKAGE EXPIRY REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 2, 1.8f, 2, 1.5f, 1 });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SUBSCRIBER NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("SMARTCARD", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("BOX ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("AREA NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("STREET NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);

			DecimalFormat df2 = new DecimalFormat(".##");
			int i = 1;
			System.out.println("size:" + list.size());
			if (list.size() > 0) {
				for (SubscriberDetails ac : list) {

					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getBoxid(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getAreaname(), PdfPCell.ALIGN_LEFT));

					table1.addCell(getCell(ac.getStreetname(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.getProductname(), PdfPCell.ALIGN_RIGHT));
					table1.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT));

					i++;
				}
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getExpiryPackagePdf:" + e.getMessage());
		}
	}

	public void getOpLoginPdfReport(int type, MsoMaster msoobj, String title, List<?> valuelist, String operatorname,
			int operatorid, HttpServletResponse response, boolean issublco, int useragent) {
		try {
			String label = "";
			if (issublco) {
				label = "Sublco Name";
			} else {
				label = "Lco Name";
			}
			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);

			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add(title);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font af = new Font();
			System.out.println("test5");
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(p_obj.getCell6d(label, operatorname));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(p_obj.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(),
					msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			System.out.println("test7");
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();

			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase(title.toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			switch (type) {
			case 1:// suspendlist
			case 2:// active status
			case 3:// deactive status
			case 6:// today expiry
			case 7:// tomorrow expiry
			case 8:// yesterday expiry
			case 9:// area change
			case 10:// new subscriber
			case 11:// active subscription
			case 12:// deactive subscription
				String[] headers1;
				if (type == 1 || type == 2 || type == 3 || type == 6 || type == 7 || type == 8 || type == 11
						|| type == 12) {
					headers1 = new String[] { "S.N0", "Subscriber ID", "Subscriber Name", "Address", "Area Name",
							"Mobile No", "Smartcard", "Box ID", "Activation Date", "Expiry Date", "Status" };
				} else if (type == 9) {

					headers1 = new String[] { "S.N0", "Subscriber ID", "Subscriber Name", "Email", "Address",
							"Area Name", "Mobile No", "Smartcard", "Box ID", "Activation Date", "Expiry Date",
							"Status" };

				} else {// type ==10
					headers1 = new String[] { "S.N0", "Subscriber ID", "Subscriber Name", "Email", "Address",
							"Area Name", "Streetname", "Mobile No", "Operatorname", "Username", "Password", "Status" };
				}
				PdfPTable table1 = generateOpLoginTable(valuelist, headers1, OperatorDashboardTotalDTO.class, type);
				pdf.add(table1);

				break;

			case 4:
			case 5:
//				System.out.println("testing***********4");
				// Operator Info Section
				Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
//System.out.println("valuelist:"+valuelist);
				if (!valuelist.isEmpty()) {

					for (Object dto1 : valuelist) {
						if (dto1 instanceof Map) {
							Map<String, Object> map = (Map<String, Object>) dto1;
							System.out.println("testing***********5");
							if (map != null) {
//							Paragraph operatorInfo = new Paragraph("Operator Name: " + operatorname + "\n", headerFont);

								if (useragent == 2) {
									Paragraph operatorInfo = new Paragraph(
											"Total Count: " + Integer.parseInt(map.get("count").toString()) + "\n",
											headerFont);
									operatorInfo.add(
											new Paragraph("Total Customer Amount: " + map.get("cus_amt").toString()));
									operatorInfo
											.add(new Paragraph("Total MSO Amount: " + map.get("mso_amt").toString()));
									operatorInfo
											.add(new Paragraph("Total LCO Amount: " + map.get("lco_amt").toString()));
									operatorInfo.setSpacingBefore(20);
									pdf.add(operatorInfo);
								} else {
									// sublco
									Paragraph operatorInfo = new Paragraph("Total Amount: "
											+ Double.parseDouble(map.get("total_amount").toString()) + "\n",
											headerFont);
									operatorInfo.add(new Paragraph(
											"Total Base Amount: " + map.get("lco_base_total").toString()));
									operatorInfo.add(new Paragraph(
											"Total Addon Amount: " + map.get("lco_addon_total").toString()));
									operatorInfo.add(new Paragraph(
											"Total Alacarte Amount: " + map.get("lco_alacarte_total").toString()));
									operatorInfo.setSpacingBefore(20);
									pdf.add(operatorInfo);

								}

								pdf.add(new Paragraph("\n"));

								System.out.println("testing***********6");
								List<Map<String, Object>> contentres = (List<Map<String, Object>>) map.get("content");
								if (!contentres.isEmpty()) {
									for (Map<String, Object> customer : contentres) {
										// Customer Info Section
//							Paragraph customerInfo = new Paragraph(
//									"Customer Name: " + customer.get("customeranme").toString(), headerFont);
//							customerInfo.add(new Paragraph("Smartcard: " + customer.get("smartcard").toString()));
//							customerInfo.add(new Paragraph("Area: " + customer.get("address").toString()));
//							customerInfo.setSpacingBefore(20);
//							pdf.add(customerInfo);
//							

										PdfPTable table4 = new PdfPTable(1); // 1 columns for the table
										table4.setWidthPercentage(100);
										table4.addCell(
												getCell1("Customer Name: " + customer.get("customername").toString(),
														PdfPCell.ALIGN_CENTER));
										pdf.add(table4);
										PdfPTable table5 = new PdfPTable(1); // 1 columns for the table
										table5.setWidthPercentage(100);
										table5.addCell(getCell1("Smartcard:" + customer.get("smartcard").toString(),
												PdfPCell.ALIGN_CENTER));
										pdf.add(table5);
										PdfPTable table6 = new PdfPTable(1); // 1
										table6.setWidthPercentage(100);
										table6.addCell(getCell1("Area:" + customer.get("address").toString(),
												PdfPCell.ALIGN_CENTER));
										pdf.add(table6);

//									System.out.println("testing***********6");
										// Table for Transactions
										PdfPTable table3 = null;
										if (useragent == 2) {
											table3 = new PdfPTable(6); // 6 columns for the table
										} else {
											table3 = new PdfPTable(5); // 5 columns for the table
										}

										table3.setWidthPercentage(100);

										// Add table headers

										table3.addCell(getCell1("Sl.N0", PdfPCell.ALIGN_CENTER));
										table3.addCell(getCell1("Transaction Date", PdfPCell.ALIGN_CENTER));
										table3.addCell(getCell1("Package Name", PdfPCell.ALIGN_CENTER));
										table3.addCell(getCell1("Package Type", PdfPCell.ALIGN_CENTER));
										if (useragent == 2) {
											table3.addCell(getCell1("LCO Commission", PdfPCell.ALIGN_CENTER));
											table3.addCell(getCell1("MSO Amount", PdfPCell.ALIGN_CENTER));
										} else {
											table3.addCell(getCell1("Customer Amount", PdfPCell.ALIGN_CENTER));
										}
										table3.setHeaderRows(1);

										// Add table rows dynamically for this customer
//									System.out.println("testing***********7");
										List<Map<String, Object>> transactionres = (List<Map<String, Object>>) customer
												.get("product");
//									System.out.println("testing***********");
//									System.out.println("testing***********" + transactionres);
										if (!transactionres.isEmpty()) {
											int slNo = 1;
											for (Map<String, Object> transaction : transactionres) {
//											System.out.println("testing***********000");
												table3.addCell(String.valueOf(slNo++));
												table3.addCell(transaction.get("transaction_date").toString());
												table3.addCell(transaction.get("packagename").toString());
												table3.addCell(transaction.get("package_type").toString());
												if (useragent == 2) {
													table3.addCell(transaction.get("lco_commission").toString());
													table3.addCell(transaction.get("lco_amount").toString());
												} else {
													table3.addCell(transaction.get("customer_amount").toString());
												}
											}
										}

//									System.out.println("testing***********8");
										pdf.add(table3);
										pdf.add(new Paragraph("\n"));

									}

								}

							}

						}
					}

				}

				break;

			}
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getOperatorDashboardPdfReport" + e.getMessage());
		}
	}

	private PdfPTable generateOpLoginTable(List<?> valuelist, String[] headers, Class<?> dtoClass, int type) {
		PdfPTable table = new PdfPTable(headers.length);
		PdfAlignment p_obj = new PdfAlignment();
		table.setWidthPercentage(100);

		// Add headers
		for (String header : headers) {
			table.addCell(p_obj.getCell1(header, PdfPCell.ALIGN_CENTER));
		}

		table.setHeaderRows(1);

		// Add data rows
		int i = 0;
		int lastEntry = valuelist.size() - 1;
		if (valuelist.size() > 0) {
			for (Object dto : valuelist) {

				if (dto instanceof Map) {
					Map<String, Object> ac = (Map<String, Object>) dto;
					if (ac != null) {
						if (type == 1 || type == 2 || type == 3 || type == 6 || type == 7 || type == 8 || type == 11
								|| type == 12) {

							table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(String.valueOf(Integer.parseInt(ac.get("id").toString())),
									PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("customername").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("address").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("areaname").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("mobileno").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("smartcard").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("boxid").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("activationdate").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("expirydate").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("statusdisplay").toString(), PdfPCell.ALIGN_LEFT));

						}

						if (type == 9) {
							table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(String.valueOf(Integer.parseInt(ac.get("id").toString())),
									PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("customername").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("email").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("address").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("areaname").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("mobileno").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("smartcard").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("boxid").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("activationdate").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("expirydate").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("statusdisplay").toString(), PdfPCell.ALIGN_LEFT));
						}

						if (type == 10) {

							table.addCell(p_obj.getCell(String.valueOf(i + 1), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(String.valueOf(Integer.parseInt(ac.get("id").toString())),
									PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("customername").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("email").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("address").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("areaname").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("streetname").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("mobileno").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("operatorname").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("username").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("password").toString(), PdfPCell.ALIGN_LEFT));
							table.addCell(p_obj.getCell(ac.get("statusdisplay").toString(), PdfPCell.ALIGN_LEFT));
						}

					}
				}
				i++;
			}

		} else {
			table.addCell(new PdfPCell(new Phrase("No data available")));
		}

		return table;

	}

	public void getbillcollectionpdf(MsoMaster msoobj, List<?> valuelist, String operatorname, int operatorid,
			String fromdate, String todate, int useragent, HttpServletResponse response, int type) {
		try {

			String label = "";
			if (useragent == 4) {
				label = "Sub Lco Name:";
			} else {
				label = "Lco Name:";
			}

			Document pdf = new Document(PageSize.A4);
			PdfAlignment p_obj = new PdfAlignment();
			PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);

			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));

			ph.add("BILL COLLECTION REPORT");
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Font af = new Font();
			System.out.println("test5");
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(p_obj.getCell6d(label, operatorname));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(p_obj.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(),
					msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
			System.out.println("test7");
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#0098B0"));
			font14.setSize(8.5f);
			Paragraph p4 = new Paragraph(
					"__________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();

			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("BILL COLLECTION REPORT".toUpperCase(), af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);

			if (!valuelist.isEmpty()) {

				for (Object dto1 : valuelist) {
					if (dto1 instanceof Map) {
						Map<String, Object> map = (Map<String, Object>) dto1;

						Paragraph operatorInfo = new Paragraph("Total Paid: " + map.get("total_paid").toString() + "\n",
								headerFont);
						operatorInfo.add(new Paragraph("Total Unpaid Amount: " + map.get("total_unpaid").toString()));
						if (type == 0) {
							operatorInfo.add(
									new Paragraph("Total Recharge Amount: " + map.get("total_recharge").toString()));
						}
						operatorInfo.add(new Paragraph("Total Excess Amount: " + map.get("total_excess").toString()));
						operatorInfo.setSpacingBefore(20);
						pdf.add(operatorInfo);

						pdf.add(new Paragraph("\n"));

						PdfPTable table3 = new PdfPTable(9); // 6 columns for the table
						table3.setWidthPercentage(100);

						// Add table headers

						table3.addCell(getCell1("Sl.N0", PdfPCell.ALIGN_CENTER));
						if (type == 0) {
							table3.addCell(getCell1("Customer Name", PdfPCell.ALIGN_CENTER));
						}
						if (type == 1) {
							table3.addCell(getCell1("Due Period", PdfPCell.ALIGN_CENTER));
						}
						table3.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
						table3.addCell(getCell1("Recharge Amount", PdfPCell.ALIGN_CENTER));
						table3.addCell(getCell1("Paid Amount", PdfPCell.ALIGN_CENTER));
						table3.addCell(getCell1("Overall Balance(Rs.)", PdfPCell.ALIGN_CENTER));
						table3.addCell(getCell1("Overall Excess(Rs.)", PdfPCell.ALIGN_CENTER));
						table3.addCell(getCell1("Last Collection Date", PdfPCell.ALIGN_CENTER));
						if (type == 0) {
							table3.addCell(getCell1("Expiry Date", PdfPCell.ALIGN_CENTER));
						}
						if (type == 1) {
							table3.addCell(getCell1("Package Name", PdfPCell.ALIGN_CENTER));
						}
						table3.setHeaderRows(1);
						List<Map<String, Object>> contentres = (List<Map<String, Object>>) map.get("list");
						int slNo = 0;
						if (!contentres.isEmpty()) {
							for (Map<String, Object> customer : contentres) {

//								PdfPTable table4 = new PdfPTable(1); // 1 columns for the table
//								table4.setWidthPercentage(100);
//								table4.addCell(getCell1("Customer Name: " + customer.get("customer_name").toString(),
//										PdfPCell.ALIGN_CENTER));
//								pdf.add(table4);
//								PdfPTable table5 = new PdfPTable(1); // 1 columns for the table
//								table5.setWidthPercentage(100);
//								table5.addCell(getCell1("Smartcard:" + customer.get("smartcard").toString(),
//										PdfPCell.ALIGN_CENTER));
//								pdf.add(table5);

//								PdfPTable table6 = new PdfPTable(1); // 1
//								table6.setWidthPercentage(100);
//								table6.addCell(
//										getCell1("Area:" + customer.get("address").toString(), PdfPCell.ALIGN_CENTER));
//								pdf.add(table6);

								// Table for Transactions

								// Add table rows dynamically for this customer

//								int slNo = 1;

								table3.addCell(String.valueOf(slNo + 1));
								if (type == 0) {
									table3.addCell(customer.get("customer_name").toString());
								}
								if (type == 1) {
									table3.addCell(customer.get("due_date").toString());
								}
								table3.addCell(customer.get("smartcard").toString());
								System.out.println("testing***********1");
								table3.addCell(customer.get("recharge_totalamount_card").toString());
								System.out.println("testing***********2");
								table3.addCell(customer.get("paid_totalamount_card").toString());
								System.out.println("testing***********3");
								table3.addCell(customer.get("new_balance").toString());
								System.out.println("testing***********4");
								table3.addCell(customer.get("extra_amount").toString());
								table3.addCell(customer.get("collection_date").toString());
								if (type == 0) {
									table3.addCell(customer.get("expiry_date").toString());
								}
								if (type == 1) {
									table3.addCell(customer.get("packages").toString());
								}

								System.out.println("testing***********8");

//								pdf.add(new Paragraph("\n"));
								slNo++;
							}
							pdf.add(table3);
						}

					}
				}

			}

			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getbillcollectionpdf" + e.getMessage());
		}
	}

	public void OperatormonthwiseActiveReport(MsoMaster msoobj, List<Map<String, Object>> list, String operatorname,
			int operatorid, String fromdate, String todate, HttpServletResponse response) {
		try {

			System.out.println("operatorise monthwise activation report*********************");

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			String htitle = "Monthwise Activation Report";
			ph.add(htitle);
			ph.add(new Chunk(gg));
//			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//        ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);

			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);

			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);
			// rect.rectangle(rectang);
			rect.fillStroke();

			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();

			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);

			address.add(g);
			Font af = new Font();

			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
//        System.out.println("dddddddddddd1");
			af.setSize(10f);
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d("From Date ", fromdate, "To Date", todate));
			table2.addCell(cell);
			table2.addCell(cell);
//        System.out.println("dddddddddddd1");
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//        pdf.add(table2);

			PdfPTable table = new PdfPTable(3);

			table.setHorizontalAlignment(Element.ALIGN_CENTER);

			table.setWidthPercentage(80);
//        System.out.println("dddddddddddd1");
			Font font14 = new Font();
			font14.setSize(12);
			font14.setColor(Color.decode("#a03b8a"));

			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);

			pdf.add(p4);

			Font f = new Font();

			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);

			String title = "Monthwise Activation Report";
			Paragraph pa1 = new Paragraph(new Phrase(title, af));

			pa1.setAlignment(Element.ALIGN_CENTER);

			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 2, 1, 2, 1, 1 });

			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Operatorname Name ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Operatorid ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Contact No ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Opening Count ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Closing Count ", PdfPCell.ALIGN_CENTER));

			table3.setHeaderRows(1);
			int i = 1;
			if (list.size() > 0) {
				for (Map<String, Object> sa : list) {
					table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table3.addCell(getCell(sa.get("Operator_Name").toString(), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(String.valueOf(sa.get("Operator_ID").toString()), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(sa.get("contact_number1").toString(), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(sa.get("opcount").toString(), PdfPCell.ALIGN_LEFT));
					table3.addCell(getCell(sa.get("ccount").toString(), PdfPCell.ALIGN_LEFT));

					i++;
				}
			}
			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in OperatormonthwiseActiveReport :" + e.getMessage());
		}

	}

	public void combopackageUpdateHistoryPdf(MsoMaster msoobj, List<Map<String, Object>> combolist, String fromdate,
			String todate, String packagename, String title, HttpServletResponse response) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("COMBOPACK UPDATE HISTORY REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add("Month");

			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(getCell6d1(title, packagename));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			font14.setSize(8);
			Paragraph p4 = new Paragraph(
					"___________________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("COMBOPACK UPDATE HISTORY REPORT ", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { 0.5f, 1f, 1.5f, 1.5f, 1.5f, 1.5f, 2f, 1.8f });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("TYPE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PRODUCT TYPE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("OLD REFERENCE ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("NEW REFENECE ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("LOG DATE", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			System.out.println("size:" + combolist.size());
			int i = 1;
			if (!combolist.isEmpty()) {
				for (Map<String, Object> ac : combolist) {
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
//				System.out.println("test1:");
					table1.addCell(getCell(ac.get("packageid").toString(), PdfPCell.ALIGN_CENTER));
//				System.out.println("test2:");
					table1.addCell(getCell(ac.get("packagename").toString(), PdfPCell.ALIGN_LEFT));
//				System.out.println("test3:");
					table1.addCell(getCell(ac.get("type").toString(), PdfPCell.ALIGN_LEFT));
//				System.out.println("test4:");
					table1.addCell(getCell(ac.get("packagetypedisplay").toString(), PdfPCell.ALIGN_LEFT));
//				System.out.println("test5:");
					table1.addCell(getCell(ac.get("oldreferencename").toString(), PdfPCell.ALIGN_LEFT));
//				System.out.println("test6:");
					table1.addCell(getCell(ac.get("newreferencename").toString(), PdfPCell.ALIGN_LEFT));
//				System.out.println("test7:");
					table1.addCell(getCell(ac.get("logdate").toString(), PdfPCell.ALIGN_CENTER));
//				System.out.println("test8:");
					i++;
				}
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in combopackageUpdateHistoryPdf :" + e.getMessage());
		}

	}

	public void packageReferecneHistoryPdf(MsoMaster msoobj, List<Map<String, Object>> packReferList, String fromdate,
			String todate, String title, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);

			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();

			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);

			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("PACKAGE REFERENCE MASTER UPDATE HISTORY");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);

			header.setBorder(Rectangle.NO_BORDER);
//	            System.out.println("dddddddddddd1");
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);

			ph1.add("Generated on : " + cd);
			ph1.add(g);

			ph1.add(g);

			ph1.add("Powered by : Ridsys");

			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);

			footer.setBorder(Rectangle.NO_BORDER);

			footer.setAlignment(Element.ALIGN_CENTER);

			pdf.setFooter(footer);

			pdf.open();

			pdf.add(new Paragraph(Chunk.NEWLINE));
			PdfContentByte rect = writer.getDirectContent();
			Rectangle rectang = new Rectangle(22, 25, 573, 830);

			rectang.enableBorderSide(1);
			rectang.enableBorderSide(2);
			rectang.enableBorderSide(4);
			rectang.enableBorderSide(8);
			rectang.setBorder(Rectangle.BOX);

			rectang.setUseVariableBorders(true);
			rectang.setBorderWidth(1);

			rect.fillStroke();

			rect.stroke();
			Paragraph ps = new Paragraph();

			Font ff = new Font();

			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);

			address.add(g);
			Font af = new Font();

			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);

			af.setSize(10f);
			address.add(g);

			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			table2.addCell(getCell6d("Fromdate", fromdate, "Todate", todate, "Type ", title));
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);

			table.setHorizontalAlignment(Element.ALIGN_CENTER);

			table.setWidthPercentage(80);

			Font font14 = new Font();

			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);

			pdf.add(p4);

			Font f = new Font();

			f.setColor(Color.MAGENTA);

			pdf.add(Chunk.NEWLINE);

			Paragraph pa1 = new Paragraph(new Phrase("PACKAGE REFERENCE MASTER UPDATE HISTORY", af));

			pa1.setAlignment(Element.ALIGN_CENTER);

			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table3 = new PdfPTable(new float[] { .5f, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 });

			table3.setWidthPercentage(100);
			table3.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Product Name Pre ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Product Name Cur ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Package Id ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Cas ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Cas Product Id Pre ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Cas Product Id Cur ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Reference Id Pre ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Reference Id Cur ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Lco Commission Pre ", PdfPCell.ALIGN_CENTER));
			table3.addCell(getCell1("Lco Commission Cur ", PdfPCell.ALIGN_CENTER));
			table3.setHeaderRows(1);
			int i = 1;
			for (Map<String, Object> sa : packReferList) {

				table3.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				System.out.println("testing");
				table3.addCell(getCell(sa.get("productnamepre").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing1");
				table3.addCell(getCell(sa.get("productnamecur").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing2");
				table3.addCell(getCell(sa.get("packageid").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing3");
				table3.addCell(getCell(sa.get("castypecur").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing4");
				table3.addCell(getCell(sa.get("casproductpre").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing5");
				table3.addCell(getCell(sa.get("casproductcur").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing6");
				table3.addCell(getCell(sa.get("referenceidpre").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing7");
				table3.addCell(getCell(sa.get("referenceidcur").toString(), PdfCell.ALIGN_LEFT));
				System.out.println("testing8");
				table3.addCell(getCell(sa.get("lcocommissionpre").toString(), PdfCell.ALIGN_LEFT));
				System.out.println("testing9");
				table3.addCell(getCell(sa.get("lcocommissioncur").toString(), PdfPCell.ALIGN_LEFT));
				System.out.println("testing10");
				i++;
			}
			pdf.add(table3);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in combopackageUpdateHistoryPdf :" + e.getMessage());
		}
	}

	public void getCaswiseFirsttimeActivationReportPdf(MsoMaster msoobj, List<Map<String, Object>> responselist,
			String date, int month, int year, String heading, String title, HttpServletResponse response, int type,
			String monthname) {
		try {
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Image im = Image.getInstance(msoobj.getMsoLogo());
			im.scaleAbsoluteHeight(20);
			im.scaleAbsoluteWidth(55);
			Chunk c = new Chunk(im, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(heading.toUpperCase());
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys ");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add("Month");

			address.add(msoobj.getMsoEmail() + "\n");
			address.add(g);

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);

			if (type == 1) {

				table2.addCell(getCell6d("Date", Dateformat.dmy(date)));

			} else if (type == 2) {

				table2.addCell(getCell6d2("Month", monthname, "Year", String.valueOf(year)));

			} else {
				table2.addCell(getCell6d("Year", String.valueOf(year)));

			}

			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);

			Paragraph pa = new Paragraph();

			pa.add(new Phrase(title, af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1, 1.25f, 1.25f, 1, 1 });
			table1.setWidthPercentage(100);

			table1.addCell(getCell1("Sl No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Operator Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Subscriber Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Activation Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Status", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);

			int i = 1;
			if (!responselist.isEmpty()) {
				for (Map<String, Object> ac : responselist) {
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
					table1.addCell(
							getCell(ac.get("operatorname").toString() + "(" + ac.get("operatorid").toString() + ")",
									PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("customername").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("smartcard").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("boxid").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("activationdate").toString(), PdfPCell.ALIGN_LEFT));
					table1.addCell(getCell(ac.get("statusdisplay").toString(), PdfPCell.ALIGN_LEFT));
					i++;
				}
			}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getCaswiseFirsttimeActivationReportPdf :" + e.getMessage());
		}
	}

	public void getSmartcardRepairPdf(MsoMaster msoobj, List<Map<String, Object>> list, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("TOTAL SMARTCARD REPAIR REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoArea(), msoobj.getMsoStreet(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("TOTAL SMARTCARD REPAIR REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(10);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lco Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Replaced Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Replaced Boxid", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Remarks", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Created Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Updated Date", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);
//	            operator_content = new operatorDB().getall();
			int i = 1;
			System.out.println("test:" + list);
			for (Map<String, Object> map : list) {
				System.out.println("test:");
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("operator_name").toString(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(map.get("customer_name").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("smartcard").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("box_id").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("replaced_smartcard").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("replace_box_id").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("remarks").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("created_date").toString(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(map.get("updated_date").toString(), PdfPCell.ALIGN_CENTER));
				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getSmartcardRepairPdf:" + e.getMessage());
		}
	}

	public void getArewiseStreetPdf(MsoMaster msoobj, List<LcoChangeDTO> list, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add("AREAWISE STREET REPORT");
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));

			Paragraph ps = new Paragraph();

			Font ff = new Font();
			ff.setSize(9);
			Paragraph address = new Paragraph("", ff);
			address.add(g);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			address.add(g);
			address.add(new Phrase("MSO ADDRESS", af));
			address.add("\n");
			address.add(g);
			address.add(msoobj.getMsoName() + "\n");
			address.add(g);
			address.add(msoobj.getMsoStreet() + "\n");
			address.add(g);
			address.add(msoobj.getMsoArea() + "\n");
			address.add(g);
			address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
			address.add(g);
			address.add(msoobj.getMsoContact() + "\n");
			address.add(g);

			address.add(msoobj.getMsoEmail());

			// pdf.add(address);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoArea(), msoobj.getMsoStreet(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));

			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("AREAWISE STREET REPORT", af));
			pa.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(9);
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Lco Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Customer Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Mobile No", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Area Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Street Name", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Box Id", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Expiry Date", PdfPCell.ALIGN_CENTER));

			table1.setHeaderRows(1);
//	            operator_content = new operatorDB().getall();
			int i = 1;
			System.out.println("test:" + list);
			for (LcoChangeDTO lc : list) {
				System.out.println("test:");
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getOperatorname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(lc.getCustomername(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getMobileno(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getAreaname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getStreetname(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getSmartcard(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getBoxid(), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(lc.getExpirydate(), PdfPCell.ALIGN_CENTER));

				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getArewiseStreetPdf:" + e.getMessage());
		}
	}

	public void channelAgeingPdf(MsoMaster msoobj, List<ChannelAgeingDTO> list, HttpServletResponse response,
			String title) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
			Image im1 = Image.getInstance(msoobj.getMsoLogo());

			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			Paragraph ph = new Paragraph("", ff1);
			ph.add(new Phrase(mc));
			ph.add(new Chunk(g));
			ph.add(title);
			ph.add(new Chunk(gg));
			ph.add(msoobj.getMsoName());
			ph.add("\n");
			ph.add("\n");
			HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
			header.setBorder(Rectangle.NO_BORDER);
			pdf.setHeader(header);
			Date d = new Date();
			String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
			Paragraph ph1 = new Paragraph("", ff1);
			ph1.add("Generated on : " + cd);
			ph1.add(g);
			ph1.add(g);
			ph1.add("Powered by : Ridsys");
//            ph1.add(new Phrase(c));
			ph1.add("\n");
			HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
			footer.setBorder(Rectangle.NO_BORDER);
			footer.setAlignment(Element.ALIGN_CENTER);
			pdf.setFooter(footer);
			pdf.open();
			pdf.add(new Paragraph(Chunk.NEWLINE));
			Font ff = new Font();
			ff.setSize(9);
			Font af = new Font();
			af.setColor(Color.decode("#29388e"));
			af.setStyle(Font.BOLD);
			af.setSize(10f);
			PdfPTable table2 = new PdfPTable(8);
			PdfPCell cell = new PdfPCell();
			cell.setColspan(2);
			cell.setBorder(Rectangle.NO_BORDER);
			table2.setWidthPercentage(100);
//            String ProductName = new channelDB().getchname(selectalacarteid);
//            System.out.println("ppppp : " + ProductName);
			table2.addCell(getCell6d2("YEAR", String.valueOf(Dateformat.getcurrentyear())));
			table2.addCell(cell);
			table2.addCell(cell);

			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//            pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase(title, af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table1 = new PdfPTable(new float[] { 0.8f, 1, 1.5f, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PRODUCT ID", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("PRODUCT NAME", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("CAS", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("0-30 ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("31-60", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("61-90", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("91-120", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("121-150", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("151-180", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("181-210", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("211-240", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("241-270", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("271-300", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("301-365", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;
			if(!list.isEmpty())
			{
			for (ChannelAgeingDTO sa : list) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell(String.valueOf(sa.getProductid()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getProductname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(sa.getCasname(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount1()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount2()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount3()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount4()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount5()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount6()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount7()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount8()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount9()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount10()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell(String.valueOf(sa.getCount11()), PdfPCell.ALIGN_LEFT));
				i++;
			}
		}
			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in channelAgeing" + e.getMessage());
		}

	}
	
	public void getLcowiseMonthwiseActivepdfreport(MsoMaster msoobj,MonthwiseLcoActivationCountDTO l,String monthname,HttpServletResponse response) {
        try {
            Document pdf = new Document(PageSize.A4);
                    
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
            
//            File file = new File("/home/user/report1.pdf");
//            FileOutputStream fos = new FileOutputStream(file);
//            PdfWriter writer = PdfWriter.getInstance(pdf, fos);
            
            
            Image im1 = Image.getInstance(msoobj.getMsoLogo());
            im1.scaleAbsoluteHeight(23);
            im1.scaleAbsoluteWidth(55);
            Chunk mc = new Chunk(im1, 0, -10);
            Chunk g = new Chunk(new VerticalPositionMark());
            Chunk gg = new Chunk(new VerticalPositionMark());
            Font ff1 = new Font();
            ff1.setSize(9f);
            Paragraph ph = new Paragraph("", ff1);
            ph.add(new Phrase(mc));
            ph.add(new Chunk(g));
            ph.add("MONTH WISE LCO ACTIVATION REPORT");
            ph.add(new Chunk(gg));
            ph.add(msoobj.getMsoName());
            ph.add("\n");
            ph.add("\n");
            HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
            header.setBorder(Rectangle.NO_BORDER);
            pdf.setHeader(header);
            Date d = new Date();
            String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
            Paragraph ph1 = new Paragraph("", ff1);
            ph1.add("Generated on : " + cd);
            ph1.add(g);
            ph1.add(g);
            ph1.add("Powered by : Ridsys");
            ph1.add("\n");
            HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
            footer.setBorder(Rectangle.NO_BORDER);
            footer.setAlignment(Element.ALIGN_CENTER);
            pdf.setFooter(footer);
            writer.setPageEvent(new PdfWatermark());
            pdf.open();
            pdf.add(new Paragraph(Chunk.NEWLINE));
            Font ff = new Font();
            ff.setSize(9);
            Font af = new Font();
            af.setColor(Color.decode("#29388e"));
            af.setStyle(Font.BOLD);
            af.setSize(10f);
            PdfPTable table2 = new PdfPTable(8);
            PdfPCell cell = new PdfPCell();
            cell.setColspan(2);
            cell.setBorder(Rectangle.NO_BORDER);
            table2.setWidthPercentage(100);
            table2.addCell(cell);
            table2.addCell(cell);
            table2.addCell(cell);
            table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()), String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
            pdf.add(table2);
            PdfPTable table = new PdfPTable(3);
            table.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.setWidthPercentage(80);
            Font font14 = new Font();
            font14.setColor(Color.decode("#a03b8a"));
            Paragraph p4 = new Paragraph("______________________________________________________________________________", font14);
            pdf.add(p4);
            Font f = new Font();
            f.setColor(Color.MAGENTA);
            pdf.add(Chunk.NEWLINE);
            Paragraph pa1 = new Paragraph(new Phrase("MONTH WISE LCO ACTIVATION COUNT", af));
            pa1.setAlignment(Element.ALIGN_CENTER);
            pdf.add(pa1);
            pdf.add(Chunk.NEWLINE);
            PdfAlignment pl = new PdfAlignment();
            PdfPTable table3 = new PdfPTable(new float[]{.5f, 1, 1, 1, 1, 1, 1});
            table3.setWidthPercentage(100);
            table3.addCell(pl.getCell1("S.N0", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("OPERATOR NAME ", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("OPERATOR ID ", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("CONTACT NUMBER", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("OPENING COUNT ", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("CLOSING COUNT ", PdfPCell.ALIGN_CENTER));
            table3.addCell(pl.getCell1("MONTH & YEAR ", PdfPCell.ALIGN_CENTER));
            table3.setHeaderRows(1);
            int i = 1;
          
                table3.addCell(pl.getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
                table3.addCell(pl.getCell(l.getOperatorname(), PdfPCell.ALIGN_LEFT));
                table3.addCell(pl.getCell(String.valueOf(l.getOperatorid()), PdfPCell.ALIGN_LEFT));
                table3.addCell(pl.getCell(String.valueOf(l.getMobileno()), PdfPCell.ALIGN_LEFT));
                table3.addCell(pl.getCell(String.valueOf(l.getOpencount()), PdfPCell.ALIGN_LEFT));
                table3.addCell(pl.getCell(String.valueOf(l.getClosecount()), PdfPCell.ALIGN_LEFT));
                table3.addCell(pl.getCell(monthname, PdfPCell.ALIGN_LEFT));

                       

            pdf.add(table3);
            pdf.close();
                       
        } catch (Exception e) {
            System.out.println("Exception In monthwise_lcowise_active_count_report in getpdfreport: " + e.getMessage());
        }
    }
	
	 public void depair_print_report(MsoMaster msoobj,List<DepairDTO> list,HttpServletResponse response)  {
	        try {
	            Document pdf = new Document(PageSize.A4);
                
				PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());
	          	            Image im1 = Image.getInstance(msoobj.getMsoLogo());
	            im1.scaleAbsoluteHeight(23);
	            im1.scaleAbsoluteWidth(55);
	            Chunk mc = new Chunk(im1, 0, -10);
	            Image im = Image.getInstance(msoobj.getMsoLogo());
	            im.scaleAbsoluteHeight(20);
	            im.scaleAbsoluteWidth(55);
	            Chunk c = new Chunk(im, 0, -10);
	            Chunk g = new Chunk(new VerticalPositionMark());
	            Chunk gg = new Chunk(new VerticalPositionMark());
	            Font ff1 = new Font();
	            ff1.setSize(9f);
	            Paragraph ph = new Paragraph("", ff1);
	            ph.add(new Phrase(mc));
	            ph.add(new Chunk(g));
	            ph.add("PAIRED SMARTCARD REPORT");
	            ph.add(new Chunk(gg));
	            ph.add(msoobj.getMsoName());
	            ph.add("\n");
	            ph.add("\n");
	            HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
	            header.setBorder(Rectangle.NO_BORDER);
	            pdf.setHeader(header);
	            Date d = new Date();
	            String cd = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").format(d);
	            Paragraph ph1 = new Paragraph("", ff1);
	            ph1.add("Generated on : " + cd);
	            ph1.add(g);
	            ph1.add(g);
	            ph1.add("Powered by : Ridsys");
//	            ph1.add(new Phrase(c));
	            ph1.add("\n");
	            HeaderFooter footer = new HeaderFooter(new Phrase(ph1), true);
	            footer.setBorder(Rectangle.NO_BORDER);
	            footer.setAlignment(Element.ALIGN_CENTER);
	            pdf.setFooter(footer);
	            pdf.open();
	            pdf.add(new Paragraph(Chunk.NEWLINE));
	            Paragraph ps = new Paragraph();

	            Font ff = new Font();
	            ff.setSize(9);
	            Paragraph address = new Paragraph("", ff);
	            address.add(g);
	            Font af = new Font();
	            af.setColor(Color.decode("#29388e"));
	            af.setStyle(Font.BOLD);
	            af.setSize(10f);
	            address.add(g);
	            address.add(new Phrase("MSO ADDRESS", af));
	            address.add("\n");
	            address.add(g);
	            address.add(msoobj.getMsoName() + "\n");
	            address.add(g);
	            address.add(msoobj.getMsoStreet() + "\n");
	            address.add(g);
	            address.add(msoobj.getMsoArea() + "\n");
	            address.add(g);
	            address.add(msoobj.getMsoState() + String.valueOf(msoobj.getMsoPincode()) + "\n");
	            address.add(g);
	            address.add(msoobj.getMsoContact() + "\n");
	            address.add(g);
	            address.add(msoobj.getMsoEmail());

	            // pdf.add(address);
	            PdfPTable table2 = new PdfPTable(8);
	            PdfPCell cell = new PdfPCell();
	            cell.setColspan(2);
	            cell.setBorder(Rectangle.NO_BORDER);
	            table2.setWidthPercentage(100);
	            table2.addCell(cell);
	            table2.addCell(cell);
	            table2.addCell(cell);
	            table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()), String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));


	            pdf.add(table2);

	            PdfPTable table = new PdfPTable(3);
	            table.setHorizontalAlignment(Element.ALIGN_CENTER);
	            table.setWidthPercentage(80);

	            Font font14 = new Font();
	            font14.setColor(Color.decode("#a03b8a"));
	            Paragraph p4 = new Paragraph("______________________________________________________________________________", font14);
	            pdf.add(p4);
	            pdf.add(Chunk.NEWLINE);
	            Font f = new Font();
	            f.setColor(Color.MAGENTA);
	            Paragraph pa = new Paragraph(new Phrase("DE-PAIRED SMARTCARD REPORT - (" + list.size() + ")", af));
	            pa.setAlignment(Element.ALIGN_CENTER);
	            pdf.add(pa);
	            pdf.add(Chunk.NEWLINE);

	            PdfPTable table1 = new PdfPTable(new float[]{.5f, .8f, 1, 1.25f, 1.25f , 1, 1,1});
	            table1.setWidthPercentage(100);
	            table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Customer ID", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Customer Name", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("VC", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("UID/MAC", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Log Date", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Operator", PdfPCell.ALIGN_CENTER));


	            table1.setHeaderRows(1);
//	            save();

	            int i = 1;
	            for (DepairDTO ac : list) {
	                table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell(String.valueOf(ac.getSubid()), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getCustomername(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getSmartcard(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getAndroidid(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getAddress(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getLogdate(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(ac.getOperator(), PdfPCell.ALIGN_LEFT));
	                i++;
	            }

	            pdf.add(table1);
	            pdf.close();

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }


}
