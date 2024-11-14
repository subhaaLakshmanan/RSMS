package com.ridsys.rsms.comm;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BadElementException;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.draw.VerticalPositionMark;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.RechargeLogDTO;
import com.ridsys.rsms.DTO.SublcoReportDTO;
import com.ridsys.rsms.DTO.SubscriberPackageDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.RetailerMaster;
import com.ridsys.rsms.models.SubBill;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagesRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.addonpackageRepository;


@Service
public class PdfFileGenerator {

	private List<RechargeLogDTO> rechareglogdetails;
	private List<PackageInformation> CurrentPackages;

	private final ChannelRepository channelRepository;

	private final PackagesRepository packagesRepository;
	
	private final CommonClass c;
	private final SmartcardPackageRepository smartcardpackageRepository;
	private final PackageMasterRepository packagemasterRepository;
	DecimalFormat formatter = new DecimalFormat("##.##");
	private final addonpackageRepository addonpackageRepository;

	@Autowired
	public PdfFileGenerator(List<RechargeLogDTO> rechareglogdetails, List<PackageInformation> CurrentPackages,
			PackagesRepository packagesRepository, addonpackageRepository addonpackageRepository,
			ChannelRepository channelRepository, PackageMasterRepository packagemasterRepository,CommonClass c,SmartcardPackageRepository smartcardpackageRepository) {
		super();
		this.rechareglogdetails = rechareglogdetails;
		this.CurrentPackages = CurrentPackages;
		this.packagesRepository = packagesRepository;
		this.addonpackageRepository = addonpackageRepository;
		this.channelRepository = channelRepository;
		this.packagemasterRepository = packagemasterRepository;
		this.smartcardpackageRepository=smartcardpackageRepository;
		this.c=c;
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

	public PdfPCell getcell11d(String txt, int align) {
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

	public PdfPCell getcell9d(String txt, int align) {
		Font ff = new Font();
		ff.setSize(7);
		PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
		cell.setColspan(4);
		cell.setHorizontalAlignment(align);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCell8d(String t1, String t2, String t3, String t4, String t5, String t6, String t7) {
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

	public static PdfPCell getCell121(String text, int align) {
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

	public PdfPCell getCellB(String text, int alignment) {
		Font f = new Font();
		f.setSize(20f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		cell.setBorder(alignment);
		return cell;
	}

	public static PdfPCell headDateTable(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(7f);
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
		font.setSize(7f);
		font.setStyle(Font.BOLD);
		font.setColor(Color.decode("#2E3D42"));
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setBorder(border);
		cell.setPadding(5);
		cell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		return cell;
	}
	public void CasformExport(SubscriberMst subscriberObject,MsoMaster msoobj,String ip,List<SubscriberAccounts> subscriberaccounts,List<String> smartcards,HttpServletResponse response)throws DocumentException,IOException
	{
		try
		{
			Document pdf = new Document(PageSize.A4.rotate());

			PdfWriter.getInstance(pdf, response.getOutputStream());
			   Image im1 = Image.getInstance(msoobj.getMsoLogo());
			  im1.scaleAbsoluteHeight(23);
	            im1.scaleAbsoluteWidth(55);
	            Chunk mc = new Chunk(im1, 0, -10);
	            String logo ="http://"+ip+"/resources/image/logo.png";
	    	    Image im = Image.getInstance(logo);
	            im.scaleAbsoluteHeight(20);
	            im.scaleAbsoluteWidth(55);
	            Chunk c = new Chunk(im, 0, -10);
	            Chunk g = new Chunk(new VerticalPositionMark());
	            Chunk gg = new Chunk(new VerticalPositionMark());
	            System.out.println("0000000");
	            Font ff1 = new Font();
	            ff1.setSize(7f);
	            Font ff2 = new Font();
	            ff2.setSize(7f);
	            ff2.setColor(Color.decode("#10448F"));

	            Font ff4 = new Font();
	            ff4.setSize(7f);
	            ff4.setColor(Color.decode("#8F1010"));

	            Font ff3 = new Font();
	            ff3.setSize(7f);
	            ff3.setColor(Color.decode("#0081B6"));

	            Font ff5 = new Font();
	            ff5.setSize(7f);
	            ff5.setStyle(Font.BOLD);
	            ff5.setColor(Color.decode("#4173E1"));
	            
	            Font ff6 = new Font();
	            ff6.setSize(7f);
	            ff6.setStyle(Font.BOLD);
	            Paragraph ph = new Paragraph("", ff1);
	            ph.add(new Phrase(mc));
	            ph.add(new Chunk(g));
	            ph.add(" SUBSCRIBER ACTIVATION FORM");
	            ph.add(new Chunk(gg));
	            ph.add(msoobj.getMsoName());
	            HeaderFooter header = new HeaderFooter(new Phrase(ph), false);
	            header.setBorder(Rectangle.NO_BORDER);
	            pdf.setHeader(header);
	            Date d = new Date();
	            System.out.println("0000000");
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
	            Paragraph address = new Paragraph("", ff);
	            address.add(g);
	            Font af = new Font();
	            af.setColor(Color.decode("#29388e"));
	            af.setStyle(Font.BOLD);
	            af.setSize(10f);

	          
	            PdfPTable table2 = new PdfPTable(8);
	            PdfPCell cell = new PdfPCell();
	            cell.setBorder(Rectangle.NO_BORDER);
	            table2.setWidthPercentage(100);
	            System.out.println("0000000");
	            if (subscriberObject.getPhoto() == null || "".equals(subscriberObject.getPhoto())) {
	                System.out.println("PHOTO CHECK2222: " + subscriberObject.getPhoto());
//	                String sub = ip+"/resources/images/no_image.jpg";
	                String sub = "http://"+ip+"/resources/image/noimage.jpeg";
	                 Image im2 = Image.getInstance(sub);
	                im2.scaleAbsoluteHeight(60);
	                im2.scaleAbsoluteWidth(55);
	                Chunk mcs = new Chunk(im2, 0, -10);
	                System.out.println("PHOTO : " + subscriberObject.getPhoto());

	                Paragraph ph2 = new Paragraph("", ff1);
	                String mso = "MSO ADDRESS \n" + msoobj.getMsoName() + "\n" + msoobj.getMsoStreet() + "\n" + msoobj.getMsoArea() + "\n" + msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()) + "\n" + String.valueOf(msoobj.getMsoContact());
	                ph2.add(mso);
	                ph2.add(new Chunk(g));
	                ph2.add(new Chunk(gg));
	                ph2.add(new Phrase(mcs));

	                pdf.add(ph2);
	            } else {
	                System.out.println("PHOTO CHECK1111111: " + subscriberObject.getPhoto());
	                System.out.println("PHOTO : " + subscriberObject.getPhoto());

	                Paragraph ph2 = new Paragraph("", ff1);
	                String mso = "MSO ADDRESS \n" + msoobj.getMsoName() + "\n" + msoobj.getMsoStreet() + "\n" + msoobj.getMsoArea() + "\n" + msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()) + "\n" + String.valueOf(msoobj.getMsoContact());
	                ph2.add(mso);
	                ph2.add(new Chunk(g));
	                ph2.add(new Chunk(gg));
	                ph2.add("\n");
	                ph2.add("\n");

	                pdf.add(ph2);

	            }

	            PdfPTable table = new PdfPTable(3);
	            table.setHorizontalAlignment(Element.ALIGN_CENTER);
	            table.setWidthPercentage(80);

	            Font font14 = new Font();
	            font14.setColor(Color.decode("#a03b8a"));
	            pdf.add(Chunk.NEWLINE);
	            Font f = new Font();
	            f.setColor(Color.MAGENTA);
	            
	            Paragraph ph20 = new Paragraph("", ff5);
	            ph20.add("");
	            ph20.add(new Chunk(g));
	            ph20.add(new Chunk(gg));
	            ph20.add("CAF NO : " + subscriberObject.getCasformid());

	          
	            PdfPTable tables = new PdfPTable(new float[]{1f, 1f, 1f, 1f});
	            tables.setSpacingBefore(5);
	            tables.setHeaderRows(1);
	            tables.setWidthPercentage(100);
	            tables.addCell(designCell4dup("CUSTOMER ACTIVATION FORM", 4, 1, PdfPCell.BOX));
	            tables.addCell(getCell1s("NAME", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("FATHER/SPOUSE NAME", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getFathername().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("MOBILE NO", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getMobileno(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("DATE OF BIRTH", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getDateofbirth(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("ADDRESS", PdfPCell.ALIGN_LEFT));
	            tables.addCell(designCelldup(subscriberObject.getAddress().toUpperCase(), 3, 1, PdfPCell.BOX));
	            tables.addCell(getCell1s("INSTALL ADDRESS", PdfPCell.ALIGN_LEFT));
	            tables.addCell(designCelldup(subscriberObject.getInstalladdress().toUpperCase(), 3, 1, PdfPCell.BOX));
	            tables.addCell(getCell1s("AREA", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getAreaname().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("STREET", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getStreetname().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("EMAIL", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getEmail(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("OPERATOR", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell1s(subscriberObject.getOperatorname().toUpperCase() + " (" + subscriberObject.getOperatorid() + ")", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell1s("ID PROOF TYPE", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getProoftypename().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("ID PROOF NO." + "(" + subscriberObject.getIdproof() + ")", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getIdproof(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("ADDRESS PROOF TYPE", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getAddresstypename().toUpperCase(), PdfPCell.ALIGN_LEFT, 1));
	            tables.addCell(getCell1s("ADDRESS PROOF NO.", PdfPCell.ALIGN_LEFT));
	            tables.addCell(getCell(subscriberObject.getAddressproof(), PdfPCell.ALIGN_LEFT, 1));
	            pdf.add(tables);
	            PdfPTable tablec = new PdfPTable(new float[]{1.5f, .2f, 1f, .2f, 1f});
	            tablec.setWidthPercentage(100);
	          
	            tablec.addCell(designCell4("ADDITIONAL DETAILS TO FILL ", 5, 1, PdfPCell.BOX));
	            tablec.addCell(getCell1s1("GENDER", PdfPCell.ALIGN_LEFT));
	          
	            tablec.addCell(getcheckbox(ip));
	            System.out.println("testing:&&&&&");
	            tablec.addCell(getCell2("MALE", PdfPCell.ALIGN_LEFT, 1));
	            tablec.addCell(getcheckbox(ip));
	            tablec.addCell(getCell2("FEMALE", PdfPCell.ALIGN_LEFT, 1));
	            tablec.addCell(getCell1s1("TYPE OF RESIDENCE", PdfPCell.ALIGN_LEFT));
	            tablec.addCell(getcheckbox(ip));
	            tablec.addCell(getCell2("RENTAL", PdfPCell.ALIGN_LEFT, 1));
	            tablec.addCell(getcheckbox(ip));
	            tablec.addCell(getCell2("OWNED", PdfPCell.ALIGN_LEFT, 1));
	            tablec.addCell(getCell1s1("CATEGORY OF SUBSCRIBER", PdfPCell.ALIGN_LEFT));
	            tablec.addCell(getcheckbox(ip));
	            tablec.addCell(getCell2("RESIDENTIAL", PdfPCell.ALIGN_LEFT, 1));
	            tablec.addCell(getcheckbox(ip));
	            tablec.addCell(getCell2("COMMERCIAL", PdfPCell.ALIGN_LEFT, 1));
	            System.out.println("testing:after*****");
	            pdf.add(tablec);
	            pdf.add(Chunk.NEWLINE);

	            Paragraph ph24 = new Paragraph("", ff2);
	            ph24.add("PLEASE SIGN THE CUSTOMER ACTIVATION BELOW : This Customer Activation contract is made between " + msoobj.getMsoName() + " and the Customer (details mentioned in the Customer Application form "
	                    + "above ). The Customer Activation contract include the Customer Application form (by reference,upon execution of the customer Application Form " + msoobj.getMsoName() + " "
	                    + "shall provide a Settopbox 'STB' to the customer, which will facilitate the customer to get the digital cable signals. The customer shall use the STB for self use only "
	                    + "address states in the Customer Application Form and shall not transfer the STB to any third party or any other places. \n"
	                    + "The details mentioned in the Customer Application Form are true and correct to the best of my Knowledge.");

	            pdf.add(ph24);
	            pdf.add(Chunk.NEWLINE);
	            Paragraph ph23 = new Paragraph("", ff5);
	            ph23.add("Date :....................");
	            ph23.add(new Chunk(g));
	            ph23.add(new Chunk(gg));
	            ph23.add("Signature :..........................");
	            ph23.add("\n");
	            ph23.add("\n");

	            pdf.add(ph23);
	            Paragraph ph25 = new Paragraph("", ff2);
	            ph25.add("(NOTE : The Customer Activation contract must be signed only by the Customer)");

	            pdf.add(ph25);

	            pdf.add(Chunk.NEWLINE);

	            PdfPTable tables1 = new PdfPTable(new float[]{1f, 1f, 1f, 1f});
	            tables1.setHeaderRows(1);
	            tables1.setWidthPercentage(100);
	            tables1.addCell(designCell4dup("FOR OFFICE USE ONLY", 4, 1, PdfPCell.NO_BORDER));
	            tables1.addCell(getCell1so("Customer Code : ", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));
	            tables1.addCell(getCell1so("Customer Id :", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello(String.valueOf(subscriberObject.getId()), PdfPCell.ALIGN_LEFT, 1));

	            tables1.addCell(getCell1so("Documents Checked by : ", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));
	            tables1.addCell(getCell1so("Account Created by :", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));

	            tables1.addCell(getCell1so("Verified by : ", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));
	            tables1.addCell(getCell1so("Installation Team Leader's Name :", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));

	            tables1.addCell(getCell1so("Activation Date : ", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));
	            tables1.addCell(getCell1so("Distributor Name :", PdfPCell.ALIGN_LEFT));
	            tables1.addCell(getCello("_______________________", PdfPCell.ALIGN_LEFT, 1));

	            pdf.add(tables1);

	            pdf.add(Chunk.NEXTPAGE);
	            
	            PdfPTable tables11 = new PdfPTable(new float[]{.5f, 2f, 2f});
	            tables11.setWidthPercentage(100);
	            tables11.addCell(getCell1("S.No", PdfPCell.ALIGN_CENTER));
	            tables11.addCell(getCell1("CAS ID", PdfPCell.ALIGN_CENTER));
	            tables11.addCell(getCell1("BOX ID ", PdfPCell.ALIGN_CENTER));
	            int j = 1;
	            for (SubscriberAccounts sa : subscriberaccounts) {
	                tables11.addCell(getCell(String.valueOf(j), PdfPCell.ALIGN_CENTER, j));
	                tables11.addCell(getCell(sa.getSmartcard(), PdfPCell.ALIGN_LEFT, j));
	                tables11.addCell(getCell(sa.getBoxid(), PdfPCell.ALIGN_LEFT, j));
	                j++;
	            }

	            pdf.add(tables11);
	            pdf.add(Chunk.NEWLINE);
	            for (String s : smartcards) {

	                List<SubscriberPackageDTO> sublistpack = smartcardpackageRepository.getSubscriberCurrentPackageDetails(s);
	                		
//	                System.out.println("" + s);
	                PdfPTable table1 = new PdfPTable(new float[]{.5f, 2f, 1f, 1f});
	                table1.setWidthPercentage(100);
	                table1.setHeaderRows(2);
	                table1.addCell(designCell4dup("SMARTCARD : " + s.toUpperCase(), 4, 1, PdfPCell.BOX));
	                table1.addCell(designCell4("BASE PACKAGE DETAILS ", 4, 1, PdfPCell.BOX));
	                table1.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell1("START DATE", PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

	                int i = 1;
	                for (SubscriberPackageDTO ac : sublistpack) {
	                    table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
	                    table1.addCell(getCell(ac.getPackagename().toUpperCase(), PdfPCell.ALIGN_LEFT, i));
	                    table1.addCell(getCell(ac.getStartdate(), PdfPCell.ALIGN_LEFT, i));
	                    table1.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, i));
	                    i++;
	                }

	                pdf.add(table1);

	                List<SubscriberPackageDTO> sublistaddon = smartcardpackageRepository.getSubscriberCurrentAddonPackageDetails(s);
	                	
	                PdfPTable table3 = new PdfPTable(new float[]{.5f, 2f, 1f, 1f});
	                table3.setWidthPercentage(100);
	                table3.setHeaderRows(2);
	                table3.addCell(designCell4("ADD-ON PACKAGE DETAILS ", 4, 1, PdfPCell.BOX));
	                table3.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
	                table3.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
	                table3.addCell(getCell1("START DATE", PdfPCell.ALIGN_CENTER));
	                table3.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));

	                int j1 = 1;
	                for (SubscriberPackageDTO ac : sublistaddon) {
	                    table3.addCell(getCell(String.valueOf(j1), PdfPCell.ALIGN_CENTER, j1));
	                    table3.addCell(getCell(ac.getPackagename().toUpperCase(), PdfPCell.ALIGN_LEFT, j1));
	                    table3.addCell(getCell(ac.getStartdate(), PdfPCell.ALIGN_LEFT, j1));
	                    table3.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, j1));
	                    j++;
	                }

	                pdf.add(table3);
	                List<SubscriberPackageDTO> sublistalacart =smartcardpackageRepository.getSubscriberCurrentAlacartePackageDetails(s);
	                		
	                PdfPTable table4 = new PdfPTable(new float[]{.5f, 2f, 1f, 1f});
	                table4.setWidthPercentage(100);
	                table4.setHeaderRows(2);
	                table4.addCell(designCell4("ALACARTE DETAILS ", 4, 1, PdfPCell.BOX));
	                table4.addCell(getCell1("S.NO", PdfPCell.ALIGN_CENTER));
	                table4.addCell(getCell1("PACKAGE NAME", PdfPCell.ALIGN_CENTER));
	                table4.addCell(getCell1("START DATE", PdfPCell.ALIGN_CENTER));
	                table4.addCell(getCell1("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
	                
	                int k = 1;
	                for (SubscriberPackageDTO ac : sublistalacart) {
	                    table4.addCell(getCell(String.valueOf(k), PdfPCell.ALIGN_CENTER, k));
	                    table4.addCell(getCell(ac.getPackagename().toUpperCase(), PdfPCell.ALIGN_LEFT, k));
	                    table4.addCell(getCell(ac.getStartdate(), PdfPCell.ALIGN_LEFT, k));
	                    table4.addCell(getCell(ac.getExpirydate(), PdfPCell.ALIGN_LEFT, k));
	                    k++;
	                }

	                pdf.add(table4);

	                pdf.add(Chunk.NEWLINE);

	            }
	            pdf.add(Chunk.NEWLINE);
	            pdf.add(Chunk.NEWLINE);
	            pdf.add(Chunk.NEWLINE);
	            pdf.add(Chunk.NEWLINE);
	            Paragraph ph21 = new Paragraph("", ff5);
	            ph21.add("LCO NAME :  " + subscriberObject.getOperatorname().toUpperCase() + "\n");
	            ph21.add("\n");
	            ph21.add("LCO CODE : " + subscriberObject.getOperatorid());
	            ph21.add(new Chunk(g));
	            ph21.add(new Chunk(gg));
	            ph21.add("LCO SIGNATURE & SEAL :..........................");

	            pdf.add(ph21);

	            pdf.close(); 
	            
			
		}
		catch(DocumentException e)
		{
			e.printStackTrace();
		}
		
	}

	public void SubscriberRechargeDetails(MsoMaster msoobj, Operator operatorObject, SubscriberMst subscriberObject,
			List<String> smartcards, int month, int year,  HttpServletResponse response)
			throws DocumentException, IOException {
		try {
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			String bill_no = year + "" + month + "" + subscriberObject.getOperatorid() + "" + subscriberObject.getId();
			String date = Dateformat.getDate();
			List<SubBill> billlist = new ArrayList<>();
			Document pdf = new Document(PageSize.A4.rotate());

			PdfWriter.getInstance(pdf, response.getOutputStream());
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

			table2.addCell(getCell8dup("OPERATOR DETAILS", operatorObject.getOperatorname(),
					String.valueOf(operatorObject.getOperatorid()), operatorObject.getArea(),
					operatorObject.getState() + "-" + String.valueOf(operatorObject.getPincode()),
					String.valueOf(operatorObject.getContactnumber1()), operatorObject.getMail()));
			table2.addCell(cell);
			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
//        System.out.println("TEST 2: ");
			pdf.add(table2);

			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);

			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"____________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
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
			tabledup.addCell(
					headDateTable2(subscriberObject.getCustomername().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("ADDRESS: ", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(subscriberObject.getAddress().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("CONTACT:", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(subscriberObject.getMobileno()), 1, 1, PdfPCell.NO_BORDER));
			PdfPTable tabledup2 = new PdfPTable(new float[] { 0.5f, 0.5f });
			tabledup2.addCell(headDateTable("BILL NO:", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2(bill_no, 1, 1, PdfPCell.NO_BORDER));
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
			pdf.add(Chunk.NEWLINE);
			System.out.println("smartcards:" + smartcards.size());
			for (String s : smartcards) {
				double totmrp = 0.0;
				double tottax = 0.0;
				double tot = 0.0;
				double basepackamt = 0.0;
				double addonamt = 0.0;
				double alacarteamt = 0.0;

				List<RechargeLogDTO> rechargeList = c.getrechargelistByMonthYearSmartcard(month, year, s);

				SubBill sb = new SubBill();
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

				for (RechargeLogDTO ac : rechargeList) {
					productlist += String.valueOf(ac.getPackageid()) + ",";
					table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
					table1.addCell(getCell(ac.getTransactiondate(), PdfPCell.ALIGN_LEFT, i));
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
						basepackamt += ac.getCustomeramount();
						break;
					case 3:
						addonamt += ac.getCustomeramount();
						break;
					case 4:
						alacarteamt += ac.getCustomeramount();
						break;
					default:
						break;
					}
					totmrp += ac.getMrp();
					tottax += ac.getTax();
					tot += ac.getCustomeramount();
					i++;
//                System.out.println("baseamount1;" + basepackamt + "addon1" + addonamt + "ala1" + alacarteamt);
				}

				table1.addCell(getCell5("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(totmrp))), PdfPCell.ALIGN_RIGHT));
				table1.addCell(
						getCellT(String.valueOf(Double.parseDouble(formatter.format(tottax))), PdfPCell.ALIGN_RIGHT));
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
					List<PackageInformation> list = packagemasterRepository.getCurrentPackages(productlist);

					int base_count = 0;
					int addon = 0;
					int alacarte = 0;

					List<String> blist = new ArrayList<>();
					List<String> alist = new ArrayList<>();
					List<String> alaracte_list = new ArrayList<>();
					String basename = "";
					String Addonname = "";
					try {

						for (PackageInformation object : list) {
							if (object.getProducttype() == 1) {
								basename = object.getProductname();
								String base_channel = packagesRepository.getPackagesByPackagename(basename)
										.getChannellist();
								base_channel = base_channel.endsWith(",")
										? base_channel.substring(0, base_channel.length() - 1)
										: base_channel;
								if (!base_channel.isEmpty()) {
									String base_[] = base_channel.split(",");
									for (String ss : base_) {
										base_count++;

										blist.add(channelRepository.getChannelBychannelId(Integer.parseInt(ss))
												.getChannelname());
									}
								}

							} else if (object.getProducttype() == 2) {
								Addonname += object.getProductname() + ",";
								String addon_channel = addonpackageRepository
										.getAddonpackageByAddonpackagename(object.getProductname())
										.getAddon_channel_list();

								addon_channel = addon_channel.endsWith(",")
										? addon_channel.substring(0, addon_channel.length() - 1)
										: addon_channel;
								if (!addon_channel.isEmpty()) {

									String addon_[] = addon_channel.split(",");
									for (String sss : addon_) {
										System.out.println("ADDON boy---" + sss);
										alist.add(channelRepository.getChannelBychannelId(Integer.parseInt(sss))
												.getChannelname());
										addon++;
									}

								} else {
									System.out.println("ADDON EMPTY---");
								}
							} else if (object.getProducttype() == 3) {

								String cc = channelRepository.getChannelBychannelId(object.getPackageid())
										.getChannelname();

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
						tableA.addCell(designCell4(Addonname + " " + "CHANNEL COUNT -" + addon, 4, 1, PdfPCell.BOX));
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
//*************************************************************************************end

				pdf.add(Chunk.NEWLINE);
			}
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
			for (SubBill ac : billlist) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table1.addCell(getCell(ac.getSmartcard().toUpperCase(), PdfPCell.ALIGN_LEFT, i));

				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getBase()))),
						PdfPCell.ALIGN_RIGHT, i));
				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getAddon()))),
						PdfPCell.ALIGN_RIGHT, i));
				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getAlacarte()))),
						PdfPCell.ALIGN_RIGHT, i));
				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getBasic_price()))),
						PdfPCell.ALIGN_RIGHT, i));
				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getTax()))),
						PdfPCell.ALIGN_RIGHT, i));
				table1.addCell(getCell(String.valueOf(Double.parseDouble(formatter.format(ac.getCustomer_amount()))),
						PdfPCell.ALIGN_RIGHT, i));

				g_bas += ac.getBase();
				g_ad += ac.getAddon();
				g_al += ac.getAlacarte();
				g_totbas += ac.getBasic_price();
				g_tottax += ac.getTax();
				g_tot += ac.getCustomer_amount();
				i++;
			}

