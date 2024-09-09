package com.ridsys.rsms.GOCAS;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.RCAS.BitOutputStream;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.service.ProductTypeService;
@Component
public class GenerateStreamGOCAS {
	@Autowired
	 CommonClass c;
	BitOutputStream os=new BitOutputStream();
	 public String activation(String smartcard, String box_id, SubscriberInfo subinfo) {
	        String result = "Failed";
	        try {

	            // Card Activation Command
	            result = COMMAND_11(Integer.parseInt(smartcard), 1);
	            System.out.println("GOCAS_COMMAND_11: " + result);

	            // STB and Card Binding Command           
	            result = COMMAND_36(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16), subinfo.getExpiryDate());
	            System.out.println("GOCAS_COMMAND_36: " + result);

//	                        if (result.contains("Success")) {
	            result = COMMAND_1(Integer.parseInt(smartcard), subinfo.getPackageInfo().size(), subinfo.getPackageInfo(), subinfo.getExpiryDate());
	            System.out.println("GOCAS_COMMAND_1: " + result);
//	                        }
	        } catch (Exception e) {
	            System.out.println("GOCAS_activation: " + e.getMessage());
	        }
	        return result;
	    }
	 public String COMMAND_36_DEPAIR(int card_id, int stb_id) throws IOException, ParseException {
	         String results = "";
	    try{
	        Calendar cal = Calendar.getInstance(TimeZone.getDefault());
	        cal.add(Calendar.MONTH, +1);
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	        System.out.println("date:" + end_time);
	        System.out.println("smart_card:" + stb_id);
	        System.out.println("box id" + card_id);

	        BitOutputStream os = new BitOutputStream(19 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x24, 8);
	        //command length=2
	        os.writeFromLSB(13, 16);
	        //stb_id=4
	        os.write(stb_id);
	        //send now=1
	        os.writeFromLSB(0x01, 8);
	        //pair type default 0=1
	        os.writeFromLSB(0x00, 8);
	        //end_time=4
	        os.writeFromLSB(end_time, 32);
	        //count of cards=1
	        os.writeFromLSB(0, 8);
	        //smart card id=4
//	        os.write(card_id);
	        //reserved1
//	        os.writeFromLSB(0xFF, 16);
	        //reserved2
	        os.writeFromLSB(0xFFFF, 16);

	        results = sendCommand(os.toByteArray());
	          }catch (Exception e) {
	            System.out.println("gocas command depair:" + e.getMessage());
	        }
	         return results;
	    }
	 
	    public String deactivation(String smartcard, String box_id, List<SmartcardPackage> list) {
	        String result = "Failed";
	        try {

	            result = COMMAND_1_DEACTIVE(Integer.valueOf(smartcard), list);
	            System.out.println("GOCAS_COMMAND_1: " + result);

	            // STB and Card Binding Command
	            String endDate = Dateformat.getCurrentDatetime();
	            result = COMMAND_36(Integer.parseInt(smartcard), Integer.parseInt(box_id, 16), endDate);
	            System.out.println("GOCAS_COMMAND_36: " + result);

	            // Card Deactivation Command
	            result = COMMAND_11(Integer.parseInt(smartcard), 0);
	            System.out.println("GOCAS_COMMAND_11: " + result);

	        } catch (Exception e) {
	            System.out.println("GOCAS_deactivation: " + e.getMessage());
	        }
	        return result;
	    }

	    public String productRemoval(String smartcard, List<PackageInformation> pack_info, String expiry_date) {
	        String result = "Failed";
	        try {
	            result = COMMAND_1_DEACTIVE_PRODUCTS(Integer.parseInt(smartcard), pack_info, expiry_date);
	            System.out.println("GOCAS_COMMAND_1_DEACTIVE_PRODUCTS: " + result);

	        } catch (Exception e) {
	            System.out.println("GOCAS_productRemoval: " + e.getMessage());
	        }
	        return result;
	    }

	    public String entitlementUpdate(String smartcard, List<SmartcardPackage> list, SubscriberInfo subinfo) {
	        String result = "Failed";
	        try {

	            result = COMMAND_1_DEACTIVE(Integer.valueOf(smartcard), list);
	            System.out.println("GOCAS_COMMAND_1: " + result);

	            result = COMMAND_1(Integer.parseInt(smartcard), subinfo.getPackageInfo().size(), subinfo.getPackageInfo(), subinfo.getExpiryDate());
	            System.out.println("GOCAS_COMMAND_2: " + result);

	        } catch (Exception e) {
	            System.out.println("GOCAS_deactivation: " + e.getMessage());
	        }
	        return result;
	    }

	    public String entitlementCancel(String smartcard, List<SmartcardPackage> list) {
	        String result = "Failed";
	        try {

	            result = COMMAND_1_DEACTIVE(Integer.valueOf(smartcard), list);
	            System.out.println("GOCAS_COMMAND_1: " + result);

	        } catch (Exception e) {
	            System.out.println("GOCAS_deactivation: " + e.getMessage());
	        }
	        return result;
	    }


	    public String COMMAND_1(int card_id, int product_amount, List<PackageInformation> product_no_list, String expirydate) throws ParseException, IOException {
	//int begin_time = (int) (new Date().getTime()/1000); 
//	        product_amount = 1;
//	        product_no_list = new ArrayList<Integer>();
//	        product_no_list.add(900);
	        String res = "";
	        int product_size = 15;
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -3);
	        cal1.add(Calendar.MINUTE, -27);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);
	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.YEAR, +1);
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	        Date d = df.parse(expirydate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);

	        System.out.println("product list gospell:" + product_no_list.size());

	        System.out.println("begin_time: " + begin_time + " end_time: " + end_time);

	        List<Integer> idlist = new ArrayList<>();
	        for (PackageInformation i : product_no_list) {
//	            System.out.println(" I product:" + i.getCas_product_id());
	            idlist.add(i.getCasproductid());

	        }

	        Integer[] product_id = new Integer[idlist.size()];
//	        System.out.println("TEST1");
	        idlist.toArray(product_id);
//	        System.out.println("product:" + idlist);
	        Integer[][] product = null;
//	        System.out.println("TEST2");
	        product = block_data(product_id, product_size);
