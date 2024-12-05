package com.ridsys.rsms.models;

import java.time.LocalDateTime;



import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="log")
public class Log {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String access_ip;
	private String action;
	@CreationTimestamp
	@Column(nullable = false, updatable = false)
	private LocalDateTime log_date;
	private String remarks;
	private String data;
	private int user_id=0;
}
