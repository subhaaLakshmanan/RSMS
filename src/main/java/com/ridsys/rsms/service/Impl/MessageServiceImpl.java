package com.ridsys.rsms.service.Impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
import com.ridsys.rsms.models.MessageHistory;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MessageHistoryRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.request.MessageRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MessageService;

@Service
public class MessageServiceImpl implements MessageService {
	@Autowired
	private MsoMasterRepository msomasterRepository;
	@Autowired
	private MessageHistoryRepository messagehistoryRepository;
	private final RSMSAPI a;
	@Autowired
	private CommonClass c;
	
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	private RdrmApi rdrmapi;
	
	@Autowired
	private MasterRepository masterRepository;

	@Autowired
	public MessageServiceImpl(RSMSAPI a) {
		this.a = a;
	}

	public ResponseEntity<?> sendmessage(MessageRequest message) {
		String result = "";
		try {

			String intend_id = "";
			String intend_to = "";

			int cas_type = message.getCastype();
			differentcastype dc = new differentcastype();
			System.out.println("send message****************CAS TYPE: " + message.getCastype() + "intend_id:"
					+ message.getIntendid() + " intend_to_disply :" + message.getIntendto() + " Duration :"
					+ message.getDuration() + " repeat_for :" + message.getRepeatfor() + " interval:"
					+ message.getTimegap() + " force :" + message.getForcemsg() + "  del :" + message.getDeletemsg()
					+ "message: " + message.getMsgcontent());
			if (cas_type == dc.gocas || cas_type == dc.telecas || cas_type == dc.kvcas) {
				if (message.getIntendto().equals("2")) {
					if (!c.validateNumber(message.getIntendid()))

					{
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
								new MessageResponse("Please check your intendid value it accepts only Integer value"));
					}

				}
			}
			if (message.getIntendto().contains("2")) {
				if (!c.validateAllcasSmartcardLength(message.getIntendid(), message.getCastype())) {
					int length = c.getAllcasSmartcardLength(cas_type);
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your intendid length must be " + length));
				}

			}
			if (cas_type == dc.gocas || cas_type == dc.kvcas || cas_type == dc.icas || cas_type == dc.ensurity
					|| cas_type == dc.fcas || cas_type == dc.abvcas) {
				System.out.println("checktransparency:" + c.validateTransparency(message.getTransparency()));
				if (message.getTransparency() != null && !message.getTransparency().equals("")) {
					if (!c.validateTransparency(message.getTransparency())) {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new MessageResponse("Transparency range between 20 and 80"));
					}
				}
			}

			if (message.getIntendto().contains("1")) {
				intend_id = "1";
				intend_to = "mso";

			} else if (message.getIntendto().contains("3")) {
				intend_id = String.valueOf(message.getIntendid());
				intend_to = "lco";
			} else {
				intend_id = message.getIntendid();
				intend_to = "cardonly";
			}

			String duration = "";
			String time_gap = "";
			String repeat_for = "";
			String font_size = "";
			String bg_color = "";
			String font_color = "";
			String transaparency = "";
			int service_id = 0;

			if (cas_type == dc.rcas && message.getForcemsg() == true) {
				System.out.println("cas force");
				duration = "0";
				time_gap = "0";
				repeat_for = "0";
				font_size = "0";
				bg_color = "0";
				font_color = "0";
				transaparency = "0";
				service_id = 0;

			} else if (cas_type == dc.rcas) {
				bg_color = "0";
				font_color = "0";
				transaparency = "0";
				font_size = "0";
				service_id = 0;
				duration = message.getDuration();
				time_gap = message.getTimegap();
				repeat_for = message.getRepeatfor();
			} else {

				duration = message.getDuration();
				time_gap = message.getTimegap();
				repeat_for = message.getRepeatfor();
				font_size = message.getFontsize();
				bg_color = message.getBgcolor();

				font_color = message.getFontcolor();
				transaparency = message.getTransparency();
				service_id = message.getServiceid();
				System.out.println("123" + duration);
				duration = duration == null ? "0" : duration;
				System.out.println("456" + duration);
				time_gap = time_gap == null ? "0" : time_gap;
				System.out.println("1231");
				repeat_for = repeat_for == null ? "0" : repeat_for;
				font_size = font_size == null ? "0" : font_size;
				bg_color = bg_color == null ? "0" : bg_color;
				font_color = font_color == null ? "0" : font_color;
				transaparency = transaparency;
			}
			System.out.println("testing**************");

			System.out.println("before bg_color **************" + bg_color + "fontcolor:" + font_color);
			if (cas_type == dc.icas) {
				bg_color = c.getHexDecimalColorvalue(Integer.parseInt(bg_color));
				font_color = c.getHexDecimalColorvalue(Integer.parseInt(font_color));
			} else {
				bg_color = c.getRgbColorvalue(Integer.parseInt(bg_color));
				font_color = c.getRgbColorvalue(Integer.parseInt(font_color));
			}
			System.out.println("after bg_color**************" + bg_color + "fontcolor:" + font_color);
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			String s_date = Dateformat.getcurrentdates();

