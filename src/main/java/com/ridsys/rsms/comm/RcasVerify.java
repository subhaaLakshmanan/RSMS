package com.ridsys.rsms.comm;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.models.Packages;
import com.ridsys.rsms.models.addonpackage;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.PackagesRepository;

import io.jsonwebtoken.io.IOException;

public class RcasVerify {
	
	
	public List<channel> virifyproductinfo(String ip,String port,int product_id,int producttype)
	{
		List<channel> chanlist=new ArrayList<>();
		try
		{
		
		   String URL = "http://" + ip+":" + port+"/RCAS/productinfo.do?product_id=" + product_id + "&product_type=" + producttype;
		   
		   HttpGet httpGet = new HttpGet(URL);
           HttpClient httpClient = new DefaultHttpClient();
           HttpResponse response = httpClient.execute(httpGet);
           System.out.println("Exception:"+response);
           String jsonresponse = readContent(response);
           System.out.println("Exception:"+jsonresponse);
           JSONParser parse = new JSONParser();
           JSONArray jarray = (JSONArray) parse.parse(jsonresponse);

           for (int i = 0; i < jarray.length(); i++) {
               JSONObject jobj = (JSONObject) jarray.get(i);
               String channelname = jobj.get("channel_name").toString();
               int channelid = Integer.parseInt(jobj.get("channel_id").toString());
               int productid = Integer.parseInt(jobj.get("product_id").toString());
               channel obj = new channel();
               obj.setChannelid(channelid);
               obj.setChannelname(channelname);
               obj.setProduct_id(productid);
               chanlist.add(obj);
           }
		}
		catch(Exception e)
		{
			System.out.println("Exception:"+e.getMessage());
		}
		return chanlist;
		
	}

	
	private String readContent(HttpResponse response)  {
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
        } catch (Exception e) {

        }

        return text;
    }

}
