package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class LcoGroupDTO {
private int id;
private String groupName;
private String isactiveDisplay;
private String createdDate;
private int count;
public LcoGroupDTO(int id, String groupName,String createdDate, String isactiveDisplay ) {
	super();
	this.id = id;
	this.groupName = groupName;
	this.isactiveDisplay = isactiveDisplay;
	this.createdDate = createdDate;
}
public LcoGroupDTO(int id, String groupName, int count) {
	super();
	this.id = id;
	this.groupName = groupName;
	this.count = count;
}


}
