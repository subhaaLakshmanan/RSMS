package com.ridsys.rsms.service.Impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ridsys.rsms.DRMAPI.RdrmApi;
import com.ridsys.rsms.RCAS.CommonClass;
import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.ScrollVersion;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.ScrollVersionRepository;
import com.ridsys.rsms.request.ScrollVersionRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ProductTypeService;
import com.ridsys.rsms.service.ScrollVersionService;

@Service
public class ScrollVersionImpl implements ScrollVersionService {

	@Autowired
	private ScrollVersionRepository scrollverisonRepository;
	@Autowired
	private MsoMasterRepository msomasterRepository;
	private final RSMSAPI a;
	@Autowired
	private CommonClass c;
	@Autowired
	private differentcastype dc;

	@Autowired
	public ScrollVersionImpl(RSMSAPI a) {
		this.a = a;
	}
	
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	private RdrmApi rdrmapi;
	
	@Autowired
	private MasterRepository masterRepository;

	public ResponseEntity<?> sendscroll(ScrollVersionRequest scroll_version) {
		String result = "";
		try {
			System.out.println("testing:" + scroll_version.getIntendto());

			System.out.println("scrollmessage*************castype:" + scroll_version.getCastype() + "intend_id:"
					+ scroll_version.getIntendid() + "  Intend to :" + scroll_version.getIntendto() + " repeat_for : "
					+ scroll_version.getRepeatfor() + " Duration:" + scroll_version.getDuration() + "timegap:"
					+ scroll_version.getTimegap() + " message : " + scroll_version.getMessage() + "  force msg:  "
					+ scroll_version.getIsforce() + "  del msg :" + 0 + " scroll_msg :" + scroll_version.getMessage()
					+ "langage type:" + scroll_version.getLanguagetype() + "scroll color :"
					+ scroll_version.getScrollcolor() + "  font size: " + scroll_version.getScrollfontsize()
					+ " position :" + scroll_version.getScrollposition() + " version: " + 1 + "  BG Scroll color :"
					+ scroll_version.getScrollbgcolor() + " transaprency :" + scroll_version.getTransparency());

			String intend_id = "";
			String intend_to = "";
			String message = "";
			int castype = scroll_version.getCastype();
			boolean isiptv=false;
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			System.out.println("castypebaeans:" + castype);
			isiptv=mm.isIsiptvsms();
//			differentcastype dc = new differentcastype();
			if (castype == dc.gocas || castype == dc.telecas || castype == dc.kvcas) {
				if (scroll_version.getIntendto().equals("2")) {

					if (scroll_version.getIntendid() != null && !scroll_version.getIntendid().equals("")) {

						if (!c.validateNumber(scroll_version.getIntendid()))

						{
							return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MessageResponse(
									"Please check your intendid value it accepts only Integer value"));
						}

						

					}
				}
			}
			if(isiptv) {
				if(scroll_version.getIntendto().contains("3"))
				{
					if (!c.validateAllcasSmartcardLength(scroll_version.getIntendid(),
							scroll_version.getCastype())) {
						int length = c.getAllcasSmartcardLength(scroll_version.getCastype());
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check your intendid length must be "+length));
					}
				}
			}else {
				if(scroll_version.getIntendto().contains("2"))
				{
					if (!c.validateAllcasSmartcardLength(scroll_version.getIntendid(),
							scroll_version.getCastype())) {
						int length = c.getAllcasSmartcardLength(scroll_version.getCastype());
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Please check your intendid length must be "+length));
					}
				}
			}
			
			if (castype == dc.gocas || castype == dc.kvcas || castype == dc.icas || castype == dc.ensurity
					|| castype == dc.fcas || castype == dc.abvcas) {

				if (scroll_version.getTransparency() != null && !scroll_version.getTransparency().equals("")) {
					if (!c.validateTransparency(scroll_version.getTransparency())) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Transparency range between 20 and 80"));
					}
				}
			}

			Integer scid = scrollverisonRepository.getmaxId();
			int scrollid=scid!=null?scid:0;
			if (scroll_version.getIntendto() != null && scroll_version.getIntendto().equals("1")) {
				intend_id = "1";
				intend_to = "mso";
				message = scroll_version.getMessage();
			} else if (scroll_version.getIntendto() != null && scroll_version.getIntendto().equals("3")) {
				intend_id = String.valueOf(scroll_version.getIntendid());
				intend_to = "lco";
				message = scroll_version.getMessage();
			} else {
				System.out.println("Card");
				intend_id = scroll_version.getIntendid();
				intend_to = "cardonly";

				message = scroll_version.getMessage();
			}

