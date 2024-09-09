package com.ridsys.rsms.RCAS;



import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.OtaLog;
import com.ridsys.rsms.models.SubscriberPvrInfo;

import io.jsonwebtoken.io.IOException;
@Component
public class GenerateStream {
@Autowired
CommonClass c ;
	    int mso_id = 1;

	    int[] bgvalue = new int[4];
	    int[] pos = new int[4];
	    int[] fsize = new int[4];

	    String tepval[];
	    int loop;
	    int font_size;
	    int FP_duration;
	    String sfptype;
	    int otype;
	    int ctype;
	    int x_posi, y_posi, f_height, f_width;//for fingerprint

//	    CommonClass c = new CommonClass();

	    //smartcard allocation used in sms
	    public String smartcardAllocation(int castype, String smartcard, String box_id, int operator_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        System.out.println("smartcard alloc");
	        BitOutputStream os = new BitOutputStream((43 + (mso_userid.length()) + (mso_pass.length())) * 8);
	      
	        os.writeFromLSB((41 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(19, 8);
	        //smartcard=20
	        os.write(smartcard.getBytes());
	        //stbid=12
	        os.write(box_id.getBytes());
	        //operatorid=1
	        os.writeFromLSB(operator_id, 16);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
//	         String responce ="Success";
	        String responce = sendCommand(os.toByteArray(), castype);  //-----deploy change
	        return responce;
	    }
	    
	     public String pairChipid(int castype,String smartcard, String chipid,String model, String mso_userid, String mso_pass) {
	        System.out.println("smartcard:" + smartcard + "chipid:" + chipid + "mso user id:" + mso_userid + "mso pass" + mso_pass);
	        String result = "";
	        try {

	            BitOutputStream os = new BitOutputStream((27 + (mso_userid.length()) + (mso_pass.length()) + (chipid.length())) * 8);
	//command length=2
	            os.writeFromLSB((25 + (mso_userid.length()) + (mso_pass.length()) + (chipid.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//commnd type=1
	            os.writeFromLSB(62, 8);
	//smart card id=20
	            os.write(smartcard.getBytes());
	//length 
	            os.writeFromLSB(chipid.length(), 16);
	            os.write(chipid.getBytes());
	//model
//	            os.write(model.getBytes());

	            result = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println("exception:" + e.getMessage());
	        }
	        return result;
	    }
	    
	    
	     public String operatorSmartcardAllocationtoImport(int castype, String smartcard, int operator_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        BitOutputStream os = new BitOutputStream((13 + (mso_userid.length()) + (mso_pass.length()) + (smartcard.length()* 20)) * 8);
	        os.writeFromLSB((11 + (mso_userid.length()) + (mso_pass.length()) + (smartcard.length() * 20)), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(36, 8);
	        //operatorid=1
	        os.writeFromLSB(operator_id, 16);
	        //list size=2
	        os.writeFromLSB(smartcard.length(), 16);
	        //smartcard=20
//	        for (int i = 0; i < card_list.size(); i++) {
//	            os.write(card_list.get(i).getBytes());
//	        }

	os.write(smartcard.getBytes());
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    public String smartcardDeallocation(int castype, String smartcard, String box_id, int operator_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        BitOutputStream os = new BitOutputStream((43 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        os.writeFromLSB((41 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(20, 8);
	        //smartcard=20
	        os.write(smartcard.getBytes());
	        //stbid=12
	        os.write(box_id.getBytes());
	        //operatorid=1
	        os.writeFromLSB(operator_id, 16);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    //Insertsmartcard used in sms
	    public String InsertSmartcard(int castype, String smartcard, String box_id, int op_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        BitOutputStream os = new BitOutputStream((43 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        os.writeFromLSB((41 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(21, 8);
	        //smartcard=20
	        os.write(smartcard.getBytes());
	        //stbid=12
	        os.write(box_id.getBytes());
	        //operator_id
	        os.writeFromLSB(op_id, 16);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String responce = sendCommand(os.toByteArray(), castype);
	//String responce = "Success";

	        return responce;
	    }

	    //SMARTCARD DEFECTIVE
	    public String smartcarddefective(int castype, String smartcard, String boxid, String remarks, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {

	        BitOutputStream os = new BitOutputStream((30 + (mso_userid.length()) + (mso_pass.length()) + (boxid.length()) + remarks.length()) * 8);
	        //command length=2
	        os.writeFromLSB((28 + (mso_userid.length()) + (boxid.length()) + (mso_pass.length()) + remarks.length()), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(26, 8);
	        //smartcard=20
	        os.write(smartcard.getBytes());
	        //box id length=1
	        os.writeFromLSB(boxid.length(), 8);
	        //stbid=12
	        os.write(boxid.getBytes());
	        //msoid=1
	        os.writeFromLSB(mso_id, 8);
	        //remarks length=1
	        System.out.println("rmarks:" + remarks.length());
	        os.writeFromLSB(remarks.length(), 8);
	        //remarks

	        os.write(remarks.getBytes());
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    //REPLACE DEFECTIVE SMARTCARD
	    public String replaceDefectiveCard(int castype, String newcard, String new_box, String oldcard, String old_box, int op_id, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {
//	        System.out.println("welcome replace");
	        BitOutputStream os = new BitOutputStream((76 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command length=2
	        os.writeFromLSB((74 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(28, 8);
	        //smartcard=20
	        os.write(newcard.getBytes());
	        //oldbox=12
	        os.write(new_box.getBytes());
	        //new smartcard=20
	        os.write(oldcard.getBytes());
	        //new stbid=12
	        os.write(old_box.getBytes());
	        //operator_id=2
	        os.writeFromLSB(op_id, 16);
	        //msoid=1
	        os.writeFromLSB(mso_id, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        System.out.println("send commande");
	        String responce = sendCommand(os.toByteArray(), castype);
	        System.out.println("response:" + responce);
	        return responce;

	    }

	    //SMARTCARD REPLACEMENT
	    public String smartcardReplace(int castype, String oldcard, String smartcard, String box_id, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {

	        BitOutputStream os = new BitOutputStream((62 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command_length=2
	        os.writeFromLSB((60 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(27, 8);
	        //smartcard=20
	        os.write(oldcard.getBytes());
	        //smartcard=20
	        os.write(smartcard.getBytes());
	        //stbid=12
	        os.write(box_id.getBytes());
	        //msoid=1
	        os.writeFromLSB(mso_id, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    //ACTIVATION OF CARD
	    public String activation(String Intend_id, String Intend_to, String box_id, int is_log, String mso_userid, String mso_pass) throws IOException, ParseException, Exception {
	        String result = "";
	        try {
//	            smartcard smart =Intend_id;
	            String pincode = c.getpin(Intend_id); // intend id smartcard
//	        System.out.println("picode:" + pincode);
	            int lco_id = c.getoperatorid(Intend_id);
	//
//	        System.out.println("lco_id:" + lco_id);
//	        int pin = Integer.parseI
	            int pin = Integer.parseInt(pincode);
	            int force_active = 1;

	            BitOutputStream os = new BitOutputStream((61 + (mso_userid.length()) + (mso_pass.length())) * 8);
	//command length=2
	            os.writeFromLSB((59 + (mso_userid.length()) + (mso_pass.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(51, 8);
	//intend_to=10 
	            int extra = 10 - Intend_to.length();
	            os.write(Intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            } //id=20 
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            os.writeFromLSB(box_id.length(), 8);
	//box id
	            os.write(box_id.getBytes());
	//mso id=1
	            os.writeFromLSB(mso_id, 8);
	//operator id=3
	            os.writeFromLSB(lco_id, 16);
	            os.writeFromLSB(pin, 32);
	//force_active=1
	            os.writeFromLSB(force_active, 8);
	//is_log
	            os.writeFromLSB(is_log, 8);
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), 1);
	        } catch (Exception e) {
	            result += e.getMessage();
	            System.out.println("Exception in Activation API:" + e.getMessage());
	        }

	        return result;
	    }

	    public String activation1(int castype, String Intend_id, String Intend_to, int pack_id, String expiry_date, int is_log, int lco_id, String mso_userid, String mso_pass) throws IOException, ParseException, Exception {
//	        System.out.println("calling activation generate stream" + Intend_id);
	        String pincode = c.getpin(Intend_id); // intend id smartcard
//	        System.out.println("picode:" + pincode);
//	        int lco_id = c.get_smartcard_lco(Intend_id);
//	        System.out.println("lco_id:" + lco_id);
	        int pin = Integer.parseInt(pincode);
	        System.out.println("this is activation1=====");
	        int force_active = 1;
//	        System.out.println("pincode:" + pin);

//	        Date date1 = new Date();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String curr_date = df1.format(date1);
	      Date d1 = df1.parse(expiry_date);
	        int valid_time = (int) (d1.getTime() / 1000);

	        BitOutputStream os = new BitOutputStream((54 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command length=2
	        os.writeFromLSB((52 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(0x01, 8);
	        //intend_to=10
	        int extra = 10 - Intend_to.length();
	        os.write(Intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	//id=20 
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        } //mso id=1
	        os.writeFromLSB(mso_id, 8);
	        //operator id=3
	        os.writeFromLSB(lco_id, 16);
	        os.writeFromLSB(pin, 32);
	        //package_id=1
	        os.writeFromLSB(pack_id, 8);
	        //force_active=1
	        os.writeFromLSB(force_active, 8);
	        //valid date=4
	        os.writeFromLSB(valid_time, 32);
	        os.writeFromLSB(is_log, 8);
	//lco status=1

	        String lco_status = "1";
	        os.write(lco_status.getBytes());
	        //reserved=4

	        os.writeFromLSB(0xFFFFFFFF, 32);
//	        System.out.println("messgae");
	        String result = sendCommand(os.toByteArray(), castype);

	        return result;
	    }

	    //PVR
	    public String SendPVR(int castype, String smartcard, boolean pvrsupport, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        SubscriberPvrInfo p = c.getpvrinfo(smartcard);

	        int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	        int hd = p.isHdsupport() ? 1 : 0;
	        int pvr = 0;
	        if (pvrsupport == true) {
	            pvr = 1;
	        } else {
	            pvr = 0;
	        }
//	        if (hdpvrsupport == true) {
//	            hdpvr = 1;
//	        } else {
//	            hdpvr = 0;
//	        }
//	        if (hdsupport == true) {
//	            hd = 1;
//	        } else {
//	            hd = 0;
//	        }

	        BitOutputStream os = new BitOutputStream((32 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command length=2
	        os.writeFromLSB((30 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(23, 8);
	        //smart card id=20
	        int extra_id = 20 - smartcard.length();
	        os.write(smartcard.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //pvrsupport=1
	        os.writeFromLSB(pvr, 8);
	        //hdpvr support=1
	        os.writeFromLSB(hdpvr, 8);
	        //hd support=1
	        os.writeFromLSB(hd, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String responce = sendCommand(os.toByteArray(), castype);

	        return responce;
	    }
	//BLOCK SMARTCARD

	    public String smartcardBlock(int castype, String Intend_id, String intend_to, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {

	        BitOutputStream os = new BitOutputStream((36 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //commandlength=2
	        os.writeFromLSB((34 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(25, 8);
	        //intend=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //smart card id=20
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //msoid=1
	        os.writeFromLSB(mso_id, 8);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    //CHANGE LCO
	    public String changeLCO(int castype, String cardid, int oper_id, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {

	        BitOutputStream os = new BitOutputStream((32 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //commandlength=2
	        os.writeFromLSB((30 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(24, 8);
	        //smartcard=20
	        int extra_id = 20 - cardid.length();
	        os.write(cardid.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //operator_id=2
	        os.writeFromLSB(oper_id, 16);
	        //mso_id=1
	        os.writeFromLSB(mso_id, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;

	    }

	    //PACKAGE ADD
	    public String packageAdd(int castype, String Intend_id, String intend_to, int package_id, String expiry_date, String mso_userid, String mso_pass) throws Exception {
	        System.out.println("expirydate gs:" + expiry_date);
	        SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	        int pvr = p.isPvrsupport() ? 1 : 0;
	        int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	        int hd = p.isHdsupport() ? 1 : 0;

	        Date date1 = new Date();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String curr_date = df1.format(date1);
	        Date d1 = df1.parse(curr_date);
	        int begin_time = (int) (d1.getTime() / 1000);

	        int boxstate = 6;

	        BitOutputStream os = new BitOutputStream((53 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command length=2
	        os.writeFromLSB((51 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(29, 8);
	        //intend=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //box state=1
	        os.writeFromLSB(boxstate, 8);
	        //smart card id=20
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //pvr support=1
	        os.writeFromLSB(pvr, 8);
	        //hdpvr support=1
	        os.writeFromLSB(hdpvr, 8);
	        //hd support=1
	        os.writeFromLSB(hd, 8);

	        if (package_id != 0) {

	            DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d2 = df2.parse(expiry_date);
	            System.out.println(" end date:" + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            //packageid=1
	            os.writeFromLSB(package_id, 16);
	            //expiry_time=4
	            os.writeFromLSB(end_time, 32);
	            //start date=4
	            os.writeFromLSB(begin_time, 32);

	        } else {
	            //packageid=1
	            os.writeFromLSB(0, 16);
	            //expiry_time=4
	            os.writeFromLSB(0, 32);
	            //start date=4
	            os.writeFromLSB(0, 32);

	        }
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String result = sendCommand(os.toByteArray(), castype);

	        return result;
	    }

	    //ADDONPACKAGEADD
	    public String addonpackageAdd(int castype, String Intend_id, String intend_to, int package_id, String expiry_date, String mso_userid, String mso_pass) {
	        String result = null;
	        try {
	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = p.isPvrsupport() ? 1 : 0;
	            int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	            int hd = p.isHdsupport() ? 1 : 0;

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((53 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //command length=2
	            os.writeFromLSB((51 + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //commnd type=1
	            os.writeFromLSB(30, 8);
	            //intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //box state=1
	            os.writeFromLSB(boxstate, 8);
	            //smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //pvr support=1
	            os.writeFromLSB(pvr, 8);
	            //hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	            //hd support=1
	            os.writeFromLSB(hd, 8);

	            if (package_id != 0) {

	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
//	                System.out.println(" end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);

	                //packageid=1
	                os.writeFromLSB(package_id, 16);
	                //expiry_time=4
	                os.writeFromLSB(end_time, 32);
	                //start date=4
	                os.writeFromLSB(begin_time, 32);

	            } else {
	                //packageid=1
	                os.writeFromLSB(0, 16);
	                //expiry_time=4
	                os.writeFromLSB(0, 32);
	                //start date=4
	                os.writeFromLSB(0, 32);

	            }
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            result += e.getMessage();
	            System.out.println(e.getMessage());
	        }
	        return result;
	    }
	    //packageRemove

	    public String packageRemove(int castype, String Intend_id, String intend_to, int package_id, String expiry_date, String mso_userid, String mso_pass, int remove_status) {
	        String result = null;
	        try {
	            System.out.println("package rmove out expirydate:" + expiry_date);
	            //        subscriber_pvr_info scb_pvr=
	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = p.isPvrsupport() ? 1 : 0;
	            int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	            int hd = p.isHdsupport() ? 1 : 0;

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((54 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //command length=2
	            os.writeFromLSB((52 + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //commnd type=1
	            os.writeFromLSB(31, 8);
	            //intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //box state=1
	            os.writeFromLSB(boxstate, 8);
	            //smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //pvr support=1
	            os.writeFromLSB(pvr, 8);
	            //hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	            //hd support=1
	            os.writeFromLSB(hd, 8);

	            if (package_id != 0) {

	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
	                System.out.println("pakcage remove  end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);

	                //packageid=1
	                os.writeFromLSB(package_id, 16);
	                //expiry_time=4
	                os.writeFromLSB(end_time, 32);
	                //start date=4
	                os.writeFromLSB(begin_time, 32);

	            } else {
	                //packageid=1
	                os.writeFromLSB(0, 16);
	                //expiry_time=4
	                os.writeFromLSB(0, 32);
	                //start date=4
	                os.writeFromLSB(0, 32);

	            }
	            //remove_status=1 1 for deactivate and 2 for package remove
	            os.writeFromLSB(remove_status, 8);
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            result = "Connection Refused";
	            System.out.println(e.getMessage());
	        }
	        System.out.println("");
	        return result;
	    }

	    //DEACTIVATION OF CARD

	    public String deactivation(int castype, String Intend_id, String Intend_to, int is_log, int force_active, String mso_userid, String mso_pass) throws IOException, Exception {

	        String responce = "";
//	        int force_active = 0;
	        int lco_status = 0;

	        BitOutputStream os = new BitOutputStream((42 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //command length=2
	        os.writeFromLSB((40 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(0x02, 8);
	        //force_active=1
	        os.writeFromLSB(force_active, 8);
	        //intend_to=10
	        int extra = 10 - Intend_to.length();
	        os.write(Intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	//id=20 
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        os.writeFromLSB(is_log, 8);

	        //lcostatus=1
	        os.writeFromLSB(lco_status, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }
	//BLOCK SMARTCARD

	    public String blocksmartcard(int castype, String Intend_id, String intend_to, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {

	        BitOutputStream os = new BitOutputStream((36 + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //commandlength=2
	        os.writeFromLSB((34 + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(25, 8);
	        //intend=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //smart card id=20
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //msoid=1
	        os.writeFromLSB(mso_id, 8);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    public String sendOSD(int castype, String Intend_id, String Intend_to, String duration, String freaquency, String timegap, String forcemsg, String del_msg, String message, String mso_userid, String mso_pass) throws IOException, Exception {
	        System.out.println("intend_id:" + Intend_id + " intend_to_disply :" + Intend_to + " Duration :" + duration + " repeat_for :" + duration + " interval:" + timegap + " force :" + forcemsg + "  del :" + del_msg + "message: " + message);
	        String responce = "";

	        String service_type = "";
	        System.out.println("forcemessgae:" + forcemsg + "delete msg:" + del_msg);
	        if (forcemsg.equals("1")) {
	            service_type = "13";
	            forcemsg = "1";
	        } else if (del_msg.contains("1")) {
	            service_type = "13";
	            forcemsg = "1";
	        } else {
	            service_type = "6";
	            forcemsg = "0";
	        }

	        int service_ty = Integer.parseInt(service_type);
	        int freq = Integer.parseInt(freaquency);
	        int durat = Integer.parseInt(duration);
	        int time_g = Integer.parseInt(timegap);
//	        System.out.println("intend_id=" + Intend_id);
	        int f_msg = Integer.parseInt(forcemsg);

	        int delmsg = Integer.parseInt(del_msg);

	        BitOutputStream os = new BitOutputStream((30 + (message.length()) + (mso_userid.length()) + (mso_pass.length()) + (Intend_id.length())) * 8);
	        //command length=2
	        os.writeFromLSB((28 + (message.length()) + (mso_userid.length()) + (mso_pass.length()) + (Intend_id.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(service_ty, 8);

	        //intend_to=10
	        int extra = 10 - Intend_to.length();
	        os.write(Intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }

//	        System.out.println("intend_id length:" + Intend_id.length());
	        os.writeFromLSB(Intend_id.length(), 8);
	        //id
	        os.write(Intend_id.getBytes());
	        System.out.println("intend id:" + Intend_id);
//	        //id=20 
//	        int extra_id = 20 - Intend_id.length();
//	        os.write(Intend_id.getBytes());
//	        for (int i = 0; i < extra_id; i++) {
//	            os.writeFromLSB(0x00, 8);
//	        }
	        //frequency=2
	        os.writeFromLSB(freq, 16);
	        //duration=2
	        os.writeFromLSB(durat, 16);
	        //time gap=2
	        os.writeFromLSB(time_g, 16);
	        //force_msg=1
	        os.writeFromLSB(f_msg, 8);
//	        System.out.println("force:" + f_msg);
	        //message length=1
	        os.writeFromLSB(message.length(), 16);
//	        System.out.println("message:" + message);
	        //message=10
	        os.write(message.getBytes());
	        //delmessage=1
	        os.writeFromLSB(delmsg, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        responce = sendCommand(os.toByteArray(), castype);
	        System.out.println("responce:" + responce);
	        return responce;
	    }

	    public String sendFingerprint(int castype, String intend_id, String intend_to, String repeat_for, String duration, String fp_type, String type, String covert_type, String font_size, String position, String transparency, String bgcolor, String f_color, String service_id, String start_date, String end_date, String position_type, boolean is_force, boolean is_del, int normal_fp_flag, String mso_userid, String mso_pass) throws IOException, ParseException, Exception {

	        System.out.println("After -> intend id:" + intend_id + "intend_to:" + intend_to + "repeat for:" + repeat_for + "duration:" + duration + "fp type:" + fp_type + "type:" + type + "covert type:" + covert_type + "font_size:" + font_size + "position:" + position + "transparency" + transparency + "bgcolor" + bgcolor + "fcolor" + f_color + "service id" + service_id + "start" + start_date + "end date" + end_date + "position:" + position_type + "mso_userid" + mso_userid + "mso_pass" + mso_pass + " force :" + is_force + "   fp f;lag:" + normal_fp_flag);
	        int pos_type = 0;
	        if (position_type.contains("1")) {
	            pos_type = 0;
	        } else {
	            pos_type = 1;
	        }
	        System.out.println("intend id:" + intend_id + "intend_to:" + intend_to + "repeat for:" + repeat_for + "duration:" + duration + "fp type:" + fp_type + "type:" + type + "covert type:" + covert_type + "font_size:" + font_size + "position:" + position + "transparency" + transparency + "bgcolor" + bgcolor + "fcolor" + f_color + "service id" + service_id + "start" + start_date + "end date" + end_date + "position:" + position_type + "mso_userid" + mso_userid + "mso_pass" + mso_pass + " force :" + is_force);
	        int force = 0;
	        if (is_force == true) {
	            force = 1;
	        }
	        int del = 0;
	        if (is_del == true) {
	            del = 1;
	        }

	        int durat = Integer.parseInt(duration);
//	        System.out.println("step1" + durat);
//	        System.out.println("font:sixe:" + font_size);
	        int fontsize = Integer.parseInt(font_size, 16);
	        int mess = 1;
//	        System.out.println("type:" + type);
	        int overt = Integer.parseInt(type, 16);
//	        System.out.println("over :" + overt);
	        int covert = Integer.parseInt(covert_type, 16);
//	        System.out.println("covert:" + covert);
//	        System.out.println("desrvice_id:"+service_id);
	        int ser_id = Integer.parseInt(service_id);
//	        System.out.println("ser_id:" + ser_id);
//	        int pos_type = Integer.parseInt(position_type, 16);
//	        System.out.println("pos_type:" + pos_type);
	        int repeat_count = Integer.parseInt(repeat_for);
//	        System.out.println("repeat:" + repeat_for);
	        int is_log = 1;
	        int font_color_dis = getColor_disply(f_color);
	        int bg_color_dis = getColor_disply(bgcolor);

	        int bg_color = bg_color_dis;
	        int fp_color = font_color_dis;
	        int trans = Integer.parseInt(transparency);
	        int positon_value = Integer.parseInt(position);
//	       
	        if (trans > 0) {
	            trans = 1;
	        } else {
	            trans = 0;
	        }

	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        Date d1 = df1.parse(start_date);
	        int begin_time = (int) (d1.getTime() / 1000);

	        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        Date d = df.parse(end_date);
	        int end_time = (int) (d.getTime() / 1000);
	        BitOutputStream os = new BitOutputStream((47 + (mso_userid.length()) + (mso_pass.length()) + (intend_id.length())) * 8);
	//commandlength=2 
	        os.writeFromLSB((45 + (mso_userid.length()) + (mso_pass.length()) + (intend_id.length())), 16);        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(0x0A, 8);
	        //intend_to=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //id=20 
	        os.writeFromLSB(intend_id.length(), 8);
	        os.write(intend_id.getBytes());
//	        int extra_id = 20 - intend_id.length();
//	        os.write(intend_id.getBytes());
//	        for (int i = 0; i < extra_id; i++) {
//	            os.writeFromLSB(0x00, 8);
//	        }
	        //message=1
	        os.writeFromLSB(mess, 8);
	        //bgcolor=4
	        os.writeFromLSB(bg_color, 8);
	//position=1
	        os.writeFromLSB(positon_value, 8);

	        //font size=1   
	        os.writeFromLSB(fontsize, 8);
//	        System.out.println("font size:" + fontsize);
	        //font color=4
	        os.writeFromLSB(fp_color, 8);
	        //duration=2
	        os.writeFromLSB(durat, 16);
	        //service id=2
	        if (fp_type.contains("ecm")) {

	            os.writeFromLSB(ser_id, 16);
	        } else {
	            os.writeFromLSB(0, 16);
	        }
	        //fp_type=3
//	        System.out.println("fp_type:" + fp_type);
	        os.write(fp_type.getBytes());
	        //type=1 covert or overt  
	        os.writeFromLSB(overt, 8);
	        //covert fp=1  display or pattern
	        os.writeFromLSB(covert, 8);
	        //random-type=1 
	        os.writeFromLSB(pos_type, 8);
	        //start time=4
	        os.writeFromLSB(begin_time, 32);
	        //end time=4
	        os.writeFromLSB(end_time, 32);
	        //reserved=4

	        //repeat for
	        os.writeFromLSB(repeat_count, 16);
	//is_log=1
	        os.writeFromLSB(is_log, 8);
	        //transparency
//	        System.out.println("teranse:" + trans);
	        os.writeFromLSB(trans, 8);
	        //is force=1
	        os.writeFromLSB(force, 8);
	        System.out.println("force:" + force);
	        //delete message=1
	        os.writeFromLSB(del, 8);
	        System.out.println("delete msg:" + del);
//	        //normal_fp_flag=1
	        os.writeFromLSB(normal_fp_flag, 8);
//	        os.write(transparency.getBytes());
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }


	    public String pinChange(int castype, String Intend_id, String intend_to, String newpin, String mso_userid, String mso_pass) throws IOException, Exception {

	        int box_state = 2;
	        int lco_id = c.getoperatorid(Intend_id);

	        int pin = Integer.parseInt(newpin);

	        BitOutputStream os = new BitOutputStream((44 + (mso_userid.length()) + (mso_pass.length())) * 8);
	//commandlength=2
	        os.writeFromLSB((42 + (mso_userid.length()) + (mso_pass.length())), 16);
	//username
	        os.write(mso_userid.getBytes());
	//reserved
	        os.writeFromLSB(0xFF, 8);
	//password
	        os.write(mso_pass.getBytes());
	//reserved
	        os.writeFromLSB(0xFF, 8);
	//commnd type=1
	        os.writeFromLSB(0x05, 8);
	//intend=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	//box state=1
	        os.writeFromLSB(box_state, 8);
	//id=20
	        int extra_id = 20 - Intend_id.length();
	        os.write(Intend_id.getBytes());
	        for (int i = 0; i < extra_id; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	//lco=1
	        os.writeFromLSB(lco_id, 16);
	//pin=2
	        os.writeFromLSB(pin, 16);
//	        System.out.println("pin:" + pin);
	//reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    public String ChannelParental(int castype, String extra1, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException, Exception {

	        String[] c_id_array = extra1.split("-");

	        String intend_to = "mso";
	        int intend_id = 1;
//	        System.out.println("cidarray length:" + c_id_array.length);
	        BitOutputStream os = new BitOutputStream((15 + (c_id_array.length * 5) + (mso_userid.length()) + (mso_pass.length())) * 8);
	        //commandlength=2
	        os.writeFromLSB((13 + (c_id_array.length * 5) + (mso_userid.length()) + (mso_pass.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(0x0E, 8);
	        //intend=3
	        os.write(intend_to.getBytes());
	        //id=1
	        os.writeFromLSB(intend_id, 8);
	        //service count=2
//	        System.out.println("service_count:" + c_id_array.length);
	        os.writeFromLSB(c_id_array.length, 16);

	        if (!extra1.equals("0")) {

	            //int i=1;
	            for (String c_id : c_id_array) {
	                String p_id_value = c_id.substring(0, c_id.indexOf(":"));
	                int parental_id = Integer.parseInt(p_id_value);
	                String s_id_value = c_id.substring(c_id.indexOf(":") + 1, c_id.lastIndexOf(":"));
	                int s_id = Integer.parseInt(s_id_value);
	                String pack_id_value = c_id.substring(c_id.lastIndexOf(":") + 1, c_id.length());
	                String[] pack_id_arry = pack_id_value.split(",");

	                for (String s : pack_id_arry) {
	                    int sp = Integer.parseInt(s, 16);
	                    //service_id=2
	                    os.writeFromLSB(s_id, 16);
	                    //package id=1
	                    os.writeFromLSB(sp, 8);
	                    //parental rate=2
	                    os.writeFromLSB(parental_id, 16);

	                }
	            }

	        } else {

	            //service id=2
	            os.writeFromLSB(0, 16);
	            //package id=1
	            os.writeFromLSB(0, 8);
	            //parental rate=2
	            os.writeFromLSB(0, 16);

	        }
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        String result = sendCommand(os.toByteArray(), castype);
	        return result;
	    }


	//send forrce tuning
	    public String sendForceTuning(int castype, String Intend_id, String Intend_to, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        String responce = "";

	        int tune_status = 1;

	        BitOutputStream os = new BitOutputStream((21 + (mso_userid.length()) + (mso_pass.length()) + (Intend_id.length())) * 8);
	        //commandlength=2
	        os.writeFromLSB((19 + (mso_userid.length()) + (mso_pass.length()) + (Intend_id.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //commnd type=1
	        os.writeFromLSB(16, 8);
	        //intend=10

	        int extra = 10 - Intend_to.length();
	        os.write(Intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //tune status=1
	        os.writeFromLSB(tune_status, 8);
//	        System.out.println("intend_id:" + Intend_id.length() + "intendidlength:" + Intend_id);
	        os.writeFromLSB(Intend_id.length(), 8);
	        os.write(Intend_id.getBytes());

	        os.writeFromLSB(0xFFFFFFFF, 32);

	        responce = sendCommand(os.toByteArray(), castype);

	        return responce;
	    }

	    public String sendOta(int castype, String intend_id, String intend_to, String delivery_type, String symbol_rate, String qam, String frequency, String pid, String version, String fec_inner, String fec_outer, String model, String force_reset, String mso_userid, String mso_pass) throws IOException, Exception {

	        String responce = "";

	        int delivery = Integer.parseInt(delivery_type, 16);
	        int fec_in = Integer.parseInt(fec_inner, 16);
	        int fec_out = Integer.parseInt(fec_outer, 16);
	        int force = Integer.parseInt(force_reset, 16);
	        int ver = Integer.parseInt(version);
	        int frque = Integer.parseInt(frequency);
	        int symbol = Integer.parseInt(symbol_rate);
	        int p_id = Integer.parseInt(pid, 16);

	        int QAM = Integer.parseInt(qam, 16);

	        BitOutputStream os = new BitOutputStream((37 + (model.length()) + (mso_userid.length()) + (mso_pass.length()) + (intend_id.length())) * 8);
	        //commandlength=1
	        os.writeFromLSB((35 + (model.length()) + (mso_userid.length()) + (mso_pass.length()) + (intend_id.length())), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(0x07, 8);
	        //intend_to=10
	        int extra = 10 - intend_to.length();
	        os.write(intend_to.getBytes());
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        //id=20 
	        os.writeFromLSB(intend_id.length(), 8);
	        os.write(intend_id.getBytes());
	        //frequency=4
	        os.writeFromLSB(frque, 32);
	        //delvery type=1
	        os.writeFromLSB(delivery, 8);
	        //symbol rate=2
	        os.writeFromLSB(symbol, 16);
	        //qam=2
	        os.writeFromLSB(QAM, 16);
	        //pid=2
	        os.writeFromLSB(p_id, 16);
	        //fecinner=1
	        os.writeFromLSB(fec_in, 8);
	        //fecouter=1
	        os.writeFromLSB(fec_out, 8);
	        //version=2
	        os.writeFromLSB(ver, 16);
	        //model_length=1
	        os.writeFromLSB(model.length(), 8);
	        //model
	        os.write(model.getBytes());
	        //force reset=1
	        os.writeFromLSB(force, 8);
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);

	        responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }


	    public void SetBackGroundCol(String sbgcolor) {

	        tepval = sbgcolor.split(",");
//	        System.out.println("SetBackGroundCol String" + tepval);
	        for (loop = 0; loop < 4; loop++) {
	            bgvalue[loop] = Integer.parseInt(tepval[loop]);
	        }

	    }

	    public void Set_position(String spos) {
	        tepval = spos.split(",");
//	        System.out.println("Set_position String" + tepval);

	        for (loop = 0; loop < 4; loop++) {
	            pos[loop] = Integer.parseInt(tepval[loop]);

	        }
//	        System.out.println("pos" + pos[0]);
	        x_posi = pos[0];
//	        System.out.println("pos" + pos[1]);
	        y_posi = pos[1];
//	        System.out.println("pos" + pos[2]);
	        f_height = pos[2];
//	        System.out.println("pos" + pos[3]);
	        f_width = pos[3];

	    }

	    public void SetTextcol(String stxtclr) {
	        try {

	            tepval = stxtclr.split(",");
//	            System.out.println("Set_SetTextcolString" + tepval);

	            for (loop = 0; loop < 4; loop++) {
	                fsize[loop] = Integer.parseInt(tepval[loop]);
	            }
	        } catch (Exception e) {
	            System.out.println("RCAS GS excep 1:" + e.getMessage());
	        }

	    }

	    public String sendCommand(byte[] command, int castype) throws IOException {
	    	String res="";
	    	try
	    	{
	      
	        System.out.println("test12345");
	        System.out.println("command is ---"+command+"castype:"+castype);
	     //	         String ip ="192.168.70.201";    
	        String ip = c.getServerIp(castype);    
	            int port = c.getServerPort(castype);
//	              int port =9000;
	        System.out.println("testing1223"+ip+"   "+port);
	        byte[] input;

	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();
//	        String cur_time = "";
	        InputStream in = client_socket.getInputStream();
	        input = command;
	        os.write(input);
	        System.out.println("ashgcagsj");
//	        List<String> arr1 = new ArrayList<String>();
//	        for (byte f : input) {
//	            String by1 = String.format("%02X", f);
//	            arr1.add(by1);
////	            System.out.println(by1);
//	        }
//	        String action_param=hexservice(arr1, 0, buff_size);
//	        cur_time = dateformat.dateformatclass.getcurrentdatetime();
//	        System.out.println("Message Sended  Time: " + cur_time);

	        byte[] buffer = new byte[4];
	        // or 4096, or more

	        in.read(buffer);

	        List<Integer> arr = new ArrayList<>();
	        for (byte f : buffer) {
	            int by = f;
	            arr.add(by);
	            System.out.println(by);
	        }
	        int responce = arr.get(3);
	        System.out.println("res" + responce);
	        int res_conn = arr.get(0);
	        if (responce == 0 && res_conn == 0) {
	            responce = 23;
	        }
//	         String res = "Success";
	         res = responce_command(responce);
//	        cur_time = dateformat.dateformatclass.getcurrentdatetime();
	        System.out.println("responce:" + res);
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("Exception in generate stream send finger print:"+e.getMessage());
	    	}
	        return res;

	    }

	    public String responce_command(int res_code) {
	        int responce_byte = res_code;
	        switch (responce_byte) { // for testing
	            case 0:
	                return "Success";
	            case 1:
	                return "STBID is Invalid";
	            case 2:
	                return "STBID not Exist";
	            case 3:
	                return "STBID is Used";
	            case 4:
	                return "STBID is in Blocklist";
	            case 5:
	                return "Invalid Smartcard";
	            case 6:
	                return "Smartcard not Exist";
	            case 7:
	                return "Smartcard is Used";
	            case 8:
	                return "Smartcard is in Blocklist";
	            case 9:
	                return "Service Type Error";
	            case 10:
	                return "Message Length Error";
	            case 11:
	                return "Invalid Package ID";
	            case 12:
	                return "Unknown Date Format";
	            case 13:
	                return "Invalid Date";
	            case 14:
	                return "Color Format is Invalid";
	            case 15:
	                return "Invalid Force Reset Value";
	            case 16:
	                return "Finger Print Type Error";
	            case 17:
	                return "Staus value is Unknown";
	            case 18:
	                return "Invalid Pin";
	            case 19:
	                return "Box state is Invalid";
	            case 20:
	                return "Invalid Service ID";
	            case 21:
	                return "Message Type Error";
	            case 22:
	                return "Not Paired";
	            case 23:
	                return "Connection Error";
	            case 24:
	                return "EMM Connection Error";
	            case 25:
	                return "Unregistered SMS";
	            case 26:
	                return "Channellist MisMatched";
	            case 27:
	                return "Smartcard is not in inventory";
	            case 28:
	                return "Channel Not Available";
	            case 29:
	                return "Not in Inventory";
	            case 30:
	                return "Already allocated to Operator";
	            case 31:
	                return "Invalid Sub Transaction Type";
	            case 32:
	                return "Invalid Product Type";
	            case 33:
	                return "SmartCard Not Paired";
	            case 34:
	                return "Base Package Can't Remove";
	            case 35:
	                return "Service Not Available";
	            default:
	                return "No Such Type";

	        }
	    }
	//AddonpackageRemove

	    //AddonpackageRemove
	    public String addonpackageRemove(int castype, String Intend_id, String intend_to, List<Integer> package_id, String expiry_date, String mso_userid, String mso_pass) throws ParseException {

//	        System.out.println("Addon package remove:::userid:" + mso_userid + "pswd:" + mso_pass + "package_id:" + package_id);
	        String result = null;
	        try {

	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = 0;
	            int hdpvr = 0;
	            int hd = 0;
	            if (p.getId() == 0) {
	                pvr = 0;
	                hdpvr = 0;
	                hd = 0;
	            } else {
	                pvr = p.isPvrsupport() ? 1 : 0;
	                hdpvr = p.isHdpvrsupport() ? 1 : 0;
	                hd = p.isHdsupport() ? 1 : 0;

	            }

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((45 + (mso_userid.length()) + (mso_pass.length()) + (package_id.size() * 10)) * 8);
	            //command length=2
	            os.writeFromLSB((43 + (mso_userid.length()) + (mso_pass.length()) + (package_id.size() * 10)), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //commnd type=1
	            os.writeFromLSB(32, 8);
	            //intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //box state=1
	            os.writeFromLSB(boxstate, 8);
	            //smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //pvr support=1
	            os.writeFromLSB(pvr, 8);
	            //hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	            //hd support=1
	            os.writeFromLSB(hd, 8);

	            //addonpackage count=1
//	            System.out.println("packageid size:" + package_id.size());
	            os.writeFromLSB(package_id.size(), 16);
	            for (int arr : package_id) {
	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
//	                System.out.println(" end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);
//	                System.out.println("package id arr:" + arr);
	                //packageid=1
	                os.writeFromLSB(arr, 16);
	                //expiry_time=4
	                os.writeFromLSB(end_time, 32);
	                //start date=4
	                os.writeFromLSB(begin_time, 32);
	            }

	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);
	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println("gs.addonpackage remove:" + e.getMessage());
	        }
	        return result;
	    }

	//AlacarteRemove
	    public String alacarteRemove(int castype, String Intend_id, String intend_to, List<Integer> service_id, String expiry_date, String mso_userid, String mso_pass) throws ParseException {
	        String result = null;
	        try {

	            SubscriberPvrInfo spr = c.getpvrinfo(Intend_id);
	            int pvr = 0;
	            int hdpvr = 0;
	            int hd = 0;
	            if (spr.getId() == 0) {
	                pvr = 0;
	                hdpvr = 0;
	                hd = 0;
	            } else {
	                pvr = Integer.parseInt(String.valueOf(spr.isPvrsupport()));
	                hdpvr = Integer.parseInt(String.valueOf(spr.isHdpvrsupport()));
	                hd = Integer.parseInt(String.valueOf(spr.isHdsupport()));
	            }

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((45 + (mso_userid.length()) + (mso_pass.length()) + (service_id.size() * 10)) * 8);
	//command length=2
	            os.writeFromLSB((43 + (mso_userid.length()) + (mso_pass.length()) + (service_id.size() * 10)), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//commnd type=1
	            os.writeFromLSB(32, 8);
	//intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//box state=1
	            os.writeFromLSB(boxstate, 8);
	//smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//pvr support=1
	            os.writeFromLSB(pvr, 8);
	//hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	//hd support=1
	            os.writeFromLSB(hd, 8);

	//addonpackage count=1
	            os.writeFromLSB(service_id.size(), 16);
	            for (int arr : service_id) {
	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
//	                System.out.println(" end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);

	//packageid=1
	                os.writeFromLSB(arr, 16);
	//expiry_time=4
	                os.writeFromLSB(end_time, 32);
	//start date=4
	                os.writeFromLSB(begin_time, 32);
	            }

	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);
	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println(e.getMessage());
	        }
	        return result;
	    }

	    //Alacarte
	    public String Alacarte(int castype, String Intend_id, String intend_to, List<Integer> service_list, String expiry_date, String mso_userid, String mso_pass) {
	        String result = null;
	        try {
	            //        subscriber_pvr_info scb_pvr=
	            System.out.println("service_list:" + service_list.size());
	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = p.isPvrsupport() ? 1 : 0;
	            int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	            int hd = p.isHdsupport() ? 1 : 0;

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((45 + (mso_userid.length()) + (mso_pass.length()) + (service_list.size() * 10)) * 8);
	            //command length=2
	            os.writeFromLSB((43 + (mso_userid.length()) + (mso_pass.length()) + (service_list.size() * 10)), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //commnd type=1
	            os.writeFromLSB(33, 8);
	            //intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //box state=1
	            os.writeFromLSB(boxstate, 8);
	            //smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //pvr support=1
	            os.writeFromLSB(pvr, 8);
	            //hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	            //hd support=1
	            os.writeFromLSB(hd, 8);
	            //service list=2
	            os.writeFromLSB(service_list.size(), 16);
	            for (int arr : service_list) {

	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
	                System.out.println("alacarte end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);

	                //packageid=1
	                os.writeFromLSB(arr, 16);
	                //expiry_time=4
	                os.writeFromLSB(end_time, 32);
	                //start date=4
	                os.writeFromLSB(begin_time, 32);

	            }

	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println(e.getMessage());
	        }
	        return result;
	    }

	    public String packageResend(int castype, String Intend_id, String intend_to, int package_id, String expiry_date, String mso_userid, String mso_pass) {
	        String result = null;
	        try {
	// subscriber_pvr_info scb_pvr=
	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = p.isPvrsupport() ? 1 : 0;
	            int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	            int hd = p.isHdsupport() ? 1 : 0;

	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((55 + (mso_userid.length()) + (mso_pass.length())) * 8);
	//command length=2
	            os.writeFromLSB((53 + (mso_userid.length()) + (mso_pass.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//commnd type=1
	            os.writeFromLSB(15, 8);
	//intend=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//box state=1
	            os.writeFromLSB(boxstate, 8);
	//smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//pvr support=1
	            os.writeFromLSB(pvr, 8);
	//hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	//hd support=1
	            os.writeFromLSB(hd, 8);
	            if (package_id != 0) {

	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(expiry_date);
//	                System.out.println(" end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);

	//packageid=1
	                os.writeFromLSB(package_id, 16);
	//expiry_time=4
	                os.writeFromLSB(end_time, 32);
	//start date=4
	                os.writeFromLSB(begin_time, 32);

	            } else {
	//packageid=1
	                os.writeFromLSB(0, 16);
	//expiry_time=4
	                os.writeFromLSB(0, 32);
	//start date=4
	                os.writeFromLSB(0, 32);

	            }
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println(e.getMessage());
	        }
	        return result;
	    }

	    public Fingerprint getFingerPrint(int castype, String mso_userid, String mso_pass) {
	        Fingerprint f_data = null;
	        try {
	            BitOutputStream os = new BitOutputStream((84 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //commandlength=2
	            os.writeFromLSB((82 + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //command type=1
	            os.writeFromLSB(34, 8);
	            f_data = sendCommandFing(os.toByteArray(), castype);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return f_data;
	    }

	    public OtaLog getOTA(int castype, String mso_userid, String mso_pass) {
	        OtaLog ota = null;
	        try {
	            BitOutputStream os = new BitOutputStream((84 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //commandlength=2
	            os.writeFromLSB((82 + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //command type=1
	            os.writeFromLSB(35, 8);
	            ota = sendCommandOta(os.toByteArray(), castype);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return ota;
	    }

	    public OtaLog sendCommandOta(byte[] command, int castype) throws IOException {
	    	 OtaLog fp=new OtaLog();
	    	try
	    	{
	    		  String ip = c.getServerIp(castype);    
		            int port = c.getServerPort(castype);

	        byte[] input;

	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();

	        InputStream in = client_socket.getInputStream();
	        input = command;
	        os.write(input);
	        byte[] buffer = new byte[100];
	        // or 4096, or more
	        in.read(buffer);
	         fp = extractBytesOta(buffer);
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("Exception:"+e.getMessage());
	    	}
	        return fp;
	    }

	    public OtaLog extractBytesOta(byte[] input) {
	        OtaLog ota_data = new OtaLog();
	        try {
//	            System.out.println("test1");
	            List<String> arr = new ArrayList<String>();
	            for (byte f : input) {

	                String by = String.format("%02X", f);
//	                System.out.println("by:" + by);
	                arr.add(by);
	            }
	            String model_name, temp_ota;
	            int frequency_ota, delevery_type,
	                    symbolrate,
	                    qam,
	                    pid,
	                    uid_ota, msg_len,
	                    fec_inner,
	                    fec_outer,
	                    version,
	                    force_reset;
	            frequency_ota = byteToInt(input, 0, 4);
//	            System.out.println("frequency:" + frequency_ota);
	            delevery_type = Integer.parseInt(arr.get(4), 16);
//	            System.out.println("deleivery type:" + delevery_type);
	            symbolrate = byteToInt(input, 5, 2);
//	            System.out.println("symbol rate:" + symbolrate);
	            qam = byteToInt(input, 7, 2);
//	            System.out.println("qam:" + qam);

	            pid = byteToInt(input, 9, 2);
//	            System.out.println("pid:" + pid);
	            fec_inner = Integer.parseInt(arr.get(11), 16);
//	            System.out.println("fec inner:" + fec_inner);
	            fec_outer = Integer.parseInt(arr.get(12), 16);
//	            System.out.println("fec outer:" + fec_outer);
	            version = byteToInt(input, 13, 2);
//	            System.out.println("version:" + version);
	            temp_ota = arr.get(15);
//	            System.out.println("temp ota:" + temp_ota);
	            msg_len = Integer.parseInt(temp_ota, 16);
//	            System.out.println("message length:" + msg_len);

	            int st_ota = 16,
	                    tem_ota = 0,
	                    end_ota = 0;
	            tem_ota = msg_len;
	            end_ota = st_ota + msg_len;

	            model_name = hexToString(arr, st_ota, msg_len);

//	            System.out.println("message:" + model_name);
//	            System.out.println("end_ota:" + end_ota);
	            force_reset = Integer.parseInt(arr.get(end_ota), 16);
//	            System.out.println("force set change:" + force_reset + "String.valueOf(delevery_type):" + String.valueOf(delevery_type));

//	            System.out.println("12");
	            ota_data.setFecinner(fec_inner);
//	            System.out.println("123");
	            ota_data.setDeliverytype(String.valueOf(delevery_type));
//	            System.out.println("dgfsdhg");
	            ota_data.setFrequency(String.valueOf(frequency_ota));
//	            System.out.println("dhjagfchsghfc");
	            ota_data.setFecouter(fec_outer);
//	            System.out.println("124");
	            ota_data.setModel(model_name);
//	            System.out.println("125");
	            ota_data.setPid(pid);
//	            System.out.println("126");
	            ota_data.setQam(qam);
//	            System.out.println("hasdfhjadvgj");
	            ota_data.setSymbolrate(String.valueOf(symbolrate));
	            ota_data.setForcereset(String.valueOf(force_reset));
	            ota_data.setVersion(String.valueOf(version));
//	            System.out.println("finish");

	        } catch (Exception e) {
	            System.out.println("ota covert api:" + e.getMessage());
	        }
	        return ota_data;
	    }

	    public Fingerprint extractBytesFingerprint(byte[] input) {
	        Fingerprint fp_data = null;
	        try {
	            List<String> arr = new ArrayList<String>();
	            for (byte f : input) {

	                String by = String.format("%02X", f);
	                arr.add(by);
	            }
	            int duration_fing, textfont_size;

	            int intend_to = Integer.parseInt(arr.get(0));
	            int length1 = Integer.parseInt(arr.get(1), 16);
	            int st1 = 2;
	            int end1 = 0;
	            end1 = st1 + length1;
	            String intend_id = hexToString(arr, st1, length1);

	            String stextfont_size;
	            String date_fp;
	            String end_date;

	            String Fp_Type;
	            int Overt_type, Covert_type, random_type, trans;
	            int service_id;
//	            int overt, Covert, extra2 = 0;

	            int bg = Integer.parseInt(arr.get(end1));

	            int pos = Integer.parseInt(arr.get(end1 + 1));

	            stextfont_size = arr.get(end1 + 2);

	            textfont_size = Integer.parseInt(stextfont_size);

	            int fp = Integer.parseInt(arr.get(end1 + 3));

	            duration_fing = byteToInt(input, (end1 + 4), 2);

	            service_id = byteToInt(input, (end1 + 6), 2);

	            Fp_Type = hexToString(arr, (end1 + 8), 3);

	            Overt_type = Integer.parseInt(arr.get(end1 + 11));
	            Covert_type = Integer.parseInt(arr.get(end1 + 12));
	            random_type = Integer.parseInt(arr.get(end1 + 13));

	            int date_sp = byteToInt(input, end1 + 14, 4);
	            String pacre_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(date_sp * 1000L));

	            int date_ep = byteToInt(input, end1 + 18, 4);
	            String pacre_expiry = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(date_ep * 1000L));
	            int repeatfor = byteToInt(input, end1 + 22, 2);
	            int transparency = Integer.parseInt(arr.get(end1 + 24));
	            fp_data = new Fingerprint();
	            fp_data.setBgcolor(String.valueOf(bg));
	            fp_data.setFontcolor(String.valueOf(fp));
	            fp_data.setPosition(String.valueOf(pos));
	            fp_data.setTransparancy(String.valueOf(transparency));
	            fp_data.setCovertype(String.valueOf(Covert_type));
	            fp_data.setFptype(String.valueOf(Overt_type));
	            fp_data.setDuration(String.valueOf(duration_fing));
	            fp_data.setEnddate(pacre_expiry);
	            fp_data.setStartdate(pacre_start);
	            fp_data.setRepeatfor(String.valueOf(repeatfor));
	            fp_data.setExtra2(String.valueOf(intend_to));

	            fp_data.setExtra1(String.valueOf(random_type));
	            fp_data.setIntendid(intend_id);
	            fp_data.setIntendto(String.valueOf(service_id));

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return fp_data;
	    }

	    private static String hexToString(List<String> arr, int start, int length) {
	        List<String> smartcard = arr.subList(start, start + length);
	        String smart_card = "";
	        for (String s1 : smartcard) {
	            smart_card += s1;
	        }
	        StringBuilder output = new StringBuilder("");

	        for (int i = 0; i < smart_card.length(); i += 2) {
	            String str = smart_card.substring(i, i + 2);
	            output.append((char) Integer.parseInt(str, 16));
	        }

	        return output.toString();

	    }

	    public static int byteToInt(byte[] b, int start, int length) {

	        if (length == 4) {
	            return b[start] << 24 | (b[start + 1] & 0xff) << 16 | (b[start + 2] & 0xff) << 8
	                    | (b[start + 3] & 0xff);
	        } else if (length == 2) {
	            return 0x00 << 24 | 0x00 << 16 | (b[start] & 0xff) << 8 | (b[start + 1] & 0xff);
	        }

	        return 0;

	    }

	    public Fingerprint sendCommandFing(byte[] command, int castype) throws IOException {
	    	  Fingerprint fp=new Fingerprint();
	    	try
	    	{
	    		  String ip = c.getServerIp(castype);    
		            int port = c.getServerPort(castype);
	        byte[] input;

	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();

	        InputStream in = client_socket.getInputStream();
	        input = command;
	        os.write(input);
	        byte[] buffer = new byte[100];
	        // or 4096, or more
	        in.read(buffer);
//	        System.out.println("calling extractBytesFingerprint");
	         fp = extractBytesFingerprint(buffer);
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("Exception:"+e.getMessage());
	    	}
	        return fp;
	    }

	    public String operatorSmartcardAllocation(int castype, List<String> card_list, int operator_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {

	        BitOutputStream os = new BitOutputStream((13 + (mso_userid.length()) + (mso_pass.length()) + (card_list.size() * 20)) * 8);
	        os.writeFromLSB((11 + (mso_userid.length()) + (mso_pass.length()) + (card_list.size() * 20)), 16);
	        //username
	        os.write(mso_userid.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //password
	        os.write(mso_pass.getBytes());
	        //reserved
	        os.writeFromLSB(0xFF, 8);
	        //command type=1
	        os.writeFromLSB(36, 8);
	        //operatorid=1
	        os.writeFromLSB(operator_id, 16);
	        //list size=2
	        os.writeFromLSB(card_list.size(), 16);
	        //smartcard=20
	        for (int i = 0; i < card_list.size(); i++) {
	            os.write(card_list.get(i).getBytes());
	        }
	        //reserved=4
	        os.writeFromLSB(0xFFFFFFFF, 32);
	        String responce = sendCommand(os.toByteArray(), castype);
	        return responce;
	    }

	    public String smartcardAllocationEDIToperator(int castype, String newcard, String new_box, String oldcard, String old_box, String mso_userid, String mso_pass) {
	        String responce = "";
	        try {
	            BitOutputStream os = new BitOutputStream((73 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //command length=2
	            os.writeFromLSB((71 + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //command type=1
	            os.writeFromLSB(38, 8);
	            //smartcard=20
	            os.write(newcard.getBytes());
	            //oldbox=12
	            os.write(new_box.getBytes());
	            //new smartcard=20
	            os.write(oldcard.getBytes());
	            //new stbid=12
	            os.write(old_box.getBytes());
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return responce;
	    }

	    // inventroy delete
	    public String inventoryRemove(int castype, String smartcard, String box_id, String mso_userid, String mso_pass) throws IOException, ClassNotFoundException {
	        String responce = "";
	        try {

	            BitOutputStream os = new BitOutputStream((41 + (mso_userid.length()) + (mso_pass.length())) * 8);
	            os.writeFromLSB((39 + (mso_userid.length()) + (mso_pass.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(49, 8);
	//smartcard=20
	            os.write(smartcard.getBytes());
	//stbid=12
	            os.write(box_id.getBytes());
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);
	        } catch (Exception e) {
	            System.out.println(" inventoryRemove R :" + e.getMessage());
	        }

	        return responce;
	    }

	    public String smartcardSuspend(int castype, String smartcard, String expiry_date, String ip, int suspend_by, String remarks, int is_log, String mso_userid, String mso_pass) {
	        String responce = "";
	        System.out.println("ip:" + ip.length());
	        String[] ip_array = new String[ip.length()];
	        ip_array = ip.split("\\.");
	        try {
	            Date d2 = Dateformat.converttodateymdhms(expiry_date);
	            System.out.println(" end date:" + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            BitOutputStream os = new BitOutputStream((41 + (mso_userid.length()) + (mso_pass.length()) + (remarks.length())) * 8);

	            //command length=2
	            os.writeFromLSB((39 + (mso_userid.length()) + (mso_pass.length()) + (remarks.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //command type=1
	            os.writeFromLSB(43, 8);
	            //smartcard=20
	            os.write(smartcard.getBytes());
	            //islog=1
	            os.writeFromLSB(is_log, 8);
	            //expiry_date=4
	            os.writeFromLSB(end_time, 32);
	            //ip=4
	            System.out.println("iparray:" + ip_array.length);
	            for (String ip_obj : ip_array) {
	                int ip_value = Integer.parseInt(ip_obj);
	                System.out.println("ip:" + ip_value);
	                os.writeFromLSB(ip_value, 8);
	            }
	            System.out.println("last array");
	            //suspend by=2
	            os.writeFromLSB(suspend_by, 16);
	            //remarks length=1
	            os.writeFromLSB(remarks.length(), 8);
	            //remarks
	            os.write(remarks.getBytes());
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return responce;
	    }


	    public String smartcardResume(int castype, String smartcard, int resume_by, String remarks, String mso_userid, String mso_pass) {
	        String responce = "";

	        try {

	            BitOutputStream os = new BitOutputStream((32 + (mso_userid.length()) + (mso_pass.length()) + (remarks.length())) * 8);

	//command length=2
	            os.writeFromLSB((30 + (mso_userid.length()) + (mso_pass.length()) + (remarks.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(44, 8);
	//smartcard=20
	            os.write(smartcard.getBytes());
	//resumeby=2
	            os.writeFromLSB(resume_by, 16);
	//reserved=4
	            os.writeFromLSB(remarks.length(), 8);
	            os.write(remarks.getBytes());
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return responce;
	    }

	    public String sendscroll(int castype, String intend_id, String intend_to, String frequency, String duration, String time_gap, String message, String force_msg, String del_msg, String scroll_msg, int lang_type, String scolor, String f_size, String position, int version, String scrol_bg_color, String mso_userid, String mso_password) throws IOException, ClassNotFoundException {
	        String responce = "";
	        try {

	            System.out.println("freq:" + frequency);
	            int freq = Integer.parseInt(frequency);
	            System.out.println("duration:" + duration);
	            int durat = Integer.parseInt(duration);

	            System.out.println("time gap:" + time_gap);
	            int time_g = Integer.parseInt(time_gap);

	            System.out.println("force_msg gap:" + force_msg);
	            int f_msg = Integer.parseInt(force_msg);

	            System.out.println("f_size gap:" + f_size);
	            int font_size = Integer.parseInt(f_size);

	            System.out.println("position gap:" + position);
	            int posi = Integer.parseInt(position);

	            System.out.println("version gap:" + version);
	            int ver = version;

	            int scroll = Integer.parseInt(scroll_msg);
	            int d_msg = Integer.parseInt(del_msg);

//	            SetTextcol(scolor);
	            System.out.println("sclor:" + scolor);
	            int font_color = getColor_disply(scolor);
	            int bg_color = getColor_disply(scrol_bg_color);

	            BitOutputStream os = new BitOutputStream((37 + (message.length()) + (mso_userid.length()) + (mso_password.length()) + (intend_id.length())) * 8);
	            //command length=2
	            os.writeFromLSB((35 + (message.length()) + (mso_userid.length()) + (mso_password.length()) + (intend_id.length())), 16);
	//username
	            System.out.println("userid:" + mso_userid);
	            os.write(mso_userid.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //password
	            System.out.println("password:" + mso_password);
	            os.write(mso_password.getBytes());
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            //command type=1
	            os.writeFromLSB(17, 8);

	            //intend_to=10
	            int extra = 10 - intend_to.length();
	            System.out.println("extra:" + extra);
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //id=20 
	            System.out.println("intend id length:" + intend_id.length());
	            os.writeFromLSB(intend_id.length(), 8);
	            os.write(intend_id.getBytes());
	            //frequency=2
	            os.writeFromLSB(freq, 16);
	            //duration=2
	            os.writeFromLSB(durat, 16);
	            //time gap=2
	            os.writeFromLSB(time_g, 16);
	            //force_msg=1
	            os.writeFromLSB(f_msg, 8);
	//lang type=1
	            os.writeFromLSB(lang_type, 8);
	            System.out.println("lang type:" + lang_type);
	            //message length=1
	            os.writeFromLSB(message.length(), 16);
	            //message=10
	            os.write(message.getBytes());
	            //delmessage=1
	            os.writeFromLSB(d_msg, 8);
//	            //scroll=1
	            os.writeFromLSB(scroll, 8);
	            System.out.println("scroll_msg:" + scroll_msg);
	            //version=1
	            os.writeFromLSB(ver, 8);
	            System.out.println("version:" + ver);

	            //fontsize=1
	            os.writeFromLSB(font_size, 8);
	            //fontcolor=1
	            os.writeFromLSB(font_color, 8);
	            System.out.println("font color:" + font_color);
	            //back_color=1
	            os.writeFromLSB(bg_color, 8);
	            System.out.println("bg color:" + bg_color);
	            //font position=1
	            os.writeFromLSB(posi, 8);
	            System.out.println("position:" + position);

	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            responce = sendCommand(os.toByteArray(), castype);

	        } catch (Exception e) {
	            responce += e.getMessage();
	        }
	        return responce;
	    }
	    int color_value = 0;

	    public int getColor_disply(String color) {
	        if (color.equals("255,0,0")) {
	            color_value = 1;
	        } else if (color.equals("0,128,0")) {
	            color_value = 2;
	        } else if (color.equals("0,0,255")) {
	            color_value = 3;
	        } else if (color.equals("255,255,0")) {
	            color_value = 4;
	        } else if (color.equals("255,105,180")) {
	            color_value = 5;
	        } else if (color.equals("0,0,0")) {
	            color_value = 6;
	        } else if (color.equals("255,255,255")) {
	            color_value = 7;
	        }

	        return color_value;
	    }

	    public String SendMail(String intend_to, String intend_id, String subject, String mail_content, String sender, String write_time, int mailid, String mso_userid, String mso_pass) {
	        System.out.println("Sent Mail to RCAS After intend_id : " + intend_id + " intend_to : " + intend_to + " subj : " + subject + " content : " + mail_content + " sender : " + sender + " write_time : " + write_time + "mail id:" + mailid + " mso id : " + mso_userid + " mso pswd :" + mso_pass);
	        String responce = "";
	        try {

	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(write_time);
	            System.out.println("dddd : " + d1);
	            int writetime = (int) (d1.getTime() / 1000);
	            System.out.println("vvvv : " + writetime);

	            BitOutputStream os = new BitOutputStream((30 + (intend_to.length()) + (intend_id.length()) + (subject.length()) + (mail_content.length()) + (sender.length()) + (write_time.length()) + (mso_userid.length()) + (mso_pass.length())) * 8);
	            //command length=2
	            os.writeFromLSB((28 + (intend_to.length()) + (intend_id.length()) + (subject.length()) + (mail_content.length()) + (sender.length()) + (write_time.length()) + (mso_userid.length()) + (mso_pass.length())), 16);
	            //username
	            os.write(mso_userid.getBytes());
	            //reserved=1
	            os.writeFromLSB(0xFF, 8);
	            //password
	            os.write(mso_pass.getBytes());
	            //reserved=1
	            os.writeFromLSB(0xFF, 8);
	            //command_type
	            os.writeFromLSB(47, 8);
	            //intend_to=10
	            int extra = 10 - intend_to.length();
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            //intend id length=1
	            os.writeFromLSB(intend_id.length(), 8);
	            //intend id
	            os.write(intend_id.getBytes());
	            //subject length=1
	            os.writeFromLSB(subject.length(), 8);
	            //subject
	            os.write(subject.getBytes());
	            //mail content length=2
	            os.writeFromLSB(mail_content.length(), 16);
	            //mail content
	            os.write(mail_content.getBytes());
	            //sender_name length=1
	            os.writeFromLSB(sender.length(), 8);
	            //sender name
	            os.write(sender.getBytes());
	            //writedate=4
	            os.writeFromLSB(writetime, 32);
	            //mail id=2 for indicate unique
	            os.writeFromLSB(mailid, 16);
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), 1);
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return responce;
	    }

	    public String hexservice(List<String> arr, int start, int length) {
	        List<String> smartcard = arr.subList(start, start + length);
	        String smart_card = "";
	        for (String s1 : smartcard) {
	            smart_card += s1;
	        }
	        return smart_card;
	    }


	    public String VCSubscription1(String mso_user, String mso_pass, SubscriberInfo sub_info, List<PackageInformation> pack_info, List<PackageInformation> remove_info, int sub_type) {
	        String responce = "";
	        try {
//	            System.out.println("VCSUBSCRIPTION :");
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(sub_info.getLastRechargedDate());
	            int begin_time = (int) (d1.getTime() / 1000);

	            Date d2 = df1.parse(sub_info.getExpiryDate());
	            System.out.println("EXPIRYDATE " + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            Date d3 = df1.parse(sub_info.getLastRechargedDate());
	            System.out.println("Last UPdated date " + d3);
	            int last_update_time = (int) (d3.getTime() / 1000);

//	            System.out.println("END TIME:" + end_time);
	            BitOutputStream os;
	            double total_recharge = sub_info.getTotalAmountRecharge();

	            if (sub_type == 1 | sub_type == 2) {
	                os = new BitOutputStream((82 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (pack_info.size() * 3) + (remove_info.size() * 3) + (sub_info.getRemarks().length()))) * 8);
	//command_length=2
	                os.writeFromLSB((80 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 3) + (remove_info.size() * 3) + (sub_info.getRemarks().length()))), 16);

	            } else if (sub_type == 3) {
	                os = new BitOutputStream((77 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))) * 8);
	//command_length=2
	                os.writeFromLSB((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))), 16);

	            } else {
	                os = new BitOutputStream((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (sub_info.getSmsCode().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (pack_info.size() * 3) + (remove_info.size() * 3))) * 8);
	//command_length=2
	                os.writeFromLSB((73 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))), 16);
	            }


	//user name
	            os.write(mso_user.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(49, 8);
	//subcommand typp=1
	            os.writeFromLSB(sub_type, 8);
	//intend=10
	            System.out.println("");

	            int extra = 10 - sub_info.getIntendTo().length();
	            os.write(sub_info.getIntendTo().getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//smart card id=20
	            int extra_id = 20 - sub_info.getIntendId().length();
	            os.write(sub_info.getIntendId().getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//pvr support=1
	            os.writeFromLSB(sub_info.getPvr(), 8);
	//hdpvr support=1
	            os.writeFromLSB(sub_info.getHdPvr(), 8);
	//hd support=1
	            os.writeFromLSB(sub_info.getHdStatus(), 8);
	//rmn length=1
//	            System.out.println("sub_info.getRmn():" + sub_info.getRmn());
	            os.writeFromLSB(sub_info.getRmn().length(), 8);
	//rmn
	            os.write(sub_info.getRmn().getBytes());
	//toll free number len
	            System.out.println("sub_info.getToll_free_number():" + sub_info.getTollFreeNumber());
	            os.writeFromLSB(sub_info.getTollFreeNumber().length(), 8);
	//tollfreenumber
	            os.write(sub_info.getTollFreeNumber().getBytes());
	//op_contact_number
	            System.out.println("sub_info.getOp_contact_number():" + sub_info.getOpContactNumber());
	            os.write(sub_info.getOpContactNumber().getBytes());
	//subscriber_id
	            os.writeFromLSB(sub_info.getSubscriberId(), 32);
	//sms code=10
	            System.out.println("sub_info.getSms_code():" + sub_info.getSmsCode());
	            os.writeFromLSB(sub_info.getSmsCode().length(), 8);

	            os.write(sub_info.getSmsCode().getBytes());
	//balance

	            System.out.println("sub_info.getBalance() :" + total_recharge + " TOTAL RECHARGE: " + String.valueOf(total_recharge).length());
//	            os.writeFromLSB(String.valueOf(sub_info.getBalance()).length(), 8);
//	            os.write(String.valueOf(sub_info.getBalance()).getBytes());
	            os.writeFromLSB(String.valueOf(total_recharge).length(), 8);
	            os.write(String.valueOf(total_recharge).getBytes());
	//monthly_rental

	            System.out.println("sub_info.getMonthly_rental() :" + sub_info.getMonthlyRental());
	            os.writeFromLSB(String.valueOf(sub_info.getMonthlyRental()).length(), 8);
	            os.write(String.valueOf(sub_info.getMonthlyRental()).getBytes());
	//day_per_view
	            System.out.println("sub_info.getDay_per_view():" + sub_info.getDayPerView());
	            os.writeFromLSB(String.valueOf(sub_info.getDayPerView()).length(), 8);
	            os.write(String.valueOf(sub_info.getDayPerView()).getBytes());
	//last_recharged_amount - LIVE code
	            System.out.println("sub_info.getLast_recharged_amount():" + sub_info.getLastRechargedAmount());
	            os.writeFromLSB(String.valueOf(sub_info.getLastRechargedAmount()).length(), 8);
	            os.write(String.valueOf(sub_info.getLastRechargedAmount()).getBytes());

	            /// below code for new method in 70.201
//	             System.out.println("sub_info.getLast_recharged_amount():" + total_recharge);
//	            os.writeFromLSB(String.valueOf(total_recharge).length(), 8);
//	            os.write(String.valueOf(total_recharge).getBytes());
	//last_recharge_date=4
	            System.out.println("");
	            os.writeFromLSB(begin_time, 32);
	//expiry_date=4
	            os.writeFromLSB(end_time, 32);
	//suspend_flag=1
	            os.writeFromLSB(sub_info.getSuspendFlag(), 8);
	//package_list_size=1
	            System.out.println("pack_info :" + pack_info.size());
	            os.writeFromLSB(pack_info.size(), 8);
	            for (PackageInformation pc : pack_info) {
	//product_type=1
	                System.out.println("type:" + pc.getProducttypename());
	                os.writeFromLSB(pc.getProducttype(), 8);
	//product_id=2
	                System.out.println("productid:" + pc.getCasproductid());
	                os.writeFromLSB(pc.getCasproductid(), 16);

	            }
	            System.out.println("remove size:" + remove_info.size());
	            os.writeFromLSB(remove_info.size(), 8);
	            for (PackageInformation pr : remove_info) {
	//product_type=1
	                os.writeFromLSB(pr.getProducttype(), 8);
	//product_id=2
	                os.writeFromLSB(pr.getCasproductid(), 16);
	            }

	            if (sub_info.getSuspendFlag() == 1) {
	                String[] ip_array = new String[sub_info.getIp().length()];
	                ip_array = sub_info.getIp().split("\\.");

	                for (String ip_obj : ip_array) {
	                    int ip_value = Integer.parseInt(ip_obj);
	                    System.out.println("ip:" + ip_value);
	                    os.writeFromLSB(ip_value, 8);
	                }
//	                System.out.println("last array");
	//suspend by=2
	                os.writeFromLSB(sub_info.getSuspendBy(), 16);
	//remarks length=1
	                os.writeFromLSB(sub_info.getRemarks().length(), 8);
	//remarks
	                os.write(sub_info.getRemarks().getBytes());
	            } else if (sub_type == 3) {
	//resume by=2
	                os.writeFromLSB(sub_info.getResumeBy(), 16);
	            }
	            // update date 

	            os.writeFromLSB(last_update_time, 32);
	            responce = sendCommand(os.toByteArray(), 1);
	            System.out.println("RESPONSE VC SUBSCRIPTION:" + responce);
	        } catch (Exception e) {
	            responce = e.getMessage();
	            System.out.println("Exception: vcsubscription" + e.getMessage());
	        }
	        return responce;
	    }

	    public String VCSubscription(String mso_user, String mso_pass, SubscriberInfo sub_info, List<PackageInformation> pack_info, List<PackageInformation> remove_info, int sub_type) {
	        String responce = "";
	        try {
	            System.out.println("VCSUBSCRIPTION :");
	            
	            //modified by subhaa
	            double upi_amount = sub_info.getCustomerPayAmount();
	            System.out.println("upi amount -------"+upi_amount);
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(sub_info.getLastRechargedDate());
	            int begin_time = (int) (d1.getTime() / 1000);

	            Date d2 = df1.parse(sub_info.getExpiryDate());
//	            System.out.println("EXPIRYDATE " + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            Date d3 = df1.parse(sub_info.getLastUpdatedDate());
//	            System.out.println("Last UPdated date " + d3);
	            int last_update_time = (int) (d3.getTime() / 1000);

//	            System.out.println("END TIME:" + end_time);
	            BitOutputStream os;
	            double total_recharge = sub_info.getTotalAmountRecharge();

	            if (sub_type == 1 | sub_type == 2) {
	                os = new BitOutputStream((82 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(total_recharge).length()) + (pack_info.size() * 3) + (remove_info.size() * 3) + (sub_info.getRemarks().length()))) * 8);
	//command_length=2
	                os.writeFromLSB((80 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (String.valueOf(total_recharge).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 3) + (remove_info.size() * 3) + (sub_info.getRemarks().length()))), 16);

	            } else if (sub_type == 3) {
	                os = new BitOutputStream((77 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (String.valueOf(total_recharge).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))) * 8);
	//command_length=2
	                os.writeFromLSB((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(total_recharge).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))), 16);

	            } else {
	                os = new BitOutputStream((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (sub_info.getSmsCode().length()) + (String.valueOf(total_recharge).length()) + (pack_info.size() * 3) + (remove_info.size() * 3))) * 8);
	//command_length=2
	                os.writeFromLSB((73 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(total_recharge).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 3) + (remove_info.size() * 3))), 16);
	            }

	//user name
	            os.write(mso_user.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(49, 8);
	//subcommand typp=1
	            os.writeFromLSB(sub_type, 8);
	//intend=10
//	            System.out.println("");
	System.out.println("intend to ---------------"+sub_info.getIntendTo());
	            System.out.println("sub id -------------"+sub_info.getSubscriberId());
	            int extra = 10 - sub_info.getIntendTo().length();
	            os.write(sub_info.getIntendTo().getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//smart card id=20
	            int extra_id = 20 - sub_info.getIntendId().length();
	            os.write(sub_info.getIntendId().getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//pvr support=1
	            os.writeFromLSB(sub_info.getPvr(), 8);
	//hdpvr support=1
	            os.writeFromLSB(sub_info.getHdPvr(), 8);
	//hd support=1
	            os.writeFromLSB(sub_info.getHdStatus(), 8);
	//rmn length=1
//	            System.out.println("sub_info.getRmn():" + sub_info.getRmn());
	            os.writeFromLSB(sub_info.getRmn().length(), 8);
	//rmn
	            os.write(sub_info.getRmn().getBytes());
	//toll free number len
//	            System.out.println("sub_info.getToll_free_number():" + sub_info.getToll_free_number());
	            os.writeFromLSB(sub_info.getTollFreeNumber().length(), 8);
	//tollfreenumber
	            os.write(sub_info.getTollFreeNumber().getBytes());
	//op_contact_number
//	            System.out.println("sub_info.getOp_contact_number():" + sub_info.getOp_contact_number());
	            os.write(sub_info.getOpContactNumber().getBytes());
	//subscriber_id
	            os.writeFromLSB(sub_info.getSubscriberId(), 32);
	//sms code=10
//	            System.out.println("sub_info.getSms_code():" + sub_info.getSms_code());
	            os.writeFromLSB(sub_info.getSmsCode().length(), 8);

	            os.write(sub_info.getSmsCode().getBytes());
	//balance

	            os.writeFromLSB(String.valueOf(total_recharge).length(), 8);
	            os.write(String.valueOf(total_recharge).getBytes());
	//monthly_rental

//	            System.out.println("sub_info.getMonthly_rental() :" + sub_info.getMonthly_rental());
	            os.writeFromLSB(String.valueOf(sub_info.getMonthlyRental()).length(), 8);
	            os.write(String.valueOf(sub_info.getMonthlyRental()).getBytes());
	//day_per_view
//	            System.out.println("sub_info.getDay_per_view():" + sub_info.getDay_per_view());
	            os.writeFromLSB(String.valueOf(sub_info.getDayPerView()).length(), 8);
	            os.write(String.valueOf(sub_info.getDayPerView()).getBytes());
	            //last_recharged_amount - LIVE code
	            ;
	            os.writeFromLSB(String.valueOf(total_recharge).length(), 8);
	            os.write(String.valueOf(total_recharge).getBytes());
	            
	            //for upi QR code option
//	             os.write(String.valueOf(upi_amount).getBytes());
//	            os.writeFromLSB(String.valueOf(upi_amount).length(),8);

	//last_recharge_date=4
//	            System.out.println("");
	            os.writeFromLSB(begin_time, 32);
	//expiry_date=4
	            os.writeFromLSB(end_time, 32);
	//suspend_flag=1
	            os.writeFromLSB(sub_info.getSuspendFlag(), 8);
	//package_list_size=1
//	            System.out.println("pack_info :" + pack_info.size() + " SMartcard:" + sub_info.getIntend_id());
	            os.writeFromLSB(pack_info.size(), 8);
	            for (PackageInformation pc : pack_info) {
	//product_type=1
//	                System.out.println("type:" + pc.getProduct_type_name());
	                os.writeFromLSB(pc.getProducttype(), 8);
	//product_id=2
//	                System.out.println("productid:" + pc.getCas_product_id());
	                os.writeFromLSB(pc.getCasproductid(), 16);

	            }
//	            System.out.println("remove size:" + remove_info.size());
	            os.writeFromLSB(remove_info.size(), 8);
	            for (PackageInformation pr : remove_info) {
	//product_type=1
	                os.writeFromLSB(pr.getProducttype(), 8);
	//product_id=2
	                os.writeFromLSB(pr.getCasproductid(), 16);
	            }

	            if (sub_info.getSuspendFlag() == 1) {
	                String[] ip_array = new String[sub_info.getIp().length()];
	                ip_array = sub_info.getIp().split("\\.");

	                for (String ip_obj : ip_array) {
	                    int ip_value = Integer.parseInt(ip_obj);
//	                    System.out.println("ip:" + ip_value);
	                    os.writeFromLSB(ip_value, 8);
	                }
//	                System.out.println("last array");
	//suspend by=2
	                os.writeFromLSB(sub_info.getSuspendBy(), 16);
	//remarks length=1
	                os.writeFromLSB(sub_info.getRemarks().length(), 8);
	//remarks
	                os.write(sub_info.getRemarks().getBytes());
	            } else if (sub_type == 3) {
	//resume by=2
	                os.writeFromLSB(sub_info.getResumeBy(), 16);
	            }
	            // update date 

	            os.writeFromLSB(last_update_time, 32);
//	            responce="Success";
	            responce = sendCommand(os.toByteArray(), 1);
	            System.out.println("RESPONSE VC SUBSCRIPTION:" + responce);
	        } catch (Exception e) {
	            responce = e.getMessage();
	            System.out.println("Exception: vcsubscription" + e.getMessage());
	        }
	        return responce;
	    }

	    //SMARTCARD CHANGE
	    public String smartcardChange(int castype, String smartcard, String box_id, String Replaced_intend, int change_status, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {
	        String responce = "";
	        try {
	            BitOutputStream os = new BitOutputStream((31 + (mso_userid.length()) + (mso_pass.length()) + (Replaced_intend.length()) + (box_id.length())) * 8);
	//command_length=2
	            os.writeFromLSB((29 + (mso_userid.length()) + (mso_pass.length()) + (Replaced_intend.length()) + (box_id.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(42, 8);
	//smartcard=20
	            os.write(smartcard.getBytes());
	//box id=12
	            os.writeFromLSB(change_status, 8);
	//boxid length=1
	            os.writeFromLSB(box_id.length(), 8);
	//box id
	            os.write(box_id.getBytes());
	//smartcard=20
	            os.write(Replaced_intend.getBytes());
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);
	        } catch (IOException e) {

	            responce = e.getMessage();
	            System.out.println("Exception: smartcardChange :" + e.getMessage());
	        }

	        return responce;
	    }

	    public String updatechipid(int castype, String smartcard, String box_id, String Replaced_intend, String chipid, String model, int change_status, String mso_userid, String mso_pass) throws ClassNotFoundException, IOException {
	        String responce = "";
	        try {
	            BitOutputStream os = new BitOutputStream((55 + (mso_userid.length()) + (mso_pass.length()) + (Replaced_intend.length()) + (box_id.length())) * 8);
	//command_length=2
	            os.writeFromLSB((53 + (mso_userid.length()) + (mso_pass.length()) + (Replaced_intend.length()) + (box_id.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(42, 8);
	//smartcard=20
	            os.write(smartcard.getBytes());
	//box id=12
	            os.writeFromLSB(change_status, 8);
	//boxid length=1
	            os.writeFromLSB(box_id.length(), 8);
	//box id
	            os.write(box_id.getBytes());
	//smartcard or boxid
	            os.write(Replaced_intend.getBytes());
	//chipid=20
	            os.write(chipid.getBytes());
	//model
	            os.write(model.getBytes());
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	            responce = sendCommand(os.toByteArray(), castype);
	        } catch (IOException E) {

	            responce = E.getMessage();
	            System.out.println("Exception: smartcardChange :" + E.getMessage());
	        }

	        return responce;
	    }

	    public String VCSubscription6_1_BULKREFRESH(String mso_user, String mso_pass, SubscriberInfo sub_info, List<PackageInformation> pack_info, List<PackageInformation> remove_info, int sub_type) {
	        String responce = "";
	        try {
	// System.out.println("VCSUBSCRIPTION :");
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(sub_info.getLastRechargedDate());
	            int begin_time = (int) (d1.getTime() / 1000);

	            Date d2 = df1.parse(sub_info.getExpiryDate());
	            System.out.println("EXPIRYDATE " + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            Date d3 = df1.parse(sub_info.getLastUpdatedDate());
	            System.out.println("Last UPdated date " + d3);
	            int last_update_time = (int) (d3.getTime() / 1000);

	// System.out.println("END TIME:" + end_time);
	            BitOutputStream os;
	            double total_recharge = sub_info.getTotalAmountRecharge();
	            if (sub_type == 1 | sub_type == 2) {
	                os = new BitOutputStream((82 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (pack_info.size() * 11) + (remove_info.size() * 11) + (sub_info.getRemarks().length()))) * 8);
	//command_length=2
	                os.writeFromLSB((80 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 11) + (remove_info.size() * 11) + (sub_info.getRemarks().length()))), 16);

	            } else if (sub_type == 3) {
	                os = new BitOutputStream((77 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getSmsCode().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (pack_info.size() * 11) + (remove_info.size() * 11))) * 8);
	//command_length=2
	                os.writeFromLSB((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 11) + (remove_info.size() * 11))), 16);

	            } else {
	                os = new BitOutputStream((75 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (sub_info.getSmsCode().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (pack_info.size() * 11) + (remove_info.size() * 11))) * 8);
	//command_length=2
	                os.writeFromLSB((73 + (mso_user.length() + mso_pass.length() + (String.valueOf(total_recharge).length()) + (String.valueOf(sub_info.getMonthlyRental()).length()) + (String.valueOf(sub_info.getDayPerView()).length()) + (sub_info.getTollFreeNumber().length()) + (sub_info.getRmn().length()) + (String.valueOf(sub_info.getLastRechargedAmount()).length()) + (sub_info.getSmsCode().length()) + (pack_info.size() * 11) + (remove_info.size() * 11))), 16);
	            }

	//user name
	            os.write(mso_user.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved=1
	            os.writeFromLSB(0xFF, 8);
	//command type=1
	            os.writeFromLSB(52, 8);
	//subcommand typp=1
	            os.writeFromLSB(sub_type, 8);
	//intend=10
	            System.out.println("");

	            int extra = 10 - sub_info.getIntendTo().length();
	            os.write(sub_info.getIntendTo().getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//smart card id=20
	            int extra_id = 20 - sub_info.getIntendId().length();
	            os.write(sub_info.getIntendId().getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	//pvr support=1
	            os.writeFromLSB(sub_info.getPvr(), 8);
	//hdpvr support=1
	            os.writeFromLSB(sub_info.getHdPvr(), 8);
	//hd support=1
	            os.writeFromLSB(sub_info.getHdStatus(), 8);
	//rmn length=1
	// System.out.println("sub_info.getRmn():" + sub_info.getRmn());
	            os.writeFromLSB(sub_info.getRmn().length(), 8);
	//rmn
	            os.write(sub_info.getRmn().getBytes());
	//toll free number len
	            System.out.println("sub_info.getToll_free_number():" + sub_info.getTollFreeNumber());
	            os.writeFromLSB(sub_info.getTollFreeNumber().length(), 8);
	//tollfreenumber
	            os.write(sub_info.getTollFreeNumber().getBytes());
	//op_contact_number
	            System.out.println("sub_info.getOp_contact_number():" + sub_info.getOpContactNumber());
	            os.write(sub_info.getOpContactNumber().getBytes());
	//subscriber_id
	            os.writeFromLSB(sub_info.getSubscriberId(), 32);
	//sms code=10
	            System.out.println("sub_info.getSms_code():" + sub_info.getSmsCode());
	            os.writeFromLSB(sub_info.getSmsCode().length(), 8);

	            os.write(sub_info.getSmsCode().getBytes());
	//balance

	            System.out.println("sub_info.getBalance() :" + total_recharge + " TOTAL RECHARGE: " + String.valueOf(total_recharge).length());
	// os.writeFromLSB(String.valueOf(sub_info.getBalance()).length(), 8);
	// os.write(String.valueOf(sub_info.getBalance()).getBytes());
	            os.writeFromLSB(String.valueOf(total_recharge).length(), 8);
	            os.write(String.valueOf(total_recharge).getBytes());
	//monthly_rental

	            System.out.println("sub_info.getMonthly_rental() :" + sub_info.getMonthlyRental());
	            os.writeFromLSB(String.valueOf(sub_info.getMonthlyRental()).length(), 8);
	            os.write(String.valueOf(sub_info.getMonthlyRental()).getBytes());
	//day_per_view
	            System.out.println("sub_info.getDay_per_view():" + sub_info.getDayPerView());
	            os.writeFromLSB(String.valueOf(sub_info.getDayPerView()).length(), 8);
	            os.write(String.valueOf(sub_info.getDayPerView()).getBytes());
	//last_recharged_amount
	            System.out.println("sub_info.getLast_recharged_amount():" + sub_info.getLastRechargedAmount());
	            os.writeFromLSB(String.valueOf(sub_info.getLastRechargedAmount()).length(), 8);
	            os.write(String.valueOf(sub_info.getLastRechargedAmount()).getBytes());
	//suspend_flag=1
	            os.writeFromLSB(sub_info.getSuspendFlag(), 8);
	//package_list_size=1
	            System.out.println("pack_info :" + pack_info.size());
	            os.writeFromLSB(pack_info.size(), 8);
	            for (PackageInformation pc : pack_info) {
	//product_type=1
	// System.out.println("type:" + pc.getProduct_type_name());
	                os.writeFromLSB(pc.getProducttype(), 8);
	//product_id=2
	// System.out.println("productid:" + pc.getCas_product_id());
	                os.writeFromLSB(pc.getCasproductid(), 16);

	//last_recharge_date=4
	                os.writeFromLSB(begin_time, 32);
	//expiry_date=4
	                os.writeFromLSB(end_time, 32);

	            }
	            System.out.println("remove size:" + remove_info.size());
	            os.writeFromLSB(remove_info.size(), 8);
	            for (PackageInformation pr : remove_info) {
	//product_type=1
	                os.writeFromLSB(pr.getProducttype(), 8);
	//product_id=2
	                os.writeFromLSB(pr.getCasproductid(), 16);

//	                
//	            Date d1 = df1.parse(pr.get);
//	            int begin_time = (int) (d1.getTime() / 1000);
	//
//	            Date d2 = df1.parse(sub_info.getExpiry_date());
//	            System.out.println("EXPIRYDATE " + d2);
//	            int end_time = (int) (d2.getTime() / 1000);
//	                
//	                
//	                
	//last_recharge_date=4
	                os.writeFromLSB(begin_time, 32);
	//expiry_date=4
	                os.writeFromLSB(end_time, 32);
	            }

	            if (sub_info.getSuspendFlag() == 1) {
	                String[] ip_array = new String[sub_info.getIp().length()];
	                ip_array = sub_info.getIp().split("\\.");

	                for (String ip_obj : ip_array) {
	                    int ip_value = Integer.parseInt(ip_obj);
	                    System.out.println("ip:" + ip_value);
	                    os.writeFromLSB(ip_value, 8);
	                }
	// System.out.println("last array");
	//suspend by=2
	                os.writeFromLSB(sub_info.getSuspendBy(), 16);
	//remarks length=1
	                os.writeFromLSB(sub_info.getRemarks().length(), 8);
	//remarks
	                os.write(sub_info.getRemarks().getBytes());
	            } else if (sub_type == 3) {
	//resume by=2
	                os.writeFromLSB(sub_info.getResumeBy(), 16);
	            }
	// update date 

	            os.writeFromLSB(last_update_time, 32);
	            responce = sendCommand(os.toByteArray(), 1);
	            System.out.println("RESPONSE VC SUBSCRIPTION:" + responce);
	        } catch (Exception e) {
	            responce = e.getMessage();
	            System.out.println("Exception: vcsubscription" + e.getMessage());
	        }
	        return responce;
	    }

	    public String paymentChannel(int service_id, String start_date, String end_date, String mso_userid, String mso_pass) throws Exception {
	        String result = "";
	        try {
	            System.out.println("end date ---"+end_date);
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(start_date);
	            int begin_time = (int) (d1.getTime() / 1000);

	// int boxstate = 6;
	            int boxstate = 6;
	            BitOutputStream os = new BitOutputStream((19 + (mso_userid.length()) + (mso_pass.length())) * 8);
	//command length=2
	            os.writeFromLSB((17 + (mso_userid.length()) + (mso_pass.length())), 16);
	//username
	            os.write(mso_userid.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//password
	            os.write(mso_pass.getBytes());
	//reserved
	            os.writeFromLSB(0xFF, 8);
	//commnd type=1
	            os.writeFromLSB(52, 8);

	            if (service_id != 0) {

	                DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	                Date d2 = df2.parse(end_date);
	// System.out.println(" end date:" + d2);
	                int end_time = (int) (d2.getTime() / 1000);
	//packageid=1 
	                os.writeFromLSB(service_id, 16);
	//expiry_time=4
	                os.writeFromLSB(end_time, 32);
	//start date=4
	                os.writeFromLSB(begin_time, 32);
	            }
	//reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);

	            result = sendCommand(os.toByteArray(), 1);
	        } catch (Exception e) {
	            System.out.println("Exception in Package Add API:" + e.getMessage());
	        }

	        return result;
	    }


	    public String F_CAS_PACKAGE_ADD(int castype, String Intend_id, String intend_to, List<Integer> service_list, String last_recharge_date, String expiry_date, String mso_userid, String mso_pass) {
	        String result = null;
	        try {
	            System.out.println("fcas pack add =======");
	            System.out.println(castype + " " + Intend_id + " " + intend_to + " " + service_list.size() + " " + expiry_date + " " + mso_userid + " " + mso_pass);
	            //        subscriber_pvr_info scb_pvr=
	            System.out.println("service_list:" + service_list.size());
	            SubscriberPvrInfo p = c.getpvrinfo(Intend_id);
	            int pvr = p.isPvrsupport() ? 1 : 0;
	            int hdpvr = p.isHdpvrsupport() ? 1 : 0;
	            int hd = p.isHdsupport() ? 1 : 0;

//	            Date date1 = new Date();
//	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	            String curr_date = df1.format(date1);
//	            Date d1 = df1.parse(curr_date);
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d1 = df1.parse(last_recharge_date);

	            int begin_time = (int) (d1.getTime() / 1000);

	            DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d2 = df2.parse(expiry_date);
	            System.out.println("alacarte end date:" + d2);
	            int end_time = (int) (d2.getTime() / 1000);

	            int boxstate = 6;

	            BitOutputStream os = new BitOutputStream((53 + (mso_userid.length()) + (mso_pass.length()) + (service_list.size() * 2)) * 8);
	            System.out.println("001000");
	            //command length=2
	            os.writeFromLSB((51 + (mso_userid.length()) + (mso_pass.length()) + (service_list.size() * 2)), 16);
	            System.out.println("000200");
	//username
	            os.write(mso_userid.getBytes());
	            System.out.println("000300");
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            System.out.println("000400");
	            //password
	            os.write(mso_pass.getBytes());
	            System.out.println("005000");
	            //reserved
	            os.writeFromLSB(0xFF, 8);
	            System.out.println("006000");
	            //commnd type=1
	            os.writeFromLSB(54, 8);
	            System.out.println("000700");
	            //intend=10
	            int extra = 10 - intend_to.length();
	            System.out.println("008000");
	            os.write(intend_to.getBytes());
	            for (int i = 0; i < extra; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            System.out.println("009000");
	            //box state=1
	            os.writeFromLSB(boxstate, 8);
	            System.out.println("000100");
	            //smart card id=20
	            int extra_id = 20 - Intend_id.length();
	            os.write(Intend_id.getBytes());
	            for (int i = 0; i < extra_id; i++) {
	                os.writeFromLSB(0x00, 8);
	            }
	            System.out.println("0011000");
	            //pvr support=1
	            os.writeFromLSB(pvr, 8);
	            //hdpvr support=1
	            os.writeFromLSB(hdpvr, 8);
	            System.out.println("0001200");
	            //hd support=1
	            os.writeFromLSB(hd, 8);
	            //start date=4
	            os.writeFromLSB(begin_time, 32);
	            System.out.println("0001300");
	            //expiry_time=4
	            os.writeFromLSB(end_time, 32);
	            //service list=2
	            os.writeFromLSB(service_list.size(), 16);
	            for (int arr : service_list) {
	                //packageid=1
	                os.writeFromLSB(arr, 16);
	            }
	            System.out.println("0001400");
	            //reserved=4
	            os.writeFromLSB(0xFFFFFFFF, 32);
	//result="Success";
	            result = sendCommand(os.toByteArray(), castype);
	            System.out.println("CAS RESPONSE: " + result);
	        } catch (Exception e) {
	            result = e.getMessage();
	            System.out.println(e.getMessage());
	        }
	        return result;
	    }
	}

	

