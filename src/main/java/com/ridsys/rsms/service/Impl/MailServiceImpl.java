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
import com.ridsys.rsms.models.MailLog;
import com.ridsys.rsms.models.Master;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.repository.MailLogRepository;
import com.ridsys.rsms.repository.MasterRepository;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.request.MailRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.MailService;
import com.ridsys.rsms.service.ProductTypeService;

@Service
public class MailServiceImpl implements MailService {
	@Autowired
	private MailLogRepository maillogRepository;
	@Autowired
	MsoMasterRepository msomasterRepository;
	private final RSMSAPI a;
	@Autowired
	private ProductTypeService pt;
	@Autowired
	private CommonClass c;
	
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	private RdrmApi rdrmapi;
	
	@Autowired
	private MasterRepository masterRepository;

	@Autowired
	public MailServiceImpl(RSMSAPI a) {
		this.a = a;
	}

	public ResponseEntity<?> sendmail(MailRequest mail) {
		String result = "";
		try {

			String intend_id = "";
			String intend_to = "";

			if (mail.getIntendto().contains("2")) {
				if (!c.validateAllcasSmartcardLength(mail.getIntendid(), mail.getCastype())) {
					int length = c.getAllcasSmartcardLength(mail.getCastype());
					return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							.body(new MessageResponse("Please check your intendid length must be " + length));
				}

			}
			if (mail.getIntendto().contains("1")) {
				intend_id = "1";
				intend_to = "mso";

			} else if (mail.getIntendto().contains("3")) {
				intend_id = String.valueOf(mail.getIntendid());
				intend_to = "lco";
			} else {
				intend_id = mail.getIntendid();
				intend_to = "cardonly";
			}

			int display_type = 0;
			if (mail.getCastype() == pt.icastype) {
				display_type = mail.getD_type();
			}
			Integer ms =maillogRepository.getMaxId();
			int mid=ms!=null?ms+1:0;
					System.out.println("check response -"+mid);
			mid = (mid > 24) ? 1 : mid;

			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();

			boolean isiptv=false;
			isiptv=mm.isIsiptvsms();
			boolean isiptvcheck=true;
			

//			String expiry_date = Dateformat.formatdatetoymdhms(mail.getExpirydate());
			String intendtosm="";
			String s_date = Dateformat.getcurrentdates();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			LocalDateTime dt = LocalDateTime.parse(s_date, formatter);
			dt = dt.withHour(23).withMinute(59).withSecond(59);
			String expiry_date = dt.format(formatter);
			if (isiptv) {
			
			    Master masterobj = masterRepository.getmaster();
			    String serverip = masterobj.getServerIp();
			    String serverport = masterobj.getServerPort();
			    if (mail.getIntendto().contains("1")) {
					intend_id = "1";
					intend_to = "mso";
					intendtosm="1";
				} else if (mail.getIntendto().contains("2")) {
					intend_id = mail.getIntendid();
					intend_to = "subscriber";
						intendtosm="3";

				} else {
					intend_id = String.valueOf(mail.getIntendid());
					intend_to = "lco";
					intendtosm="2";

				}
			  result= rdrmapi.VCMail(mail,expiry_date);

			    System.out.println("API Response = " + result);
			    mail.setIntendto(intendtosm);

			    if(result.equalsIgnoreCase("Success")) {
			    	isiptvcheck=true;
			    }else {
			    	isiptvcheck=false;
			    }
			}
			if(isiptvcheck) {
			if (intend_to.equals("lco")) {
				System.out.println("Send Mail To LCO");
				result = a.sendMailByLco(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()),
						expiry_date, mail.getMailtitle(), mail.getMessage(), mail.getSender(), false, mid, display_type,
						msoid, password);
			} else if (intend_to.equals("mso")) {
				System.out.println("Send Mail To MSO");
				result = a.sendMailMSO(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()), expiry_date,
						mail.getMailtitle(), mail.getMessage(), mail.getSender(), false, mid, display_type, msoid,
						password);
			} else {
				System.out.println("Send Mail To CARD");
				result = a.sendMailToCard(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()),
						expiry_date, mail.getMailtitle(), mail.getMessage(), mail.getSender(), false, mid, display_type,
						msoid, password);
			}
			}
		} catch (Exception e) {
			System.out.println("Exception in send mail: " + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}

	public ResponseEntity<?> getMailList() {
		List<MailLog> list = maillogRepository.getLastTenList();
		if (list.size() > 0) {
			return new ResponseEntity<List<MailLog>>(list, org.springframework.http.HttpStatus.OK);
		} else {
			return new ResponseEntity<List<MailLog>>(list, org.springframework.http.HttpStatus.NO_CONTENT);
		}
	}

	public ResponseEntity<?> getMail(Long id) {
		MailLog ml = new MailLog();
		try {

			ml = maillogRepository.getById(id);

		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());

		}
		if (ml != null) {
			return ResponseEntity.ok(ml);
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse("No data available" + ml));
		}
	}

	public ResponseEntity<?> resendmail(Long id) {
		String result = "";
		try {
			MailLog mail = maillogRepository.getMail(id);
//			ProductTypeService pt = new ProductTypeService();
			String intend_id = "";
			String intend_to = "";
			if (mail.getIntendto().contains("mso")) {
				intend_id = "1";
				intend_to = "mso";
				mail.setIntendto("1");

			} else if (mail.getIntendto().contains("lco")) {
				intend_id = String.valueOf(mail.getIntendid());
				intend_to = "lco";
				mail.setIntendto("3");
			} else {
				intend_id = mail.getIntendid();
				intend_to = "cardonly";
				mail.setIntendto("2");
			}
			int display_type = 0;
			if (mail.getCastype() == pt.icastype) {
				display_type = mail.getD_type();
			}

			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			if (intend_to.equals("mso")) {
				result = a.sendMailMSO(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()),
						mail.getExpirydate(), mail.getMailtitle(), mail.getMessage(), mail.getSender(), true,
						mail.getMailid(), display_type, msoid, password);
			} else if (intend_to.equals("lco")) {
				result = a.sendMailByLco(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()),
						mail.getExpirydate(), mail.getMailtitle(), mail.getMessage(), mail.getSender(), true,
						mail.getMailid(), display_type, msoid, password);
			} else {
				result = a.sendMailToCard(mail.getCastype(), intend_id, Integer.parseInt(mail.getIntendto()),
						mail.getExpirydate(), mail.getMailtitle(), mail.getMessage(), mail.getSender(), true,
						mail.getMailid(), display_type, msoid, password);
			}
			System.out.println("RESULT : " + result);

		} catch (Exception e) {
			System.out.println("Exception in resend mail: " + e.getMessage());
		}
		if (result.contains("Success")) {
			return ResponseEntity.ok(new MessageResponse(result));
		} else {
			return ResponseEntity.badRequest().body(new MessageResponse(result));
		}
	}
}
