package com.ridsys.rsms.DRMAPI;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.ScrollVersion;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.request.FingerprintRequest;
import com.ridsys.rsms.request.MailRequest;
import com.ridsys.rsms.request.MessageRequest;
import com.ridsys.rsms.request.ScrollVersionRequest;
import com.ridsys.rsms.service.ProductTypeService;

@Component
public class RdrmApi {
	 private final RestTemplate rest = new RestTemplate();
	
	 @Autowired
     MasterRepository masterrepository;
	 
	 @Autowired
	 PackageMasterRepository packagemasterRepository;
	 
	 @Autowired
	 private SmartcardAllocationRepository smartcardallocationRepository;
		@Autowired
		private ProductTypeService pt;
		
		
	public String Activation(String smcid) { 
String responce = "";

try {
    String url1 = "VCActivate.do?vc=" + smcid;
    responce =sendHttp(url1);
} catch (Exception e) {
System.out.println("EXception at activation:" + e.getMessage());
}

return responce;
}
	
	public String BaseActivation(String smartcard,String expirydate,int productid) {
String responce = "";

try {
    String url = "UpdatePackagetoVC.do?vc=" + smartcard + "&expiry_date=" + expirydate + "&product_id=" + productid;
    responce =sendHttp(url);
} catch (Exception e) {
System.out.println("EXception at activation:" + e.getMessage());
}

return responce;
}
	
