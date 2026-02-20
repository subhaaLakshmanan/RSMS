package com.ridsys.rsms.RCAS;

import java.util.ArrayList;
import java.util.List;

import org.hamcrest.core.IsSame;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties.Lettuce.Cluster.Refresh;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.ridsys.rsms.ABVCAS.GenerateStreams;
import com.ridsys.rsms.DRMAPI.RdrmApi;
import com.ridsys.rsms.DTO.PackageMasterDTO;
import com.ridsys.rsms.DTO.SubscriberInfo;
import com.ridsys.rsms.ENSCURITY.GenerateStream1;
import com.ridsys.rsms.ENSCURITY.ResponceObject;
import com.ridsys.rsms.GOCAS.GenerateStreamGOCAS;
import com.ridsys.rsms.ICAS.ICAS_API;
import com.ridsys.rsms.KVCAS.GenerateStreamKVCAS;
import com.ridsys.rsms.KVCAS.KVCAS_API;
import com.ridsys.rsms.TELECAS.GenerateStreamTCAS;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.RechargeLog;
import com.ridsys.rsms.models.SmartcardAllocation;
import com.ridsys.rsms.models.SmartcardPackage;
import com.ridsys.rsms.models.SubscriberAccounts;
import com.ridsys.rsms.models.SubscriberMst;
import com.ridsys.rsms.repository.AreaMstRepository;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.repository.RechargeLogRepository;
import com.ridsys.rsms.repository.SmartcardAllocationRepository;
import com.ridsys.rsms.repository.SmartcardPackageRepository;
import com.ridsys.rsms.repository.SmartcardRechargeRepository;
import com.ridsys.rsms.repository.SubscriberAccountsRepository;
import com.ridsys.rsms.repository.SubscriberMstRepository;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.Impl.PackageManage;

@Service
public class RSMSAPI {

//	ProductTypeService pt=new ProductTypeService();
//	@Autowired
//	differentcastype dc;

	@Autowired
	private com.ridsys.rsms.RCAS.GenerateStream gs;
//	GenerateStream gs=new GenerateStream();
	@Autowired
	private GenerateStreams ac;
//	GenerateStreams ac=new GenerateStreams();
	@Autowired
	private com.ridsys.rsms.GOCAS.GenerateStreamGOCAS gc;
//	com.ridsys.rsms.GOCAS.GenerateStream gc=new com.ridsys.rsms.GOCAS.GenerateStream();
	@Autowired
	private GenerateStreamTCAS tc;
//	GenerateStreamTCAS tc=new GenerateStreamTCAS();
	@Autowired
	private KVCAS_API kv;
//	GenerateStreamKVCAS kv=new GenerateStreamKVCAS();
	@Autowired
	private ICAS_API ic;
	@Autowired
	private GenerateStream1 ec;
//	ICAS_API ic=new ICAS_API();
	@Autowired
	private CommonClass c;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private differentcastype dc;

	@Autowired
	private SmartcardPackageRepository smartcardpackageRepository;

	@Autowired
	private PackageManage pam;

	@Autowired
	private SmartcardAllocationRepository smartcardallocationRepository;

	@Autowired
	private SubscriberMstRepository subscribermstRepository;
	@Autowired
	private OperatorRepository operatorRepository;
	@Autowired
	private AreaMstRepository areamstRepository;
	@Autowired
	private SubscriptionType subtype;

	@Autowired
	private SmartcardRechargeRepository smartRechargeRepository;

	@Autowired
	private IsactiveService is;

	@Autowired
	private SafeViewAPI svcas;

	@Autowired
	private SubscriberAccountsRepository subaccountsRepository;

	@Autowired
	private SmartcardPackageRepository smartpackRepository;

	@Autowired
	private RechargeLogRepository rechargelogRepository;
//	private RSMSAPI a;

	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private RdrmApi rdrmapi;

	boolean isiptv=false;

	@Autowired
	public RSMSAPI(CommonClass c,MsoMasterRepository msomasterRepository) {
		this.c = c;
		this.msomasterRepository = msomasterRepository;
		MsoMaster m = msomasterRepository.getMsoMasterDetails();
		isiptv=m.isIsiptvsms();

	}

	public String sendFingerPrintByArea(int castype, int intend_to, String intend_id, String px, String py,
			String duration, String repeat_for, String time_gap, String font_color, String bg_color, String message,
			String fp_type, String show_type, boolean is_force, boolean is_del, String transaparency, String font_size,
			String position, String type, int service_id, String start_date, String enddate, String position_type,
			boolean is_resend, String x, String y, String msoid, String password) {

		int msgid = pt.msgid;
		System.out.println(" RSMS API:");
		System.out.println("intend id: " + intend_id + "intend_to: " + intend_to + "repeat for : " + repeat_for
				+ "duration:" + duration + "fp type :   " + fp_type + "    type    :  " + type + "font_size:"
				+ font_size + "position:" + position + "transparency" + transaparency + "bgcolor   : " + bg_color
				+ "fcolor" + font_color + "\nservice id" + service_id + "start  :" + start_date + "  end date :"
				+ enddate + "  position:" + position + " force :" + is_force);
		String result = "";
		message = pt.message;
		try {
			int force = 0;
			String del = "";
			int normal_fp_flag = 0;
			if (is_force == true) {
				force = 1;
				normal_fp_flag = 1;
			} else {
				normal_fp_flag = 1;
				force = 0;
			}
			String intend_to_disply = "";
			
						switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}

			if (castype == dc.rcas) {
				String rc_overt = "";
				String rc_covert = "";
				int rc_castype_count = c.getcascount(castype);
				if (type.contains("1")) {
					rc_overt = "1";
					rc_covert = "0";
				} else if (type.contains("2")) {
					rc_overt = "0";
					rc_covert = "0";
				} else {
					rc_overt = "0";
					rc_covert = "1";
				}
				System.out.println("  befor : ");
if(isiptv) {
	result="Success";
}else {
	result = gs.sendFingerprint(castype, intend_id, intend_to_disply, repeat_for, duration, fp_type,
			rc_overt, rc_covert, font_size, position, transaparency, bg_color, font_color,
			String.valueOf(service_id), start_date, enddate, position_type, is_force, is_del,
			normal_fp_flag, msoid, password);
}
				
				System.out.println("RCAS FINGER PRINT RESPONCE : " + result);
			}

			if (castype == dc.ensurity) {
				result = "Finger print not available for this cas type";
			}
//            } else
			if (castype == dc.abvcas) {
				// String ab_ppid = "180501";//for default value program provider id for sait

				boolean random = position_type.equals("2") ? is.true_isactive : is.false_isactive;
				int ab_overt = 0;
				if (type.contains("1")) {
					ab_overt = 1;
				} else if (type.contains("2")) {
					ab_overt = 0;
				} else {
					ab_overt = 1;
				}
				// String ppid = new cas_masterDB().get(castype).getPpid();
				String ppid = c.getmastercastype(castype).getGroupId();
				System.out.println("ppid  :" + ppid);
				if (type.contains("emm")) {
					// result = ac.fingerPrintemm_old(intend_to, intend_id, ab_ppid, msgid, x, y,
					// Integer.parseInt(duration), Integer.parseInt(repeat_for),
					// Integer.parseInt(time_gap), font_color, bg_color, 0, message, ab_overt,
					// Integer.parseInt(show_type), force, Integer.parseInt(transaparency),
					// Integer.parseInt(font_size), Integer.parseInt(position));

					result = ac.fingerPrintemm(intend_to, intend_id, ppid, pt.msgid, Integer.parseInt(duration),
							Integer.parseInt(repeat_for), Integer.parseInt(time_gap), bg_color, font_color, 0, message,
							ab_overt, Integer.parseInt(font_size), Integer.parseInt(show_type), force,
							Integer.parseInt(transaparency), 10, 13, random);

				} else {
//                    ervice_id
					List<Integer> channel_list = new ArrayList<Integer>();
					channel_list.add(service_id);
					// result = ac.fingerPrintecm(intend_to, intend_id, ab_ppid, msgid, x, y,
					// Integer.parseInt(duration), Integer.parseInt(repeat_for),
					// Integer.parseInt(time_gap), font_color, bg_color, 0, message, ab_overt,
					// Integer.parseInt(show_type), force, Integer.parseInt(transaparency),
					// Integer.parseInt(font_size), channel_list.size(), channel_list,
					// Integer.parseInt(position));

					result = ac.fingerPrintEcm(ppid, pt.msgid, Integer.parseInt(duration), Integer.parseInt(repeat_for),
							Integer.parseInt(time_gap), bg_color, font_color, 0, message, Integer.parseInt(font_size),
							Integer.parseInt(show_type), Integer.parseInt(transaparency), 10, 13, service_id, random);
					// String ppid, int mess_id, int duration, int repeat, int interval, String
					// bg_rgb, String txt_rgb, int spark, String message, int font_size, int
					// show_type, int transparency, int font_color, int bg_color, int channel_id,
					// boolean random
				}
			}
			if (castype == dc.gocas) {
				switch (position_type) {
				case "1":
					position_type = "0";
					break;
				case "2":
					position_type = "2";
					break;
				default:
					position_type = "1";
					break;
				}
				int go_overt = 0;
//                int go_castype_count = new cas_masterDB().Getcount(2);
				if (type.contains("1")) {
					go_overt = 1;
				} else if (type.contains("2")) {
					go_overt = 0;
				} else {
					go_overt = 2;
				}
				// int intend_to, int intend_id, int is_control, int channel_cnt, List<Integer>
				// channel_list, int position_type, int position_x, int position_y, int
				// show_style, int duration, int repeat_for, int time_interval, int font_size,
				// String font_color, String bg_color, int transparency
				List<Integer> channel_list = new ArrayList<Integer>();
				channel_list.add(service_id);

				result = gc.COMMAND_FING_14(intend_to, Integer.parseInt(intend_id), 1, channel_list.size(),
						channel_list, Integer.parseInt(position_type), Integer.parseInt(px), Integer.parseInt(py),
						Integer.parseInt(show_type), go_overt, Integer.parseInt(duration), 0, 0,
						Integer.parseInt(font_size), font_color, bg_color, Integer.parseInt(transaparency));
			} // } else
			else if (castype == dc.telecas) {
				int tele_flag = 0;
				int tele_castype_count = c.getcascount(castype);// 4 for telecastype
				byte area_code = (byte) (Integer.parseInt(intend_id));
//                int flag = 0;
				if (is_force) {
					tele_flag = 2;
				} else {
					if (type.equals("2")) {
						tele_flag = 3;
					} else {
						tele_flag = 1;
					}
				}

				if (position_type.contains("2")) {
					position_type = "0";
				} else {
					position_type = "1";
				}

				int res = tc.SendAreaFingerPrint(area_code, Integer.parseInt(show_type),
						Integer.parseInt(position_type), Integer.parseInt(transaparency), Integer.parseInt(position),
						service_id, Integer.parseInt(x), Integer.parseInt(y), font_color, bg_color,
						Integer.parseInt(duration), Integer.parseInt(repeat_for), Integer.parseInt(font_size),
						Integer.valueOf(time_gap), tele_flag, castype);

				System.out.println("flag   ================ > " + tele_flag);
				if (res == 0) {
					result = "Success in Telecas ";
				} else {
					result = "Failed in Telecas ";
				}
			} else if (castype == dc.kvcas) {
				int display_mode = Integer.parseInt(type);
				result = kv.device_fingerprint(intend_to, Integer.parseInt(intend_id), Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(time_gap), Integer.parseInt(font_size),
						Integer.parseInt(px), Integer.parseInt(py), font_color, bg_color,
						Integer.parseInt(transaparency), force, display_mode);
			} else if (castype == dc.icas) {
				if (position_type.contains("2")) {
					position_type = "1";
				} else {
					position_type = "0";
				}
				if (type.contains("2")) {
					type = "1";
				} else {
					type = "0";
				}
				int expiry = Dateformat.datetomillisecond(enddate);
				if (fp_type.equals("ecm")) {
					result = ic.ECMFingerPrint(service_id, Integer.parseInt(position_type), Integer.parseInt(type),
							Integer.parseInt(duration), Integer.parseInt(x), Integer.parseInt(y),
							Integer.parseInt(show_type), Integer.parseInt(font_size), font_color, bg_color, expiry, 10,
							8);
				} else if (fp_type.equals("emm")) {
					int group_id = c.getlcogroupid(Integer.parseInt(intend_id));
					result = ic.EMMFingerPrint(4, String.valueOf(group_id), Integer.parseInt(position_type),
							Integer.parseInt(type), Integer.parseInt(duration), Integer.parseInt(x),
							Integer.parseInt(y), Integer.parseInt(show_type), Integer.parseInt(font_size), font_color,
							bg_color, expiry, 3, 8);
				}
			}

//            }
			if (result.contains("Success")) {
//                c.finger_print_log(intend_id, intend_id, message, position, bg_color, font_size, font_color, duration, fp_type, del, del, type, type, result, castype);
				c.finger_print_log_new(intend_id, message, position, bg_color, font_size, font_color, duration,
						start_date, enddate, repeat_for, castype, time_gap, transaparency, fp_type, type,
						intend_to_disply, is_resend, is_force, service_id, position_type, x, y, show_type, "LCO BASED",
						is_del);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception RSMS API Send finger print area:" + e.getMessage());
		}
		return result;

	}

