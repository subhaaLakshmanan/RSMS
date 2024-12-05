package com.ridsys.rsms.comm;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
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
import com.ridsys.rsms.DTO.AddonPackageDTO;
import com.ridsys.rsms.DTO.AddonPackageSubscriptionDTO;
import com.ridsys.rsms.DTO.AsonDateActiveOrDeactiveSubscriptionDTO;
import com.ridsys.rsms.DTO.ChannelComboDTO;
import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.ChannelModificationDTO;
import com.ridsys.rsms.DTO.ComboPackageModificationDTO;
import com.ridsys.rsms.DTO.PackageModificationDTO;
import com.ridsys.rsms.DTO.SubscriberPackHistoryDTO;
import com.ridsys.rsms.DTO.WeeklySubscriptionDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.AddonPackage;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.ComboPacakgeUpdateHistoryRepository;

@Service
public class PdfFileGeneratorPackageMod {

	private final ComboPacakgeUpdateHistoryRepository combopackupdatehisRepository;

	public PdfFileGeneratorPackageMod(ComboPacakgeUpdateHistoryRepository combopackupdatehisRepository)

	{
		this.combopackupdatehisRepository = combopackupdatehisRepository;
	}

	public void packageModificationPdfReport(MsoMaster msoobj, String ip, String fromdate, String todate, int type,
			List<PackageModificationDTO> list, HttpServletResponse response) {
		try {

			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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
			List<WeeklySubscriptionDTO> list, HttpServletResponse response) {
		try {
			System.out.println("list size:" + list.size());
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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

			ph.add("WEEKLY ACTIVE SUBSCRIPTION REPORT");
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
			PdfAlignment pdl = new PdfAlignment();
//             table2.addCell(pdl.getCelll6d("From Date ", from_date, "To Date", toDate));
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
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"______________________________________________________________________________", font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			Paragraph pa = new Paragraph(new Phrase("WEEKLY ACTIVE SUBSCRIPTION REPORT", af));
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
//                 System.out.println("customer name:" + ac.getCustomer_name_display() + "sub_id:" + ac.getSub_id());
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
//                 System.out.println("Count :" + i);
			}

			pdf.add(table1);
			pdf.close();

		} catch (Exception e) {
			System.out.println("Exception in getWeeklyActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
	}

	public void asOnDateBaseActiveOrDeactiveSubscriptionReport(MsoMaster msoobj,String ip,String date,List<AsonDateActiveOrDeactiveSubscriptionDTO> list,boolean type,String operatorname,int opid,HttpServletResponse response)
	{
		try
		{
			
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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
	            PdfAlignment pdl = new PdfAlignment();

	            PdfPTable table1;
	            if (opid != 0) {
	                table1 = new PdfPTable(new float[]{.5f, .5f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f});
	                table2.addCell(pdl.getCell6d1(" Date", Dateformat.dmy(date), " Operator ID", operatorname + " (" + opid + ")"));
	                table1.setWidthPercentage(100);
	                table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
	            } else {
	                table1 = new PdfPTable(new float[]{.5f, .5f, 1.2f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f});
	                table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
	                table1.setWidthPercentage(100);
	                table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Op_ID", PdfPCell.ALIGN_CENTER));
	            }
	            table2.addCell(cell);
	            table2.addCell(cell);
	            table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()), String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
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
	                    table1.addCell(pdl.getCellA(String.valueOf(opid), PdfPCell.ALIGN_LEFT));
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
	            
			
		}
		catch(Exception e)
		{
			System.out.println("Exception in asOnDateBaseActiveOrDeactiveBaseSubscriptionReport" + e.getMessage());
		}
		
	}
	
	public void asOnDateAddonActiveOrDeactiveSubscriptionReport(MsoMaster msoobj,String ip,String date,List<AddonPackageSubscriptionDTO> list,boolean type,String operatorname,int opid,HttpServletResponse response)
	{
		
		try
		{
			
			Document pdf = new Document(PageSize.A4);
			PdfWriter writer = PdfWriter.getInstance(pdf, response.getOutputStream());

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);

			String logo = "http://" + ip + "/resources/image/checkbox.png";
			Image im = Image.getInstance(logo);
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
	                heading = "As On Date Addon Active Subscription History";
	            } else {
	                heading = "As On Date Addon Deactive Subscription History";
	            }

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
	                table1 = new PdfPTable(new float[]{.5f, .5f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f});
	                table2.addCell(pdl.getCell6d1(" Date", Dateformat.dmy(date), " Operator ID", operatorname + " (" + opid + ")"));
	                table1.setWidthPercentage(100);
	                table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
	            } else {
	                table1 = new PdfPTable(new float[]{.5f, .5f, 1.2f, 1.2f, 1.2f, 1, 0.8f, 0.5f, 0.8f, 0.8f});
	                table2.addCell(pdl.getCell6d(" Date", Dateformat.dmy(date)));
	                table1.setWidthPercentage(100);
	                table1.addCell(pdl.getCell1A("S.N0", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Cus ID", PdfPCell.ALIGN_CENTER));
	                table1.addCell(pdl.getCell1A("Op_Name", PdfPCell.ALIGN_CENTER));
	            }
			
	            table2.addCell(cell);
	            table2.addCell(cell);
	            table2.addCell(pdl.getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(), msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()), String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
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

	            pdf.add(table1);
	            pdf.close();
	            
	            
		}
		catch (Exception e) {
			System.out.println("Exception in asOnDateAddonActiveOrDeactiveSubscriptionReport" + e.getMessage());
		}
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
}
