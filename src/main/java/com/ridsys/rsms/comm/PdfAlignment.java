package com.ridsys.rsms.comm;

import java.awt.Color;

import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;

public class PdfAlignment {
	 public PdfPCell getCell(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(8f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(6);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCell_color(String text, int alignment, int i) {
	        Font f = new Font();
	        f.setSize(8f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(6);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        cell.setBackgroundColor(Color.decode(color(i)));

	        return cell;
	    }

	    public String color(int useragent) {
	        String color = "";
	        try {
	            switch (useragent) {
	                case 1: // mso
	                    color = "#AEDBF6";
	                    break;

	                case 2: // LCO mobile
	                    color = "#F9F1A3";
	                    break;

	                case 3: // LCO WEB
	                    color = "#BFFAB8";
	                    break;

	                case 4:// SUBLCO
	                    color = "3C5FAFC";
	                    break;

	                case 5:// SUBSCRIBER MOBILE
	                    color = "#FCC5F5";
	                    break;

	                case 6:// SUBSCRIBER WEB
	                    break;
	                default:

	            }
	        } catch (Exception e) {
	        }
	        return color;
	    }

	    public PdfPCell getCell5col(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(10f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        f.setColor(Color.black);
	        f.setStyle(Font.BOLD);
	        cell.setPadding(7);
	        cell.setColspan(5);
//	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCell5col1(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(10f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        f.setColor(Color.black);
	        f.setStyle(Font.BOLD);
	        cell.setPadding(4);
	        cell.setColspan(2);
//	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCell6col(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(10f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        f.setColor(Color.black);
	        f.setStyle(Font.BOLD);
	        cell.setPadding(7);
	        cell.setColspan(7);
//	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCell2col(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(10f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        f.setColor(Color.black);
	        f.setStyle(Font.BOLD);
	        cell.setPadding(5);
	        cell.setColspan(2);
//	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCell1(String text, int align) {
	        Font f = new Font();
	        f.setSize(8f);
	        f.setColor(Color.WHITE);
	        f.setStyle(Font.BOLD);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(5);
	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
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

	    public PdfPCell getCellwithoutcolor(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(10f);
	        f.setStyle(Font.BOLD);
	        f.setColor(Color.black);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(4);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);

	        return cell;
	    }

	    public PdfPCell getCellwithoutcolor_bold(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(9f);
//	        f.setStyle(Font.BOLD);
	        f.setColor(Color.black);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(9);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);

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
	        //  cell.setPaddingLeft(50);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;
	    }

	    public PdfPCell getcell9d(String txt, int align) {
	        Font ff = new Font();
	        ff.setSize(9);
	        PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
	        cell.setColspan(4);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.NO_BORDER);
	        return cell;
	    }

	    public PdfPCell getcell10d(String txt, int align) {
	        Font ff = new Font();
	        ff.setSize(9);
	        ff.setColor(Color.white);
	        PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
	        cell.setBackgroundColor(Color.decode("#a03b8a"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        return cell;
	    }

	    public PdfPCell getcell7d(String txt, int align) {
	        Font ff = new Font();
	        ff.setSize(9);
	        PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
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

	    private PdfPCell getCell6d(String d1, String da1, String d2, String da2) {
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

	    public PdfPCell getCell4d(String d1, String da1, String d2, String da2, String d3, String da3, String d4, String da4) {
	        PdfPCell cell = new PdfPCell();
	        PdfPTable tt = new PdfPTable(4);
	        tt.setWidthPercentage(100);
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(d1, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell10d(d2, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell10d(d3, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d(da3, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell10d(d4, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d(da4, PdfPCell.ALIGN_LEFT));
	        cell.addElement(tt);
	        cell.setColspan(2);
	        cell.setPadding(2);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;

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
	    
	     public PdfPCell getCelll6d(String d1, String da1, String d2, String da2) {
	        PdfPCell cell = new PdfPCell();
	        PdfPTable tt = new PdfPTable(4);
	        tt.setWidthPercentage(100);
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(da1, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell10d(d2, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(da2, PdfPCell.ALIGN_LEFT));
	        cell.addElement(tt);
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;

	    }
	    public PdfPCell getCell6d1(String d1, String da1, String d2, String da2) {
	        PdfPCell cell = new PdfPCell();
	        PdfPTable tt = new PdfPTable(4);
	        tt.setWidthPercentage(100);
	        tt.addCell(getcell9d1("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d1("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d1(d1, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d1(da1, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell10d1(d2, PdfPCell.ALIGN_LEFT));
	        tt.addCell(getcell7d1(da2, PdfPCell.ALIGN_LEFT));
	        cell.addElement(tt);
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;

	    }

	    public static PdfPCell getcell7d1(String txt, int align) {
	        Font ff = new Font();
	        ff.setSize(9);
	        PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public static PdfPCell getcell9d1(String txt, int align) {
	        Font ff = new Font();
	        ff.setSize(9);
	        PdfPCell cell = new PdfPCell(new Phrase(txt, ff));
	        cell.setColspan(4);
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.NO_BORDER);
	        return cell;
	    }

	    public static PdfPCell getcell10d1(String txt, int align) {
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

	    public PdfPCell getCell6d2(String d1, String da1, String Month, String display_month) {
	        PdfPCell cell = new PdfPCell();
	        PdfPTable tt = new PdfPTable(2);
	        tt.setWidthPercentage(100);
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(da1, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(Month, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(display_month, PdfPCell.ALIGN_CENTER));
	        cell.addElement(tt);
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;
	    }

	    public PdfPCell getCell6d2(String d1, String da1, String Month, String display_month, String year, int dispyear) {
	        PdfPCell cell = new PdfPCell();
	        PdfPTable tt = new PdfPTable(4);
	        tt.setWidthPercentage(100);
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell9d("", PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(d1, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(da1, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(Month, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(display_month, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell10d(year, PdfPCell.ALIGN_CENTER));
	        tt.addCell(getcell7d(String.valueOf(dispyear), PdfPCell.ALIGN_CENTER));
	        cell.addElement(tt);
	        cell.setColspan(2);
	        cell.setPadding(3);
	        cell.setBorder(Rectangle.NO_BORDER);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        return cell;
	    }

	    public PdfPCell records(String content, int colspan, int rowspan, int border, int index) {
	        Font font = new Font();
	        font.setSize(10f);
	        font.setColor(Color.decode("#000000"));
	        if (content.equals("DETECTION")) {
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

	    public PdfPCell rightAlign(String content, int colspan, int rowspan, int border, int index) {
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
	        cell.setBackgroundColor(Color.decode("#0098B0"));
	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
	        return cell;
	    }

	    public PdfPCell getCell1A(String text, int align) {
	        Font f = new Font();
	        f.setSize(6f);
	        f.setColor(Color.WHITE);
	        f.setStyle(Font.BOLD);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(5);
	        cell.setBackgroundColor(Color.decode("#0098B0"));
//	        cell.setBorderColor(Color.decode("#8A8A8A"));
	        cell.setHorizontalAlignment(align);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }

	    public PdfPCell getCellA(String text, int alignment) {
	        Font f = new Font();
	        f.setSize(5f);
	        PdfPCell cell = new PdfPCell(new Phrase(text, f));
	        cell.setPadding(6);
	        cell.setHorizontalAlignment(alignment);
	        cell.setBorder(Rectangle.BOX);
	        return cell;
	    }
}