			int msglenth = 0;
			if (scroll_version.getCastype() == 1) {

				if (scroll_version.getIntendto().equals("2")) {

					msglenth = scroll_version.getIsforce() == true ? 120 : 220;

				} else {
					msglenth = scroll_version.getIsforce() == true ? 120 : 220;

				}
			} else if (scroll_version.getCastype() == 2) {
				msglenth = 255;
			} else if (scroll_version.getCastype() == 4) {
				msglenth = 1024;
			} else if (scroll_version.getCastype() == 6) {
				msglenth = 250;

			} else {
				msglenth = 1024;
			}
			message = message.length() > msglenth ? message.substring(0, msglenth) : message;

			String transaperancy = scroll_version.getTransparency();
			String repeatfor = scroll_version.getRepeatfor();
			String time_gap = scroll_version.getTimegap();
			String duration = scroll_version.getDuration();

			if (castype == dc.rcas) {

				transaperancy = "0";
				repeatfor = "0";
				time_gap = "0";

				duration = "0";

			} else {
				scroll_version.setLanguagetype("0");
				transaperancy = scroll_version.getTransparency();
				repeatfor = scroll_version.getRepeatfor();
				time_gap = scroll_version.getTimegap();

				duration = scroll_version.getDuration();

			}
			String force = "0";
			if (scroll_version.getIsforce()) {
				force = "1";
			} else {
				force = "0";
			}
			System.out.println("before scrollbgcolor:" + scroll_version.getScrollbgcolor() + "scrollfontcolor:"
					+ scroll_version.getScrollcolor());
			if (castype == dc.icas) {
				scroll_version.setScrollbgcolor(
						c.getHexDecimalColorvalue(Integer.parseInt(scroll_version.getScrollbgcolor())));
				scroll_version
						.setScrollcolor(c.getHexDecimalColorvalue(Integer.parseInt(scroll_version.getScrollcolor())));
			} else {
				if((castype ==dc.rcas && isiptv)) {
					scroll_version.setScrollbgcolor(
							c.getHexDecimalColorvalueIPTV(Integer.parseInt(scroll_version.getScrollbgcolor())));
					scroll_version
							.setScrollcolor(c.getHexDecimalColorvalueIPTV(Integer.parseInt(scroll_version.getScrollcolor())));	
				}else {
					scroll_version
					.setScrollbgcolor(c.getRgbColorvalue(Integer.parseInt(scroll_version.getScrollbgcolor())));
			scroll_version.setScrollcolor(c.getRgbColorvalue(Integer.parseInt(scroll_version.getScrollcolor())));
				}
				
			}
			System.out.println("after scrollbgcolor:" + scroll_version.getScrollbgcolor() + "scrollfontcolor:"
					+ scroll_version.getScrollcolor());

	
			
			boolean isiptvcheck=true;
			String s_date = Dateformat.getcurrentdates();
			String intendtosm="";

			if (isiptv) {
				scroll_version.setDuration(scroll_version.getRepeatfor()); 
	            int dur =Integer.parseInt(scroll_version.getDuration())* 60;
			    Master masterobj = masterRepository.getmaster();
			    String serverip = masterobj.getServerIp();
			    String serverport = masterobj.getServerPort();
			    
			    if (scroll_version.getIntendto().contains("1")) {
					intend_id = "1";
					intend_to = "mso";
					intendtosm="1";
				} else if (scroll_version.getIntendto().contains("2")) {
					intend_id = scroll_version.getIntendid();
					intend_to = "subscriber";
						intendtosm="3";

				} else {
					intend_id = String.valueOf(scroll_version.getIntendid());
					intend_to = "lco";
					intendtosm="2";
				}

			    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

			    LocalDateTime startDateTime = LocalDateTime.parse(s_date, formatter);
			    LocalDateTime endDateTime = startDateTime.plusSeconds(dur);
			    String enddate = endDateTime.format(formatter);

			    System.out.println("end_date is ====" + enddate);
			    Map<String, Object> body = rdrmapi.ScrollRequest(scroll_version,s_date,enddate);

			    HttpHeaders headers = new HttpHeaders();
			    headers.setContentType(MediaType.APPLICATION_JSON);

			    // Convert Map → JSON string
			    String payload = new JSONObject(body).toString();

			    HttpEntity<String> entity = new HttpEntity<>(payload, headers);

			    String apiUrl = "http://" + serverip + ":" + serverport + "/RDRM/VCScroll.do";

			    ResponseEntity<String> response =
			            restTemplate.postForEntity(apiUrl, entity, String.class);

			     result = response.getBody();
			    System.out.println("API Response = " + result);
			    scroll_version.setIntendto(intendtosm);

			    if(result.equalsIgnoreCase("Success")) {
			    	isiptvcheck=true;
			    }else {
			    	isiptvcheck=false;
			    }
			}
			
