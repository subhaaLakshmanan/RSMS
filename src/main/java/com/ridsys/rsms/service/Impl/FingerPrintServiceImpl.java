package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.DTO.ChannelDTO;
import com.ridsys.rsms.DTO.OperatornameDTO;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.CasMaster;
import com.ridsys.rsms.models.Fingerprint;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.models.channel;
import com.ridsys.rsms.repository.CasMasterRepository;
import com.ridsys.rsms.repository.ChannelRepository;
import com.ridsys.rsms.repository.FingerprintRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.OperatorRepository;
import com.ridsys.rsms.request.FingerprintRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.FingerPrintService;
import com.ridsys.rsms.service.IsactiveService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class FingerPrintServiceImpl implements FingerPrintService {

	@Autowired
	private FingerprintRepository fingerprintRepository;
	@Autowired
	private OperatorRepository operatorRespository;
	@Autowired
	private ChannelRepository channelRepository;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private MasterRepository masterRepository;
	@Autowired
	private CommonClass cc;
	@Autowired
	private IsactiveService is;
	@Autowired
	private CasMasterRepository casmasterRepository;
	@Autowired
	private OperatorRepository operatorRepository;

	@Autowired
	private differentcastype dc;
	private final RSMSAPI a;

	@Autowired
	public FingerPrintServiceImpl(RSMSAPI a) {
		this.a = a;
	}

	@Override
	public ResponseEntity<?> sendfingerprint(FingerprintRequest fp) {
		System.out.println("testing***");
//		RSMSAPI a = new RSMSAPI();
		Fingerprint fpt = new Fingerprint();
		String display_status = "";
		System.out.println("testing***1");
		ProductTypeService pt = new ProductTypeService();
		System.out.println("pt:" + pt);
		String result = "";
		try {
			if (fp != null && !fp.equals("") && fp.getType() != null && fp.getRepeatfor() != null
					&& fp.getIntendto() != null && fp.getIntendid() != null && fp.getFptype() != null
					&& fp.getPositiontype() != null && fp.getCastype() != null && fp.getMm() != null
					&& fp.getHh() != null && fp.getSs() != null && fp.getTransparancy() != null
					&& fp.getDuration() != null && fp.getPosition() != null && fp.getTimegap() != null
					&& !fp.getType().equals("0")) {
//				differentcastype dc = new differentcastype();

				String intend_id = "";
				String intend_to = "";
				fp.setMessage(pt.message);

				if (fp.getIntendto().contains("2")) {
					if (!cc.validateAllcasSmartcardLength(fp.getIntendid(), fp.getCastype())) {
						int length = cc.getAllcasSmartcardLength(fp.getCastype());
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check your intendid length must be " + length));
					}
				}

				System.out.println("fontcolor:" + fp.getFontcolor() + "backcolor:" + fp.getBgcolor());
				
				if (fp.getCastype() == pt.icastype) {
					fp.setBgcolor(cc.getHexDecimalColorvalue(Integer.parseInt(fp.getBgcolor())));
					fp.setFontcolor(cc.getHexDecimalColorvalue(Integer.parseInt(fp.getFontcolor())));
				}
				else
				{
					fp.setBgcolor(cc.getRgbColorvalue(Integer.parseInt(fp.getBgcolor())));
					fp.setFontcolor(cc.getRgbColorvalue(Integer.parseInt(fp.getFontcolor())));

				}

				System.out.println("type:" + fp.getType() + " Repeat for :" + fp.getRepeatfor() + " intend_to: "
						+ fp.getIntendto());

				if (fp.getIntendto().contains("1")) {
					intend_id = "1";
					intend_to = "mso";
				} else if (fp.getIntendto().contains("3")) {
					intend_id = String.valueOf(fp.getIntendid());
					intend_to = "lco";
				} else {
					intend_id = fp.getIntendid();
					intend_to = "cardonly";
				}
				if (fp.getFptype().equals("ecm")) {
					fpt.setServiceid(fp.getServiceid());
				} else {
					fpt.setServiceid(0);
				}

				display_status = "SERVICE IS RUNNING";
				fpt.setPositiontype(fp.getPositiontype());
				String e_date = "";

				if (fp.getCastype() == dc.icas) {
					e_date = Dateformat.tocalc_hour_add_date(Integer.parseInt(fp.getHh()), Integer.parseInt(fp.getMm()),
							Integer.parseInt(fp.getSs()));
				} else {
					e_date = Dateformat.tocalc_hour_add_date(Integer.parseInt(fp.getHh()), Integer.parseInt(fp.getMm()),
							Integer.parseInt(fp.getSs()));
				}
				System.out.println("edate date:" + e_date);
				String s_date = Dateformat.getcurrentdates();// dateformatclass.formatdatetoymdhms(startdate);
				System.out.println(" s_date:" + s_date);
				int castype = fp.getCastype();

				String show_style = "";
				String time_gap = "";
				String x = "";
				String y = "";
				System.out.println("serviceid***********:" + fp.getServiceid());
				if (castype != pt.icastype) {
					if (fp.getPosition().contains("3")) {

						x = String.valueOf(fp.getX());
						y = String.valueOf(fp.getY());
					} else {

						x = "0";
						y = "0";
					}
				} else {
					x = String.valueOf(fp.getX());
					y = String.valueOf(fp.getY());
				}

				String transaperancy = fp.getTransparancy();
				String repeatfor = fp.getRepeatfor();

				String duration = fp.getDuration();
				String positiontype = "";
				if (castype == dc.rcas) {
					show_style = "0";
					transaperancy = fp.getTransparancy();
					repeatfor = "0";
					time_gap = "0";
					duration = fp.getDuration();
					positiontype = fp.getPosition();
//					positiontype = fp.getPositiontype();

				} else if (castype == dc.icas) {
					show_style = fp.getFont_style();
					positiontype = fp.getPosition();
//					positiontype = fp.getPositiontype();
				} else {
					positiontype = fp.getPosition();
//					positiontype = fp.getPositiontype();
					System.out.println("FINGER PRINT POSITION:" + fp.getPosition());
					System.out.println("FINGER PRINT POSITION TYPE:" + fp.getPositiontype());
					transaperancy = fp.getTransparancy();
					repeatfor = fp.getRepeatfor();
					time_gap = fp.getTimegap();

					duration = fp.getDuration();
					show_style = String.valueOf(fp.getShowstyle());

					if (castype == dc.telecas) {
						time_gap = fp.getSs();
					} else {
						time_gap = fp.getTimegap();
					}

				}
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();
				if (intend_to.equals("lco")) {
					System.out.println("AREA WISE");
					result = a.sendFingerPrintByArea(fp.getCastype(), Integer.parseInt(fp.getIntendto()), intend_id, x,
							y, duration, repeatfor, time_gap, fp.getFontcolor(), fp.getBgcolor(), fp.getMessage(),
							fp.getFptype(), show_style, fp.getIsforce(), false, transaperancy, fp.getFontsize(),
							fp.getPositiontype(), fp.getType(), fp.getServiceid(), s_date, e_date, positiontype, false,
							x, y, msoid, password);
					return ResponseEntity.ok(new MessageResponse(result));

				} else if (intend_to.equals("cardonly")) {
					System.out.println("CARD WISE:" + fp.getType() + " Repeat for :" + fp.getRepeatfor()
							+ " intend_to: " + fp.getIntendto());

					result = a.sendFingerPrintBySmartcard(fp.getCastype(), Integer.parseInt(fp.getIntendto()),
							intend_id, x, y, duration, repeatfor, time_gap, fp.getFontcolor(), fp.getBgcolor(),
							fp.getMessage(), fp.getFptype(), show_style, fp.getIsforce(), false, transaperancy,
							fp.getFontsize(), fp.getPositiontype(), fp.getType(), fp.getServiceid(), s_date, e_date,
							positiontype, false, x, y, msoid, password);
					return ResponseEntity.ok(new MessageResponse(result));
				} else {
					System.out.println("MSO WISE" + fp.getTransparancy());
					result = a.sendFingerPrintByMSO(fp.getCastype(), Integer.parseInt(fp.getIntendto()), intend_id, x,
							y, duration, repeatfor, time_gap, fp.getFontcolor(), fp.getBgcolor(), fp.getMessage(),
							fp.getFptype(), show_style, fp.getIsforce(), false, transaperancy, fp.getFontsize(),
							fp.getPositiontype(), fp.getType(), fp.getServiceid(), s_date, e_date, positiontype, false,
							x, y, msoid, password);
					return ResponseEntity.ok(new MessageResponse(result));
				}

			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Check your Input type value"));
			}

		} catch (Exception e) {
			System.out.println("Exception in send finger print service IMPl:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<?> loadinitialfingerprint() {
		ProductTypeService pt = new ProductTypeService();
		IsactiveService iss = new IsactiveService();
		Map<String, Integer> operatorlist = new LinkedHashMap<>();
		Map<String, Integer> channellist = new LinkedHashMap<>();
		Map<String, Integer> caslist = new LinkedHashMap<>();
//		Fingerprint fpt = new Fingerprint();
		List<Map<String, Object>> list = new ArrayList<>();
		Map<String, Object> map = new HashMap<>();

		boolean visib = false;
		try {
			Fingerprint fingerprint = cc.getLastFingerprint();
//			if (fingerprint.getRepeatfor().equals("0") || fingerprint.getTimegap().equals("0")
//					|| fingerprint.getDuration().equals("0")) {
//				fingerprint.setRepeatfor("");
//				fingerprint.setTimegap("");
//				fingerprint.setDuration("");
//			}

			for (CasMaster c : cc.getallActiveCasList()) {
				caslist.put(c.getCasname() + "(" + c.getId() + ")", c.getId());
			}
			System.out.println("Position type: " + fingerprint.getCastype() + "intendto:" + fingerprint.getIntendto());
			if (fingerprint.getCastype() == pt.telecastype) {
				if (fingerprint.getPosition() != null) {
					fingerprint.setPosition(fingerprint.getPositiontype());
				} else {
					fingerprint.setPosition(is.initial_value);
				}

			}
			if (fingerprint.getCastype() == pt.icastype) {
				fingerprint.setBgcolordisplay(cc.getIcasColor_disply(fingerprint.getBgcolor()));
				fingerprint.setFontcolordisplay(cc.getIcasColor_disply(fingerprint.getFontcolor()));
			}
			fingerprint.setBgcolordisplay(cc.getColor_disply(fingerprint.getBgcolor()));
			fingerprint.setFontcolordisplay(cc.getColor_disply(fingerprint.getFontcolor()));

			String casname = casmasterRepository.getByCasType(fingerprint.getCastype()).getCasname() + "("
					+ fingerprint.getCastype() + ")";
			String servicename = "";
			String lconame = "";
			System.out.println("intendtod" + fingerprint.getIntendto());
			if (fingerprint.getIntendto().equals("3")) {
				lconame = cc.getoperatorname(Integer.parseInt(fingerprint.getIntendid())) + "("
						+ fingerprint.getIntendid() + ")";
				System.out.println("lconame" + lconame);
			}
//			if (fingerprint.getCastype() == pt.telecastype) {
//				fingerprint.setPosition(fingerprint.getPositiontype());
//			}
			Date d = Dateformat.converttodateymdhms(fingerprint.getStartdate());
			Date d1 = Dateformat.converttodateymdhms(fingerprint.getEnddate());
			Date d2 = new Date();
			Date startdate = d;
			Date enddate = d1;
			String display_status = "";
			if (fingerprint.isIsforce()) {
				if (fingerprint.isIsdelete()) {
					display_status = "SERVICE IS NOT RUNNING";
				} else {
					display_status = "SERVICE IS RUNNING";
				}
			} else {
				if (enddate.after(d2)) {
					display_status = "SERVICE IS RUNNING";
				} else {
					display_status = "SERVICE IS NOT RUNNING";
				}
			}
			fingerprint.setDisplay_status(display_status);
			Date cdate = d2;
			int sid = Integer.valueOf(fingerprint.getServiceid());
			fingerprint.setServiceid(sid);
			if (sid != 0) {
				servicename = channelRepository.getByServiceid(sid).getChannelname() + "(" + sid + ")";
			}
			System.out.println("Position type: " + fingerprint.getServiceid());
			for (OperatornameDTO o : operatorRespository.findByIsactive(iss.issactivetrue)) {
//				System.out.println("testing&&&&");
				operatorlist.put(o.getOperatorname() + "(" + o.getOperatorid() + ")", o.getOperatorid());
			}
			System.out.println("testingafteroperatorloop");
			String position_type = fingerprint.getPositiontype();
			fingerprint.setPositiontype(position_type);
			if (fingerprint.getFptype().equals("ecm")) {
				visib = true;
				System.out.println("ECM False");

			}
			for (ChannelDTO c : channelRepository.getallchannels()) {
				channellist.put(c.getChannel_name() + "(" + c.getService_id() + ")", c.getService_id());
			}
			if (fingerprint.getFptype().equals("emm")) {
				visib = false;
				System.out.println("EMM TRUE");
			}
			fingerprint.setVisible(visib);
			String hh = "0";
			String mm = "0";
			String ss = "0";
			fingerprint.setHh(hh);
			fingerprint.setMm(mm);
			fingerprint.setSs(ss);
			fingerprint.setCasname(casname);
			fingerprint.setServicename(servicename);
			fingerprint.setLconame(lconame);

//			List<Fingerprint> fplist = fingerprintRepository.getlasttenrecord(iss.false_isactive);
			map.put("caslist", caslist);
			map.put("arealist", operatorlist);
			map.put("servicelist", channellist);
			map.put("fp", fingerprint);
//			map.put("fplist", fplist);
			list.add(map);

		} catch (Exception e) {
			System.out.println("Exception in load finger print:" + e.getMessage());
		}
		return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> stopfingerprint(FingerprintRequest fingerprint) {
		String result = "";
		try {
			System.out.println("Stopped");
			if (fingerprint != null && !fingerprint.equals("")) {
				String font_color = "";
				String service_id = "";
				String display_status = "";
				if (fingerprint.getFontcolor() != null) {
					font_color = fingerprint.getFontcolor();
				} else {
					font_color = "0";
				}
				String background_color = fingerprint.getBgcolor();// fingerprint.getBgcolor();

				System.out.println("fontcolor:" + fingerprint.getFontcolor() + "backcolor:" + fingerprint.getBgcolor());

				fingerprint.setBgcolor(cc.getRgbColorvalue(Integer.parseInt(fingerprint.getBgcolor())));
				fingerprint.setFontcolor(cc.getRgbColorvalue(Integer.parseInt(fingerprint.getFontcolor())));

				if (fingerprint.getCastype() == dc.icas) {
					fingerprint.setBgcolor(cc.getHexDecimalColorvalue(Integer.parseInt(fingerprint.getBgcolor())));
					fingerprint.setFontcolor(cc.getHexDecimalColorvalue(Integer.parseInt(fingerprint.getFontcolor())));
				}

				String sdate = Dateformat.getcurrentdatetime();
				String edate = Dateformat.getcurrentdatetime();
				String intend_to = "0";
				String coverttype = fingerprint.getType();

				String type = coverttype;

				if (coverttype.equals("1")) {
					coverttype = "0";
					type = "1";
				}
				if (coverttype.equals("2")) {
					coverttype = "0";
					type = "0";
				}
				if (coverttype.equals("3")) {
					coverttype = "1";
					type = "0";
				}

				if (fingerprint.getFptype().equals("ecm")) {
					service_id = String.valueOf(fingerprint.getServiceid());
				} else {
					service_id = "0";
				}

				System.out.println("----FORCE TYPE----:" + fingerprint.getIsforce());

				String message = "1";
				String intendid = "";

				if (fingerprint.getIntendto().equals("3")) {
					intend_to = "lco";
					intendid = fingerprint.getIntendid();

				}

				if (fingerprint.getIntendto().equals("2")) {
					intend_to = "cardonly";
					intendid = fingerprint.getIntendid();

				}

				if (fingerprint.getIntendto().equals("1")) {
					intend_to = "mso";
					intendid = "1";

				}

				String font_size = fingerprint.getFontsize();

				boolean isf = false;
				boolean idf = true;

				display_status = "SERVICE IS NOT RUNNING";
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();
				result = a.stopfingerprint(fingerprint.getCastype(), intendid, intend_to, fingerprint.getRepeatfor(),
						fingerprint.getDuration(), fingerprint.getFptype(), type, coverttype, font_size,
						fingerprint.getPosition(), fingerprint.getTransparancy(), fingerprint.getBgcolor(),
						fingerprint.getFontcolor(), service_id, sdate, edate, fingerprint.getPositiontype(),
						fingerprint.getIsforce(), idf, String.valueOf(fingerprint.getX()),
						String.valueOf(fingerprint.getY()), fingerprint.getTimegap(), msoid, password);
				System.out.println("resurl:" + result);
				if (result.contains("Success")) {
					result = "Stoped Successfully";

				} else {
					result = result;

				}
				return ResponseEntity.ok(new MessageResponse(result));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new MessageResponse("Please check your input"));
			}

		} catch (Exception e) {
			System.out.println("Exception in stop finger print:" + e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(e.getMessage()));
		}

	}
}
