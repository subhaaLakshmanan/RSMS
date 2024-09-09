package com.ridsys.rsms.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ridsys.rsms.request.ScrollVersionRequest;

@Service
public interface ScrollVersionService {
ResponseEntity<?>sendscroll(ScrollVersionRequest scroll_version);
ResponseEntity<?>getscrolllist();
ResponseEntity<?>stopscrollmsg(int id);
ResponseEntity<?>getscrollversion(int id);
}
