package com.ridsys.rsms.THREAD;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.service.ProductTypeService;

public class BulkAlacarteActivationThread implements Runnable {

	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CommonClass c;
	private final CASAPI casapi;

	Thread t;
	String name;
	List<String> smartcardlist;
//	    int addon_package_id;
//	    List<Integer> addonlist = new ArrayList<>();
	private int userAgent;
	private int retailerid;
	private boolean iscollected;
	private int type;
	private String ip;
	
	public BulkAlacarteActivationThread(String thread, List<String> smartcardlist, int userAgent, int retailerid,
			boolean iscollected, int type, String ip,BulkServiceHistoryRepository bulkservicehistoryRepository,ProductTypeService pt,CommonClass c,CASAPI casapi)
	{
		this.name = thread;
//      System.out.println("111111111111");
		t = new Thread(this, name);
		this.smartcardlist = smartcardlist;

//      this.addon_package_id = addon_package_id;
		this.retailerid = retailerid;
		this.userAgent = userAgent;
		this.iscollected = iscollected;
		this.type = type;
		this.ip = ip;
		this.bulkservicehistoryRepository=bulkservicehistoryRepository;
		this.pt=pt;
		this.c=c;
		this.casapi=casapi;

//      addonlist.add(addon_package_id);

		t.start();
		
	}
	
	@Override
	public void run()
	{
		
		try
		{
			 System.out.println("smartcardlist: " + smartcardlist.size());
	            Thread.sleep(250);
	            for (String smartcard : smartcardlist) {
	            	   String result = "";
	            	   BulkServiceHistory bsobj = bulkservicehistoryRepository
	   						.getBulkServiceHistoryBySmartcardAndRemarks(smartcard, "%" + pt.bulkAlacartefilterRemarks + "%");
	            	   if (c.getCountBySmartcard(smartcard) == 1) {
	            		   
	            		   if (c.checkSmartcardExpiryStatus(smartcard)) {
	            			   
	            			    if (bsobj.getPackageid() != null) {
	            			    	
	            			    	  if (!bsobj.getPackageid().equals("0")) {
	            			    		  
	            			    		  int days = c.getRemainingCardDays(smartcard);

	                                      double amount = c.getPerdayCustomerAmount(bsobj.getPackageid())*days;
	                                    		
	                                      List<Integer> alacarte_list = Arrays.stream(bsobj.getPackageid().split(","))
	                                              .map(Integer::parseInt)
	                                              .collect(Collectors.toList());
	                                      result = casapi.product_add_activestatus(smartcard, alacarte_list, amount, userAgent,
	      										pt.bulkAddonActivationRemarks, retailerid, iscollected, ip, type);
	      								System.out.println("result  " + result);
	            			    		  
	            			    	  }
	            			    	  else
	            			    	  {
	            			    		  result = "ALACARTE ALREADY EXIST";
	            			    	  }
	            			    	
	            			    }
	            			    else
	            			    {
	            			    	 result = "ALACARTE ALREADY EXIST";
	            			    }
	            			   
	            			   
	            		   }
	            		   else
	            		   {
	            			   result = "SMARTCARD HAVING EXPIRY STATUS";
	            		   }
	            		   
	            	   }
	            	   else
	            	   {
	            		   result = "SMARTCARD NOT EXIST";
	            	   }
	            	   
	            		bulkservicehistoryRepository.updateBulkAddonServiceStatus(result, bsobj.getId());
	            	
	            }
			
		}
		catch(Exception e)
		{
			System.out.println("Exception in bulk alacarte activation thread:"+e.getMessage());
		}
	}
}
