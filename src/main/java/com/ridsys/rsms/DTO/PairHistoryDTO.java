package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class PairHistoryDTO {
private String intendid;

public PairHistoryDTO(String intendid) {
	super();
	this.intendid = intendid;
}

}
