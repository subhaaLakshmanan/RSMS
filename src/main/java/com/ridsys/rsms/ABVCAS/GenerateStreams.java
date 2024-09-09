package com.ridsys.rsms.ABVCAS;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URL;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.RCAS.BitOutputStream;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
@Component
public class GenerateStreams {
	@Autowired
	 CommonClass obj;
	 String smsid = "";
	    String casid = "";
	    String commlinkid = "";
//	    common_class obj = new common_class();

//	    master_setting m = obj.get_server_ip(3);//  set abv cas  type =3
	    String ip = "192.168.2.202";
	    int port = 2202;
	    BitOutputStream os=new BitOutputStream();

	    //command type=1
	    public String ConnectionRequest(int smsid) throws IOException {
	        String responce = "";

	        BitOutputStream os = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x01, 8);
	        //command length=2
	        os.writeFromLSB(5, 16);
	        //SMS Provider unique id=4
	        os.writeFromLSB(0x0302010, 32);
	        //reserved=1
	        os.writeFromLSB(0xFF, 8);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=2
	    public String ConnectionStatus(String sms_id, String cas_id, String comm_linkid) throws IOException {

//	        int smsid=Integer.parseInt(sms_id,16);
//	        int casid=Integer.parseInt(cas_id,16);
//	        int commlinkid=Integer.parseInt(comm_linkid,16);
	        String responce = "";

	        BitOutputStream os = new BitOutputStream(13 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x02, 8);
	        //command length=2
	        os.writeFromLSB(9, 16);
	        //smsid=4
	        os.write(sms_id.getBytes());
	        //casid=4
	        os.write(cas_id.getBytes());
	        //commlink id=1
	        os.write(comm_linkid.getBytes());

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	      public String InsertSTBBlacklist(String box_id) {
	        String responce = "";

	        try {

	            responce = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n"
	                    + "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">\n"
	                    + "  <soap:Body>\n"
	                    + "    <InsertSTBBlacklist xmlns=\"http://www.ABVTC.com/WebServices/\">\n"
	                    + "      <BlacklistSTB>" + box_id + "</BlacklistSTB>\n"
	                    + "    </InsertSTBBlacklist>\n"
	                    + "  </soap:Body>\n"
	                    + "</soap:Envelope>";
	            
	            System.out.println("Input:"+responce);
	            
	            responce=post(responce, "InsertSTBBlacklistResult");

	        } catch (Exception e) {
	            System.out.println("EXception at InsertSTBBlacklist:" + e.getMessage());
	        }

	        return responce;
	    }
	      
	        public String post(String xml,String tag) {
	        String responce = "";
	        try {
//	            String url = "http://192.168.75.196:80/ABVCABlacklist/Service.asmx";
	            String url = "http://192.168.1.90:80/ABVCABlacklist/Service.asmx";
	            URL obj = new URL(url);
	            HttpsURLConnection con = (HttpsURLConnection) obj.openConnection();
	            con.setRequestMethod("POST");
	            con.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
	            con.setDoOutput(true);
	            DataOutputStream wr = new DataOutputStream(con.getOutputStream());
	            wr.writeBytes(xml);
	            wr.flush();
	            wr.close();
	            String responseStatus = con.getResponseMessage();
	            System.out.println(responseStatus);
	            BufferedReader in = new BufferedReader(new InputStreamReader(
	                    con.getInputStream()));
	            String inputLine;
	            StringBuffer response = new StringBuffer();
	            while ((inputLine = in.readLine()) != null) {
	                response.append(inputLine);
	            }
	            
	            
	            
	            in.close();
	            System.out.println("response:" + response.toString());
	            
//	            responce=parseResponse(response.toString(), tag);

	        } catch (Exception e) {
	        }
	        return responce;
	    }
//	 public String parseResponse(String responce_xml,String tag_name) {
//	        String responce = "";
//	        try {
//
//	            Document xmlDoc = loadXMLString(responce_xml);
//	            NodeList nodeList = xmlDoc.getElementsByTagName(tag_name);
//	            for (int i = 0; i < nodeList.getLength(); i++) {
//	                Node x = nodeList.item(i);
////	                System.out.println(nodeList.item(i).getFirstChild().getNodeValue());
//	                responce=nodeList.item(i).getFirstChild().getNodeValue();
//	            }
//
//	        } catch (Exception e) {
//	        }
//	        return responce;
//	    }
//	  public Document loadXMLString(String response) throws Exception {
//	        documentbui dbf = DocumentBuilderFactory.newInstance();
//	        DocumentBuilder db = dbf.newDocumentBuilder();
//	        InputSource is = new InputSource(new StringReader(response));
//	        return db.parse(is);
//	    }

	    //command type=3
	    public String ConnectionTesting() throws IOException {

	        String responce = "";

	        BitOutputStream os = new BitOutputStream(5 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x03, 8);
	        //command length=2
	        os.writeFromLSB(1, 16);
	        //cas to smscommunication linkid=1
	        os.writeFromLSB(0xE, 8);
//	        os.write(commlinkid.getBytes());

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=4
	    public String ConnectionClosing() throws IOException {
	        String responce = "";

	        BitOutputStream os = new BitOutputStream(5 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x04, 8);
	        //command length=2
	        os.write(commlinkid.getBytes());

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	//SCROLL
	    public String ScrollingOsd(int intend_to, String intend_id, String ppid, String message, int mess_id, int osd_duration, int osd_repi, int osd_inter, String txt_rgb, String bg_rgb, int location, int transparency, int font_size) {
	        String responce = "";
	        try {

	            if (intend_to == 1) {
	                intend_to = 0;
	            } else if (intend_to == 3) {
	                intend_to = 1;
	            } else {
	                intend_to = 2;
	            }
	            //start time
	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();
	            System.out.println("gd_rgp:" + bg_rgb);
	            bg_rgb = getColor_disply(bg_rgb);
	            System.out.println("txt_rgb:" + txt_rgb);
	            txt_rgb = getColor_disply(txt_rgb);
	            String b_rgb[] = bg_rgb.split(",");
	            String t_rgb[] = txt_rgb.split(",");
	            System.out.println("intebd_id:" + intend_id);
	            System.out.println("intend to:" + intend_to);
	            int pp_id = Integer.parseInt(ppid, 16);
	            BitOutputStream os;
	            if (intend_to == 0) {
	                os = new BitOutputStream((47 + (message.length())) * 8);
	            } else if (intend_to == 1) {
	                os = new BitOutputStream((51 + (message.length())) * 8);
	            } else {
	                os = new BitOutputStream((52 + (message.length())) * 8);
	            }
	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
	            if (intend_to == 0) {
	                os.writeFromLSB((43 + (message.length())), 16);
	            } else if (intend_to == 1) {
	                os.writeFromLSB((47 + (message.length())), 16);
	            } else {
	                os.writeFromLSB((48 + (message.length())), 16);
	            }
	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);
	            //osd type=1
	            os.writeFromLSB(0x01, 8);
	            //send by=1
	            os.writeFromLSB(intend_to, 8);
	            //unique address=5
	            if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            } else if (intend_to == 2) {
	                System.out.println("smartcard:" + intend_id);
	                String sub = new String(intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);

	            }
	            //length of osd
	            os.writeFromLSB((14 + message.length()), 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            //osd duration=2
	            System.out.println("osd duration:" + osd_duration);
	            os.writeFromLSB(osd_duration, 16);
	            //osd repetition=2
	            System.out.println(" osd_repi : " + osd_repi);
	            os.writeFromLSB(osd_repi, 16);
	            //osd interval=2
	            System.out.println("osd_inter : " + osd_inter);
	            os.writeFromLSB(osd_inter, 16);
	            //osd data length=2
	            System.out.println("messgae length :" + message.length());
	            os.writeFromLSB((message.length() + 1), 16);
	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            //data of osd
	            os.write(message.getBytes());
	            //channel tag=1 it specifies the expand data accept and removal
	            os.writeFromLSB(0x02, 8); //0x00 no expand data 0x01 expand data accept
	            //expand data size
	            os.writeFromLSB(16, 8);
	            //expand data
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            //text rgb=3

	            System.out.println("  day :" + day + "      month:" + month + "           year:" + year + "     hour  :" + hour + "  mniute :" + minute + " b_rgb:  " + b_rgb + "  t_rgb: " + t_rgb);
	            for (String b : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(b), 8);
	            }
	            //bg_rgb=3
	            for (String f : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(f), 8);
	            }
	            //display bg //always 1
	            os.writeFromLSB(1, 1);
	            //location
	            if (location == 1) {

	                os.writeFromLSB(001, 3);//top
	            } else {
	                os.writeFromLSB(011, 3);//bottom
	            }
	            //reserved
	            os.writeFromLSB(15, 4);
	            //transparency=1
	            System.out.println("transparency :" + transparency);
	            os.writeFromLSB(transparency, 8);
	            //font color=1
	            os.writeFromLSB(1, 8);
	            //bg color=1
	            os.writeFromLSB(5, 8);
	            //font size=1
	            System.out.println("font:" + font_size);
	            os.writeFromLSB(font_size, 8);
	            responce = sendCommand(os.toByteArray());

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("ABV SCROLLING EXCEPTION" + e.getMessage());
	        }
	        return responce;
	    }

	    public String getColor_disply(String color) {
	        String color_value = "";
	        if (color.contains("255,0,0")) {
	            color_value = "128,0,0";
	        } else if (color.contains("0,255,0")) {
	            color_value = "0,128,0";
	        } else if (color.contains("0,0,255")) {
	            color_value = "0,0,128";
	        } else if (color.contains("255,255,0")) {
	            color_value = "255,255,0";
	        } else if (color.contains("255,105,180")) {
	            color_value = "255,0,0";
	        } else if (color.contains("0,0,0")) {
	            color_value = "0,0,0";
	        } else if (color.contains("255,255,255")) {
	            color_value = "255,255,255";
	        }

	        return color_value;
	    }
	//OSD

