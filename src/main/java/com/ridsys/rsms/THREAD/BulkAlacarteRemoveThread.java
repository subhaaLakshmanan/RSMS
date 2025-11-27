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

public class BulkAlacarteRemoveThread extends Thread {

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
	

	public BulkAlacarteRemoveThread(String thread, List<String> smartcard_List, List<String> package_id, int useragent,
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
			Thread.sleep(250);
			System.out.println("pacakgeid:" + package_id);
			List<Integer> product_list = package_id.stream().map(s -> Integer.parseInt(s)).collect(Collectors.toList());
			String adding_product_ids_alacarte = (StringUtils.join(product_list, ","));
			for (String smartcard : smartcard_List) {
				String result = "";
				SubscriberAccounts sub = c.getSubAccountsDetailsBySmartcard(smartcard);
				List<Integer> Idlist = new ArrayList<>();
				StringBuilder s = new StringBuilder();
				String selectedalacarteidlist = packagemasterRepository.packageIdList(adding_product_ids_alacarte,
						sub.getCastype(), pt.channeltype);// getting package master id

				System.out.println("selectedalacarteidlist:" + selectedalacarteidlist);
				String[] idvalue = selectedalacarteidlist.split(",");
				for (String pa : idvalue) {
					Idlist.add(Integer.parseInt(pa));
				}
				if (Idlist != null && !Idlist.isEmpty()) {

					for (Integer i : Idlist) {
						s.append(i).append(",");
					}
				}

				System.out.println("s:" + s);
				if (c.getCountBySmartcard(smartcard) == 1) {
					System.out.println("product_list:" + product_list + "smartcard:" + smartcard);
					if (c.checkSmartcardExpiryStatus(smartcard)) {
						System.out.println("smartcard:" + smartcard);

						String get_channel_id = "";
						get_channel_id = s != null ? s.substring(0, s.length() - 1) : "0";
						System.out.println("getchannelid" + get_channel_id);

						List<String> channel_id = packagemasterRepository.getReferenceIdByPackageid(get_channel_id);
						System.out.println("channel_id  :  *********" + channel_id);
						String passing_channel_id = "";
						if (!channel_id.isEmpty() && channel_id != null) {
							StringBuilder s1 = new StringBuilder();
							for (String i : channel_id) {
								s1.append(i).append(",");
							}

							passing_channel_id = s1 != null ? s1.substring(0, s1.length() - 1) : "0";
						}
						System.out.println("passing_channel_id   " + passing_channel_id);
						int check = c.checkAlacarteExpiry(smartcard, passing_channel_id);

						if (check != 0) {

							// alacarte

							result = casapi.productremove(smartcard, Idlist, useragent, remarks+ pt.bulkAlacarteRemoveRemarks,
									retailerid, iscollected, ip, type, comments,0,"0",billtype);//plantype 0 and plan 0

							if (result.equals("Success")) {

								result = "Product Removed Successfully";
								System.out.println(result);
							} else {
								System.out.println(" Product  removed");

							}
						} else { // alacarte
							result = " Product Not Exist";
							System.out.println(" Product Not Exist");
						}

					} else {
						result = "Card Already Expired! ";
					}

				}

				else {
					result = "Smartcard Does Not Exist";
				}

				for (Integer i : Idlist) {
					s.append(i).append(",");
				}
				BulkServiceHistory blog = new BulkServiceHistory();
				blog.setRemarks(pt.bulkAlacarteRemovefilterRemarks);
				blog.setPackageid(s != null ? s.substring(0, s.length() - 1) : "0");
				blog.setCreateddate(Dateformat.getcurrentdatetime());
				blog.setSmartcard(smartcard);
				blog.setStatus(result);
				bulkservicehistoryRepository.save(blog);

			}

		} catch (Exception e) {
			System.out.println("Exception in bulk alacarte remove thread:" + e.getMessage());
		}

	}
}
