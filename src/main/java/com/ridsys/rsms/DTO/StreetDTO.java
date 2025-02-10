package com.ridsys.rsms.DTO;

import javax.persistence.ColumnResult;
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
	private boolean isdelete;
	private String operatorname;

	public StreetDTO(String areaname, int id, int areaid, String name, Boolean isactive, String statusdisplay,
			boolean isdelete) {
		super();
		this.id = id;
		this.name = name;
		this.areaid = areaid;
		this.areaname = areaname;
		this.statusdisplay = statusdisplay;
		this.isactive = isactive;
		this.isdelete = isdelete;
	}

	public StreetDTO(int id, String name, String areaname, String operatorname, boolean isdelete,
			String statusdisplay) {
		super();
		this.id = id;
		this.name = name;
		this.areaname = areaname;
		this.statusdisplay = statusdisplay;
		this.isdelete = isdelete;
		this.operatorname = operatorname;
	}

	public StreetDTO(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
}
