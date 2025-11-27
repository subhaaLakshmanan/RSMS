package com.ridsys.rsms.DTO;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import lombok.Data;

@Data
@Service
public class PermissionDTO {
	private boolean isLco;
    private boolean isTopSubs;
    private boolean isLcoRecharge;
    private boolean isInventoryUpload;
    private boolean isVersion;
    private Map<String, Boolean> permissionMap = new HashMap<>();
}
