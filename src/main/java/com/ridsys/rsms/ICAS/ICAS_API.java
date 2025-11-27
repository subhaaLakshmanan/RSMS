package com.ridsys.rsms.ICAS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.service.ProductTypeService;
@Service
public class ICAS_API {
	@Autowired
	CommonClass c;
	@Autowired
	GenerateStreamICAS gj;
	@Autowired
	ProductTypeService pt;
	 
	    String URL;
	    String responce;
	    

	    private Master IpPort() {
	        Master object = new Master();
	        try {
	            object = c.getmaster(pt.icastype);
	        } catch (Exception e) {
	            System.out.println("Exception at IpPort: " + e.getMessage());
	        }
	        return object;
	    }

	    //SMARTCARD ALLOCATION
	    public String enableStb(String stb) {
	        String result = "";
	        try {
	            Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableStb";
	            System.out.println("URL: " + URL);
	            responce = gj.enableStb(stb, URL);
	            result = responce;
	            System.out.println("Responce of enableStb:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableStb: " + e.getMessage());
	        }
	        return result;
	    }

	    //SMARTCARD DEALLOCATION
	    public String disableStb(String stb_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/disableStb";
	            responce = gj.disableStb(stb_id, URL);
	            result = responce;
	            System.out.println("Responce of Enable stb:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at disableStb: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableRegion(String region_name, String pin) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableRegion";
	            responce = gj.enableRegion(region_name, pin, URL);
	            result = responce;
	            System.out.println("Responce of Enable Region:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableRegion: " + e.getMessage());
	        }
	        return result;
	    }

	    public String disableRegion(String region_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/disableRegion";
	            responce = gj.disableRegion(region_id, URL);
	            result = responce;
	            System.out.println("Responce of disableRegion:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at disableRegion: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableGroup(String group_name) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableGroup";
	            responce = gj.enableGroup(group_name, URL);
	            result = responce;
	            System.out.println("Responce of enableGroup:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableGroup: " + e.getMessage());
	        }
	        return result;
	    }

	    public String disableGroup(String group_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/disableGroup";
	            responce = gj.disableGroup(group_id, URL);
	            result = responce;
	            System.out.println("Responce of disableGroup:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at disableGroup: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableUser(String customer_no, String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableUser";
	            responce = gj.enableUser(customer_no, first_name, last_name, stb_no, mobile_no, region_pin, group_id, URL);
	            result = responce;
	            System.out.println("Responce of enableUser:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableUser: " + e.getMessage());
	        }
	        return result;
	    }