//	        System.out.println("AMOUNT:" + product.length);
//	        System.out.println("product:id:" + product_id.length + "size of product:" + product_size);
	        if (product_amount > 15) {
//	            System.out.println("first:");
	            for (int i = 0; i < product.length; i++) {

	                BitOutputStream os = new BitOutputStream((12 + (13 * (product[i].length))) * 8);
	                //session =2
	                os.writeFromLSB(0x01, 16);
	                //cas version =1
	                os.writeFromLSB(0x02, 8);
	                //command type=1
	                os.writeFromLSB(0x01, 8);
	                //command length=2
	                os.writeFromLSB(6 + (13 * product[i].length), 16);
	                //smart card id=4
	                os.write(card_id);

	                //send now flag=1
	                os.writeFromLSB(0x01, 8);
	                //product amount=1
	                os.writeFromLSB(product[i].length, 8);
	                //product list service id=13

	                for (int j = 0; j < product[i].length; j++) {
	                    //send or not=1
	                    os.writeFromLSB(0x01, 8);
	                    //taping ctrl=1 01 fixed(business scope)
	                    os.writeFromLSB(0x01, 8);
	                    //product number-service id=2
	                    os.writeFromLSB(product[i][j], 16);
	                    //begin time=4
//	                    System.out.println("product:" + product[i][j]);
	                    os.writeFromLSB(begin_time, 32);
	                    //end time=4
	                    os.writeFromLSB(end_time, 32);
	                    //description=1
	                    os.writeFromLSB(0x00, 8); //description
	                }

	                res = sendCommand(os.toByteArray());
	            }

	        } else {

	            BitOutputStream os = new BitOutputStream((12 + (13 * product_no_list.size())) * 8);
	            //session =2
	            os.writeFromLSB(0x01, 16);
	            //cas version =1
	            os.writeFromLSB(0x02, 8);
	            //command type=1
	            os.writeFromLSB(0x01, 8);
	            //command length=2
	            os.writeFromLSB(6 + (13 * product_no_list.size()), 16);
	            //smart card id=4
	            os.write(card_id);
	            //send now flag=1
	            os.writeFromLSB(0x01, 8);
	            //product amount=1
	            os.writeFromLSB(product_amount, 8);
	            //product list service id=13
	            for (PackageInformation i : product_no_list) {
	                //send or not=1
	                os.writeFromLSB(0x01, 8);
	                //taping ctrl=1 01 fixed(business scope)
	                os.writeFromLSB(0x01, 8);
	                //product number-service id=2
	                os.writeFromLSB(i.getCasproductid(), 16);
	                System.out.println("product id:" + i);
	                //begin time=4
	                os.writeFromLSB(begin_time, 32);
	                //end time=4
	                os.writeFromLSB(end_time, 32);
	                //description=1
	                os.writeFromLSB(0x00, 8); //description  
	            }
	            res = sendCommand(os.toByteArray());

	        }
	        return res;
	    }

	    public Integer[][] block_data(Integer[] data_array, int chunk_size) {
	        int block_count = 0;
	        Integer[][] output = null;
	        if (data_array.length % chunk_size == 0) {
	            block_count = (data_array.length / chunk_size);
	            output = new Integer[block_count][];
	            for (int i = 0; i < block_count; i++) {
	                int start = i * chunk_size;
	                int length = Math.min(data_array.length - start, chunk_size);

	                Integer[] temp = new Integer[length];
	                System.arraycopy(data_array, start, temp, 0, length);
	                output[i] = temp;
	            }
	            return output;
	        } else {
	            block_count = (data_array.length / chunk_size) + 1;
	            output = new Integer[block_count][];
	            for (int i = 0; i < block_count; i++) {
	                int start = i * chunk_size;
	                int length = Math.min(data_array.length - start, chunk_size);

	                Integer[] temp = new Integer[length];
	                System.arraycopy(data_array, start, temp, 0, length);
	                output[i] = temp;
	            }
	            return output;
	        }
	    }

	    public String COMMAND_3(int card_id) throws IOException {
	        String res = "";
	        BitOutputStream os = new BitOutputStream(10 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x03, 8);
	        os.writeFromLSB(0x04, 16);
	        os.write(card_id);
	        res = sendCommand(os.toByteArray());
	        return res;
	    }

	    public void COMMAND_8(int card_id) throws IOException {
	        BitOutputStream os = new BitOutputStream(10 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x08, 8);
	        os.writeFromLSB(0x04, 16);
	        os.write(card_id);
	        sendCommand(os.toByteArray());
	    }

	    public void COMMAND_9(int card_id) throws IOException {
	        BitOutputStream os = new BitOutputStream(10 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x09, 8);
	        os.writeFromLSB(0x04, 16);
	        os.write(card_id);
	        sendCommand(os.toByteArray());
	    }

	    public void COMMAND_10(int card_id, String operator_name) throws IOException {//card issue to operator
	        BitOutputStream os = new BitOutputStream(71 * 8);

	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x0A, 8);
	        os.writeFromLSB(0x41, 16);
	        os.write(card_id);
	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(0x00, 32); //MASTER CARD_ID
	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(0x00000000, 32);
	        os.writeFromLSB(0x00000000, 32);
	        os.writeFromLSB(0x00, 16);
	        os.writeFromLSB(0x00, 8);
	        os.writeFromLSB(0x00, 32);
	        // operator name = 20 
	        int extra = 20 - operator_name.length();
	        os.write(operator_name.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }

	        for (int i = 0; i < 20; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        sendCommand(os.toByteArray());
	    }

	    public void COMMAND_17(int card_id, int product_no, String expired_time) throws IOException {
	        BitOutputStream os = new BitOutputStream(16 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x11, 8);
	        os.writeFromLSB(0x0A, 16);
	        os.write(card_id);
	        os.writeFromLSB(product_no, 16);
	        //os.writeFromLSB(expired_time, 32);
	        sendCommand(os.toByteArray());
	    }

	    public void COMMAND_18(int card_id, int product_no) throws IOException {
	        BitOutputStream os = new BitOutputStream(14 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x12, 8);
	        os.writeFromLSB(0x08, 16);
	        os.write(card_id);
	        os.writeFromLSB(product_no, 16);
	        sendCommand(os.toByteArray());
	    }
	//paring box id

	    public String COMMAND_36(int card_id, int stb_id, String endDate) throws IOException, ParseException {//paring boxid
	        System.out.println("typesmartcard: " + card_id + " stbid: " + stb_id + " endDate: " + endDate);

//	        Calendar cal = Calendar.getInstance(TimeZone.getDefault());
//	        cal.add(Calendar.MONTH, +1);
//	        Date result = cal.getTime();
//	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String endDate = df.format(result);
	        Date d = df.parse(endDate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	        System.out.println("date:" + end_time);

	        BitOutputStream os = new BitOutputStream(25 * 8);
	        os.writeFromLSB(0x01, 16);
	        os.writeFromLSB(0x02, 8);
	        os.writeFromLSB(0x24, 8);
	        os.writeFromLSB(0x13, 16);
	        os.write(stb_id);
	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(0x00, 8);
	        os.writeFromLSB(end_time, 32);
	        os.writeFromLSB(0x01, 8);
	        os.write(card_id);
	        os.writeFromLSB(0xFF, 16);
	        os.writeFromLSB(0xFF, 16);
	        byte[] bytes = os.toByteArray();
	        return sendCommand(os.toByteArray());
	    }

	    //for Activation
	    public String COMMAND_11(int card_id, int card_status) throws IOException {
	        String result = "";
	        try {
	            BitOutputStream os = new BitOutputStream(12 * 8);

	            os.writeFromLSB(0x01, 16);
	            os.writeFromLSB(0x02, 8);
	            os.writeFromLSB(0x0B, 8);
	            os.writeFromLSB(0x06, 16);
	            os.write(card_id);
	            os.writeFromLSB(0x01, 8); //send or not 
	            os.writeFromLSB(card_status, 8); //card status
	            System.out.println(os.toString());
	            result = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println("gocas command 11:" + e.getMessage());
	        }
//	         System.out.println("result:"+result);
	        return result;
	    }
	
	    //CONDITIONAL COMMAND FOR OSD(Message)
	    public String COMMAND_OSD_14(int card_id, int is_control, int force_msg, String message, int duration, int frequency) throws ParseException, IOException {
	        //System.out.println(epoch);
	        String result = "";
	        byte[] c = COMMAND_OSD_29(message, is_control, card_id, force_msg, duration, frequency);

	        BitOutputStream os = new BitOutputStream((14 + c.length) * 8);
	        //Session ID
	        os.writeFromLSB(0x01, 16);
	        //(2)//CAS Version
	        os.writeFromLSB(0x02, 8);
	        //(3)//Command Type
	        os.writeFromLSB(0x0E, 8);
	        //(4)//Data Length
	        os.writeFromLSB((8 + c.length), 16);
	        //(6)//Condition Lenght
	        os.writeFromLSB(0x06, 16);
	        //(8)//Contion Type - ID
	        os.writeFromLSB(0x23, 8);
	        //(9)//Relational Operator - ==
	        os.writeFromLSB(0x17, 8);
	        //(10)//Card Id
	        os.write(card_id);

	        //(15)//Content
	        os.write(c);

	        result = sendCommand(os.toByteArray());
	        return result;
	    }

	    //OSD
	    public byte[] COMMAND_OSD_29(String Content, int is_control, int card_id, int forcemsg, int duration, int frequency) throws ParseException {

	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);

	        Calendar cal = Calendar.getInstance();
	        Date result = cal.getTime();
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        int end_time = (int) (((d.getTime() + (duration * 1000)) - 3600 * (2500)) / 1000);

	        BitOutputStream os;

	        if (is_control == 0x00) {
	            os = new BitOutputStream(14 * 8);
	        } else {
	            os = new BitOutputStream((42 + Content.length()) * 8);
	        }

	        //(1)//Lenght Command
	        os.writeFromLSB(0x1D, 8);
	        //4 Bytes//ExpriedTime: Command expired time, which means CAS will stop sending this command after this point in time.
	        os.writeFromLSB(end_time, 32);
	        //OSD_ID - 4

	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(card_id, 24);
	        //Reserved - 4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //IsControl - 1

	        os.writeFromLSB(is_control, 8);
	        //StartTime - 4
	        if (is_control == 0x01) {
	            os.writeFromLSB(begin_time, 32);
	            //Lock - 1
	            os.writeFromLSB(forcemsg, 8);//force status
	            //Duration - 2
	            os.writeFromLSB(duration, 16);//duration
	            //Showtimes - 1
	            os.writeFromLSB(frequency, 8);
	            //Show Frequecy = 2
	            os.writeFromLSB(0x00, 16);//frequency default value 0
	            //Priority - 1
	            os.writeFromLSB(0x00, 8);
	            //Sytle - 1
	            os.writeFromLSB(0x01, 8);
	            //Sytle Value - 1
	            os.writeFromLSB(0x0F, 8);
	            //Fontsize - 1
	            os.writeFromLSB(0x0F, 8);
	            //Font Color - 4
	            os.writeFromLSB(0x00000000, 32);
	            //Background Color - 4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            //Reserved - 4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            //Content Length - 2
	            os.writeFromLSB(Content.length(), 16);
	            //Content
	            os.write(Content.getBytes());
	        }
	        return os.toByteArray();
	    }

	    public void COMMAND_39(int xml_type) throws IOException {
	        BitOutputStream os = new BitOutputStream(15 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x27, 8);
	        //command length=2
	        os.writeFromLSB(0x09, 16);
	        //xml type=1
	        os.writeFromLSB(xml_type, 8);
	        //reserved1=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //reserved2=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        sendCommand(os.toByteArray());
	    }

	    //ADD/DELETE SMART CARD TO BLOCKLIST
	    public String COMMAND_44(int card_id, int cmd_type) throws IOException {
//	         System.out.println("rcommand44");
	        String res = "";
	        BitOutputStream os = new BitOutputStream(19 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x2C, 8);
	        //command length=2
	        os.writeFromLSB(0x0D, 16);
	        //smart card id=32
	        os.write(card_id);
	        //default value 6 bits as 1
	        os.writeFromLSB(0x111111, 6);
	        //0 for adding card to block list=2 bits
	        //2 for deleting card from blocklist=2 bits
	        os.writeFromLSB(cmd_type, 2);
	        //reserved1=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //reserved2=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        res = sendCommand(os.toByteArray());
//	        System.out.println("res:"+res);
	        return res;
	    }

	    //  ADD/DELETE STB CARD TO BLOCKLIST
	    public String COMMAND_46(int stb_id, int cmd_type, int paired_card_cnt, int card_id, String expired_time) throws ParseException, IOException {
	        String res = "";

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, +1);
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	        System.out.println("date:" + end_time);

	        BitOutputStream os = new BitOutputStream(34 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x2E, 8);
	        //command length
	        os.writeFromLSB(28, 16);
	        //stb id=4
	        os.write(stb_id);
	        //command type active or not=1
	        os.writeFromLSB(0x111111, 6);
	        os.writeFromLSB(cmd_type, 2);
	        //send now=1
	        os.writeFromLSB(0x01, 8);
	        //pair type=1 default 0
	        os.writeFromLSB(0x00, 8);
	        //expired time=32
	        os.writeFromLSB(end_time, 32);
	        //card count=1
	        os.writeFromLSB(paired_card_cnt, 8);

	        //smart card id=4
	        os.writeFromLSB(card_id, 32);
	        //smartcard reserved=2
	        os.writeFromLSB(0xFFFF, 16);

	        //stb card reserved=2
	        os.writeFromLSB(0xFFFF, 16);
	        //reserved1=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //reserved2=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        res = sendCommand(os.toByteArray());
	        return res;
	    }

	    public String sendCommand(byte[] command) throws IOException {
//	        CommonClass c = new CommonClass();
	        ProductTypeService pt=new ProductTypeService();
	        Master m = c.getmaster(pt.gocastype); // set gocas type=2
	        System.out.println("ip:" + m.getServerIp() + "port:" + m.getServerPort());
	        String ip = m.getServerIp();
//	        String ip = "192.168.1.29";
	        int port = Integer.parseInt(m.getServerPort());
	        byte[] input;

	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();
	        InputStream in = client_socket.getInputStream();
	        input = command;
	        os.write(input);
	        //os.flush();
	        Calendar cal = Calendar.getInstance();
	        Date result = cal.getTime();
	        System.out.println("Message Sended:" + result);
	        System.out.println("Message Sended");
	        //Thread.sleep(1000);
	        //os.write(input);
	        //os.flush();

	        for (byte f1 : input) {
	            String send_comm = String.format("%02X", f1);
	            System.out.print(send_comm);
	        }

	        int count;
	        byte[] buffer = new byte[10];
	        // or 4096, or more
	        in.read(buffer);
	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        System.out.println("Responce Received:" + result1);
	        System.out.println("Responce received:");
	        List<String> arr = new ArrayList<String>();
	        for (byte f : buffer) {
	            String by = String.format("%02X", f);
	            arr.add(by);
	            System.out.println(by);
	        }

	        String full_responce = "";
	        for (String s1 : arr) {
	            full_responce += s1;
	        }

	        List<String> responce_arr = arr.subList(6, 10);

	        String responce = "";
	        for (String s : responce_arr) {
	            responce += s;
	            //System.out.print(s);
	        }

//	        System.out.println("responce:" + full_responce);
	        String res = responce_command(responce);
	        System.out.println("responce:" + res);
	        return res + full_responce;
	    }

	    public String responce_command(String res_code) {
	        String responce_byte = res_code;

	        switch (responce_byte) {

	            case "C0000001":
	                return "Error Version";
	            case "C0000002":
	                return "OSD Content Length Error";
	            case "C0000003":
	                return "Unsupported Command Type";
	            case "C0000004":
	                return "Data Length Error";
	            case "C0000005":
	                return "Length of Email Sender Name Error";
	            case "C0000006":
	                return "Email Content Length Error";
	            case "C0000007":
	                return "Condition Length Error";
	            case "C0000008":
	                return "Master Card ID Error";
	            case "C0000009":
	                return "Expired Time Error";
	            case "C000000A":
	                return "Not Enough Buffer Zone";
	            case "C000000B":
	                return "Entitlement Descriptor Length Error";
	            case "C000000C":
	                return "Refer Error C0000002";
	            case "C000000D":
	                return "Wrong STB/Card Pairing Type";
	            case "C000000E":
	                return "The card is Blocklisted Together with STB";
	            case "C000000F":
	                return "STB is BlockListed";
	            case "C0000010":
	                return "Product ID does not Existed or Registered";
	            case "C0000011":
	                return "Card ID does not Existed or Registered";
	            case "C0000012":
	                return "Unsupported XML Type";
	            case "C0000013":
	                return "Unsupported Log Type";
	            case "C0000014":
	                return "Product ID Error";
	            case "C0000015":
	                return "Time Conflict in AC Information";
	            case "C0000016":
	                return "Card has been Registered in CAS Already";
	            case "C0000017":
	                return "Product ID cannot be greater than 1024";
	            case "C0000018":
	                return "Program does not exist";
	            case "C0000019":
	                return "Product does not exist";
	            case "C000001A":
	                return "Program ID has Already Existed";
	            case "C000001B":
	                return "Product ID has Already Existed";
	            case "C000001C":
	                return "Program ID with the Product does nit exist";
	            case "C000001D":
	                return "Card is Blocklisted";
	            case "C000001F":
	                return "Card is not in Whilelist";
	            case "0xFFFFFFFF":
	                return "CAS internal error";

	            default:
	                return "Success";
	        }
	    }

	  
	    //FINGER PRINT
	    public byte[] COMMAND_FING_60(int is_control, int channel_cnt, List<Integer> channel_list, int position_type, int position_x, int position_y, int show_style, String sdate, String edate, int fontsize, String bgcolor, String fcolor, int duration, int repeatfor) throws ParseException {

	        int font_color = Integer.parseInt(fcolor, 16);
	        int background_color = Integer.parseInt(bgcolor, 16);
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(sdate);
	        int begin_time = (int) ((d1.getTime() - 3600 * (2500)) / 1000);

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, +7);
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	        Date d = df.parse(edate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	        System.out.println("date:" + end_time);
	        BitOutputStream os;

	        System.out.println("active:" + is_control);
	        if (is_control == 0x00) {
	            os = new BitOutputStream(13 * 8);
	            System.out.println("deactive");
	        } else {
	            os = new BitOutputStream((51 + (2 * channel_list.size())) * 8);
	            System.out.println("active");
	        }

	        //command_type
	        os.writeFromLSB(0x3C, 8);
	        //end_time
	        os.writeFromLSB(end_time, 32);
	        //FP_ID - 4
	        os.writeFromLSB(0x01000001, 32);
	        //Reserved - 4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //IsControl - 1

	        os.writeFromLSB(is_control, 8);
	        //StartTime - 4
	        if (is_control == 0x01) {
	            System.out.println("control:" + is_control);
	            os.writeFromLSB(begin_time, 32);
	            //Lock - 1
	            os.writeFromLSB(0x00, 8);
	            //Duration - 2
	            os.writeFromLSB(duration, 16);
	            //Interval -2
	            os.writeFromLSB(0x0A, 16);
	            //Showtimes - 2
	            os.writeFromLSB(repeatfor, 16);
	            //Fontsize - 1
	            os.writeFromLSB(fontsize, 8);
	            //Font Color - 4
	            os.writeFromLSB(font_color, 32);
	            //Background Color - 4
	            os.writeFromLSB(background_color, 32);
	            //position_type=8 00-fixed 01-customer defined 02-random
	            os.writeFromLSB(position_type, 8);

	            if (position_type == 01) {
	                //position_x
	                os.writeFromLSB(position_x, 16);
	                //position_y
	                os.writeFromLSB(position_y, 16);
	            } else {
	                //position_x
	                os.writeFromLSB(0x00, 16);
	                //position_y
	                os.writeFromLSB(0x00, 16);
	            }

	            //channel_count
	            os.writeFromLSB(channel_cnt, 8);
	            //channel_id
	            for (int j : channel_list) {
	                os.writeFromLSB(j, 16);
	            }

	            //Show Frequecy = 1
	            os.writeFromLSB(0x0F, 8);
	            //descriptor length
	            os.writeFromLSB(0x06, 16);
	            //descriptor_tag
	            os.writeFromLSB(0x10, 8);
	            //descriptor_length
	            os.writeFromLSB(0x04, 8);
	            //show style
	            os.writeFromLSB(show_style, 2);
	            os.writeFromLSB(0, 6);
	            //reserved
	            os.writeFromLSB(0xFFFFFFFF, 8);
	            //content_len
	            os.writeFromLSB(0x03, 8);
	            //content
	            os.writeFromLSB(0x0A0B0C, 24);
	        }

	        return os.toByteArray();
	    }

	    //PVR
	    public String COMMAND_38(int stb_id, int service_id, String expirydate) throws ParseException, IOException {
//	        System.out.print("boxid:"+stb_id);
	        String res = "";
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, +1);
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	        Date d = df.parse(expirydate);
	        int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
