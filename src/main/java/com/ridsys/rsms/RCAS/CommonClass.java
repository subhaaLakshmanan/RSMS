package com.ridsys.rsms.RCAS;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ridsys.rsms.DTO.OperatorDTO;
import com.ridsys.rsms.DTO.PackageInformation;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.SmartcardRechargeDTO;
import com.ridsys.rsms.DTO.SubscriberAccountsDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.models.ActivationLog;
import com.ridsys.rsms.models.AddonpackageLog;
import com.ridsys.rsms.models.AddonpackageMst;
import com.ridsys.rsms.models.Alacarte;
import com.ridsys.rsms.models.AlacarteHistory;
import com.ridsys.rsms.models.AlacarteLog;
import com.ridsys.rsms.models.AreaMst;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.ChannelServiceLog;
import com.ridsys.rsms.models.DeactivationLog;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.ForceTuning;
import com.ridsys.rsms.models.MailLog;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MessageLog;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.PackageLog;
import com.ridsys.rsms.models.PackageMaster;
import com.ridsys.rsms.models.RepairMst;
import com.ridsys.rsms.models.RepairSmartcard;
import com.ridsys.rsms.models.ScrollVersion;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.StreetMst;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberAddonPackageHistory;
import com.ridsys.rsms.models.SubscriberPackageHistory;
import com.ridsys.rsms.models.SubscriberPvrInfo;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.models.smartcardRecharge;
import com.ridsys.rsms.repository.ActivationLogRepository;
import com.ridsys.rsms.repository.AddonpackageLogRepository;
import com.ridsys.rsms.repository.AddonpackageMstRepository;
import com.ridsys.rsms.repository.AlacarteHistoryRepository;
import com.ridsys.rsms.repository.AlacarteLogRepository;
import com.ridsys.rsms.repository.AlacarteRepository;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.ChannelServiceLogRepository;
import com.ridsys.rsms.repository.DeactivationLogRepository;
import com.ridsys.rsms.repository.DiscountMstRepository;
import com.ridsys.rsms.repository.FingerprintRepository;
import com.ridsys.rsms.repository.ForceTuningRepository;
import com.ridsys.rsms.repository.MailLogRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.MessageLogRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.PackageLogRepository;
import com.ridsys.rsms.repository.PackageMasterRepository;
import com.ridsys.rsms.repository.PackagePlanRepository;
import com.ridsys.rsms.repository.RepairMstRepository;
import com.ridsys.rsms.repository.RepairSmartcardRepository;
import com.ridsys.rsms.repository.RetailerMasterRepository;
import com.ridsys.rsms.repository.RoleRepository;
import com.ridsys.rsms.repository.ScrollVersionRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.StreetMstRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberAddonPackageHistoryRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.repository.SubscriberPVRInforRepository;
import com.ridsys.rsms.repository.SubscriberPackageHistoryRepository;
import com.ridsys.rsms.repository.addonpackageRepository;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class CommonClass {
	private CasMasterRepository casmasterRepository;
	private MasterRepository masterRepository;
	@Autowired
	private SubscriberAccountsRepository subscriberaccountsRepository;
	@Autowired
	private SubscriberPVRInforRepository subscriberpvrinfoRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private FingerprintRepository fingerprintRepository;
	@Autowired
	private ScrollVersionRepository scrollversionRepository;
	@Autowired
	private MessageHistoryRepository messagehistoryRepository;
	@Autowired
	private MessageLogRepository messagelogRepository;
	@Autowired
	private ForceTuningRepository forcetuningRepository;
	@Autowired
	private MailLogRepository maillogRepository;
	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;
	@Autowired
	private RepairSmartcardRepository repairsmartcardRepository;
	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;
	@Autowired
	private PackageMasterRepository packagemasterRepository;
	@Autowired
	private ActivationLogRepository activationlogRepository;
	@Autowired
	private IsactiveService is;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private ChannelServiceLogRepository channelservicelogRepository;
	@Autowired
	private SubscriberPackageHistoryRepository subscriberpackagehistoryRepository;
	@Autowired
	private PackageLogRepository packagelogRepository;
	@Autowired
	private SubscriberAddonPackageHistoryRepository subscriberaddonpackhistoryRepository;
	@Autowired
	private AddonpackageMstRepository addonpackagemstRepository;
	@Autowired
	private AddonpackageLogRepository addonpackagelogRepository;
	@Autowired
	private addonpackageRepository addonpackRepository;
	@Autowired
	private AlacarteRepository alacarteRepository;
	@Autowired
	private AlacarteLogRepository alacartelogRepository;
	@Autowired
	private AlacarteHistoryRepository alacartehistoryRepository;
	@Autowired
	private DeactivationLogRepository deactivationlogRepository;
	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private StreetMstRepository streetmstRepository;
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private SmartcardRechargeRepository smartcardrechargeRepository;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private DiscountMstRepository discountmstRepository;
	@Autowired
	private RetailerMasterRepository retailermasterRepository;
	@Autowired
	private PackagePlanRepository packageplanRepository;
	@Autowired
	private AgentRemarks ar;
	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	public CommonClass(CasMasterRepository casmasterRepository, MasterRepository masterRepository) {
		this.casmasterRepository = casmasterRepository;
		this.masterRepository = masterRepository;
	}

	public String getpin(String smartcard) {
		String pin = "";
		try {
			if (smartcard != null && !smartcard.equals("")) {
				pin = subscriberaccountsRepository.getPinBySmartcard(smartcard);
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return pin;
	}

	public int getoperatorid(String smartcard) {
		int opid = 0;
		try {
			opid = subscriberaccountsRepository.getOperatoridBySmartcard(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return opid;
	}

	public int getcasproductid(int packageid, int castype) {
		int casproductid = 0;
		try {
			casproductid = packagemasterRepository.getcasproductid(packageid, castype);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return casproductid;

	}

	public int getpreActivepacakgeId(String smartcard) {
		int packid = 0;
		try {
			packid = smartcardpackageRepository.getExistingActivePackageId(smartcard);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return packid;
	}

	public boolean update_smartcard_package(String smartcard, int package_id, String expiry_date,
			boolean is_recurring) {
		boolean result = false;
		try {

			if (smartcardpackageRepository.update_smartcard_package(smartcard, package_id, expiry_date,
					is_recurring) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class smartcard package update:" + e.getMessage());
		}
		return result;
	}

	public String getexpirydatepackage(String smartcard, int packageid) {
		String expirydate = "";
		try {
			expirydate = smartcardpackageRepository.getexpiry_date_package(smartcard, packageid).getExpirydate();

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return expirydate;
	}

	public int update_subscriber_accounts_activation(String smartcard) {
		int res = 0;
		try {
			res = subscriberaccountsRepository.update_subscriber_accounts_activation(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public String getoperatorname(int lcoid) {
		String operatorname = "";
		try {
			operatorname = operatorRepository.findOperatorNameByOpid(lcoid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return operatorname;
	}

	public boolean insert_smartcard_package(String smartcard, int package_id, String expiry_date, int castype,
			boolean is_recuring, boolean isactive) {
		boolean result = false;
		try {
			SmartcardPackage sp = new SmartcardPackage(smartcard, isactive, package_id, expiry_date, castype,
					is_recuring, Dateformat.getcurrentdatetime());
			smartcardpackageRepository.save(sp);
			if (sp != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert smartcard package:" + e.getMessage());
		}
		return result;

	}

	public int getcustomerid(String smartcard) {
		int customerid = 0;
		try {
			String custid = subscriberaccountsRepository.getcustomeridBySmartcard(smartcard);
			customerid = Integer.parseInt(custid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return customerid;
	}

	public int getSmartcardAllocationcastype(String smartcard) {
		int castype = 0;
		try {
			castype = smartcardallocationRepository.getCastype(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return castype;
	}

	public List<PackageMasterDTO> getACTIVEpackageinfo(String smartcard, int castype) {
		List<PackageMasterDTO> list = new ArrayList<>();
		DecimalFormat df2 = new DecimalFormat(".##");
		try {
			list = packagemasterRepository.getCardActiveProductIdListOldRecord(smartcard, castype);
//			for (PackageMasterDTO pm : list) {
//				String exp_date = Dateformat.ymdhmss(pm.getExpirydate());
//				String cur_date = Dateformat.getcurrentdates();
//				int no_of_days = getdifferdays(exp_date, Dateformat.get_slab_date());
//				int valid_days = getdifferdays(exp_date, cur_date);
//				PackageMasterDTO pmt = new PackageMasterDTO();
//
//				if (no_of_days > 0) {
//
//					pmt.setSlapdate(Dateformat.get_slab_date());
//
//					double rf_amount = 0.0;
//
//					if (pm.getType() == pt.abvastype) {// type 3 for abvcas
//
//						rf_amount = amount_calculationbytype(no_of_days, pm.getPackageid(), castype, pt.abvastype);
//
//					} else {
//						rf_amount = amount_calculation(no_of_days, pm.getPackageid()); // refund amount calculation
//					}
//					pmt.setRefundproductrate(Double.parseDouble(df2.format(rf_amount)));
//
//				} else {
//					pmt.setSlapdate(exp_date);
//
//				}
//
//				if (valid_days > 0) {
//					pmt.setValiddate(String.valueOf(valid_days));
//
//				} else {
//					pmt.setValiddate("N/A");
//
//				}
//
//			}
//			

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return list;
	}

	public int getdifferdays(String expiry_date, String slab_date) {
		int days = 0;
		try {

			days = smartcardpackageRepository.getdifferentdays(expiry_date, slab_date);

		} catch (Exception e) {
			System.out.println("Exception in get different days:" + e.getMessage());
		}
		return days > 0 ? days : 0;

	}

	public boolean is_not_expierd(String expiry_date) { // previousdate
		boolean result = false;
		try {

			Date ex_date = Dateformat.converttodateymdhms(expiry_date);

			Date curdate = Dateformat.get_current_ymdhms();
			if (ex_date.after(curdate)) {
				result = true;
			}

		} catch (Exception e) {
			
			System.out.println("Exception in common class check expired or not expired" + e.getMessage());
		}
		return result;
	}

	public String checkSmartAllocation(String smartcard, String boxid, int opid, boolean isallocated,
			boolean deallocated) {
		String result = "";
		try {
			// Check count of current allocation
			int sallocCount = smartcardallocationRepository.getCountBySmartcardBoidOpid(smartcard, boxid, opid);

			// Update allocation if no current allocation exists
//			if (sallocCount == 0) {
//				smartcardallocationRepository.updateAllocation(smartcard, boxid, opid, isallocated, deallocated);
//			}

			// Check count of subscriber accounts for the given smartcard and box ID
			int subscriberCount = subscriberaccountsRepository.getcountBySmartcardBoxid(smartcard, boxid);
			System.out.println("salloccount" + sallocCount + "subscriber" + subscriberCount);
			// Determine result based on allocation and subscriber counts
			if (sallocCount == 0 && subscriberCount == 0) {
				result = "The Smartcard and Box ID are allocated to another Operator.";
			} else if (sallocCount == 1 && subscriberCount == 0) {
				result = "Success";
			} else if (subscriberCount > 0) {
				result = "The Smartcard ID and Box ID are already allocated to another Subscriber.";
			}

		} catch (Exception e) {
			result = "An error occurred: " + e.getMessage();
			System.err.println("Exception in checkSmartAllocation: " + e.getMessage());
		}
		return result;
	}

	public int updatekvcasScroll(int id) {
		int result = 0;
		try {
			result = scrollversionRepository.updatekvcasScroll(id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateoperatorGroupId(String groupid, int lcoid)

	{
		int result = 0;
		try {
			result = operatorRepository.updategroupid(groupid, lcoid);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public boolean insert_smartcard_allocation(int castype, String smartcard, String box_id, int opid,
			boolean isallocated, boolean isactive, boolean isdelete) {
		boolean result = false;
		try {
			SmartcardAllocation sa = new SmartcardAllocation(castype, smartcard, box_id, opid, isallocated, isactive,
					isdelete, Dateformat.getcurrentdatetime(), Dateformat.getcurrentdatetime());
			smartcardallocationRepository.save(sa);
			if (sa != null) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class insert smartcard alocation:" + e.getMessage());
		}
		return result;
	}

	public int updatesmartcardoperator(String smartcard, int lcoid, boolean isallocated, boolean deallocated) {
		int result = 0;
		try {
			result = smartcardallocationRepository.updateoperator(smartcard, lcoid, isallocated, deallocated);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateforceScroll(int id) {
		int result = 0;
		try {
			result = scrollversionRepository.updateforceScroll(id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateforceMessage(int castype) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateMessageBycastype(castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public boolean insert_subscriber_accounts(String smartcard, String boxid, int subid, int castype,
			String customer_id, String pin, boolean isblock) {
		boolean result = false;
		try {
			SubscriberAccounts sc = new SubscriberAccounts(smartcard, customer_id, boxid, castype, subid, pin, isblock,
					Dateformat.getcurrentdatetime());
			subscriberaccountsRepository.save(sc);
			if (sc != null) {
				result = true;
			}
		} catch (Exception e) {
			result = false;
			System.out.println("Exception in class insert subscriber accounts:" + e.getMessage());
		}

		System.out.println("insert smartcard result:" + result);
		return result;
	}

	public boolean update_smartcard_allocation(String smartcard, int sub_id, int new_opid) {
		boolean result = false;
		try {

			if (smartcardallocationRepository.updateisAllocation(smartcard, new_opid, sub_id) > 0) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class update smartcard allocation:" + e.getMessage());
		}
		return result;

	}

	public boolean delete_inventory(String smartcard, String boxi_id) {
		boolean result = false;
		try {

			if (smartcardallocationRepository.deleteDeallocatedSmartcard(smartcard, boxi_id) > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			result = false;
		}
		return result;
	}

	public int updateMessage(String intendid, String intendto, int castype) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateForceMessage(intendid, intendto, castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int updateMessageHistory(boolean force, boolean delete, int id) {
		int result = 0;
		try {
			result = messagehistoryRepository.updateMessageHistory(force, delete, id);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public SubscriberPvrInfo getpvrinfo(String smartcard) {
		SubscriberPvrInfo pvrinfo = new SubscriberPvrInfo();
		try {

			pvrinfo = subscriberpvrinfoRepository.getPVRInfo(smartcard);
		} catch (Exception e) {
			System.out.println("Exception" + e.getMessage());
		}
		return pvrinfo;
	}

	public Master getmaster(int castype) {
		Master master = new Master();
		try {
			System.out.println("castype:" + castype);

			master = masterRepository.findByCastype(castype);
		} catch (Exception e) {
			System.out.println("Exception in common class get serverip:" + e.getMessage());
		}
		return master;
	}

	public int getcascount(int castype) {
		int count = 0;
		try {
			System.out.println("castype" + castype);

			count = casmasterRepository.getCountByCastype(castype);

		} catch (Exception e) {
			System.out.println("Exception in get cas count:" + e.getMessage());
		}
		System.out.println("count:" + count);
		return count;
	}

	public Master getmaster() {
		Master m = new Master();
		try {
			m = masterRepository.getmaster();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return m;
	}

	public Master getmastercastype(int castype) {
		Master m = new Master();
		try {
			m = masterRepository.findByCastype(castype);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return m;
	}

	public List<CasMaster> getallActiveCasList() {
		List<CasMaster> list = new ArrayList<>();
		try {
			list = casmasterRepository.findallisactive();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return list;
	}

	public String getServerIp(int castype) {
		String ip = "";
		try {
			System.out.println("castype:" + castype);

			ip = masterRepository.findByCastype(castype).getServerIp();
		} catch (Exception e) {
			System.out.println("Exception in common class get serverip:" + e.getMessage());
		}
		return ip;
	}

	public int getServerPort(int castype) {
		int port = 0;
		try {
			System.out.println("castype:" + castype);

			String po = masterRepository.findByCastype(castype).getServerPort();
			port = Integer.parseInt(po);
		} catch (Exception e) {
			System.out.println("Exception in common class get serverip:" + e.getMessage());
		}
		return port;
	}

	public int getlcogroupid(int opid) {
		int lcogroupid = 0;
		try {
			lcogroupid = operatorRepository.getlcogroupid(opid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return lcogroupid;
	}

	public int getmaxscrollId() {
		int id = 0;
		try {
			id = scrollversionRepository.getmaxId();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public int getmaxMessageId() {
		int id = 0;
		try {
			id = messagehistoryRepository.getMaxId();
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public int getMaxSubId() {
		int id = 0;
		try {
			id = subscribermstRepository.getMaxSubId();

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public boolean finger_print_log_new(String intend_id, String message, String position, String bg_color,
			String font_size, String font_color, String duration, String start_date, String end_date, String repeat_for,
			int castype, String time_gap, String transparancy, String fp_type, String type, String intend_to,
			boolean is_resend, boolean isforce, int service_id, String position_type, String x, String y,
			String show_style, String remarks) {
		boolean result = false;
		try {

			System.out.println("String intend_id :" + intend_id + "String message: " + message + " String position :"
					+ position + " String bg_color: " + bg_color + "String font_size:" + font_size
					+ " String font_color :" + time_gap + " String transparancy :" + transparancy + " String fp_type :"
					+ fp_type + " String typ :" + type + " String intend_to:" + intend_to + " boolean is_resend :"
					+ is_resend + " boolean isforce :" + isforce + " int service_id:" + service_id + ""
					+ " String show_style:" + show_style + "");

			if (!font_color.contains("null") || !bg_color.contains("null") || !transparancy.contains("null")
					|| service_id != 0 || !font_size.contains("null")) {
				font_color = font_color;
				bg_color = bg_color;
				transparancy = transparancy;
				service_id = service_id;
				font_size = font_size;

			} else {
				font_color = "0";
				bg_color = "0";
				transparancy = "0";
				service_id = 0;
				font_size = "0";
			}
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(bg_color, duration, font_color, font_size, intend_id, message, position,
					repeat_for, start_date, end_date, castype, position_type, Integer.parseInt(x), Integer.parseInt(y),
					type, fp_type, time_gap, transparancy, isforce, s_id, intend_to, Dateformat.getcurrentdatetime());

			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;

			}

		} catch (Exception e) {
			System.out.println("Eception in send log:" + e.getMessage());
		}
		return result;

	}

	public boolean finger_print_log(String intendid, String intend_to, String message, String position,
			String background_color, String font_size, String font_color, String duration, String fp_type, String sdate,
			String edate, String type, String coverttype, String repeat, int castype, String position_type, String x,
			String y, String trans, String time_gap, boolean isf, String service_id, String remarks) {
		boolean result = false;
		try {
			int s_id = Integer.valueOf(service_id);
			Fingerprint fpl = new Fingerprint(background_color, duration, font_color, font_size, intendid, message,
					position, repeat, edate, castype, position_type, Integer.parseInt(x), Integer.parseInt(y), type,
					fp_type, time_gap, trans, isf, s_id, intend_to, sdate, Dateformat.getcurrentdatetime());
			fingerprintRepository.save(fpl);
			if (fpl != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in fingerprint stop log" + e.getMessage());
		}
		return result;

	}

	public void insert_scroll_version(String scroll_msg, String scroll_font_size, String scroll_position,
			int scroll_version, String scroll_color, String intend_to, String intend_id, String repeat_for,
			String duration, String time_gap, String language_type, String scroll_bg_color, String transparency,
			int castype, boolean is_force, boolean is_resend, int serviceId, String remarks) {
		try {

			scroll_color = scroll_color.contains("null") ? "0" : scroll_color;
			scroll_bg_color = scroll_bg_color.contains("null") ? "0" : scroll_bg_color;
			transparency = (transparency == null) ? "0" : transparency;
			serviceId = serviceId == 0 ? 0 : serviceId;
			scroll_font_size = (scroll_font_size == null) ? "0" : scroll_font_size;
			repeat_for = (repeat_for == null) ? "0" : repeat_for;
			time_gap = (time_gap == null) ? "0" : time_gap;
			scroll_position = (scroll_position == null) ? "0" : scroll_position;
			scroll_version = scroll_version == 0 ? 0 : scroll_version;
			language_type = (language_type == null) ? "0" : language_type;

			ScrollVersion sc = new ScrollVersion(scroll_msg, scroll_font_size, scroll_position, scroll_version,
					scroll_color, intend_id, intend_to, time_gap, repeat_for, duration, language_type, scroll_bg_color,
					transparency, castype, is_force, is_resend, serviceId, Dateformat.getcurrentdatetime());

			scrollversionRepository.save(sc);

		} catch (Exception e) {
			System.out.println("Eception in send scroll common class:" + e.getMessage());
		}
	}

	public void insert_mesage_historynew(String intend_id, String intend_to, String msg_content, String font_color,
			String bg_color, String repeat_for, String duration, String time_gap, String force_msg, int castype,
			boolean is_resend, String transparency, int serviceid, String fsize, String remarks) {
		try {
			boolean forcemsg = false;
			if (force_msg.equals("1")) {
				forcemsg = true;
			} else {
				forcemsg = false;
			}

			if (!font_color.contains("null") || !bg_color.contains("null") || !transparency.contains("null")
					|| serviceid != 0 || !fsize.contains("null")) {
				font_color = font_color;
				bg_color = bg_color;
				transparency = transparency;
				serviceid = serviceid;
				fsize = fsize;

			} else {
				font_color = "0";
				bg_color = "0";
				transparency = "0";
				serviceid = 0;
				fsize = "0";
			}
			MessageHistory mh = new MessageHistory(intend_id, intend_to, msg_content, font_color, bg_color, repeat_for,
					duration, time_gap, forcemsg, castype, is_resend, transparency, serviceid, fsize,
					Dateformat.getcurrentdatetime());
			messagehistoryRepository.save(mh);

		} catch (Exception e) {
			System.out.println("Eception in insert message history:" + e.getMessage());
		}
	}

	public void insert_message_log(String msg_content, String intend_id, String intend_to, String force_msg,
			String delete_msg, String no_of_time, String duration, String time_gap, String font_color, String bg_color,
			int castype) {
		try {
			MessageLog ml = new MessageLog(msg_content, intend_id, intend_to, Boolean.parseBoolean(force_msg),
					Boolean.parseBoolean(delete_msg), no_of_time, duration, time_gap, font_color, bg_color,
					Dateformat.getcurrentdatetime(), castype);
			messagelogRepository.save(ml);
		} catch (Exception e) {
			System.out.println("Eception in common class insert message log:" + e.getMessage());
		}
	}

	public void insert_message_historynew(String intend_id, String intend_to, String msg_content, String font_color,
			String bg_color, String repeat_for, String duration, String time_gap, String force_msg, int castype,
			boolean is_resend, String transparency, int serviceid, String fsize, String remarks,
			String transaction_id) {
		try {
			String font_color1 = "";
			String bg_color1 = "";
			String transaparancy1 = "";
			int serviceid1 = 0;
			boolean forcemsg = false;
			String fsize1 = "";
			System.out.println("forcemsg**&&&&" + force_msg);

			if (force_msg.equals("1")) {
				forcemsg = true;
			} else {
				forcemsg = false;
			}
			if (!font_color.contains("null") || !bg_color.contains("null") || !transparency.contains("null")
					|| serviceid != 0 || !fsize.contains("null")) {
				font_color1 = font_color;
				bg_color1 = bg_color;
				transaparancy1 = transparency;
				serviceid1 = serviceid;
				fsize1 = fsize;

			} else {
				font_color1 = "0";
				bg_color1 = "0";
				transaparancy1 = "0";
				serviceid1 = 0;
				fsize1 = "0";
			}
			MessageHistory mh = new MessageHistory(intend_id, intend_to, msg_content, font_color1, bg_color1,
					repeat_for, duration, time_gap, forcemsg, castype, is_resend, transparency, serviceid1, fsize1,
					transaction_id, Dateformat.getcurrentdatetime());
			messagehistoryRepository.save(mh);

		} catch (Exception e) {
			System.out.println("Eception in common class insert message history:" + e.getMessage());
		}
	}

	public void insert_message_log(String msg_content, String intend_id, String intend_to, String force_msg,
			String delete_msg, String no_of_time, String duration, String time_gap, String font_color, String bg_color,
			String transaction_id, int castype, boolean isresend) {
		try {

			MessageLog ml = new MessageLog(msg_content, intend_id, intend_to, Boolean.parseBoolean(force_msg),
					Boolean.parseBoolean(delete_msg), no_of_time, duration, time_gap, font_color, bg_color,
					transaction_id, Dateformat.getcurrentdatetime(), castype, isresend);
			messagelogRepository.save(ml);

		} catch (Exception e) {
			System.out.println("Eception in common class insert message log:" + e.getMessage());
		}
	}

	public boolean forcetuning_log(String intend_id, String intend_to, int castype) {
		boolean result = false;
		try {
			IsactiveService is = new IsactiveService();
			ForceTuning ft = new ForceTuning(intend_id, intend_to, is.true_isactive, Dateformat.getcurrentdatetime(),
					castype);
			forcetuningRepository.save(ft);

		} catch (Exception e) {
			System.out.println("Exception in common class force tuning insert:" + e.getMessage());
		}
		return result;

	}

	public void insert_mail_log(String intend_id, String intend_to, String sender, String mail_title, String message,
			String expiry_date, boolean is_resend, int castype, int mail_id) {
		try {
			String cur_date = Dateformat.getcurrentdates();
			if (expiry_date.length() > 0) {
				expiry_date = expiry_date;
			} else {
				expiry_date = cur_date;
			}
			MailLog m = new MailLog(intend_id, intend_to, sender, mail_title, message, expiry_date, is_resend, castype,
					mail_id, Dateformat.getcurrentdatetime());

			maillogRepository.save(m);
		} catch (Exception e) {
			System.out.println("Eception in common class insert mail log:" + e.getMessage());
		}
	}

	public boolean edit_smartcard_allocation(String new_smartcard, String new_boxid, String old_smartcard,
			String old_boxid, int id) {
		boolean result = false;
		try {

			SmartcardAllocation sm = smartcardallocationRepository.getById(id);
			sm.setSmartcard(new_smartcard);
			sm.setBoxid(new_boxid);
			smartcardallocationRepository.save(sm);
			if (sm != null) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception in common class smartcard allocation edit:" + e.getMessage());
		}
		return result;

	}

	public boolean update_smartcard_allocation_opid(String smartcard, int newopid, boolean isemi, double total_amount,
			boolean isallocated, boolean deallocated) {
		boolean result = false;
		try {

			if (smartcardallocationRepository.updateSmartcardAllocation(smartcard, newopid, isemi, total_amount,
					isallocated, deallocated) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update smartcard allocation:" + e.getMessage());
		}
		return result;
	}

	public boolean update_smartcard_deallocation(String smartcard, String boxid) {
		boolean result = false;
		try {
			if (smartcardallocationRepository.updateDeallocationSmartcard(smartcard, boxid) > 0) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("exception in common class update deallocation smartcard:" + e.getMessage());
		}
		return result;
	}

	public boolean update_defective_smartcard_allocation(String smartcard, String boxid, String remarks,
			boolean isdefective, boolean isallocated, boolean deallocated, int opid) {
		boolean flag = false;
		try {
			smartcardallocationRepository.updatedefectivesmartcard(smartcard, boxid, isdefective, isallocated,
					deallocated);
			int scount = subscriberaccountsRepository.getcountBySmartcardBoxid(smartcard, boxid);

			if (scount == 1) {

				subscriberaccountsRepository.updateIsactive(smartcard, isallocated);
			}

			RepairSmartcard rs = new RepairSmartcard(smartcard, boxid, opid, remarks, Dateformat.getcurrentdatetime());

			repairsmartcardRepository.save(rs);
			if (rs != null) {
				flag = true;
			}

		} catch (Exception e) {
			flag = false;
			System.out.println("Exception in common class update defective smartcard:" + e.getMessage());
		}
		return flag;
	}

	public int getexistingpackage_id(String smartcard) {
		int result = 0;
		try {
			result = smartcardpackageRepository.getExistingPackageId(smartcard);

		} catch (Exception e) {

			System.out.println("Exception in common class find existing package id:" + e.getMessage());
		}
		return result;

	}

	public boolean activation_log(String smartcard, String intend_to, int package_id, int castype, int sub_id,
			String productname) {
		boolean result = false;
		try {

			ActivationLog al = new ActivationLog(intend_to, is.activation_servicetype, sub_id, package_id, productname,
					smartcard, castype, Dateformat.getcurrentdatetime());

			activationlogRepository.save(al);
			if (al != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert activation log:" + e.getMessage());
		}
		return result;
	}

	public String getAuthorizedChannelListBySubscriber(String smartcard) {
		String result = "";
		try {

			result = packagemasterRepository.getallChannellist(smartcard);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		System.out.println("allauthorizedchannelist:" + result);
		return result;
	}

	public boolean channel_service_log(String smartcard, String intend_to, int castype, int sub_id) {
		boolean result = false;
		try {
			ChannelServiceLog ch = new ChannelServiceLog(intend_to, sub_id, smartcard, castype,
					getAuthorizedChannelListBySubscriber(smartcard), Dateformat.getcurrentdatetime());
			channelservicelogRepository.save(ch);
			if (ch != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert channel service log:" + e.getMessage());
		}
		return result;

	}

	public boolean subscriber_package_history_log(String smartcard, int package_id, String expiry_date, int castype,
			int sub_id) {
		boolean result = false;
		try {

			SubscriberPackageHistory sph = new SubscriberPackageHistory(sub_id,
					smartcardpackageRepository.getBySmartcard(smartcard).getPackageid(), package_id, castype, smartcard,
					Dateformat.getcurrentdatetime(), expiry_date);

			subscriberpackagehistoryRepository.save(sph);
			if (sph != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in insert subscriber package history:" + e.getMessage());
		}

		return result;
	}

	public boolean insert_package_log(int package_id, String expiry_date, String smartcard, int castype, int sub_id,
			String pack_name) {
		boolean result = false;
		try {

			PackageLog pl = new PackageLog(package_id, pack_name, sub_id, expiry_date,
					packagemasterRepository.getChannellist(smartcard), smartcard, castype,
					Dateformat.getCurrentDatetime());
			packagelogRepository.save(pl);

			if (pl != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class insert package log:" + e.getMessage());
		}
		return result;
	}

	public boolean subscriber_addonpackage_history_log(String smartcard, int addon_package_id, String expiry_date,
			int castype, int sub_id) {
		boolean result = false;
		try {

			SubscriberAddonPackageHistory saph = new SubscriberAddonPackageHistory(sub_id, addon_package_id,
					addonpackagemstRepository.getBySmartcard(smartcard).getPackageid(), expiry_date, smartcard, castype,
					Dateformat.getcurrentdatetime());
			subscriberaddonpackhistoryRepository.save(saph);

			if (saph != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class insert addon package history:" + e.getMessage());
		}

		return result;
	}

	public boolean insert_addonpackage_log(String smartcard, int addon_package_id, String expiry_date, int castype,
			int sub_id, String addon_pack_name) {
		boolean result = false;
		try {

			AddonpackageLog al = new AddonpackageLog(sub_id, addon_package_id, expiry_date,
					addonpackRepository.getAddonChannellist(smartcard), is.true_isactive, smartcard, addon_pack_name,
					castype, Dateformat.getcurrentdatetime());

			addonpackagelogRepository.save(al);
			if (al != null) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class insert addon package log:" + e.getMessage());
		}
		return result;

	}

	public boolean insert_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date, int castype,
			int sub_id, int referenceid, boolean is_recurring) {
		boolean result = false;
		try {
			AddonpackageMst am = new AddonpackageMst(sub_id, addonpackage_id, is.initial_double_value, expiry_date,
					addonpackRepository.getChannellistByorderId(referenceid).getAddon_channel_list(), smartcard,
					castype, is_recurring, Dateformat.getcurrentdatetime());

			addonpackagemstRepository.save(am);
			result = true;
		} catch (Exception e) {
			System.out.println("Exception in common class insert addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public int getSubId_By_Smartcard(String smartcard) {
		int result = 0;
		try {
			result = subscriberaccountsRepository.getBySmartcard(smartcard).getSubid();

		} catch (Exception e) {
			System.out.println("Exception in common class get sub id:" + e.getMessage());
		}
		return result;
	}

	public int getSubIdByMobileno(String mobileno) {
		int id = 0;
		try {
			id = subscribermstRepository.getSubIdByMobileno(mobileno);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public void alacarteInsert(String smartcard, int channel_id, String expiry_date, int castype,
			boolean is_recurring) {
		try {

			Alacarte a = new Alacarte(channel_id, smartcard, is.true_isactive, expiry_date, castype, is_recurring,
					Dateformat.getcurrentdatetime());

		} catch (Exception e) {
			System.out.println("Exception in common class insert alacarte:" + e.getMessage());
		}

	}

	public void alacartelogInsert(String smartcard, int product_id, String expiry_date, int castype) {
		try {
			AlacarteLog al = new AlacarteLog(expiry_date, String.valueOf(product_id), smartcard, castype,
					Dateformat.getcurrentdatetime());
			alacartelogRepository.save(al);

		} catch (Exception e) {
			System.out.println("Exception in common class alacarte log insert:" + e.getMessage());
		}
	}

	public void alcarteHistory(String smartcard, int product_id, String expiry_date, int castype) {

		try {

			AlacarteHistory al = new AlacarteHistory(expiry_date,
					String.valueOf(alacarteRepository.getLastAlacarte(smartcard).getChannelid()),
					String.valueOf(product_id), smartcard, castype, Dateformat.getcurrentdatetime());
			alacartehistoryRepository.save(al);

		} catch (Exception e) {
			System.out.println("Exception in common class insert alacarte history:" + e.getMessage());
		}
	}

	public boolean update_package_log(int package_id, String expiry_date, String smartcard) {
		boolean result = false;
		try {

			if (packagelogRepository.updatepackexpirydate(expiry_date, packagelogRepository.getMaxId(smartcard)) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update package log:" + e.getMessage());
		}
		return result;
	}

	public List<Integer> getexistingActiveaddonpackage_idlist(String smartcard) {
		List<Integer> list = new ArrayList<>();
		try {
			list = packagemasterRepository.getallAddonPackages_id(smartcard);

		} catch (Exception e) {
			System.out.println("Exception in common class get existing addon package id:" + e.getMessage());
		}
		return list;

	}

	public boolean update_addonpackage_mst(String smartcard, int addonpackage_id, String expiry_date,
			boolean is_recuring) {
		boolean result = false;
		try {
			if (addonpackagemstRepository.update_Expirydate(smartcard, expiry_date, is_recuring, addonpackage_id) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update addonpackage mst:" + e.getMessage());
		}
		return result;
	}

	public boolean update_addon_package_log(int addon_package_id, String expiry_date, String smartcard) {
		boolean result = false;
		try {

			if (addonpackagelogRepository.updateExpirydate(expiry_date,
					addonpackagelogRepository.getMaxId(smartcard, addon_package_id)) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update addon package log:" + e.getMessage());
		}
		return result;
	}

	public List<Integer> getalacarte_channellist(String smartcard) {
		List<Integer> result = new ArrayList<>();
		try {
			result = alacarteRepository.getalacarte_channellist(smartcard);
		} catch (Exception e) {
			System.out.println("Exception in common class alacarte channellist" + e.getMessage());
		}
		return result;
	}

	public void alacarteUpdate(String smartcard, int channelid, String expiry_date, boolean is_recuring) {

		try {
			alacarteRepository.updatealacarte(expiry_date, smartcard, is_recuring);

		} catch (Exception e) {
			System.out.println("Exception in common class update alacarte:" + e.getMessage());
		}

	}

	public void alacartelogUpdate(String smartcard, int channelid, String expiry_date) {
		try {

			alacartelogRepository.alacarte_log_update(expiry_date, smartcard,
					alacartelogRepository.getsmartcard_alacrate_max_id(smartcard, channelid), channelid);

		} catch (Exception e) {
			System.out.println("Exception in common class update alacarte log:" + e.getMessage());
		}
	}

	public boolean dectivation_log(String intend_to, String smartcard, int package_id, int castype, int sub_id) {
		boolean result = false;
		try {

			PackageMaster pm = packagemasterRepository.getById(package_id);
			DeactivationLog dl = new DeactivationLog(intend_to, is.deactivation_servicetype, package_id,
					pm.getProductname(), sub_id, smartcard, castype, Dateformat.getcurrentdatetime());

			deactivationlogRepository.save(dl);

		} catch (Exception e) {
			System.out.println("Exception in common class deactivation log:" + e.getMessage());
		}

		return result;
	}

	public boolean updatereplacestatus(String smartcard) {
		boolean result = false;
		try {

			if (subscriberaccountsRepository.updatereplacestatus(smartcard) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println(
					"Exception in common class update replace status of subscriber accounts:" + e.getMessage());
		}
		return result;
	}

	public boolean update_replacedefective_smartcard_allocation(String smartcard, String boxid) {
		boolean flag = false;
		try {

			if (smartcardallocationRepository.updatedefectivesmartcard(smartcard, boxid, is.false_isdefective,
					is.true_isallocated, is.false_deallocated) > 0) {
				flag = true;
			}

		} catch (Exception e) {
			System.out.println(
					"Exception in common class update replace defective smartcard allocation:" + e.getMessage());
		}
		return flag;
	}

	public double amount_calculationbytype(int days, int refernece_id, int castye, int type) { // lco price
		double amount = 0.00;
		DecimalFormat df2 = new DecimalFormat(".##");
		try {
			PackageMaster pm = packagemasterRepository.getByReferenceIdCastype(refernece_id, castye, type);

			double product_rate = pm.getRate();
			double tax = pm.getTax();
			double lco_commision = pm.getLcocommission();
			double selling_price = product_rate + tax;
			double buying_price = selling_price - lco_commision;

			double day_amount = buying_price / 30;
			amount = days * day_amount;

		} catch (Exception e) {
			System.out.println("Exception in common class get amount callculation by pacakge type:" + e.getMessage());
		}

		return Double.valueOf(df2.format(amount));
	}

	public double amount_calculation(int days, int package_id) { // for lco
		double amount = 0.00;
		DecimalFormat df2 = new DecimalFormat(".##");
		try {
			PackageMaster pm = packagemasterRepository.getById(package_id);

			double product_rate = pm.getRate();
			double tax = pm.getTax();
			double lco_commision = pm.getLcocommission();
			double selling_price = product_rate + tax;
			double buying_price = selling_price - lco_commision;

			double day_amount = buying_price / 30;
			amount = days * day_amount;

			Double.valueOf(df2.format(amount));
		} catch (Exception e) {
			System.out.println("Exception in common class amount calculation:" + e.getMessage());
		}

		return Double.valueOf(df2.format(amount));
	}

	public static String getcurrentdatetime() {
		String currentdatetime = "";
		try {
			Date d = new Date();
			SimpleDateFormat formats = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			currentdatetime = formats.format(d);

		} catch (Exception e) {
			System.out.println("Exception C86" + e.getMessage());
		}
		return currentdatetime;
	}

	public boolean isaddonpackageused(String smartcard, int package_id) {
		boolean result = false;
		try {
			if (addonpackagemstRepository.get_count_smartcard_packid(smartcard, package_id) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class check addon used or not:" + e.getMessage());
		}
		return result;
	}

	public List<SmartcardPackage> getallactiveAddonpackdetails(String smartcard, int package_id, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallAddonProduct_details(smartcard, package_id, castype, pt.addontype);

		} catch (Exception e) {
			System.out.println("Exception in common class getall active addon package details:" + e.getMessage());
		}
		return list;

	}

	public List<Integer> getcasproductlist(List<Integer> channellist, int castype) {
		List<Integer> casproductlist = new ArrayList<>();
		try {
			String channel_list = "";

			for (Integer i : channellist) {
				channel_list += i + ",";

			}
			if (channel_list.length() > 0) {

				channel_list = channel_list.substring(0, channel_list.length() - 1);

			} else {
				channel_list = "0";
			}
			casproductlist = packagemasterRepository.getCasproductidlist(channel_list, castype, pt.alacartetype);

		} catch (Exception e) {
			System.out.println("Exception in common class cas product list:" + e.getMessage());
		}
		return casproductlist;
	}

	public boolean alacarteUsed(String smartcard, int product_id) {
		boolean flag = false;
		try {
			int count = alacarteRepository.alacartUsed(smartcard, String.valueOf(product_id));

			if (count == 1) {
				flag = true;
			}
		} catch (Exception e) {
			System.out.println("Exception in common class check alacarte used:" + e.getMessage());
		}
		return flag;
	}

	public List<SmartcardPackage> getallactiveAlacartepackdetails(String smartcard, int package_id, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallAlacarteProduct_details(smartcard, package_id, castype,
					pt.alacartetype);

		} catch (Exception e) {
			System.out.println("Exception in common class get all alacarte product details:" + e.getMessage());
		}
		return list;

	}

	public List<SmartcardPackage> getallactiveBasepackdetailsforabv(String smartcard, int castype) { // active
		List<SmartcardPackage> list = new ArrayList<>();
		try {
			list = smartcardpackageRepository.getallBaseProduct_details(smartcard, castype, pt.basetype);

		} catch (Exception e) {
			System.out.println("Exception in common class get all active base details:" + e.getMessage());
		}
		return list;

	}

	public String getexpiry_date_Addonpackage(String smartcard, int package_id) {
		String result = "";
		try {
			result = addonpackagemstRepository.getBySubId_PackageId(smartcard, package_id).getExpirydate();

		} catch (Exception e) {
			System.out.println("Exception in common class get expiry date:" + e.getMessage());
		}
//	        System.out.println("expiry==" + result);
		return result;
	}

	public String validateSmartcardLength(String smartcard) {
		if (smartcard.length() == 16) {
			String withoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
			return withoutLastDigit.substring(7, withoutLastDigit.length());
		}
		return smartcard;
	}

	public int checkisallocatedtoOperator(String smartcard) {
		int count = 0;
		try {
			count = smartcardallocationRepository.getCountBySmartcard(smartcard);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return count;
	}

	public boolean checkisallocatedtosub(String smartcard, int opid) {
		boolean res = false;
		try {
			Long val = smartcardallocationRepository.checkisallocatedtosub(smartcard, opid);
			res = val != null && val != 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean checksmartcardnew(String smartcard) {
		boolean result = false;
		try {
			int count = subscriberaccountsRepository.checksmartcardnew(smartcard);
			if (count == 1) {
				result = true;
			}
		} catch (Exception e) {
			result = false;
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int checkMobileno(String mobileno) {
		int count = 0;
		try {
			count = subscribermstRepository.getCountByMobile(mobileno);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return count;
	}

	public int getAreaIdByareanameopid(String areaname, int opid) {
		int id = 0;
		try {
			id = areamstRepository.getAreaidByArenameOpid(areaname, opid);
			if (id == 0) {
				AreaMst a = new AreaMst(areaname, opid, is.true_isactive, Dateformat.getCurrentDatetime());
				areamstRepository.save(a);
				id = areamstRepository.getAreaidByArenameOpid(areaname, opid);
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}

		return id;
	}

	public int getStreetIdByStreetnameAreaid(String streetname, int areaid) {
		int id = 0;
		try {
			id = streetmstRepository.getStreetIdByStreetnameAreaid(streetname, areaid);
			if (id == 0) {
				StreetMst sm = new StreetMst(streetname, areaid, is.true_isactive, Dateformat.getcurrentdatetime());
				streetmstRepository.save(sm);
				id = streetmstRepository.getStreetIdByStreetnameAreaid(streetname, areaid);

			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public StreetMst getOneStreetbyoperatorid(int opid) {
		StreetMst sm = new StreetMst();
		try {
			sm = streetmstRepository.getByOpid(opid);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return sm;
	}

	public String uploadFileCommon(MultipartFile file, int type) {
		String result = "";
		try {

			String path = "";
			if (file != null) {
				path = "/var/www/html/subscriber_import";
				File dirchecking = new File(path);
				if (!dirchecking.exists()) {
					System.out.println("directory created");
					dirchecking.mkdirs();
				} else {
					System.out.println("Already Created");
				}
				// validate file type
				if (file.getContentType().endsWith("ms-excel")) {
//					if (opid != 0) {
//						System.out.println("file.getFileName(): " + file.getName() + ", opid: " + opid + ", opid: "
//								+ opid + ", upload: " + isinsert);
//						// save file to desired path
					result = upload(file, type);
//
//					} else {
//						
//						return ResponseEntity.badRequest().body(new MessageResponse("Please select operatorid"));
//					}

				} else {
					result = "Please select a valid file";
//					return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
				}

			} else {
				result = "Please select a valie file";
//				return ResponseEntity.badRequest().body(new MessageResponse("Please select a valid file"));
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
//		if (result.contains("Success")) {
//			return ResponseEntity.status(HttpStatus.OK).body(new MessageResponse(result));
//		} else {
//			return ResponseEntity.badRequest().body(new MessageResponse(result));
//		}
		return result;

	}

	public String upload(MultipartFile file, int type) {
		String result = "";
		try {
			String fileName = file.getOriginalFilename();
			String uploadDir = "";
			if (type == 1) {
				uploadDir = "/var/www/html/bulk_activation";
			} else {
				uploadDir = "/var/www/html/bulk_deactivation";
			}
			String filepath = uploadDir + "/" + fileName;
			saveFile(uploadDir, fileName, file);
			result = filepath;
			System.out.println("upload result:" + result);
		} catch (IOException e) {
			result = e.getMessage();
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public static void saveFile(String uploadDir, String fileName, MultipartFile multipartFile) throws IOException {
		Path uploadPath = Paths.get(uploadDir);
		System.out.println("path:" + uploadPath);

		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		try (InputStream inputStream = multipartFile.getInputStream()) {
			Path filePath = uploadPath.resolve(fileName);
			Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);

			try {
				// must be 9 digit
				String perm = "rwxrwxrwx";// in octal = 777
				Set<PosixFilePermission> permissions = PosixFilePermissions.fromString(perm);

				File filedir = new File(uploadDir);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);

				filedir = new File(uploadDir + "/" + fileName);
				Files.setPosixFilePermissions(filedir.toPath(), permissions);
			} catch (IOException e) {
				// logger.warning("Can't set permission '" + perm + "' to " + dir.getPath());
				e.printStackTrace();
			}

		} catch (IOException ioe) {
			throw new IOException("Could not save  file: " + fileName, ioe);
		}
	}

	public double getPerDayCustomerAmountByDays(String packageid, int days) {
		double customer_amount = 0.0;
		try {
			customer_amount = packagemasterRepository.perDayCustomerAmountByDays(packageid, days);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return customer_amount;
	}

	public int getPlanDays(int plan) {
		int days = 0;
		try {
			days = packageplanRepository.getPackagePlan(plan).getDays();

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return days;
	}

	public double getAmountCalculationByPlan(int plantype, String packageid, String plan) {
		double amount = 0.0;
		try {
			packageid = packageid.endsWith(",") ? packageid.substring(0, packageid.length() - 1) : packageid;
			double dayper_view = packagemasterRepository.findSumCustomerAmount(packageid);

			switch (plantype) {
			case 1:

			{
				int days = getPlanDays(plantype);
				amount = dayper_view * days;

			}
			case 2: {
				String check_date = Dateformat.getcurrentdatesnew();
				int days = get_days(plan, check_date);// plan is getting date value
				amount = dayper_view * (days + 1);
				break;

			}
			case 3: {
				String check_date = Dateformat.getcurrentdatesnew();
				int days = get_days(Dateformat.converttodatetodate(Dateformat.getcurrentdate_ymd()), check_date);
				amount = dayper_view * (days + 1);// 1 adding between days is 29 so adding 1 day amount
				break;
			}
			case 4: {
				amount = getPerDayCustomerAmountByDays(String.valueOf(packageid), Integer.parseInt(plan));
			}
			default:
				break;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return amount;
	}

	public String getUseAgentRemarksByRole(int role, int type) {
		String remarks = "";
		try {

			remarks = ar.getUseAgentRemarksByRole(role, type);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return remarks;
	}

	public int get_days(String fromdate, String todate) {
		int days = 0;
		try {

			SimpleDateFormat myFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date datefrom = myFormat.parse(fromdate);// giendate
			Date dateto = myFormat.parse(todate); // Expiry_date or current date
//
			long difference = datefrom.getTime() - dateto.getTime();
			days = (int) (difference / (1000 * 60 * 60 * 24));
			System.out.println("in daussssss" + days);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}

		return days;
	}

	public boolean checkSmartcardStatus(String smartcard) {
		boolean result = false;
		try {
			int count = subscriberaccountsRepository.checkSmartcardStatus(smartcard);
			if (count == 1) {
				result = true;
			}

		} catch (Exception e) {
			result = false;
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int getIdByRoleName(String role) {
		int id = 0;
		try {
			id = roleRepository.findByName(role);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return id;
	}

	public smartcardRecharge getsmartcardinfo(String smartcard) {
		smartcardRecharge smartinfo = new smartcardRecharge();
		try {
			if (smartcardrechargeRepository.existsBySmartcard(smartcard)) {
				smartinfo = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
			} else {
				smartcardRechargeInsertNew(smartcard);
				smartinfo = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard);
			}
		} catch (Exception e) {
			System.out.println("Pack_Manage_6_0 EXCEP " + e.getMessage());
		}
		return smartinfo;
	}

	public void smartcardRechargeInsertNew(String smartcard) {
		try {
			smartcardRecharge sr1 = new smartcardRecharge();

			SubscriberAccountsDTO subacc = getSubscriberAccount(smartcard);
			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();

			String currentDate = Dateformat.getCurrentDatetime();
			SmartcardRechargeDTO newPackageInfo = null;
			double lastRechargeAmount = 0.0;
			double dayPerView = 0;
			int remainingDays = 0;
			String expiryDate = currentDate;
			String newAlacarte = "0";
			String newAddon = "0";
			int newBase = 0;
			String oldAlacarte = "0";
			String oldAddon = "0";
			String remarks = "Firstime Card insert";
			String lastRechargeDate = currentDate;

			List<smartcardRecharge> activeProductList = new ArrayList<>();
			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			if (smartcardStatus != 0) {
				subacc = subscriberaccountsRepository.getCardDetailStatus(smartcard);
				expiryDate = subacc.getExpiryDate();
				String activeProductListStr = getActiveProductListStr(smartcard);
				activeProductListStr = activeProductListStr.replaceAll(",$", ""); // ends with comma
				newPackageInfo = smartcardrechargeRepository.getBaseAddonAlacarte(activeProductListStr);
				dayPerView = packagemasterRepository.findSumCustomerAmount(activeProductListStr);
				remainingDays = Dateformat.DifferentBetweenTwoDates(currentDate, expiryDate);
				newBase = Integer.parseInt(newPackageInfo.getBase());
				if (Dateformat.is_not_expierd(expiryDate)) {
					newAlacarte = "," + newPackageInfo.getAlacarte() + ",";
					newAddon = "," + newPackageInfo.getAddon() + ",";
				} else {
					oldAddon = "," + newPackageInfo.getAlacarte() + ",";
					oldAlacarte = "," + newPackageInfo.getAddon() + ",";
				}
				if (subacc.getStatus() == 2) {
					newBase = 0;
				}
				lastRechargeDate = subacc.getUpdatedDate();
				remarks = "Existing card Firstime insert";
			}

			lastRechargeAmount = packagemasterRepository.getCustomerAmount(newPackageInfo.getBase());
			double balance = (remainingDays * dayPerView);

			populateSmartcardRecharge(sr1, smartcard, subacc, dayPerView, expiryDate, newBase, newAddon, newAlacarte,
					oldAddon, oldAlacarte, remarks, lastRechargeDate, lastRechargeAmount, balance, msoMaster);

			smartcardrechargeRepository.save(sr1);
		} catch (Exception e) {
			System.err.println("Pack_Manage_6_0 Excep 22.5 E:" + e.getMessage());
		}
	}

	public SubscriberAccountsDTO getSubscriberAccount(String smartcard) {
		int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
		if (smartcardStatus != 0) {
			return subscriberaccountsRepository.getCardDetailNewStatus(smartcard);
		} else {
			return subscriberaccountsRepository.getCardDetailStatus(smartcard);
		}
	}

	public String getActiveProductListStr(String smartcard) {
		try {
			int castype = subscriberaccountsRepository.findByCastype(smartcard);
			List<PackageMasterDTO> activeProductList = packagemasterRepository
					.getCardActiveProductIdListOldRecord(smartcard, castype);
			return activeProductList.stream().map(dto -> String.valueOf(dto.getId())) // Convert Integer to String
					.collect(Collectors.joining(","));
		} catch (Exception e) {
			System.out.println("Error occurred while getting active product list: " + e.getMessage());
			return "0";
		}
	}

	public void populateSmartcardRecharge(smartcardRecharge sr1, String smartcard, SubscriberAccountsDTO subacc,
			double dayPerView, String expiryDate, int newBase, String newAddon, String newAlacarte, String oldAddon,
			String oldAlacarte, String remarks, String lastRechargeDate, double lastRechargeAmount, double balance,
			MsoMaster msoMaster) {
		sr1.setOldDayPerView(dayPerView);
		sr1.setSmartcard(smartcard);
		sr1.setSubId(subacc.getSubid());
		sr1.setOperatorId(subacc.getOpid());
		sr1.setNewDayPerView(dayPerView);
		sr1.setUserAgent(1);
		sr1.setRemarks1(remarks);
		sr1.setNewExpiryDate(expiryDate);
		sr1.setOldBase(0);
		sr1.setCastype(subacc.getCastype());
		sr1.setOldAddon(oldAddon);
		sr1.setOldAlacarte(oldAlacarte);
		sr1.setNewBase(newBase);
		sr1.setNewAddon(newAddon);
		sr1.setNewAlacarte(newAlacarte);
		sr1.setRechargeAmount(0);
		sr1.setOldBalance(0);
		sr1.setNewBalance(balance);
		sr1.setSubRmn(subacc.getMobile());
		sr1.setOpContact(subacc.getLcocontact());
		sr1.setOpName(subacc.getOpname());
		sr1.setSmsCode(msoMaster.getSmsCode());
		sr1.setTollFree(msoMaster.getTollFree());
		sr1.setLastRechargeDate(lastRechargeDate);
		sr1.setLastRechargeAmount(lastRechargeAmount);
	}

	public int getRemainingCardDays(String smartcard) {
		int days = 0;
		try {
			String expiry_date = smartcardrechargeRepository.getBySmartcardLastRecord(smartcard).getNewExpiryDate();
			String currentDate = Dateformat.getCurrentDatetime();

			days = smartcardpackageRepository.getDifferenceInDays(expiry_date, currentDate);
		} catch (org.apache.http.ParseException e) {
			System.out.println("Pack_Manage_6_0 EXCEP 4:" + e.getMessage());
		}
		return days > 0 ? days : 0;
	}

	public PackageInformation getPerDayAmountUnderLcoGroup(int p_id, int days, int lco_group_id) {
		PackageInformation object = new PackageInformation();

		try {
			List<PackageInformation> result = packagemasterRepository.getPerDayAmountUnderLcoGroup(p_id, lco_group_id);
			if (!result.isEmpty()) {
				PackageInformation info = result.get(0);
				double commission_value = info.getLcocommission();

				if (info.isIspercentage()) {
					commission_value = (info.getCustomeramount() / 100) * commission_value;
					double mso_amount = (info.getCustomeramount() - commission_value) / 30;
					info.setMsoamount(mso_amount);
				} else {
					double mso_amount = (info.getCustomeramount() - commission_value) / 30;
					info.setMsoamount(mso_amount);
				}

				double customer_amount = info.getCustomeramount() / 30;
				commission_value = commission_value / 30;

				info.setDays(days);
				info.setCustomeramount(customer_amount);
				info.setLcocommission(commission_value);

				object = info;
			}
		} catch (Exception e) {
			System.out.println("getPerDayAmountUnderLcoGroup E:" + e.getMessage());
		}
		return object;
	}

	public PackageInformation getPerDayAmount(int packid, int days) {
		PackageInformation object = new PackageInformation();

		try {
			List<PackageInformation> result = packagemasterRepository.getPerDayAmount(packid);
			if (!result.isEmpty()) {
				PackageInformation info = result.get(0);
				info.setDays(days);
				object = info;
			}
		} catch (Exception e) {
			System.out.println("getPerDayAmountUnderLcoGroup E:" + e.getMessage());
		}
		return object;
	}

	public double getDiscountByOpAreaPack(int operatorId, int packageId, int areaId, String smartcard, double mrp) {

		double discountValue = 0;
		try {
			Operator operator = operatorRepository.findByOperatorid(operatorId)
					.orElseThrow(() -> new RuntimeException("Operator not found"));

			if (operator.isIsdiscount()) {
				int count = getCountByPackOp(operatorId, packageId, operator.getSubdiscounttype(), areaId, smartcard);

				if (count == 1) {
					switch (operator.getSubdiscounttype()) {
					case 2:
						discountValue = discountmstRepository
								.findDiscountBySmartcard(smartcard, packageId, operatorId, mrp).orElse(0.0);
						break;
					case 1:
						discountValue = discountmstRepository.findDiscountByAreaId(areaId, packageId, operatorId, mrp)
								.orElse(0.0);
						break;
					case 0:
						discountValue = discountmstRepository.findDiscountDefault(packageId, operatorId, mrp)
								.orElse(0.0);
						break;
					default:
						break;
					}
				}
			}
		} catch (Exception e) {
			discountValue = 0;
			System.out.println("getDiscount by areaop E:" + e.getMessage());
		}

		return discountValue;
	}

	public int getCountByPackOp(int opId, int packageId, int discountType, int areaId, String smartcard) {
		int count = 0;
		try {
			switch (discountType) {
			case 2:
				count = discountmstRepository.countByOperatorAndPackageAndSmartcard(opId, packageId, smartcard);
				break;
			case 1:
				count = discountmstRepository.countByOperatorAndPackageAndArea(opId, packageId, areaId);
				break;
			case 0:
				count = discountmstRepository.countByOperatorAndPackageAndAreaZero(opId, packageId);
				break;
			default:
				// Handle the default case if necessary
				break;
			}
		} catch (Exception e) {
			System.out.println("getDiscount by areaop E:" + e.getMessage());

		}
		return count;
	}

	public double getSublcoRate(int opId, int retailerId, int packageId, int days, int lcoGroupId, int pmId) {
		double amount = 0.0;
		try {

			int count = retailermasterRepository.getsublcoPackCount(opId, retailerId, packageId);

			if (count == 0) {
				int isChecked = packagemasterRepository.checkPackUnderLcoGroup(lcoGroupId, pmId);
				if (isChecked == 1) {
					amount = packagemasterRepository.findMsoAmountForLcoGroup(pmId, lcoGroupId, days);
				} else {
					amount = packagemasterRepository.findMsoAmount(pmId, days);
				}
			} else {
				amount = packagemasterRepository.findSublcoRate(opId, retailerId, packageId, days, lcoGroupId);
			}
		} catch (Exception e) {
			System.out.println("get sublcorate E:" + e.getMessage());
			return 0.0;
		}
		return amount;
	}

	public double getsublcorateDedecttoLco(int opId, int retailerId, int packageId, int days, int lcoGroupId,
			int pmId) {
		double amount = 0.0;
		try {
			int count = retailermasterRepository.getsublcoPackCount(opId, retailerId, packageId);

			if (count == 0) {
				amount = 0.0;
			} else {
				amount = retailermasterRepository.getsublcorateDedecttoLco(opId, retailerId, packageId, days);
			}

		} catch (Exception e) {
			System.out.println("getsublco rate deduct to lco " + e.getMessage());
			return 0.0;
		}

		return amount;
	}

	public void smartcardRechargeInsert(SubscriberInfo as, int user_agent, String user_agent_remarks,
			String subscription_changes) {
		try {
			smartcardRecharge sr = new smartcardRecharge();
			SmartcardRechargeDTO oldpackinfo = null;
			SmartcardRechargeDTO newpackinfo = null;

			SubscriberAccountsDTO subacc = getSubscriberAccount(as.getIntendTo());
			MsoMaster msoMaster = msomasterRepository.getMsoMasterDetails();
			String old_product = GetCardCurrentChannellist(as.getIntendId());
			oldpackinfo = smartcardrechargeRepository.getBaseAddonAlacarte(old_product);
			newpackinfo = smartcardrechargeRepository.getBaseAddonAlacarte(as.getNewProductListLog());
			String currentDate = Dateformat.getCurrentDatetime();
			sr.setSmartcard(as.getIntendId());
			sr.setSubId((int) subacc.getSubid());
			sr.setOldDayPerView(as.getOldDayPerView());
			sr.setOldExpiryDate(as.getOldExpiryDate());
			sr.setOperatorId(as.getOpId());
			sr.setRemarks2(subscription_changes);
			sr.setNewDayPerView(as.getDayPerView());
			sr.setUserAgent(user_agent);
			sr.setRemarks1(user_agent_remarks);
			sr.setOldBalance(as.getCardOldBalance());
			sr.setNewExpiryDate(as.getExpiryDate());
			sr.setOldBase(Integer.parseInt(oldpackinfo.getBase()));
			sr.setOldAddon(oldpackinfo.getAddon());
			sr.setOldAlacarte(oldpackinfo.getAlacarte());
			sr.setNewBase(Integer.valueOf(newpackinfo.getBase()));
			sr.setNewAddon(newpackinfo.getAddon());
			sr.setNewAlacarte(newpackinfo.getAlacarte());
			sr.setCastype(as.getCasType());
			sr.setRechargeAmount(as.getRechargeAmount());
			sr.setNewBalance(as.getBalance());
			sr.setOpName(subacc.getOpname());
			sr.setSubRmn(subacc.getMobile());
			sr.setOpContact(subacc.getLcocontact());
			sr.setSmsCode(msoMaster.getSmsCode());
			sr.setTollFree(msoMaster.getTollFree());
			sr.setLastRechargeDate(as.getLastRechargedDate());
			sr.setLastRechargeAmount(as.getLastRechargedAmount());
			smartcardrechargeRepository.save(sr);
		} catch (Exception e) {
			System.err.println("Pack_Manage_6_0 Excep 22.5 E:" + e.getMessage());
		}
	}

	public String GetCardCurrentChannellist(String smartcard) {
		String channellist = "";
		try {
			smartcardRecharge sb = getsmartcardinfo(smartcard);
			int smartcardStatus = subscriberaccountsRepository.getStatusBySmartcard(smartcard);
			int base = sb.getNewBase();
			String addon = sb.getNewAddon().replaceAll(",$", "");
			String alacarte = sb.getNewAlacarte().replaceAll(",$", "");
			if (base == 0 && addon.equals("0") && alacarte.equals("0") && (smartcardStatus != 0)) {
				channellist = "0";
			} else {
				channellist = base + "," + addon + "," + alacarte;
			}
		} catch (Exception e) {
			System.out.println("getcard current channellist" + e.getMessage());
			channellist = "0";
		}
		return channellist;
	}

	public boolean ActivationLog(String smartcard, String intend_to, int service_type, int package_id, int castype,
			String remarks) {
		boolean result = false;
		try {

			int subid = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			String pack_name = packagemasterRepository.findById(package_id).getProductname();
			ActivationLog al = new ActivationLog();
			al.setIntendto(intend_to);
			al.setServicetype(1);
			al.setSubid(subid);
			al.setPackageid(package_id);
			al.setPackagename(pack_name);
			al.setSmartcard(smartcard);
			al.setCastype(castype);

			activationlogRepository.save(al);
			result = true;
		} catch (Exception e) {
			System.out.println("activation log" + e.getMessage());
		}
		return result;
	}

	public boolean update_subscriber_accounts_change_base(SubscriberInfo as) {
		boolean result = false;
		try {

			if (subscriberaccountsRepository.update_subscriber_accounts_activation(as.getDayPerView(), as.getBalance(),
					as.getExpiryDate(), as.getNewProductList(), as.getIntendId()) > 0) {
				result = true;
			}

		} catch (Exception e) {
			System.out.println("Exception in common class update subscriber accounts: " + e.getMessage());
		}
		return result;
	}

	public boolean subscriber_package_history_log(String smartcard, int packge_id, String expiry_date, int castype,
			String remarks, int service_type) {
		boolean result = false;
		try {
			int sub_id = smartcardallocationRepository.findSmartcardAllocationBySmartcard(smartcard).getSubid();
			int old_packageid = smartcardpackageRepository.findBySmartcard(smartcard).getPackageid();
			SubscriberPackageHistory sph = new SubscriberPackageHistory();
			sph.setSubscriberid(sub_id);
			sph.setOldpackageid(old_packageid);
			sph.setNewpackageid(packge_id);
			sph.setExpirydate(expiry_date);
			sph.setCastype(castype);
			sph.setSmartcard(smartcard);
			subscriberpackagehistoryRepository.save(sph);
			if (sph != null) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("subscriber package update history log" + e.getMessage());
		}

		return result;
	}

	public boolean getCountSmartcardPackid(String smartcard, int packageid) {
		boolean res = false;
		try {
			int count = smartcardpackageRepository.getCountSmartcardPackid(smartcard, packageid);
			if (count > 0) {
				res = true;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean updateSmartcardPackage(String smartcard, int packageId, String expiryDate, String transactionId) {
		int updatedRows = smartcardpackageRepository.updateExpiryDateNew(smartcard, packageId, expiryDate,
				transactionId);
		return updatedRows > 0; // Return true if at least one row was updated, otherwise false
	}

	public boolean getPackageExpired(String smartcard, int packageid) {
		boolean res = false;
		try {
			int count = smartcardpackageRepository.getPackageExpired(smartcard, packageid);
			if (count > 0) {
				res = true;
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return res;
	}

	public boolean checkSubAccountsSmartcard(String smartcard) {
		boolean result = false;
		try {
			int count = subscriberaccountsRepository.checksmartcard(smartcard);
			if (count > 0) {
				result = true;
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return false;
	}

	public double getPerDayEMIAmt(String smartcard) {
		double result = 0.0;
		try {
			result = smartcardallocationRepository.getPerDayEMIAmt(smartcard);
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
		}
		return result;
	}

	public int CheckCountByCastypeTypeAndCasproductId(int castype, int casproductid, int type) {
		int count = 0;
		try {
			if (castype == pt.icastype)// icas
			{
				count = packagemasterRepository.getcountbyProductCasAndType(casproductid, castype, type);
			} else {
				count = packagemasterRepository.getcountbyProductCas(casproductid, castype);
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return count;
	}

	public Map<String, Integer> getOperatorlist() {
		// initialize the map
		Map<String, Integer> operatorlist = new HashMap<>();
		try {
			// get operator list
			for (Operator o : operatorRepository.findByIsactive(is.issactivetrue)) {
				String key = o.getOperatorname() + "(" + o.getOperatorid() + ")";
				operatorlist.put(key, o.getOperatorid());
			}

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		return operatorlist;
	}

	public Map<String, Integer> getServicelist() {
		// initialize the servicelist
		Map<String, Integer> servicelist = new HashMap<>();
		try {
			// get service list
			for (channel c : channelRepository.getActiveChannellist()) {
				servicelist.put(c.getChannelname() + "(" + c.getChannelid() + ")", c.getChannelid());
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		// return service list
		return servicelist;
	}

	public boolean change_group(List<OperatorDTO> op_list, int lcogroupid) {
		boolean status = false;
		try {

			for (OperatorDTO opl : op_list) {
				    int updateresult=operatorRepository.updateLcogroupId(opl.getOperatorid(), lcogroupid);
					int discountresult=discountmstRepository.ResetDiscount(opl.getOperatorid());
						//check both operations are successful
					if(updateresult>0 && discountresult>0)
					{
						status=true;
					}
					
			}

		} catch (Exception e) {
			System.out.println("Exception in common class change_group: " + e.getMessage());
			status = false;
		}
		return status;
	}
//	  public boolean updatesmartcardallocationopid(String smartcard, int newopid,boolean isallocated,boolean deallocated) {
//	        boolean result = false;
//	        try {
//	        	
//	        	if(smartcardallocationRepository.updateoperator(smartcard, newopid,isallocated, deallocated)>0)
//	        	{
//	        		result=true;
//	        	}
//	        	
//	        } catch (Exception e) {
//	            System.out.println("Exception in common class update smartcard allocation:" + e.getMessage());
//	        }
//	        return result;
//	    }
}
