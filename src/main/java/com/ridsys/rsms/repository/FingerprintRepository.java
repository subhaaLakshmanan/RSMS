package com.ridsys.rsms.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.DTO.FingerprintHistoryReportDTO;
import com.ridsys.rsms.models.Fingerprint;

@Repository
public interface FingerprintRepository extends JpaRepository<Fingerprint, Integer> {
	@Query(value = "select * from finger_print_log order by id desc limit 1", nativeQuery = true)
	Fingerprint getLastId();

	@Query(value = "select * from finger_print_log where is_resend=:isresend order by id desc limit 10", nativeQuery = true)
	List<Fingerprint> getlasttenrecord(boolean isresend);
	
	
	@Query(value = "select * from finger_print_log where  next_fp !=0 order by id desc limit 10", nativeQuery = true)
	List<Fingerprint> getlasttenrecordList();
	@Query(nativeQuery = true)
	List<FingerprintHistoryReportDTO> getFingerprintReportByFromdateTodate(String fromdate,String todate);
	
	@Query(value="SELECT t.*,CASE WHEN UPPER(TRIM(color_bg))='FF0000' THEN 'Red' WHEN UPPER(TRIM(color_bg))='008000' THEN 'Green' WHEN UPPER(TRIM(color_bg))='0000FF' THEN 'Blue' WHEN UPPER(TRIM(color_bg))='FFFF00' THEN 'Yellow' WHEN UPPER(TRIM(color_bg))='000000' THEN 'Black' WHEN UPPER(TRIM(color_bg))='FFFFFF' THEN 'White' WHEN UPPER(TRIM(color_bg))='804000' THEN 'Brown' ELSE 'NOT AVAILABLE' END AS bgcolordisplay,CASE WHEN UPPER(TRIM(color_font))='FF0000' THEN 'Red' WHEN UPPER(TRIM(color_font))='008000' THEN 'Green' WHEN UPPER(TRIM(color_font))='0000FF' THEN 'Blue' WHEN UPPER(TRIM(color_font))='FFFF00' THEN 'Yellow' WHEN UPPER(TRIM(color_font))='000000' THEN 'Black' WHEN UPPER(TRIM(color_font))='FFFFFF' THEN 'White' WHEN UPPER(TRIM(color_font))='804000' THEN 'Brown' ELSE 'NOT AVAILABLE' END AS fontcolordisplay FROM (SELECT *,UPPER(CASE WHEN REPLACE(bg_color,' ','') LIKE '%,%,%' THEN CONCAT(LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', 1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', 2), ',', -1) AS UNSIGNED)),2,'0'), LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', -1) AS UNSIGNED)),2,'0')) ELSE REPLACE(bg_color,'#','') END) AS color_bg,UPPER(CASE WHEN REPLACE(font_color,' ','') LIKE '%,%,%' THEN CONCAT(LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', 1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', 2), ',', -1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', -1) AS UNSIGNED)),2,'0')) ELSE REPLACE(font_color,'#','') END) AS color_font FROM finger_print_log where next_fp=0 ORDER BY id DESC LIMIT 10) t JOIN cas_master c ON c.id=t.castype where t.next_fp=0 ORDER BY id DESC LIMIT 10",nativeQuery = true)
		List<Map<String, Object>>getFingerPrintList();
	
	@Query(value="SELECT t.*,CASE WHEN UPPER(TRIM(color_bg))='FF0000' THEN 'Red' WHEN UPPER(TRIM(color_bg))='008000' THEN 'Green' WHEN UPPER(TRIM(color_bg))='0000FF' THEN 'Blue' WHEN UPPER(TRIM(color_bg))='FFFF00' THEN 'Yellow' WHEN UPPER(TRIM(color_bg))='000000' THEN 'Black' WHEN UPPER(TRIM(color_bg))='FFFFFF' THEN 'White' WHEN UPPER(TRIM(color_bg))='804000' THEN 'Brown' ELSE 'NOT AVAILABLE' END AS bgcolordisplay,CASE WHEN UPPER(TRIM(color_font))='FF0000' THEN 'Red' WHEN UPPER(TRIM(color_font))='008000' THEN 'Green' WHEN UPPER(TRIM(color_font))='0000FF' THEN 'Blue' WHEN UPPER(TRIM(color_font))='FFFF00' THEN 'Yellow' WHEN UPPER(TRIM(color_font))='000000' THEN 'Black' WHEN UPPER(TRIM(color_font))='FFFFFF' THEN 'White' WHEN UPPER(TRIM(color_font))='804000' THEN 'Brown' ELSE 'NOT AVAILABLE' END AS fontcolordisplay FROM (SELECT *,UPPER(CASE WHEN REPLACE(bg_color,' ','') LIKE '%,%,%' THEN CONCAT(LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', 1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', 2), ',', -1) AS UNSIGNED)),2,'0'), LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(bg_color,' ',''), ',', -1) AS UNSIGNED)),2,'0')) ELSE REPLACE(bg_color,'#','') END) AS color_bg,UPPER(CASE WHEN REPLACE(font_color,' ','') LIKE '%,%,%' THEN CONCAT(LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', 1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', 2), ',', -1) AS UNSIGNED)),2,'0'),LPAD(HEX(CAST(SUBSTRING_INDEX(REPLACE(font_color,' ',''), ',', -1) AS UNSIGNED)),2,'0')) ELSE REPLACE(font_color,'#','') END) AS color_font FROM finger_print_log where  next_fp!=0 ORDER BY id DESC LIMIT 10) t JOIN cas_master c ON c.id=t.castype where t.next_fp!=0 ORDER BY id DESC LIMIT 10",nativeQuery = true)
	List<Map<String, Object>>getFingerPrintScheduleList();
	 
}
