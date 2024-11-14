package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.service.ProductTypeService;

public class BulkAddonRemoveThread implements Runnable {

	private final CommonClass c;
	private final PackageMasterRepository packagemasterRepository;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CASAPI casapi;
	Thread t;
	String name;
	List<String> smartcard_List;
	List<String> package_id = new ArrayList<>();
	int castype;
	private int useragent;
	private int retailerid;
	private boolean iscollected;
	private String ip;
	private int type;

	public BulkAddonRemoveThread(String thread, List<String> smartcard_List, List<String> package_id, int castype,
			int useragent,int retailerid,boolean iscollected,int type,String ip,PackageMasterRepository packagemasterRepository,BulkServiceHistoryRepository bulkservicehistoryRepository,ProductTypeService pt,CommonClass c,CASAPI casapi) {
		this.name = thread;
		t = new Thread(this, name);
		this.smartcard_List = smartcard_List;
		this.package_id = package_id;
		this.castype = castype;
		this.useragent = useragent;
		this.retailerid=retailerid;
		this.iscollected=iscollected;
		this.type=type;
		this.ip=ip;
		this.packagemasterRepository=packagemasterRepository;
		this.bulkservicehistoryRepository=bulkservicehistoryRepository;
		this.pt=pt;
		this.c=c;
		this.casapi=casapi;
		t.start();
	}

	@Override
	public void run() {
		try {

			List<Integer> product_list = package_id.stream().map(s -> Integer.parseInt(s)).collect(Collectors.toList());
			for (String smartcard : smartcard_List) {
				String result = "";
				if (c.getCountBySmartcard(smartcard) == 1) {
					if (c.checkSmartcardExpiryStatus(smartcard)) {

						String adding_product_ids_addon = "0";
						String addon_Product_id = "0";

						adding_product_ids_addon = (StringUtils.join(product_list, ","));
						System.out.println("adding_product_ids_addon  :  " + adding_product_ids_addon);

						// ===================================================================================
						String existproductlist = c.GetCardCurrentChannellist(smartcard, useragent);

						System.out.println("existproductlist   :  " + existproductlist);

						addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard, existproductlist,
								adding_product_ids_addon, castype);
						addon_Product_id = addon_Product_id == null ? "0" : addon_Product_id;

						if (addon_Product_id.equals("0")) {

														
							result = casapi.productremove(smartcard, product_list, useragent, pt.bulkAddonRemoveRemarks,
									retailerid, iscollected,ip,type);
							System.out.println(" result :  " + result);
						} else {
							result = "ADDON NOT EXIST  ";
						}

					} else {
						result = "Smartcard is Already Expired ";
					}

				} else {
					result = "Smartcard Does Not Exist";
				}
				StringBuilder s = new StringBuilder();
				for (Integer i : product_list) {
					s.append(i).append(",");
				}
				BulkServiceHistory blog = new BulkServiceHistory();

				blog.setRemarks(pt.bulkAddonRemovefilterRemarks);
				blog.setPackageid(s.toString().substring(0, s.length() - 1));
				blog.setSmartcard(smartcard);
				blog.setStatus(result);
				blog.setCreateddate(Dateformat.getcurrentdatetime());
				bulkservicehistoryRepository.save(blog);

			}

		} catch (Exception e) {
			System.out.println("Exception in addon remove thread:" + e.getMessage());
		}

	}

}