			table1.addCell(getCell5g("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(g_bas))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(g_ad))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(g_al))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(g_totbas))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(g_tottax))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(g_tot))), PdfPCell.ALIGN_RIGHT));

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

			pdf.close();

		}

		catch (DocumentException e) {
			e.printStackTrace();
		}

	}

	public void smartcardrechargeexport(MsoMaster msoobj, String smartcard, HttpServletResponse response,
			List<smartcardRecharge> content) throws DocumentException, IOException {
		try {

			Image im1 = Image.getInstance(msoobj.getMsoLogo());
			Document pdf = new Document(PageSize.A4.rotate());

			PdfWriter.getInstance(pdf, response.getOutputStream());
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
			ph.add("SMARTCARD REPORT -" + smartcard.toUpperCase());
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
			table2.addCell(getCel1name("Smartcard", smartcard));
			table2.addCell(cell);
			table2.addCell(cell);

			table2.addCell(getCell8d("MSO ADDRESS", msoobj.getMsoName(), msoobj.getMsoStreet(), msoobj.getMsoArea(),
					msoobj.getMsoState() + "-" + String.valueOf(msoobj.getMsoPincode()),
					String.valueOf(msoobj.getMsoContact()), msoobj.getMsoEmail()));
			pdf.add(table2);
//      pdf.add(table2);
			PdfPTable table = new PdfPTable(3);
			table.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.setWidthPercentage(80);
			Font font14 = new Font();
			font14.setColor(Color.decode("#a03b8a"));
			Paragraph p4 = new Paragraph(
					"_________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			pdf.add(Chunk.NEWLINE);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			Paragraph pa1 = new Paragraph(new Phrase("SMARTCARD REPORT- " + smartcard.toUpperCase(), af));
			pa1.setAlignment(Element.ALIGN_CENTER);
			pdf.add(pa1);
			pdf.add(Chunk.NEWLINE);

			PdfPTable table1 = new PdfPTable(new float[] { 0.6f, 1, .8f, .8f, 1, 1, .8f, .8f, .8f, 1, 1.5f });
			table1.setWidthPercentage(100);
			table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("LogDate", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Old Day Per View ", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("New Day Per View", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Old Expirydate", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("New Expiry Date", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Previous Balance", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Recharge Amount", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("New Balance", PdfPCell.ALIGN_CENTER));

			table1.addCell(getCell1("Action", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell1("Description", PdfPCell.ALIGN_CENTER));
			table1.setHeaderRows(1);
			int i = 1;

			for (smartcardRecharge sa : content) {

				table1.addCell(getCell1s(String.valueOf(i), PdfPCell.ALIGN_CENTER));
				table1.addCell(getCell1s(sa.getLogDate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getOldDayPerView()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getNewDayPerView()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(sa.getOldExpiryDate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(sa.getNewExpiryDate(), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getOldBalance()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getRechargeAmount()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getNewBalance()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getRemarks2()), PdfPCell.ALIGN_LEFT));
				table1.addCell(getCell1s(String.valueOf(sa.getRemarks1()), PdfPCell.ALIGN_LEFT));

				i++;
			}

			pdf.add(table1);
			pdf.close();

		} catch (DocumentException e) {
			e.printStackTrace();
		}

	}

	public void export(SubscriberMst subscriberObject, SubscriberAccounts subdetails, Operator operatorObject,
			MsoMaster msoobj, HttpServletResponse response) throws DocumentException, java.io.IOException {
		try {
//		  int userAgent = c.getUseragentByRole(role);
//			SubscriberMst subscriberObject=c.getSubscriberMstDetailsbySubId(subid);
//			SubscriberAccounts subdetails=c.getSubAccountsDetailsBySmartcard(smartcard);
//			Operator operatorObject=c.getOperator(subscriberObject.getOperatorid());
//			MsoMaster msoobj=c.getMsoMaster();
			Image im1 = Image.getInstance(msoobj.getMsoLogo());
//			String productlist=c.GetCardCurrentChannellist(smartcard, userAgent);
//			List<RechargeLogDTO> rechargelist=rechargelogRepository.getRechargeLogBySmartcardProductList(smartcard, productlist);

			String date = Dateformat.getDate();
			int day = Dateformat.get_cur_day();
			int month = Dateformat.get_cur_month();
			int year = Dateformat.get_cur_year();
			String bill_no = day + "" + month + "" + year + "" + subscriberObject.getOperatorid() + ""
					+ subscriberObject.getId();
			Document pdf = new Document(PageSize.A4.rotate());

//	            pdf.setPageSize(PageSize.A4.rotate());
//	            File file = new File("/home/user/Subscriber_bill.pdf");
//	            FileOutputStream fos = new FileOutputStream(file);
//	           PdfWriter.getInstance(pdf, fos);

			PdfWriter.getInstance(pdf, response.getOutputStream());

			pdf.open();
			im1.scaleAbsoluteHeight(23);
			im1.scaleAbsoluteWidth(55);
			Chunk mc = new Chunk(im1, 0, -10);
			Chunk g = new Chunk(new VerticalPositionMark());
			Chunk gg = new Chunk(new VerticalPositionMark());
			Font ff1 = new Font();
			ff1.setSize(9f);
			com.lowagie.text.Paragraph ph = new com.lowagie.text.Paragraph("", ff1);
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
			java.util.Date d = new java.util.Date();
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
			table2.addCell(getCell8dup("OPERATOR DETAILS",
					operatorObject.getOperatorname() + " (" + operatorObject.getOperatorid() + ")",
					operatorObject.getArea(),
					operatorObject.getState() + "-" + String.valueOf(operatorObject.getPincode()),
					String.valueOf(operatorObject.getContactnumber1()), operatorObject.getMail(), ""));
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
					"___________________________________________________________________________________________________________________",
					font14);
			pdf.add(p4);
			Font f = new Font();
			f.setColor(Color.MAGENTA);
			pdf.add(Chunk.NEWLINE);
			PdfPTable table10 = new PdfPTable(new float[] { 1.5f, 0.5f, 1.5f });
			table10.setWidthPercentage(100);
			table10.addCell(getCell121("SUBSCRIBER DETAILS", PdfPCell.ALIGN_CENTER));
			table10.addCell(getCellB("", PdfPCell.NO_BORDER));
			table10.addCell(getCell121("BILL INFORMATION", PdfPCell.ALIGN_CENTER));
			table10.setHeaderRows(1);
			PdfPTable tabledup = new PdfPTable(new float[] { 0.5f, 0.5f });
			tabledup.addCell(headDateTable("SUBSCRIBER ID:", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(subscriberObject.getId()), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("NAME:", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(
					headDateTable2(subscriberObject.getCustomername().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("ADDRESS: ", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(subscriberObject.getAddress().toUpperCase(), 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable("CONTACT:", 1, 1, PdfPCell.NO_BORDER));
			tabledup.addCell(headDateTable2(String.valueOf(subscriberObject.getMobileno()), 1, 1, PdfPCell.NO_BORDER));
			PdfPTable tabledup2 = new PdfPTable(new float[] { 0.5f, 0.5f });
			tabledup2.addCell(headDateTable("BILL NO:", 1, 1, PdfPCell.NO_BORDER));
			tabledup2.addCell(headDateTable2(bill_no, 1, 1, PdfPCell.NO_BORDER));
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
			pdf.add(Chunk.NEWLINE);
			double totmrp = 0.0;
			double tottax = 0.0;
			double tot = 0.0;

			PdfPTable table1 = new PdfPTable(new float[] { .5f, 1, 1.5f, 1.5f, .7f, 1, .8f, .8f, .8f });
			table1.setWidthPercentage(100);
//	            table1.setHeaderRows(3);
			table1.addCell(
					designCell4("RECHARGE DETAILS (" + subdetails.getSmartcard() + " | " + subdetails.getBoxid() + ")",
							9, 1, PdfPCell.BOX));
			table1.addCell(getCell121("S.NO", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("PACKAGE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("PACKAGE TYPE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("DAYS", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("EXPIRY DATE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("PRICE", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("TAX", PdfPCell.ALIGN_CENTER));
			table1.addCell(getCell121("TOTAL COST", PdfPCell.ALIGN_CENTER));
			int i = 1;

			for (RechargeLogDTO ac : rechareglogdetails) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table1.addCell(getCell(ac.getTransactiondate(), PdfPCell.ALIGN_LEFT, i));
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

				totmrp += ac.getMrp();
				tottax += ac.getTax();
				tot += ac.getCustomeramount();
				i++;
			}
			DecimalFormat formatter = new DecimalFormat("##.##");
			table1.addCell(getCell5("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(totmrp))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(tottax))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(tot))), PdfPCell.ALIGN_RIGHT));

			pdf.add(table1);

			int addon = 0;
			int alacarte = 0;
			int base_count = 0;

			List<String> blist = new ArrayList<>();
			List<String> alist = new ArrayList<>();
			List<String> alaracte_list = new ArrayList<>();
			String basename = "";
			String Addonname = "";
			try {
				for (PackageInformation object : CurrentPackages) {
					if (object.getProducttype() == 1) {
						basename = object.getProductname();
						String base_channel = packagesRepository.getPackagesByPackagename(object.getProductname())
								.getChannellist();
						base_channel = base_channel.endsWith(",") ? base_channel.substring(0, base_channel.length() - 1)
								: base_channel;
						if (!base_channel.isEmpty()) {
							String base_[] = base_channel.split(",");
							for (String ss : base_) {

								blist.add(
										channelRepository.getChannelBychannelId(Integer.parseInt(ss)).getChannelname());
								base_count++;
							}
						}
					} else if (object.getProducttype() == 2) {
						Addonname += object.getProductname() + ",";
						String addon_channel = addonpackageRepository
								.getAddonpackageByAddonpackagename(object.getProductname()).getAddon_channel_list();
						addon_channel = addon_channel.endsWith(",")
								? addon_channel.substring(0, addon_channel.length() - 1)
								: addon_channel;
						if (!addon_channel.isEmpty()) {
							String addon_[] = addon_channel.split(",");
							for (String sss : addon_) {
								alist.add(channelRepository.getChannelBychannelId(Integer.parseInt(sss))
										.getChannelname());
								addon++;
							}
						}
					} else if (object.getProducttype() == 3) {
						alaracte_list.add(object.getProductname());
						alacarte++;
					}
				}
			} catch (Exception e) {
				System.out.println("Exception in write table package" + e.getMessage());
			}

			PdfPTable tableb = new PdfPTable(new float[] { 2.5f, 2.5f, 2.5f, 2.5f });
			tableb.setWidthPercentage(100);
			tableb.addCell(designCell4(basename + " " + "CHANNEL COUNT -" + base_count, 4, 1, PdfPCell.BOX));
			int count = 4 - (blist.size() % 4);
			if (count < 4) {
				for (int n = 1; n <= count; n++) {
					blist.add("");
				}
			}
			int k = 1;
			for (String s : blist) {
				tableb.addCell(getCell(s, PdfPCell.ALIGN_LEFT, 1));
				k++;
			}

			pdf.add(tableb);

			if (alist.size() != 0) {

				PdfPTable tableA = new PdfPTable(new float[] { 2.5f, 2.5f, 2.5f, 2.5f });
				tableA.setWidthPercentage(100);
				Addonname = Addonname.endsWith(",") ? Addonname.substring(0, Addonname.length() - 1) : Addonname;
				tableA.addCell(designCell4(Addonname + " " + "CHANNEL COUNT -" + addon, 4, 1, PdfPCell.BOX));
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
				for (String s : alaracte_list) {
					tableE.addCell(getCell(s, PdfPCell.ALIGN_LEFT, 1));
					kv++;
				}
				tableE.setSpacingAfter(15f);
				pdf.add(tableE);
			}

//	            writeTableData(table1,tableb,tableA,tableE);

			pdf.close();

		} catch (DocumentException e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}

	}

	public static PdfPCell designCell4(String content, int colspan, int rowspan, int border) {
		Font font = new Font();
		font.setSize(7f);
		font.setColor(Color.WHITE);
		font.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(content, font));
		cell.setColspan(colspan);
		cell.setRowspan(rowspan);
		cell.setBorder(border);
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#091F3E"));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	private void writeTableData(PdfPTable table1, PdfPTable tableb, PdfPTable tableA, PdfPTable tableE) {
		try {

			double totmrp = 0.0;
			double tottax = 0.0;
			double tot = 0.0;
			int i = 1;

			for (RechargeLogDTO ac : rechareglogdetails) {
				table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER, i));
				table1.addCell(getCell(ac.getTransactiondate(), PdfPCell.ALIGN_LEFT, i));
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

				totmrp += ac.getMrp();
				tottax += ac.getTax();
				tot += ac.getCustomeramount();
				i++;
			}
			DecimalFormat formatter = new DecimalFormat("##.##");
			table1.addCell(getCell5("TOTAL AMOUNT", PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(totmrp))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(
					getCellT(String.valueOf(Double.parseDouble(formatter.format(tottax))), PdfPCell.ALIGN_RIGHT));
			table1.addCell(getCellT(String.valueOf(Double.parseDouble(formatter.format(tot))), PdfPCell.ALIGN_RIGHT));

//          pdf.add(table1);

			int addon = 0;
			int alacarte = 0;
			int base_count = 0;

			List<String> blist = new ArrayList<>();
			List<String> alist = new ArrayList<>();
			List<String> alaracte_list = new ArrayList<>();
			String basename = "";
			String Addonname = "";
			try {
				for (PackageInformation object : CurrentPackages) {
					if (object.getProducttype() == 1) {
						basename = object.getProductname();
						String base_channel = packagesRepository.getPackagesByPackagename(object.getProductname())
								.getChannellist();
						base_channel = base_channel.endsWith(",") ? base_channel.substring(0, base_channel.length() - 1)
								: base_channel;
						if (!base_channel.isEmpty()) {
							String base_[] = base_channel.split(",");
							for (String ss : base_) {

								blist.add(
										channelRepository.getChannelBychannelId(Integer.parseInt(ss)).getChannelname());
								base_count++;
							}
						}
					} else if (object.getProducttype() == 2) {
						Addonname += object.getProductname() + ",";
						String addon_channel = addonpackageRepository
								.getAddonpackageByAddonpackagename(object.getProductname()).getAddon_channel_list();
						addon_channel = addon_channel.endsWith(",")
								? addon_channel.substring(0, addon_channel.length() - 1)
								: addon_channel;
						if (!addon_channel.isEmpty()) {
							String addon_[] = addon_channel.split(",");
							for (String sss : addon_) {
								alist.add(channelRepository.getChannelBychannelId(Integer.parseInt(sss))
										.getChannelname());
								addon++;
							}
						}
					} else if (object.getProducttype() == 3) {
						alaracte_list.add(object.getProductname());
						alacarte++;
					}
				}
			} catch (Exception e) {
				System.out.println("Exception in write table package" + e.getMessage());
			}

			tableb.addCell(designCell4(basename + " " + "CHANNEL COUNT -" + base_count, 4, 1, PdfPCell.BOX));
			int count = 4 - (blist.size() % 4);
			if (count < 4) {
				for (int n = 1; n <= count; n++) {
					blist.add("");
				}
			}
			int k = 1;
			for (String s : blist) {
				tableb.addCell(getCell(s, PdfPCell.ALIGN_LEFT, 1));
				k++;
			}

//          pdf.add(tableb);

			if (alist.size() != 0) {

				Addonname = Addonname.endsWith(",") ? Addonname.substring(0, Addonname.length() - 1) : Addonname;
				tableA.addCell(designCell4(Addonname + " " + "CHANNEL COUNT -" + addon, 4, 1, PdfPCell.BOX));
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
//              pdf.add(tableA);
			}

			if (alaracte_list.size() != 0) {

				tableE.addCell(designCell4("ALCARTE CHANNEL COUNT - " + alacarte, 4, 1, PdfPCell.BOX));
				int countE = 4 - (alaracte_list.size() % 4);
				if (countE < 4) {
					for (int n = 1; n <= countE; n++) {
						alaracte_list.add("");
					}
				}
				int kv = 1;
				for (String s : alaracte_list) {
					tableE.addCell(getCell(s, PdfPCell.ALIGN_LEFT, 1));
					kv++;
				}
				tableE.setSpacingAfter(15f);
//              pdf.add(tableE);
			}

		} catch (Exception e) {
			System.out.println("Exception in write table " + e.getMessage());
		}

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

	public PdfPCell getCell5(String text, int alignment) {
		Font f = new Font();
		f.setSize(7f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setColspan(6);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		return cell;
	}

	public PdfPCell getCell(String text, int alignment, int i) {
		Font f = new Font();
		f.setSize(7f);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(Rectangle.BOX);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		if (i % 2 == 0) {
			cell.setBackgroundColor(Color.decode("#D1D5F2"));
		}
		return cell;
	}

	public PdfPCell getCel1name(String t1, String t2) {
		PdfPCell cell = new PdfPCell();
		PdfPTable tt = new PdfPTable(2);
		tt.setWidthPercentage(125);
		tt.addCell(getcell11d(t1, PdfPCell.ALIGN_LEFT));
		tt.addCell(getcell9d(t2, PdfPCell.ALIGN_LEFT));

		cell.addElement(tt);
		cell.setColspan(4);
		cell.setPaddingLeft(50);
		cell.setBorder(Rectangle.NO_BORDER);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	public PdfPCell getCell1(String text, int align) {
		Font f = new Font();
		f.setSize(7f);
		f.setColor(Color.WHITE);
		f.setStyle(Font.BOLD);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setBackgroundColor(Color.decode("#636363"));
		cell.setHorizontalAlignment(align);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setBorder(Rectangle.BOX);
		return cell;
	}

	public PdfPCell getCell1s(String text, int align) {
		Font f = new Font();
		f.setSize(7f);
		f.setColor(Color.BLACK);
		PdfPCell cell = new PdfPCell(new Phrase(text, f));
		cell.setPadding(6);
		cell.setHorizontalAlignment(align);
		cell.setBorderColor(Color.decode("#8A8A8A"));
		cell.setBorder(Rectangle.BOX);
		return cell;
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
	  public static PdfPCell designCell4dup(String content, int colspan, int rowspan, int border) {
	        Font font = new Font();
	        font.setSize(7f);
	        font.setColor(Color.WHITE);
	        font.setStyle(Font.BOLD);
	        PdfPCell cell = new PdfPCell(new Phrase(content, font));
	        cell.setColspan(colspan);
	        cell.setRowspan(rowspan);
	        cell.setBorder(border);
	        cell.setPadding(6);
	        cell.setBackgroundColor(Color.decode("#10448F"));
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        return cell;

	    }
	  public static PdfPCell designCelldup(String content, int colspan, int rowspan, int border) {
	        Font font = new Font();
	        font.setSize(7f);
	        PdfPCell cell = new PdfPCell(new Phrase(content, font));
	        cell.setColspan(colspan);
	        cell.setRowspan(rowspan);
	        cell.setBorder(border);
	        cell.setPadding(6);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        return cell;

	    }
	  public PdfPCell getCell1s1(String text, int align) {
	        Font f = new Font();
	        f.setSize(7f);
	        f.setColor(Color.BLACK);
	        f.setStyle(Font.BOLD);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPaddingTop(15);
	        cell.setHorizontalAlignment(align);
	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }
	    public PdfPCell getcheckbox(String ip) throws DocumentException,IOException {
	    	
//	        String logo = ip+"/resources/images/checkbox.png";
	    	 String logo = "http://"+ip+"/resources/image/checkbox.png";
	        Image im = Image.getInstance(logo);
	        im.scaleAbsoluteHeight(20);
	        im.scaleAbsoluteWidth(20);

	        PdfPCell cell = new PdfPCell();
	        cell.setPadding(3);
	        cell.addElement(im);
	        return cell;
	    }
	    public PdfPCell getCell2(String text, int alignment, int i) {
	        Font f = new Font();
	        f.setSize(7f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPaddingTop(15);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        if (i % 2 == 0) {
	            cell.setBackgroundColor(Color.decode("#D1D5F2"));
	        }
	        return cell;
	    }
	    public PdfPCell getCell1so(String text, int align) {
	        Font f = new Font();
	        f.setSize(7f);
	        f.setColor(Color.BLACK);
	        f.setStyle(Font.BOLD);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(8);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.NO_BORDER);
	        return cell;
	    }
	    public PdfPCell getCello(String text, int alignment, int i) {
	        Font f = new Font();
	        f.setSize(7f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(8);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.NO_BORDER);
	        return cell;
	    }
	    
	    public void SublcoMonthwisePDFReport(MsoMaster msoobj,String ip,int month,int year,Operator operatorObject,RetailerMaster retailerobject,List<SublcoReportDTO> list,HttpServletResponse response) {
	        try {
	        	
	            Document pdf = new Document(PageSize.A4);
	        	PdfWriter.getInstance(pdf, response.getOutputStream());

	        	Image im1 = Image.getInstance(msoobj.getMsoLogo());
	     	    im1.scaleAbsoluteHeight(23);
	            im1.scaleAbsoluteWidth(55);
	            Chunk mc = new Chunk(im1, 0, -10);
	           
	            String logo = "http://"+ip+"/resources/image/checkbox.png";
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
	            ph.add("MONTHWISE RETAILER RECHARGE REPORT");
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
	            af.setColor(Color.decode("#a03b8a"));
	            af.setStyle(Font.BOLD);
	            af.setSize(10f);
	            address.add(g);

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
	            address.add("DATE" + "");
	            address.add("Year" + "");
	            address.add(g);
	            address.add(msoobj.getMsoEmail());

	            // pdf.add(address);
	            PdfPTable table2 = new PdfPTable(8);
	            PdfPCell cell = new PdfPCell();
	            cell.setColspan(2);
	            cell.setBorder(Rectangle.NO_BORDER);
	            table2.setWidthPercentage(100);
//	            table2.addCell(getCell6d("From Date", from_date, "To Date", to_date));

//	            table2.addCell(getCell8dup2("RETAILER DETAILS", retailerobject.getRetailer_name(), String.valueOf(retailerobject.getRetailer_id()), retailerobject.getArea_name(), retailerobject.getContact_no()));
	            table2.addCell(getCell8dup("OPERATOR DETAILS", operatorObject.getOperatorname(), String.valueOf(operatorObject.getOperatorid()), operatorObject.getArea(), operatorObject.getState() + "-" + String.valueOf(operatorObject.getPincode()), String.valueOf(operatorObject.getContactnumber1()), operatorObject.getMail()));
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
	            Paragraph pa = new Paragraph(new Phrase("MONTHWISE RETAILER RECHARGE REPORT " + Dateformat.getmonth1(month).toUpperCase() + "- " + year, af));
	            pa.setAlignment(Element.ALIGN_CENTER);
	            pdf.add(pa);
	            pdf.add(Chunk.NEWLINE);

	            PdfPTable table3 = new PdfPTable(new float[]{1f, 1f, 1f, 1f, 1f, 1f});
	            table3.setWidthPercentage(100);
	            table3.addCell(getCell1("Retailer Name", PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell(retailerobject.getRetailerName(), PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell1("Retailer Area", PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell(retailerobject.getAreaname(), PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell1("Retailer Contact_no", PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell(retailerobject.getContactNo(), PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell1("Address", PdfPCell.ALIGN_CENTER));
	            table3.addCell(getCell1t(retailerobject.getAddress().toUpperCase(), PdfPCell.ALIGN_LEFT));

	            pdf.add(table3);
	            pdf.add(Chunk.NEWLINE);

	            PdfPTable table1 = new PdfPTable(new float[]{.5f, 1, 1.5f, 1, 1, 1});
	            table1.setWidthPercentage(100);

	            table1.addCell(getCell1("S.N0", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Customer Name", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Smartcard", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Box Id", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("Package", PdfPCell.ALIGN_CENTER));
	            table1.addCell(getCell1("MRP", PdfPCell.ALIGN_CENTER));
//	            table1.addCell(getCell1("Operator Name", PdfPCell.ALIGN_CENTER));
	            table1.setHeaderRows(1);
	            int i = 1;
	            for (SublcoReportDTO p : list) {

	                System.out.println("cust " + p.getCustomername() + " smart " + p.getSmartcard() + " box " + p.getBoxid() + " pack" + p.getProductname() + " mrp " + p.getMrp());
	                table1.addCell(getCell(String.valueOf(i), PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell(p.getCustomername().toUpperCase(), PdfPCell.ALIGN_LEFT));
	                table1.addCell(getCell(p.getSmartcard(), PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell(p.getBoxid(), PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell(p.getProductname(), PdfPCell.ALIGN_CENTER));
	                table1.addCell(getCell(String.valueOf(p.getMrp()), PdfPCell.ALIGN_CENTER));
	                i++;

	            }

	            System.out.println("size :" + list.size());

	            pdf.add(table1);
	            pdf.close();

	           	            
	        } catch (Exception e) {
	            System.out.println("EXCEPTION IN MONTHWISE SUBLCO RECHARGE PDF REPORT:" + e.getMessage());
	        }
	    }
	    public PdfPCell getCell(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(8f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(7);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }
	    public PdfPCell getCell1t(String text, int align) {
	        Font f = new Font();
	        f.setSize(8f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(7);
	        cell.setColspan(5);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

}
