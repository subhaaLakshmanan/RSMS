package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.FingerprintRequest;

@Service
public interface FingerPrintService {
ResponseEntity<?>sendfingerprint(FingerprintRequest fp);
ResponseEntity<?>sendfingerprintSchedule(FingerprintRequest fp);

ResponseEntity<?>loadinitialfingerprint();
ResponseEntity<?>fingerprintSchedule(boolean isschedule);

ResponseEntity<?>stopfingerprint(FingerprintRequest fp);
ResponseEntity<?>stopFingerPrintSchedule(FingerprintRequest fp);

}
