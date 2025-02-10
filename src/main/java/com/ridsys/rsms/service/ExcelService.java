package com.ridsys.rsms.service;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;
import com.ridsys.rsms.models.channel;
import io.jsonwebtoken.io.IOException;

@Service
public class ExcelService {

	public List<channel> readexcelfile(String filepath) throws IOException, java.io.IOException {
		List<channel> uploadedchannel = new ArrayList<>();
		try {
			InputStream inputstream = new FileInputStream(filepath);
			Workbook workbook = WorkbookFactory.create(inputstream);
			org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(0);
			System.out.println("filepath:" + filepath);
			for (int i = 2; i < sheet.getPhysicalNumberOfRows(); i++)
//		for(Row row:sheet)
			{
				channel chan = new channel();
				Row row = sheet.getRow(i);
				DataFormatter dataformat = new DataFormatter();
//			String ts_id=row.getCell(0).getStringCellValue();
				String ts_id = dataformat.formatCellValue(row.getCell(0));
				String frequency = dataformat.formatCellValue(row.getCell(1));
				String servicename = dataformat.formatCellValue(row.getCell(2));
				String serviceid = dataformat.formatCellValue(row.getCell(3));
				String productid = dataformat.formatCellValue(row.getCell(4));
				String inramount = dataformat.formatCellValue(row.getCell(5));
				String categoryname = dataformat.formatCellValue(row.getCell(6));
				String broadcastername = dataformat.formatCellValue(row.getCell(7));
				String channeltype = dataformat.formatCellValue(row.getCell(8));
				String distributorname = dataformat.formatCellValue(row.getCell(9));
				String channelstatus = dataformat.formatCellValue(row.getCell(10));

				chan.setTsid(Integer.parseInt(ts_id));
				chan.setChannelfrequency(Double.parseDouble(frequency));
				chan.setChannelname(servicename);
				chan.setServiceid(Integer.parseInt(serviceid));
				chan.setProduct_id(Integer.parseInt(productid));
				chan.setInramount(Double.parseDouble(inramount));
				chan.setCategoryname(categoryname);
				chan.setBroadcastername(broadcastername);
				chan.setChanneltypename(channeltype);
				chan.setDistributorname(distributorname);
				chan.setStatusdisplay(channelstatus);
				chan.setFilepath(filepath);

//			System.out.println("tsid"+ts_id);
//			System.out.println("tsid"+frequency);
//			System.out.println("tsid"+servicename);
//			System.out.println("tsid"+serviceid);
//			System.out.println("productid:"+productid);
//			System.out.println("tsid"+inramount);
//			System.out.println("tsid"+categoryname);
//			System.out.println("tsid"+broadcastername);
//			System.out.println("tsid"+channeltype);
//			System.out.println("tsid"+distributorname);
//			System.out.println("tsid"+channelstatus);
				uploadedchannel.add(chan);

			}
			workbook.close();
			inputstream.close();
//        return new ResponseEntity<List<channel>>(uploadedchannel,HttpStatus.OK);
//		System.out.println("uploadedchannel"+uploadedchannel);
		} catch (Exception e) {
			System.out.println("Exception in uploadchannellist:" + e.getMessage());
		}
		return uploadedchannel;
//        return ResponseEntity.ok(new MessageResponse("File Uploaded Successfullly"));
	}

}
