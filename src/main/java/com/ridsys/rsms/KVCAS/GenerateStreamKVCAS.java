package com.ridsys.rsms.KVCAS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.service.ProductTypeService;
import org.apache.http.impl.client.DefaultHttpClient;
@Component
public class GenerateStreamKVCAS {
	@Autowired
	 CommonClass c;
//	CommonClass c=new CommonClass();
	ProductTypeService pt=new ProductTypeService();
	 private Master IpPort() {
	        Master object = new Master();
	        try {
	            object = c.getmaster(pt.kvcastype);
	        } catch (Exception e) {
	            System.out.println("Exception at IpPort: " + e.getMessage());
	        }
	        return object;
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

	    public String sendCommandbyPostWithJson(String URL, JSONObject JSON) {
	        String res_msg = null;
	        try {
//	            HttpPost httpPost = new HttpPost(URL);
//	            StringEntity params = new StringEntity(JSON.toString());
//	            httpPost.setEntity(params);
//
//	            System.out.println("sendCommandbyPostWithJson REQUEST :" + JSON);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.executor(httpPost);
//	            String responce = readContent(response);
//	            System.out.println("sendCommandbyPostWithJson RESPONSE :" + responce);
//
//	            //JSON PARSING FOR RESPONCE MESSAGE
//	            JSONParser parser = new JSONParser();
//	            JSONObject json = (JSONObject) parser.parse(responce);
//	            res_msg = String.valueOf(json.get("message"));
//
//	            System.out.println("RESPONSE FROM KV CAS: URL:" + URL + " RESPONSE:" + res_msg);

	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandbyPostWithJsonregion(String URL, JSONObject JSON) { // add region only no response
	        String res_msg = null;
	        try {
	            HttpPost httpPost = new HttpPost(URL);
	            StringEntity params = new StringEntity(JSON.toString());
	            httpPost.setEntity(params);

	            System.out.println("sendCommandbyPostWithJson REQUEST :" + JSON);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            httpClient.execute(httpPost);

	        } catch (Exception e) {
	            System.out.println("Exception at add region commancd Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandbyPostWithoutJson(String URL) {
	        String res_msg = null;
	        try {
//	            HttpPost httpPost = new HttpPost(URL);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.execute(httpPost);
//	            String responce = readContent(response);
//	            System.out.println(responce);
//
//	            //JSON PARSING FOR RESPONCE MESSAGE
//	            JSONParser parser = new JSONParser();
//	            JSONObject json = (JSONObject) parser.parse(responce);
//	            res_msg = String.valueOf(json.get("message"));
	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandbyGet(String URL) {
	        String res_msg = null;
	        try {
//	            HttpGet httpGet = new HttpGet(URL);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.execute(httpGet);
//	            res_msg = readContent(response);
	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandbyDelete(String URL) {
	        String res_msg = null;
	        try {
//	            HttpDelete httpDelete = new HttpDelete(URL);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.execute(httpDelete);
//	            String responce = readContent(response);
//	            System.out.println(" sendCommandbyDelete:"+responce);
//
//	            //JSON PARSING FOR RESPONCE MESSAGE
//	            JSONParser parser = new JSONParser();
//	            JSONObject json = (JSONObject) parser.parse(responce);
//	            res_msg = String.valueOf(json.get("message"));

	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandByPutWithJson(String URL, JSONObject JSON) {
	        String res_msg = null;
	        try {
	            HttpPut httpPut = new HttpPut(URL);
	            StringEntity params = new StringEntity(JSON.toString());
	            httpPut.setEntity(params);
//
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.execute(httpPut);
//	            String responce = readContent(response);
//	            System.out.println(responce);
//
//	            //JSON PARSING FOR RESPONCE MESSAGE
//	            JSONParser parser = new JSONParser();
//	            JSONObject json = (JSONObject) parser.parse(responce);
//	            res_msg = String.valueOf(json.get("message"));

	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    public String sendCommandByPutWithoutJson(String URL) {
	        String res_msg = null;
	        try {
//	            HttpPut httpPut = new HttpPut(URL);
//	            HttpClient httpClient = new DefaultHttpClient();
//	            HttpResponse response = httpClient.execute(httpPut);
//	            String responce = readContent(response);
//	            System.out.println(responce);
//
//	            //JSON PARSING FOR RESPONCE MESSAGE
//	            JSONParser parser = new JSONParser();
//	            JSONObject json = (JSONObject) parser.parse(responce);
//	            res_msg = String.valueOf(json.get("message"));

	        } catch (Exception e) {
	            System.out.println("Exception at Sendcommand:" + e.getMessage());
	        }
	        return res_msg;
	    }

	    //JSON Formation part start
	    public String add_device(int device_id, int stb_id, int operator_id) {
	        String responce = "";
	        try {
	            Master object = c.getmaster(pt.kvcastype);

	            String ip = object.getServerIp();
	            System.out.println("IP:" + ip);
	            String port = object.getServerPort();

	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device";
	            System.out.println("URL:" + URL);
	            Map mp = new HashMap<>();
	            Map map = new HashMap<>();
	            map.put("id", device_id);
	            map.put("group_id", 0);
	            map.put("region_id", operator_id);
	            map.put("network_id", 0);
	            map.put("user_defined_data_1", 1);
	            map.put("user_defined_data_2", 1);
	            map.put("user_defined_data_3", 1);
	            map.put("user_defined_data_4", 1);
	            map.put("stb_id", stb_id);
	            map.put("pair", 1);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String disable_device(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id;

	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at desable_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String update_device(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id;

	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("id", device_id);
	            map.put("group_id", 0);
	            map.put("region_id", 0);
	            map.put("network_id", 0);
	            map.put("user_defined_data_1", 1);
	            map.put("user_defined_data_2", 1);
	            map.put("user_defined_data_3", 1);
	            map.put("user_defined_data_4", 1);
	            map.put("stb_id", 2563030);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at update_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String play_restriction(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/limit";

	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("playing_allowed", 1);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at update_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String rest_PIN(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/pincode_recovery";

	            System.out.println(URL);
	            responce = sendCommandByPutWithoutJson(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at update_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String pvr_control(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/record_controller";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("recording_allowed", 1);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at update_device: " + e.getMessage());
	        }
	        return responce;

	    }

	    public String update_wallet(int id, int total_credit) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	          
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/id/wallets";

	            Map mp = new HashMap();
	            List list = new ArrayList<>();

	            Map map1 = new HashMap();
	            map1.put("id", id);
	            map1.put("total_credit", total_credit);
	            list.add(map1);
	            mp.put("data", list);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	        }
	        return responce;
	    }

	    public String query_all_device_fingerprints() {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/fingerprint";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at update_device: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String device_fingerprint(int intend_to, int id, int duration, int repetition, int interval, int font_size, int x_pos, int y_pos, String font_color, String background_color, int background_transparent, int force, int display_mode) {
	        String responce = "";
	        try {
	            String URL = "";
	            Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            if (intend_to == 1) {
	            	
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/fingerprint/devices";
	            }
	            if (intend_to == 2) {
	            
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + id + "/fingerprint";
	            }
	            if (intend_to == 3) {
	            	
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/fingerprint/region/" + id;
	            }
	            System.out.println(URL);

	            int f_color = rgbToInt(font_color);
	            int b_color = rgbToInt(background_color);

	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("display_mode", display_mode);//default value 1
	            //map.put("encrypted", true);
	            //map.put("flashing", 0);
	            map.put("duration", duration);
	            map.put("repetition", repetition);
	            map.put("interval", interval);
	            map.put("font_size", font_size);
	            //map.put("layout", 0);
//	            map.put("background_width", 65535);
//	            map.put("background_height", 65535);
	            map.put("x_pos", x_pos);
	            map.put("y_pos", y_pos);
	            map.put("font_color", f_color);
	            map.put("background_color", b_color);
	            map.put("background_transparent", background_transparent);
	            //map.put("display_device_id", 1);
	            //map.put("display_stb_id", 0);
	            map.put("force", force);
	            //map.put("content", "content test");
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at device_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_device_fingerprint(int device_id) {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/fingerprint";

	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_device_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_all_device_messages() {
	        String responce = "";
	        try {
	        	Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/messages";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_device_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String send_device_message(int intend_to, int id, List programs, int force_displaying, int duration, int font_size, String font_color, String background_color, int background_transparent, String content) {
	        String responce = "";
	        try {
	            String URL = "";
	            Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            if (intend_to == 1) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/message/devices";

	            } else if (intend_to == 2) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + id + "/message";

	            } else if (intend_to == 3) {
	              
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/message/region/" + id;

	            }
	            System.err.println(URL);

	            int f_color = rgbToInt(font_color);
	            int b_color = rgbToInt(background_color);

	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("programs", programs);
	            map.put("display_mode", 1);//Default value 1
	            map.put("force_displaying", force_displaying);
	            map.put("duration", duration);
	            map.put("font_size", font_size);
//	            map.put("layout", layout);
//	            map.put("background_width", background_width);
//	            map.put("background_height", background_height);
//	            map.put("x_pos", x_pos);
//	            map.put("y_pos", y_pos);
	            map.put("font_color", f_color);
	            map.put("background_color", b_color);
	            map.put("background_transparent", background_transparent);
	            map.put("content", content);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at send message:" + e.getMessage());
	        }

	        return responce;
	    }

	    public String delete_device_message(int id, int intend_to) {
	        String responce = "";
	        try {
	            String URL = "";
	            Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            if (intend_to == 1) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/message/devices";

	            } else if (intend_to == 2) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + id + "/message";

	            } else if (intend_to == 3) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/message/region/" + id;

	            }
	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_device_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_entitlement(int device_id, List<PackageInformation> p_id, int s_date, int e_date) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            List list = new ArrayList();
	            for (PackageInformation p : p_id) {
	                int product_id = p.getCasproductid();
	                Map map = new HashMap();
	                map.put("product_id", product_id);
	                map.put("start_time", s_date);
	                map.put("end_time", e_date);
	                list.add(map);
	            }
	            mp.put("data", list);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);

	        } catch (Exception e) {
	            System.out.println("Exception at add_entitlement:" + e.getMessage());
	        }
	        return responce;
	    }

	    public String synchronize_entitlement(int device_id, List p_id, int s_date, int e_date) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/sync_entitlement";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            List list = new ArrayList();
	            for (int i = 0; i < p_id.size(); i++) {
	                int product_id = Integer.parseInt((String) p_id.get(i));
	                Map map = new HashMap();
	                map.put("product_id", product_id);
	                map.put("start_time", s_date);
	                map.put("end_time", e_date);
	                list.add(map);
	            }
	            mp.put("data", list);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at synchronize_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String update_entitlement(int device_id, List p_id, int s_date, int e_date) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            List list = new ArrayList();
	            for (int i = 0; i < p_id.size(); i++) {
	                int product_id = Integer.parseInt((String) p_id.get(i));
	                Map map = new HashMap();
	                map.put("product_id", product_id);
	                map.put("start_time", s_date);
	                map.put("end_time", e_date);
	                list.add(map);
	            }
	            mp.put("data", list);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);

	        } catch (Exception e) {
	            System.out.println("Exception at add_entitlement:" + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_entitlement(int device_id, int product_id) {
	        String responce = "";
	        try {
	        	    Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement/" + product_id;
	            System.out.println("URL :"+URL);
	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);

	        } catch (Exception e) {
	            System.out.println("Exception at delete_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_all_entitlements(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlements";

	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);

	        } catch (Exception e) {
	            System.out.println("Exception at delete_all_entitlements: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String expire_entitlement(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement_timeout";

	            System.out.println(URL);
	            responce = sendCommandbyPostWithoutJson(URL);

	        } catch (Exception e) {
	            System.out.println("Exception at expire_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String suspend_entitlement(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement_suspend";

	            System.out.println(URL);
	            responce = sendCommandbyPostWithoutJson(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at suspend_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String resume_entitlement(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement_resume";

	            System.out.println(URL);
	            responce = sendCommandbyPostWithoutJson(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at resume_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String refresh_entitlement(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement_refresh";

	            System.out.println(URL);
	            responce = sendCommandbyPostWithoutJson(URL);

	        } catch (Exception e) {
	            System.out.println("Exception at refresh_entitlement: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String modify_entitlement_playout_priority(int device_id1, int device_id2, int level) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/priority/level/" + level;

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("start_device", device_id1);
	            map.put("end_device", device_id2);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);

	        } catch (Exception e) {
	            System.out.println("Exception at modify_entitlement_playout_priority: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_program() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/program";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_program: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_program_fingerprint() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/program/fingerprint";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_program_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_product(int product_id, String name, int product_type, List programs) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/product";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map1 = new HashMap();
	            map1.put("id", product_id);
	            map1.put("name", name);
	            //map1.put("product_type", product_type);            
	            map1.put("programs", programs);
	            mp.put("data", map1);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_product: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String dlete_product(int product_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/product/" + product_id;

	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_program_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String modify_product(int product_id, String name, int product_type, List programs) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/product/" + product_id;

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map1 = new HashMap();
	            map1.put("id", product_id);
	            map1.put("name", name);
	            map1.put("product_type", product_type);
	            map1.put("programs", programs);
	            mp.put("data", map1);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_product: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_product_list() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/product";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_product_list: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_product(int product_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/product/" + product_id;

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_product_list: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_fingerprint() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/fingerprints";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String send_fingerprint(int device_id) {
	        String responce = "";
	        try {

	            String URL = "http://192.168.1.241:9999/rscrypto/dvb/fingerprint/region/" + device_id;
	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("display_mode", 1);
	            map.put("encrypted", true);
	            map.put("flashing", 0);
	            map.put("duration", 1);
	            map.put("repetition", 1);
	            map.put("interval", 1);
	            map.put("font_size", 22);
	            map.put("layout", 1);
	            map.put("background_width", 65535);
	            map.put("background_height", 65535);
	            map.put("x_pos", 65535);
	            map.put("y_pos", 65535);
	            map.put("font_color", 99999);
	            map.put("background_color", 1);
	            map.put("background_transparent", 1);
	            map.put("display_device_id", 1);
	            map.put("display_stb_id", 0);
	            map.put("force", 0);
	            map.put("content", "content test");
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            //responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at device_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_fingerprint(int device_id) {
	        String responce = "";
	        try {
	            String URL = "http://192.168.1.241:9999/rscrypto/dvb/fingerprint/region/" + device_id;
	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_fingerprint: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String email(int mail_id, int intend_to, int id, int end_time, String title, String content, String tail) {
	        String responce = "";
	        try {
	            String URL = "";
	            Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            if (intend_to == 1) {
	                //MSO Mail URl
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/email/devices";
	            } else if (intend_to == 2) {
	                //Particular card mail URL
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/email/device/" + id;
	            } else if (intend_to == 3) {
	                //LCO mail URl
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/email/region/" + id;
	            }

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("id", mail_id);
	            map.put("end_time", end_time);
	            map.put("title", title);
	            map.put("content", content);
	            map.put("tail", tail);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at email: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_scroll_caption(List programs, int id, int intend_to, String start_date, String end_date, String time_range,
	            int time_gap, String position, String font_color, String background_color, String content, int scroll_id) {
	        String responce = "";
	        try {
	            String URL = "";
	            Master object = c.getmaster(pt.kvcastype);
	            String ip = object.getServerIp();
	            String port = object.getServerPort();
	            if (intend_to == 1) {
	              
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle/devices";
	            }
	            if (intend_to == 2) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle/device/" + id;
	            }
	            if (intend_to == 3) {
	               
	                URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle/region/" + id;
	            }
	            System.err.println("scroll url: " + URL);

	            int f_color = rgbToInt(font_color);
	            int b_color = rgbToInt(background_color);

	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("programs", programs);
	            map.put("id", scroll_id);
	            map.put("start_date", start_date);
	            map.put("end_date", end_date);
	            map.put("time_range", time_range);
	            map.put("display_interval", time_gap);
	            //map.put("scroll_mode", scroll_mode);
	            map.put("position", position);
	            map.put("font_color", f_color);
	            map.put("background_color", b_color);
	            map.put("content", content);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_scroll_caption:" + e.getMessage());
	        }

	        return responce;
	    }

	    public String delete_scroll_caption(int scroll_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle/" + scroll_id;
	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_scroll_caption: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_scroll_caption() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle";
	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_scroll_caption: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String modify_scroll_caption(List programs, int device_id, String start_date, String end_date, String time_range,
	            int display_interval, int scroll_mode, String position, int font_color, int background_color, String content) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/subtitle/" + device_id;
	            System.err.println(URL);
	            Map mp = new HashMap();
	            //List programs = new ArrayList();
	            Map map = new HashMap();
	            map.put("programs", programs);
	            map.put("id", device_id);
	            map.put("start_date", start_date);
	            map.put("end_date", end_date);
	            map.put("time_range", time_range);
	            map.put("display_interval", display_interval);
	            map.put("scroll_mode", scroll_mode);
	            map.put("position", position);
	            map.put("font_color", font_color);
	            map.put("background_color", background_color);
	            map.put("content", content);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at modify_scroll_caption:" + e.getMessage());
	        }

	        return responce;
	    }

	    public String get_message() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/messages";
	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at get_message: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String send_message(int device_id, List programs, int display_mode, int force_displaying, int duration, int font_size, int layout, int background_width,
	            int background_height, int x_pos, int y_pos, String font_color, String background_color, int background_transparent, String content) {
	        String responce = "";
	        try {

	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/message/region/" + device_id;
	            System.err.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("programs", programs);
	            map.put("display_mode", display_mode);
	            map.put("force_displaying", force_displaying);
	            map.put("duration", duration);
	            map.put("font_size", font_size);
	            map.put("layout", layout);
	            map.put("background_width", background_width);
	            map.put("background_height", background_height);
	            map.put("x_pos", x_pos);
	            map.put("y_pos", y_pos);
	            map.put("font_color", 0);
	            map.put("background_color", 16777215);
	            map.put("background_transparent", background_transparent);
	            map.put("content", content);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at send message:" + e.getMessage());
	        }

	        return responce;
	    }

	    public String add_region(int id, String name) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/region";
	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("id", id);
	            map.put("name", name);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJsonregion(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_region: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String delete_region(int id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/region/" + id;
	            System.out.println(URL);
	            responce = sendCommandbyDelete(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at delete_region: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String modify_region(int id, String name) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/region/" + id;
	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("name", name);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandByPutWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at modify_region: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_region() {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/region";
	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_region: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_blacklist(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/blacklist/device";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("id", device_id);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at add_blacklist: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String query_blacklist(int device_id) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/blacklist/device";

	            System.out.println(URL);
	            responce = sendCommandbyGet(URL);
	        } catch (Exception e) {
	            System.out.println("Exception at query_blacklist: " + e.getMessage());
	        }
	        return responce;
	    }

	    public String add_watermarking(int device_id, List programs, List display_item, int display, int interval_frame, int show_position, int transparent, int endtime, String content) {
	        String responce = "";
	        try {

	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/watermark/device/" + device_id;
	            System.err.println(URL);
	            Map mp = new HashMap();
	            Map map = new HashMap();
	            map.put("programs", programs);
	            map.put("display_item", display_item);
	            map.put("display", display);
	            map.put("interval_frame", interval_frame);
	            map.put("show_position", show_position);
	            map.put("transparent", transparent);
	            map.put("endtime", endtime);
	            map.put("content", content);
	            mp.put("data", map);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);
	        } catch (Exception e) {
	            System.out.println("Exception at send message:" + e.getMessage());
	        }

	        return responce;
	    }

	    public int rgbToInt(String rgb) {

	        //rbb to decimal       
	        ArrayList aList = new ArrayList(Arrays.asList(rgb.split(",")));
	        int r = Integer.parseInt((String) aList.get(0));
	        int g = Integer.parseInt((String) aList.get(1));
	        int b = Integer.parseInt((String) aList.get(2));
	        int color_value = 00 << 24 | ((r & 0x0ff) << 16) | ((g & 0x0ff) << 8) | (b & 0x0ff);
	        return color_value;
	    }

	    public void xl_queryproductlist(String jsonContent) throws ParseException {
	        //JSON PARSING FOR RESPONCE MESSAGE
	        JSONParser parser = new JSONParser();
	        JSONObject json = (JSONObject) parser.parse(jsonContent);
	    }

	    public JSONObject replace_device() {
	        Map mp = new HashMap();
	        Map map = new HashMap();
	        map.put("new_id", 1);
	        mp.put("data", map);
	        JSONObject jobj = new JSONObject(mp);
	        return jobj;
	    }

	    public JSONObject usage_data_report_confirmation() {
	        Map mp = new HashMap();
	        Map map = new HashMap();
	        map.put("last_report_time", 0x59782BF9);
	        map.put("last_reported_usage_data_end_time", 0x59DC5F2D);
	        mp.put("data", map);
	        JSONObject jobj = new JSONObject(mp);
	        return jobj;
	    }

	    public String add_produt(int device_id, List<Integer> p_id, int s_date, int e_date) {
	        String responce = "";
	        try {
	        	  Master object = c.getmaster(pt.kvcastype);
		            String ip = object.getServerIp();
		            String port = object.getServerPort();
	            String URL = "http://" + ip + ":" + port + "/rscrypto/dvb/device/" + device_id + "/entitlement";

	            System.out.println(URL);
	            Map mp = new HashMap();
	            List list = new ArrayList();
	            for (Integer p : p_id) {
	                int product_id = p;
	                Map map = new HashMap();
	                map.put("product_id", product_id);
	                map.put("start_time", s_date);
	                map.put("end_time", e_date);
	                list.add(map);
	            }
	            mp.put("data", list);
	            JSONObject jobj = new JSONObject(mp);
	            System.out.println(jobj);
	            responce = sendCommandbyPostWithJson(URL, jobj);

	        } catch (Exception e) {
	            System.out.println("Exception at add_entitlement:" + e.getMessage());
	        }
	        return responce;
	    }
	    
	}