	public String sendFingerPrintBySmartcard(int castype, int intend_to, String intend_id, String px, String py,
			String duration, String repeat_for, String time_gap, String font_color, String bg_color, String message,
			String fp_type, String show_type, boolean is_force, boolean is_del, String transaparency, String font_size,
			String position, String type, int service_id, String start_date, String enddate, String position_type,
			boolean is_resend, String x, String y, String msoid, String password) {
		System.out.println("intend id: " + intend_id + " intend_to: " + intend_to + " Repeat for : " + repeat_for
				+ "duration:" + duration + "fp type :   " + fp_type + "    type    :  " + type + "font_size:"
				+ font_size + "position : " + position + "transparency" + transaparency + "bgcolor   : " + bg_color
				+ "fcolor" + font_color + "\nservice id" + service_id + "start  :" + start_date + "  end date :"
				+ enddate + "  positionTYPE :" + position_type + "  Force :" + is_force + " x :" + x + " y : " + y
				+ "    Show type:" + show_type);
		ProductTypeService pt = new ProductTypeService();
		differentcastype dc = new differentcastype();
		int msgid = pt.msgid;

		String result = "";
		message = pt.message;
		try {
			int force = 0;
			String del = "";
			int normal_fp_flag = 0;
			if (is_force == true) {
				force = 1;
				normal_fp_flag = 1;
			} else {
				normal_fp_flag = 1;
				force = 0;
			}
			String intend_to_disply = "";

			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
			if (castype == dc.rcas) {

				String overt = " ";
				String covert = "";
				if (type.contains("1")) {
					overt = "1";
					covert = "0";
				} else if (type.contains("2")) {
					overt = "0";
					covert = "0";
				} else {
					overt = "0";
					covert = "1";
				}
				System.out.println("  befor : ");
				
if(isiptv) {
	result="Success";
}else {
	result = gs.sendFingerprint(castype, intend_id, intend_to_disply, repeat_for, duration, fp_type, overt,
			covert, font_size, position, transaparency, bg_color, font_color, String.valueOf(service_id),
			start_date, enddate, position_type, is_force, is_del, normal_fp_flag, msoid, password);
	System.out.println("FFPP Responce : " + result);	
}
				
			} else if (castype == dc.abvcas) {

				int ab_intend_to = 2;
				int overt = 0;
				if (fp_type.contains("1")) {
					overt = 1;
				} else if (fp_type.contains("2")) {
					overt = 0;
				} else {
					overt = 1;
				}

				String ppid = c.getmastercastype(castype).getGroupId();
				boolean random = position_type.equals("2") ? is.true_isactive : is.false_isactive;// position 2 random
																									// true
				System.out.println("ppid  :" + ppid);
				if (type.contains("emm")) {

					result = ac.fingerPrintemm(intend_to, intend_id, ppid, msgid, Integer.parseInt(duration),
							Integer.parseInt(repeat_for), Integer.parseInt(time_gap), font_color, bg_color, overt,
							message, 0, Integer.parseInt(font_size), Integer.parseInt(show_type), force,
							Integer.parseInt(transaparency), 10, 13, random);
				} else {

					List<Integer> channel_list = new ArrayList<>();
					channel_list.add(service_id);

					result = ac.fingerPrintEcm(ppid, msgid, Integer.parseInt(duration), Integer.parseInt(repeat_for),
							Integer.parseInt(time_gap), bg_color, font_color, overt, message,
							Integer.parseInt(font_size), Integer.parseInt(show_type), Integer.parseInt(transaparency),
							10, 13, service_id, is_del);

				}

			} else if (castype == dc.gocas) {
				switch (position_type) {
				case "1":
					position_type = "0";
					break;
				case "2":
					position_type = "2";
					break;
				default:
					position_type = "1";
					break;
				}
				int overt = 0;
				if (type.contains("1")) {
					overt = 1;
				} else if (type.contains("2")) {
					overt = 0;
				} else {
					overt = 2;
				}
				List<Integer> channel_list = new ArrayList<>();
				channel_list.add(service_id);
				result = gc.COMMAND_FING_14(intend_to, Integer.parseInt(intend_id), 1, channel_list.size(),
						channel_list, Integer.parseInt(position_type), Integer.parseInt(px), Integer.parseInt(py),
						Integer.parseInt(show_type), overt, Integer.parseInt(duration), 0, 0,
						Integer.parseInt(font_size), font_color, bg_color, Integer.parseInt(transaparency));
			} else if (castype == dc.telecas) {

				int flag = 0;

				System.out.println("typeeeeeeeeeee  : " + type);
				if (is_force) {
					flag = 2;
				} else {
					if (type.equals("2")) {
						flag = 3;
					} else {
						flag = 1;
					}
				}

				if (position_type.contains("2")) {
					position_type = "0";
				} else {
					position_type = "1";
				}
				if (intend_to == 2) { // card only

					int cardno = 0;

					time_gap = "1";
					cardno = Integer.parseInt(intend_id);
					System.out.println("id : " + cardno + " show : " + show_type + "   hhh 1 :" + " transa : "
							+ transaparency + " po : " + position + "flag : " + flag);
					int rs = tc.SendFingerPrint(cardno, Integer.parseInt(show_type), 1, Integer.parseInt(transaparency),
							Integer.parseInt(position_type), service_id, Integer.parseInt(x), Integer.parseInt(y),
							font_color, bg_color, Integer.parseInt(duration), Integer.parseInt(repeat_for),
							Integer.parseInt(font_size), Integer.parseInt(time_gap), flag, castype);
					System.out.println("rrr : " + rs);
					if (rs == 0) {
						result = "Success";
					} else {
						result = "Connection Refused";

					}

				}

			} else if (castype == dc.kvcas) {
				int display_mode = Integer.parseInt(type);
				result = kv.device_fingerprint(intend_to, Integer.parseInt(intend_id), Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(time_gap), Integer.parseInt(font_size),
						Integer.parseInt(px), Integer.parseInt(py), font_color, bg_color,
						Integer.parseInt(transaparency), force, display_mode);
			} else if (castype == dc.icas) {
				if (position_type.contains("2")) {
					position_type = "1";
				} else {
					position_type = "0";
				}
				if (type.contains("2")) {
					type = "1";
				} else {
					type = "0";
				}
				int expiry = Dateformat.datetomillisecond(enddate);
				if (fp_type.equals("ecm")) {
					System.out.println("ECM::::: service_id: " + service_id + ", position_type: " + position_type
							+ ", type: " + type + ", duration: " + duration + ", X: " + x + ", Y: " + y
							+ ", show_type: " + show_type + ", font_size: " + font_size + ", font_color: " + font_color
							+ ", bg_color: " + bg_color + ", enddate: " + enddate);
					result = ic.ECMFingerPrint(service_id, Integer.parseInt(position_type), Integer.parseInt(type),
							Integer.parseInt(duration), Integer.parseInt(x), Integer.parseInt(y),
							Integer.parseInt(show_type), Integer.parseInt(font_size), font_color, bg_color, expiry, 10,
							8);
				} else if (fp_type.equals("emm")) {
					int user_id = c.getcustomerid(intend_id);
					System.out.println("EMM::::: user_id: " + user_id + ", intend_to: " + intend_to
							+ ", position_type: " + position_type + ", type: " + type + ", duration: " + duration
							+ ", X: " + x + ", Y: " + y + ", Style_type: " + show_type + ", font_size: " + font_size
							+ ", font_color: " + font_color + ", bg_color: " + bg_color + ", enddate: " + enddate);
					result = ic.EMMFingerPrint(1, String.valueOf(user_id), Integer.parseInt(position_type),
							Integer.parseInt(type), Integer.parseInt(duration), Integer.parseInt(x),
							Integer.parseInt(y), Integer.parseInt(show_type), Integer.parseInt(font_size), font_color,
							bg_color, expiry, 3, 8);
				}
			}

			if (result.contains("Success")) {
				c.finger_print_log_new(intend_id, message, position, bg_color, font_size, font_color, duration,
						start_date, enddate, repeat_for, castype, time_gap, transaparency, fp_type, type,
						intend_to_disply, is_resend, is_force, service_id, position_type, x, y, show_type,
						"CARD  BASED", is_del);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception RSMSAPI SEND FINGER PRINT SMARTCARD:" + e.getMessage());
		}
		return result;

	}

	public String sendFingerPrintByMSO(int castype, int intend_to, String intend_id, String px, String py,
			String duration, String repeat_for, String time_gap, String font_color, String bg_color, String message,
			String fp_type, String show_type, boolean is_force, boolean is_del, String transaparency, String font_size,
			String position, String type, int service_id, String start_date, String enddate, String position_type,
			boolean is_resend, String x, String y, String msoid, String password) {
		System.out.println(" RSMS API:");
		System.out.println(" intend id: " + intend_id + "   intend_to: " + intend_to + "   repeat for : " + repeat_for
				+ "    duration:" + duration + "    fp type :   " + fp_type + "    type    :  " + type
				+ "       font_size:" + font_size + "       position:" + position + "         transparency :"
				+ transaparency + "         bgcolor   : " + bg_color + "      fcolor" + font_color + "  \nservice id"
				+ service_id + "      start  :" + start_date + "  end date :" + enddate + "  position:" + position
				+ " force :" + is_force + "  X:" + x + "  Y :" + y);
		String result = "";
		System.out.println("hai");
		ProductTypeService pt = new ProductTypeService();
		differentcastype dc = new differentcastype();
		int msgid = pt.msgid;

		message = pt.message;
		System.out.println("haitesting");
		try {
			int force = 0;
			String del = "";
			int normal_fp_flag = 0;
			if (is_force == true) {
				force = 1;
				normal_fp_flag = 1;
			} else {
				normal_fp_flag = 1;
				force = 0;
			}
			String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}

			if (castype == dc.rcas) {
				String rc_overt = "";
				String rc_covert = "";
				int rc_castype_count = c.getcascount(castype);
				String rc_intend_id = "1";

				if (type.contains("1")) {
					rc_overt = "1";
					rc_covert = "0";
				} else if (type.contains("2")) {
					rc_overt = "0";
					rc_covert = "0";
				} else {
					rc_overt = "0";
					rc_covert = "1";
				}
				if (rc_castype_count == pt.rcastype) {
					
					if(isiptv) {
						result="Success";
					}else {
						result = gs.sendFingerprint(castype, rc_intend_id, intend_to_disply, repeat_for, duration, fp_type,
								rc_overt, rc_covert, font_size, position, transaparency, bg_color, font_color,
								String.valueOf(service_id), start_date, enddate, position_type, is_force, is_del,
								normal_fp_flag, msoid, password);
					}
					
					System.out.println("RCAS FINGER PRINT RESPONCE : " + result);
				}
			} else if (castype == dc.abvcas) {
				System.out.println("1111111");
				// String ab_ppid = "180501";//for default value program provider id for sait

				int ab_overt = 0;
				int ab_castype_count = c.getcascount(castype);
				String ab_intend_id = "1";
				int ab_intend_to = 0;
				// ==================================================================================
				int interval = 5;
				String bg_rgb = "128,128,0"; // rgb
				String txt_rgb = "0,0,0"; // rgb
				int spark = 0; // 0 for not spark and 1 for spark
//
				boolean random = position_type.equals("2") ? is.true_isactive : false;
				int transparency = 1;
				int repeat = 2;
				System.out.println("2222221");
				// ===================================================================================
				if (ab_castype_count == 1) {
					if (type.contains("1")) {
						ab_overt = 1;
					} else if (type.contains("2")) {
						ab_overt = 0;
					} else {
						ab_overt = 1;
					}
					// String ppid = new cas_masterDB().get(castype).getPpid();
					String ppid = c.getmastercastype(castype).getGroupId();
					System.out.println("ppid  :" + ppid);
					if (fp_type.contains("emm")) {
						// result = ac.fingerPrintemm(ab_intend_to, ab_intend_id, ab_ppid, msgid, x, y,
						// Integer.parseInt(duration), Integer.parseInt(repeat_for),
						// Integer.parseInt(time_gap), font_color, bg_color, 0, message, ab_overt,
						// Integer.parseInt(show_type), force, Integer.parseInt(transaparency),
						// Integer.parseInt(font_size), Integer.parseInt(position));
						// emaya

						result = ac.fingerPrintemm(intend_to, intend_id, ppid, msgid, Integer.parseInt(duration),
								repeat, interval, bg_color, font_color, spark, message, ab_overt,
								Integer.parseInt(font_size), Integer.parseInt(show_type), force, transparency, 10, 13,
								random);
						System.out.println("result" + result);
					} else {

						List<Integer> channel_list = new ArrayList<Integer>();
						channel_list.add(service_id);
//                        result = ac.fingerPrintecm(ab_intend_to, ab_intend_id, ab_ppid, msgid, x, y, Integer.parseInt(duration), Integer.parseInt(repeat_for), Integer.parseInt(time_gap), font_color, bg_color, 0, message, ab_overt, Integer.parseInt(show_type), force, Integer.parseInt(transaparency), Integer.parseInt(font_size), channel_list.size(), channel_list, Integer.parseInt(position));
						result = ac.fingerPrintEcm(ppid, msgid, Integer.parseInt(duration), repeat, interval, bg_color,
								font_color, spark, message, Integer.parseInt(font_size), Integer.parseInt(show_type),
								transparency, 10, 13, service_id, random);
						// String ppid, int mess_id, int duration, int repeat, int interval, String
						// bg_rgb, String txt_rgb, int spark, String message, int font_size, int
						// show_type, int transparency, int font_color, int bg_color, int
						// channel_id,boolean random

					}

				}

			} else if (castype == dc.gocas) {

				switch (position_type) {
				case "1":
					position_type = "0";
					break;
				case "2":
					position_type = "2";
					break;
				default:
					position_type = "1";
					break;
				}

				int go_overt = 0;
				int go_castype_count = c.getcascount(castype);
				if (go_castype_count == 1) {
					if (type.contains("1")) {
						go_overt = 1;
					} else if (type.contains("2")) {
						go_overt = 0;
					} else {
						go_overt = 2;
					}

					List<Integer> channel_list = new ArrayList<>();
					channel_list.add(service_id);

					result = gc.COMMAND_FING_14(intend_to, Integer.parseInt(intend_id), 1, channel_list.size(),
							channel_list, Integer.parseInt(position_type), Integer.parseInt(x), Integer.parseInt(y),
							Integer.parseInt(show_type), go_overt, Integer.parseInt(duration), 0, 0,
							Integer.parseInt(font_size), font_color, bg_color, Integer.parseInt(transaparency));

				}
//            ---------------------------------------TELECAST--------------------------------------
			} else if (castype == dc.telecas) {
//                int flag = 0;
				int tele_flag = 0;
				if (is_force) {
					tele_flag = 2;
				} else {
					if (type.equals("2")) {
						tele_flag = 3;
					} else {
						tele_flag = 1;
					}
				}

				if (position_type.contains("2")) {
					position_type = "0";
				} else {
					position_type = "1";
				}
				System.out.println("flag   ================ > " + tele_flag);
				if (intend_to == 1) {// mso

					start_date = Dateformat.curdate();
					enddate = Dateformat.curdate();
//                    time_gap = "1";
					position = "1";
					int i = 127;
					byte area_code = (byte) i;
					int r = 1;
					System.out.println("area code : " + area_code + " st :" + show_type + " ddd : " + 1 + "trans : "
							+ transaparency + " unit time:" + time_gap);
					r = tc.SendAreaFingerPrint(area_code, Integer.parseInt(show_type), 1,
							Integer.parseInt(transaparency), Integer.parseInt(position_type), service_id,
							Integer.parseInt(x), Integer.parseInt(y), font_color, bg_color, Integer.parseInt(duration),
							Integer.parseInt(repeat_for), Integer.parseInt(font_size), Integer.parseInt(time_gap),
							tele_flag, castype);
					if (r == 0) {
						result = "Success";
					} else {
						result = "Failed";
					}

				}
			} else if (castype == dc.kvcas) {
				int display_mode = Integer.parseInt(type);
				result = kv.device_fingerprint(intend_to, Integer.parseInt(intend_id), Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(time_gap), Integer.parseInt(font_size),
						Integer.parseInt(px), Integer.parseInt(py), font_color, bg_color,
						Integer.parseInt(transaparency), force, display_mode);
			} else if (castype == dc.icas) {
				if (position_type.contains("2")) {
					position_type = "1";
				} else {
					position_type = "0";
				}
				if (type.contains("2")) {
					type = "1";
				} else {
					type = "0";
				}
				int expiry = Dateformat.datetomillisecond(enddate);
				if (fp_type.equals("ecm")) {
					result = ic.ECMFingerPrint(service_id, Integer.parseInt(position_type), Integer.parseInt(type),
							Integer.parseInt(duration), Integer.parseInt(x), Integer.parseInt(y),
							Integer.parseInt(show_type), Integer.parseInt(font_size), font_color, bg_color, expiry, 10,
							8);
				} else if (fp_type.equals("emm")) {
					result = ic.EMMFingerPrint(2, "n/a", Integer.parseInt(position_type), Integer.parseInt(type),
							Integer.parseInt(duration), Integer.parseInt(x), Integer.parseInt(y),
							Integer.parseInt(show_type), Integer.parseInt(font_size), font_color, bg_color, expiry, 3,
							8);
				}
			}
			if (result.contains("Success")) {
				c.finger_print_log_new(intend_id, message, position, bg_color, font_size, font_color, duration,
						start_date, enddate, repeat_for, castype, time_gap, transaparency, fp_type, type,
						intend_to_disply, is_resend, is_force, service_id, position_type, x, y, show_type, "MSO BASED",
						is_del);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception rsms api send finger print mso:" + e.getMessage());
		}
		System.out.println("Fingerprint:" + result);
		return result;

	}

	public String stopfingerprint(int castype, String intend_id, String intend_to, String repeat_for, String duration,
			String fp_type, String type, String covert_type, String font_size, String position, String transparency,
			String bgcolor, String f_color, String service_id, String start_date, String end_date, String position_type,
			boolean is_force, boolean is_del, String x, String y, String time_gap, String msoid, String password) {
		String result = "";
		ProductTypeService pt = new ProductTypeService();
		differentcastype dc = new differentcastype();
		int msgid = pt.msgid;
		System.out.println("castype : " + castype + " intend_id : " + intend_id + " intend_id : " + intend_to
				+ "repeat for :" + repeat_for + "  duration : " + duration + " fp_type : " + fp_type + " type : " + type
				+ " covert type : " + covert_type + " fontsize : " + font_size + " position : " + position + " trans : "
				+ transparency + "  bgcolor : " + bgcolor + "fcolor : " + f_color + "service : " + service_id
				+ " sdate : " + start_date + " eda: " + end_date + " ptype : " + position_type + " isf : " + is_force
				+ " isd : " + is_del + "x : " + x + " y : " + y + " time : " + time_gap);
		try {
			if (dc.rcas == castype) {
				if (position.equals("null")) {
					position = "1";
				} else {
					position = position;
				}

				System.out.println("position postiong:" + position);
				if(isiptv) {
					result="Success";
				}else {
					
				
				result = gs.sendFingerprint(castype, intend_id, intend_to, repeat_for, duration, fp_type, type,
						covert_type, font_size, position, transparency, bgcolor, f_color, service_id, start_date,
						end_date, position_type, is_force, is_del, 0, msoid, password);
				}
			} else if (castype == dc.telecas) {

				int res = -50;

				if (is_force == false) {
					if (intend_to.equals("cardonly")) {
						System.out.println("");
						int cardno = Integer.parseInt(intend_id);
						res = tc.StopFingerPrint(cardno, castype);
						if (res == 0) {
							result = " Success in Telecas ";
						} else {
							result = "Failed in Telecas ";
						}
					} else {
						System.out.println("stop Area Code");
						byte areaCode = 0;
						if (intend_to.equals("lco")) {
							areaCode = Byte.valueOf(intend_id);

						} else if (intend_to.equals("mso")) {
							areaCode = Byte.valueOf("127");

						}

						res = tc.StopAreaFingerPrint(areaCode, castype);
						if (res == 0) {
							result = " Success in Telecas ";
						} else {
							result = "Failed in Telecas ";
						}
					}

				} else {
					if (intend_to.equals("cardonly")) {
						System.out.println("");
						int cardno = Integer.parseInt(intend_id);
						time_gap = "1";
						cardno = Integer.parseInt(intend_id);
						int rs = tc.SendFingerPrint(cardno, Integer.parseInt(type), 1, Integer.parseInt(transparency),
								Integer.parseInt(position), Integer.parseInt(service_id), Integer.parseInt(x),
								Integer.parseInt(y), f_color, bgcolor, Integer.parseInt(duration),
								Integer.parseInt(repeat_for), Integer.parseInt(font_size), Integer.parseInt(time_gap),
								4, castype);
						if (rs == 0) {
							result = "Success";
						} else {
							result = "Connection Refused";
						}
					} else if (intend_to.equals("lco")) {
						int tele_flag = 0;
						int tele_castype_count = c.getcascount(castype);
						byte area_code = (byte) (Integer.parseInt(intend_id));

						if (is_force) {

							tele_flag = 4;
						} else {
							if (type.equals("2")) {
								tele_flag = 3;

							} else {
								tele_flag = 1;
							}
						}
						int res1 = tc.SendAreaFingerPrint(area_code, Integer.parseInt("1"), Integer.parseInt(position),
								Integer.parseInt(transparency), Integer.parseInt(position),
								Integer.parseInt(service_id), Integer.parseInt(x), Integer.parseInt(y), f_color,
								bgcolor, Integer.parseInt(duration), Integer.parseInt(repeat_for),
								Integer.parseInt(font_size), Integer.valueOf(time_gap), tele_flag, castype);

						System.out.println("flag   ================ > " + tele_flag);
						if (res1 == 0) {
							result = "Success in Telecas ";
						} else {
							result = "Failed in Telecas ";
						}
					} else if (intend_to.equals("mso")) {
						int tele_flag = 0;
						int tele_castype_count = c.getcascount(castype);
						byte area_code = 127;
						if (is_force) {
							tele_flag = 4;
						} else {
							if (type.equals("2")) {
								tele_flag = 3;
							} else {
								tele_flag = 1;
							}
						}
						int res1 = tc.SendAreaFingerPrint(area_code, Integer.parseInt("1"), Integer.parseInt(position),
								Integer.parseInt(transparency), Integer.parseInt(position),
								Integer.parseInt(service_id), Integer.parseInt(x), Integer.parseInt(y), f_color,
								bgcolor, Integer.parseInt(duration), Integer.parseInt(repeat_for),
								Integer.parseInt(font_size), Integer.valueOf(time_gap), tele_flag, castype);

						System.out.println("flag   ================ > " + tele_flag);
						if (res1 == 0) {
							result = "Success in Telecas ";
						} else {
							result = "Failed in Telecas ";
						}
					}
				}
			} else if (castype == dc.gocas) {

				int go_overt = 0;
				int go_castype_count = c.getcascount(castype);
				if (type.contains("1")) {
					go_overt = 1;
				} else if (type.contains("2")) {
					go_overt = 0;
				} else {
					go_overt = 2;
				}

				List<Integer> channel_list = new ArrayList<Integer>();
				channel_list.add(0);
				int intend_to_disply = 0;
				if (intend_to.equals("mso")) {
					intend_to_disply = 1;
				} else if (intend_to.equals("cardonly")) {
					intend_to_disply = 2;
				} else if (intend_to.equals("lco")) {
					intend_to_disply = 3;
				}

				result = gc.COMMAND_FING_14(intend_to_disply, Integer.parseInt(intend_id), 0, channel_list.size(),
						channel_list, Integer.parseInt(position), 0, 0, 0, go_overt, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(time_gap), Integer.parseInt(font_size), f_color,
						bgcolor, Integer.parseInt(transparency));

			} else if (castype == dc.abvcas) {
				result = "Cas Not Valid";
//                result = ac.fingerPrint(intend_id, pswd, msgid, type, type, castype, msgid, castype, castype, castype, msgid, result);
			} else if (castype == dc.kvcas) {
				result = "Success";
			} else {
				result = "Cas Not Valid";
			}

			if (result.contains("Success")) {
				String msg = "";
				if (c.finger_print_log(intend_id, intend_to, msg, position, bgcolor, font_size, f_color, duration,
						fp_type, start_date, end_date, type, covert_type, repeat_for, castype, position_type, x, y,
						transparency, time_gap, is_force, service_id, "fingerprint", is_del)) {
					result = "Success";
				}
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMSAPI stop finger print" + e.getMessage());
		}

		return result;
	}

	public String sendScrollingByMSO(int castype, String intend_id, int intend_to, String repeat_for, String duration,
			String time_gap, String message, String force_msg, String del_msg, String scroll_msg, int lang_type,
			String scolor, String f_size, String position, int version, String transaparancy, String scrol_bg_color,
			boolean is_force, boolean is_resend, int serviceId, String ed_date, int scroll_id, String marque,
			String mso_id, String pswd) {
		String result = "";
		String transaction_id = "NULL";
		try {
			System.out.println("castype:" + castype + "intend_id:" + intend_id + "  Intend to :" + intend_to
					+ " repeat_for : " + repeat_for + " Duration:" + duration + "timegap:" + time_gap + " message : "
					+ message + "  force msg:  " + force_msg + "  del msg :" + del_msg + " scroll_msg :" + scroll_msg
					+ "langage type:" + lang_type + "scroll color :" + scolor + "  font size: " + f_size + " position :"
					+ position + " version: " + version + "  BG Scroll color :" + scrol_bg_color + " transaprency :"
					+ transaparancy);

String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

			if (is_force == true) {
				force_msg = "1";
			} else {
				force_msg = "0";
			}

			String tg = "5";
			String dur = "5";
			// ==========================================RCAS================================
			if (castype == dc.rcas) {
				if(isiptv) {
					result="Success";
				}else {
				result = gs.sendscroll(castype, intend_id, intend_to_disply, repeat_for, dur, tg, message, force_msg,
						del_msg, scroll_msg, lang_type, scolor, f_size, position, version, scrol_bg_color, mso_id,
						pswd);
				}
			}
			// ==========================================FCAS================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// ==========================================ENSCURITY================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}

			// ==========================================ABVCAS================================
			else if (castype == dc.abvcas) {
				int abvcount = c.getcascount(castype);
				if (abvcount == 1) {
					int mess_id = pt.msgidzero;
					String ppid = c.getmastercastype(castype).getGroupId();
					System.out.println("ppid  :" + ppid);

					result = ac.ScrollingOsd_New(intend_to, intend_id, ppid, message, mess_id,
							Integer.parseInt(duration), Integer.parseInt(repeat_for), Integer.parseInt(time_gap),
							scolor, scrol_bg_color, Integer.parseInt(position), Integer.parseInt(transaparancy),
							Integer.parseInt(f_size), 10, 13);

				}
				// ==========================================GOCAS================================
			} else if (castype == dc.gocas) {
				int gocount = c.getcascount(castype);
				int force = 0;
				if (is_force == true) {
					force = 1;
				}
				if (gocount == 1) {
					result = gc.COMMAND_OSD_14SCROLL(intend_to, Integer.parseInt(intend_id), 1,
							Integer.parseInt(duration), 0, 0, Integer.parseInt(f_size), scrol_bg_color, scolor, 1,
							message, force, Integer.parseInt(position));
				}
				// ==========================================TELECAST================================
			} else if (castype == dc.telecas) {
				int a = 127;
				byte areacode = (byte) a;
				int res = tc.SendAreaOsd(areacode, message, serviceId, Integer.parseInt(duration),
						Integer.parseInt(f_size), Integer.parseInt(position), scolor, scrol_bg_color, castype);
				if (res == 0) {
					System.out.println("TELECAST STOPPED SUCCESS : ");
					result = "Success";
				} else {
					result = "Failed";
				}
				// ==========================================ICAS================================
			} else if (castype == dc.icas) {
				if (position.equals("2")) {
					position = "0";
				}
				int user_id = c.getcustomerid(intend_id);
				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableScrolling(Integer.parseInt(transaparancy), message, 2,
						String.valueOf(user_id), "eng", scrol_bg_color, scolor, 1, end_time,
						Integer.parseInt(force_msg), Integer.parseInt(position), Integer.parseInt(marque), 50, 0);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}
			}

			if (result.contains("Success")) {

				c.insert_scroll_version(message, f_size, position, version, scolor, intend_to_disply, intend_id,
						repeat_for, duration, time_gap, String.valueOf(lang_type), scrol_bg_color, transaparancy,
						castype, is_force, is_resend, serviceId, "MSO BASED");
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API SEND SCROLL MSO:" + e.getMessage());
		}
		return result;

	}

	public String sendScrollingByLco(int castype, String intend_id, int intend_to, String repeat_for, String duration,
			String time_gap, String message, String force_msg, String del_msg, String scroll_msg, int lang_type,
			String scolor, String f_size, String position, int version, String transaparancy, String scrol_bg_color,
			boolean is_force, boolean is_resend, int serviceId, String ed_date, int scroll_id, String marque,
			String mso_id, String pswd) {
		String result = "";
		String transaction_id = "NULL";
		try {
			System.out.println("castype:" + castype + "intend_id:" + intend_id + "  Intend to :" + intend_to
					+ " repeat_for : " + repeat_for + " Duration:" + duration + "timegap:" + time_gap + " message : "
					+ message + "  force msg:  " + force_msg + "  del msg :" + del_msg + " scroll_msg :" + scroll_msg
					+ "langage type:" + lang_type + "scroll color :" + scolor + "  font size: " + f_size + " position :"
					+ position + " version: " + version + "  BG Scroll color :" + scrol_bg_color + " transaprency :"
					+ transaparancy);

String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}
			if (is_force == true) {
				force_msg = "1";
			} else {
				force_msg = "0";
			}

			String tg = "5";
			String dur = "5";
			// ==========================================RCAS================================
			if (castype == dc.rcas) {
				if(isiptv) {
					result="Success";
				}else {
					
				result = gs.sendscroll(castype, intend_id, intend_to_disply, repeat_for, dur, tg, message, force_msg,
						del_msg, scroll_msg, lang_type, scolor, f_size, position, version, scrol_bg_color, mso_id,
						pswd);
			}
			}
			// ==========================================FCAS================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// ==========================================ENSCURITY================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}

			// ==========================================ABVCAS================================
			else if (castype == dc.abvcas) {
				int abvcount = c.getcascount(castype);
				if (abvcount == 1) {

					int mess_id = 0;

					String ppid = c.getmastercastype(castype).getGroupId();
					System.out.println("ppid  :" + ppid);
					result = ac.ScrollingOsd_New(intend_to, intend_id, ppid, message, mess_id,
							Integer.parseInt(duration), Integer.parseInt(repeat_for), Integer.parseInt(time_gap),
							scolor, scrol_bg_color, Integer.parseInt(position), Integer.parseInt(transaparancy),
							Integer.parseInt(f_size), 10, 13);

				}
				// ==========================================KVCAS================================
			} else if (castype == dc.kvcas) {
				if (position.equals("1")) {
					position = "top";
				} else if (position.equals("2")) {
					position = "bottom";
				} else {
					position = "left";
				}
				result = kv.add_scroll_caption(Integer.parseInt(intend_id), intend_to, serviceId, ed_date,
						Integer.parseInt(time_gap), position, scolor, scrol_bg_color, message, scroll_id);
				// ==========================================TELECAS================================
			} else if (castype == dc.telecas) {
				int telecount = c.getcascount(castype);
				if (telecount == 1) {

					byte Ac = Byte.valueOf(intend_id);
					int rsp = 0;
					if (is_force) {

						rsp = tc.ForceOsdSend(Ac, message, serviceId, Integer.valueOf(duration),
								Integer.valueOf(f_size), Integer.valueOf(position), scolor, scrol_bg_color, castype);
					} else {
						rsp = tc.SendAreaOsd(Ac, message, serviceId, Integer.valueOf(duration), Integer.valueOf(f_size),
								Integer.valueOf(position), scolor, scrol_bg_color, castype);
					}
					if (rsp == 0) {
						result = "Success";
					} else {
						result = "Failed";
					}
				}
				// ==========================================GOCAS================================
			} else if (castype == dc.gocas) {
				int gocount = c.getcascount(castype);
				if (gocount == 1) {
					int force = 0;
					if (is_force == true) {
						force = 1;
					}
					result = gc.COMMAND_OSD_14SCROLL(intend_to, Integer.parseInt(intend_id), 1,
							Integer.parseInt(duration), 0, 0, Integer.parseInt(f_size), scrol_bg_color, scolor, 1,
							message, force, Integer.parseInt(position));
				}
				// ==========================================ICAS================================
			} else if (castype == dc.icas) {
				if (position.equals("2")) {
					position = "0";
				}
				int group_id = c.getlcogroupid(Integer.parseInt(intend_id));
				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableScrolling(Integer.parseInt(transaparancy), message, 4,
						String.valueOf(group_id), "eng", scrol_bg_color, scolor, 1, end_time,
						Integer.parseInt(force_msg), Integer.parseInt(position), Integer.parseInt(marque), 50, 0);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}
			}

			if (result.contains("Success")) {

				c.insert_scroll_version(message, f_size, position, version, scolor, intend_to_disply, intend_id,
						repeat_for, duration, time_gap, String.valueOf(lang_type), scrol_bg_color, transaparancy,
						castype, is_force, is_resend, serviceId, "LCO BASED");
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMSAPI Send scroll lco:" + e.getMessage());
		}
		return result;

	}

	public String sendScrollingBySmartcard(int castype, String intend_id, int intend_to, String repeat_for,
			String duration, String time_gap, String message, String force_msg, String del_msg, String scroll_msg,
			int lang_type, String scolor, String f_size, String position, int version, String transaparancy,
			String scrol_bg_color, boolean is_force, boolean is_resend, int serviceId, String ed_date, int scroll_id,
			String marque, String mso_id, String pswd) {
		String result = "";
		System.out.println("fffff");
		String transaction_id = "NULL";
		try {
			System.out.println("castype:" + castype + "||" + "intend_id:" + intend_id + "  Intend to :" + intend_to
					+ " repeat_for : " + repeat_for + " Duration:" + duration + "timegap:" + time_gap + " message : "
					+ message + "  force msg:  " + force_msg + "  del msg :" + del_msg + " scroll_msg :" + scroll_msg
					+ "langage type:" + lang_type + "scroll color :" + scolor + "  font size: " + f_size + " position :"
					+ position + " version: " + version + "  BG Scroll color :" + scrol_bg_color + " transaprency :"
					+ transaparancy);

String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}
			System.out.println("intend_to_disply:" + intend_to_disply);
//	            ==================================RCAS================================================

			if (castype == dc.rcas) {
				if (is_force == true) {
					force_msg = "1";
				} else {
					force_msg = "0";
				}
				String tg = "5";
				String dur = "5";
				if(isiptv) {
					result="Success";
				}else {
					
				
				result = gs.sendscroll(castype, intend_id, intend_to_disply, repeat_for, dur, tg, message, force_msg,
						del_msg, scroll_msg, lang_type, scolor, f_size, position, version, scrol_bg_color, mso_id,
						pswd);
				}
			}
			// ==========================================FCAS================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// ==========================================ENSCURITY================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}

			// ==================================ABV=====================================================
			else if (castype == dc.abvcas) {

				String ppid = c.getmastercastype(castype).getGroupId();
				int msgid1 = c.getmaxscrollId();
				msgid1 = ((msgid1 + 1) % 65351);
				System.out.println("ppid : " + ppid);
				result = ac.ScrollingOsd_New(intend_to, intend_id, ppid, message, msgid1, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(time_gap), scolor, scrol_bg_color,
						Integer.parseInt(position), Integer.parseInt(transaparancy), Integer.parseInt(f_size), 10, 13);

			} // ==================================TELECAST=================================================
			else if (castype == dc.telecas) {
				System.out.println("ENTER TELECASE CONTROL");
				int cardno = Integer.valueOf(intend_id);
				int rsp = 1;
				if (is_force == false) {
					System.out.println("card : " + cardno + "msg : " + message + " servi : " + serviceId + " dur : "
							+ duration + " fsize : " + f_size + " poss : " + position + " fcolor : " + scolor + " bg : "
							+ scrol_bg_color);
					rsp = tc.SendOsdToCard(cardno, message, serviceId, Integer.valueOf(duration),
							Integer.valueOf(f_size), Integer.valueOf(position), scrol_bg_color, scolor, castype);
					if (rsp == 0) {
						result = "Success";
					} else {
						result = "Failed";
					}
				} else {
					result = "Force Scrolling Not Available For Card";
				}

			} else if (castype == dc.kvcas) {
				if (position.equals("1")) {
					position = "top";
				} else if (position.equals("2")) {
					position = "bottom";
				} else {
					position = "left";
				}
				result = kv.add_scroll_caption(Integer.parseInt(intend_id), intend_to, serviceId, ed_date,
						Integer.parseInt(time_gap), position, scolor, scrol_bg_color, message, scroll_id);
			} // ======================================GOCAS==============================================
			else if (castype == dc.gocas) {
				int force = 0;
				if (is_force == true) {
					force = 1;
				}
				result = gc.COMMAND_OSD_14SCROLL(intend_to, Integer.parseInt(intend_id), 1, Integer.parseInt(duration),
						0, 0, Integer.parseInt(f_size), scrol_bg_color, scolor, 1, message, force,
						Integer.parseInt(position));
				// ======================================ICAS==============================================
			} else if (castype == dc.icas) {
				if (position.equals("2")) {
					position = "0";
				}
				int user_id = c.getcustomerid(intend_id);
				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableScrolling(Integer.parseInt(transaparancy), message, 1,
						String.valueOf(user_id), "eng", scrol_bg_color, scolor, 1, end_time,
						Integer.parseInt(force_msg), Integer.parseInt(position), Integer.parseInt(marque), 50, 0);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}

			} else {
				result = "NO CAS AVAILABLE";
			}

			if (result.contains("Success")) {

				c.insert_scroll_version(message, f_size, position, version, scolor, intend_to_disply, intend_id,
						repeat_for, duration, time_gap, String.valueOf(lang_type), scrol_bg_color, transaparancy,
						castype, is_force, is_resend, serviceId, "SMARTCARD BASED");
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API Send Scroll smartcard:" + e.getMessage());
		}

		System.out.println("result:" + result);

		return result;

	}

