package com.ridsys.rsms.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.RCAS.RSMSAPI;
import com.ridsys.rsms.comm.differentcastype;
import com.ridsys.rsms.models.MsoMaster;
import com.ridsys.rsms.models.ScrollVersion;
import com.ridsys.rsms.repository.MsoMasterRepository;
import com.ridsys.rsms.repository.ScrollVersionRepository;
import com.ridsys.rsms.request.ScrollVersionRequest;
import com.ridsys.rsms.responce.MessageResponse;
import com.ridsys.rsms.service.ScrollVersionService;

@Service
public class ScrollVersionImpl implements ScrollVersionService {

	@Autowired
	ScrollVersionRepository scrollverisonRepository;
	@Autowired
	MsoMasterRepository msomasterRepository;
	private final RSMSAPI a;

	@Autowired
	public ScrollVersionImpl(RSMSAPI a) {
		this.a = a;
	}

	public ResponseEntity<?> sendscroll(ScrollVersionRequest scroll_version) {
		String result = "";
		try {
			System.out.println("testing:" + scroll_version.getIntendto());

			String intend_id = "";
			String intend_to = "";
			String message = "";
			int castype = scroll_version.getCastype();
			differentcastype dc = new differentcastype();

			int scrollid = scrollverisonRepository.getmaxId();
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
				scroll_version.getLanguagetype();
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
			MsoMaster mm = msomasterRepository.getMsoMasterDetails();
			String msoid = mm.getMsoUserid();
			String password = mm.getMsoMasterPassword();
			System.out.println("castypebaeans:" + castype);
			if (intend_to.equals("mso")) {
				System.out.println("mso based" + intend_id + " ITO :" + scroll_version.getIntendto() + "repf : "
						+ scroll_version.getRepeatfor() + "durat : " + duration + "time gap :" + time_gap + "msg : "
						+ scroll_version.getMessage() + "");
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
						+ scroll_version.getMessage() + "");
				result = a.sendScrollingByLco(castype, intend_id, Integer.parseInt(scroll_version.getIntendto()),
						scroll_version.getRepeatfor(), duration, time_gap, message, force, String.valueOf("0"), "1",
						Integer.parseInt(scroll_version.getLanguagetype()), scroll_version.getScrollcolor(),
						scroll_version.getScrollfontsize(), scroll_version.getScrollposition(), 1, transaperancy,
						scroll_version.getScrollbgcolor(), scroll_version.getIsforce(), false,
						scroll_version.getServiceid(), String.valueOf(scroll_version.getE_date()), scrollid,
						scroll_version.getMarque(), msoid, password);

			} else {
				System.out.println("Card based" + intend_id + " ITO :" + scroll_version.getIntendto() + "repf : "
						+ scroll_version.getRepeatfor() + "durat : " + duration + "time gap :" + time_gap + "msg : "
						+ scroll_version.getMessage() + "");
				result = a.sendScrollingBySmartcard(castype, intend_id, Integer.parseInt(scroll_version.getIntendto()),
						scroll_version.getRepeatfor(), duration, time_gap, message, force, String.valueOf("0"), "1",
						Integer.parseInt(scroll_version.getLanguagetype()), scroll_version.getScrollcolor(),
						scroll_version.getScrollfontsize(), scroll_version.getScrollposition(), 1, transaperancy,
						scroll_version.getScrollbgcolor(), scroll_version.getIsforce(), false,
						scroll_version.getServiceid(), String.valueOf(scroll_version.getE_date()), scrollid,
						scroll_version.getMarque(), msoid, password);

			}
			System.out.println("result:" + result);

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
			list = scrollverisonRepository.getLastTenListScroll();
System.out.println("size:"+list.size());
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
			result = a.StopForceScrolling(scroll_version.getCastype(), intend_id,
					Integer.parseInt(scroll_version.getIntendto()), scroll_version.getRepeatfor(),
					scroll_version.getDuration(), scroll_version.getTimegap(), scroll_version.getScrollmsg(),
					String.valueOf("0"), String.valueOf("1"), "1", Integer.parseInt(scroll_version.getLanguagetype()),
					scroll_version.getScrollcolor(), scroll_version.getScrollfontsize(),
					scroll_version.getScrollposition(), 1, String.valueOf(scroll_version.getTransparency()),
					scroll_version.getScrollbgcolor(), scroll_version.getId(), scroll_version.getServiceid(), id, msoid,
					password);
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
