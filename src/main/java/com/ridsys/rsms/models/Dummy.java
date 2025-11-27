package com.ridsys.rsms.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="dummy")
public class Dummy {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto Increment for id
    private int id;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "log_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String logDate;

    @Column(name = "remarks", length = 255)
    private String remarks;

	public Dummy(String message,  String remarks,String logDate) {
		super();
		this.message = message;
		this.logDate = logDate;
		this.remarks = remarks;
	}
    
    
    
}