	public String StopForceScrolling(int castype, String intend_id, int intend_to, String repeat_for, String duration,
			String time_gap, String message, String force_msg, String del_msg, String scroll_msg, int lang_type,
			String scolor, String f_size, String position, int version, String transaparancy, String scrol_bg_color,
			int id, int service_id, int scroll_id, String mso_id, String pswd) {
		String result = "";
		try {
			System.out.println("castype:" + castype + "intend_id:" + intend_id + "  Intend to :" + intend_to
					+ " repeat_for : " + repeat_for + " Duration:" + duration + "timegap:" + time_gap + " message : "
					+ message + "  force msg:  " + force_msg + "  del msg :" + del_msg + " scroll_msg :" + scroll_msg
					+ "langage type:" + lang_type + "scroll color :" + scolor + "  font size: " + f_size + " position :"
					+ position + " version: " + version + "  BG Scroll color :" + scrol_bg_color + " transaprency :"
					+ transaparancy);

String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}
//	          ============================================RCAS=============================================================
			if (castype == dc.rcas) {

				String tg = "5";
				String dur = "5";
				if(isiptv) {
					result="Success";
				}else {
				result = gs.sendscroll(castype, intend_id, intend_to_disply, repeat_for, dur, tg, message, "1", "1",
						scroll_msg, lang_type, scolor, f_size, position, version, scrol_bg_color, mso_id, pswd);
				}
			} else if (castype == dc.abvcas) {
//	         ============================================ABVCAS==============================================================
				int abv_count = c.getcascount(castype);
				if (abv_count == 1) {
					String ppid = "180501";
					int mess_id = 0;
					result = ac.ScrollingOsd(intend_to, intend_id, ppid, message, mess_id, Integer.parseInt(duration),
							Integer.parseInt(repeat_for), Integer.parseInt(time_gap), scolor, scrol_bg_color,
							Integer.parseInt(position), Integer.parseInt(transaparancy), Integer.parseInt(f_size));
					System.out.println("ABV STOPPED SUCCESS : " + result);
				}
			} else if (castype == dc.telecas) {
//	          =============================================TELECAST============================================================
				if (intend_to_disply.equals("lco")) {
					intend_id = intend_id;
				} else if (intend_to_disply.equals("mso")) {
					intend_id = "127";
				}

				byte area = Byte.valueOf(intend_id);

				int rsp = tc.ForceOsdStop(area, message, service_id, Integer.valueOf(duration), Integer.valueOf(f_size),
						Integer.valueOf(position), scolor, scrol_bg_color, castype);
				if (rsp == 0) {
					System.out.println("TELECAST STOPPED SUCCESS : ");
					result = "Success";
				} else {
					result = "Failed";
				}
			} else if (castype == dc.gocas) {
//	         ===========================================GO CAS========================================================
				int go_count = c.getcascount(castype);
				if (go_count == 1) {
					result = gc.COMMAND_OSD_14SCROLL(intend_to, Integer.parseInt(intend_id), 0,
							Integer.parseInt(duration), Integer.parseInt(repeat_for), Integer.parseInt(time_gap),
							Integer.parseInt(f_size), scrol_bg_color, scolor, 1, message,
							Integer.parseInt(String.valueOf(force_msg)), Integer.parseInt(position));
					System.out.println("GOCAS STOPPED SUCCESS : " + result);
				}
			} else if (castype == dc.kvcas) {
				result = kv.delete_scroll_caption(scroll_id);
				if (result.equals("Success")) {
					c.updatekvcasScroll(scroll_id);
				}
			} else {
				result = "NOT AVAILABLE ";
			}
			if (result.contains("Success")) {
				c.updateforceScroll(id);
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API STOP SCROLL:" + e.getMessage());
		}
		return result;

	}

	public String sendOSDByMSO(int castype, int intend_to, String intend_id, String duration, String repeat_for,
			String interval, String font_size, String bgcolor, String font_color, String transparency, String message,
			boolean is_force, boolean is_del, boolean is_resend, int serviceId, String mso_id, String pswd) {
		String result = "";
		String transaction_id = "NULL";
		int msgid = pt.msgid;
		String ip = c.getServerIp(castype);

		System.out.println("CAS TYPE: " + castype + "intend_id:" + intend_id + " intend_to_disply :" + intend_to
				+ " Duration :" + duration + " repeat_for :" + duration + " interval:" + interval + " force :"
				+ is_force + "  del :" + is_del + "message: " + message);
		try {
			String force = "";
			String del = "";
			if (is_force == true) {
				force = "1";
			} else {
				force = "0";
			}
			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
			String intend_to_disply = "";
			
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}
			// ======================================================RCAS============================================================
			if (castype == dc.rcas) {
				if(isiptv) {
					result="Success";
				}else {
					result = gs.sendOSD(castype, intend_id, intend_to_disply, duration, repeat_for, interval, force, del,
							message, mso_id, pswd);
				}
				
				System.out.println("cas result:" + result);
			}
			// ======================================================ABVCAS============================================================
			else if (castype == dc.abvcas) {
				System.out.println("message going to abv");

				String ppid = c.getmaster(castype).getGroupId();
				System.out.println("ppid  :" + ppid);
				result = ac.osd(intend_to, intend_id, ppid, message, msgid, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval));
			}

			// ======================================================ENSCURITY============================================================
			else if (castype == dc.ensurity) {

				result = "No operation available for this cas type";
			}
			// ======================================================FCAS============================================================
			else if (castype == dc.fcas) {

				result = "No operation available for this cas type";
			}

