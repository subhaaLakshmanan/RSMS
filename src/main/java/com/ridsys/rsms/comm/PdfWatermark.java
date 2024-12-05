package com.ridsys.rsms.comm;

import java.awt.Color;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;

public class PdfWatermark extends PdfPageEventHelper{
@Override
public void onEndPage(PdfWriter writer, Document document) {
    PdfContentByte canvas = writer.getDirectContentUnder();
    Font f = new Font();
    f.setColor(Color.decode("#efefff"));
    f.setSize(50);
    Phrase watermark = new Phrase("R - SMS ", f);
    ColumnText.showTextAligned(canvas, Element.ALIGN_CENTER, watermark, 347, 410, 55);

}
}