	    public String NormalOsd(int intend_to, String intend_id, String ppid, String message, int mess_id, int osd_duration, int osd_repi, int osd_inter, String txt_rgb, String bg_rgb, int transparency, int font_size) {
	        String responce = "";
	        try {

	            if (intend_to == 1) {
	                intend_to = 0;
	            } else if (intend_to == 3) {
	                intend_to = 1;
	            } else {
	                intend_to = 2;
	            }
	            //start time
	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();

	            bg_rgb = getColor_disply(bg_rgb);
	            System.out.println("color bg:" + bg_rgb);
	            txt_rgb = getColor_disply(txt_rgb);
	            System.out.println("color txt:" + txt_rgb);
	            String b_rgb[] = bg_rgb.split(",");

	            String t_rgb[] = txt_rgb.split(",");

	            int pp_id = Integer.parseInt(ppid, 16);
	            BitOutputStream os;
	            if (intend_to == 0) {
	                os = new BitOutputStream((47 + (message.length())) * 8);
	            } else if (intend_to == 1) {
	                os = new BitOutputStream((51 + (message.length())) * 8);
	            } else {
	                os = new BitOutputStream((52 + (message.length())) * 8);
	            }
	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
	            if (intend_to == 0) {
	                os.writeFromLSB((43 + (message.length())), 16);
	            } else if (intend_to == 1) {
	                os.writeFromLSB((47 + (message.length())), 16);
	            } else {
	                os.writeFromLSB((48 + (message.length())), 16);
	            }
	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            System.out.println("day:" + day1);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);
	            //osd type=1
	            os.writeFromLSB(0x01, 8);
	            //send by=1
	            os.writeFromLSB(intend_to, 8);
	            //unique address=5
	            if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            } else if (intend_to == 2) {
	                String sub = new String(intend_id);
	                System.out.println("smartcard:" + intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);
	            }
	            //length of osd
	            os.writeFromLSB((14 + message.length()), 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            System.out.println("mess id:" + mess_id);
	            //osd duration=2
	            os.writeFromLSB(osd_duration, 16);
	            //osd repetition=2
	            os.writeFromLSB(osd_repi, 16);
	            //osd interval=2
	            os.writeFromLSB(osd_inter, 16);
	            //osd data length=2
	            os.writeFromLSB((message.length() + 1), 16);
	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            //data of osd
	            os.write(message.getBytes());
	            //channel tag=1 it specifies the expand data accept and removal
	            os.writeFromLSB(0x02, 8); //0x00 no expand data 0x01 expand data accept
	            //expand data size
	            os.writeFromLSB(16, 8);
	            //expand data
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            //text rgb=3
	            for (String b : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(b), 8);
	            }
	            //bg_rgb=3
	            for (String f : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(f), 8);
	            }
	            //display bg //always 1
	            os.writeFromLSB(1, 1);
	            //location
	            os.writeFromLSB(000, 3);//bottom
	            //reserved
	            os.writeFromLSB(15, 4);
	            //transparency=1
	            os.writeFromLSB(transparency, 8);
	            //font color=1
	            os.writeFromLSB(1, 8);
	            //bg color=1
	            os.writeFromLSB(5, 8);
	            //font size=1
	            os.writeFromLSB(font_size, 8);
	            responce = sendCommand(os.toByteArray());

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	        return responce;
	    }

	    public String osd(int intend_to, String intend_id, String ppid, String message, int mess_id, int osd_duration, int osd_repi, int osd_inter) throws ParseException, IOException {

	        switch (intend_to) {
	            case 1:
	                intend_to = 0;
	                break;
	            case 2:
	                intend_to = 2;
	                break;
	            case 3:
	                intend_to = 1;
	                break;
	            default:
	                break;
	        }

	        Calendar c = Calendar.getInstance();
	        c.add(Calendar.MINUTE, 5);
	        DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String expire_time = sdf.format(c.getTime());
	        System.out.println("expire_time:" + expire_time);
	        ABVCalender expire = new ABVCalender(expire_time);
	        int year1 = expire.getYear();
	        int month1 = expire.getMonth();
	        int day1 = expire.getDay();
	        int hour1 = expire.getHour();
	        int minute1 = expire.getMinute();

	        int pp_id = Integer.parseInt(ppid, 16);

	        String responce = "";

	        BitOutputStream os = null;
	        switch (intend_to) {
	            case 0:
	                os = new BitOutputStream((30 + (message.length())) * 8);
	                break;
	            case 1:
	                os = new BitOutputStream((34 + (message.length())) * 8);
	                break;
	            default:
	                os = new BitOutputStream((35 + (message.length())) * 8);
	                break;
	        }

	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //command type=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        switch (intend_to) {
	            case 0:
	                os.writeFromLSB((26 + (message.length())), 16);
	                break;
	            case 1:
	                os.writeFromLSB((30 + (message.length())), 16);
	                break;
	            default:
	                os.writeFromLSB((31 + (message.length())), 16);
	                break;
	        }

	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //osd type=1
	        os.writeFromLSB(0x01, 8);
	        //send by=1
	        os.writeFromLSB(intend_to, 8);

	        if (intend_to == 2) {
	            String sub = new String(intend_id);
	            String area_code = sub.substring(1, 5);
	            String card_no = sub.substring(7, 15);
	            int areacode = Integer.parseInt(area_code);
	            int cardno = Integer.parseInt(card_no);
	            os.writeFromLSB(areacode, 8);
	            os.writeFromLSB(cardno, 32);
	        } else if (intend_to == 1) {
	            os.writeFromLSB(Integer.parseInt(intend_id), 32);
	        }

	        //length of osd
	        os.writeFromLSB((14 + message.length()), 16);
	        //message id=4
	        os.writeFromLSB(mess_id, 32);
	        //osd duration=2
	        os.writeFromLSB(osd_duration, 16);
	        //osd repetition=2
	        os.writeFromLSB(osd_repi, 16);
	        //osd interval=2
	        os.writeFromLSB(osd_inter, 16);
	        //osd data length=2
	        os.writeFromLSB(message.length() + 1, 16);
	        //code type=1
	        os.writeFromLSB(0x12, 8);
	        //data of osd
	        os.write(message.getBytes());
	        //channel tag=1
	        os.writeFromLSB(0x00, 8);
	        
	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }
	//FINGERPRINT EMM

	    public String fingerPrintemm(int intend_to, String intend_id, String ppid, int mess_id, String xaxis, String yaxis, int duration, int repeat, int interval, String font_color, String bgcolor, int spark, String message, int fp_type, int show_type, int is_force, int transparency, int font_size, int position) throws ParseException, IOException {
	        String responce = "";
	        try {

	            if (intend_to == 0) {
	                intend_to = 0;
	            } else if (intend_to == 3) {
	                intend_to = 1;
	            } else {
	                intend_to = 2;
	            }

	            //start time
	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();
	            System.out.println("bgcolor :" + bgcolor);
	            System.out.println("font color:" + font_color);
	            bgcolor = getColor_disply(bgcolor);
	            font_color = getColor_disply(font_color);
	            String b_rgb[] = bgcolor.split(",");
	            String t_rgb[] = font_color.split(",");
	            int pp_id = Integer.parseInt(ppid, 16);
	            int x_axis = Integer.parseInt(xaxis, 16);
	            int y_axis = Integer.parseInt(yaxis, 16);
	            BitOutputStream os;
	            if (intend_to == 0) {
	                os = new BitOutputStream((61 + (message.length())) * 8);
	            } else if (intend_to == 1) {
	                os = new BitOutputStream((65 + (message.length())) * 8);
	            } else {
	                os = new BitOutputStream((66 + (message.length())) * 8);
	            }

	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
	            if (intend_to == 0) {
	                os.writeFromLSB((57 + (message.length())), 16);
	            } else if (intend_to == 1) {
	                os.writeFromLSB((61 + (message.length())), 16);
	            } else {
	                os.writeFromLSB((62 + (message.length())), 16);
	            }
	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);
	            //type=1
	            os.writeFromLSB(0x03, 8);
	            //intend to
	            System.out.println("intend to:" + intend_to);
	            os.writeFromLSB(intend_to, 8);

	            //intend id
	            if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            } else if (intend_to == 2) {
	                System.out.println("card no:" + intend_id);
	                String sub = new String(intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);

	            }
	            //0=covert 1=normal and force
	            os.writeFromLSB(fp_type, 8);
	            System.out.println("fp type:" + fp_type);

	            //finger data length=2
	            os.writeFromLSB((31 + (message.length())), 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            //current time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);

	            if (position == 0) {
	                //x axis=2
	                os.writeFromLSB(0x190, 16);
	                //y axis=2
	                os.writeFromLSB(0x12C, 16);
	            } else if (position == 1) {
	                //x axis=2
	                os.writeFromLSB(0xFFFF, 16);
	                //y axis=2
	                os.writeFromLSB(0xFFFF, 16);
	            } else {
	                //x axis=2
	                os.writeFromLSB(x_axis, 16);
	                //y axis=2
	                os.writeFromLSB(y_axis, 16);
	            }
	            //duration=2
	            os.writeFromLSB(duration, 16);
	            //repetition=2
	            os.writeFromLSB(repeat, 16);
	            //interval=2
	            os.writeFromLSB(interval, 16);
	            //fontcolor=1
	            os.writeFromLSB(1, 8);//reset for bg color
	            //bgcolor=1
	            os.writeFromLSB(3, 8);//reset for text color
	            //spark=1
	            os.writeFromLSB(spark, 8);
	            //content length=2
	            os.writeFromLSB(message.length() + 1, 16);
	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            //content
	            os.write(message.getBytes());
	            System.out.println("message:" + message);
	            //channeltag=1
	            os.writeFromLSB(0x02, 8);
	            //expand data size
	            os.writeFromLSB(12, 8);
	            //width=1
	            os.writeFromLSB(25, 8);
	            //height=1
	            os.writeFromLSB(25, 8);

	            //text rgb=3
	            for (String b : b_rgb) {

	                os.writeFromLSB(Integer.parseInt(b), 8);
	                System.out.println("rgb:" + Integer.parseInt(b));
	            }
	            //bg_rgb=3
	            for (String f : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(f), 8);
	                System.out.println("frgb:" + Integer.parseInt(f));
	            }
	            //location
	            os.writeFromLSB(2, 8);
	            //display bg
	            os.writeFromLSB(1, 1);
	            //display ua
	            if (show_type == 0) {
	                //card id show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(0, 1);
	            } else if (show_type == 1) {
	                //stb id show
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(1, 1);
	            } else if (show_type == 2) {
	                //both show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(1, 1);
	            } else {
	                //both hide
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(0, 1);
	            }

	            //is_force=1
	            os.writeFromLSB(is_force, 1);
	            //reserved=4
	            os.writeFromLSB(15, 4);

	            //transparency
	            os.writeFromLSB(transparency, 8);
	            System.out.println("trans:" + transparency);
	            //font size=1
	            os.writeFromLSB(font_size, 8);
	            System.out.println("font size:" + font_size);

	            responce = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("ABV mso finger print:" + e.getMessage());
	        }

	        return responce;
	    }

	//FINGERPRINT ECM
	    public String fingerPrintecm(int intend_to, String intend_id, String ppid, int mess_id, String xaxis, String yaxis, int duration, int repeat, int interval, String font_color, String bgcolor, int spark, String message, int fp_type, int show_type, int is_force, int transparency, int font_size, int channel_cnt, List<Integer> channel_id, int position) throws ParseException, IOException {

	        String responce = "";

	        try {

	            if (intend_to == 0) {
	                intend_to = 0;
	            } else if (intend_to == 3) {
	                intend_to = 1;
	            } else {
	                intend_to = 2;
	            }

	            //start time
	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();

	            bgcolor = getColor_disply(bgcolor);
	            font_color = getColor_disply(font_color);

	            String b_rgb[] = bgcolor.split(",");
	            String t_rgb[] = font_color.split(",");

	            int pp_id = Integer.parseInt(ppid, 16);
	            int x_axis = Integer.parseInt(xaxis, 16);
	            int y_axis = Integer.parseInt(yaxis, 16);

	            BitOutputStream os;
	            if (intend_to == 0) {
	                os = new BitOutputStream((61 + (message.length())) * 8);
	            } else if (intend_to == 1) {
	                os = new BitOutputStream((65 + (message.length())) * 8);
	            } else {
	                os = new BitOutputStream((70 + (message.length())) * 8);
	            }
	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
	            if (intend_to == 0) {
	                os.writeFromLSB((57 + (message.length())), 16);
	            } else if (intend_to == 1) {
	                os.writeFromLSB((61 + (message.length())), 16);
	            } else {
	                os.writeFromLSB((66 + (message.length())), 16);
	            }

	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);
	            //type=1
	            os.writeFromLSB(0x03, 8);
	            //intend to
	            os.writeFromLSB(0x02, 8);

	            //intend id
	            if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            } else if (intend_to == 2) {
	                String sub = new String(intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);

	            }

	            //0=covert 1=normal and force
	            os.writeFromLSB(fp_type, 8);
	            //finger data length=2
	            os.writeFromLSB((31 + (message.length())), 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            //current time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            if (position == 0) {
	                //x axis=2
	                os.writeFromLSB(0x190, 16);
	                //y axis=2
	                os.writeFromLSB(0x12C, 16);
	            } else if (position == 1) {
	                //x axis=2
	                os.writeFromLSB(0xFFFF, 16);
	                //y axis=2  
	                os.writeFromLSB(0xFFFF, 16);
	            } else {
	                //x axis=2
	                os.writeFromLSB(x_axis, 16);
	                //y axis=2
	                os.writeFromLSB(y_axis, 16);
	            }
	            //duration=2
	            os.writeFromLSB(duration, 16);
	            //repetition=2
	            os.writeFromLSB(repeat, 16);
	            //interval=2
	            os.writeFromLSB(interval, 16);
	            //fontcolor=1
	            os.writeFromLSB(1, 8);//reset for bg color
	            //bgcolor=1
	            os.writeFromLSB(3, 8);//reset for text color
	            //spark=1
	            os.writeFromLSB(spark, 8);
	            //content length=2
	            os.writeFromLSB(message.length() + 1, 16);
	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            //content
	            os.write(message.getBytes());
	            //channeltag=1
	            os.writeFromLSB(0x04, 8);
	            //channel number=2
	            os.writeFromLSB(1, 16);
	            //channel id=2
	            os.writeFromLSB(1, 16);
	            //expand data size
	            os.writeFromLSB(12, 8);
	            //width=1
	            os.writeFromLSB(25, 8);
	            //height=1
	            os.writeFromLSB(25, 8);

	            //text rgb=3
	            for (String b : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(b), 8);
	                System.out.println("rgb:" + Integer.parseInt(b));
	            }
	            //bg_rgb=3
	            for (String f : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(f), 8);
	                System.out.println("frgb:" + Integer.parseInt(f));
	            }
	            //location
	            os.writeFromLSB(2, 8);
	            //display bg
	            os.writeFromLSB(1, 1);
	            //display ua
	            if (show_type == 0) {
	                //card id show
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(1, 1);
	            } else if (show_type == 1) {
	                //stb id show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(0, 1);
	            } else if (show_type == 2) {
	                //both show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(1, 1);
	            } else {
	                //both hide
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(0, 1);
	            }

	            //is_force=1
	            os.writeFromLSB(is_force, 1);
	            //reserved=4
	            os.writeFromLSB(15, 4);
	            //transparency
	            os.writeFromLSB(transparency, 8);
	            System.out.println("trans:" + transparency);
	            //font size=1
	            os.writeFromLSB(font_size, 8);
	            System.out.println("font size:" + font_size);

	            responce = sendCommand(os.toByteArray());
	        } catch (Exception e) {
	            responce = e.getMessage();
	            System.out.println("ABV GENARATE FINGER PRINT ECM:" + e.getMessage());
	        }
	        return responce;
	    }

	    public String stb_paring(String ppid, String stbid, String smartcard) throws ParseException, IOException {

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);
	        String responce = "";
	        int pp_id = Integer.parseInt(ppid, 16);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        BitOutputStream os = new BitOutputStream((34 + (stbid.length())) * 8);
	        //protocol version=1
	        os.writeFromLSB(1, 8);
	        //command type=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        os.writeFromLSB((30 + (stbid.length())), 16);
	        //PPID=3
	        os.writeFromLSB(pp_id, 24);
	        //Expire time=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month + 1, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //mail type=1
	        os.writeFromLSB(0x07, 8);
	        //unique address=1
	        os.writeFromLSB(0x02, 8);
	        //smart card=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //expand data length
	        os.writeFromLSB((13 + (stbid.length())), 16);
	        //message id=4
	        os.writeFromLSB(0x00000011, 32);
	        //current time=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //expand data length=2
	        os.writeFromLSB((2 + (stbid.length())), 16);
	        //parameter type=1
	        os.writeFromLSB(0x01, 8);
	        //parameter length=1
	        os.writeFromLSB(stbid.length(), 8);
	        //stb id=14
	        os.write(stbid.getBytes());
	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }


	    public String osd(String smartcard, String ppid, String expi_time, String message, int mess_id, int osd_duration, int osd_repi, int osd_inter) throws ParseException, IOException {
	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(reportDate2);
	        cal2.setTime(d2);
	        int year1 = cal2.get(Calendar.YEAR);
	        System.out.println("Year:" + year1);
	        int for_year = year1 - 1980;
	        System.out.println("year:" + for_year);
	        int month1 = cal2.get(Calendar.MONTH);
	        int for_month = month1 + 1;
	        System.out.println("month:" + for_month);
	        int day1 = cal2.get(Calendar.DAY_OF_MONTH);
	        System.out.println("day:" + day1);
	        int hour1 = cal2.get(Calendar.HOUR);
	        System.out.println("hour:" + hour1);
	        int minute1 = cal2.get(Calendar.MINUTE);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        String responce = "";

	        BitOutputStream os = new BitOutputStream((35 + (message.length())) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //command type=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        os.writeFromLSB((31 + (message.length())), 16);
	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=5
	        os.writeFromLSB(day1 + 1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //osd type=1
	        os.writeFromLSB(0x01, 8);
	        //send by=1
	        os.writeFromLSB(0x02, 8);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //length of osd
	        os.writeFromLSB((14 + message.length()), 16);
	        //message id=4
	        os.writeFromLSB(mess_id, 32);
	        //osd duration=2
	        os.writeFromLSB(osd_duration, 16);
	        //osd repetition=2
	        os.writeFromLSB(osd_repi, 16);
	        //osd interval=2
	        os.writeFromLSB(osd_inter, 16);
	        //osd data length=2
	        os.writeFromLSB(message.length() + 1, 16);
	        //code type=1
	        os.writeFromLSB(0x00, 8);
	        //data of osd
	        os.write(message.getBytes());
	        //channel tag=1
	        os.writeFromLSB(0x00, 8);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    public String fingerPrint(String smartcard, String ppid, int mess_id, String xaxis, String yaxis, int duration, int repeat, int interval, int font_color, int bgcolor, int spark, String message) throws ParseException, IOException {
	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(reportDate2);
	        cal2.setTime(d2);
	        int year1 = cal2.get(Calendar.YEAR);
	        System.out.println("Year:" + year1);
	        int for_year = year1 - 1980;
	        System.out.println("year:" + for_year);
	        int month1 = cal2.get(Calendar.MONTH);
	        int for_month = month1 + 1;
	        System.out.println("month:" + for_month);
	        int day1 = cal2.get(Calendar.DAY_OF_MONTH);
	        System.out.println("day:" + day1);
	        int hour1 = cal2.get(Calendar.HOUR);
	        System.out.println("hour:" + hour1);
	        int minute1 = cal2.get(Calendar.MINUTE);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        int x_axis = Integer.parseInt(xaxis, 16);
	        int y_axis = Integer.parseInt(yaxis, 16);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream((48 + (message.length())) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //command type=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        os.writeFromLSB((44 + (message.length())), 16);
	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=5
	        os.writeFromLSB(day1 + 1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //type=1
	        os.writeFromLSB(0x03, 8);
	        //Area number
	        os.writeFromLSB(0x00, 8);

	        os.writeFromLSB(0x01, 8);

	        //finger data length=2
	        os.writeFromLSB((31 + (message.length())), 16);
	        //message id=4
	        os.writeFromLSB(mess_id, 32);
	        //current time=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //start time=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //x axis=2
	        os.writeFromLSB(x_axis, 16);
	        //y axis=2
	        os.writeFromLSB(y_axis, 16);
	        //duration=2
	        os.writeFromLSB(duration, 16);
	        //repetition=2
	        os.writeFromLSB(repeat, 16);
	        //interval=2
	        os.writeFromLSB(interval, 16);
	        //fontcolor=1
	        os.writeFromLSB(font_color, 8);
	        //bgcolor=1
	        os.writeFromLSB(bgcolor, 8);
	        //spark=1
	        os.writeFromLSB(spark, 8);
	        //content length=2
	        os.writeFromLSB(message.length() + 1, 16);
	        //code type=1
	        os.writeFromLSB(0x00, 8);
	        //content
	        os.write(message.getBytes());
	        //channeltag=1
	        os.writeFromLSB(0x00, 8);

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    public String EntitleUpdation5_5(String ppid, String smart_card, String start_date, String end_date, String expiry_date, List<Integer> link_list) throws ParseException, IOException {
//	        link_list = new ArrayList<>();
//	        link_list.add(999);

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(start_date);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(expiry_date);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        int year1 = year_end - 1980;
	        int month1 = month_end + 1;
	        System.out.println("Sdate:" + for_year + "smonth_end" + for_month + "sDAYEND" + day);
	        System.out.println("date:" + year1 + "month_end" + month1 + "DAYEND" + day_end);
//	        Calendar cal = Calendar.getInstance();
//	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da = simf.parse(start_date);
//	        cal.setTime(da);
//	        int year_begin = cal.get(Calendar.YEAR);
//	        int month_begin = cal.get(Calendar.MONTH);
//	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);
//	      
//	        Calendar cal2 = Calendar.getInstance();
//	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da_end = sim_end.parse(end_date);
//	        cal2.setTime(da_end);
//	        int year_end = cal2.get(Calendar.YEAR);
//	        int month_end = cal2.get(Calendar.MONTH);
//	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        System.out.println("areacode:" + areacode);
	        System.out.println("cardno:" + cardno);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream((28 + (link_list.size()) * 8) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x10, 8);
	        //command length=2
	        os.writeFromLSB((24 + (link_list.size()) * 8), 16);
	        //priority=1
	        os.writeFromLSB(0x40, 8);
	        //program provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
//	        //reserved=3 bit
//	        os.writeFromLSB(1, 3);
//	        //expire time specify indicator=1 bit
//	        os.writeFromLSB(1, 1);
//	        //right period count=4 bit
//	        os.writeFromLSB(1, 4);
	        os.writeFromLSB(0xF1, 8);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        for (Integer li : link_list) {
	            os.writeFromLSB(li, 16);
	            os.writeFromLSB(0x010100000, 64);
	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    public String EntitleUpdation11(String ppid, String smart_card, String start_date, String end_date, String expiry_date, List<PackageInformation> link_list) throws ParseException, IOException {
//	        link_list = new ArrayList<>();
//	        link_list.add(999);
	        System.out.println("sizeeeeeeeeeee" + link_list.size());
	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(start_date);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(expiry_date);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        int year1 = year_end - 1980;
	        int month1 = month_end + 1;
	        System.out.println("Sdate:" + for_year + "smonth_end" + for_month + "sDAYEND" + day);
	        System.out.println("date:" + year1 + "month_end" + month1 + "DAYEND" + day_end);
//	        Calendar cal = Calendar.getInstance();
//	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da = simf.parse(start_date);
//	        cal.setTime(da);
//	        int year_begin = cal.get(Calendar.YEAR);
//	        int month_begin = cal.get(Calendar.MONTH);
//	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);
//	      
//	        Calendar cal2 = Calendar.getInstance();
//	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da_end = sim_end.parse(end_date);
//	        cal2.setTime(da_end);
//	        int year_end = cal2.get(Calendar.YEAR);
//	        int month_end = cal2.get(Calendar.MONTH);
//	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        System.out.println("areacode:" + areacode);
	        System.out.println("cardno:" + cardno);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream((28 + (link_list.size()) * 8) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x10, 8);
	        //command length=2
	        os.writeFromLSB((24 + (link_list.size()) * 8), 16);
	        //priority=1
	        os.writeFromLSB(0x40, 8);
	        //program provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
//	        //reserved=3 bit
//	        os.writeFromLSB(1, 3);
//	        //expire time specify indicator=1 bit
//	        os.writeFromLSB(1, 1);
//	        //right period count=4 bit
//	        os.writeFromLSB(1, 4);
	        os.writeFromLSB(0xF1, 8);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        //link count=1
	        System.out.println("SIZE------" + link_list.size());
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        for (PackageInformation li : link_list) {
	            os.writeFromLSB(li.getCasproductid(), 16);
	            System.out.println("base change expiry statusCAS PRODUCT ID" + li.getCasproductid());
	            os.writeFromLSB(0x010100000, 64);
	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    public String EntitleUpdation31(String ppid, String smart_card, String start_date, String end_date, String expiry_date, int cas_id) throws ParseException, IOException {
//	        link_list = new ArrayList<>();
//	        link_list.add(999);
//	        System.out.println(cas_id.size() + "sizeeeeeeeeeee");
	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(start_date);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(expiry_date);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        int year1 = year_end - 1980;
	        int month1 = month_end + 1;
	        System.out.println("Sdate:" + for_year + "smonth_end" + for_month + "sDAYEND" + day);
	        System.out.println("date:" + year1 + "month_end" + month1 + "DAYEND" + day_end);
//	        Calendar cal = Calendar.getInstance();
//	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da = simf.parse(start_date);
//	        cal.setTime(da);
//	        int year_begin = cal.get(Calendar.YEAR);
//	        int month_begin = cal.get(Calendar.MONTH);
//	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);
//	      
//	        Calendar cal2 = Calendar.getInstance();
//	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da_end = sim_end.parse(end_date);
//	        cal2.setTime(da_end);
//	        int year_end = cal2.get(Calendar.YEAR);
//	        int month_end = cal2.get(Calendar.MONTH);
//	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        System.out.println("areacode:" + areacode);
	        System.out.println("cardno:" + cardno);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream((28 + (cas_id) * 8) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x10, 8);
	        //command length=2
	        os.writeFromLSB((24 + (cas_id) * 8), 16);
	        //priority=1
	        os.writeFromLSB(0x40, 8);
	        //program provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
//	        //reserved=3 bit
//	        os.writeFromLSB(1, 3);
//	        //expire time specify indicator=1 bit
//	        os.writeFromLSB(1, 1);
//	        //right period count=4 bit
//	        os.writeFromLSB(1, 4);
	        os.writeFromLSB(0xF1, 8);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        //link count=1
	        System.out.println("ID------" + cas_id);
	        os.writeFromLSB(cas_id, 8);
	        //link list
//	        for (PackageInfo li : cas_id) {
	        os.writeFromLSB(cas_id, 16);
	        System.out.println("base change active statusCAS PRODUCT ID" + cas_id);
	        os.writeFromLSB(0x010100000, 64);
//	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //command type=10  pass the integer and string in list
	    public String EntitleUpdation(String ppid, String smart_card, String start_date, String end_date, String expiry_date, List<PackageInformation> link_list) throws ParseException, IOException {
//	        link_list = new ArrayList<>();
//	        link_list.add(999);

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(start_date);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(expiry_date);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        int year1 = year_end - 1980;
	        int month1 = month_end + 1;
	        System.out.println("Sdate:" + for_year + "smonth_end" + for_month + "sDAYEND" + day);
	        System.out.println("date:" + year1 + "month_end" + month1 + "DAYEND" + day_end);
//	        Calendar cal = Calendar.getInstance();
//	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da = simf.parse(start_date);
//	        cal.setTime(da);
//	        int year_begin = cal.get(Calendar.YEAR);
//	        int month_begin = cal.get(Calendar.MONTH);
//	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);
//	      
//	        Calendar cal2 = Calendar.getInstance();
//	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da_end = sim_end.parse(end_date);
//	        cal2.setTime(da_end);
//	        int year_end = cal2.get(Calendar.YEAR);
//	        int month_end = cal2.get(Calendar.MONTH);
//	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        System.out.println("areacode:" + areacode);
	        System.out.println("cardno:" + cardno);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream((26 + (link_list.size()) * 10) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x10, 8);
	        //command length=2
	        os.writeFromLSB((22 + (link_list.size()) * 10), 16);
	        //priority=1
	        os.writeFromLSB(0x40, 8);
	        //program provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
//	        //reserved=3 bit
//	        os.writeFromLSB(1, 3);
//	        //expire time specify indicator=1 bit
//	        os.writeFromLSB(1, 1);
//	        //right period count=4 bit
//	        os.writeFromLSB(1, 4);
	        os.writeFromLSB(0xF1, 8);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        System.out.println("PRoduct list size:" + link_list.size());
	        for (PackageInformation li : link_list) {
	            System.out.println("alacrate prouctid:" + li.getCasproductid());
	            os.writeFromLSB(li.getCasproductid(), 16);
	            os.writeFromLSB(0x010100000, 64);
	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //command type=12
	    public String EntitlePause(String ppid, String smartcard, String start_date, String end_date, List<Integer> link_list) throws ParseException, IOException {
	        String responce = "";

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        cal1.setTime(result1);
	        int year = cal1.get(Calendar.YEAR);
	        int month = cal1.get(Calendar.MONTH);
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal = Calendar.getInstance();
	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        Date da = simf.parse(start_date);
	        cal.setTime(da);
	        int year_begin = cal.get(Calendar.YEAR);
	        int month_begin = cal.get(Calendar.MONTH);
	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);

	        Calendar cal2 = Calendar.getInstance();
	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        Date da_end = sim_end.parse(end_date);
	        cal2.setTime(da_end);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code, 16);
	        int cardno = Integer.parseInt(card_no, 16);

	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream(26 + (2 * link_list.size()) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x12, 8);
	        //command length=2
	        os.writeFromLSB(22 + (2 * link_list.size()), 16);
	        //priority=1 set as 0x40
	        os.writeFromLSB(1, 8);

	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //reserved=4 bit
	        os.writeFromLSB(1, 4);
	        //right period count=4 bit
	        os.writeFromLSB(1, 4);
	        //start date=3
	        os.writeFromLSB(day_begin, 8);
	        os.writeFromLSB(month_begin, 8);
	        os.writeFromLSB(year_begin, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month_end, 8);
	        os.writeFromLSB(year_end, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        for (int li : link_list) {
	            os.writeFromLSB(li, 16);
	        }

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=13
	    public String EntitleResuming(String ppid, String smartcard, String start_date, String end_date, List<Integer> link_list) throws ParseException, IOException {
	        String responce = "";

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        cal1.setTime(d1);

	        int year = cal1.get(Calendar.YEAR);
	        int month = cal1.get(Calendar.MONTH);
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

//	        Calendar cal = Calendar.getInstance();
//	        SimpleDateFormat simf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da = simf.parse(start_date);
//	        cal.setTime(da);
//	        int year_begin = cal.get(Calendar.YEAR);
//	        int month_begin = cal.get(Calendar.MONTH);
//	        int day_begin = cal.get(Calendar.DAY_OF_MONTH);
//	      
//	        Calendar cal2 = Calendar.getInstance();
//	        SimpleDateFormat sim_end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        Date da_end = sim_end.parse(end_date);
//	        cal2.setTime(da_end);
//	        int year_end = cal2.get(Calendar.YEAR);
//	        int month_end = cal2.get(Calendar.MONTH);
//	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code, 16);
	        int cardno = Integer.parseInt(card_no, 16);

	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream((26 + (2 * link_list.size())) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x13, 8);
	        //command length=2
	        os.writeFromLSB(22 + (2 * link_list.size()), 16);
	        //priority=1 set as 0x40
	        os.writeFromLSB(1, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //reserved=4 bit
	        os.writeFromLSB(1, 4);
	        //right period count=4 bit
	        os.writeFromLSB(1, 4);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        //end date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        for (int li : link_list) {
	            os.writeFromLSB(li, 16);
	        }

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=14
	    public String EntitleCancel(String ppid, String smartcard, String start_date, String end_date, int link_id) throws ParseException, IOException {
	        String responce = "";
	        System.out.println("entitle cancel called  ----"+smartcard+"st -"+start_date+"en --"+end_date+"link --"+link_id);
	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(start_date);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(end_date);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);
	        int year1 = year_end - 1980;
	        int month1 = month_end + 1;

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);
	        System.out.println("Sdate:" + for_year + "smonth_end" + for_month + "sDAYEND" + day);
	        System.out.println("date:" + year1 + "month_end" + month1 + "DAYEND" + day_end);
	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream(28 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x14, 8);
	        //command length=2
	        os.writeFromLSB(24, 16);
	        //priority=1 set as 0x40
	        os.writeFromLSB(0x40, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date set out
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //reserved=4 bit
	        os.writeFromLSB(1, 4);
	        //right period count=4 bit
	        os.writeFromLSB(1, 4);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        System.out.println("start date:" + day);
	        os.writeFromLSB(for_month, 8);
	        System.out.println("start month:" + for_month);
	        os.writeFromLSB(for_year, 8);
	        System.out.println("start year:" + for_year);

	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        System.out.println("end date:" + end_date);
	        os.writeFromLSB(month1, 8);
	        System.out.println("end month:" + month1);
	        os.writeFromLSB(year1, 8);
	        System.out.println("end year:" + year1);
	        //link count=1
	        os.writeFromLSB(1, 8);
	        //link list

	        os.writeFromLSB(link_id, 16);
	        System.out.println("product remove:" + link_id);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=15
	    public String EntitleEnquiry(String ppid, String smartcard, String enq_mode, List<Integer> link_list) throws IOException {
	        String responce = "";

	        int enq = Integer.parseInt(enq_mode, 16);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code, 16);
	        int cardno = Integer.parseInt(card_no, 16);

	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream(15 + (2 * link_list.size()) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x14, 8);
	        //command length=2
	        os.writeFromLSB(11 + (2 * link_list.size()), 16);
	        //priority=1
	        os.writeFromLSB(1, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //enquire mode =4 bit
	        os.writeFromLSB(0x0E, 4);
	        //reserved bit=4 bit
	        os.writeFromLSB(1, 4);
	        if (enq_mode == "0x0E") {
	            //link count=1
	            os.writeFromLSB(link_list.size(), 8);
	            for (int li : link_list) {
	                os.writeFromLSB(li, 16);
	            }
	        }

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=20
	    public String AreaEntitleUpdate(String ppid, String area_address, String start_date, String end_date, List<Integer> link_list) throws ParseException, IOException {
	        int area_add = Integer.parseInt(area_address, 16);

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int month = cal1.get(Calendar.MONTH);
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(reportDate2);
	        cal2.setTime(d2);
	        int year_end = cal2.get(Calendar.YEAR + 1);
	        int month_end = cal2.get(Calendar.MONTH);
	        int day_end = cal2.get(Calendar.DAY_OF_MONTH);


	        int pp_id = Integer.parseInt(ppid, 16);

	        String responce = "";

	        BitOutputStream os = new BitOutputStream((25 + (10 * link_list.size())) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x20, 8);
	        //length=2
	        os.writeFromLSB((21 + (10 * link_list.size())), 16);
	        //priority=1 8
	        os.writeFromLSB(1, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //area address
	        os.writeFromLSB(area_add, 32);
	        //message_date=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //right period count=1
	        os.writeFromLSB(1, 8);
	        //start date=3
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        //end date=3
	        os.writeFromLSB(day_end, 8);
	        os.writeFromLSB(month_end, 8);
	        os.writeFromLSB(year_end, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        //link list
	        for (int li : link_list) {
	            os.writeFromLSB(li, 16);
	            os.writeFromLSB(0x010100000, 64);
	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //command type=21
	    public String AreaEntitleCancel(String ppid, String area_address, String start_date, String end_date, List<Integer> link_list) throws ParseException, IOException {
	        String responce = "";

	        int area_add = Integer.parseInt(area_address, 16);

	        Calendar cal2 = Calendar.getInstance();
	        Date result2 = cal2.getTime();
	        DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate2 = df2.format(result2);
	        Date d2 = df2.parse(reportDate2);
	        cal2.setTime(d2);
	        int year1 = cal2.get(Calendar.YEAR);
	        System.out.println("Year:" + year1);
	        int for_year = year1 - 1980;
	        System.out.println("year:" + for_year);
	        int month1 = cal2.get(Calendar.MONTH);
	        int for_month = month1 + 1;
	        System.out.println("month:" + for_month);
	        int day1 = cal2.get(Calendar.DAY_OF_MONTH);
	        System.out.println("day:" + day1);
	        int hour1 = cal2.get(Calendar.HOUR);
	        System.out.println("hour:" + hour1);
	        int minute1 = cal2.get(Calendar.MINUTE);


	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream((25 + (2 * link_list.size())) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x20, 8);
	        //length=2
	        os.writeFromLSB((21 + (2 * link_list.size())), 16);
	        //priority=1 8
	        os.writeFromLSB(1, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //area address
	        os.writeFromLSB(area_add, 32);
	        //message_date=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //right period count=1
	        os.writeFromLSB(1, 8);
	        //start date=3
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        //end date=3
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(for_month + 1, 8);
	        os.writeFromLSB(for_year, 8);
	        //link count=1
	        os.writeFromLSB(link_list.size(), 8);
	        for (int li : link_list) {
	            os.writeFromLSB(li, 16);
	        }

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=22
	    public String AreaEntitleEnquiry(String ppid, String area_address, String enq_mode, List<Integer> link_list) throws IOException {
	        String responce = "";
	        int area_add = Integer.parseInt(area_address, 16);
	        int enq = Integer.parseInt(enq_mode, 16);

	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream(14 + (2 * link_list.size()) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x22, 8);
	        //length=2
	        os.writeFromLSB(10 + (2 * link_list.size()), 16);
	        //priority=1 8
	        os.writeFromLSB(1, 8);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //area address=4 
	        os.writeFromLSB(area_add, 32);
	        //enquiry mode=4 bit
	        os.writeFromLSB(enq, 4);
	        //reserved=4 bit
	        os.writeFromLSB(1, 4);
	        if (enq_mode == "0x0E") {
	            os.writeFromLSB(link_list.size(), enq);
	            for (int li : link_list) {
	                os.writeFromLSB(li, 16);
	            }
	        }

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //command type=17
	    //command type=40
	    public String smart_card_adding(String smartcard, String stb_id, String sub_name, String tel_no, String mob_no, String billadd, String insadd, String emailid, int cardtype, String id_no) throws IOException {

	        String responce = "";

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        System.out.println("areacode:" + area_code);
	        String card_no = sub.substring(7, 15);
	        System.out.println("smart card no:" + card_no);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);
	        System.out.println("smartcard:" + smartcard + "stbid:" + stb_id + "subname:" + sub_name + "telno" + tel_no + "mobil" + mob_no + "billad" + billadd + "emaiid" + emailid + "cardtype" + cardtype + "idno" + id_no);
	        //if length issue add 1 byte
	        BitOutputStream os = new BitOutputStream((43 + sub_name.length() + tel_no.length() + mob_no.length() + billadd.length() + insadd.length() + emailid.length() + id_no.length()) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x40, 8);
	        //length=2(if length issue add 1 byte)
	        os.writeFromLSB((39 + sub_name.length() + tel_no.length() + mob_no.length() + billadd.length() + insadd.length() + emailid.length() + id_no.length()), 16);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //stbid length=1
	        os.writeFromLSB(14, 8);
	        //stbid=5
	        os.write(stb_id.getBytes());
	        //customerid=6
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(0, 8);
	        os.writeFromLSB(cardno, 32);
	        //contract no=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //subscriber name length=1
	        os.writeFromLSB(sub_name.length(), 8);
	        //subscriber name
	        os.write(sub_name.getBytes());
	        //landlline telephone number length=1
	        os.writeFromLSB(tel_no.length(), 8);
	        //landline number
	        os.write(tel_no.getBytes());
	        //mobile no length=1
	        os.writeFromLSB(mob_no.length(), 8);
	        //mobile no
	        os.write(mob_no.getBytes());
	        //billing address length=1
	        os.writeFromLSB(billadd.length(), 8);
	        //billing address
	        os.write(billadd.getBytes());
	        //installation address length=1
	        os.writeFromLSB(insadd.length(), 8);
	        //installation length
	        os.write(insadd.getBytes());
	        //email id length=1
	        os.writeFromLSB(emailid.length(), 8);
	        //email id
	        os.write(emailid.getBytes());
	        //card type=1
	        os.writeFromLSB(cardtype, 8);
	        //card id length=1
	        os.writeFromLSB(id_no.length(), 8);
	        //card id no
	        System.out.println("testing1");
	        os.write(id_no.getBytes());
	        System.out.println("testing2");
	        responce = sendCommand(os.toByteArray());
	        System.out.println("testing3");
	        return responce;

	    }

	    //command type=41
	    public String smart_card_delete(String smart_card) throws IOException {
	        String responce = "";

	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        BitOutputStream os = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x41, 8);
	        //length=2
	        os.writeFromLSB(5, 16);
	        //smart card number=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=42
	    public String smart_card_transfer(String old_card, String new_card) throws IOException {
	        String responce = "";

	        String sub = new String(old_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        String sub1 = new String(new_card);
	        String area_code1 = sub1.substring(1, 5);
	        String card_no1 = sub1.substring(7, 15);
	        int areacode1 = Integer.parseInt(area_code1);
	        int cardno1 = Integer.parseInt(card_no1);

	        BitOutputStream os = new BitOutputStream(15 * 8);

	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x42, 8);
	        //length=2
	        os.writeFromLSB(11, 16);
	        //old smart card id=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //new smart card number=5
	        os.writeFromLSB(areacode1, 8);
	        os.writeFromLSB(cardno1, 32);
//	        //transfer mode=1 bit
//	        os.writeFromLSB(0, 1);
//	        //reserved bits=7 bits
//	        os.writeFromLSB(1, 7);
	        os.writeFromLSB(0x7F, 8);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }


	    //command type=43
	    public String smart_card_suspending(String smart_card) throws IOException {
	        String responce = "";

	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        BitOutputStream os = new BitOutputStream(10 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x43, 8);
	        //command length=2
	        os.writeFromLSB(6, 16);
	        //unique address=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //suspendmode and reserved bit=1
	        os.writeFromLSB(0xFF, 8);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=44
	    public String smart_card_resuming(String smart_card) throws IOException {
	        String responce = "";
	        
	        String area_code = smart_card.substring(1, 5);
	        String card_no = smart_card.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        BitOutputStream os = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x44, 8);
	        //command length=2
	        os.writeFromLSB(5, 16);
	        //smart card number=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=52
	    public String package_status(List<Integer> li) throws IOException {
	        int mode = 1;
	        String responce = "";
	        //BitOutputStream os=new BitOutputStream((6+(2*li.size()))*8);
	        BitOutputStream os = new BitOutputStream(5 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //command type=52
	        os.writeFromLSB(0x52, 8);

	        //command length=2
	        os.writeFromLSB(1, 16);
	        //mode
	        os.writeFromLSB(0, 8);

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    //command type=45
	    public String smart_card_binding(String smart_card, String stb_id, String ppid) throws IOException {
	        String responce = "";

	        String sub = smart_card;
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);
	        int pp_id = Integer.parseInt(ppid, 16);
	        System.out.println("ppid:" + pp_id);

	        BitOutputStream os = new BitOutputStream((13 + stb_id.length()) * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x45, 8);
	        //command length=2
	        os.writeFromLSB((11 + stb_id.length()), 16);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //smart card no=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //stbid length=1
	        os.writeFromLSB(stb_id.length(), 8);
	        //stbid=string length
	        os.write(stb_id.getBytes());

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=46
	    public String smart_card_unbinding(String smart_card, String ppid) throws IOException {
	        String responce = "";

	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);
	        int pp_id = Integer.parseInt(ppid, 16);
	        System.out.println("ppid_un:" + pp_id);

	        BitOutputStream os = new BitOutputStream(12 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x46, 8);
	        //command length=2
	        os.writeFromLSB(8, 16);
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //smart card=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	
	    //command type=26
	    public String remove_all_product(String smart_card) throws IOException {
	        String responce = "";

	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        BitOutputStream os = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x26, 8);
	        //command length=2
	        os.writeFromLSB(5, 16);
	        //smart card number=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    //command type=27
	    public String reauthorize_all_product(String smart_card) throws IOException {
	        String responce = "";

	        String sub = new String(smart_card);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        System.out.println("area code:" + areacode);
	        int cardno = Integer.parseInt(card_no);
	        System.out.println("cardno:" + cardno);

	        BitOutputStream os = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x27, 8);
	        //command length=2
	        os.writeFromLSB(5, 16);
	        //smart card number=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    public String smartcardEnquiry(String smartcard) throws IOException {
	        String responce = "";

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        System.out.println("area code:" + areacode);
	        int cardno = Integer.parseInt(card_no);
	        System.out.println("cardno:" + cardno);

	        BitOutputStream os = new BitOutputStream(11 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x50, 8);
	        //command length=2
	        os.writeFromLSB(7, 16);
	        //enquiry mode=1
	        os.writeFromLSB(1, 8);
	        //smart card count=1
	        os.writeFromLSB(1, 8);
	        //smart card=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    public String smartcard_status() throws IOException {
	        String responce = "";
	        BitOutputStream os = new BitOutputStream(5 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x51, 8);
	        //command length=2
	        os.writeFromLSB(1, 16);
	        //enquiry mode=1
	        os.writeFromLSB(1, 8);

	        responce = sendCommand(os.toByteArray());

	        return responce;

	    }

	    public String smartcard_pinreset(String smartcard, String ppid, String pincode) throws ParseException, IOException {
	        String responce = "";

	        Calendar cal1 = Calendar.getInstance();
	        Date result1 = cal1.getTime();
	        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String reportDate1 = df1.format(result1);
	        Date d1 = df1.parse(reportDate1);
	        cal1.setTime(d1);
	        int year = cal1.get(Calendar.YEAR);
	        int for_year = year - 1980;
	        int month = cal1.get(Calendar.MONTH);
	        int for_month = month + 1;
	        int day = cal1.get(Calendar.DAY_OF_MONTH);
	        int hour = cal1.get(Calendar.HOUR);
	        int minute = cal1.get(Calendar.MINUTE);

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode = Integer.parseInt(area_code);
	        System.out.println("area code:" + areacode);
	        int cardno = Integer.parseInt(card_no);
	        System.out.println("cardno:" + cardno);

	        int pp_id = Integer.parseInt(ppid, 16);

	        int pin = Integer.parseInt(pincode, 16);

	        BitOutputStream os = new BitOutputStream(32 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x11, 8);
	        //command length=2
	        os.writeFromLSB(0x1C, 16);
	        //command priority=2
	        os.writeFromLSB(0x40, 8);
	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //smartcard=5
	        os.writeFromLSB(areacode, 8);
	        os.writeFromLSB(cardno, 32);
	        //date of message set out=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //date of message expire=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(for_month + 1, 8);
	        os.writeFromLSB(for_year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //pincode length=1
	        os.writeFromLSB(pincode.length(), 8);

	        int extra = 8 - 2;
	        os.writeFromLSB(pin, 16);
	        for (int i = 0; i < extra; i++) {
	            os.writeFromLSB(0x00, 8);
	        }
	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	 
	    public String sendCommand_old(byte[] command) throws IOException {

	        byte[] input;
	        byte[] comm;
//	        CommonClass obj = new CommonClass();

	        Master m = obj.getmaster(3);//  set abv cas  type =3
	        String ip = m.getServerIp();//"192.168.2.202";
	        int port = Integer.parseInt(m.getServerPort());// 2202;

	        BitOutputStream os1 = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os1.writeFromLSB(0x01, 8);
	        //tag=1
	        os1.writeFromLSB(0x01, 8);
	        //command length=2
	        os1.writeFromLSB(5, 16);
	        //SMS Provider unique id=4
	        os1.writeFromLSB(0x0302010, 32);
	        //reserved=1
	        os1.writeFromLSB(0xFF, 8);
	        System.out.println("resultstream");
	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();
	        InputStream in = client_socket.getInputStream();
	        input = os1.toByteArray();
	        os.write(input);
	        System.out.println("Connnection request command");
	        List<String> arr_send = new ArrayList<String>();
	        for (byte f1 : input) {

	            String by = String.format("%02X", f1);
	            arr_send.add(by);
	            System.out.println(by);
	        }
	        System.out.println("Message Sended");
	        System.out.println("Received responce");
	        byte[] buffer = new byte[13];
	        // or 4096, or more
	        in.read(buffer);

	        List<String> arr = new ArrayList<String>();
	        for (byte f : buffer) {

	            String by1 = String.format("%02X", f);
	            arr.add(by1);
	            System.out.println(by1);
	        }
	        System.out.println("Command sended");
	        comm = os1.toByteArray();
	        os.write(command);
	        List<String> arr_send1 = new ArrayList<String>();
	        for (byte f1 : command) {

	            String by = String.format("%02X", f1);
	            arr_send1.add(by);
	            System.out.println(by);
	        }
	        in.read(buffer);
	        System.out.println("RESPONCE:(first 5 bytes)");
	        List<String> arr2 = new ArrayList<String>();
	        for (byte f1 : buffer) {

	            String by1 = String.format("%02X", f1);
	            arr2.add(by1);
	            System.out.println(by1);
	        }
	        String res;
	        String tag = arr2.get(1);
	        System.out.println("responce:" + tag);
	        if (tag.equals("E0")) //CMD success
	        {
	            res = responce_command(arr2.get(5));
	            System.out.println("responce:" + res);

	        } else if (tag.equals("E1")) //CMD error
	        {
	            String error_code = arr2.get(5);
	            res = responce_command(error_code);
	            System.out.println(" error responce :" + res);
	        } else if (tag.equals("02")) //Connection status
	        {
	            List<String> sms_id_list = arr.subList(4, 8);

	            for (String s : sms_id_list) {
	                smsid += s;
	            }
	            List<String> cas_id_list = arr.subList(8, 12);

	            for (String s : cas_id_list) {
	                casid += s;
	            }
	            commlinkid = arr.get(12);
	            System.out.println("Connection Established");
	            res = "Connection Established";
	        } else //connection testing 0x03(When receiving connection testing message)
	        {
	            //ConnectionStatus(smsid, casid, commlinkid);
	            res = "Connection Testing";
	        }

	        return res;

	    }

	    public String sendCommand(byte[] command) throws IOException {

	        byte[] input;
	        byte[] comm;
//	        CommonClass obj = new CommonClass();

	        Master m = obj.getmaster(3);//  set abv cas  type =3
	        String ip = m.getServerIp();//"192.168.2.202";
	        int port = Integer.parseInt(m.getServerPort());// 2202;

	        BitOutputStream os1 = new BitOutputStream(9 * 8);
	        //protocol version=1
	        os1.writeFromLSB(0x01, 8);
	        //tag=1
	        os1.writeFromLSB(0x01, 8);
	        //command length=2
	        os1.writeFromLSB(5, 16);
	        //SMS Provider unique id=4
	        os1.writeFromLSB(0x160f01, 32);
	        //reserved=1
	        os1.writeFromLSB(0xFF, 8);
	        System.out.println("resultstream");
	        Socket client_socket = new Socket(ip, port);
	        OutputStream os = client_socket.getOutputStream();
	        InputStream in = client_socket.getInputStream();
	        input = os1.toByteArray();
	        os.write(input);
	        System.out.println("Connnection request command");
	        List<String> arr_send = new ArrayList<String>();
	        for (byte f1 : input) {

	            String by = String.format("%02X", f1);
	            arr_send.add(by);
	            System.out.println(by);
	        }
	        System.out.println("Message Sended");
	        System.out.println("Received responce");
	        byte[] buffer = new byte[13];
	        // or 4096, or more
	        in.read(buffer);

	        List<String> arr = new ArrayList<String>();
	        for (byte f : buffer) {

	            String by1 = String.format("%02X", f);
	            arr.add(by1);
	            System.out.println(by1);
	        }
	        System.out.println("Command sended");
	        comm = os1.toByteArray();
	        os.write(command);
	        List<String> arr_send1 = new ArrayList<String>();
	        for (byte f1 : command) {

	            String by = String.format("%02X", f1);
	            arr_send1.add(by);
	            System.out.println(by);
	        }
	        in.read(buffer);
	        System.out.println("RESPONCE:(first 5 bytes)");
	        List<String> arr2 = new ArrayList<String>();
	        for (byte f1 : buffer) {

	            String by1 = String.format("%02X", f1);
	            arr2.add(by1);
	            System.out.println(by1);
	        }
	        String res;
	        String tag = arr2.get(1);
	        System.out.println("responce:" + tag);
	        if (tag.equals("E0")) //CMD success
	        {
	            res = responce_command(arr2.get(5));
	            System.out.println("responce:" + res);

	        } else if (tag.equals("E1")) //CMD error
	        {
	            String error_code = arr2.get(5);
	            res = responce_command(error_code);
	            System.out.println(" error responce :" + res);
	        } else if (tag.equals("02")) //Connection status
	        {
	            List<String> sms_id_list = arr.subList(4, 8);

	            for (String s : sms_id_list) {
	                smsid += s;
	            }
	            List<String> cas_id_list = arr.subList(8, 12);

	            for (String s : cas_id_list) {
	                casid += s;
	            }
	            commlinkid = arr.get(12);
	            System.out.println("Connection Established");
	            res = "Connection Established";
	        } else //connection testing 0x03(When receiving connection testing message)
	        {
	            //ConnectionStatus(smsid, casid, commlinkid);
	            res = "Connection Testing";
	        }

	        return res;

	    }

	    public String fingerPrintemm(int intend_to, String intend_id, String ppid, int mess_id, int duration, int repeat, int interval, String bg_rgb, String txt_rgb, int spark, String message, int fp_type, int font_size, int show_type, int is_force, int transparency, int font_color, int bg_color, boolean random) throws ParseException, IOException {
	        String responce = "";
	        try {


	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
//	        c.add(Calendar.MINUTE, 5);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();

//	        bg_rgb = getColor_disply(bg_rgb);
//	        txt_rgb = getColor_disply(txt_rgb);
	            String b_rgb[] = bg_rgb.split(",");
	            String t_rgb[] = txt_rgb.split(",");

	            int pp_id = Integer.parseInt(ppid, 16);

	            // String responce = "";
//	        BitOutputStream os = new BitOutputStream((66+(message.length())) * 8);
	            BitOutputStream os = new BitOutputStream(66 * 8);
	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
//	        os.writeFromLSB((62+(message.length())), 16);  //61
	            os.writeFromLSB(62, 16);  //61
	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);

	            //type=1
	            os.writeFromLSB(0x03, 8);

	            os.writeFromLSB(intend_to, 8);
	            font_color = getColor_disply_new(txt_rgb);

	            bg_color = getColor_disply_new(bg_rgb);
	            System.out.println("t_rgb " + txt_rgb);
	            System.out.println("b_rgb " + bg_rgb);
	            //intend_id

	            if (intend_to == 2) {
	                String sub = new String(intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);
	            } else if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            }
	            System.out.println("FP TYPE:" + fp_type);
	            //finger print type=0 covert 1 overt
	            os.writeFromLSB(fp_type, 8);

	            //finger data length=2
//	        os.writeFromLSB((31+(message.length())), 16);
	            os.writeFromLSB(31 + 13, 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            //current time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            if (random) {
	                //x axis=2
	                os.writeFromLSB(0xFFFF, 16);
	                //y axis=2
	                os.writeFromLSB(0xFFFF, 16);
	            } else {
	                int x_axis = Integer.parseInt("190", 16);
	                int y_axis = Integer.parseInt("12C", 16);
	                //x axis=2
	                os.writeFromLSB(x_axis, 16);
	                //y axis=2
	                os.writeFromLSB(y_axis, 16);
	            }

	            //duration=2
	            os.writeFromLSB(duration, 16);
	            System.out.println("duration  " + duration);
	            //repetition=2
	            os.writeFromLSB(repeat, 16);
	            System.out.println("repeat " + repeat);
	            //interval=2
	            os.writeFromLSB(interval, 16);
	            System.out.println("interval " + interval);
	            //fontcolor=1
	            os.writeFromLSB(font_color, 8);
	            System.out.println("font_color " + font_color);
	            //bgcolor=1
	            os.writeFromLSB(bg_color, 8);
	            System.out.println("bg_color " + bg_color);
	            //spark=1
	            os.writeFromLSB(spark, 8);
	            System.out.println("spark " + spark);

	            //content length=2
	            //OLD MODEL
//	        os.writeFromLSB((message.length()+1), 16);
	            //NEW MODEL as per CAS Team suggestion
	            os.writeFromLSB(1, 16);

	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            //content
//	        os.write(message.getBytes());
	            //channeltag=1
	            os.writeFromLSB(0x2, 8);

	            //expand data size=1
	            os.writeFromLSB(12, 8);
	            //size=2
	            //width=1
	            os.writeFromLSB(20, 8);
	            //height=1
	            os.writeFromLSB(20, 8);

	            //text rgb=3
	            for (String t : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(t), 8);
	                System.out.println("t(t_rgb):" + t);
	            }
	            //bg_rgb=3
	            for (String b : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(b), 8);
	                System.out.println("b(b_rgb):" + b);
	            }

	            //location
	            //old formation
//	        os.writeFromLSB(2, 8);
	            //as per cas team suggestion
	            os.writeFromLSB(0xE1, 8);

	            //display bg
	            os.writeFromLSB(1, 1);
	            //display ua
	            if (show_type == 0) {
	                //card id show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(0, 1);
	            } else if (show_type == 1) {
	                //stb id show
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(1, 1);
	            } else if (show_type == 2) {
	                //both show
	                os.writeFromLSB(1, 1);
	                os.writeFromLSB(1, 1);
	            } else {
	                //both hide
	                os.writeFromLSB(0, 1);
	                os.writeFromLSB(0, 1);
	            }
	            //is_force=1
	            os.writeFromLSB(is_force, 1);
	            //reserved=4
	            os.writeFromLSB(15, 4);
	            //transparency  
	            os.writeFromLSB(transparency, 8);
	            //font size=1
	            os.writeFromLSB(font_size, 8);
	//ipo ithu hide aprm eduthu vituran    
	            responce = sendCommand(os.toByteArray());

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("ABV mso finger print:" + e.getMessage());
	        }
	        return responce;
	    }

	    public String fingerPrintEcm(String ppid, int mess_id, int duration, int repeat, int interval, String bg_rgb, String txt_rgb, int spark, String message, int font_size, int show_type, int transparency, int font_color, int bg_color, int channel_id, boolean random) throws ParseException, IOException {
	        Date date = new Date();
	        DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String start_time = d_start.format(date);
	        ABVCalender current = new ABVCalender(start_time);
	        int year = current.getYear();
	        int month = current.getMonth();
	        int day = current.getDay();
	        int hour = current.getHour();
	        int minute = current.getMinute();

	        Calendar c = Calendar.getInstance();
	        c.add(Calendar.DAY_OF_MONTH, 2);
//	        c.add(Calendar.MINUTE, 5);
	        DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String expire_time = sdf.format(c.getTime());
	        System.out.println("expire_time:" + expire_time);
	        ABVCalender expire = new ABVCalender(expire_time);
	        int year1 = expire.getYear();
	        int month1 = expire.getMonth();
	        int day1 = expire.getDay();
	        int hour1 = expire.getHour();
	        int minute1 = expire.getMinute();

	        String b_rgb[] = bg_rgb.split(",");
	        String t_rgb[] = txt_rgb.split(",");

	        int pp_id = Integer.parseInt(ppid, 16);

	        font_color = getColor_disply_new(txt_rgb);
	        System.out.println("txt_rgb:" + txt_rgb);
	        bg_color = getColor_disply_new(bg_rgb);
	        System.out.println("bg_rgb:" + bg_rgb);

	        String responce = "";
	        BitOutputStream os = new BitOutputStream(65 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //command type=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        os.writeFromLSB(61, 16);  //61
	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);

	        //type=1
	        os.writeFromLSB(0x03, 8);

	        os.writeFromLSB(0x00, 8);
	        //intend_id
	        //ALWAYS 1 FOR ECM
	        os.writeFromLSB(1, 8);

	        //finger data length=2
	        os.writeFromLSB(35 + 13, 16);
	        //message id=4
	        os.writeFromLSB(mess_id, 32);
	        //current time=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //start time=5
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        if (random) {
	            //x axis=2
	            os.writeFromLSB(0xFFFF, 16);
	            //y axis=2
	            os.writeFromLSB(0xFFFF, 16);
	        } else {
	            int x_axis = Integer.parseInt("190", 16);
	            int y_axis = Integer.parseInt("12C", 16);
	            //x axis=2
	            os.writeFromLSB(x_axis, 16);
	            //y axis=2
	            os.writeFromLSB(y_axis, 16);
	        }
	        //duration=2
	        os.writeFromLSB(duration, 16);
	        System.out.println("duration:" + duration);
	        //repetition=2
	        os.writeFromLSB(repeat, 16);
	        System.out.println("repeat:" + repeat);
	        //interval=2
	        os.writeFromLSB(interval, 16);
	        System.out.println("interval:" + interval);
	        //fontcolor=1
	        os.writeFromLSB(font_color, 8);
	        System.out.println("font_color:" + font_color);
	        //bgcolor=1
	        os.writeFromLSB(bg_color, 8);
	        System.out.println("bg_color:" + bg_color);
	        //spark=1
	        os.writeFromLSB(spark, 8);
	        System.out.println("spark:" + spark);

	        //content length=2
	        //OLD MODEL
//	        os.writeFromLSB((message.length()+1), 16);
	        //NEW MODEL as per CAS Team suggestion
	        os.writeFromLSB(1, 16);

	        //code type=1
	        os.writeFromLSB(0x12, 8);
	        //content
//	        os.write(message.getBytes());
	        //channeltag=1
	        os.writeFromLSB(0x04, 8);

	        //CHANNEL LENGTH=2
	        os.writeFromLSB(1, 16);
	        //channel id=2
	        os.writeFromLSB(channel_id, 16);

	        //expand data size=1
	        os.writeFromLSB(12, 8);
	        //size=2
	        //width=1
	        os.writeFromLSB(20, 8);
	        //height=1
	        os.writeFromLSB(20, 8);

	        //text rgb=3
	        for (String t : t_rgb) {
	            os.writeFromLSB(Integer.parseInt(t), 8);
	            System.out.println("t(t_rgb) " + t);
	        }
	        //bg_rgb=3
	        for (String b : b_rgb) {
	            os.writeFromLSB(Integer.parseInt(b), 8);
	            System.out.println("b(b_rgb) " + b);
	        }

	        //location
	        //old formation
//	        os.writeFromLSB(2, 8);
	        //as per cas team suggestion
	        os.writeFromLSB(0xE1, 8);

	        //display bg
	        os.writeFromLSB(1, 1);
	        //display ua
	        if (show_type == 0) {
	            //card id show
	            os.writeFromLSB(1, 1);
	            os.writeFromLSB(0, 1);
	        } else if (show_type == 1) {
	            //stb id show
	            os.writeFromLSB(0, 1);
	            os.writeFromLSB(1, 1);
	        } else if (show_type == 2) {
	            //both show
	            os.writeFromLSB(1, 1);
	            os.writeFromLSB(1, 1);
	        } else {
	            //both hide
	            os.writeFromLSB(0, 1);
	            os.writeFromLSB(0, 1);
	        }
	        //is_force=1
	        os.writeFromLSB(0, 1);
	        //reserved=4
	        os.writeFromLSB(15, 4);
	        //transparency  
	        os.writeFromLSB(transparency, 8);
	        //font size=1
	        os.writeFromLSB(font_size, 8);
	//ipo ithu hide aprm eduthu vituran    
	        responce = sendCommand(os.toByteArray());

	        return responce;
	    }

	    public int getColor_disply_new(String color) {
	        int color_value = 0;
	        switch (color) {
	            case "255,255,255":
	                color_value = 0;
	                break;
	            case "192,192,192":
	                color_value = 1;
	                break;
	            case "0,255,255":
	                color_value = 2;
	                break;
	            case "0,128,128":
	                color_value = 3;
	                break;
	            case "255,0,255":
	                color_value = 4;
	                break;
	            case "128,0,128":
	                color_value = 5;
	                break;
	            case "0,0,255":
	                color_value = 6;
	                break;
	            case "0,0,128":
	                color_value = 7;
	                break;
	            case "255,255,0":
	                color_value = 8;
	                break;
	            case "128,128,0":
	                color_value = 9;
	                break;
	            case "0,255,0":
	                color_value = 10;
	                break;
	            case "0,128,0":
	                color_value = 11;
	                break;
	            case "255,0,0":
	                color_value = 12;
	                break;
	            case "128,0,0":
	                color_value = 13;
	                break;
	            case "128,128,128":
	                color_value = 14;
	                break;
	            case "0,0,0":
	                color_value = 15;
	                break;
	            default:
	                break;
	        }

	        return color_value;
	    }

	   
	
	    public String smart_card_areaChange(String smartcard, int areacode, String ppid) throws IOException {
	        String responce = "";

	        String sub = new String(smartcard);
	        String area_code = sub.substring(1, 5);
	        String card_no = sub.substring(7, 15);
	        int areacode1 = Integer.parseInt(area_code);
	        int cardno = Integer.parseInt(card_no);

	        int pp_id = Integer.parseInt(ppid, 16);

	        BitOutputStream os = new BitOutputStream(17 * 8);
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x47, 8);
	        //command length=2
	        os.writeFromLSB(0x0D, 16);
	        //ppid=3
	        os.writeFromLSB(pp_id, 24);
	        //smart card id count=1
	        os.writeFromLSB(0x01, 8);
	        //smart card id=5
	        os.writeFromLSB(areacode1, 8);
	        os.writeFromLSB(cardno, 32);
	        //area number=4
	        os.writeFromLSB(areacode, 32);

	        responce = sendCommand(os.toByteArray());

	        return responce;

	    }

	    public String responce_command(String res_code) {
	        String responce_byte = res_code;
	        System.out.println(responce_byte);
	        switch (responce_byte) {
	            case "00":
	                return "Success";
	            case "01":
	                return "Invalid message";
	            case "02":
	                return "Protocol Version not supported";
	            case "03":
	                return "Message length error";
	            case "04":
	                return "Unknown Message Type";
	            case "05":
	                return "SMS Provider Unique ID value unknown";
	            case "06":
	                return "CAS Provider ID value unknown";
	            case "07":
	                return "SMS CAS Link ID value unknown";
	            case "08":
	                return "Priority value unknown";
	            case "09":
	                return "Provider_id value unknown";
	            case "0A":
	                return "Unique_address value unknown";
	            case "0B":
	                return "Right_period_count value less than 0";
	            case "0C":
	                return "Message_date value unknown";
	            case "0D":
	                return "Expiration_date value unknown";
	            case "0E":
	                return "Right_start_date value unknown";
	            case "0F":
	                return "Right_end_date value unknown";
	            case "10":
	                return "Link_count value less than 0";
	            case "11":
	                return "Link_id value unknown";
	            case "12":
	                return "Pin_code_length value unknown";
	            case "13":
	                return "Pin code value unknown";
	            case "14":
	                return "Transfer mode value unknown";
	            case "15":
	                return "Suspend mode value unknown";
	            case "16":
	                return "Enquire mode value unknown";
	            case "17":
	                return "This card is not exit";
	            case "18":
	                return "The card is in blacklist";
	            case "19":
	                return "The card is used";
	            case "1A":
	                return "The card is paused";
	            case "1B":
	                return "The card is deleted";
	            case "1C":
	                return "Some errors from EMMG";
	            case "1D":
	                return "Some errors from ECMG";
	            case "1E":
	                return "Failed to access DB";
	            case "20":
	                return "EMMG don’t connect to ECMG, can’t to send message to ECMG";
	            case "21":
	                return "E-mail content is greater than the length of 2000 bytes";
	            case "23":
	                return "The card has been bound";
	            case "24":
	                return "STBID has been bound another smartcard";
	            case "25":
	                return "STBID is Invalid";
	            case "26":
	                return "Invalid parameters";
	            case "27":
	                return "STB is in blacklist";
	            case "28":
	                return "Error Area number";
	            case "29":
	                return "SMS message more than 200 in CAS,SMS should stop send command";
	            case "70":
	                return "Unknown error";

	            default:
	                return "Reserved";
	        }
	    }

	
	    //command type=60(for 00 mail)
	    public String mail_old(String ppid, String expiry_time, int intend_to, String message, String intend_id, String sender, String mail_title, int mess_id) throws ParseException, IOException {
	        String responce = "";

	        switch (intend_to) {
	            case 1:
	                intend_to = 0;
	                break;
	            case 3:
	                intend_to = 1;
	                break;
	            default:
	                intend_to = 2;
	                break;
	        }

	        //expire time
	        ABVCalender expire = new ABVCalender(expiry_time);
	        int year = expire.getYear();
	        int month = expire.getMonth();
	        int day = expire.getDay();
	        int hour = expire.getHour();
	        int minute = expire.getMinute();

	        //start time
	        Date date1 = new Date();
	        DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String start_time = d_start.format(date1);
	        ABVCalender current = new ABVCalender(start_time);
	        int year1 = current.getYear();
	        int month1 = current.getMonth();
	        int day1 = current.getDay();
	        int hour1 = current.getHour();
	        int minute1 = current.getMinute();

	        int pp_id = Integer.parseInt(ppid, 16);
	        BitOutputStream os;
	        if (intend_to == 0) {
	            os = new BitOutputStream((33 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	        } else if (intend_to == 1) {
	            os = new BitOutputStream((37 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	        } else {
	            os = new BitOutputStream((38 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	        }
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        if (intend_to == 0) {
	            os.writeFromLSB((29 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	        } else if (intend_to == 1) {
	            os.writeFromLSB((33 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	        } else {
	            os.writeFromLSB((34 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	        }
	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=40
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //mail type=1
	        os.writeFromLSB(0x00, 8);
	        //send to=1 
	        os.writeFromLSB(intend_to, 8);
	        //unique address=5
	        if (intend_to == 2) {
	            String sub = new String(intend_id);
	            String area_code = sub.substring(1, 5);
	            String card_no = sub.substring(7, 15);
	            int areacode = Integer.parseInt(area_code);
	            int cardno = Integer.parseInt(card_no);
	            os.writeFromLSB(areacode, 8);
	            os.writeFromLSB(cardno, 32);
	        } else if (intend_to == 1) {
	            os.writeFromLSB(Integer.parseInt(intend_id), 32);
	        }
	        //length of mail=2
	        os.writeFromLSB((17 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	        //message id=4 
	        os.writeFromLSB(mess_id, 32);
	        //date of mail=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //sender name length=3
	        os.writeFromLSB(sender.length() + 1, 8);
	        //sender name
	        os.writeFromLSB(0x12, 8);
	        os.write(sender.getBytes());
	        //mail title length=5
	        os.writeFromLSB(mail_title.length() + 1, 8);
	        //mail
	        os.writeFromLSB(0x12, 8);
	        os.write(mail_title.getBytes());
	        //mail data length=2
	        os.writeFromLSB(message.length() + 1, 16);
	        //code type=1
	        os.writeFromLSB(0x12, 8);
	        os.write(message.getBytes());
	        os.writeFromLSB(0x00, 8);
	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    public String mail(String ppid, String expiry_time, int intend_to, String message, String intend_id, String sender, String mail_title, int mess_id) throws ParseException, IOException {
	        String responce = "";

	        switch (intend_to) {
	            case 1:
	                intend_to = 0;
	                break;
	            case 2:
	                intend_to = 2;
	                break;
	            case 3:
	                intend_to = 1;
	                break;
	            default:
	                break;
	        }
	        System.out.println("intend_to" + intend_to);
	        

	        //expire time
	        ABVCalender expire = new ABVCalender(expiry_time);
	       
	        int year = expire.getYear();
	       
	        int month = expire.getMonth();
	       
	        int day = expire.getDay();
	        
	        int hour = expire.getHour();
	        
	        int minute = expire.getMinute();
	        
	        //start time
	        Date date1 = new Date();
	        DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        String start_time = d_start.format(date1);
	        System.out.println("strat time:" + start_time);
	        ABVCalender current = new ABVCalender(start_time);
	        int year1 = current.getYear();
	        int month1 = current.getMonth();
	        int day1 = current.getDay();
	        int hour1 = current.getHour();
	        int minute1 = current.getMinute();

	        int pp_id = Integer.parseInt(ppid, 16);
	        BitOutputStream os;
	       
	        switch (intend_to) {
	            case 0:
	                os = new BitOutputStream((33 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	                break;
	            case 1:
	                os = new BitOutputStream((37 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	                break;
	            default:
	                os = new BitOutputStream((38 + (message.length()) + (sender.length()) + (mail_title.length())) * 8);
	                break;
	        }
	        //protocol version=1
	        os.writeFromLSB(0x01, 8);
	        //tag=1
	        os.writeFromLSB(0x60, 8);
	        //command length=2
	        switch (intend_to) {
	            case 0:
	                os.writeFromLSB((29 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	                break;
	            case 1:
	                os.writeFromLSB((33 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	                break;
	            default:
	                System.out.println("messahe length:" + (34 + (message.length()) + (sender.length()) + (mail_title.length())));
	                os.writeFromLSB((34 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	                break;
	        }

	        //provider id=3
	        os.writeFromLSB(pp_id, 24);
	        //expire time=40
	        os.writeFromLSB(day, 8);
	        os.writeFromLSB(month, 8);
	        os.writeFromLSB(year, 8);
	        os.writeFromLSB(hour, 8);
	        os.writeFromLSB(minute, 8);
	        //mail type=1
	        os.writeFromLSB(0x00, 8);
	        //send to=1 
	        os.writeFromLSB(intend_to, 8);
	        //unique address=5

	        if (intend_to == 2) {
	            String sub = new String(intend_id);
	            String area_code = sub.substring(1, 5);
	            String card_no = sub.substring(7, 15);
	            int areacode = Integer.parseInt(area_code);
	            int cardno = Integer.parseInt(card_no);
	            os.writeFromLSB(areacode, 8);
	            os.writeFromLSB(cardno, 32);
	        } else if (intend_to == 1) {
	            os.writeFromLSB(Integer.parseInt(intend_id), 32);
	        }
	        //length of mail=2
	        os.writeFromLSB((17 + (message.length()) + (sender.length()) + (mail_title.length())), 16);
	        //message id=4 
	        os.writeFromLSB(mess_id, 32);
	        //date of mail=5
	        os.writeFromLSB(day1, 8);
	        os.writeFromLSB(month1, 8);
	        os.writeFromLSB(year1, 8);
	        os.writeFromLSB(hour1, 8);
	        os.writeFromLSB(minute1, 8);
	        //sender name length=3
	        os.writeFromLSB(sender.length() + 1, 8);
	        //sender name
	        os.writeFromLSB(0x12, 8);
	        os.write(sender.getBytes());
	        //mail title length=5
	        os.writeFromLSB(mail_title.length() + 1, 8);
	        //mail
	        os.writeFromLSB(0x12, 8);
	        os.write(mail_title.getBytes());
	        //mail data length=2
	        System.out.println("message:" + message);
	        os.writeFromLSB(message.length() + 1, 16);
	        //code type=1
	        os.writeFromLSB(0x12, 8);
	        os.write(message.getBytes());
	        os.writeFromLSB(0x00, 8);

	        System.out.println("total size:" + os.getSize());

	        responce = sendCommand(os.toByteArray());
	        return responce;
	    }

	    class ABVCalender {

	        private int day;
	        private int year;
	        private int month;
	        private int hour;
	        private int minute;
	        private int second;
	        private String dateTime;

	        public int getDay() {
	            return day;
	        }

	        public void setDay(int day) {
	            this.day = day;
	        }

	        public int getYear() {
	            return year;
	        }

	        public void setYear(int year) {
	            this.year = year;
	        }

	        public int getMonth() {
	            return month;
	        }

	        public void setMonth(int month) {
	            this.month = month;
	        }

	        public int getHour() {
	            return hour;
	        }

	        public void setHour(int hour) {
	            this.hour = hour;
	        }

	        public int getMinute() {
	            return minute;
	        }

	        public void setMinute(int minute) {
	            this.minute = minute;
	        }

	        public int getSecond() {
	            return second;
	        }

	        public void setSecond(int second) {
	            this.second = second;
	        }

	        public String getDateTime() {
	            return dateTime;
	        }

	        public void setDateTime(String dateTime) {
	            this.dateTime = dateTime;
	        }

	        public ABVCalender(String dateTime) {
	            this.dateTime = dateTime.trim();
	            String[] datetime = dateTime.split(" ");

	            String date = datetime[0];
	            String time = datetime[1];

	            String[] split_date = date.split("-");
	            String[] split_time = time.split(":");

	            this.year = (Integer.parseInt(split_date[0]) - 1980);
	            this.month = Integer.parseInt(split_date[1]);
	            this.day = Integer.parseInt(split_date[2]);

	            this.hour = Integer.parseInt(split_time[0]);
	            this.minute = Integer.parseInt(split_time[1]);
	            this.second = Integer.parseInt(split_time[2]);
	        }
	    }

	    public String ScrollingOsd_New(int intend_to, String intend_id, String ppid, String message, int mess_id, int osd_duration, int osd_repi, int osd_inter, String txt_rgb, String bg_rgb, int location, int transparency, int font_size, int font_color, int bg_color) {
	        String response = "";
	        try {

	        	System.out.println("intend_id:" + intend_id + "  Intend to :" + intend_to
						+ " PPID : " + ppid + " message:" + message + " messageid:" + mess_id + " osdduration : "
						+ osd_duration + "  osd_repi:  " + osd_repi + "  osdinter :" + osd_inter + " txtrgb :" + txt_rgb
						+ "bgrgb:" + bg_rgb + "location :" + location + "  transparency: " + transparency + " font_size :"
						+ font_size + " font_color: " + font_color + "  BG Scroll color :" + bg_color );
						
	        	
	            switch (intend_to) {
	                case 1:
	                    intend_to = 0;
	                    break;
	                case 3:
	                    intend_to = 1;
	                    break;
	                default:
	                    intend_to = 2;
	                    break;
	            }
	            //start time
	            Date date = new Date();
	            DateFormat d_start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String start_time = d_start.format(date);
	            ABVCalender current = new ABVCalender(start_time);
	            int year = current.getYear();
	            int month = current.getMonth();
	            int day = current.getDay();
	            int hour = current.getHour();
	            int minute = current.getMinute();

	            Calendar c = Calendar.getInstance();
	            c.add(Calendar.DAY_OF_MONTH, 2);
	            DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String expire_time = sdf.format(c.getTime());
	            System.out.println("expire_time:" + expire_time);
	            ABVCalender expire = new ABVCalender(expire_time);
	            int year1 = expire.getYear();
	            int month1 = expire.getMonth();
	            int day1 = expire.getDay();
	            int hour1 = expire.getHour();
	            int minute1 = expire.getMinute();
	            System.out.println("background_rgp:" + bg_rgb);
	            bg_rgb = getColor_disply(bg_rgb);
	            System.out.println("txt_rgb:" + txt_rgb);
	            txt_rgb = getColor_disply(txt_rgb);
	            String b_rgb[] = bg_rgb.split(",");
	            String t_rgb[] = txt_rgb.split(",");
	            System.out.println("intebd_id:" + intend_id+"b_rgb"+b_rgb.length);
	            System.out.println("intend to:" + intend_to+"trgb"+t_rgb.length);
	            int pp_id = Integer.parseInt(ppid, 16);
	            BitOutputStream os;
	            switch (intend_to) {
	                case 0:
	                    os = new BitOutputStream((47 + (message.length())) * 8);
	                    break;
	                case 1:
	                    os = new BitOutputStream((51 + (message.length())) * 8);
	                    break;
	                default:
	                    os = new BitOutputStream((52 + (message.length())) * 8);
	                    break;
	            }
	            //protocol version=1
	            os.writeFromLSB(0x01, 8);
	            //command type=1
	            os.writeFromLSB(0x60, 8);
	            //command length=2
	            switch (intend_to) {
	                case 0:
	                    os.writeFromLSB((43 + (message.length())), 16);
	                    break;
	                case 1:
	                    os.writeFromLSB((47 + (message.length())), 16);
	                    break;
	                default:
	                    os.writeFromLSB((48 + (message.length())), 16);
	                    break;
	            }
	            //ppid=3
	            os.writeFromLSB(pp_id, 24);
	            //expire time=5
	            os.writeFromLSB(day1, 8);
	            os.writeFromLSB(month1, 8);
	            os.writeFromLSB(year1, 8);
	            os.writeFromLSB(hour1, 8);
	            os.writeFromLSB(minute1, 8);
	            //osd type=1
	            os.writeFromLSB(0x01, 8);
	            //send by=1
	            os.writeFromLSB(intend_to, 8);
	            //unique address=5
	            if (intend_to == 1) {
	                os.writeFromLSB(Integer.parseInt(intend_id), 32);
	            } else if (intend_to == 2) {
	                System.out.println("smartcard:" + intend_id);
	                String sub = new String(intend_id);
	                String area_code = sub.substring(1, 5);
	                String card_no = sub.substring(7, 15);
	                int areacode = Integer.parseInt(area_code);
	                int cardno = Integer.parseInt(card_no);
	                os.writeFromLSB(areacode, 8);
	                os.writeFromLSB(cardno, 32);

	            }
	            font_color = getColor_disply_new(txt_rgb);
	            bg_color = getColor_disply_new(bg_rgb);
	            //length of osd
	            os.writeFromLSB((14 + 17 + message.length()), 16);
	            //message id=4
	            os.writeFromLSB(mess_id, 32);
	            //osd duration=2
	            System.out.println("osd duration:" + osd_duration);
	            os.writeFromLSB(osd_duration, 16);
	            //osd repetition=2
	            System.out.println(" osd_repi : " + osd_repi);
	            os.writeFromLSB(osd_repi, 16);
	            //osd interval=2
	            System.out.println("osd_inter : " + osd_inter);
	            os.writeFromLSB(osd_inter, 16);
	            //osd data length=2
	            System.out.println("messgae length :" + message.length());
	            os.writeFromLSB((message.length() + 1), 16);
	            //code type=1
	            os.writeFromLSB(0x12, 8);
	            System.out.println("testing transparency"+message);
	            //data of osd
	            os.write(message.getBytes());
	            //channel tag=1 it specifies the expand data accept and removal
	            os.writeFromLSB(0x02, 8); //0x00 no expand data 0x01 expand data accept
	            //expand data size
	            os.writeFromLSB(16, 8);
	            //expand data
	            //start time=5
	            os.writeFromLSB(day, 8);
	            os.writeFromLSB(month, 8);
	            os.writeFromLSB(year, 8);
	            os.writeFromLSB(hour, 8);
	            os.writeFromLSB(minute, 8);
	            System.out.println("testing b_rgb"+b_rgb);
	            System.out.println("testing t_rgb"+t_rgb);
	            System.out.println("location:"+location);
	            System.out.println("testing transparency"+transparency+"fontcolor:"+font_color+"bgcolor:"+bg_color+"fontsize:"+font_size);
	            //text rgb=3
	            for (String t : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(t), 8);
	            }
	            System.out.println("testinng1");
	            //bg_rgb=3
	            for (String b : b_rgb) {
	                os.writeFromLSB(Integer.parseInt(b), 8);
	            }
	            System.out.println("testinng2");
	            //bg_rgb=3
	            for (String f : t_rgb) {
	                os.writeFromLSB(Integer.parseInt(f), 8);
	            }
	            System.out.println("testinng3");
	            //display bg //always 1
	            os.writeFromLSB(1, 1);
	            //location
	            System.out.println("testinng4");
	            if (location == 1) {

	                os.writeFromLSB(001, 3);//top
	            } else {
	                os.writeFromLSB(100, 3);//bottom
	            }
	           
	            //reserved
	            os.writeFromLSB(15, 4);
	            //transparency=1
	            System.out.println("transparency :" + transparency);
	            os.writeFromLSB(transparency, 8);
	            //font color=1
	            os.writeFromLSB(font_color, 8);
	            System.out.println("font_color:" + font_color);
	            //bg color=1
	            os.writeFromLSB(bg_color, 8);
	            System.out.println("bg_color:" + bg_color);
	            //font size=1
	            System.out.println("font:" + font_size);
	            os.writeFromLSB(font_size, 8);
	//ipo ithu hide aprm eduthu vituran       
	            System.out.println("testing before sendcommand");
	            response = sendCommand(os.toByteArray());
System.out.println("response"+response);
	        } catch (Exception e) {
	            response += e.getMessage();
	            System.out.println("ABV SCROLLING EXCEPTION:" + e.getMessage());
	        }
	        return response;
	    }

	}