	    public String accountInformation(String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id, String operator_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/accountInformation";
	            responce = gj.accountInformation(first_name, last_name, stb_no, mobile_no, region_pin, group_id, operator_id, URL);
	            result = responce;
	            System.out.println("Responce of enableUser:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at accountInformation: " + e.getMessage());
	        }
	        return result;
	    }

	    public String disableUser(String user_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/disableUser";
	            responce = gj.disableUser(user_id, URL);
	            result = responce;
	            System.out.println("Responce of disableUser:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at disableUser: " + e.getMessage());
	        }
	        return result;
	    }

	    public String updateUser(String user_id, String customer_no, String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id, String is_enabled) {
	        String result = "";
	        try {
	            System.out.println("updateUser: " + user_id + " " + customer_no + " " + first_name + " " + last_name + " " + stb_no + " " + mobile_no + " " + region_pin + " " + group_id + " " + is_enabled);
	            Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/updateUser";
	            System.out.println(URL);
	            responce = gj.updateUser(user_id, customer_no, first_name, last_name, stb_no, mobile_no, region_pin, group_id, is_enabled, URL);
	            result = responce;
	            System.out.println("Responce of updateUser:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at updateUser: " + e.getMessage());
	        }
	        return result;
	    }

	    public String unpairUser(String user_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/unpairUser";
	            responce = gj.unpairUser(user_id, URL);
	            result = responce;
	            System.out.println("Responce of unpairUser:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at unpairUser: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableSTBActivation(String stb_no, String chip_no) {
	        String result = "";
	        try {

	            //String chip_no = "AFCE6DB97D5FE218";  //16 chars
	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableSTBActivation";
	            responce = gj.enableSTBActivation(stb_no, chip_no, URL);
	            result = responce;
	            System.out.println("Responce of enableSTBActivation:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableSTBActivation: " + e.getMessage());
	        }
	        return result;
	    }

	    public String EMMFingerPrint(int target_level, String target, int is_random, int is_covert, int display_duration, int location_x, int location_y, int font_style, int font_size, String text_color, String background_color, int end_time, int covert_pattern, int content_identifier) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/EMMFingerPrint";
	            responce = gj.EMMFingerPrint(target_level, target, is_random, is_covert, display_duration, location_x, location_y, font_style, font_size, text_color, background_color, end_time, covert_pattern, content_identifier, URL);
	            result = responce;
	            System.out.println("Reponce of EMMFingerPrint:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at EMMFingerPrint: " + e.getMessage());
	        }
	        return result;
	    }

	    public String BMail(int target_level, String target, int display_type, String subject, String message) {
	        String result = "";
	        try {

//	        	Master object = c.getmaster(pt.icastype);
	            String ip =IpPort().getServerIp();
	            URL = "http://" + ip + "/kms/v1/BMail";
	            responce = gj.BMail(target_level, target, display_type, subject, message, URL);
	            result = responce;
	            System.out.println("Responce of BMail:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at BMail: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enablePackageSubscription(String user_id, String package_id, String expiry_date) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enablePackageSubscription";
	            responce = gj.enablePackageSubscription(user_id, package_id, expiry_date, URL);
	            result = responce;
	            System.out.println("Responce of enablePackageSubscription:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enablePackageSubscription: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableMassPackageEntitlement(String package_id, String expiry_date) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableMassPackageEntitlement";
	            responce = gj.enableMassPackageEntitlement(package_id, expiry_date, URL);
	            result = responce;
	            System.out.println("Responce of enablePackageSubscription:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableMassPackageEntitlement: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableProductSubscription(String user_id, String product_id, String expiry_date) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableProductSubscription";
	            responce = gj.enableProductSubscription(user_id, product_id, expiry_date, URL);
	            result = responce;
	            System.out.println("Responce of enableProductSubscription:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableProductSubscription: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enablePPVSubscription(String user_id, String ppv_id, String expiry_date) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enablePPVSubscription";
	            responce = gj.enablePPVSubscription(user_id, ppv_id, expiry_date, URL);
	            result = responce;
	            System.out.println("Responce of enablePPVSubscription:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enablePPVSubscription: " + e.getMessage());
	        }
	        return result;
	    }

	    public String SpecialCommands(int target_level, int target, int command_type) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/SpecialCommands";
	            responce = gj.SpecialCommands(target_level, target, command_type, URL);
	            result = responce;
	            System.out.println("Responce of SpecialCommands:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at SpecialCommands: " + e.getMessage());
	        }
	        return result;
	    }

	    public String ECMFingerPrint(int service_id, int is_random, int is_covert, int display_duration, int location_x, int location_y, int font_style, int font_size, String text_color, String background_color, int end_time, int repetition, int content_identifier) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/ECMFingerPrint";
	            responce = gj.ECMFingerPrint(service_id, is_random, is_covert, display_duration, location_x, location_y, font_style, font_size, text_color, background_color, end_time, repetition, content_identifier, URL);
	            result = responce;
	            System.out.println("Reponce of ECMFingerPrint:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at ECMFingerPrint: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableOSD(int transparency, String message, int targetLevel, String target, String language, String bgColor, String foreColor, int scrolling, int end_time, int forced, int polarization, int marque, int width, int content_identifier,String ip) {
	        String result = "";
	        try {

	        	URL = "http://" + ip + "/kms/v1/enableOSD";
	            responce = gj.enableOSD(transparency, message, targetLevel, target, language, bgColor, foreColor, scrolling, end_time, forced, polarization, marque, width, content_identifier, URL);
	            result = responce;
	            System.out.println("Responce for enableOSD:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableOSD: " + e.getMessage());
	        }
	        return result;
	    }

	    public String enableScrolling(int transparency, String message, int targetLevel, String target, String language, String bgColor, String foreColor, int scrolling, int end_time, int forced, int polarization, int marque, int width, int content_identifier) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/enableOSD";
	            responce = gj.enableScrolling(transparency, message, targetLevel, target, language, bgColor, foreColor, scrolling, end_time, forced, polarization, marque, width, content_identifier, URL);
	            result = responce;
	            System.out.println("Responce for enableOSD:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at enableOSD: " + e.getMessage());
	        }
	        return result;
	    }

	    public String Resend(int target_level, int target, int transaction_id, int command_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/Resend";
	            responce = gj.resend(target_level, target, transaction_id, command_id, URL);
	            result = responce;
	            System.out.println("Responce of Resend:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at Resend: " + e.getMessage());
	        }
	        return result;
	    }

	    public String Disable(int target_level, int target, String stb_no, int command_id) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/Disable";
	            responce = gj.disable(target_level, target, stb_no, command_id, URL);
	            result = responce;
	            System.out.println("Responce of Disable:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at Disable: " + e.getMessage());
	        }
	        return result;
	    }

	    public String SuspendResume(int target_level, String target, int state_type, int state) {
	        String result = "";
	        try {

	        	Master object = c.getmaster(pt.icastype);
	            String ip = object.getServerIp();
	            URL = "http://" + ip + "/kms/v1/SuspendResume";
	            responce = gj.SuspendResume(target_level, target, 0, state, URL);
	            result = responce;
	            System.out.println("Responce of SuspendResume:" + responce);

	        } catch (Exception e) {
	            System.out.println("Exception at SuspendResume: " + e.getMessage());
	        }
	        return result;
	    }
	}

