package com.ridsys.rsms.models;

import java.time.LocalDateTime;



import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
	private int user_id;
}