			boolean isiptv=false;
			isiptv=mm.isIsiptvsms();
			boolean isiptvcheck=true;
			String intendtosm="";

			if (isiptv) {

			    Master masterobj = masterRepository.getmaster();
			    String serverip = masterobj.getServerIp();
			    String serverport = masterobj.getServerPort();
				if (message.getIntendto().contains("1")) {
					intend_id = "1";
					intend_to = "mso";
					intendtosm="1";
				} else if (message.getIntendto().contains("2")) {
					intend_id = message.getIntendid();
					intend_to = "subscriber";
						intendtosm="3";

				} else {
					intend_id = String.valueOf(message.getIntendid());
					intend_to = "lco";
					intendtosm="2";

				}

				    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

				    LocalDateTime startDateTime = LocalDateTime.parse(s_date, formatter);
				    LocalDateTime endDateTime = startDateTime.plusSeconds(Long.parseLong(duration));
				    String enddate = endDateTime.format(formatter);

				    System.out.println("end_date is ====" + enddate);
				
			    Map<String, Object> body = rdrmapi.MessageRequest(message,s_date,enddate);

			    HttpHeaders headers = new HttpHeaders();
			    headers.setContentType(MediaType.APPLICATION_JSON);

			    // Convert Map → JSON string
			    String payload = new JSONObject(body).toString();

			    HttpEntity<String> entity = new HttpEntity<>(payload, headers);

			    String apiUrl = "http://" + serverip + ":" + serverport + "/RDRM/VCMessage.do";

			    ResponseEntity<String> response =
			            restTemplate.postForEntity(apiUrl, entity, String.class);

			     result = response.getBody();
			    System.out.println("API Response = " + result);
			    message.setIntendto(intendtosm);

			    if(result.equalsIgnoreCase("Success")) {
			    	isiptvcheck=true;
			    }else {
			    	isiptvcheck=false;
			    }
			}
			if(isiptvcheck) {
			
			if (intend_to.equals("mso")) {
				System.out.println("MSO WISE");

				result = a.sendOSDByMSO(cas_type, Integer.parseInt(message.getIntendto()), intend_id, duration,
						repeat_for, time_gap, font_size, bg_color, font_color, transaparency, message.getMsgcontent(),
						message.getForcemsg(), message.getDeletemsg(), false, service_id, msoid, password);
			} else if (intend_to.equals("lco")) {
				System.out.println("LCO WISE");
				result = a.sendOSDByLCO(message.getCastype(), Integer.parseInt(message.getIntendto()), intend_id,
						duration, repeat_for, time_gap, font_size, bg_color, font_color, transaparency,
						message.getMsgcontent(), message.getForcemsg(), message.getDeletemsg(), false, service_id,
						msoid, password);
			} else {
				System.out.println("CARD WISE");
				result = a.sendOSDBySmartcard(message.getCastype(), Integer.parseInt(message.getIntendto()), intend_id,
						duration, repeat_for, time_gap, font_size, bg_color, font_color, transaparency,
						message.getMsgcontent(), message.getForcemsg(), message.getDeletemsg(), false, service_id,
						msoid, password);
			}
			}
		} catch (Exception e) {
			System.out.println("Exception in send Message:" + e.getMessage());
			return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
		}
		if (result.contains("Success")) {

			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getMessagelist() {
		List<MessageHistory> list = c.getMessageHistoryList();
		if (list.size() > 0) {
			return new ResponseEntity<List<MessageHistory>>(list, HttpStatus.OK);
		} else {
			return new ResponseEntity<List<MessageHistory>>(list, HttpStatus.NO_CONTENT);
		}

	}

	public ResponseEntity<?> getMessage(int id) {
		if (id != 0) {
			return ResponseEntity.ok(messagehistoryRepository.getById(id));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("Check Your Input"));
		}
	}

	public ResponseEntity<?> resendMessage(int id) {
		String result = "";
		try {

			MessageHistory message = messagehistoryRepository.getMessage(id);

			String intend_id = "";
			String intend_to = "";
			if (message.getIntendto().contains("mso")) {
				intend_id = "1";
				intend_to = "mso";
				message.setIntendto("1");

			} else if (message.getIntendto().contains("lco")) {
				intend_id = String.valueOf(message.getIntendid());
				intend_to = "lco";
				message.setIntendto("3");
			} else {
				intend_id = message.getIntendid();
				intend_to = "cardonly";
				message.setIntendto("2");
			}
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			String s_date = Dateformat.getcurrentdates();

			boolean isiptv=false;
			isiptv=mm.isIsiptvsms();
			boolean isiptvcheck=true;
			String intendtosm="";

			if (isiptv) {
				
			    Master masterobj = masterRepository.getmaster();
			    String serverip = masterobj.getServerIp();
			    String serverport = masterobj.getServerPort();
				if (message.getIntendto().contains("1")) {
					intend_id = "1";
					intend_to = "mso";
					intendtosm="1";
				} else if (message.getIntendto().contains("2")) {
					intend_id = message.getIntendid();
					intend_to = "subscriber";
						intendtosm="3";

				} else {
					intend_id = String.valueOf(message.getIntendid());
					intend_to = "lco";
					intendtosm="2";
				}

				    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

				    LocalDateTime startDateTime = LocalDateTime.parse(s_date, formatter);
				    LocalDateTime endDateTime = startDateTime.plusSeconds(Long.parseLong(message.getDuration()));
				    String enddate = endDateTime.format(formatter);

				    System.out.println("end_date is ====" + enddate);
				
			    Map<String, Object> body = rdrmapi.MessageRequest(message,s_date,enddate,false);

			    HttpHeaders headers = new HttpHeaders();
			    headers.setContentType(MediaType.APPLICATION_JSON);

			    // Convert Map → JSON string
			    String payload = new JSONObject(body).toString();

			    HttpEntity<String> entity = new HttpEntity<>(payload, headers);

			    String apiUrl = "http://" + serverip + ":" + serverport + "/RDRM/VCMessage.do";

			    ResponseEntity<String> response =
			            restTemplate.postForEntity(apiUrl, entity, String.class);

			     result = response.getBody();
			    System.out.println("API Response = " + result);
			    message.setIntendto(intendtosm);

			    if(result.equalsIgnoreCase("Success")) {
			    	isiptvcheck=true;
			    }else {
			    	isiptvcheck=false;
			    }
			}
			if(isiptvcheck) {

			result = a.send_osd(message.getCastype(), Integer.parseInt(message.getIntendto()), intend_id,
					message.getDuration(), message.getRepeatfor(), message.getTimegap(), message.getFontsize(),
					message.getBgcolor(), message.getFontcolor(), message.getTransparency(), message.getMsgcontent(),
					message.isForcemsg(), message.isDeletemsg(), true, message.getServiceid(), msoid, password);
			}

		} catch (Exception e) {
			System.out.println("Exception in resend message:" + e.getMessage());
		}
		if (result.contains("Success")) {

			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> stopMessage(int id) {
		String result = "";
		try {

			MessageHistory message = messagehistoryRepository.getMessage(id);

			if (message.getId() != 0) {
				MsoMaster mm = msomasterRepository.getMsoMasterDetails();
				String msoid = mm.getMsoUserid();
				String password = mm.getMsoMasterPassword();
				String intend_id = "";
				String intend_to = "";
				if (message.getIntendto().contains("mso")) {
					intend_id = "1";
					intend_to = "mso";
					message.setIntendto("1");

				} else if (message.getIntendto().contains("lco")) {
					intend_id = String.valueOf(message.getIntendid());
					intend_to = "lco";
					message.setIntendto("3");
				} else {
					intend_id = message.getIntendid();
					intend_to = "cardonly";
					message.setIntendto("2");
				}
				String s_date = Dateformat.getcurrentdates();

				boolean isiptv=false;
				isiptv=mm.isIsiptvsms();
				boolean isiptvcheck=true;
				String intendtosm="";

				if (isiptv) {

				    Master masterobj = masterRepository.getmaster();
				    String serverip = masterobj.getServerIp();
				    String serverport = masterobj.getServerPort();
				    if (message.getIntendto().contains("1")) {
						intend_id = "1";
						intend_to = "mso";
						intendtosm="1";
					} else if (message.getIntendto().contains("2")) {
						intend_id = message.getIntendid();
						intend_to = "subscriber";
							intendtosm="3";

					} else {
						intend_id = String.valueOf(message.getIntendid());
						intend_to = "lco";
						intendtosm="2";

					}
				    Map<String, Object> body = rdrmapi.MessageRequest(message,s_date,s_date,true);

				    HttpHeaders headers = new HttpHeaders();
				    headers.setContentType(MediaType.APPLICATION_JSON);

				    // Convert Map → JSON string
				    String payload = new JSONObject(body).toString();

				    HttpEntity<String> entity = new HttpEntity<>(payload, headers);

				    String apiUrl = "http://" + serverip + ":" + serverport + "/RDRM/VCMessage.do";

				    ResponseEntity<String> response =
				            restTemplate.postForEntity(apiUrl, entity, String.class);

				     result = response.getBody();
				    System.out.println("API Response = " + result);
				    message.setIntendto(intendtosm);

				    if(result.equalsIgnoreCase("Success")) {
				    	isiptvcheck=true;
				    }else {
				    	isiptvcheck=false;
				    }
				}
				if(isiptvcheck) {
					
				
				result = a.stop_force_osd(message.getCastype(), Integer.parseInt(message.getIntendto()), intend_id,
						message.getDuration(), message.getRepeatfor(), message.getTimegap(), message.getFontsize(),
						message.getBgcolor(), message.getFontcolor(), message.getTransparency(),
						message.getMsgcontent(), false, true, false, message.getId(), msoid, password);
			}
			} else {
				result = "Given message is not available";
			}
		} catch (Exception e) {
			System.out.println("Exception in stop message:" + e.getMessage());
		}
		if (result.contains("Success")) {

			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}

	}
}