			// ======================================================GOCAS============================================================
			else if (castype == dc.gocas) {
				int gocount = c.getcascount(castype);
				if (gocount == 1) {
					result = gc.COMMAND_OSD_14(intend_to, Integer.parseInt(intend_id), 1, Integer.parseInt(duration), 0,
							Integer.parseInt(interval), Integer.parseInt(font_size), bgcolor, font_color,
							Integer.parseInt(transparency), message, Integer.parseInt(force));
				}
			}
			// ======================================================TELECAST============================================================
			else if (castype == dc.telecas) {
				int a = 127;
				byte areacode = (byte) a;
				int res = 1;
				if (is_force == true) {
					res = tc.ForceOsdSend(areacode, message, serviceId, Integer.parseInt(duration),
							Integer.parseInt(font_size), 4, font_color, bgcolor, castype);
				} else {
					res = tc.SendAreaOsd(areacode, message, serviceId, Integer.parseInt(duration),
							Integer.parseInt(font_size), 4, font_color, bgcolor, castype);
				}

				if (res == 0) {
					System.out.println("TELECAST STOPPED SUCCESS : ");
					result = "Success";
				} else {
					result = "Failed";
				}
			}
			// ======================================================KVCAS============================================================
			else if (castype == dc.kvcas) {
				result = kv.send_device_message(intend_to, Integer.valueOf(intend_id), serviceId,
						Integer.parseInt(force), Integer.parseInt(duration), Integer.parseInt(font_size), font_color,
						bgcolor, Integer.parseInt(transparency), message);
			}
			// ======================================================ICAS============================================================
			else if (castype == dc.icas) {

				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableOSD(Integer.parseInt(transparency), message, 2, "n/a", "eng", bgcolor,
						font_color, 0, end_time, Integer.parseInt(force), 0, 1, 50, 0, ip);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}
			}

			if (result.contains("Success")) {
				c.insert_mesage_historynew(intend_id, intend_to_disply, message, font_color, bgcolor, repeat_for,
						duration, interval, force, castype, is_resend, transparency, serviceId, font_size, "MSO BASE");
				c.insert_message_log(message, intend_id, intend_to_disply, force, del, repeat_for, duration, interval,
						font_color, bgcolor, castype);
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API MESSAGE SEND MSO:" + e.getMessage());
		}
		return result;
	}

	public String sendOSDByLCO(int castype, int intend_to, String intend_id, String duration, String repeat_for,
			String interval, String font_size, String bgcolor, String font_color, String transparency, String message,
			boolean is_force, boolean is_del, boolean is_resend, int serviceId, String mso_id, String pswd) {
		String transaction_id = "NULL";
		String result = "";
		int msgid = pt.msgid;
		String ip = c.getServerIp(castype);
		try {
			System.out.println("castype : " + castype + " intend_to : " + intend_to + " intend_id : " + intend_id
					+ " dur : " + duration + " repeat for : " + repeat_for + " interval : " + interval + "fsize : "
					+ font_size + " bgcolor : " + bgcolor + " fcolor : " + font_color + " trans : " + transparency
					+ " msg : " + message + " isf : " + is_force + " isd : " + is_del + " irs : " + is_resend
					+ " service : " + serviceId);
			String force = "";
			String del = "";
			if (is_force == true) {
				force = "1";
			} else {
				force = "0";
			}
			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
			String intend_to_disply = "";
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

//	            ==============================RCAS===============================================
			if (castype == dc.rcas) {
				if(isiptv) {
					result="Success";
				}else {
					result = gs.sendOSD(castype, intend_id, intend_to_disply, duration, repeat_for, interval, force, del,
							message, mso_id, pswd);

				}
				System.out.println("send mail:" + castype);
				
				System.out.println("cas result:" + result);
			}
			// ======================================================ENSCURITY============================================================
			else if (castype == dc.ensurity) {

				result = "No operation available for this cas type";
			}
			// ======================================================FCAS============================================================
			else if (castype == dc.fcas) {

				result = "No operation available for this cas type";
			}

			// ====================================ABVCAS========================================

			else if (castype == dc.abvcas) {

				String ppid = c.getmaster(castype).getGroupId();
				System.out.println("ppid  :" + ppid);
				result = ac.osd(intend_to, intend_id, ppid, message, msgid, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval));
			} // =======================================GOCAS=======================================

			else if (castype == dc.gocas) {
				result = gc.COMMAND_OSD_14(intend_to, Integer.parseInt(intend_id), 1, Integer.parseInt(duration), 0,
						Integer.parseInt(interval), Integer.parseInt(font_size), bgcolor, font_color,
						Integer.parseInt(transparency), message, Integer.parseInt(force));

			}
			// ======================================================TELECAST============================================================
			else if (castype == dc.telecas) {

				byte areacode = Byte.valueOf(intend_id);
				int position = 4;
				int rsp = 0;
				if (is_force == false) {

					rsp = tc.SendAreaOsd(areacode, message, serviceId, Integer.valueOf(duration),
							Integer.valueOf(font_size), position, font_color, bgcolor, castype);

				} else {
					rsp = tc.ForceOsdSend(areacode, message, serviceId, Integer.valueOf(duration),
							Integer.valueOf(font_size), position, font_color, bgcolor, castype);
				}
				if (rsp == 0) {
					result = "Success";
				} else {
					result = "Failed";
				}
			}
			// ======================================================KVCAS============================================================
			else if (castype == dc.kvcas) {
				int region_id = Integer.valueOf(intend_id);
				result = kv.send_device_message(intend_to, region_id, serviceId, Integer.parseInt(force),
						Integer.parseInt(duration), Integer.parseInt(font_size), font_color, bgcolor,
						Integer.parseInt(transparency), message);
			}
			// ======================================================ICAS============================================================
			else if (castype == dc.icas) {

				int group_id = c.getlcogroupid(Integer.parseInt(intend_id));
				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableOSD(Integer.parseInt(transparency), message, 4, String.valueOf(group_id),
						"eng", bgcolor, font_color, 0, end_time, Integer.parseInt(force), 0, 1, 50, 0, ip);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}
			}

			if (result.contains("Success")) {
				c.insert_mesage_historynew(intend_id, intend_to_disply, message, font_color, bgcolor, repeat_for,
						duration, interval, force, castype, is_resend, transparency, serviceId, font_size, "LCO BASE");
				c.insert_message_log(message, intend_id, intend_to_disply, force, del, repeat_for, duration, interval,
						font_color, bgcolor, castype);
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API send message lco:" + e.getMessage());
		}
		return result;
	}

	public String sendOSDBySmartcard(int castype, int intend_to, String intend_id, String duration, String repeat_for,
			String interval, String font_size, String bgcolor, String font_color, String transparency, String message,
			boolean is_force, boolean is_del, boolean is_resend, int serviceId, String mso_id, String pswd) {
		String result = "";
		String transaction_id = "NULL";
		String ip = c.getServerIp(castype);
		try {
			String force = "";
			String del = "";

			System.out.println("cassrs:" + is_force);
			if (is_force == true) {
				force = "1";
			} else {
				force = "0";
			}
			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
			String intend_to_disply = "";
			switch (intend_to) {
			case 1:
				intend_to_disply = "mso";
				break;
			case 2:
				if(isiptv) {
					intend_to_disply = "lco";

				}else {
					intend_to_disply = "cardonly";

				}
				break;
			case 3:
				if(isiptv) {
					intend_to_disply = "subscriber";

				}else {
					intend_to_disply = "lco";

				}
				break;
			default:
				break;
			}

			int msgid1 = c.getmaxMessageId();

			msgid1 = ((msgid1 + 1) % 65351);

//	            ===========================================RCAS===========================================
			if (castype == dc.rcas) {

				System.out.println("castype  : " + castype + " intend_id : " + intend_id + "intend_disp : "
						+ intend_to_disply + " duration : " + duration + " repeatfor : " + repeat_for + " interval : "
						+ interval + " force : " + force + " del : " + del + " msg : " + message + " msoid : " + mso_id
						+ " msopwd : " + pswd);
				if(isiptv) {
					result="Success";
				}else {
					result = gs.sendOSD(castype, intend_id, intend_to_disply, duration, repeat_for, interval, force, del,
							message, mso_id, pswd);
				}
				

			}
			// ======================================================ENSCURITY============================================================
			else if (castype == dc.ensurity) {

				result = "No operation available for this cas type";
			}
			// ======================================================FCAS============================================================
			else if (castype == dc.fcas) {

				result = "No operation available for this cas type";
			}

			// ===========================================ABVCAS==============================================
			else if (castype == dc.abvcas) {

				String ppid = c.getmaster(castype).getGroupId();
				System.out.println("ppid  :" + ppid);
				if (is_force == false) {
					System.out.println("Before : " + " intend_to : " + intend_to + " intend_id : " + intend_id
							+ " ppid : " + ppid + " msg : " + message + " msgid : " + msgid1 + " dura : " + duration
							+ " repeat for : " + repeat_for + " interval : " + interval + " fcolor : " + font_color
							+ " bgcolor : " + bgcolor + " trans : " + transparency + " fsize : " + font_size);
					result = ac.osd(intend_to, intend_id, ppid, message, msgid1, Integer.parseInt(duration),
							Integer.parseInt(repeat_for), Integer.parseInt(interval));
				}
			} // ============================================GOCAS==============================================
			else if (castype == dc.gocas) {
				System.out.println("================GOCAS MSG TO CARD=====================");
				System.out.println("Before : " + "intend to : " + intend_to + " intend_id : " + intend_id + " 1 : " + 1
						+ " dura : " + duration + " repeat for : " + repeat_for + " interval : " + interval
						+ " fsize : " + font_size + " bgcolor : " + bgcolor + " fcolor : " + font_color + " trans : "
						+ transparency + " msg : " + message + " force : " + force);
				result = gc.COMMAND_OSD_14(intend_to, Integer.parseInt(intend_id), 1, Integer.parseInt(duration), 0,
						Integer.parseInt(interval), Integer.parseInt(font_size), bgcolor, font_color,
						Integer.parseInt(transparency), message, Integer.parseInt(force));
			} // =============================================TELECAST==========================================
			else if (castype == dc.telecas) {

				if (is_force == false) {
					int cardid = Integer.valueOf(intend_id);
					int position = 4;
					System.out.println("Before Send : " + " card : " + cardid + " msg : " + message + " serviceid : "
							+ serviceId + " duration :" + duration + " fs : " + font_size + " pos " + position);
					int rsp = tc.SendOsdToCard(cardid, message, serviceId, Integer.valueOf(duration),
							Integer.valueOf(font_size), position, font_color, bgcolor, castype);
					if (rsp == 0) {
						result = "Success";
					} else {
						result = "Failed";
					}
				} else {
					result = "Force Message Not Available For Card";
				}
			}
			// ======================================================KVCAS============================================================

			else if (castype == dc.kvcas) {

				int cardid = Integer.parseInt(intend_id);
				result = kv.send_device_message(intend_to, cardid, serviceId, Integer.parseInt(force),
						Integer.parseInt(duration), Integer.parseInt(font_size), font_color, bgcolor,
						Integer.parseInt(transparency), message);
			}
			// ======================================================ICAS============================================================
			else if (castype == dc.icas) {

				int user_id = c.getcustomerid(intend_id);
				int end_time = Dateformat.secondsToTimeInInteger(Integer.parseInt(duration));
				transaction_id = ic.enableOSD(Integer.parseInt(transparency), message, 1, String.valueOf(user_id),
						"eng", bgcolor, font_color, 0, end_time, Integer.parseInt(force), 0, 1, 50, 0, ip);
				if (!transaction_id.equalsIgnoreCase("Failed")) {
					result = "Success";
				} else {
					result = "Osd not sended";
				}
			}

			if (result.contains("Success")) {

				c.insert_message_historynew(intend_id, intend_to_disply, message, font_color, bgcolor, repeat_for,
						duration, interval, force, castype, is_resend, transparency, serviceId, font_size,
						"FOR SINGLE SMARTCARD", transaction_id);

				c.insert_message_log(message, intend_id, intend_to_disply, force, del, repeat_for, duration, interval,
						font_color, bgcolor, transaction_id, castype, is_resend);

			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API SEND MESSAGE SMARTCARD:" + e.getMessage());
		}
		return result;
	}

	public String send_osd(int castype, int intend_to, String intend_id, String duration, String repeat_for,
			String interval, String font_size, String bgcolor, String font_color, String transparency, String message,
			boolean is_force, boolean is_del, boolean is_resend, int serviceId, String mso_id, String pswd) {
		String result = "";
		String transaction_id = "NULL";
		int msgid = pt.msgid;
		try {
			String force = "";
			String del = "";
			if (is_force == true) {
				force = "1";
			} else {
				force = "0";
			}
			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
String intend_to_disply = "";
			
			switch (intend_to) {
case 1:
	intend_to_disply = "mso";
	break;
case 2:
	if(isiptv) {
		intend_to_disply = "lco";

	}else {
		intend_to_disply = "cardonly";

	}
	break;
case 3:
	if(isiptv) {
		intend_to_disply = "subscriber";

	}else {
		intend_to_disply = "lco";

	}
	break;
default:
	break;
}
			// ===========================================================RCAS==================================================

			if (castype == dc.rcas) {
				System.out.println("send mail:" + castype);

				if(isiptv) {
				result="Success";	
				}else {
					result = gs.sendOSD(castype, intend_id, intend_to_disply, duration, repeat_for, interval, force, del,
							message, mso_id, pswd);
				}

				
				System.out.println("cas result:" + result);
			}
			// ===========================================================ABVCAS==================================================

			else if (castype == dc.abvcas) {
				String ppid = "180501";// for default value program provider id for saitv
				result = ac.NormalOsd(intend_to, intend_id, ppid, message, msgid, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval), font_color, bgcolor,
						Integer.parseInt(transparency), Integer.parseInt(font_size));
			}
			// ===========================================================GOCAS==================================================
			else if (castype == dc.gocas) {
				result = gc.COMMAND_OSD_14(intend_to, Integer.parseInt(intend_id), 1, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval), Integer.parseInt(font_size), bgcolor,
						font_color, Integer.parseInt(transparency), message,
						Integer.parseInt(String.valueOf(is_force)));
			}
			// ===========================================================TELECAST==================================================
			else if (castype == dc.telecas) {
				result = "No operation available for this cas type";
			} else {
				castype = 0;
				result = gs.sendOSD(1, intend_id, intend_to_disply, duration, repeat_for, interval, force, del, message,
						mso_id, pswd);
				System.out.println("cas result:" + result);
				String ppid = "180501";// for default value program provider id for saitv
				ac.NormalOsd(intend_to, intend_id, ppid, message, msgid, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval), font_color, bgcolor,
						Integer.parseInt(transparency), Integer.parseInt(font_size));
			}
			if (result.contains("Success")) {
				c.insert_message_historynew(intend_id, intend_to_disply, message, font_color, bgcolor, repeat_for,
						duration, interval, force, castype, is_resend, transparency, serviceId, font_size, "RESEND",
						transaction_id);
				c.insert_message_log(message, intend_id, intend_to_disply, force, del, repeat_for, duration, interval,
						font_color, bgcolor, transaction_id, castype, is_resend);
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API RESEND MESSAGE:" + e.getMessage());
		}
		return result;
	}

	public String stop_force_osd(int castype, int intend_to, String intend_id, String duration, String repeat_for,
			String interval, String font_size, String bgcolor, String font_color, String transparency, String message,
			boolean is_force, boolean is_del, boolean is_resend, int id, String mso_id, String pswd) throws Exception {

		System.out.println(" RSMS API CLASS : STOP castype : " + castype + "intend_to : " + intend_to + " intend_id : "
				+ intend_id + " duration : " + duration + " font size : " + font_size + " msg : " + message + " isf : "
				+ is_force + " id : " + id);
		String result = "";
		try {
			String force = "";
			String del = "";
			if (is_force == true) {
				force = "1";
			} else {
				force = "0";
			}
			if (is_del == true) {
				del = "1";
			} else {
				del = "0";
			}
			String intend_to_disply = "";
			
			switch (intend_to) {
case 1:
	intend_to_disply = "mso";
	break;
case 2:
	if(isiptv) {
		intend_to_disply = "lco";

	}else {
		intend_to_disply = "cardonly";

	}
	break;
case 3:
	if(isiptv) {
		intend_to_disply = "subscriber";

	}else {
		intend_to_disply = "lco";

	}
	break;
default:
	break;
}
			// ======================================================================RCAS===============================================
			if (castype == dc.rcas) {
				System.out.println("send mail:" + castype);
				if(isiptv) {
					result = "Success";
				}else {
					result = gs.sendOSD(castype, intend_id, intend_to_disply, duration, repeat_for, interval, force, del,
							message, mso_id, pswd);
				}
				
				System.out.println("cas result:" + result);
			}
			// ======================================================================ABCAS===============================================
			else if (castype == dc.abvcas) {
				result = "NOT AVAILABLE";
			}
			// ======================================================================GOCAS===============================================
			else if (castype == dc.gocas) {
				result = gc.COMMAND_OSD_14(intend_to, Integer.parseInt(intend_id), 0, Integer.parseInt(duration),
						Integer.parseInt(repeat_for), Integer.parseInt(interval), Integer.parseInt(font_size), bgcolor,
						font_color, Integer.parseInt(transparency), message, Integer.parseInt(force));
			}
			// ======================================================================TELECAST===============================================
			else if (castype == dc.telecas) {
				if (is_force == false) {

					if (intend_to == 1) {
						intend_id = "127";
					} else {
						intend_id = intend_id;
					}
					byte areaCode = Byte.valueOf(intend_id);

					System.out.println("Areacode : " + areaCode + " mesh : " + message + " id : " + id + " duration : "
							+ duration + "fonts : " + font_size + "kkk : " + 4);
					int res = tc.ForceOsdStop(areaCode, message, id, Integer.parseInt(duration),
							Integer.valueOf(font_size), 4, font_color, bgcolor, castype);
					if (res == 0) {
						result = "Success";
					} else {
						result = "Failed";
					}
				}
			} else if (castype == dc.kvcas) {
				result = kv.delete_device_message(Integer.parseInt(intend_id), intend_to);
				if (result.equals("Success")) {
					if (intend_to == 2 || intend_to == 3) {
						c.updateMessage(intend_id, intend_to_disply, castype);
					} else {
						c.updateforceMessage(castype);
					}

				}
			}
			if (result.contains("Success")) {
				System.out.println("force***" + is_force + "is_del****" + is_del);
				c.updateMessageHistory(is_force, is_del, id);
				c.insert_message_log(message, intend_id, intend_to_disply, force, del, repeat_for, duration, interval,
						font_color, bgcolor, castype);
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception IN RSMS API stop message:" + e.getMessage());
		}
		return result;
	}

	public String forcetuning(String intend_id, String intend_to, String mso_id, String pswd) {
		String result = "";
		int castype = c.getSubscriberAccountscastype(intend_id);
		try {
			if (castype == 1) {
				result = gs.sendForceTuning(castype, intend_id, intend_to, mso_id, pswd);
			} else if (castype == 9) {
				result = svcas.forcetunning(intend_id, castype);
			} else {
				result = "Not Available for this CAS";
			}

			if (result.contains("Success")) {
				c.forcetuning_log(intend_id, intend_to, castype);

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in rsms api forcetuning" + e.getMessage());
		}
		return result;

	}

	public String sendMailByLco(int castype, String intend_id, int intend_to, String expiry_date, String title,
			String message, String sender, boolean is_resend, int mail_id, int display_type, String mso_id,
			String pswd) {
		String result = "";
		try {
			System.out.println("send mail:" + castype);
String intend_to_disply = "";
			
			switch (intend_to) {
case 1:
	intend_to_disply = "mso";
	break;
case 2:
	if(isiptv) {
		intend_to_disply = "lco";

	}else {
		intend_to_disply = "cardonly";

	}
	break;
case 3:
	if(isiptv) {
		intend_to_disply = "subscriber";

	}else {
		intend_to_disply = "lco";

	}
	break;
default:
	break;
}
			String time = Dateformat.getcurrentdatetime();
			System.out.println("time : " + time);

//	            ======================================RCAS====================================================
			if (castype == dc.rcas) {
				if(isiptv) {
					
				}else {
				result = gs.SendMail(intend_to_disply, intend_id, title, message, sender, time, mail_id, mso_id, pswd);
				System.out.println(" RCAS Succcess" + result);
			}
			}
			// ================================================ENSCURITY=====================================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}
			// ================================================FCAS=====================================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// =====================================ABVCAS=================================================
			else if (castype == dc.abvcas) {
				int abvcount = c.getcascount(castype);
				if (abvcount == 1) {
					mail_id = ((mail_id + 1) % 65535);

					String ppid = c.getmaster(castype).getGroupId();
					result = ac.mail(ppid, expiry_date, intend_to, message, intend_id, sender, title, mail_id);
					System.out.println(" ABVCAS Succcess" + result);
				}
			} // ====================================GOCAS====================================================
			else if (castype == dc.gocas) {
				int gocount = c.getcascount(castype);
				if (gocount == 1) {
					result = gc.COMMAND_MAIL_13(intend_to, Integer.parseInt(intend_id), expiry_date, title, message);
					System.out.println("GOCAS Succcess" + result);
				}
			} // ==================================TELECAST================================================
			else if (castype == dc.telecas) {
				int tele_count = c.getcascount(castype);
				if (tele_count == 1) {
					int res = -1;
					mail_id = ((mail_id + 1) % 65535);
					byte area_code = (byte) Integer.parseInt(intend_id);
					res = tc.SendAreaMail(area_code, message, mail_id, castype);
					System.out.println("TELECAST Succcess" + result);
					if (res == 0) {
						result = "Success";
					} else {
						result = result = ": failed";
					}
				}
			}
			// ===================================================KVCAS=============================================================

			else if (castype == dc.kvcas) {
				result = kv.email(mail_id, intend_to, Integer.parseInt(intend_id), expiry_date, title, message, sender);
			}
			// ===================================================ICAS=============================================================
			else if (castype == dc.icas) {
				int group_id = c.getlcogroupid(Integer.parseInt(intend_id));
				System.out.println(
						"target_level: 4, target: " + group_id + ", display_type: " + display_type + ", title: " + title
								+ ", message: " + message + "intedid:" + intend_to_disply + "intendid:" + intend_to);
				result = ic.BMail(4, String.valueOf(group_id), display_type, title, message);
			}
			if (result.contains("Success")) {
				c.insert_mail_log(intend_id, intend_to_disply, sender, title, message, expiry_date, is_resend, castype,
						mail_id);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API send mail LCO:" + e.getMessage());
		}
		return result;

	}

	public String sendMailMSO(int castype, String intend_id, int intend_to, String expiry_date, String title,
			String message, String sender, boolean is_resend, int mail_id, int display_type, String mso_id,
			String pswd) {
		String result = "";
		try {
			System.out.println("send mail:" + castype + "intend_id:" + intend_id + "expirydate:" + expiry_date);
			System.out.println("title:" + title + "message:" + message + "sender:" + sender);
			System.out.println("isresend:" + is_resend + "mail_id:" + mail_id + "display_type:" + display_type
					+ "msoid:" + mso_id);
String intend_to_disply = "";
			
			switch (intend_to) {
case 1:
	intend_to_disply = "mso";
	break;
case 2:
	if(isiptv) {
		intend_to_disply = "lco";

	}else {
		intend_to_disply = "cardonly";

	}
	break;
case 3:
	if(isiptv) {
		intend_to_disply = "subscriber";

	}else {
		intend_to_disply = "lco";

	}
	break;
default:
	break;
}

			String time = Dateformat.getcurrentdatetime();
			System.out.println("time : " + time);

			// ========================================================RCAS=================================================================
			if (castype == dc.rcas) {
				if(isiptv) {
					
				}else {
				result = gs.SendMail(intend_to_disply, intend_id, title, message, sender, time, mail_id, mso_id, pswd);
			}
			}
			// ========================================================ABVCAS=================================================================
			else if (castype == dc.abvcas) {
				int abvcount = c.getcascount(castype);
				if (abvcount == 1) {
					mail_id = ((mail_id + 1) % 65535);
					String ppid = c.getmaster(castype).getGroupId();
					result = ac.mail(ppid, expiry_date, intend_to, message, intend_id, sender, title, mail_id);
				}
			}
			// ================================================ENSCURITY=====================================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}
			// ================================================FCAS=====================================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// ========================================================GOCAS=================================================================
			else if (castype == dc.gocas) {
				int gocount = c.getcascount(castype);
				if (gocount == 1) {
					result = gc.COMMAND_MAIL_13(intend_to, Integer.parseInt(intend_id), expiry_date, title, message);
				}
			}
			// ========================================================TELECAST=================================================================
			else if (castype == dc.telecas) {
				int a = 127;
				byte area_code = (byte) a;
				mail_id = ((mail_id + 1) % 65535);
				int res = tc.SendAreaMail(area_code, message, (mail_id + 1), castype);
				if (res == 0) {
					result = "Success";
				} else {
					result = "Failed";
				}
			}
			// ========================================================KVCAS=================================================================

			else if (castype == dc.kvcas) {
				result = kv.email(mail_id, intend_to, Integer.parseInt(intend_id), expiry_date, title, message, sender);
			}
			// ========================================================ICAS=================================================================
			else if (castype == dc.icas) {
				int group_id = c.getlcogroupid(Integer.parseInt(intend_id));
				System.out.println("target_level: 2, target: " + group_id + ", display_type: " + display_type
						+ ", title: " + title + ", message: " + message);
				result = ic.BMail(2, "n/a", display_type, title, message);
			}

			if (result.contains("Success")) {
				c.insert_mail_log(intend_id, intend_to_disply, sender, title, message, expiry_date, is_resend, castype,
						mail_id);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API SEND MAIL TO MSO:" + e.getMessage());
		}
		return result;

	}

	public String sendMailToCard(int castype, String intend_id, int intend_to, String expiry_date, String title,
			String message, String sender, boolean is_resend, int mail_id, int display_type, String mso_id,
			String pswd) {
		String result = "";
		try {
			System.out.println("send mail:" + castype);
String intend_to_disply = "";
			
			switch (intend_to) {
case 1:
	intend_to_disply = "mso";
	break;
case 2:
	if(isiptv) {
		intend_to_disply = "lco";

	}else {
		intend_to_disply = "cardonly";

	}
	break;
case 3:
	if(isiptv) {
		intend_to_disply = "subscriber";

	}else {
		intend_to_disply = "lco";

	}
	break;
default:
	break;
}

			String time = Dateformat.getcurrentdatetime();
			System.out.println("time : " + time);
			System.out.println("before : " + mail_id);

//	            ================================RCAS==============================================
			if (castype == dc.rcas) {
				result = "NOT AVAIABLE IN RCAS";
				if(isiptv) {
					result="Success";
				}else {
				result = gs.SendMail(intend_to_disply, intend_id, title, message, sender, time, mail_id, mso_id, pswd);
			}
			}
			// ==================================ABVCAS===========================================
			else if (castype == dc.abvcas) {

				mail_id = ((mail_id + 1) % 65535);

				String ppid = c.getmaster(castype).getGroupId();
				result = ac.mail(ppid, expiry_date, intend_to, message, intend_id, sender, title, mail_id);

			}
			// ================================================ENSCURITY=====================================================
			else if (castype == dc.ensurity) {
				result = "No Operation available for this cas type";
			}
			// ================================================FCAS=====================================================
			else if (castype == dc.fcas) {
				result = "No Operation available for this cas type";
			}
			// =================================GOCAS==============================================
			else if (castype == dc.gocas) {

				result = gc.COMMAND_MAIL_13(intend_to, Integer.parseInt(intend_id), expiry_date, title, message);

			}
			// ==================================TELECAST==============================================
			else if (castype == dc.telecas) {
				int res = -1;
				mail_id = ((mail_id + 1) % 65535);

				intend_to_disply = "cardonly";
				int cardno = Integer.parseInt(intend_id);
				res = tc.SendMailToCard(cardno, message, mail_id, castype);

				if (res == 0) {
					result = "Success";
				} else {
					result = result = ": failed";
				}
			}
			// ==================================KVCAS==============================================

			else if (castype == dc.kvcas) {
				result = kv.email(mail_id, intend_to, Integer.parseInt(intend_id), expiry_date, title, message, sender);
			}
			// ==================================ICAS==============================================
			else if (castype == dc.icas) {
				int user_id = c.getcustomerid(intend_id);
				System.out.println("target_level: 1, target: " + user_id + ", display_type: " + display_type
						+ ", title: " + title + ", message: " + message);
				result = ic.BMail(1, String.valueOf(user_id), display_type, title, message);
			}

			System.out.println("Mail id : " + mail_id + " expiry : " + expiry_date);

			if (result.contains("Success")) {
				c.insert_mail_log(intend_id, intend_to_disply, sender, title, message, expiry_date, is_resend, castype,
						mail_id);
			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception IN RSMS API SEND MAIL TO SMARTCARD:" + e.getMessage());
		}
		return result;

	}

	public String smartcard_allocation_edit(String new_smartcard, String new_boxid, String old_smartcard,
			String old_boxid, String mso_id, String pswd, int id) {
		String result = "";
		int castype = c.getSmartcardAllocationcastype(old_smartcard);
		System.out.println("castype:" + castype);
		try {
			// ====================================RCAS=============================
			if (castype == dc.rcas) {
				System.out.println("caling smartcard edit option");
				result = gs.smartcardAllocationEDIToperator(castype, new_smartcard, new_boxid, old_smartcard, old_boxid,
						mso_id, pswd);
			}
			// ====================================GOCAS OR ABVCAS OR ICAS OR ENSCURITY OR
			// KVCAS OR FCAS=============================
			else if (castype != dc.rcas) {
				result = "Success";
			}
			if (result.contains("Success")) {
				c.edit_smartcard_allocation(new_smartcard, new_boxid, old_smartcard, old_boxid, id);
			}
		} catch (Exception e) {
			System.out.print("Exception in RSMS API smartcard allocation edit:" + e.getMessage());
		}
		return result;
	}

	public String operatorSmartcardAllocation(List<String> smartcardlist, int lcoid, boolean isemi, double total_amount,
			String mso_id, String pswd, String lco_name, boolean isallocated, boolean deallocated) {
		String result = "";
		try {
			smartcardlist = new ArrayList<>(smartcardlist);// for mainting the smartcardlist value
			System.out.println("smartcardlistsize rsmapi:: " + smartcardlist.size());
//System.out.println("rsmsapi:******"+smartcardlist+"lcoid:"+lcoid+"mso_id:"+mso_id+"mso_psw:"+pswd);
			for (String s : smartcardlist) {
				String smartcard = s;
				List<String> svalue = new ArrayList<>();
				svalue.add(smartcard);
				int castype = c.getSmartcardAllocationcastype(smartcard);
				System.out.println("castype:" + castype);
				// =======================================RCAS=======================================
				if (castype == dc.rcas) {
					result = gs.operatorSmartcardAllocation(castype, svalue, lcoid, mso_id, pswd);
				}
				// =======================================ICAS=======================================
				else if (castype == dc.icas) {

					System.out.println("lco_name:" + lco_name);
					String group_id = ic.enableGroup(lco_name);
					if (c.updateoperatorGroupId(group_id, lcoid) > 0) {
						result = "Success";
					}
				}
				// =======================================ABVCAS OR GOCAS OR TELECAST OR KVCAS
				// OR ENSCURITY OR FCAS=======================================
				else if (castype == dc.abvcas || castype == dc.gocas || castype == dc.telecas || castype == dc.kvcas
						|| castype == dc.ensurity || castype == dc.fcas) {
					result = "Success";
				} else {
					result = " Not available This CAS";
				}
				if (result.contains("Success")) {
					c.update_smartcard_allocation_opid(smartcard, lcoid, isemi, total_amount, isallocated, deallocated);
				} else {
					result = "Faild" + result;
				}
			}

		} catch (Exception e) {
			result = "Failed:" + e.getMessage();
			System.out.print("Exception in RSMS API SMARTCARD ALLOCATION:" + e.getMessage());
		}
		c.memoryclear();
		return result;
	}

	public String operatorSmartcardAllocation(List<String> smartcardlist, int lcoid, String mso_id, String pswd,
			boolean isallocated, boolean deallocated, boolean isemi, double totalamount) {
		String result = "";
		try {

			smartcardlist = new ArrayList<>(smartcardlist);
			System.out.println("smartcardlistsize rsmsapi***** " + smartcardlist.size());
			for (String smartcard : smartcardlist) {
				System.out.println("RESULT: " + result);
				int castype = c.getSmartcardAllocationcastype(smartcard);
				// perform RCAS smartcard allocation
				List<String> svalue = new ArrayList<>();
				svalue.add(smartcard);
				if (castype == dc.rcas) {
					result = gs.operatorSmartcardAllocation(castype, svalue, lcoid, mso_id, pswd);
					System.out.println("RESULT: " + result);
//	                    result = "Success";
				}
				// perform ABVCAS smartcard allocation
				else if (castype == dc.abvcas) {
					result = "Success";
				}
				// perform GOCAS smartcard allocation
				else if (castype == dc.gocas) {
					result = "Success";
				}
				// perform TELECAST smartcard allocation
				else if (castype == dc.telecas) {
					result = "Success";
				}
				// perform ICAS smartcard allocation
				else if (castype == dc.icas) {
					String lco_name = c.getoperatorname(lcoid);
					System.out.println("lco_name:" + lco_name);
					String group_id = ic.enableGroup(lco_name);
					if (c.updateoperatorGroupId(group_id, lcoid) > 0) {
						result = "Success";
					}
				}
				// perform ENSCURITY smartcard allocation
				else if (castype == dc.ensurity) {
					result = "Success";
				} else {
					result = "Success";
				}
				// if success put log
				if (result.contains("Success")) {
					c.updatesmartcardoperator(smartcard, lcoid, isallocated, deallocated, isemi, totalamount);
				} else {
					result = "Faild" + result;
				}
			}
			System.out.println("RESULT: " + result);
		} catch (Exception e) {
			result = "Failed:" + e.getMessage();
			System.out.print("Exception in RSMS API SMARTCARD ALLOCATION TO OPERATOR FOR EXCEL FILE:" + e.getMessage());
		}
		c.memoryclear();
		return result;
	}

	public String smartcardallocation(int castype, String smartcard, String boxid, int lcoid, String mso_id,
			String pswd, boolean isallocated, boolean isactive, boolean isdelete) { // dec 7 new
		String result = "";
		try {
			System.out.println("smartcard allocation ====");
			if (castype == dc.rcas) {
				result = gs.smartcardAllocation(castype, smartcard, boxid, lcoid, mso_id, pswd);
			} else if (castype == dc.gocas) {
				result = "Success";
			} else if (castype == dc.abvcas) {
				result = "Success";
			} else if (castype == dc.telecas) {
				result = "Success";
			} else if (castype == dc.kvcas) {
				result = "Success";
			} else if (castype == dc.icas) {
				result = "Success";
			} else if (castype == dc.ensurity) {

				int smartcardlength = smartcard.length();
				System.out.println("smartcard length==:" + smartcardlength);
				if (smartcardlength == 16) {
					String WithoutLastDigit = smartcard.substring(0, smartcard.length() - 1);
					System.out.println("last digit  " + WithoutLastDigit);
					smartcard = WithoutLastDigit.substring(7, WithoutLastDigit.length());
				} else {
					smartcard = smartcard;
				}
				result = "Success";
			} else if (castype == dc.fcas) {
				result = "Success";
			} else {
				result = " Not available This CAS";
			}
			if (result.contains("Success")) {
				c.insert_smartcard_allocation(castype, smartcard, boxid, lcoid, isallocated, isactive, isdelete);
			} else {
				result = "Faild," + result;
			}

		} catch (Exception e) {
			result = "Failed:" + e.getMessage();
			System.out.print("Exception IN RSMS API NEW SMARTCARD ALLOCATION" + e.getMessage());
		}
		c.memoryclear();
		return result;
	}

	public String smartcard_allocation_delete(String smartcard, String boxid, int castype, String mso_id, String pswd) {
		String result = "";
		System.out.println("castype:" + castype);
		try {
			// *****************************************RCAS*****************************************
			if (castype == dc.rcas) {
				System.out.println("caling smartcard edit option");
				result = gs.inventoryRemove(castype, smartcard, boxid, mso_id, pswd);
			}

			// *****************************************OTHER
			// CAS*****************************************
			else if (castype != dc.rcas) {
				result = "Success";
			}
			if (result.contains("Success") || result.contains("Not in Inventory")) {
				if (c.delete_inventory(smartcard, boxid)) {
					result = "Success";
				}
			}
			System.out.println("result:" + result);
		} catch (Exception e) {
			System.out.print("Exception in RSMS API dealloation smartcard delete:" + e.getMessage());
		}
		return result;
	}

	public String smartcard_deallocation(String smartcard, String boxid, int castype, String mso_id, String pswd) {
		String result = "";

		try {
			// *********************************************RCAS********************************************
			if (castype == dc.rcas) {
				result = gs.smartcardDeallocation(castype, smartcard, boxid, 0, mso_id, pswd);
			}
			// ************************************************OTHER
			// CAS*****************************************
			else if (castype != dc.rcas) {
				result = "Success";
			}

			if (result.contains("Success")) {
				c.update_smartcard_deallocation(smartcard, boxid);

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.print("Exception in RSMS API smartcard deallocation:" + e.getMessage());
		}
		return result;
	}

	public String insert_smartcard(String smartcard, String box_id, int opid, int subid, boolean isallocated,
			boolean deallocated, String mso_id, String pswd, SubscriberMst subscriber, String pin, boolean isblock) {

		String result = "";
		int castype = c.getSmartcardAllocationcastype(smartcard);
		String customer_id = "NULL";
		System.out.println("insert smartcard start ----");
		try {
			System.out.println("castye:" + castype);
			result = c.checkSmartAllocation(smartcard, box_id, opid, isallocated, deallocated);
			if (result.contains("Success")) {

				// ****************************************RCAS*******************************************
				if (castype == dc.rcas) {
					System.out.println("rcas start ====");
					result = gs.InsertSmartcard(castype, smartcard, box_id, opid, mso_id, pswd);
				}
				// ****************************************ABVCAS*******************************************
				else if (castype == dc.abvcas) {
					int cardtype = pt.abvastype;

					result = ac.smart_card_adding(smartcard, box_id, subscriber.getCustomername(),
							subscriber.getMobileno(), subscriber.getMobileno(), subscriber.getAddress(),
							subscriber.getInstalladdress(), subscriber.getEmail(), cardtype,
							subscriber.getAddressproof());
					result = "Smartcard Added Successfully";
				}
				// ****************************************GOCAS OR TELECAST OR KVAS
				// *******************************************
				else if (castype == dc.gocas || castype == dc.telecas || castype == dc.kvcas) {
					result = "Smartcard Added Successfully";
				}
				// ****************************************ICAS*******************************************

				else if (castype == dc.icas) {

					int group_id = Integer.valueOf(subscriber.getGroupid());
					if (group_id == 0) {
						result = ic.enableGroup(subscriber.getOperatorname());
						if (Integer.parseInt(result) != 0) {
							if (c.updateoperatorGroupId(result, subscriber.getOperatorid()) > 0) {
								subscriber = subscriber;

							}
						}
					}
					group_id = Integer.valueOf(subscriber.getGroupid());
					if (group_id != 0) {
						result = ic.enableRegion(subscriber.getAreaname(), String.valueOf(subscriber.getPincode()));
						if (result.equalsIgnoreCase("Success")) {

							customer_id = ic.enableUser(String.valueOf(subid), subscriber.getCustomername(),
									subscriber.getCustomernamelast(), smartcard, subscriber.getMobileno(),
									String.valueOf(subscriber.getPincode()), String.valueOf(subscriber.getGroupid()));

							if (customer_id.equalsIgnoreCase("All User enabled failed")) {// migration purpose added
								ic.enableStb(smartcard);
								customer_id = ic.enableUser(String.valueOf(subid), subscriber.getCustomername(),
										subscriber.getCustomernamelast(), smartcard, subscriber.getMobileno(),
										String.valueOf(subscriber.getPincode()),
										String.valueOf(subscriber.getGroupid()));

								if (!customer_id.equalsIgnoreCase("failed") && !customer_id.equalsIgnoreCase("NULL")) {
									result = ic.accountInformation(subscriber.getCustomername(),
											subscriber.getCustomernamelast(), smartcard, subscriber.getMobileno(),
											String.valueOf(subscriber.getPincode()),
											String.valueOf(subscriber.getOperatorid()),
											String.valueOf(subscriber.getGroupid()));
									if (result.equalsIgnoreCase("Success")) {
										result = "Success";
									} else {
										result = "User enabled success!.. AccountInformation not uploaded in cas";
									}
								}

								else {
//									result = "Failed";
									result = customer_id;
								}

							} else {

								if (!customer_id.equalsIgnoreCase("failed") && !customer_id.equalsIgnoreCase("NULL")) {
									result = ic.accountInformation(subscriber.getCustomername(),
											subscriber.getCustomernamelast(), smartcard, subscriber.getMobileno(),
											String.valueOf(subscriber.getPincode()),
											String.valueOf(subscriber.getOperatorid()),
											String.valueOf(subscriber.getGroupid()));
									if (result.equalsIgnoreCase("Success")) {
										result = "Success";
									} else {
										result = "User enabled success!.. AccountInformation not uploaded in cas";
									}
								} else {
//									result = "Failed";
									result = customer_id;
								}

							}

						}

					} else {
						result = "something went wrong please try again";
					}
				}
				// ***************************************************ENSCURITY
				// CAS************************************************

				else if (castype == dc.ensurity) {
					System.out.println("smartcard change ===" + smartcard);
					int smart_card = Integer.parseInt(smartcard);
					if (smartcard.length() == 8) {

						System.out
								.println(smart_card + "," + subscriber.getOperatorid() + "," + subscriber.getStreetid()
										+ "," + subscriber.getAreaid() + "," + subscriber.getOperatorid() + ",1,1,"
										+ box_id + "," + subscriber.getId() + "," + subscriber.getOperatorname());
						ResponceObject responce = ec.sendUpdateCardInformation(smart_card, subscriber.getOperatorid(),
								subscriber.getStreetid(), subscriber.getAreaid(), subscriber.getOperatorid(), 1, 1,
								box_id, subscriber.getId(), subscriber.getOperatorname());

						result = responce.getResponce();
						System.out.println("sendUpdateCardInformation: " + result);
						if (result.equalsIgnoreCase("Success")) {
							System.out
									.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
							responce = ec.pairUnpair(smart_card, 1, box_id, subscriber.getOperatorname());
							result = responce.getResponce();

							System.out.println("pairUnpair: " + result);
						}

					} else {
						result = "Smartcard length should be 8";
						System.out.println("Not available this cas in sms");
					}
				}

				// ***************************************************FCAS*************************************************
				else if (castype == dc.fcas) {
					System.out.println("fcas is ===");
					castype = dc.rcas;
					result = "Success";
				}
			} else {

				result = result;
			}
			System.out.println("result******:" + result);
			if (result.contains("Success")) {
				c.insert_subscriber_accounts(smartcard, box_id, subid, castype, customer_id, pin, isblock);
				c.update_smartcard_allocation(smartcard, subid, opid);
			}
		} catch (Exception e) {
			result += e.getMessage();
			System.out.print("Exception in RSMS API INSERT SMARTCARD TO SUBSCRIBER:" + e.getMessage());
		}

		return result;

	}

	public String updatesmartcard_defective(String smartcard, String boxid, String remarks, String ppid, String mso_id,
			String pswd, boolean isdefective, boolean isallocated, boolean deallocated, int opid) {
		String result = "";
		int castype = c.getSmartcardAllocationcastype(smartcard);
		try {
//********************************************RCAS*************************************************************
			if (castype == dc.rcas) {
				if(isiptv) {
					result=rdrmapi.defective(smartcard,opid);
				}else {
				System.out.println("calling cas defectirve:" + smartcard);
				result = gs.smartcarddefective(castype, smartcard, boxid, remarks, mso_id, pswd);
				System.out.println("rcas result:" + result);
				}
			}
			// ********************************************ABVCAS*************************************************************
			else if (castype == dc.abvcas) {// for acn client
				String startdate = Dateformat.getcurrentdatetime();

				System.out.println("startdate: " + startdate + " ppid: " + ppid);

				result = ac.smart_card_binding(smartcard, boxid, ppid);
				System.out.println("BINDING RESPONSE: " + result);
				if (result.contains("paused")) {
					result = ac.smart_card_resuming(smartcard);
					System.out.println("RESUMING RESPONSE: " + result);
					result = ac.smart_card_binding(smartcard, boxid, ppid);
					System.out.println("BINDING RESPONSE: " + result);
				}

			}
			// ********************************************FCAS*************************************************************
			else if (castype == dc.fcas) {
				System.out.println("fcas cas call----------");
				result = "Success";
			} else if (castype == dc.icas) {

				result = "Success";
			}

			// ********************************************OTHER REMAINING
			// CAS*************************************************************
			else if (castype != dc.rcas) {

				result = " Not available This CAS";
			}

			if (result.contains("Success")) {

				c.update_defective_smartcard_allocation(smartcard, boxid, remarks, isdefective, isallocated,
						deallocated, opid);

			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.print("Exception in RSMS API UPDATE SMARTCARD ALLOCATION:" + e.getMessage());
		}
		return result;
	}

	public String replace_defective_smartcard(String new_smartcard, String newboxid, String old_smartcard,
			String old_box_id, int opid, boolean isallocated, boolean deallocated, String mso_id, String pswd,
			SubscriberMst subscriber, String pin, boolean isblock, boolean isactive, boolean isrecurring) {
		String result = "";
		int castype = c.getSmartcardAllocationcastype(old_smartcard);
		try {

			int package_id = c.getexistingpackage_id(old_smartcard);

			String intend_to = "cardonly";
			if (castype == dc.rcas) {
				int sub_id = c.getSubId_By_Smartcard(old_smartcard);
				result = insert_smartcard(new_smartcard, newboxid, opid, sub_id, isallocated, deallocated, mso_id, pswd,
						subscriber, pin, isblock);
				List<PackageMasterDTO> list = c.getACTIVEpackageinfo(old_smartcard, castype);

				System.out.println("dummy------" + result);
				System.out.println();
				if (result.contains("Success")) {
					System.out.println("smartcar insrt inside Success");
					System.out.println("getACTIVEpackageinfo  suscess --inside--------");
					for (PackageMasterDTO sp : list) {
						System.out.println("sp.type:" + sp.getType() + " sp.packageid:" + sp.getPackageid()
								+ "sp.expiry_date:" + sp.getExpirydate());
						if (sp.getType() == 1) {
							int lco_id = c.getoperatorid(old_smartcard);

							int is_log = 1;
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);

							String exp_date = c.getExpiryDatePackage(old_smartcard, package_id);

							castype = smartcardallocationRepository.getCastype(new_smartcard);
//	                            Thread.sleep(1000);
							if (result.contains("Success")) {
								System.out.println("packageAdd before---------");

								if (castype != 8) {
									result = gs.packageAdd(castype, new_smartcard, intend_to, cas_product_id, exp_date,
											mso_id, pswd);
								} else {
									result = "Success";
								}
								System.out.println("packageAdd after  ^^^^^^^^^^^^^^^^");
							}
							if (result.contains("Success")) {
								System.out.println("package_active=--------------");
								c.update_subscriber_accounts_activation(new_smartcard);
//								c.insert_smartcard_package(new_smartcard, sp.getPackageid(), exp_date, castype,
//										sp.isIsrecurring(), isactive);

								c.insertsmartcardpackage(new_smartcard, sp.getPackageid(), exp_date, castype,
										sp.isIsrecurring());
								System.out.println("222222222222222222");
								if (castype != 8) {
									c.activation_log(new_smartcard, intend_to, sp.getPackageid(), castype, sub_id,
											sp.getProductname());
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
									c.subscriber_package_history_log(new_smartcard, sp.getPackageid(), exp_date,
											castype, sub_id);
									c.insert_package_log(package_id, exp_date, new_smartcard, castype, sub_id,
											sp.getProductname());
								}
							}
						} else if (sp.getType() == 2) {
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							castype = smartcardallocationRepository.getCastype(new_smartcard);

							if (castype != 8) {
								result = gs.addonpackageAdd(castype, new_smartcard, intend_to, cas_product_id,
										sp.getExpirydate(), mso_id, pswd);
							} else {
								result = "Success";
							}
							if (result.contains("Success")) {

								if (castype != 8) {
									c.subscriber_addonpackage_history_log(new_smartcard, sp.getPackageid(),
											sp.getExpirydate(), castype, sub_id);
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
									c.insert_addonpackage_log(new_smartcard, sp.getPackageid(), sp.getExpirydate(),
											castype, sub_id, sp.getProductname());
								}
								c.insert_addonpackage_mst(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getReferenceid(), sp.isIsrecurring());
							}

						} else if (sp.getType() == 3) {
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							List<Integer> productid_list = new ArrayList<>();
							productid_list.add(cas_product_id);

							castype = smartcardallocationRepository.getCastype(new_smartcard);
							if (castype != 8) {
								result = gs.Alacarte(castype, new_smartcard, intend_to, productid_list,
										sp.getExpirydate(), mso_id, pswd);
							} else {
								result = "Success";
							}
							c.alacarteInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
									sp.isIsrecurring());
							if (castype != 8) {
								c.alacartelogInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
//							c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.alcarteHistory(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
							}
						}
					}
//new
					castype = c.getSmartcardAllocationcastype(old_smartcard);
					String expiry_date = Dateformat.getcurrentdates();
					int pre_packid = c.getpreActivepackageId(old_smartcard);
					int cas_product_id = c.getcasproductid(pre_packid, castype);
					if (result.contains("Success")) {
						result = gs.packageRemove(castype, old_smartcard, intend_to, cas_product_id, expiry_date,
								mso_id, pswd, 1);
					}
					if (result.contains("Success")) {
						// package remove log
						// smartcard recharge and recharge log
						String remarks = "Defective smartcard:" + old_smartcard + " :Replaced to new smartcard:"
								+ new_smartcard;
						smartRechargeRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						rechargelogRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);

						if (pre_packid > 0) {
							c.subscriber_package_history_log(old_smartcard, pre_packid, expiry_date, castype, sub_id);
//							c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
							c.update_smartcard_package(old_smartcard, pre_packid, expiry_date, false);
							c.update_package_log(pre_packid, expiry_date, old_smartcard);
						}
						// addonremove log
						List<Integer> list_count = c.getexistingActiveaddonpackage_idlist(old_smartcard);
						if (list_count.size() > 0) {
							for (int i = 0; i < list_count.size(); i++) {

								package_id = list_count.get(i);
								c.subscriber_addonpackage_history_log(old_smartcard, package_id, expiry_date, castype,
										sub_id);
//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.update_addonpackage_mst(old_smartcard, package_id, expiry_date, false);
								c.update_addon_package_log(package_id, expiry_date, old_smartcard);
							}
						}
						// alacarte remove log
						List<Integer> alacartelist_productid = c.getalacarte_channellist(old_smartcard); // it return
																											// channel
																											// id for
																											// log
						if (alacartelist_productid.size() > 0) {
							for (int i = 0; i < alacartelist_productid.size(); i++) {
								int channelid = alacartelist_productid.get(i);
								c.alacarteUpdate(old_smartcard, channelid, expiry_date, false);

								c.alacartelogUpdate(old_smartcard, channelid, expiry_date);

//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.alcarteHistory(old_smartcard, channelid, expiry_date, castype);

							}
						}
						/// deactivation log
						int pacid = c.getexistingpackage_id(old_smartcard);
						c.dectivation_log(intend_to, old_smartcard, pacid, castype, sub_id);
						c.DeleteSmartcardInSubscriberAccounts(old_smartcard); // delete record from subscriber accounts

					}
					System.out.println("smsserver casll api :" + result);
					castype = c.getSmartcardAllocationcastype(new_smartcard);
					if (castype != 8) {
						result = gs.replaceDefectiveCard(castype, new_smartcard, newboxid, old_smartcard, old_box_id,
								opid, mso_id, pswd);

					} else {
						result = "Success";
					}
					if (result.contains("Success")) {
						if (c.update_replacedefective_smartcard_allocation(old_smartcard, old_box_id)) {
							result = "Success";
						}
					}

				}

				// **************************************************ABVCAS********************************************************
			} else if (castype == dc.abvcas) {
				System.out.println("abvcas call------------------------");
				int sub_id = c.getSubId_By_Smartcard(old_smartcard);
				result = insert_smartcard(new_smartcard, newboxid, opid, sub_id, isallocated, deallocated, mso_id, pswd,
						subscriber, pin, isblock);
				List<PackageMasterDTO> list = c.getACTIVEpackageinfo(old_smartcard, castype);
				if (result.contains("Success")) {
					System.out.println("getACTIVEpackageinfo  suscess --inside--------");
					for (PackageMasterDTO sp : list) {
						System.out.println("sp.type:" + sp.getPtype() + " sp.packageid:" + sp.getPackageid()
								+ "sp.expiry_date:" + sp.getExpirydate());
						if (sp.getType() == 1) {
							int lco_id = c.getoperatorid(old_smartcard);
							int is_log = 1;
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							String exp_date = c.getExpiryDatePackage(old_smartcard, package_id);
//	                            result = gs.activation(new_smartcard, intend_to,  is_log,  mso_id, pswd);
							Thread.sleep(1000);
							List<Integer> productid_list = new ArrayList<>();
							productid_list.add(cas_product_id);

							String ppid = "180501";// for default value program provider id for saitv
							String startdate = c.getcurrentdatetime();
							;
							result = ac.EntitleUpdation5_5(ppid, new_smartcard, startdate, exp_date, exp_date,
									productid_list);
							System.out.println("ABVcas Addonpackage add result:" + result);

							if (result.contains("Success")) {
								System.out.println("package_active=--------------");
								c.update_subscriber_accounts_activation(new_smartcard);
								System.out.println("1111111111");
//								c.insert_smartcard_package(new_smartcard, sp.getPackageid(), exp_date, castype,
//										sp.isIsrecurring(), isactive);
								c.insertsmartcardpackage(new_smartcard, sp.getPackageid(), exp_date, castype,
										sp.isIsrecurring());

								System.out.println("222222222222222222");
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.subscriber_package_history_log(new_smartcard, sp.getPackageid(), exp_date, castype,
										sub_id);
								c.insert_package_log(package_id, exp_date, new_smartcard, castype, sub_id,
										sp.getProductname());
							}

						} else if (sp.getType() == 2) {
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							List<Integer> productid_list = new ArrayList<>();
							productid_list.add(cas_product_id);
							String ppid = "180501";// for default value program provider id for saitv
							List<SmartcardPackage> addon_mst = new ArrayList<>();
							String startdate = c.getcurrentdatetime();
							if (c.isaddonpackageused(new_smartcard, sp.getPackageid())) {
								addon_mst = c.getallactiveAddonpackdetails(new_smartcard, sp.getPackageid(), castype);
								for (SmartcardPackage addon : addon_mst) {
									cas_product_id = c.getcasproductid(addon.getPackageid(), castype);
									result = ac.EntitleCancel(ppid, new_smartcard, addon.getUpdateddate(),
											addon.getExpirydate(), cas_product_id);
								}
							}
							result = ac.EntitleUpdation5_5(ppid, new_smartcard, startdate, sp.getExpirydate(),
									sp.getExpirydate(), productid_list);
							System.out.println("ABVcas Addonpackage add result:" + result);
							if (result.contains("Success")) {
								c.subscriber_addonpackage_history_log(new_smartcard, sp.getPackageid(),
										sp.getExpirydate(), castype, sub_id);
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.insert_addonpackage_log(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getProductname());
								c.insert_addonpackage_mst(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getReferenceid(), sp.isIsrecurring());
							}
						} else if (sp.getType() == 3) {
							String ppid = "180501";

							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							List<Integer> channelid_list = new ArrayList<>();
							channelid_list.add(cas_product_id);
							List<Integer> productid_list = c.getcasproductlist(channelid_list, castype); /// select
																											/// channel
																											/// , cas
																											/// productid
																											/// from
																											/// package_master
							String al = "";
							if (productid_list.size() > 0) {
								for (int i = 0; i < productid_list.size(); i++) {
									al += productid_list.get(i) + ",";

								}
							} else {
								al = "0";
							}

							// for default value program provider id for saitv
							String[] chans = {};
							if (al != null) {
								chans = al.split(",");
							}
							List<Integer> chanid = new ArrayList<Integer>();
							for (String s : chans) {

								chanid.add(Integer.valueOf(s));
							}

							for (int i = 0; i < channelid_list.size(); i++) {
								int channel_id = channelid_list.get(i);
								if (c.alacarteUsed(new_smartcard, channel_id)) {
									System.out.println("used alacarte:" + channel_id);
									List<SmartcardPackage> alacarte_rm_list = new ArrayList<SmartcardPackage>();
									alacarte_rm_list = c.getallactiveAlacartepackdetails(new_smartcard, channel_id,
											castype);
									for (SmartcardPackage ala_rm : alacarte_rm_list) {
										System.out.println("cancel:" + new_smartcard + "updated_date:"
												+ ala_rm.getUpdateddate() + "   expirydate:" + ala_rm.getExpirydate()
												+ " cas_prodcid:" + ala_rm.getPackageid());
										result = ac.EntitleCancel(ppid, new_smartcard, ala_rm.getUpdateddate(),
												ala_rm.getExpirydate(), ala_rm.getPackageid());
									}
								}
							}

							String startdate = c.getcurrentdatetime();
							;
							result = ac.EntitleUpdation5_5(ppid, new_smartcard, startdate, sp.getExpirydate(),
									sp.getExpirydate(), chanid);
							System.out.println("ABVcas package add result:" + result);

							c.alacarteInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
									sp.isIsrecurring());
							c.alacartelogInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
//							c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
							c.alcarteHistory(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);

						}
					}

					String expiry_date = Dateformat.getcurrentdates();
					int pre_packid = c.getpreActivepackageId(old_smartcard);
					int cas_product_id = c.getcasproductid(pre_packid, castype);

					if (result.contains("Success")) {
						String ppid = "180501";
						List<SmartcardPackage> pack_remove = new ArrayList<SmartcardPackage>();
						pack_remove = c.getallactiveBasepackdetailsforabv(old_smartcard, castype);
						System.out.println("Entitle cancel of ABV cas:" + old_smartcard);
						for (SmartcardPackage pack : pack_remove) {
							System.out.println("pacakge cancel:" + old_smartcard + "updated_date:"
									+ pack.getUpdateddate() + "   expirydate:" + pack.getExpirydate() + " cas_prodcid:"
									+ pack.getCasproductid());
							result = ac.EntitleCancel(ppid, old_smartcard, pack.getUpdateddate(), pack.getExpirydate(),
									pack.getCasproductid());
						}
						System.out.println("package remove abv:" + result);
					}
					if (result.contains("Success")) {
						//// package remove log
						// smartcard recharge and recharge log
						String remarks = "Defective smartcard:" + old_smartcard + " :Replaced to new smartcard:"
								+ new_smartcard;
						smartRechargeRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						rechargelogRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						if (pre_packid > 0) {
							c.subscriber_package_history_log(old_smartcard, pre_packid, expiry_date, castype, sub_id);
//							c.channel_service_log(old_smartcard, intend_to, castype, sub_id);

							c.update_smartcard_package(old_smartcard, pre_packid, expiry_date, false);
							c.update_package_log(pre_packid, expiry_date, old_smartcard);
						}
						// addonremove log
						List<Integer> list_count = c.getexistingActiveaddonpackage_idlist(old_smartcard);
						if (list_count.size() > 0) {
							for (int i = 0; i < list_count.size(); i++) {

								package_id = list_count.get(i);
								c.subscriber_addonpackage_history_log(old_smartcard, package_id, expiry_date, castype,
										sub_id);
//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.update_addonpackage_mst(old_smartcard, package_id, expiry_date, false);
								c.update_addon_package_log(package_id, expiry_date, old_smartcard);
							}
						}
						// alacarte remove log
						List<Integer> alacartelist_productid = c.getalacarte_channellist(old_smartcard); // it return
																											// channel
																											// id for
																											// log
						if (alacartelist_productid.size() > 0) {
							for (int i = 0; i < alacartelist_productid.size(); i++) {
								int channelid = alacartelist_productid.get(i);
								c.alacarteUpdate(old_smartcard, channelid, expiry_date, false);

								c.alacartelogUpdate(old_smartcard, channelid, expiry_date);

//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.alcarteHistory(old_smartcard, channelid, expiry_date, castype);

							}
						}
						/// deactivation log
						int pacid = c.getexistingpackage_id(old_smartcard);
						c.dectivation_log(intend_to, old_smartcard, pacid, castype, sub_id);
						c.DeleteSmartcardInSubscriberAccounts(old_smartcard); // delete record from subscriberaccoutns

					}

					System.out.println("last method call-----------");
					if (c.update_replacedefective_smartcard_allocation(old_smartcard, old_box_id)) {
						result = "Success";

					}
				}
				// **************************************************FCAS********************************************************
			} else if (castype == dc.fcas) {
//				castype=1;
				int sub_id = c.getSubId_By_Smartcard(old_smartcard);
				result = insert_smartcard(new_smartcard, newboxid, opid, sub_id, isallocated, deallocated, mso_id, pswd,
						subscriber, pin, isblock);
				List<PackageMasterDTO> list = c.getACTIVEpackageinfo(old_smartcard, 1);
				System.out.println("dummy------");
				if (result.contains("Success")) {
					System.out.println("smartcar insrt inside Success");
					System.out.println("getACTIVEpackageinfo  suscess --inside--------");
					for (PackageMasterDTO sp : list) {
						System.out.println("sp.type:" + sp.getPtype() + " sp.packageid:" + sp.getPackageid()
								+ "sp.expiry_date:" + sp.getExpirydate());
						if (sp.getType() == 1) {
							int lco_id = c.getoperatorid(old_smartcard);
							int is_log = 1;
							int cas_product_id = c.getcasproductid(sp.getPackageid(), 1);
							String exp_date = c.getExpiryDatePackage(old_smartcard, package_id);

							Thread.sleep(1000);
							if (result.contains("Success")) {
								System.out.println("packageAdd before---------");
								result = "Success";

								System.out.println("packageAdd after  ^^^^^^^^^^^^^^^^");
							}
							if (result.contains("Success")) {
								System.out.println("package_active=--------------");

								castype = smartcardallocationRepository.getCastype(new_smartcard);
								c.update_subscriber_accounts_activation(new_smartcard);
								System.out.println("1111111111");
//								c.insert_smartcard_package(new_smartcard, sp.getPackageid(), exp_date, castype,
//										isrecurring, isactive);
								c.insertsmartcardpackage(new_smartcard, sp.getPackageid(), exp_date, castype,
										sp.isIsrecurring());

								System.out.println("222222222222222222");
								if (castype != 8) {
									c.activation_log(new_smartcard, intend_to, 1, sp.getPackageid(), castype,
											"Replace defective");
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
									c.subscriber_package_history_log(new_smartcard, sp.getPackageid(), exp_date,
											castype, sub_id);
									c.insert_package_log(package_id, exp_date, new_smartcard, castype, sub_id,
											sp.getProductname());
								}
							}
						} else if (sp.getType() == 2) {

							int cas_product_id = c.getcasproductid(sp.getPackageid(), 1);
							result = "Success";

							if (result.contains("Success")) {

								castype = smartcardallocationRepository.getCastype(new_smartcard);
								if (castype != 8) {
									c.subscriber_addonpackage_history_log(new_smartcard, sp.getPackageid(),
											sp.getExpirydate(), castype, sub_id);
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
									c.insert_addonpackage_log(new_smartcard, sp.getPackageid(), sp.getExpirydate(),
											castype, sub_id, sp.getProductname());
								}
								c.insert_addonpackage_mst(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getReferenceid(), sp.isIsrecurring());
							}

						} else if (sp.getType() == 3) {

							int cas_product_id = c.getcasproductid(sp.getPackageid(), 1);
							List<Integer> productid_list = new ArrayList<>();
							productid_list.add(cas_product_id);
							result = "Success";
							castype = smartcardallocationRepository.getCastype(new_smartcard);
							c.alacarteInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
									sp.isIsrecurring());
							if (castype != 8) {
								c.alacartelogInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
//							c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.alcarteHistory(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
							}
						}
					}
					castype = c.getSmartcardAllocationcastype(old_smartcard);
					String expiry_date = Dateformat.getcurrentdates();
					int pre_packid = c.getpreActivepackageId(old_smartcard);
					int cas_product_id = c.getcasproductid(pre_packid, 1);
					if (result.contains("Success")) {
						result = "Success";

					}
					if (result.contains("Success")) {

						// smartcard recharge and recharge log
						String remarks = "Defective smartcard:" + old_smartcard + " :Replaced to new smartcard:"
								+ new_smartcard;
						smartRechargeRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						rechargelogRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);

						if (pre_packid > 0) {
//							c.subscriber_package_history_log(old_smartcard, pre_packid, expiry_date, castype, sub_id);
//							c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
							c.update_smartcard_package(old_smartcard, pre_packid, expiry_date, false);
//							c.update_package_log(pre_packid, expiry_date, old_smartcard);
						}
						// addonremove log
						List<Integer> list_count = c.getexistingActiveaddonpackage_idlist(old_smartcard);
						if (list_count.size() > 0) {
							for (int i = 0; i < list_count.size(); i++) {

								package_id = list_count.get(i);
//								c.subscriber_addonpackage_history_log(old_smartcard, package_id, expiry_date, castype,
//										sub_id);
//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.update_addonpackage_mst(old_smartcard, package_id, expiry_date, false);
//								c.update_addon_package_log(package_id, expiry_date, old_smartcard);
							}
						}
						// alacarte remove log
						List<Integer> alacartelist_productid = c.getalacarte_channellist(old_smartcard); // it return
																											// channel
																											// id for
																											// log
						if (alacartelist_productid.size() > 0) {
							for (int i = 0; i < alacartelist_productid.size(); i++) {
								int channelid = alacartelist_productid.get(i);
								c.alacarteUpdate(old_smartcard, channelid, expiry_date, false);

//								c.alacartelogUpdate(old_smartcard, channelid, expiry_date);

//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
//								c.alcarteHistory(old_smartcard, channelid, expiry_date, castype);

							}
						}
						/// deactivation log
						int pacid = c.getexistingpackage_id(old_smartcard);
						c.dectivation_log(intend_to, old_smartcard, pacid, castype, sub_id);
						c.DeleteSmartcardInSubscriberAccounts(old_smartcard); // delete record from subscriberaccoutns

						castype = c.getSmartcardAllocationcastype(new_smartcard);
						if (castype != 8) {

							result = gs.replaceDefectiveCard(castype, new_smartcard, newboxid, old_smartcard,
									old_box_id, opid, mso_id, pswd);

						} else {
							result = "Success";
						}

					}
					System.out.println("smsserver faascasll api :" + result);

					if (result.equalsIgnoreCase("Success")) {
						if (c.update_replacedefective_smartcard_allocation(old_smartcard, old_box_id)) {
							result = "Success";
						}
					}
				}
			}
			// **************************************************ICAS********************************************************

			else if (castype == dc.icas) {

				int sub_id = c.getSubId_By_Smartcard(old_smartcard);
				result = insert_smartcard(new_smartcard, newboxid, opid, sub_id, isallocated, deallocated, mso_id, pswd,
						subscriber, pin, isblock);

				List<PackageMasterDTO> list = c.getACTIVEpackageinfo(old_smartcard, castype);
				if (result.contains("Success")) {

					for (PackageMasterDTO sp : list) {
						System.out.println("sp.type:" + sp.getPtype() + " sp.packageid:" + sp.getPackageid()
								+ "sp.expiry_date:" + sp.getExpirydate());
						if (sp.getType() == 1) {
							int lco_id = c.getoperatorid(old_smartcard);
							String transaction_id = "";
							int is_log = 1;
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);
							String exp_date = c.getExpiryDatePackage(old_smartcard, package_id);
							System.out.println("casproductid:" + cas_product_id);
							String enableSTBActivation = ic.enableSTBActivation(new_smartcard, newboxid);

							if (enableSTBActivation.equalsIgnoreCase("Success")) {

								String cus_id = subaccountsRepository.findBySmartcard(new_smartcard).getCustomerid();
								transaction_id = ic.enablePackageSubscription(cus_id, String.valueOf(cas_product_id),
										sp.getExpirydate());
								if (!transaction_id.equalsIgnoreCase("Failed")) {
									result = "Success";
								} else {
									result = transaction_id;
									transaction_id = "0";
//									result = "Failed";
								}
							}

							System.out.println("icas package add result:" + result);

							if (result.contains("Success")) {
								System.out.println("package_active=--------------");
								c.update_subscriber_accounts_activation(new_smartcard);
								System.out.println("1111111111");

								c.insertsmartcardpackage(new_smartcard, sp.getPackageid(), exp_date, castype,
										sp.isIsrecurring());
								System.out.println("222222222222222222");
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.subscriber_package_history_log(new_smartcard, sp.getPackageid(), exp_date, castype,
										sub_id);
								c.insert_package_log(sp.getPackageid(), exp_date, new_smartcard, castype, sub_id,
										sp.getProductname());
							}

						} else if (sp.getType() == 2) {
							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);

							String cus_id = subaccountsRepository.findBySmartcard(new_smartcard).getCustomerid();
							String transaction_id = "0";

							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(cas_product_id), sp.getExpirydate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}

							if (result.contains("Success")) {
								result = ic.enableProductSubscription(String.valueOf(cus_id),
										String.valueOf(cas_product_id), sp.getExpirydate());
							}

							System.out.println("icas Addonpackage add result:" + result);
							if (result.contains("Success")) {
								c.subscriber_addonpackage_history_log(new_smartcard, sp.getPackageid(),
										sp.getExpirydate(), castype, sub_id);
//								c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
								c.insert_addonpackage_log(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getProductname());
								c.insert_addonpackage_mst(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
										sub_id, sp.getReferenceid(), sp.isIsrecurring());
							}
						} else if (sp.getType() == 3) {

							int cas_product_id = c.getcasproductid(sp.getPackageid(), castype);

							String cus_id = subaccountsRepository.findBySmartcard(new_smartcard).getCustomerid();
							String transaction_id = "0";
							transaction_id = ic.enablePackageSubscription(String.valueOf(cus_id),
									String.valueOf(cas_product_id), sp.getExpirydate());
							if (!transaction_id.equalsIgnoreCase("Failed")) {
								result = "Success";
							} else {
								result = transaction_id;
								transaction_id = "0";
//								result = "Failed";
							}

							if (result.contains("Success")) {
								result = ic.enableProductSubscription(cus_id, String.valueOf(cas_product_id),
										sp.getExpirydate());
							}

							System.out.println("icas alacarte add result:" + result);

							c.alacarteInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype,
									sp.isIsrecurring());
							c.alacartelogInsert(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);
//							c.channel_service_log(new_smartcard, intend_to, castype, sub_id);
							c.alcarteHistory(new_smartcard, sp.getPackageid(), sp.getExpirydate(), castype);

						}
					}

					String expiry_date = Dateformat.getcurrentdates();
					int pre_packid = c.getpreActivepackageId(old_smartcard);
//								int cas_product_id = c.getcasproductid(pre_packid, castype);

					if (result.contains("Success")) {
						List<SmartcardPackage> pack_remove = new ArrayList<SmartcardPackage>();
						pack_remove = c.getallactiveBasepackdetailsforabv(old_smartcard, castype);
						System.out.println("Entitle cancel of ABV cas:" + old_smartcard + "pack_remove:" + pack_remove);
						if (!pack_remove.isEmpty()) {
							for (SmartcardPackage pack : pack_remove) {
								System.out.println("pacakge cancel:" + old_smartcard + "updated_date:"
										+ pack.getUpdateddate() + "   expirydate:" + pack.getExpirydate()
										+ " cas_prodcid:" + pack.getCasproductid());
//										String customer_id = subaccountsRepository.getcustomeridBySmartcard(old_smartcard);

								int commandId = (pack.getType() == pt.basetype || pack.getType() == pt.addontype)
										? pt.commandid6
										: pt.commandid10;

								result = ic.Disable(is.targetlevel, pack.getCasproductid(), old_smartcard, commandId);

							}
						}
						System.out.println("package remove abv:" + result);
					}
					if (result.contains("Success")) {
						//// package remove log
						// smartcard recharge and recharge log
						String remarks = "Defective smartcard:" + old_smartcard + " :Replaced to new smartcard:"
								+ new_smartcard;
						smartRechargeRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						rechargelogRepository.updateDefectiveStatus(new_smartcard, old_smartcard, remarks);
						if (pre_packid > 0) {
							c.subscriber_package_history_log(old_smartcard, pre_packid, expiry_date, castype, sub_id);
//							c.channel_service_log(old_smartcard, intend_to, castype, sub_id);

							c.update_smartcard_package(old_smartcard, pre_packid, expiry_date, false);
							c.update_package_log(pre_packid, expiry_date, old_smartcard);
						}
						// addonremove log
						List<Integer> list_count = c.getexistingActiveaddonpackage_idlist(old_smartcard);
						if (list_count.size() > 0) {
							for (int i = 0; i < list_count.size(); i++) {

								package_id = list_count.get(i);
								c.subscriber_addonpackage_history_log(old_smartcard, package_id, expiry_date, castype,
										sub_id);
//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.update_addonpackage_mst(old_smartcard, package_id, expiry_date, false);
								c.update_addon_package_log(package_id, expiry_date, old_smartcard);
							}
						}
						// alacarte remove log
						List<Integer> alacartelist_productid = c.getalacarte_channellist(old_smartcard); // it return
																											// channel
																											// id for
																											// log
						if (alacartelist_productid.size() > 0) {
							for (int i = 0; i < alacartelist_productid.size(); i++) {
								int channelid = alacartelist_productid.get(i);
								c.alacarteUpdate(old_smartcard, channelid, expiry_date, false);

								c.alacartelogUpdate(old_smartcard, channelid, expiry_date);

//								c.channel_service_log(old_smartcard, intend_to, castype, sub_id);
								c.alcarteHistory(old_smartcard, channelid, expiry_date, castype);

							}
						}
						/// deactivation log
						int pacid = c.getexistingpackage_id(old_smartcard);
						c.dectivation_log(intend_to, old_smartcard, pacid, castype, sub_id);
						c.DeleteSmartcardInSubscriberAccounts(old_smartcard); // delete record from subscriberaccoutns

					}

					System.out.println("last method call-----------");
					if (c.update_replacedefective_smartcard_allocation(old_smartcard, old_box_id)) {
						result = "Success";

					}

				}

			}

		} catch (Exception e) {
			result += e.getMessage();
			System.out.print("Exception in RSMS API REPLACE DEFECTIVE SMARTCARD:" + e.getMessage());
		}
		System.out.println("smartcard replace :" + result);
		return result;
	}

	public String operatorSmartcardAllocationViasub(String smartcard, String boxid, int lcoid, String mso_id,
			String pswd, boolean isallocated, boolean deallocated) {
		String result = "";
		try {

			int castype = c.getSmartcardAllocationcastype(smartcard);
			if (castype == dc.rcas) {
				result = gs.operatorSmartcardAllocationtoImport(castype, smartcard, lcoid, mso_id, pswd);
			} else if (castype == dc.icas) {
				String lco_name = c.getoperatorname(lcoid);
				System.out.println("lco_name:" + lco_name + ":");
				String group_id = ic.enableGroup(lco_name);
				if (c.updateoperatorGroupId(group_id, lcoid) > 0) {
					result = "Success";
				}
			} else if (castype == dc.abvcas || castype == dc.gocas || castype == dc.telecas || castype == dc.kvcas
					|| castype == dc.ensurity || castype == dc.fcas) {
				result = "Success";
			} else {
				result = " Not available This CAS";
			}
			if (result.contains("Success")) {
				c.updatesmartcardoperator(smartcard, lcoid, isallocated, deallocated, is.false_isactive,
						is.initial_double_value);
			} else {
				result = "Faild" + result;
			}

		} catch (Exception e) {
			result = e.getMessage();
			System.out.print("Exception in rsms api operator smartcard allocation" + e.getMessage());
		}

		return result;
	}

	public String changeLco(String smartcard, int area_id, int street_id, String intend_to, int new_opid, int old_op_id,
			int new_sub_id, int old_sub_id, int useragent, String mso_id, String pswd, SubscriberInfo subinfo,
			boolean type, String createdby) throws Exception {
		String result = "";
		try {
			System.out.println("CHANGE LCO : cas: oldusbid" + old_sub_id + "newsubid:" + new_sub_id+"type:"+type);

			if (smartcard == null || smartcard.equals("null")) {
				result = "Success";// while transfer card one of the card is unpair so put defualt to result
									// success
			}

			else {

				int checksmartcard = smartcardpackageRepository.checkSmartcardCount(smartcard);

				int castype = smartcardallocationRepository.getBySmartcard(smartcard).getCastype();

				int count = smartcardallocationRepository.checkCountBySmartcard(smartcard);

				System.out.println("CHANGE LCO : castye:" + castype + "checksmartcard:" + checksmartcard);
				if (count == 0) {
					if (castype == dc.rcas) {
						
						if(isiptv) {
							result=rdrmapi.ChangeLco(smartcard,new_opid);
						}else {
							result = gs.changeLCO(castype, smartcard, new_opid, mso_id, pswd);

						}
						System.out.println("CHANGE LCO : cas response:" + result);

					} else if (castype == dc.fcas) {
						result = "Success";
					} else if (castype == dc.gocas) {
						result = "Success";
					} else if (castype == dc.abvcas) {
						result = "Success";
					} else if (castype == dc.telecas) {
						result = "Success";
					} else if (castype == dc.kvcas) {
						result = "Success";
					} else if (castype == dc.icas) {

						SubscriberMst object = subscribermstRepository
								.getSubscriberDetailsforInsertSmartcard(new_sub_id);

						int group_id = Integer.parseInt(object.getGroupid());
						if (group_id == 0) {
							result = ic.enableGroup(object.getOperatorname());
							if (Integer.parseInt(result) != 0) {
								if (operatorRepository.updategroupid(result, object.getOperatorid()) > 0) {
									object = subscribermstRepository.getSubscriberDetailsforInsertSmartcard(new_sub_id);
								}

							}
						}
						group_id = Integer.parseInt(object.getGroupid());
						if (group_id != 0) {

							result = ic.enableRegion(object.getAreaname(), String.valueOf(object.getPincode()));

						} else {
							result = "something went wrong please try again";
						}
					} else {
						result = "Success";
					}
				} else {
					result = "Success";
				}
				System.out.println("result:" + result);
				if (result.contains("Success")) {
					System.out.println("areaid********:" + area_id + "streetid:" + street_id + "newopid:" + new_opid
							+ "oldopid:" + old_op_id + "newsubid:" + new_sub_id + "oldusbi:" + old_sub_id);
					SubscriberMst sub = subscribermstRepository.getSubscriberById(old_sub_id);
					c.insertOperatorUpdateHistory(smartcard, old_op_id, new_opid, new_sub_id, area_id, street_id,
							old_sub_id, createdby, sub.getAreaid(), sub.getStreetid());
					c.insertSmarctardOperatorUpdateHistory(smartcard, new_sub_id, old_op_id, new_opid, old_sub_id,
							pt.transferremarks);
					c.updateSmartcardAllocationOpSub(smartcard, new_sub_id, new_opid, old_op_id);
					if (!type)// not update value for subsriber mst table for single smartcard transfer
					{
						System.out.println("updat subscriber type:"+type);
						c.updateSubMstChangeLco(new_opid, area_id, street_id, old_sub_id);
					}
					c.updateSubscriberAccounts(new_sub_id, smartcard);

					if (checksmartcard > 0) {
						if(!isiptv) {
						if (castype == dc.rcas || castype == dc.fcas) {
							int is_log = pt.msgidzero;// default is_log value is 0
							int package_id = c.getexistingpackage_id(smartcard);
							String expiry_date = c.getexistingPackageExpiryDate(smartcard);
							Thread.sleep(1000);
							int cas_product_id = c.getcasproductid(package_id, castype);
							gs.activation1(castype, smartcard, intend_to, cas_product_id, expiry_date, is_log, new_opid,
									mso_id, pswd);
							Thread.sleep(1000);
							if (castype == pt.rcastype) {
								result = gs.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
										subinfo.getRemovePackageInfo(), subtype.REFRESH);
							} else {
								List<Integer> p_list = new ArrayList<>();
								if (!subinfo.getPackageInfo().isEmpty()) {
									subinfo.getPackageInfo().forEach((pi) -> {
										p_list.add(pi.getCasproductid());
									});

									result = gs.F_CAS_PACKAGE_ADD(pt.fcastype, smartcard, is.intendto, p_list,
											subinfo.getLastRechargedDate(), subinfo.getExpiryDate(), mso_id, pswd);
								}
							}

						}
					}
					}
				}
			}

		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in rsms api change lco:" + e.getMessage());
		}
		return result;

	}

	public String insert_smartcardwithRetId(String smartcard, String box_id, int opid, int subid, int retId,
			boolean isallocated, boolean deallocated, String mso_id, String pswd) {

		String result = "Failed";
		int castype = c.getSmartcardAllocationcastype(smartcard);

		String customer_id = "NULL";
		System.out.println("insert smartcard start ----");
		try {
			System.out.println("castye:" + castype);
			result = c.checkSmartAllocation(smartcard, box_id, opid, isallocated, deallocated);
			SubscriberMst subscriber = c.getSubscriberDetailsforInsertSmartcard(subid);
			if (result.contains("Success")) {
				if (castype == dc.rcas) {
					System.out.println("rcas start ====");
					result = gs.InsertSmartcard(castype, smartcard, box_id, opid, mso_id, pswd);
				} else if (castype == dc.abvcas) {
					int cardtype = dc.abvcas;

					result = ac.smart_card_adding(smartcard, box_id, subscriber.getCustomername(),
							subscriber.getMobileno(), subscriber.getMobileno(), subscriber.getAddress(),
							subscriber.getInstalladdress(), subscriber.getEmail(), cardtype,
							subscriber.getAddressproof());
					result = "Smartcard Added Successfully";
				} else if (castype == dc.gocas) {
//	                    System.out.println("gocas coming for insert smartcard:" + smartcard);
					result = "Smartcard Added Successfully";
				} else if (castype == dc.telecas) {
					result = "Smartcard Added Successfully";
				} else if (castype == dc.kvcas) {
					result = "Success";
				} else if (castype == dc.icas) {
					SubscriberMst object = c.getSubscriberMstDetailsbySubId(subid);
					int group_id = Integer.parseInt(object.getGroupid());
					if (group_id == 0) {
						result = ic.enableGroup(object.getOperatorname());
						if (Integer.parseInt(result) != 0) {

							if (c.updateoperatorGroupId(result, object.getOperatorid()) > 0) {
								object = subscribermstRepository.getSubscriberDetailsforInsertSmartcard(subid);

							}
						}
					}
					group_id = Integer.parseInt(object.getGroupid());
					if (group_id != 0) {
						result = ic.enableRegion(object.getAreaname(), String.valueOf(object.getPincode()));
						if (result.equalsIgnoreCase("Success")) {
							customer_id = ic.enableUser(String.valueOf(subid), object.getCustomername(),
									object.getCustomernamelast(), smartcard, object.getMobileno(),
									String.valueOf(object.getPincode()), String.valueOf(object.getGroupid()));
							if (!customer_id.equalsIgnoreCase("failed") && !customer_id.equalsIgnoreCase("NULL")) {
								result = ic.accountInformation(object.getCustomername(), object.getCustomernamelast(),
										smartcard, object.getMobileno(), String.valueOf(object.getPincode()),
										String.valueOf(object.getOperatorid()), String.valueOf(object.getGroupid()));
								if (result.equalsIgnoreCase("Success")) {
									result = "Success";
								} else {
									result = "User enabled success!.. AccountInformation not uploaded in cas";
								}
							} else {
//								result = "Failed";
								result = customer_id;
							}
						}
					} else {
						result = "something went wrong please try again";
					}
				} else if (castype == dc.ensurity) {
					int smart_card = Integer.parseInt(smartcard);
					if (smartcard.length() == 8) {

						System.out.println(smart_card + "," + subscriber.getOperatorid() + ","
								+ subscriber.getStreetid() + "," + subscriber.getAreaid() + ","
								+ subscriber.getOperatorid() + ",1,1," + Long.parseLong(box_id) + ","
								+ subscriber.getId() + "," + subscriber.getOperatorname());

						ResponceObject responce = ec.sendUpdateCardInformation(smart_card, subscriber.getOperatorid(),
								subscriber.getStreetid(), subscriber.getAreaid(), subscriber.getOperatorid(), 1, 1,
								box_id, subscriber.getId(), subscriber.getOperatorname());

						result = responce.getResponce();
						System.out.println("sendUpdateCardInformation: " + result);
						if (result.equalsIgnoreCase("Success")) {
							System.out
									.println(smart_card + "," + 1 + "," + box_id + "," + subscriber.getOperatorname());
							responce = ec.pairUnpair(smart_card, 1, box_id, subscriber.getOperatorname());
							result = responce.getResponce();
							System.out.println("pairUnpair: " + result);
						}

					} else {
						result = "Smartcard length should be 8";
						System.out.println("Not available this cas in sms");
					}
				} else if (castype == dc.fcas) {
					System.out.println("fcas is ===");
					castype = 1;
					result = "Success";
				}
			} else {

				result = "Failed";
			}
			if (result.contains("Success")) {
				System.out.println("if success execute this =============");

				c.insert_subscriber_accounts(smartcard, box_id, subid, castype, customer_id, is.pin, is.false_isactive);

				c.update_smartcard_allocation(smartcard, subid, opid);
			}
		} catch (Exception e) {
			result += "Failed :" + e.getMessage();
			System.out.print("Exception in RSMS API INSERT SUBSCRIBER:" + e.getMessage());
		}

		return result;

	}

	public String chipidmodel_replace(int castype, String new_box, String old_box, String smartcard, String chipid,
			int model, String mso_id, String pswd) {
		String result = "";
		System.out.println("chipid----------------" + chipid);
		try {
			if (castype == dc.rcas) {
				result = gs.pairChipid(castype, smartcard, chipid, "C" + model, mso_id, pswd);// modified june 25 2024

			} else if (castype != 0) {
				result = "Success";
			}

			if (result.contains("Success")) {
				SmartcardAllocation sl = smartcardallocationRepository.getBySmartcard(smartcard);

				sl.setChipid(chipid);
				sl.setModel(model);
				sl.setUpdateddate(Dateformat.getcurrentdatetime());
				smartcardallocationRepository.save(sl);

			}

		} catch (Exception e) {
			result = "Failed:" + e.getMessage();
			System.out.print("Exception in rsmsapi chipidmodel_replace: " + e.getMessage());
		}
		return result;
	}

	public String change_lco_subscriber(String smartcard, int new_op_id, int new_sub_id, String mso_id, String pswd,
			String role, int retailerid, String ip, String remarks) {
		String result = "Failed";
		try {
			int castype = c.getSmartcardAllocationcastype(smartcard);
			int old_sub_id = c.getSubId_By_Smartcard(smartcard);

			int old_opid = c.getoperatorid(smartcard);
			System.out.println("old sub id ===========" + old_sub_id);
			System.out.println("old op id ===========" + old_opid);
			if (castype == dc.rcas) {
				System.out.println("rcas start ======");
//	                int force_status = 0;
//	                String expiry_date = dateformat.dateformatclass.getcurrentdates();
//	                deactivation(intend_to, smartcard, expiry_date, force_status);
				result = gs.changeLCO(castype, smartcard, new_op_id, mso_id, pswd);

			} else if (castype == dc.gocas) {
				int cardid = Integer.valueOf(smartcard);
				String Operator_name = c.getoperatorname(new_op_id);
				result = gc.COMMAND_10(cardid, Operator_name, new_op_id);
//	                result = "Success";
			} else if (castype == dc.abvcas) {
				String ppid = "180501";
				result = ac.smart_card_areaChange(smartcard, new_op_id, ppid);
//	                result = "Success";
			} else if (castype == dc.telecas) {
				String box = c.getBoxidBySmartcard(smartcard);

				int card = Integer.valueOf(box);
				byte opid = (byte) new_op_id;
				int res = tc.Activation(card, opid);
				if (res == 0) {
					result = "Success";
				}

			} else if (castype == dc.kvcas) {
				result = "Success";
			} else if (castype == dc.icas) {
				int subid = new_sub_id;
				SubscriberMst object = subscribermstRepository.getSubscriberDetailsforInsertSmartcard(subid);

				int group_id = Integer.parseInt(object.getGroupid());
				if (group_id == 0) {
					result = ic.enableGroup(object.getOperatorname());
					if (Integer.parseInt(result) != 0) {
						if (c.updateoperatorGroupId(result, object.getOperatorid()) > 0) {
							object = subscribermstRepository.getSubscriberDetailsforInsertSmartcard(subid);
						}
					}
				} else {

					SubscriberAccounts obj = c.getSubAccountsDetailsBySmartcard(smartcard);

					result = ic.updateUser(obj.getCustomerid(), String.valueOf(obj.getSubid()),
							object.getCustomername(), object.getCustomernamelast(), smartcard, object.getMobileno(),
							String.valueOf(object.getPincode()), String.valueOf(object.getGroupid()), "1");
					if (result.equalsIgnoreCase("Success")) {
						result = "Success";
					} else {
						result = "User not updated";
					}
				}
			} else if (castype == dc.ensurity) {
				result = "Success";
			} else {
				result = "Success";
			}
			if (result.contains("Success")) {

				c.insertSmarctardOperatorUpdateHistory(smartcard, new_sub_id, old_opid, new_op_id, old_sub_id,
						is.transferSubRemarks);

				c.updateSubscriberAccounts(new_sub_id, smartcard);
				c.updateSmartcardAllocationOpSub(smartcard, new_sub_id, new_op_id, old_opid);

				Thread.sleep(1000);
				if (castype == dc.rcas) {
					System.out.println("rcas 111111111111");

					SubscriberInfo subinfo = pam.getSubscriberInfo(smartcard, role, retailerid, 3, ip, remarks);// type
																												// 3 is
																												// smartcard
																												// refresh

					int newPackageId = Integer.parseInt(smartRechargeRepository.getBase(smartcard));
					int is_log = 1;
					if (newPackageId > 0) {
						int cas_product_id = c.getcasproductid(newPackageId, castype);
						gs.activation1(castype, smartcard, subinfo.getIntendTo(), cas_product_id,
								subinfo.getExpiryDate(), is_log, subinfo.getOpId(), mso_id, pswd);
						Thread.sleep(1000);
					}
					result = gs.VCSubscription(mso_id, pswd, subinfo, subinfo.getPackageInfo(),
							subinfo.getRemovePackageInfo(), subtype.REFRESH);

				} else if (castype == dc.fcas) {
					System.out.println("fcas 111111111111");

					SubscriberInfo subinfo = pam.getSubscriberInfo(smartcard, role, retailerid, 3, ip, remarks);// type
																												// 3 is
																												// smartcard
																												// refresh

					int is_log = 0;
					int package_id = c.getexistingpackage_id(smartcard);
					String expiry_date = c.getexistingPackageExpiryDate(smartcard);
					int cas_product_id = c.getcasproductid(package_id, castype);
					gs.activation1(castype, smartcard, "cardonly", cas_product_id, expiry_date, is_log, new_op_id,
							mso_id, pswd);
					Thread.sleep(1000);
					List<Integer> p_list = new ArrayList<>();
					if (!subinfo.getPackageInfo().isEmpty()) {
						subinfo.getPackageInfo().forEach((pi) -> {
							p_list.add(pi.getCasproductid());
						});

						result = gs.F_CAS_PACKAGE_ADD(8, smartcard, "cardonly", p_list, subinfo.getLastRechargedDate(),
								subinfo.getExpiryDate(), mso_id, pswd);
					}
				}

			}
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception in rsmsapi change_lco_subscriber:" + e.getMessage());
		}
		return result;
	}

	public String sendFingerPrintSchedule(int castype, int intend_to, String intend_id, String px, String py,
			String duration, String repeat_for, String time_gap, String font_color, String bg_color, String message,
			String fp_type, String show_type, boolean is_force, boolean is_del, String transaparency, String font_size,
			String position, String type, int service_id, String start_date, String enddate, String position_type,
			boolean is_resend, String x, String y, String msoid, String password,String nextfp) {
		String result="Failed";
		try {
			String intend_to_disply = "";

			if (intend_to == 1) {
				intend_to_disply = "mso";
			} else if (intend_to == 2) {
				intend_to_disply = "lco";
			} else if (intend_to == 3) {
				intend_to_disply = "subscriber";
			}
			
			
			
			c.finger_print_logSchedule(intend_id,message, position, bg_color, font_size, font_color, duration,
					start_date, enddate, repeat_for, castype, time_gap, transaparency, fp_type, type,
					intend_to_disply, is_resend, is_force, service_id, position_type, x, y, show_type,
					intend_to_disply, is_del,nextfp);
			result="Success";
		} catch (Exception e) {
			result = "Failed :" + e.getMessage();
			System.out.print("Exception RSMS API Send finger print area:" + e.getMessage());
		}
		return result;

	}

