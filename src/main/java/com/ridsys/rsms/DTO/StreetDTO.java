package com.ridsys.rsms.DTO;

import jakarta.persistence.ColumnResult;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class StreetDTO {
	private int id;
	private String name;
	private int areaid;
	private String areaname;
	private String statusdisplay;
	private boolean isactive;
	public StreetDTO(String areaname,int id,int areaid,  String name,Boolean isactive, String statusdisplay) {
		super();
		this.id = id;
		this.name = name;
		this.areaid = areaid;
		this.areaname = areaname;
		this.statusdisplay = statusdisplay;
		this.isactive=isactive;
	}

		
	
}
