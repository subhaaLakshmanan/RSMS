package com.ridsys.rsms.ICAS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.apache.http.client.HttpClient;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.service.ProductTypeService;
@Service
public class GenerateStreamICAS {
	@Autowired
	 CommonClass c;
//	CommonClass c=new CommonClass();
	ProductTypeService pt=new ProductTypeService();
	public String enableStb(String stb, String URL) {
        String response = "";
        try {
            System.out.println("URL:" + URL);
            Map map = new HashMap<>();
            Map m1 = new HashMap<>();
            m1.put("stb", stb);
            map.put("0", m1);

            JSONObject jobj = new JSONObject(map);
            System.out.println(jobj);

            List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
            nameValuePairs.add(new BasicNameValuePair("stb_list", jobj.toString()));
            ResponceObject obj = postDataForEnableStb(URL, nameValuePairs);

            if (obj.getError().equals("false") && !obj.getMessage().contains("All STB failed to enable")) {
            	response = obj.getTransaction_id();
            } else {
            	response = obj.getMessage();
            }

        } catch (Exception e) {
            System.out.println("Exception at enableStb: " + e.getMessage());
            response=e.getMessage();
        }
        return response;
    }

    public String disableStb(String stb_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("stb_id",
                    stb_id));

            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disableStb: " + e.getMessage());
        }
        return responce;
    }

    public String enableRegion(String region_name, String pin, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("region_name", region_name));
            nameValuePairs.add(new BasicNameValuePair("pin", pin));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at enableRegion: " + e.getMessage());
        }
        return responce;
    }

    public String disableRegion(String region_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("region_pin", region_id));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disableRegion: " + e.getMessage());
        }
        return responce;
    }

    public String enableGroup(String group_name, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("group_name", group_name));

            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "0";
            }
        } catch (Exception e) {
            System.out.println("Exception at enableGroup: " + e.getMessage());
        }
        return responce;
    }

    public String disableGroup(String group_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("group_id",
                    group_id));

            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disableGroup: " + e.getMessage());
        }
        return responce;
    }

    public String enableUser(String customer_no, String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("customer_no", customer_no));
            nameValuePairs.add(new BasicNameValuePair("first_name", first_name));
            nameValuePairs.add(new BasicNameValuePair("last_name", last_name));
            nameValuePairs.add(new BasicNameValuePair("stb_no", stb_no));
            nameValuePairs.add(new BasicNameValuePair("mobile_no", mobile_no));
            nameValuePairs.add(new BasicNameValuePair("region_pin", region_pin));
            nameValuePairs.add(new BasicNameValuePair("group_id", group_id));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);
            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "failed";
            }
        } catch (Exception e) {
            System.out.println("Exception at enableUser: " + e.getMessage());
        }
        return responce;
    }

    public String accountInformation(String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id, String lco_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("first_name", first_name));
            nameValuePairs.add(new BasicNameValuePair("last_name", last_name));
            nameValuePairs.add(new BasicNameValuePair("stb_no", stb_no));
            nameValuePairs.add(new BasicNameValuePair("telephone", mobile_no));
            nameValuePairs.add(new BasicNameValuePair("region_pin", region_pin));
            nameValuePairs.add(new BasicNameValuePair("group_id", group_id));
            nameValuePairs.add(new BasicNameValuePair("lco_id", lco_id));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);
            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at enableUser: " + e.getMessage());
        }
        return responce;
    }

    public String disableUser(String user_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id",
                    user_id));

            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disableUser: " + e.getMessage());
        }
        return responce;
    }

    public String updateUser(String user_id,String customer_no, String first_name, String last_name, String stb_no, String mobile_no, String region_pin, String group_id, String is_enabled, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id", user_id));
            nameValuePairs.add(new BasicNameValuePair("customer_no", customer_no));
            nameValuePairs.add(new BasicNameValuePair("first_name", first_name));
            nameValuePairs.add(new BasicNameValuePair("last_name", last_name));
            nameValuePairs.add(new BasicNameValuePair("stb_no", stb_no));
            nameValuePairs.add(new BasicNameValuePair("mobile_no", mobile_no));
            nameValuePairs.add(new BasicNameValuePair("region_pin", region_pin));
            nameValuePairs.add(new BasicNameValuePair("group_id", group_id));
            nameValuePairs.add(new BasicNameValuePair("is_enabled", is_enabled));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at updateUser: " + e.getMessage());
        }
        return responce;
    }

    public String unpairUser(String user_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id",
                    user_id));

            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at unpairUser: " + e.getMessage());
        }
        return responce;
    }

    public String enableSTBActivation(String stb_no, String chip_no, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("stb_no", stb_no));
