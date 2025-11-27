package com.ridsys.rsms.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class DynamicReportDTO {
	private String report_name;
	private int report_id;
	private boolean is_active;
	private String color;
	private String f_color;
	
	
	public DynamicReportDTO(String report_name, int report_id, boolean is_active, String color) {
		super();
		this.report_name = report_name;
		this.report_id = report_id;
		this.is_active = is_active;
		this.color = color;
		
	}
	 public DynamicReportDTO(String report_name, String color) {
	        this.report_name = report_name;
	        this.color = color;
	    }
	  

}
