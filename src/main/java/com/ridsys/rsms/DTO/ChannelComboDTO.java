package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class ChannelComboDTO {
private int channelid;
private String channelname;
private double inramt;
public ChannelComboDTO(int channelid, String channelname, double inramt) {
	super();
	this.channelid = channelid;
	this.channelname = channelname;
	this.inramt = inramt;
}

}