//            nameValuePairs.add(new BasicNameValuePair("chip_no", chip_no)); //optional so no need
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at enableSTBActivation: " + e.getMessage());
        }
        return responce;
    }

    public String BMail(int target_level, String target, int display_type, String subject, String message, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", target));
            nameValuePairs.add(new BasicNameValuePair("display_type", String.valueOf(display_type)));
            nameValuePairs.add(new BasicNameValuePair("subject", subject));
            nameValuePairs.add(new BasicNameValuePair("message", message));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at BMail: " + e.getMessage());
        }
        return responce;
    }

    public String enablePackageSubscription(String user_id, String package_id, String expiry_date, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            Calendar cal1 = Calendar.getInstance();
            Date result1 = cal1.getTime();
            System.out.println("date:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reportDate1 = df1.format(result1);
            Date d1 = df1.parse(reportDate1);
            int begin_time = (int) (d1.getTime() / 1000);
            System.out.println("begin time:" + begin_time);

            Date d2 = df1.parse(expiry_date);
            int end_time = (int) (d2.getTime() / 1000);
            System.out.println("End time:" + end_time);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id", user_id));
            nameValuePairs.add(new BasicNameValuePair("package_id", package_id));
            nameValuePairs.add(new BasicNameValuePair("start_time", String.valueOf(begin_time)));
            nameValuePairs.add(new BasicNameValuePair("end_time", String.valueOf(end_time)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "Failed";
            }
        } catch (Exception e) {
            System.out.println("Exception at enablePackageSubscription: " + e.getMessage());
        }
        return responce;
    }

    public String enableMassPackageEntitlement(String package_id, String expiry_date, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date d2 = df1.parse(expiry_date);
            int end_time = (int) (d2.getTime() / 1000);
            System.out.println("End time:" + end_time);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("package_id", package_id));
            nameValuePairs.add(new BasicNameValuePair("end_time", String.valueOf(end_time)));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at enableMassPackageEntitlement: " + e.getMessage());
        }
        return responce;
    }

    public String enableProductSubscription(String user_id, String product_id, String expiry_date, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            Calendar cal1 = Calendar.getInstance();
            Date result1 = cal1.getTime();
            System.out.println("date:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reportDate1 = df1.format(result1);
            Date d1 = df1.parse(reportDate1);
            int begin_time = (int) (d1.getTime() / 1000);
            System.out.println("begin time:" + begin_time);

            Date d2 = df1.parse(expiry_date);
            int end_time = (int) (d2.getTime() / 1000);
            System.out.println("End time:" + end_time);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id", user_id));
            nameValuePairs.add(new BasicNameValuePair("product_id", product_id));
            nameValuePairs.add(new BasicNameValuePair("start_time", String.valueOf(begin_time)));
            nameValuePairs.add(new BasicNameValuePair("end_time", String.valueOf(end_time)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = "Failed";
            }
        } catch (Exception e) {
            System.out.println("Exception at enableProductSubscription: " + e.getMessage());
        }
        return responce;
    }

    public String enablePPVSubscription(String user_id, String ppv_id, String expiry_date, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            Calendar cal1 = Calendar.getInstance();
            Date result1 = cal1.getTime();
            System.out.println("date:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reportDate1 = df1.format(result1);
            Date d1 = df1.parse(reportDate1);
            int begin_time = (int) (d1.getTime() / 1000);
            System.out.println("begin time:" + begin_time);

            Date d2 = df1.parse(expiry_date);
            int end_time = (int) (d2.getTime() / 1000);
            System.out.println("End time:" + end_time);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("user_id", user_id));
            nameValuePairs.add(new BasicNameValuePair("ppv_id", ppv_id));
            nameValuePairs.add(new BasicNameValuePair("start_time", String.valueOf(begin_time)));
            nameValuePairs.add(new BasicNameValuePair("end_time", String.valueOf(end_time)));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at enablePPVSubscription: " + e.getMessage());
        }
        return responce;
    }

    public String resend(int target_level, int target, int transaction_id, int command_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", String.valueOf(target)));
            nameValuePairs.add(new BasicNameValuePair("transaction_id", String.valueOf(transaction_id)));
            nameValuePairs.add(new BasicNameValuePair("command_id", String.valueOf(command_id)));
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "Failed";
            }
        } catch (Exception e) {
            System.out.println("Exception at resend: " + e.getMessage());
        }
        return responce;
    }

    public String disable(int target_level, int target, String stb_no, int command_id, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", String.valueOf(target)));
            nameValuePairs.add(new BasicNameValuePair("stb_no", stb_no));
            nameValuePairs.add(new BasicNameValuePair("command_id", String.valueOf(command_id)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disable: " + e.getMessage());
        }
        return responce;
    }

    public String SpecialCommands(int target_level, int target, int cmd_type, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", String.valueOf(target)));
            nameValuePairs.add(new BasicNameValuePair("cmd_type", String.valueOf(cmd_type)));
            System.out.println("nameValuePairs: "+nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disable: " + e.getMessage());
        }
        return responce;
    }

    public String SuspendResume(int target_level, String target, int type, int state, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", target));
            nameValuePairs.add(new BasicNameValuePair("type", String.valueOf(type)));
            nameValuePairs.add(new BasicNameValuePair("state", String.valueOf(state)));
            System.out.println("nameValuePairs: "+nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at disable: " + e.getMessage());
        }
        return responce;
    }

    public String ECMFingerPrint(int service_id, int is_random, int is_covert, int display_duration, int location_x, int location_y, int font_style, int font_size, String text_color, String background_color, int expiry, int repetition, int content_identifier, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();

            nameValuePairs.add(new BasicNameValuePair("service_id", String.valueOf(service_id)));
            nameValuePairs.add(new BasicNameValuePair("is_random", String.valueOf(is_random)));
            nameValuePairs.add(new BasicNameValuePair("is_covert", String.valueOf(is_covert)));
            nameValuePairs.add(new BasicNameValuePair("display_duration", String.valueOf(display_duration)));
            nameValuePairs.add(new BasicNameValuePair("location_x", String.valueOf(location_x)));
            nameValuePairs.add(new BasicNameValuePair("location_y", String.valueOf(location_y)));
            nameValuePairs.add(new BasicNameValuePair("font_style", String.valueOf(font_style)));
            nameValuePairs.add(new BasicNameValuePair("font_size", String.valueOf(font_size)));
            nameValuePairs.add(new BasicNameValuePair("text_color", text_color));
            nameValuePairs.add(new BasicNameValuePair("background_color", background_color));
            nameValuePairs.add(new BasicNameValuePair("end_time", String.valueOf(expiry)));
            nameValuePairs.add(new BasicNameValuePair("repetition", String.valueOf(repetition)));
            nameValuePairs.add(new BasicNameValuePair("covert_pattern", "3"));
            nameValuePairs.add(new BasicNameValuePair("content_identifier", String.valueOf(content_identifier)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at BMail: " + e.getMessage());
        }
        return responce;
    }

    public String EMMFingerPrint(int target_level, String target, int is_random, int is_covert, int display_duration, int location_x, int location_y, int font_style, int font_size, String text_color, String background_color, int expiry, int covert_pattern, int content_identifier, String URL) {
        String responce = "";
        try {
            System.out.println("URL:" + URL);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(target_level)));
            nameValuePairs.add(new BasicNameValuePair("target", target));
            nameValuePairs.add(new BasicNameValuePair("is_random", String.valueOf(is_random)));
            nameValuePairs.add(new BasicNameValuePair("is_covert", String.valueOf(is_covert)));
            nameValuePairs.add(new BasicNameValuePair("display_duration", String.valueOf(display_duration)));
            nameValuePairs.add(new BasicNameValuePair("location_x", String.valueOf(location_x)));
            nameValuePairs.add(new BasicNameValuePair("location_y", String.valueOf(location_y)));
            nameValuePairs.add(new BasicNameValuePair("font_style", String.valueOf(font_style)));
            nameValuePairs.add(new BasicNameValuePair("font_size", String.valueOf(font_size)));
            nameValuePairs.add(new BasicNameValuePair("text_color", text_color));
            nameValuePairs.add(new BasicNameValuePair("background_color", background_color));
            nameValuePairs.add(new BasicNameValuePair("expiry", String.valueOf(expiry)));
            nameValuePairs.add(new BasicNameValuePair("covert_pattern", "3"));
            nameValuePairs.add(new BasicNameValuePair("content_identifier", String.valueOf(content_identifier)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = "Success";
            } else {
                responce = obj.getMessage();
            }
        } catch (Exception e) {
            System.out.println("Exception at BMail: " + e.getMessage());
        }
        return responce;
    }

    public String enableOSD(int transparency, String message, int targetLevel, String target, String language, String bgColor, String foreColor, int scrolling, int expiry, int forced, int polarization, int marque, int width, int content_identifier, String URL) {
        System.out.println(" ##################### enableOSD Cmd Start ################### ");
        String responce = "";
        try {

            Calendar cal1 = Calendar.getInstance();
            Date result1 = cal1.getTime();
            System.out.println("date:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reportDate1 = df1.format(result1);
            Date d1 = df1.parse(reportDate1);
            int begin_time = (int) (d1.getTime() / 1000);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("transparency", String.valueOf(transparency)));
            nameValuePairs.add(new BasicNameValuePair("message", message));
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(targetLevel)));
            nameValuePairs.add(new BasicNameValuePair("target", target));
            nameValuePairs.add(new BasicNameValuePair("language", "eng"));
            nameValuePairs.add(new BasicNameValuePair("bg_color", bgColor));
            nameValuePairs.add(new BasicNameValuePair("fore_color", foreColor));
            nameValuePairs.add(new BasicNameValuePair("scrolling", String.valueOf(scrolling)));
            nameValuePairs.add(new BasicNameValuePair("expiry", String.valueOf(expiry)));
            nameValuePairs.add(new BasicNameValuePair("forced", String.valueOf(forced)));
            nameValuePairs.add(new BasicNameValuePair("start_time", String.valueOf(begin_time)));
//            nameValuePairs.add(new BasicNameValuePair("polarization", String.valueOf(polarization)));
//            nameValuePairs.add(new BasicNameValuePair("marque", String.valueOf(marque)));
            nameValuePairs.add(new BasicNameValuePair("width", String.valueOf(width)));
            nameValuePairs.add(new BasicNameValuePair("content_identifier", String.valueOf(content_identifier)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "Failed";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(" ##################### enableOSD Cmd End ################### ");
        return responce;
    }

    public String enableScrolling(int transparency, String message, int targetLevel, String target, String language, String bgColor, String foreColor, int scrolling, int expiry, int forced, int polarization, int marque, int width, int content_identifier, String URL) {
        System.out.println(" ##################### enableScrolling Cmd Start ################### ");
        String responce = "";
        try {

            Calendar cal1 = Calendar.getInstance();
            Date result1 = cal1.getTime();
            System.out.println("date:" + result1);
            DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reportDate1 = df1.format(result1);
            Date d1 = df1.parse(reportDate1);
            int begin_time = (int) (d1.getTime() / 1000);

            List<NameValuePair> nameValuePairs = new ArrayList<>();
            nameValuePairs.add(new BasicNameValuePair("transparency", String.valueOf(transparency)));
            nameValuePairs.add(new BasicNameValuePair("message", message));
            nameValuePairs.add(new BasicNameValuePair("target_level", String.valueOf(targetLevel)));
            nameValuePairs.add(new BasicNameValuePair("target", target));
            nameValuePairs.add(new BasicNameValuePair("language", "eng"));
            nameValuePairs.add(new BasicNameValuePair("bg_color", bgColor));
            nameValuePairs.add(new BasicNameValuePair("fore_color", foreColor));
            nameValuePairs.add(new BasicNameValuePair("scrolling", String.valueOf(scrolling)));
            nameValuePairs.add(new BasicNameValuePair("expiry", String.valueOf(expiry)));
            nameValuePairs.add(new BasicNameValuePair("forced", String.valueOf(forced)));
            nameValuePairs.add(new BasicNameValuePair("start_time", String.valueOf(begin_time)));
            nameValuePairs.add(new BasicNameValuePair("polarization", String.valueOf(polarization)));
            nameValuePairs.add(new BasicNameValuePair("marque", String.valueOf(marque)));
//            nameValuePairs.add(new BasicNameValuePair("width", String.valueOf(width)));
            nameValuePairs.add(new BasicNameValuePair("content_identifier", String.valueOf(content_identifier)));
            System.out.println("nameValuePairs: " + nameValuePairs);
            ResponceObject obj = postData(URL, nameValuePairs);

            if (obj.getError().equals("false")) {
                responce = obj.getTransaction_id();
            } else {
                responce = "Failed";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(" ##################### enableScrolling Cmd End ################### ");
        return responce;
    }

    public ResponceObject postDataForEnableStb(String URL, List<NameValuePair> nameValuePairs) throws ParseException {
        // Create a new HttpClient and Post Header
        HttpClient httpclient = new DefaultHttpClient();
        HttpPost httppost = new HttpPost(URL);
        ResponceObject obj = null;
        try {
            // Add your data
            httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

            String Athentication_key = athentication().getAuthenticationKey();
            System.out.println("Athentication_key: " + Athentication_key);
            httppost.addHeader("Authorization", Athentication_key);

            // Execute HTTP Post Request
            HttpResponse response = httpclient.execute(httppost);

            String responce = readContent(response);
            System.out.println("sendCommandbyPostWithJson RESPONSE :" + responce);

            obj = readResponceForenableStb(responce);

        } catch (ClientProtocolException e) {
            System.out.println("Exception Protocol:" + e.getMessage());
        } catch (IOException e) {
            System.out.println("Exception Protocol:" + e.getMessage());
        }
        return obj;
    }

    public ResponceObject postData(String URL, List<NameValuePair> nameValuePairs) throws ParseException {
        // Create a new HttpClient and Post Header
        HttpClient httpclient = new DefaultHttpClient();
        HttpPost httppost = new HttpPost(URL);
        ResponceObject obj = null;
        try {
            // Add your data
            httppost.setEntity(new UrlEncodedFormEntity(nameValuePairs));

            String Authentication_key = athentication().getAuthenticationKey();
            System.out.println("Athentication_key: " + Authentication_key);
            httppost.addHeader("Authorization", Authentication_key);

            // Execute HTTP Post Request
            System.out.println("httppost: " + httppost);
            HttpResponse response = httpclient.execute(httppost);

            String responce = readContent(response);
            System.out.println("sendCommandbyPostWithJson RESPONSE :" + responce);

            obj = readResponce(responce);

        } catch (ClientProtocolException e) {
            System.out.println("Exception Protocol:" + e.getMessage());
        } catch (IOException e) {
            System.out.println("Exception Protocol:" + e.getMessage());
        }
        return obj;
    }

    private String readContent(HttpResponse response) throws IOException {
        String text = "";
        InputStream in = null;
        try {
            in = response.getEntity().getContent();
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            StringBuilder sb = new StringBuilder();
            String line = null;
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }
            text = sb.toString();
            System.out.println("readContent text: " + text);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                in.close();
            } catch (Exception ex) {
                ex.getMessage();
            }
        }
        return text;
    }

    private ResponceObject readResponceForenableStb(String responce) {
        ResponceObject obj = new ResponceObject();
        try {
                        
            
            Object obj1 = new JSONParser().parse(responce);
            JSONObject jo = (JSONObject) obj1;
            JSONArray jarray = (JSONArray) jo.get("stb_list");

            obj.setMessage(String.valueOf(jo.get("message")));
            obj.setError(String.valueOf(jo.get("error")));

            for (int i = 0; i < jarray.size(); i++) {
                JSONObject jo1 = (JSONObject) jarray.get(i);
                obj.setTransaction_id(String.valueOf(jo1.get("id")));
            }

        } catch (Exception e) {
            System.out.println("Exception at readResponceForenable:" + e.getMessage());
        }
        return obj;
    }

    private ResponceObject readResponce(String responce) {
        ResponceObject obj = new ResponceObject();
        try {
            JSONParser parser = new JSONParser();
            JSONObject json = (JSONObject) parser.parse(responce);

            obj.setMessage(String.valueOf(json.get("message")));
            obj.setTransaction_id(String.valueOf(json.get("id")));
            obj.setError(String.valueOf(json.get("error")));

        } catch (Exception e) {
            System.out.println("Exception at readResponce:" + e.getMessage());
        }
        return obj;
    }

    private Master athentication() {
        Master object = new Master();
        try {
            object = c.getmaster(pt.icastype);
        } catch (Exception e) {
            System.out.println("Exception at IpPort: " + e.getMessage());
        }
        return object;
    }
}

