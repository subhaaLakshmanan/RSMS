package com.ridsys.rsms.DTO;

import lombok.Data;

@Data
public class AddonPackageDTO {
private String addonpackagename;
private double addonpackagerate;
private String addonchannelname;
public AddonPackageDTO(String addonpackagename, double addonpackagerate, String addonchannelname) {
	super();
	this.addonpackagename = addonpackagename;
	this.addonpackagerate = addonpackagerate;
	this.addonchannelname = addonchannelname;
}

}
