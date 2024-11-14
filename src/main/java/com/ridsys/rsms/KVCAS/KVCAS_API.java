package com.ridsys.rsms.KVCAS;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.property.access.internal.PropertyAccessStrategyIndexBackRefImpl;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.comm.Dateformat;
@Service
public class KVCAS_API {
	 GenerateStreamKVCAS gj = new GenerateStreamKVCAS();

	    public String add_device(int deviceid, int stbid, int operator_id) {
	        String responce = "";
	        try {
	            System.out.println("add_device CALLING :" + deviceid);

	            responce = gj.add_device(deviceid, stbid, operator_id);
	            System.out.println("add_device response:" + responce);
	            String res_code = responce;
	            if (res_code.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {

	                responce = responce;
	            }

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_device in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_entitle(int device_id, List<PackageInformation> productlist, String end_time) {
	        String responce = "";
	        try {
	            int st_date = getCurrentTime();
	            int end_date = getDateInInt(end_time);
	            String add_entitle_responce = gj.add_entitlement(device_id, productlist, st_date, end_date);
	            String res_code = add_entitle_responce;
	            if (res_code.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = res_code;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_entitle in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String disable_device(int device_id) {
	        String responce = "";
	        //disable_device command
	        try {
	            String disable_device = gj.disable_device(device_id);
	            if (disable_device.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = disable_device;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at disable_device in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String refresh_entitlement(int device_id) {
	        String responce = "";
	        //refresh_entitlement
	        try {

	            String refresh_entitlement = gj.refresh_entitlement(device_id);

	            if (refresh_entitlement.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = refresh_entitlement;
	            }

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at refresh_entitlement in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_entitlement(int device_id, int product_id) {
	        String responce = "";
	        //delete_entitlement command
	        try {
	            String delete_entitlement = gj.delete_entitlement(device_id, product_id);
	            if (delete_entitlement.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = delete_entitlement;
	            }

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at delete_entitlement in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_all_entitle(int device_id) {// deactivation

	        String responce = "";
	        try {

	            String delete_entitlement = gj.delete_all_entitlements(device_id);
	            if (delete_entitlement.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = delete_entitlement;
	            }

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at delete_all_entitle in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String suspend_entitlement(int device_id) {
	        String responce = "";
	        //suspend_entitlement command
	        try {

	            String suspend_entitlement = gj.suspend_entitlement(device_id);
	            if (suspend_entitlement.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = suspend_entitlement;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at suspend_entitlement in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String resume_entitlement(int device_id) {
	        String responce = "";
	        //resume_entitlement command
	        try {

	            String resume_entitlement = gj.resume_entitlement(device_id);

	            if (resume_entitlement.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = resume_entitlement;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at resume_entitlement in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String rest_PIN(int device_id) {
	        String responce = "";
	        //rest_PIN
	        try {

	            String rest_PIN = gj.rest_PIN(device_id);

	            if (rest_PIN.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = rest_PIN;
	            }

	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at rest_PIN in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String pvr_control(int device_id) {
	        String responce = "";
	        //pvr_control
	        try {

	            String pvr_control = gj.pvr_control(device_id);
	            if (pvr_control.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = pvr_control;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at pvr_control in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String send_device_message(int intend_to, int id, int program, int force_displaying, int duration, int font_size, String font_color, String background_color, int background_transparent, String content) {
	        String responce = "";
	        //send_device_message command
	        try {
	            List programs = new ArrayList<>();
	            if (program != 0) {
	                programs.add(program);
	            }
	            String send_device_message = gj.send_device_message(intend_to, id, programs, force_displaying, duration, font_size,
	                    font_color, background_color, background_transparent, content);
	            if (send_device_message.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = send_device_message;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at send_device_message in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_device_message(int intend_id, int intend_to) {
	        String responce = "";
	        //delete_device_message
	        try {
	            String delete_device_message = gj.delete_device_message(intend_id, intend_to);

	            if (delete_device_message.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = delete_device_message;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_blacklist in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String email(int mail_id, int intend_to, int id, String end_time, String mail_title, String mail_content, String mail_tail) {
	        String responce = "";
	        //email
	        try {
	            int e_time = getTimeInInt(end_time);

	            String email = gj.email(mail_id, intend_to, id, e_time, mail_title, mail_content, mail_tail);
	            if (email.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = email;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at email in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String device_fingerprint(int intend_to, int id, int duration, int repetition, int interval, int font_size, int x_pos, int y_pos, String font_color, String background_color, int background_transparent, int force, int display_mode) {
	        String responce = "";
	        //device_fingerprint
	        try {
	            String device_fingerprint = gj.device_fingerprint(intend_to, id, duration, repetition, interval, font_size, x_pos, y_pos, font_color, background_color, background_transparent, force, display_mode);
	            if (device_fingerprint.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = device_fingerprint;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at device_fingerprint in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_blacklist(int device_id) {
	        String responce = "";
	        //add_blacklist
	        try {
	            String add_blacklist = gj.add_blacklist(device_id);

	            if (add_blacklist.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = add_blacklist;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_blacklist in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_scroll_caption(int id, int intend_to, int program, String end_date,
	            int time_gap, String position, String font_color, String background_color, String content, int scroll_id) {
	        String responce = "";
	        //add_scroll_caption
	        try {
	            List programs = new ArrayList();
	            if (program != 0) {
	                programs.add(program);
	            }

	            String start_date = String.valueOf(Dateformat.getcurrentdate());

	            String st_date = getDateInString(start_date);
	            String ed_date = getDateInString(end_date);

	            String time_range = getTimeRange(start_date, end_date);

	            String add_scroll_caption = gj.add_scroll_caption(programs, id, intend_to, st_date, ed_date, time_range,
	                    time_gap, position, font_color, background_color, content, scroll_id);

	            if (add_scroll_caption.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = add_scroll_caption;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_scroll_caption in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_scroll_caption(int scroll_id) {
	        String responce = "";
	        try {

	            String delete_scroll_caption = gj.delete_scroll_caption(scroll_id);
	            if (delete_scroll_caption.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = delete_scroll_caption;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at delete_scroll_caption in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }

	//Date_format_method
	    private String getDateInString(String date) {
	        String Stringdate = "";
	        try {
	            String pattern = "yyyyMMdd";
	            DateFormat df = new SimpleDateFormat(pattern);
	            Date format = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy").parse(date);
	            Stringdate = df.format(format);
	        } catch (Exception e) {
	            System.out.println("Exception in current time:" + e.getMessage());
	        }
	        return Stringdate;
	    }

	    private int getTimeInInt(String date) {
	        int time = 0;
	        try {
	            DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d2 = df2.parse(date);
	            System.out.println(" end date:" + d2);
	            time = (int) (d2.getTime() / 1000);
	        } catch (Exception e) {
	            System.out.println("Exception at getDateInInt:" + e.getMessage());
	        }
	        return time;
	    }

	    private int getDateInInt(String date) {
	        int time = 0;
	        try {
	            DateFormat df2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            Date d2 = df2.parse(date);
	            System.out.println(" end date:" + d2);
	            time = (int) (d2.getTime() / 1000);
	        } catch (Exception e) {
	            System.out.println("Exception at getDateInInt:" + e.getMessage());
	        }
	        return time;
	    }

	    private int getCurrentTime() {
	        int st_time = 0;
	        try {
	            Date date1 = new Date();
	            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            String curr_date = df1.format(date1);
	            Date d1 = df1.parse(curr_date);
	            st_time = (int) (d1.getTime() / 1000);
	        } catch (Exception e) {
	            System.out.println("Exception in current time:" + e.getMessage());
	        }
	        return st_time;
	    }

	    private Date getCurrentDate() {
	        java.util.Date date = null;
	        try {
	            long millis = System.currentTimeMillis();
	            date = new java.util.Date(millis);
	            System.out.println(date);
	        } catch (Exception e) {
	            System.out.println("Exception in current time:" + e.getMessage());
	        }
	        return date;
	    }

	    public String getTimeRange(String start_date, String end_date) {
	        String time_range = "";
	        try {

	            String pattern = "yyyy-MM-dd HH:mm:ss";
	            DateFormat df = new SimpleDateFormat(pattern);
	            Date sss = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy").parse(start_date);
	            Date eee = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy").parse(end_date);
	            String s_date = df.format(sss);
	            String e_date = df.format(eee);

//	            StringTokenizer tk1 = new StringTokenizer(s_date);
//	            StringTokenizer tk2 = new StringTokenizer(e_date);
//	            String date1 = tk1.nextToken(); // <--- yyyy-mm-dd
//	            String time1 = tk1.nextToken(); // <--- hh:mm:ss
//	            String date2 = tk2.nextToken(); // <--- yyyy-mm-dd
//	            String time2 = tk2.nextToken(); // <--- hh:mm:ss
//
//	            String[] sp1 = time1.split(":");
//	            for (int i = 0; i < sp1.length - 1; i++) {
//	                time_range += sp1[i];
//	            }
//
//	            String[] sp2 = time2.split(":");
//	            for (int i = 0; i < sp2.length - 1; i++) {
//	                time_range += sp2[i];
//	            }
//
//	            System.out.println("time range:" + time_range);
	        } catch (Exception e) {
	            System.out.println("Exception in time range:" + e.getMessage());
	        }
	        return time_range;
	    }

	    public String add_product(int device_id, List<Integer> productlist, String end_time) {
	        String responce = "";
	        try {
	            int st_date = getCurrentTime();
	            int end_date = getDateInInt(end_time);
	            String add_entitle_responce = gj.add_produt(device_id, productlist, st_date, end_date);
	            String res_code = add_entitle_responce;
	            if (res_code.equalsIgnoreCase("OK")) {
	                responce = "Success";
	            } else {
	                responce = res_code;
	            }
	        } catch (Exception e) {
	            responce += e.getMessage();
	            System.out.println("Exception at add_entitle in KV_CAS_API class: " + e.getMessage());
	        }
	        return responce;
	    }
	}