	public String ChangeLco(String smartcard,int operatorid) {
		String responce = "";

		try {
			String url = "VCChangeLCO.do?operator_id=" + operatorid + "&vc=" + smartcard;
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at chnagelco:" + e.getMessage());
		}

		return responce;
		}

	
	public String BaseChange(String smartcard,String ex_date,String cur_date,int prod_id) {
		String responce = "";

		try {
            String url = "UpdateBaseChangetoVC?vc=" + smartcard + "&expiry_date=" + ex_date + "&product_id=" + prod_id+"&oldExpiry_date="+cur_date.replace(" ", "%2f");
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at chnagelco:" + e.getMessage());
		}

		return responce;
		}

	
	public String SignoutDeviceFromIPTV(String androidid) {
		String responce = "";

		try {
			Master masterobj =masterrepository.getmaster();
		    String serverip=masterobj.getServerIp();
		    String serverport=masterobj.getServerPort();
            URL oracle = new URL("http://"+serverip+":"+serverport+"/RIPTV_REGIST/device_logout.do?android_id=" + androidid);

            String inputLine = "";
            String inputLine1 = "";

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(oracle.openStream()));
            while ((inputLine = in.readLine()) != null) {
                System.out.println("read input line" + inputLine);
                inputLine1 = inputLine;

            }
            in.close();
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String Deactivation(String smartcard,String expirydate,boolean iscancel) {
String responce = "";

try {
    String url = "VCCancellProducts.do?vc=" + smartcard + "&expiry_date=" + expirydate+"&is_cancel="+iscancel;
    responce =sendHttp(url);
} catch (Exception e) {
System.out.println("EXception at activation:" + e.getMessage());
}

return responce;
}
	

	public String SubscriberEditDetails(String username,String mobile,String email) {
String responce = "";

try {
	 String url = "UpdateSubscriberDetails?username=" + username + "&mobile=" + mobile + "&email=" +email;
    responce =sendHttp(url);
} catch (Exception e) {
System.out.println("EXception at activation:" + e.getMessage());
}

return responce;
}
	
	public String Block(String smartcard,String expirydate) {
		String responce = "";

		try {
            String url = "VCBlock.do?vc=" + smartcard + "&expiry_date=" + expirydate.replace(" ", "%2f");
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String Suspend(String smartcard,String expirydate) {
		String responce = "";

		try {
			String url = "VCSuspend.do?vc=" + smartcard + "&expiry_date=" + expirydate;
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String SignOutFromDevice(String smartcard) {
		String responce = "";

		try {
            String url = "signOutFromAllDevice.do?vc=" + smartcard;
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String Resume(String smartcard,String expirydate) {
		String responce = "";

		try {
            String url = "VCResume.do?vc=" + smartcard + "&expiry_date=" + expirydate;
		    responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String VCMail(MailRequest ml_object,String expirydate) {
		String responce = "";

		try {
			String intend_to="";
	        if (ml_object.getIntendto().contains("1")) {
				intend_to = "mso";
				ml_object.setIntendto(intend_to);
			} else if (ml_object.getIntendto().contains("2")) {
				intend_to = "subscriber";
				ml_object.setIntendto(intend_to);
			} else {
				intend_to = "lco";
				ml_object.setIntendto(intend_to);
			}
			
			
			String url = "VCMail.do?intend_to=" + intend_to + "&intend_id=" + ml_object.getIntendid() + "&title=" + ml_object.getMailtitle() + "&sender=" + ml_object.getSender() + "&mail_content=" + ml_object.getMessage() + "&expiry_date=" +expirydate+ "&is_resend=" + ml_object.getIsresend();
		   System.out.println("url "+url);
			responce =sendHttp(url);
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String SubscriberEdit(String username,String password) {
		String responce = "";

		try {
			 String url = "update_password.do?username=" + username + "&password="+password;
			 responce =sendHttp(url);
			 
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	public String OperatorStreamUrl(int operatorid,String streamurl) {
		String responce = "";

		try {
			 String url = "OperatorStreamData?operatorid=" + operatorid + "&streamurl="+streamurl;
			 responce =sendHttp(url);
			 
		} catch (Exception e) {
		System.out.println("EXception at activation:" + e.getMessage());
		}

		return responce;
		}
	
	
	
	public String getPackageList(List<Integer> selectedpackage,
            String vcId,
            String expiry_date) {

String jsontext = "";

try {
Map<String, Object> map = new HashMap<>();
map.put("vc", vcId);

List<Map<String, Object>> products = new ArrayList<>();

for (Integer productId : selectedpackage) {
Map<String, Object> m1 = new HashMap<>();
m1.put("product_id", productId);
m1.put("expiry_date", expiry_date); // NORMAL DATE
products.add(m1);
}
map.put("products", products);
jsontext = JSONValue.toJSONString(map);
jsontext = URLEncoder.encode(jsontext, StandardCharsets.UTF_8.name());

System.out.println("json test is -- " + jsontext);

} catch (Exception e) {
e.printStackTrace();
}

return jsontext;
}
	 public String updatePackageToVC(String productlist,String smartcard,String expiryDate) {
			String response = "Failed";

try {
	
 int product_id = packagemasterRepository.getBasedProductIdBychannelist(productlist,pt.basetype);

 String url = "UpdatePackagetoVC.do?vc=" + smartcard
         + "&expiry_date=" + expiryDate
         + "&product_id=" + product_id;

  response = sendHttp(url);

 if ("Success".equalsIgnoreCase(response)) {

     
		List<Integer> packageList =packagemasterRepository.getCasproductidByPackidTypeCastype(productlist,pt.addontype,1);

		List<Integer> channelList =packagemasterRepository.getCasproductidByPackidTypeCastype(productlist,pt.alacartetype,1);


		 if (!channelList.isEmpty()) {

		      String json = getPackageList1(channelList, smartcard, expiryDate);
		      response=sendHttp("UpdateAlacartetoVC.do", json);
		  }
		  if (!packageList.isEmpty()) {
		      String jsString =getPackageList1(packageList,smartcard,expiryDate);
		      response=sendHttp("UpdateAddontoVC.do", jsString);
		  }
 }
 
}catch(Exception e) {
	System.out.println("Exception in Update Package "+e.getMessage());
}
return response;
    
	    }
	 
	 public String AddRemoveProduct(String productlist,String smartcard,String expiryDate) {
			String response = "Failed";

try {
	
	List<Integer> packageList =packagemasterRepository.getCasproductidByPackidTypeCastype(productlist,pt.addontype,1);
	List<Integer> channelList =packagemasterRepository.getCasproductidByPackidTypeCastype(productlist,pt.alacartetype,1);
System.out.println("packagelist --"+packageList+" channellist --"+channelList+" productlist --"+productlist);

  if (!channelList.isEmpty()) {

      String json = getPackageList1(channelList, smartcard, expiryDate);
      response=sendHttp("UpdateAlacartetoVC.do", json);
  }
  if (!packageList.isEmpty()) {
      String jsString =getPackageList1(packageList,smartcard,expiryDate);
      response=sendHttp("UpdateAddontoVC.do", jsString);
  }


}catch(Exception e) {
	System.out.println("Exception in Update Package "+e.getMessage());
}
return response;
 
	    }
	 
	    
	  public String sendHttp(String apiPath) {

	    	Master masterobj =masterrepository.getmaster();
	    String serverip=masterobj.getServerIp();
	    String serverport=masterobj.getServerPort();
	        String fullUrl = "http://" + serverip + ":" + serverport + "/RDRM/" + apiPath;

	        System.out.println("Calling URL: " + fullUrl);

	        try {
	            ResponseEntity<String> response =
	                    rest.getForEntity(fullUrl, String.class);

	            String body = response.getBody();
	            System.out.println("Response: " + body);

	            return body != null ? body.trim() : "";
	            
	        } catch (Exception e) {
	            System.out.println("Error sendHttp: " + e.getMessage());
	            return "";
	        }
	    }
	  
	  public String sendHttp(String apiPath, String jsonString) {

		    Master masterobj = masterrepository.getmaster();
		    String serverip = masterobj.getServerIp();
		    String serverport = masterobj.getServerPort();

		    try {
		        URI uri = UriComponentsBuilder
		                .fromHttpUrl("http://" + serverip + ":" + serverport + "/RDRM/" + apiPath)
		                .queryParam("json_string", jsonString) // ✅ raw JSON
		                .build()
		                .encode()   // ✅ encode ONCE
		                .toUri();

		        System.out.println("Calling URL: " + uri);

		        ResponseEntity<String> response =
		                rest.getForEntity(uri, String.class);

		        String body = response.getBody();
		        System.out.println("Response: " + body);

		        return body != null ? body.trim() : "";

		    } catch (Exception e) {
		        System.out.println("Error sendHttp: " + e.getMessage());
		        return "";
		    }
		}

	  public String getPackageList1(List<Integer> selectedpackage,
              String vcId,
              String expiryDate) {

Map<String, Object> map = new HashMap<>();
map.put("vc", vcId);

List<Map<String, Object>> products = new ArrayList<>();

for (Integer productId : selectedpackage) {
Map<String, Object> p = new HashMap<>();
p.put("product_id", productId);
p.put("expiry_date", expiryDate); // NORMAL DATE
products.add(p);
}

map.put("products", products);

String json = JSONValue.toJSONString(map);
System.out.println("json plain -- " + json); // must start with {

return json;
}
	  
	  public Map<String, Object> buildRequest(FingerprintRequest fp,String s_date,String e_date,String boxid,boolean isdelete,String ischeck) {

	        Map<String, Object> m = new HashMap<>();
//
String intend_to="";
	        if (fp.getIntendto().contains("1")) {
				intend_to = "mso";
				fp.setIntendto(intend_to);
			} else if (fp.getIntendto().contains("2")) {
				intend_to = "subscriber";
			     boxid=smartcardallocationRepository.getBoxidBySmartcard(fp.getIntendid());
					fp.setIntendto(intend_to);
			} else {
				intend_to = "lco";
				fp.setIntendto(intend_to);
			}
			
			if (fp.getFptype().equals("ecm")) {
				fp.setFptype("1");;
			} else {
				fp.setFptype("2");
			}
	        m.put("intend_id", fp.getIntendid());
            m.put("position", fp.getPosition());
            m.put("bg_color", fp.getBgcolor());
            m.put("font_size", fp.getFontsize());
            m.put("font_color", fp.getFontcolor());
            m.put("duration", fp.getDuration());
            m.put("log_date", s_date);
            m.put("end_date", e_date);
            m.put("start_date", s_date);
            m.put("repeat_for", fp.getRepeatfor());
            m.put("service_id", fp.getServiceid());
            m.put("time_gap", fp.getTimegap());
            m.put("transparancy", fp.getTransparancy());
             m.put("box_id",boxid);
            m.put("fp_type",fp.getFptype());
            m.put("type", fp.getType());
            m.put("intend_to", fp.getIntendto());
            m.put("is_delete",isdelete);
            m.put("is_force", fp.getIsforce());
            m.put("is_resend", fp.getIsforce());
            m.put("position_type", fp.getPositiontype());
            m.put("x", fp.getX());
            m.put("y", fp.getY());
            m.put("show_style", fp.getShowstyle());
            m.put("is_check", ischeck);

	        return m;
	    }
	

public Map<String, Object> MessageRequest(MessageRequest message,String s_date,String e_date) {

    Map<String, Object> m = new HashMap<>();
    String intend_to="";
    if (message.getIntendto().contains("1")) {
		intend_to = "mso";
		message.setIntendto(intend_to);
	} else if (message.getIntendto().contains("2")) {
		intend_to = "subscriber";
	     message.setIntendto(intend_to);
	} else {
		intend_to = "lco";
		message.setIntendto(intend_to);
	}
	
    m.put("intend_id", message.getIntendid());
    m.put("duration", message.getDuration());
    m.put("end_date", e_date);
    m.put("sent_date", s_date);
    m.put("repeat_for", message.getRepeatfor());
    m.put("service_id", message.getServiceid());
    m.put("time_gap", message.getTimegap());
    m.put("intend_to", intend_to);
    m.put("force_msg", message.getForcemsg());
    m.put("delete_msg", message.getDeletemsg());
    m.put("is_resend", message.getIsresend());
    m.put("msg_content", message.getMsgcontent());

    return m;
}

public Map<String, Object> MessageRequest(MessageHistory message,String s_date,String e_date,boolean isdelete) {

    Map<String, Object> m = new HashMap<>();
    String intend_to="";
    if (message.getIntendto().contains("1")) {
		intend_to = "mso";
		message.setIntendto(intend_to);
	} else if (message.getIntendto().contains("2")) {
		intend_to = "subscriber";
	     message.setIntendto(intend_to);
	} else {
		intend_to = "lco";
		message.setIntendto(intend_to);
	}
	
    m.put("intend_id", message.getIntendid());
    m.put("duration", message.getDuration());
    m.put("end_date", e_date);
    m.put("sent_date", s_date);
    m.put("repeat_for", message.getRepeatfor());
    m.put("service_id", message.getServiceid());
    m.put("time_gap", message.getTimegap());
    m.put("intend_to", intend_to);
    m.put("force_msg", message.isForcemsg());
    m.put("delete_msg", isdelete);
    m.put("is_resend", message.isIsresend());
    m.put("msg_content", message.getMsgcontent());

    return m;
}



public Map<String, Object> ScrollRequest(ScrollVersionRequest sl_object,String s_date,String e_date) {

    Map<String, Object> m = new HashMap<>();
    String intend_to="";

    if (sl_object.getIntendto().contains("1")) {
		intend_to = "mso";
	} else if (sl_object.getIntendto().contains("2")) {
		intend_to = "subscriber";
	} else {
		intend_to = "lco";
	}
    m.put("intend_id", sl_object.getIntendid());
    m.put("position", sl_object.getScrollposition());
    m.put("bg_color", sl_object.getScrollbgcolor());
    m.put("scroll_font_size", sl_object.getScrollfontsize());
    m.put("scroll_color", sl_object.getScrollcolor());
    m.put("duration", sl_object.getDuration());
    m.put("end_date", e_date);
    m.put("sent_date", s_date);
    m.put("repeat_for", sl_object.getRepeatfor());
    m.put("service_id", sl_object.getServiceid());
    m.put("time_gap", sl_object.getTimegap());
    m.put("transparancy", sl_object.getTransparency());
    m.put("intend_to", intend_to);
    m.put("is_force", sl_object.getIsforce());
    m.put("is_delete", false);
    m.put("is_resend", sl_object.getIsforce());
    m.put("scroll_msg", sl_object.getMessage());

    return m;
}

public Map<String, Object> ScrollRequest(ScrollVersion sl_object,String s_date,String e_date,String intend_to_display) {

    Map<String, Object> m = new HashMap<>();
    
    m.put("intend_id", sl_object.getIntendid());
    m.put("position", sl_object.getScrollposition());
    m.put("bg_color", sl_object.getScrollbgcolor());
    m.put("scroll_font_size", sl_object.getScrollfontsize());
    m.put("scroll_color", sl_object.getScrollcolor());
    m.put("duration", sl_object.getDuration());
    m.put("end_date", e_date);
    m.put("sent_date", s_date);
    m.put("repeat_for", sl_object.getRepeatfor());
    m.put("service_id", sl_object.getServiceid());
    m.put("time_gap", sl_object.getTimegap());
    m.put("transparancy", sl_object.getTransparency());
    m.put("intend_to", intend_to_display);
    m.put("is_force", sl_object.isIsforce());
    m.put("is_delete", true);
    m.put("is_resend", sl_object.isIsresend());
    m.put("scroll_msg", sl_object.getScrollmsg());

    return m;
}
public String defective(String smartcard,int operatorid) {
	String responce = "";

	try {
		String url = "VCDefective?vc=" + smartcard + "&operator_id="+operatorid;
	    responce =sendHttp(url);
	} catch (Exception e) {
	System.out.println("EXception at chnagelco:" + e.getMessage());
	}

	return responce;
	}

}