			if(isiptvcheck) {
			if (intend_to.equals("mso")) {
				System.out.println("mso based" + intend_id + " ITO :" + scroll_version.getIntendto() + "repf : "
						+ scroll_version.getRepeatfor() + "durat : " + duration + "time gap :" + time_gap + "msg : "
						+ scroll_version.getMessage() + ""+"scroll_version type***********:"+scroll_version.getLanguagetype());
				result = a.sendScrollingByMSO(castype, intend_id, Integer.parseInt(scroll_version.getIntendto()),
						scroll_version.getRepeatfor(), duration, time_gap, message, force, String.valueOf("0"), "1",
						Integer.parseInt(scroll_version.getLanguagetype()), scroll_version.getScrollcolor(),
						scroll_version.getScrollfontsize(), scroll_version.getScrollposition(), 1, transaperancy,
						scroll_version.getScrollbgcolor(), scroll_version.getIsforce(), false,
						scroll_version.getServiceid(), String.valueOf(scroll_version.getE_date()), scrollid,
						scroll_version.getMarque(), msoid, password);

			} else if (intend_to.equals("lco")) {
				System.out.println("lco based" + intend_id + " ITO :" + scroll_version.getIntendto() + "repf : "
						+ scroll_version.getRepeatfor() + "durat : " + duration + "time gap :" + time_gap + "msg : "
						+ scroll_version.getMessage() + ""+"scroll_version type***********:"+scroll_version.getLanguagetype());
				result = a.sendScrollingByLco(castype, intend_id, Integer.parseInt(scroll_version.getIntendto()),
						scroll_version.getRepeatfor(), duration, time_gap, message, force, String.valueOf("0"), "1",
						Integer.parseInt(scroll_version.getLanguagetype()), scroll_version.getScrollcolor(),
						scroll_version.getScrollfontsize(), scroll_version.getScrollposition(), 1, transaperancy,
						scroll_version.getScrollbgcolor(), scroll_version.getIsforce(), false,
						scroll_version.getServiceid(), String.valueOf(scroll_version.getE_date()), scrollid,
						scroll_version.getMarque(), msoid, password);

			} else {
				System.out.println("Card based intendid" + intend_id + " ITO :" + scroll_version.getIntendto()
						+ "repf : " + scroll_version.getRepeatfor() + "durat : " + duration + "time gap :" + time_gap
						+ "msg : " + scroll_version.getMessage() + ""+"scroll_version type***********:"+scroll_version.getLanguagetype());
				result = a.sendScrollingBySmartcard(castype, intend_id, Integer.parseInt(scroll_version.getIntendto()),
						scroll_version.getRepeatfor(), duration, time_gap, message, force, String.valueOf("0"), "1",
						Integer.parseInt(scroll_version.getLanguagetype()), scroll_version.getScrollcolor(),
						scroll_version.getScrollfontsize(), scroll_version.getScrollposition(), 1, transaperancy,
						scroll_version.getScrollbgcolor(), scroll_version.getIsforce(), false,
						scroll_version.getServiceid(), String.valueOf(scroll_version.getE_date()), scrollid,
						scroll_version.getMarque(), msoid, password);

			}
			System.out.println("result:" + result);
			}
		} catch (NumberFormatException e) {
			System.out.println("Exception in send scroll message  :" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));

		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));

		} else {
			System.out.println("else");

			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	public ResponseEntity<?> getscrolllist() {
		List<ScrollVersion> list = new ArrayList<>();
		try {
			boolean isiptv=false;
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			isiptv=mm.isIsiptvsms();
			list = scrollverisonRepository.getLastTenListScroll();
			for (ScrollVersion s : list) {
				if (s.getScrollbgcolor() != null && s.getScrollcolor() != null) {
					if (!s.getScrollbgcolor().contentEquals("null") && !s.getScrollcolor().contentEquals("null")) {

						if (s.getCastype() == dc.icas) {
							s.setBgcolordisplay(c.getIcasColor_disply(s.getScrollbgcolor()));
							s.setFontcolordisplay(c.getIcasColor_disply(s.getScrollcolor()));
						} else {
							if(isiptv) {
								s.setBgcolordisplay(c.getIPTVColor_disply(s.getScrollbgcolor()));
								s.setFontcolordisplay(c.getIPTVColor_disply(s.getScrollcolor()));
							}else {
								s.setBgcolordisplay(c.getColor_disply(s.getScrollbgcolor()));
								s.setFontcolordisplay(c.getColor_disply(s.getScrollcolor()));
							}
						
						}
					} else {
						s.setBgcolordisplay("NOT AVAILABLE");
						s.setFontcolordisplay("NOT AVAILABLE");
					}
				} else {
					s.setBgcolordisplay("NOT AVAILABLE");
					s.setFontcolordisplay("NOT AVAILABLE");
				}
			}
			System.out.println("size:" + list.size());
		} catch (Exception e) {
			System.out.println("Exception in get scroll version list:" + e.getMessage());
		}
		if (list.size() > 0) {
			return new ResponseEntity<List<ScrollVersion>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<ScrollVersion>>(list, HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> stopscrollmsg(int id) {
		String result = "";
		try {
			ScrollVersion scroll_version = scrollverisonRepository.getScrolldetails(id);

			String intend_id = "";
			String intend_to = "";
			if (scroll_version.getIntendto().contains("mso")) {
				intend_id = "1";
				intend_to = "mso";
				scroll_version.setIntendto("1");

			} else if (scroll_version.getIntendto().contains("lco")) {
				intend_id = String.valueOf(scroll_version.getIntendid());
				intend_to = "lco";
				scroll_version.setIntendto("3");
			} else {
				intend_id = scroll_version.getIntendid();
				intend_to = "cardonly";
				scroll_version.setIntendto("2");
			}

			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			boolean isiptv=false;
			isiptv=mm.isIsiptvsms();
			boolean isiptvcheck=true;
			String s_date = Dateformat.getcurrentdates();
			String intendtosm="";

			if (isiptv) {
				  if (scroll_version.getIntendto().contains("1")) {
						intend_id = "1";
						intend_to = "mso";
						intendtosm="1";
					} else if (scroll_version.getIntendto().contains("2")) {
						intend_id = scroll_version.getIntendid();
						intend_to = "subscriber";
							intendtosm="3";

					} else {
						intend_id = String.valueOf(scroll_version.getIntendid());
						intend_to = "lco";
						intendtosm="2";
					}

			    Master masterobj = masterRepository.getmaster();
			    String serverip = masterobj.getServerIp();
			    String serverport = masterobj.getServerPort();

			    Map<String, Object> body = rdrmapi.ScrollRequest(scroll_version,s_date,s_date,intend_to);

			    HttpHeaders headers = new HttpHeaders();
			    headers.setContentType(MediaType.APPLICATION_JSON);

			    // Convert Map → JSON string
			    String payload = new JSONObject(body).toString();

			    HttpEntity<String> entity = new HttpEntity<>(payload, headers);

			    String apiUrl = "http://" + serverip + ":" + serverport + "/RDRM/VCScroll.do";

			    ResponseEntity<String> response =
			            restTemplate.postForEntity(apiUrl, entity, String.class);

			     result = response.getBody();
			    System.out.println("API Response = " + result);
			    scroll_version.setIntendto(intendtosm);
			    if(result.equalsIgnoreCase("Success")) {
			    	isiptvcheck=true;
			    }else {
			    	isiptvcheck=false;
			    }
			}
			if(isiptvcheck) {
			result = a.StopForceScrolling(scroll_version.getCastype(), intend_id,
					Integer.parseInt(scroll_version.getIntendto()), scroll_version.getRepeatfor(),
					scroll_version.getDuration(), scroll_version.getTimegap(), scroll_version.getScrollmsg(),
					String.valueOf("0"), String.valueOf("1"), "1", Integer.parseInt(scroll_version.getLanguagetype()),
					scroll_version.getScrollcolor(), scroll_version.getScrollfontsize(),
					scroll_version.getScrollposition(), 1, String.valueOf(scroll_version.getTransparency()),
					scroll_version.getScrollbgcolor(), scroll_version.getId(), scroll_version.getServiceid(), id, msoid,
					password);
			}
			System.out.println("FORCE STOPP RESPONCE :  " + result);

		} catch (Exception e) {
			System.out.println("Exception in Stop Scroll Msg:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}

	public ResponseEntity<?> getscrollversion(int id) {
		ScrollVersion sv = new ScrollVersion();
		try {
			if (id != 0) {
				sv = scrollverisonRepository.getById(id);
				System.out.println("sv" + sv);
			}
		} catch (Exception e) {
			System.out.println("Exceptin:" + e.getMessage());
		}
		if (sv != null) {
			return ResponseEntity.ok(sv);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No data available" + sv));
		}
	}

}
