package com.ridsys.rsms.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Entity
@Data
@Table(name = "StreamDetails")
public class StreamDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String servername;
	private String streamurl;
	
	
	public StreamDetails(String servername, String streamurl) {
		super();
		this.servername = servername;
		this.streamurl = streamurl;
	}
	 public StreamDetails() {
	    }
}
