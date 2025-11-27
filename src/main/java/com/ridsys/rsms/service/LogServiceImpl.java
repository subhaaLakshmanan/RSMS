package com.ridsys.rsms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.comm.Dateformat;
import com.ridsys.rsms.repository.LogRepository;
import com.ridsys.rsms.responce.MessageResponse;

@Service
public class LogServiceImpl implements LogService {
	@Autowired
	private LogRepository logRepository;

	@Override
	public ResponseEntity<?> getlogdetails(String fromdate, String todate) {
		List<Map<String, Object>> response = new ArrayList<>();
		try {
			System.out.println("fromdate:" + fromdate + "todate:" + todate);
			if (fromdate == null || todate == null || fromdate.equals("undefined") || todate.equals("undefined")) {
				fromdate = Dateformat.getcurrentdate_ymd();
				todate = fromdate;
			}

			response = logRepository.getLogDetailsByFrTodate(fromdate, todate);
			if (response.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new MessageResponse("No content"));
			}
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new MessageResponse(e.getMessage()));
		}
	}
}