//	        System.out.println("date:" + end_time);

//	        Calendar cal2 = Calendar.getInstance();
//	        cal2.add(Calendar.HOUR, +7);
//	        Date result2 = cal2.getTime();
//	        System.out.println("date:" + result2);
//	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
//	        Date d2 = df2.parse(reportDate1);
//	        int entitle = (int) ((d2.getTime() - 3600 * (2500)) / 1000);
//	       
	        long difference = d.getTime() - d1.getTime();
	        long daysBetween = (difference / (1000 * 60 * 60 * 24));
	        int entitle = (int) daysBetween;
//	        System.out.print("entitle:"+entitle);

	        BitOutputStream os = new BitOutputStream(32 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x26, 8);
	        //data length=2
	        os.writeFromLSB(0x1A, 16);
	        //stb-id=4
	        os.write(stb_id);
	        //pvr file write time=4
	        os.writeFromLSB(begin_time, 32);
	        //service id=2
	        os.writeFromLSB(service_id, 16);
	        //entitle_days=4
	        os.writeFromLSB(entitle, 32);
	        //expired time=4
	        os.writeFromLSB(end_time, 32);
	        //reserved1=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //reserved2=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        res = sendCommand(os.toByteArray());
	        return res;
	    }

	    public String Package_remove(int card_id, int product_no, String end_time) throws ParseException, IOException {
	        String responce = "";
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -3);
	        cal1.add(Calendar.MINUTE, -27);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(end_time);
	        int begin_time = (int) (d1.getTime() / 1000);
	        Calendar cal = Calendar.getInstance();
	        Date result = cal.getTime();
	        System.out.println("date:" + result);
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	        Date d = df.parse(end_time);
	        int end_time1 = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	        System.out.println("date:" + end_time1);
	        BitOutputStream os = new BitOutputStream(25 * 8);
	        os.writeFromLSB(0x01, 16); //session=2
	        os.writeFromLSB(0x02, 8); //cas version=1
	        os.writeFromLSB(0x01, 8); //command type=1 
	        os.writeFromLSB(0x13, 16); //command length=2 
	        os.writeFromLSB(card_id, 32); //card id=4 
	        os.writeFromLSB(1, 8); //quick send flag=1 
	        os.writeFromLSB(1, 8); //product amount=1
	        os.writeFromLSB(1, 8); //send or not=1 
	        os.writeFromLSB(1, 8); //tapping control=1 
	        os.writeFromLSB(product_no, 16); //product number=1 
	        os.writeFromLSB(begin_time, 32); //product begin time=4 
	        os.writeFromLSB(end_time1, 32); //product end time=32 
	        os.writeFromLSB(0, 8);//description length=1 
	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    public String COMMAND_1_DEACTIVE(int card_id, List<SmartcardPackage> product_list) throws ParseException, IOException {

	        String res = "";
	        try {
	            System.out.println("smartcard for gocas:" + card_id);
	            BitOutputStream os = new BitOutputStream((12 + (13 * product_list.size())) * 8);
	            //session =2
	            os.writeFromLSB(0x01, 16);
	            //cas version =1
	            os.writeFromLSB(0x02, 8);
	            //command type=1
	            os.writeFromLSB(0x01, 8);
	            //command length=2
	            os.writeFromLSB(6 + (13 * product_list.size()), 16);
	            //smart card id=4
	            os.write(card_id);
	            //send now flag=1
	            os.writeFromLSB(0x01, 8);
	            //product amount=1
	            os.writeFromLSB(product_list.size(), 8);
	            //product list service id=13
	            for (SmartcardPackage i : product_list) {
	                //send or not=1
	                os.writeFromLSB(0x01, 8);
	                //taping ctrl=1 01 fixed(business scope)
	                os.writeFromLSB(0x01, 8);
	                //product number-service id=2
	                os.writeFromLSB(i.getCasproductid(), 16);
	                System.out.println("product id:" + i);

	                Calendar cal = Calendar.getInstance();
	                cal.add(Calendar.YEAR, +1);
//	                Date result = cal.getTime();
	                System.out.println("expiry_date:" + i.getExpirydate());
	                DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	                Date d = df.parse(i.getExpirydate());

	                int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	                System.out.println("date:" + end_time);

	                //begin time=4
	                os.writeFromLSB(end_time, 32);
	                //end time=4
	                os.writeFromLSB(end_time, 32);
	                //description=1
	                os.writeFromLSB(0x00, 8); //description  
	            }
	            res = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println(" GOCAS exception 10:" + e.getMessage());
	        }
	        return res;

	    }

	    public String COMMAND_1_DEACTIVE_PRODUCTS(int card_id, List<PackageInformation> pack_info, String expiry_date) throws ParseException, IOException {

	        String res = "";
	        try {
	            System.out.println("smartcard for gocas:" + card_id);
	            BitOutputStream os = new BitOutputStream((12 + (13 * pack_info.size())) * 8);
	            //session =2
	            os.writeFromLSB(0x01, 16);
	            //cas version =1
	            os.writeFromLSB(0x02, 8);
	            //command type=1
	            os.writeFromLSB(0x01, 8);
	            //command length=2
	            os.writeFromLSB(6 + (13 * pack_info.size()), 16);
	            //smart card id=4
	            os.write(card_id);
	            //send now flag=1
	            os.writeFromLSB(0x01, 8);
	            //product amount=1
	            os.writeFromLSB(pack_info.size(), 8);
	            //product list service id=13
//	            for (smartcard_package i : product_list) {
	            for (PackageInformation i : pack_info) {//Modified by Gopi
	                //send or not=1
	                os.writeFromLSB(0x01, 8);
	                //taping ctrl=1 01 fixed(business scope)
	                os.writeFromLSB(0x01, 8);
	                //product number-service id=2
	                os.writeFromLSB(i.getCasproductid(), 16);
	                System.out.println("product id:" + i);

	                Calendar cal = Calendar.getInstance();
	                cal.add(Calendar.YEAR, +1);

	                System.out.println("expiry_date:" + expiry_date);
	                DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	                Date d = df.parse(expiry_date);

	                int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	                System.out.println("date:" + end_time);

	                //begin time=4
	                os.writeFromLSB(end_time, 32);
	                //end time=4
	                os.writeFromLSB(end_time, 32);
	                //description=1
	                os.writeFromLSB(0x00, 8); //description  
	            }
	            res = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println(" GOCAS exception 10:" + e.getMessage());
	        }
	        return res;

	    }

	    public String COMMAND_1_SINGLE_CANCEL(int card_id, int product_id, String expiry_date) throws ParseException, IOException {

	        String res = "";
	        try {
	            System.out.println("smartcard for gocas:" + card_id);
	            BitOutputStream os = new BitOutputStream((12 + 13) * 8);
	            //session =2
	            os.writeFromLSB(0x01, 16);
	            //cas version =1
	            os.writeFromLSB(0x02, 8);
	            //command type=1
	            os.writeFromLSB(0x01, 8);
	            //command length=2
	            os.writeFromLSB((6 + 13), 16);
	            //smart card id=4
	            os.write(card_id);
	            //send now flag=1
	            os.writeFromLSB(0x01, 8);
	            //product amount=1
	            os.writeFromLSB(1, 8);
	            //product list service id=13

	            //send or not=1
	            os.writeFromLSB(0x01, 8);
	            //taping ctrl=1 01 fixed(business scope)
	            os.writeFromLSB(0x01, 8);
	            //product number-service id=2
	            os.writeFromLSB(product_id, 16);
	            System.out.println("product id:" + product_id);

	            Calendar cal = Calendar.getInstance();
	            cal.add(Calendar.YEAR, +1);
	            Date result = cal.getTime();
	            System.out.println("expiry_date:" + expiry_date);
	            DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	            Date d = df.parse(expiry_date);

	            int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	            System.out.println("date:" + end_time);

	            //begin time=4
	            os.writeFromLSB(end_time, 32);
	            //end time=4
	            os.writeFromLSB(end_time, 32);
	            //description=1
	            os.writeFromLSB(0x00, 8); //description  

	            res = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println(" GOCAS exception 10:" + e.getMessage());
	        }
	        return res;

	    }

	    public String COMMAND_1_RESUME(int card_id, List<SmartcardPackage> product_list) throws ParseException, IOException {

	        String res = "";
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -3);
	        cal1.add(Calendar.MINUTE, -27);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);
	        try {
	            System.out.println("smartcard for gocas:" + card_id);
	            BitOutputStream os = new BitOutputStream((12 + (13 * product_list.size())) * 8);
	            //session =2
	            os.writeFromLSB(0x01, 16);
	            //cas version =1
	            os.writeFromLSB(0x02, 8);
	            //command type=1
	            os.writeFromLSB(0x01, 8);
	            //command length=2
	            os.writeFromLSB(6 + (13 * product_list.size()), 16);
	            //smart card id=4
	            os.write(card_id);
	            //send now flag=1
	            os.writeFromLSB(0x01, 8);
	            //product amount=1
	            os.writeFromLSB(product_list.size(), 8);
	            //product list service id=13
	            for (SmartcardPackage i : product_list) {
	                //send or not=1
	                os.writeFromLSB(0x01, 8);
	                //taping ctrl=1 01 fixed(business scope)
	                os.writeFromLSB(0x01, 8);
	                //product number-service id=2
	                os.writeFromLSB(i.getCasproductid(), 16);
	                System.out.println("product id:" + i);

	                Calendar cal = Calendar.getInstance();
	                cal.add(Calendar.YEAR, +1);
	                Date result = cal.getTime();
	                System.out.println("expiry_date:" + i.getExpirydate());
	                DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate = df.format(result);
	                Date d = df.parse(i.getExpirydate());

	                int end_time = (int) ((d.getTime() - 3600 * (2500)) / 1000);
	                System.out.println("date:" + end_time);

	                //begin time=4
	                os.writeFromLSB(begin_time, 32);
	                //end time=4
	                os.writeFromLSB(end_time, 32);
	                //description=1
	                os.writeFromLSB(0x00, 8); //description  
	            }
	            res = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println(" GOCAS exception 10:" + e.getMessage());
	        }
	        return res;

	    }
	    //NORMAL OSD 

	    public String COMMAND_OSD_14(int intend_to, int card_id, int is_control, int duration, int repeat_for, int interval, int font_size, String bgcolor, String font_color, int transparency, String message, int isforce) throws ParseException, IOException {
	        System.out.println(" SEND OSD To CARD After  : " + intend_to + " card : " + card_id + " is_control : " + is_control + " duration : " + duration + " repeat for : " + repeat_for + " interval : " + interval + " fontsize : " + font_size + " bgcolor : " + bgcolor + " fcolor : " + font_color + " trans : " + transparency + " message : " + message + " isforce : " + isforce);
	        //System.out.println(epoch);
	        String res = "";
	        try {
	            byte[] c = COMMAND_OSD_29(message, is_control, card_id, duration, repeat_for, interval, font_size, bgcolor, font_color, transparency, isforce);

	            BitOutputStream os = new BitOutputStream((14 + c.length) * 8);
	            //Session ID
	            os.writeFromLSB(0x01, 16);
	            //(2)//CAS Version
	            os.writeFromLSB(0x02, 8);
	            //(3)//Command Type
	            os.writeFromLSB(0x0E, 8);
	            //(4)//Data Length
	            os.writeFromLSB((8 + c.length), 16);
	            //(6)//Condition Lenght
	            os.writeFromLSB(0x06, 16);
	            //(8)//Contion Type - ID
	            if (intend_to == 2) {
	                os.writeFromLSB(0x23, 8);
	            } else {
	                os.writeFromLSB(0x24, 8);
	            }
	            //(9)//Relational Operator - ==
	            os.writeFromLSB(0x17, 8);
	            //(10)//Card Id
	            if (intend_to == 1) {
//	                os.write(0xFFFFFFFF);
	                os.writeFromLSB(0xffffffff, 32);
//	                os.writeFromLSB(0xffffff, 32);
	            } else {
	                os.writeFromLSB(card_id, 32);
	            }

	            //(15)//Content
	            os.write(c);

	            os.toByteArray();

	            res = sendCommand(os.toByteArray());

	        } catch (Exception e) {
	            res = e.getMessage();
	            System.out.println("generate stream exception:" + e.getMessage());
	        }
	        return res;
	    }

	    //OSD
	    public byte[] COMMAND_OSD_29(String Content, int is_control, int card_id, int duration, int repeat_for, int interval, int font_size, String bg_color, String font_color, int transparency, int isforce) throws ParseException {

	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);
	        String b_rgb[] = bg_color.split(",");
	        String t_rgb[] = font_color.split(",");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, -2);
	        cal.add(Calendar.MINUTE, -30);
	        cal.add(Calendar.SECOND, duration);

	        Date result = cal.getTime();
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        System.out.println("date end:" + d);
	        int end_time = (int) (d.getTime() / 1000);
	        BitOutputStream os;

	        if (is_control == 0) {
	            os = new BitOutputStream(14 * 8);
	        } else {
	            os = new BitOutputStream((42 + Content.length()) * 8);
	        }

	        //(1)//Lenght Command
	        os.writeFromLSB(0x1D, 8);
	        //4 Bytes//ExpriedTime: Command expired time, which means CAS will stop sending this command after this point in time.
	        os.writeFromLSB(end_time, 32);
	        System.out.println("end time:" + end_time);
	        //OSD_ID - 4
	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(card_id, 24);
	        //Reserved - 4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //IsControl - 1
	        os.writeFromLSB(is_control, 8);
	        //StartTime - 4
	        if (is_control == 1) {
	            os.writeFromLSB(begin_time, 32);
	            //Lock - 1
	            os.writeFromLSB(isforce, 8);
	            //Duration - 2
//	            os.writeFromLSB(duration, 16);
	            os.writeFromLSB(0, 16);
	            //Showtimes - 1
	            os.writeFromLSB(0, 8);
//	            os.writeFromLSB(0, 8);
	            //Show Frequecy = 2
//	            os.writeFromLSB(interval, 16);
	            os.writeFromLSB(0, 16);
	            //Priority - 1
	            os.writeFromLSB(0x00, 8);
	            //Sytle - 1
	            os.writeFromLSB(1, 8);
	            //Sytle Value - 1
	            os.writeFromLSB(30, 8);
	            //Fontsize - 1
	            os.writeFromLSB(font_size, 8);
	            //Font Color - 4
	            for (String fc : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(fc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //Background Color - 4
	            for (String bc : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(bc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //Reserved - 4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            //Content Length - 2
	            os.writeFromLSB(Content.length(), 16);
	            //Content
	            os.write(Content.getBytes());
	        }
	        return os.toByteArray();
	    }

	//SCROLLING
	    public String COMMAND_OSD_14SCROLL(int intend_to, int card_id, int is_control, int duration, int repeat_for, int interval, int font_size, String bgcolor, String font_color, int transparency, String message, int isforce, int position) throws ParseException, IOException {
	        //System.out.println(epoch);
	        byte[] c = COMMAND_OSD_29SCROLL(message, is_control, card_id, duration, repeat_for, interval, font_size, bgcolor, font_color, transparency, isforce, position);

	        BitOutputStream os = new BitOutputStream((14 + c.length) * 8);
	        //Session ID
	        os.writeFromLSB(0x01, 16);
	        //(2)//CAS Version
	        os.writeFromLSB(0x02, 8);
	        //(3)//Command Type
	        os.writeFromLSB(0x0E, 8);
	        //(4)//Data Length
	        os.writeFromLSB((8 + c.length), 16);
	        //(6)//Condition Lenght
	        os.writeFromLSB(0x06, 16);
	        //(8)//Contion Type - ID
	        if (intend_to == 2) {
	            os.writeFromLSB(0x23, 8);
	        } else {
	            os.writeFromLSB(0x24, 8);
	        }
	        //(9)//Relational Operator - ==
	        os.writeFromLSB(0x17, 8);
	        //(10)//Card Id
	        if (intend_to == 1) {
//	            os.write(0xFFFFFFFF);
	            os.writeFromLSB(0xffffffff, 32);
//	            os.writeFromLSB(0xffffff, 32);
	        } else {
	            os.writeFromLSB(card_id, 32);
	        }

	        //(15)//Content
	        os.write(c);

	        os.toByteArray();

	        String responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //OSD
	    public byte[] COMMAND_OSD_29SCROLL(String Content, int is_control, int card_id, int duration, int repeat_for, int interval, int font_size, String bg_color, String font_color, int transparency, int isforce, int position) throws ParseException {

	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);

	        String b_rgb[] = bg_color.split(",");
	        String t_rgb[] = font_color.split(",");

	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, -2);
	        cal.add(Calendar.MINUTE, -30);
	        cal.add(Calendar.SECOND, duration);
	        Date result = cal.getTime();
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        System.out.println("date end:" + d);
	        int end_time = (int) (d.getTime() / 1000);
	        BitOutputStream os;

	        if (is_control == 0) {
	            os = new BitOutputStream(14 * 8);
	        } else {
	            os = new BitOutputStream((42 + Content.length()) * 8);
	        }

	        //(1)//Lenght Command
	        os.writeFromLSB(0x1D, 8);
	        //4 Bytes//ExpriedTime: Command expired time, which means CAS will stop sending this command after this point in time.
	        os.writeFromLSB(end_time, 32);
	        System.out.println("end time:" + end_time);
	        //OSD_ID - 4
	        os.writeFromLSB(0x01, 8);
	        os.writeFromLSB(card_id, 24);
	        //Reserved - 4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //IsControl - 1
	        os.writeFromLSB(is_control, 8);
	        //StartTime - 4
	        if (is_control == 1) {
	            os.writeFromLSB(begin_time, 32);
	            //Lock - 1
	            os.writeFromLSB(isforce, 8);
	            //Duration - 2
//	            os.writeFromLSB(duration, 16);
	            os.writeFromLSB(0, 16);
	            //Showtimes - 1
	            os.writeFromLSB(0, 8);
	            //Show Frequecy = 2
//	            os.writeFromLSB(interval, 16);
	            os.writeFromLSB(0, 16);
	            //Priority - 1
	            os.writeFromLSB(0x00, 8);
	            //Sytle - 1
	            os.writeFromLSB(0, 8);
	            //Sytle Value - 1
	            os.writeFromLSB(position, 8);
	            //Fontsize - 1
	            os.writeFromLSB(font_size, 8);
	            //Font Color - 4
	            for (String fc : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(fc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //Background Color - 4
	            for (String bc : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(bc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //Reserved - 4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            //Content Length - 2
	            os.writeFromLSB(Content.length(), 16);
	            //Content
	            os.write(Content.getBytes());
	        }
	        return os.toByteArray();
	    }

	    public String COMMAND_MAIL_13(int intend_to, int card_id, String date_email, String title, String content) {
	        String res = "";
	        try {
	            byte[] c = COMMAND_13(card_id, date_email, title, content);
	            BitOutputStream os = new BitOutputStream((14 + c.length) * 8);
	//Session ID
	            os.writeFromLSB(0x01, 16);
	//(2)//CAS Version
	            os.writeFromLSB(0x02, 8);
	//(3)//Command Type
	            os.writeFromLSB(0x0E, 8);
	//(4)//Data Length
	            os.writeFromLSB((8 + c.length), 16);
	//(6)//Condition Lenght
	            os.writeFromLSB(0x06, 16);
	//(8)//Contion Type - ID
	            if (intend_to == 2) {
	                os.writeFromLSB(0x23, 8);
	            } else {
	                os.writeFromLSB(0x24, 8);
	            }
	//(9)//Relational Operator - ==
	            os.writeFromLSB(0x17, 8);
	//(10)//Card Id
	            if (intend_to == 1) {
	                os.writeFromLSB(0xffffffff, 32);
	            } else {
	                os.writeFromLSB(card_id, 32);
	            }
	//(15)//Content
	            os.write(c);

	            os.toByteArray();

	            res = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return res;
	    }

	    //SEND EMAIL
	    public byte[] COMMAND_13(int card_id, String date_email, String title, String content) throws IOException {

	        int write_time = (int) (new Date().getTime() / 1000);

	        BitOutputStream os = new BitOutputStream((14 + title.length() + content.length()) * 8);
	//command type=1
	        os.writeFromLSB(0x0D, 8);
	//command length=2
	        os.writeFromLSB(11 + title.length() + content.length(), 16);
	//card id=4
	        System.out.println("main:" + card_id);
	        os.write(card_id);
	//write time=4
	        os.writeFromLSB(write_time, 32);
	//title length=1
	        os.writeFromLSB(title.length(), 8);
	//title
	        System.out.println("title:" + title);
	        os.write(title.getBytes());
	//content length=2
	        os.writeFromLSB(content.length(), 16);
	//content
	        System.out.println("content:" + content);
	        os.write(content.getBytes());
	// sendCommand(os.toByteArray());
	        return os.toByteArray();
	    }
	//
	
	//FINGERPRINT
	    //CONDITIONAL COMMAND FOR FINGERPRINT
	    public String COMMAND_FING_14(int intend_to, int intend_id, int is_control, int channel_cnt, List<Integer> channel_list, int position_type, int position_x, int position_y, int show_style, int overt, int duration, int repeat_for, int time_interval, int font_size, String font_color, String bg_color, int transparency) throws ParseException, IOException {

	        System.out.println("gsssssssssss");
	        String responce = "";
	        try {
	            System.out.println("GOCAS After : " + "intend_to : " + intend_to + "intend_id : " + intend_id + " Is_Control : " + is_control + " channel_cnt : " + channel_cnt + " channel size : " + channel_list + " position type : " + position_type + " x : " + position_x + " y : " + position_y + " showstyle : " + show_style + " overt : " + overt + " duration : " + duration + " repeat_for : " + repeat_for + " time interval : " + time_interval + " fsize : " + font_size + " font color : " + font_color + " trans : " + transparency + " bg color : " + bg_color);

	            switch (position_type) {
	                case 1:
	                    position_type = 0;
	                    break;
	                case 2:
	                    position_type = 2;
	                    break;
	                default:
	                    position_type = 1;
	                    break;
	            }

	            System.out.println("position type:" + position_type);
	            byte[] c = COMMAND_FING_60(is_control, channel_cnt, channel_list, position_type, position_x, position_y, show_style, overt, duration, repeat_for, time_interval, font_size, font_color, bg_color, transparency);

	            BitOutputStream os = new BitOutputStream((14 + c.length) * 8);
	            //Session ID
	            os.writeFromLSB(0x01, 16);
	            //(2)//CAS Version
	            os.writeFromLSB(0x02, 8);
	            //(3)//Command Type
	            os.writeFromLSB(0x0E, 8);
	            //(4)//Data Length
	            os.writeFromLSB((8 + c.length), 16);
	            //(6)//Condition Lenght
	            os.writeFromLSB(0x06, 16);
	            //(8)//Contion Type - ID
	            if (intend_to == 2) {
	                os.writeFromLSB(0x23, 8);
	            } else {
	                os.writeFromLSB(0x24, 8);
	            }
	            //(9)//Relational Operator - ==
	            os.writeFromLSB(0x17, 8);
	            //(10)//Card Id
	            if (intend_to == 1) {
	                os.write(0xFFFFFFFF);
	            } else {
	                os.write(intend_id);
	            }
	            //(15)//Content
	            os.write(c);

	            responce = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            responce = e.getMessage();
	            System.out.println("COMMAND_FING_14 :" + e.getMessage());
	        }
	        return responce;
	    }

	    //FINGER PRINT
	    public byte[] COMMAND_FING_60(int is_control, int channel_cnt, List<Integer> channel_list, int position_type, int position_x, int position_y, int show_style, int overt, int duration, int repeat_for, int time_interval, int font_size, String font_color, String bg_color, int transparency) throws ParseException {
	        System.out.println("\n COMMAND_FING_60::::");
	        Calendar cal1 = Calendar.getInstance();
	        cal1.add(Calendar.HOUR, -2);
	        cal1.add(Calendar.MINUTE, -30);
	        Date result1 = cal1.getTime();
	        System.out.println("date:" + result1);
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        int begin_time = (int) (d1.getTime() / 1000);

	        String b_rgb[] = bg_color.split(",");
	        String t_rgb[] = font_color.split(",");


	        Calendar cal = Calendar.getInstance();
	        cal.add(Calendar.HOUR, -2);
	        cal.add(Calendar.MINUTE, -30);
	        cal.add(Calendar.SECOND, duration);
	        Date result = cal.getTime();
	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate = df.format(result);
	        Date d = df.parse(reportDate);
	        System.out.println("date end:" + d);
	        int end_time = (int) (d.getTime() / 1000);
	        System.out.println("date:" + end_time);
	        BitOutputStream os;

	        System.out.println("active:" + is_control);
	        if (is_control == 0x00) {
	            os = new BitOutputStream(13 * 8);
	            System.out.println("deactive");
	        } else {
	            os = new BitOutputStream((51 + (2 * channel_list.size())) * 8);
	            System.out.println("active");
	        }

	        //command_type
	        os.writeFromLSB(0x3C, 8);
	        //end_time
	        os.writeFromLSB(end_time, 32);
	        //FP_ID - 4
	        os.writeFromLSB(0x01000001, 32);
	        //Reserved - 4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        //IsControl - 1

	        os.writeFromLSB(is_control, 8);
	        //StartTime - 4
	        if (is_control == 0x01) {
	            System.out.println("control:" + is_control);
	            os.writeFromLSB(begin_time, 32);
	            //Lock - 1
	            os.writeFromLSB(0x00, 8);
	            //Duration - 2
//	            os.writeFromLSB(duration, 16);
	            os.writeFromLSB(0, 16);
	            //Interval -2
	            os.writeFromLSB(0, 16);
	            //Showtimes - 2
	            os.writeFromLSB(0, 16);
	            //Fontsize - 1
	            os.writeFromLSB(font_size, 8);
	            for (String fc : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(fc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //Background Color - 4
	            for (String bc : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(bc), 8);
	            }
	            os.writeFromLSB(transparency, 8);
	            //position_type=8 00-fixed 01-customer defined 02-random
	            os.writeFromLSB(position_type, 8);

	            if (position_type == 01) {
	                //position_x
	                os.writeFromLSB(position_x, 16);
	                //position_y
	                os.writeFromLSB(position_y, 16);
	            } else {
	                //position_x
	                os.writeFromLSB(0x00, 16);
	                //position_y
	                os.writeFromLSB(0x00, 16);
	            }

	            //channel_count
	            os.writeFromLSB(channel_cnt, 8);
	            //channel_id
	            if (channel_cnt > 0) {
	                for (int j : channel_list) {
	                    os.writeFromLSB(j, 16);
	                }
	            }
	            //Show Frequecy = 1 //repeat for
	            //os.writeFromLSB(0x0F, 8);
	            os.writeFromLSB(0, 8);
	            //descriptor length
	            os.writeFromLSB(0x06, 16);
	            //descriptor_tag
	            os.writeFromLSB(0x10, 8);
	            //descriptor_length
	            os.writeFromLSB(0x04, 8);
	            //show style
	            os.writeFromLSB(overt, 2);
	            os.writeFromLSB(show_style, 6);
	            //reserved
	            os.writeFromLSB(0xFFFFFFFF, 8);
	            //content_len
	            os.writeFromLSB(0x03, 8);
	            //content
	            os.writeFromLSB(0x0A0B0C, 24);
	        }

	        return os.toByteArray();
	    }

	    public String COMMAND_10(int card_id, String operator_name, int areacode) throws IOException {
	        String result = "";

	        BitOutputStream os = new BitOutputStream(51 * 8);
	        //session=2
	        os.writeFromLSB(0x01, 16);
	        //cas version=1
	        os.writeFromLSB(0x02, 8);
	        //command type=1
	        os.writeFromLSB(0x0A, 8);
	        //command length=2
	        os.writeFromLSB(45, 16);
	        //smart card id=2
	        os.write(card_id);
	        //send or not=1
	        os.writeFromLSB(0x01, 8);
	        //master card id default value 0x00=4
	        os.writeFromLSB(0x00, 32);
	        //standard flag=1 default value 0x01=4
	        os.writeFromLSB(0x01, 8);
	        //decrypt CW time default 0x00000000=4
	        os.writeFromLSB(0x00000000, 32);
	        //interval time default 0x00000000=4
	        os.writeFromLSB(0x00000000, 32);
	        //running area no of operators=2
	        os.writeFromLSB(0x01, 16);
	        //vip class=1
	        os.writeFromLSB(0x00, 8);
	        //user area code=4
	        os.writeFromLSB(areacode, 32);
	        //operator name=20
	        int extra = 20 - operator_name.length();
	        os.write(operator_name.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //operator other information=20
	        for (int i = 0; i < 20; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        result = sendCommand(os.toByteArray());
	        return result;
	    }

	}

	
	