//	    public String operatorSmartcardAllocation(List<String> smartcardlist, int lcoid ,String mso_id,String pswd ,boolean isallocated,boolean deallocated) { 
//	        String result = "";
//	        try {
//
//	            for (String s : smartcardlist) {
//	                String smartcard = s;
//	                int castype = c.getSmartcardAllocationcastype(smartcard);
//	                if (castype == dc.rcas) {
//	                    result = gs.operatorSmartcardAllocation(castype, smartcardlist, lcoid, mso_id, pswd);
//	                } else if (castype == dc.icas) {
//	                    String lco_name = c.getoperatorname(lcoid);
//	                    System.out.println("lco_name:" + lco_name);
//	                    String group_id = ic.enableGroup(lco_name);
//	                    if (c.updateoperatorGroupId(group_id, lcoid)>0) {
//	                        result = "Success";
//	                    }
//	                } else if (castype == dc.abvcas || castype == dc.gocas || castype == dc.telecas || castype == dc.kvcas || castype == dc.ensurity || castype == dc.fcas) {
//	                    result = "Success";
//	                } else {
//	                    result = " Not available This CAS";
//	                }
//	                if (result.contains("Success")) {
//	                    c.updatesmartcardoperator(smartcard, lcoid,isallocated,deallocated);
//	                } else {
//	                    result = "Faild" + result;
//	                }
//	            }
//
//	        } catch (Exception e) {
//	            result = "Failed:" + e.getMessage();
//	            System.out.print("Exception in RSMS API SMARTCARD REALLOCATION:" + e.getMessage());
//	        }
//	   
//	        return result;
//	    }
}