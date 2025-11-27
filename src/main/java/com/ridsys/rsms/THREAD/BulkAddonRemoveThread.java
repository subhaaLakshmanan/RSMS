package com.ridsys.rsms.THREAD;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.ridsys.rsms.RCAS.CASAPI;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.BulkServiceHistory;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.repository.BulkServiceHistoryRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.service.ProductTypeService;

public class BulkAddonRemoveThread extends Thread {

	private final CommonClass c;
	private final PackageMasterRepository packagemasterRepository;
	private final BulkServiceHistoryRepository bulkservicehistoryRepository;
	private final ProductTypeService pt;
	private final CASAPI casapi;
	Thread t;
	String name;
	List<String> smartcard_List;
	List<String> package_id = new ArrayList<>();
	private int useragent;
	private int retailerid;
	private boolean iscollected;
	private String ip;
	private int type;
	private double dueamount;
	private double paidamount;
	private String remarks;
	private String comments;
	private int billtype;
	

	public BulkAddonRemoveThread(String thread, List<String> smartcard_List, List<String> package_id, int useragent,
			int retailerid, boolean iscollected, int type, String ip, PackageMasterRepository packagemasterRepository,
			BulkServiceHistoryRepository bulkservicehistoryRepository, ProductTypeService pt, CommonClass c,
			CASAPI casapi,double dueamount,double paidamount,String remarks,String comments,int billtype) {
		this.name = thread;
//		t = new Thread(this, name);
		this.smartcard_List = new ArrayList<>(smartcard_List);
		this.package_id = package_id;
		this.useragent = useragent;
		this.retailerid = retailerid;
		this.iscollected = iscollected;
		this.type = type;
		this.ip = ip;
		this.packagemasterRepository = packagemasterRepository;
		this.bulkservicehistoryRepository = bulkservicehistoryRepository;
		this.pt = pt;
		this.c = c;
		this.casapi = casapi;
		this.dueamount=dueamount;
		this.paidamount=paidamount;
		this.remarks=remarks;
		this.comments=comments;
		this.billtype=billtype;
		
		
//		t.start();
	}

	@Override
	public void run() {
		try {
			System.out.println("testing***********:" + package_id);
			List<Integer> product_list = package_id.stream().map(s -> Integer.parseInt(s)).collect(Collectors.toList());
			for (String smartcard : smartcard_List) {
				String result = "";
				List<Integer> Idlist = new ArrayList<>();// converting value
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				String adding_product_ids_addon = "0";
				String addon_Product_id = "0";
				System.out.println("error:" + product_list);
				adding_product_ids_addon = (StringUtils.join(product_list, ","));// order id
				System.out.println("selectedlist:" + adding_product_ids_addon);
				String selectedaddonidlist = packagemasterRepository.packageIdList(adding_product_ids_addon,
						sub.getCastype(), pt.addontype);// getting package master id

				System.out.println("selectedaddonidlist*********:" + selectedaddonidlist);

				String[] idvalue = selectedaddonidlist.split(",");

				for (String pa : idvalue) {
					Idlist.add(Integer.parseInt(pa));// order id list
				}
				System.out.println("idlist  :  " + Idlist);
				System.out.println("adding_product_ids_addon  :  " + adding_product_ids_addon);
				if (c.getCountBySmartcard(smartcard) == 1) {

					if (c.checkSmartcardExpiryStatus(smartcard)) {

						// ===================================================================================

						String existproductlist = c.GetCardCurrentChannellist(smartcard, useragent);

						System.out.println("existproductlist   :  " + existproductlist);

//						addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard, existproductlist,
//								adding_product_ids_addon, sub.getCastype());

						addon_Product_id = packagemasterRepository.getAllAddonPackageBulk(smartcard, existproductlist,
								selectedaddonidlist, sub.getCastype());
						System.out.println("addon_Product_id   :  " + addon_Product_id);
						addon_Product_id = addon_Product_id == null ? "0" : addon_Product_id;

						if (addon_Product_id.equals("0")) {

							result = casapi.productremove(smartcard, Idlist, useragent, remarks+ pt.bulkAddonRemoveRemarks,
									retailerid, iscollected, ip, type,comments,0,"0",billtype);//plantype 0 and plan is 0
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
//				System.out.println("svalue:" + s);
				if (Idlist.size() > 0) {
					for (Integer i : Idlist) {
						s.append(i).append(",");
					}
				}
				BulkServiceHistory blog = new BulkServiceHistory();

				blog.setRemarks(pt.bulkAddonRemovefilterRemarks);
				blog.setPackageid(s != null ? s.toString().substring(0, s.length() - 1) : "0");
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
