package com.ridsys.rsms.models;

import java.time.LocalDateTime;



import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="log")
public class Log {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "access_ip")
	private String access_ip;
	private String action;
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "log_date")
	private String log_date;
	@Lob
	private String remarks;
	@Lob
	private String data;
	private Long user_id = 0l;
	
	
	public Log(String access_ip, String action, String remarks, String data, String log_date, Long user_id) {
		super();
		this.access_ip = access_ip;
		this.action = action;
		this.log_date = log_date;
		this.remarks = remarks;
		this.data = data;
		this.user_id = user_id;
	}
}
